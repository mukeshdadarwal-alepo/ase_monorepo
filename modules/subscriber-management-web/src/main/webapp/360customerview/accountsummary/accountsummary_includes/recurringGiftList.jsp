<%@ include file="../../../init.jsp"%>
<%@include file="banktypes.js.jsp" %>

<%
	String userIndex = (String) request.getParameter("recId");
%>

<script type="text/javascript">
	function pushFunction(formId, data){
			data['appFilter']= "table.rgt.gifterSubscriberIndex:<%=userIndex%>";
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableRecurringGiftTransfer"	
	datatableColumns="
		table.ur.userId,
		table.scf.configValue,
		table.bts.bankName,
		table.rgt.amountToTransfer,
		table.rgt.unit"
	queryId="recurringgifttransferdetails.list" 	
	languageKeyPrefix="BANKTYPES"
	entityClass="<%=BankTypes.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hidddenColumnsIndex="" 
	sortedColumnIndex="0,1,2,3,4"
	aaSorting="[[ 0, 'desc' ]]"
	addVisible="false"
	beforecallbackfunction="pushFunction"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">	
	<fnrender columnIndex="3">
		 return row['amountToTransfer']+' '+row['unit'];
	</fnrender>	
	<fnrender columnIndex="4">
		return '';
	</fnrender>
	
	<actionHTML>
			<input type="button" class="cancel-button float-right" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
	</actionHTML>
	
</alepo-datatable:datatable>
