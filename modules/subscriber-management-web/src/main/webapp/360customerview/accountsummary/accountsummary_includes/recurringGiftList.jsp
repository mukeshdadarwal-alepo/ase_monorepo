<%@ include file="../../../init.jsp"%>
<%@include file="banktypes.js.jsp" %>

<%
	String userIndex = (String) request.getParameter("recId");
%>

<script type="text/javascript">
	function pushFunction(formId, data){
			data['appFilter']= "table.rgt.gifterSubscriberIndex:<%=userIndex%>";
	}
	// This method moves the "Cancel" button to a new location on the screen
	function moveCancelButton() {
                var dataTableContainer = $('#oTableRecurringGiftTransfer-list');
                var cancelButton = $('.cancel-button.float-right');
                if (dataTableContainer && cancelButton) {
                    dataTableContainer.append(cancelButton);
                }
        }
    jQuery(document).ready(function() {
           moveCancelButton();
    });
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
	hiddenColumnsIndex="4" 
	sortedColumnIndex="0,1,2,3"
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
	<button type="button" class="cancel-button float-right mr-4 mt-4" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
	</button>
	</actionHTML>
	
</alepo-datatable:datatable>
