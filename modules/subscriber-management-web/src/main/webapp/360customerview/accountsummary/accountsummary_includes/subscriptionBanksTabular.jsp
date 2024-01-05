<%@page import="com.liferay.portal.kernel.util.ParamUtil"%>
<%@page import="com.alepo.product.ase.model.BankInstances"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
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
    hidddenColumnsIndex="0,1,3,8,9"
	addVisible="false"
	deleteVisible="false">
	<fnrender columnIndex="2"> 
		if(oObj.aData[1] == 1) {
			return oObj.aData[2] + '<img src="<%=ctxPath%>/html/images/group.png" /> ' ;
		} else {
			return oObj.aData[2];
		}
	</fnrender>
	<fnrender columnIndex="4"> 
		if(oObj.aData[8] == 1) {
			return 'Unlimited';
		}else{
			return getValueWithUnit(oObj.aData[4],oObj.aData[3]);
		}
	</fnrender>
	<fnrender columnIndex="5"> 
		if(oObj.aData[8] == 1) {
			return 'Unlimited';
		} else {
			return getValueWithUnit(oObj.aData[5],oObj.aData[3]);
		}
	</fnrender>
	<fnrender columnIndex="6"> 
		if(oObj.aData[8] == 1) {
			return 'Unlimited';
		} else {
			return getValueWithUnit(oObj.aData[6],oObj.aData[3]);
		}
	</fnrender>
	<fnrender columnIndex="10"> 
		if(oObj.aData[8] == 1) {
			return  '';
		}else{
			if(oObj.aData[3]=='1' && oObj.aData[9]=='1'){
				return '';
			}else{
				return getAdjustmentvalidityURL(oObj.aData[0],oObj.aData[1]);
			}
		}
	</fnrender>
</alepo-datatable:datatable>
 <script>
 function getAdjustmentvalidityURL(bankInstanceIndex,bankName){
	var adjustmentValidityURL = '';
	<%if(isShowable("bankadjust")) { %>
	adjustmentValidityURL +='<a href="javascript: void(0);"  style="color:#0080C0"  class="bank_adjust" '
	+'onclick=\'popup("<liferay-ui:message key="POST_BANK_CR_DB" />", "${bankAdjustURL }&bankInstanceIndex='+bankInstanceIndex + '" );\'>Allowance</a>';
	<% } %>
	//SER-8470 Validity adjustment link is not visible in CRM 360 view for any bank
	<% if(isShowable("bankadjust") && isShowable("validityadjust")) { %>
		adjustmentValidityURL+=' | ';
	<% } %>
	<%if(isShowable("validityadjust")) { %>
	adjustmentValidityURL+='<a href="javascript: void(0);"  style="color:#0080C0"  class="bank_validity_adjust" '
	+' onclick=\'popup("<liferay-ui:message key="ADJUST_VALIDITY" />", "${bankValidityAdjustURL }&bankName=' +bankName+ '&bankInstanceIndex='+bankInstanceIndex + '" );\'>Validity</a> '
	<% } %>
	return adjustmentValidityURL;	 
 }
 jQuery(document).ready(function(){
 	$('#block4 legend').remove();
 	$('#block4 #oTableServices-table_length').remove();
 	$('#block4 .ColVis').remove();
 });
 </script>