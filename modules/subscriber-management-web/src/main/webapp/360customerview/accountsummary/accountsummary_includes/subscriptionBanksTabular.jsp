


<style>
.alepo-block table{
	font: 11px "Open Sans",sans-serif
}
</style>
<%
	String identifierName=(String)request.getParameter("identifierName");
	String identifierVal=(String)request.getParameter("identifierVal");
	String recID=(String)request.getParameter("recId");
		
%>

<alepo-datatable:datatable tableIdentifier="oTableServices"
	datatableColumns="
	          table.bi.bankInstanceIndex,
			  table.bt.isSharedBank,
			  table.bt.bankName,
			  table.bt.bankCategory,
			  table.bi.balance,
			  table.bi.creditLimit,
			  table.bi.accumulatedusage,
			  [d]table.bi.validityDate,
			  table.bi.isUnlimitedBank,
			  table.bt.isExternalBank,
			  Adjust"
	pushVariables = "appFilter=table.bi.crmSystemId:${cusPojo.subscriber.subscriberIndex},table.bi.<%=identifierName%>:<%=identifierVal%>"
	queryId="VANILLABANKINSTANCES.LIST"
    languageKeyPrefix=""
    entityClass="<%=BankInstances.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    hidddenColumnsIndex="0,1,3,8,9"
	addVisible="false"
	deleteVisible="false"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	<fnrender columnIndex="2"> 
		if(row['isSharedBank'] == 1) {
			return row['bankName'] + '<img src="<%=ctxPath%>/images/group.png" /> ' ;
		} else {
			return row['bankName'];
		}
	</fnrender>
	<fnrender columnIndex="4"> 
		if(row['isUnlimitedBank'] == 1) {
			return 'Unlimited';
		}else{
			return getValueWithUnit(row['balance'],row['bankCategory']);
		}
	</fnrender>
	<fnrender columnIndex="5"> 
		if(row['isUnlimitedBank'] == 1) {
			return 'Unlimited';
		} else {
			return getValueWithUnit(row['creditLimit'],row['bankCategory']);
		}
	</fnrender>
	<fnrender columnIndex="6"> 
		if(row['isUnlimitedBank'] == 1) {
			return 'Unlimited';
		} else {
			return getValueWithUnit(row['accumulatedusage'],row['bankCategory']);
		}
	</fnrender>
	<fnrender columnIndex="10"> 
		if(row['isUnlimitedBank'] == 1) {
			return  '';
		}else{
			if(row['bankCategory']=='1' && row['isExternalBank']=='1'){
				return '';
			}else{
				return getAdjustmentvalidityURL(row['bankInstanceIndex'],row['isSharedBank']);
			}
		}
	</fnrender>
</alepo-datatable:datatable>
 <script>
 function getAdjustmentvalidityURL(bankInstanceIndex,bankName){
	var adjustmentValidityURL = '';
	<%if(isShowable("bankadjust")) { %>
	adjustmentValidityURL +='<a href="javascript: void(0);"  style="color:#0080C0"  class="bank_adjust" '
	+'onclick=\'modalPopup("<liferay-ui:message key="POST_BANK_CR_DB" />", "${bankAdjustURL }&bankInstanceIndex='+bankInstanceIndex + '" );\'>Allowance</a>';
	<% } %>
	//SER-8470 Validity adjustment link is not visible in CRM 360 view for any bank
	<% if(isShowable("bankadjust") && isShowable("validityadjust")) { %>
	adjustmentValidityURL+=' | ';
	<% } %>
	<%if(isShowable("validityadjust")) { %>
	adjustmentValidityURL+='<a href="javascript: void(0);"  style="color:#0080C0"  class="bank_validity_adjust" '
	+' onclick=\'modalPopup("<liferay-ui:message key="ADJUST_VALIDITY" />", "${bankValidityAdjustURL }&bankName=' +bankName+ '&bankInstanceIndex='+bankInstanceIndex + '" );\'>Validity</a> '
	<% } %>
	return adjustmentValidityURL;	 
 }
 jQuery(document).ready(function(){
 	$('#block4 legend').remove();
 	$('#block4 #oTableServices-table_length').remove();
 	$('#block4 .ColVis').remove();
 });
 </script>