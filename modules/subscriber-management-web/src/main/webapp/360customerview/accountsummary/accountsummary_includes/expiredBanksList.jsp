<%@ include file="../../../init.jsp"%>
<%@include file="banktypes.js.jsp" %>
<%
	Log logger=LogFactoryUtil.getLog("expiredServicesList.jsp");
	String userIndex = (String) request.getParameter("recId");
%>

<script type="text/javascript">
function pushFunction(formId, data){
		data['appFilter']= "table.bi.crmSystemId:<%=userIndex%>";
}
// This method moves the "Cancel" button to a new location on the screen
function moveCancelButton() {
            var dataTableContainer = $('#oTableExpiredBanks-list');
            var cancelButton = $('.cancel-button.float-right');
            if (dataTableContainer && cancelButton) {
                dataTableContainer.append(cancelButton);
            }
}
jQuery(document).ready(function() {
       moveCancelButton();
});
</script>

<alepo-datatable:datatable tableIdentifier="oTableExpiredBanks"	
	datatableColumns="
		table.bt.bankName,
		table.bt.isSharedBank,
		table.bt.bankCategory,
		table.bi.balance,
		table.bi.accumulatedusage,
		[d]table.bi.validityDate,
		table.bi.isUnlimitedBank"
	queryId="expiredBanks.list" 	
	languageKeyPrefix="BANKTYPES"
	entityClass="<%=BankTypes.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="2,6" 
	sortedColumnIndex="0,1,2,3,5,6"
	aaSorting="[[ 4, 'desc' ]]"
	addVisible="false"
	beforecallbackfunction="pushFunction"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">	
	<fnrender columnIndex="1">
		if(row['isSharedBank'] == 1) {
			return '<img src="<%=ctxPath%>/images/group.png" />';
		} else {
			return '';
		}
	</fnrender>	
	<fnrender columnIndex="3">
		if((row['isUnlimitedBank'] != null) || (row['isUnlimitedBank'] != '')) {
			if(row['isUnlimitedBank'] == '0') {
					var isNegative = false;
					if((row['balance'] != null) || (row['balance'] != '') || (row['balance'] != 0)) {
							var convertedValue = '';
							var objValue = 0;
							var categoryValue = getCategoryValue(row['bankCategory']);
							objValue = parseFloat(row['balance']);
							if(parseFloat(objValue) < 0) {
								isNegative = true;
								objValue = parseFloat(objValue) * (-1);
							}
							convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(objValue));
							var unitValue1 = getBankTypeUnitAndValue(categoryValue);
							var unitValue=unitValue1[0];
							if(row['bankCategory'] == '1') {
								return objValue;
							}
							if(isNegative == true) {
								return '-'+convertedValue + ' ' +unitValue;
							} else {
								return convertedValue + ' ' +unitValue;
							}
					} else {
							return '0';
					}
			} else if (row['isUnlimitedBank'] == '1'){
				return 'Unlimited';
			}
		} else {
			return '';
		}
	</fnrender>
	<fnrender columnIndex="4">
		if((row['isUnlimitedBank'] != null) || (row['isUnlimitedBank'] != '')) {
			if(row['isUnlimitedBank'] == '0') {
				var isNegative = false;
				if((row['accumulatedusage'] != null) || (row['accumulatedusage'] != '') || (row['accumulatedusage'] != 0)) {
					var convertedValue = '';
					var objValue = 0;
					var categoryValue = getCategoryValue(row['bankCategory']);
					objValue = parseFloat(row['accumulatedusage']);
					if(parseFloat(objValue) < 0) {
						isNegative = true;
						objValue = parseFloat(objValue) * (-1);
					}
					convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(objValue));
					var unitValue1 = getBankTypeUnitAndValue(categoryValue);
					var unitValue=unitValue1[0];
					if(row['bankCategory'] == '1') {
						return objValue;
					}
					if(isNegative == true) {
						return '-'+convertedValue + ' ' +unitValue;
					} else {
						return convertedValue + ' ' +unitValue;
					}
				} else {
					return '0';
				}
			} else if (row['isUnlimitedBank'] == '1'){
				return 'Unlimited';
			}
		} else {
			return '';
		}	
	</fnrender>
	<fnrender columnIndex="5">
		return toDateTimeFormat(row['validityDate']);
	</fnrender>
	
	<actionHTML>
		<button type="button" class="cancel-button float-right mr-4 mt-4" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>
	</actionHTML>
	
</alepo-datatable:datatable>
