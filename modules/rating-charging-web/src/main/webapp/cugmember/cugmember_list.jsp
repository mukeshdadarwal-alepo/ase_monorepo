<jsp:directive.include file="../init.jsp"/>

<%
	String recId =  request.getParameter("recId");
	String cugId = "";
	String mode = request.getParameter("CMD");
	
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath","/cugmember/cugmember_form.jsp");
	addURL.setParameter("CMD", "cugmemberform");
	addURL.setParameter("ENTITY",CUGMembers.class.getName());
	addURL.setParameter("cugId","cugId_value");
	addURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL deleteCugMembersURL = actionURL;
	deleteCugMembersURL.setParameter("CMD", "deleteCUGMembers");
	deleteCugMembersURL.setParameter("ENTITY",CUGMembers.class.getName());
%>
<script>
	
	function addNameToUrl()
	{
		var url = "<%= addURL%>";
		var cugId = document.getElementById('cug').value
		url = url.replace("cugId_value",cugId);
		modalPopup('<liferay-ui:message key="Add_CUG_Member" />', url,'390','300');
	}
	
	function filterCugMembers(formId, data){
		var cugId = document.getElementById('cug').value;
		if(cugId != "")
			data['appFilter']="table.cugmember.cugId:"+ cugId;
		else
			data['appFilter']="table.cugmember.cugId:"+ "-1";
 	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableCugMember"	
	datatableColumns="
		checkbox,
		table.cugmember.cugId,
		table.cugmember.msisdnNumber"	
	queryId="cugmemberocs.list" 	
	languageKeyPrefix="CUGMEMBER"
	entityClass="<%=CUGMembers.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	deleteKeyColumnIndex="1"
	beforecallbackfunction="filterCugMembers"	
	addVisible="false" 
	deleteVisible="false" >
	
	<fnrender columnIndex="0"> 
		return "<input type='checkbox' name='deleteItem1'" +  " value='cugId="+row['cugId']+"@@msisdnNumber="+row['msisdnNumber']+"'"+"
		onClick=\"checkAllRev('deleteItem1','check','oTableCugMember_delete-button','oTableCugMember-table');\" />"
	</fnrender>
	
	<actionHTML>
		<% if(mode.equals("form")){%>		
		 	<button type="button" id="add-button" class="add-button float-right" onclick="addNameToUrl();" disabled dependson="add-cugmember-button">
              <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="CUGMEMBER_ADD_CUGMEMBER"/>
            </button>
		<%}else{%>
		     <button type="button" id="add-button" class="add-button float-right" onclick="addNameToUrl();" dependson="add-cugmember-button">
               <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="CUGMEMBER_ADD_CUGMEMBER"/>
             </button>
		<%} %>
		 <button type="button" class="delete-button oTableCugMember_delete-button float-right" onclick="javascript:confirmDelRecords('delmultiple', '<%=deleteCugMembersURL.toString()%>', oTableCugMember,'','','json','deleteItem1','');" style="display: none;">
           <i class="fa-regular fa-trash-can btn-icon"></i> <liferay-ui:message key="CUGMEMBER_DELETE_CUGMEMBER"/>
         </button>
	</actionHTML>
</alepo-datatable:datatable>