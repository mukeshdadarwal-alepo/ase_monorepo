<jsp:directive.page isELIgnored="false"/>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.liferay.portal.kernel.util.ParamUtil"%>
<%@page import="com.alepo.product.ase.model.BankInstances"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@ include file="../../init.jsp"%>
<%@include file="../accountsummary/accountsummary_includes/banktypes.js.jsp" %>
<style>
.alepo-block table{
	font: 11px "Open Sans",sans-serif
}
</style>
<%
	String identifierName=(String)request.getParameter("identifierName");
	String identifierVal=(String)request.getParameter("identifierVal");
	String subscriberIndex=ParamUtil.getString(request, "subscriberIndex");
	String subscriberId=ParamUtil.getString(request, "subscriberId");
	
	StringBuffer extraFilterbuffer=new StringBuffer();
	if(StringUtils.isNotEmpty(subscriberIndex) ){
	    extraFilterbuffer.append("table.bi.crmSystemId:"+subscriberIndex+",");
	}
	if(StringUtils.isNotEmpty(identifierName) && StringUtils.isNotEmpty(identifierVal)){
	    extraFilterbuffer.append("table.bi."+identifierName+":"+identifierVal+",");
	}
	String extraFilter=extraFilterbuffer.deleteCharAt(extraFilterbuffer.length()-1).toString();
	request.setAttribute("extraFilter", extraFilter);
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
	pushVariables = "appFilter=${extraFilter}"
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
<liferay-portlet:renderURL windowState="exclusive" varImpl="bankAdjustURL">
	<portlet:param name="struts_action" value="/ase/bankcrdb_action" />
	<portlet:param name="CMD" value="form" />
	<portlet:param name="from360" value="from360" />
	<portlet:param name="userIndex" value="<%=subscriberIndex %>" />
</liferay-portlet:renderURL>
<liferay-portlet:renderURL var="bankValidityAdjustURL" windowState="pop_up" plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"useraccumulatedays_WAR_billing5231")%>'  
	portletName="useraccumulatedays_WAR_billing5231">
	<liferay-portlet:param name="struts_action" value="/ase/useraccumulatedays_action" />
	<liferay-portlet:param name="userId" value="<%=subscriberId %>"/>
	<liferay-portlet:param name="ENTITY" value="<%=UserAccumulateDays.class.getName()%>"/>
	<liferay-portlet:param name="from360" value="from360"/>
	<liferay-portlet:param name="CMD" value="form"/>
</liferay-portlet:renderURL >	
 <script>
 function getAdjustmentvalidityURL(bankInstanceIndex,bankName){
	var adjustmentValidityURL = '';
	<%if(isShowable("bankadjust")) { %>
	adjustmentValidityURL +='<a href="javascript: void(0);"  style="color:#0080C0"  class="bank_adjust" '
	+'onclick=\'popup("<liferay-ui:message key="POST_BANK_CR_DB" />", "<%=bankAdjustURL%>&bankInstanceIndex='+bankInstanceIndex + '" );\'>Allowance</a>';
	<% } %>
	<% if(isShowable("bankadjust") && isShowable("validityadjust")) { %>
		adjustmentValidityURL+=' | ';
	<% } %>
	<%if(isShowable("validityadjust")) { %>
	adjustmentValidityURL+='<a href="javascript: void(0);"  style="color:#0080C0"  class="bank_validity_adjust" '
	+' onclick=\'popup("<liferay-ui:message key="ADJUST_VALIDITY" />", "<%=bankValidityAdjustURL%>&bankName=' +bankName+ '&bankInstanceIndex='+bankInstanceIndex + '" );\'>Validity</a> '
	<% } %>
	return adjustmentValidityURL;	 
 }
 </script>
 <style>
 #subscriberallowances legend{
  display: none;
}
 </style>