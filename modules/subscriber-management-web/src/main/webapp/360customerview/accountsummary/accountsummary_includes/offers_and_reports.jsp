<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page isELIgnored="false"/>
<link rel="stylesheet" type="text/css" href="/wintersky-theme/css/ase/onclick_div.css">
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.DynamicQuery" />
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil" />
<jsp:directive.page import="java.util.List" />
<jsp:directive.page import="com.alepo.product.ase.model.ProvisioningLogs" />
<jsp:directive.page import="com.alepo.product.ase.service.ProvisioningLogsLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.OrderFactoryUtil" />
<jsp:directive.page import="com.alepo.product.ase.model.ProvisioningLogs" />
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<%final Log log = LogFactoryUtil.getLog("offers_and_reports.jsp"); %>



<div class="alepo-block header-style" id="block6" >
	<table width="100%" class="header-style">
		<tr>
			<td align="left">
				<h4>&nbsp;<liferay-ui:message key="CUSTOMER_INSIGHT"/></h4>
			</td>
		</tr>
	</table>
		<div id="report_holder" style="width:100%;">	
		</div>
</div>

<div id="block7" class=" alepo-block">
	<table width="100%" class="header-style">
		<tr>
			<td align="left">
				<h4>&nbsp;<liferay-ui:message key="PROVISIONING_STATUS"/></h4>
			</td>
			<td>
				<a href="javascript: void(0);" onClick="document.getElementById('tab-9').click()">Details</a>
			</td>
		</tr>
	</table>

	<table width="100%" class="OperationTable">
		<tr>		
			<th style="text-align:-webkit-center;" width="60%"><hr><h5><b><liferay-ui:message key="OPERATION_NAME" /></b></h5></th>
			<th style="text-align:-webkit-center;" width="40%"><hr><h5><b><liferay-ui:message key="STATUS" /></b></h5></th>
		</tr>
		<tr>		
			<th width="60%"><hr></th>
			<th width="40%"><hr></th>
		</tr>
		<%
		String query = "select errorCode, operationName from provisioninglogs where userIndex= "+recId+" order by dateOfProvisioning desc " ;
		List list = CustomQueryLocalServiceUtil.queryResultSet(query, 5);
		for(Object obj: list){
		    if(list.size()>0){
			Object[] objArray = (Object[])obj;
			Integer errorCode = (Integer)objArray[0];
			String operationName = (String)objArray[1];
			%>
			<tr>
				<td ><%=operationName %></td>
				<%if(errorCode==0 ){%>
					<td class="tooltip"><img src="/wintersky-theme/images/messages/success.png"><span class="tooltiptext">Success</span></td>
				<%}else if(errorCode == -1){%>	
					<td class="tooltip"><img src="/wintersky-theme/images/messages/alert.png"><span class="tooltiptext">In Progress</span></td>
				<%}else{%>
					<td class="tooltip"><img src="/wintersky-theme/images/messages/error.png"><span class="tooltiptext">Failed</span></td>
				<%} %>
			</tr>		    	
			<%
			}
		  }
		%>
	</table>
</div>
<script>

jQuery.get('${tableauURL}',function(data){
	if(data.includes("TabLeau authentication failed")){
		$('#block6z').css('display','none');
	}
	$("#report_holder").html(data);
});
</script>