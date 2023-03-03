<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.product.ase.model.CUG"/>

<%
	String recId =  request.getParameter("recId");
	String cugId = "";
	String mode = request.getParameter("CMD");
	String strutsPath = "/ase/cugmember_action";
	
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", strutsPath);
	addURL.setParameter("CMD", "cugmemberform");
	addURL.setParameter("ENTITY",CUGMembers.class.getName());
	addURL.setParameter("cugId","cugId_value");
	addURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL deleteCugMembersURL = actionURL;
	deleteCugMembersURL.setParameter("struts_action", strutsPath);
	deleteCugMembersURL.setParameter("CMD", "deleteCUGMembers");
	deleteCugMembersURL.setParameter("ENTITY",CUGMembers.class.getName());
%>

<script>	
	function addNameToUrl()
	{
		var url = "<%= addURL%>";
		var cugId = document.getElementById('cug').value
		url = url.replace("cugId_value",cugId);
		popup('Add CUG Member',url,350,200);
		
	}
	function deleteCugMembers()
	{
		confirmDelRecords("delmultiple","<%=deleteCugMembersURL.toString()%>",oTableCugMember,"","","json");
	}
	function getCugId()
	{
		var val = $("#cugIdAdded").val()==""?-1:$("#cugIdAdded").val();
		return val;
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableCugMember"	
	datatableColumns="
		deleteParams,
		table.cugmember.cugId,
		table.cugmember.msisdnNumber,
		checkbox"	
	queryId="cugmemberocs.list" 	
	languageKeyPrefix="CUGMEMBER"
	entityClass="<%=CUGMembers.class.getName()%>"
	addVisible="false" 
	hidddenColumnsIndex="0" 
	deleteVisible="false" >
	
	<fnrender columnIndex="0"> 
		return "cugId="+oObj.aData[1]+",msisdnNumber="+oObj.aData[2]; 
	</fnrender>
	
	<fnrender columnIndex="3"> 
		return "<input type='checkbox' name='deleteItem1'" +  " value='"+ oObj.aData[0] + "'" + " onClick=\"checkAllRev('deleteItem1');\" />"
	</fnrender>
	
	<fnServerDataAdditionalJS>
		{ 'name': 'appFilter',      'value': 'table.cugmember.cugId:'+getCugId()},	
	</fnServerDataAdditionalJS>	
	
	<actionHTML>
		<%if(recId != null){%>
			&nbsp;&nbsp;<b><liferay-ui:message key="cugId" /> </b>&nbsp;<label><%=recId%></label>
		<%}else{%>
			&nbsp;&nbsp;<b><liferay-ui:message key="cugId" /> </b>&nbsp;<label for="cug"></label>
		<%}%>
		<br/>
		<br/>
		<% if(mode.equals("form")){%>		
		 	<alepo-core:button id="add-button" class="add-button" languageKey="CUGMEMBER_ADD_CUGMEMBER" onClick="addNameToUrl();"  disabled="disabled" dependson="add-cugmember-button"></alepo-core:button>
		<%}else{%>
		     <alepo-core:button id="add-button" class="add-button" languageKey="CUGMEMBER_ADD_CUGMEMBER" onClick="addNameToUrl();" dependson="add-cugmember-button"></alepo-core:button>
		<%} %>
		 <input class="delete-button" type="Button" value="<liferay-ui:message key="CUGMEMBER_DELETE_CUGMEMBER"/>"
		onClick="javascript:confirmDelRecords('delmultiple', '<%=deleteCugMembersURL.toString()%>', oTableCugMember,'','','json','deleteItem1','');"
		style="display: none;" />
	</actionHTML>
</alepo-datatable:datatable>