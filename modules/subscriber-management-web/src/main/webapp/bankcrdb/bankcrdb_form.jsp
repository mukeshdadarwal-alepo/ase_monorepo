<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.rc.model.BankTypes" %>
<%@page import="com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil" %>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" %>
<%
	Map<String, String> bankCategoryMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
	String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan");
	boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
	
	long userIndex_crdb = 0L;
	String bankTypeIndex = "";
	String bankName = "";
	long bankInstanceIndex = 0L;
	BankTypes bankTypessRecord = null;
	AffiliateAllowances affiliateAllowanceRecord = null;
	BankInstances bankInstanceRecord = null;
	Subscriber user_crdb = null;
	String user_Id = null;
	String identifierName=ParamUtil.getString(request, "identifierName");
	String identifierValue=ParamUtil.getString(request, "identifierValue");
	boolean disableDebit=ParamUtil.getBoolean(request, "disableDebit");
 
	PortletURL actionURLajx = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	actionURLajx.setWindowState(LiferayWindowState.POP_UP);
	actionURLajx.setParameter("mvcPath", "/bankcrdb/bankcrdb_view.jsp");
	actionURLajx.setParameter("CMD", "ajaxcallaction");	

	boolean isAffiliate = false;
	
	String mode = (String)request.getParameter("CMD");

	if( request.getParameter("userIndex")!=null &&  !request.getParameter("userIndex").equals("")){

		userIndex_crdb = GetterUtil.getLong(request.getParameter("userIndex"));
		user_crdb = SubscriberLocalServiceUtil.getSubscriber(userIndex_crdb);
		user_Id = user_crdb.getSubscriberId();
		isAffiliate = user_crdb.getIsAffiliate();
		
		bankInstanceIndex = GetterUtil.getLong(request.getParameter("bankInstanceIndex"));
		if (isAffiliate && !isAssociateAffiliateWithPlan) {
			affiliateAllowanceRecord = AffiliateAllowancesLocalServiceUtil.getAffiliateAllowances(bankInstanceIndex);
			if (affiliateAllowanceRecord != null) {
			  bankTypessRecord = BankTypesLocalServiceUtil.getBankTypes(
					affiliateAllowanceRecord.getBankTypeIndex()
			   );
			}
	} else {
			bankInstanceRecord = BankInstancesLocalServiceUtil.getBankInstances(bankInstanceIndex);
			if (bankInstanceRecord != null) {
			  bankTypessRecord = BankTypesLocalServiceUtil.getBankTypes(
					bankInstanceRecord.getBankTypeIndex()
			  );
			}
	}
		actionURL.setParameter("bankInstanceIndex", String.valueOf(bankInstanceIndex));
	}

	if(isAffiliate && !isAssociateAffiliateWithPlan){
		actionURL.setParameter("ENTITY", AffiliateAllowances.class.getName());
		actionURL.setParameter("CMD", "adjustBankForAffiliate");
	} else{
		actionURL.setParameter("ENTITY", BankInstances.class.getName());
		actionURL.setParameter("CMD", "adjustBank");
	}
	
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
			makeAjaxSubmit('alepo-bankcrdb-fm', false, true);
		
		$('#cancel-button').click(function(){
			window.parent.location.reload();
			Liferay.Popup.close(this);
		});

		setBankTypeValues();
	});


	function onSuccessExecute(data){
		//$('#cancel-button').click();
		$('#reload-account-summary').click();
		$('.update-button').hide();
	}
	
	function setBankTypeValues() {
		var bankCategory = '<%=bankTypessRecord.getBankCategory()%>';
		var categoryValue = getCategoryValue(bankCategory);
		var unitValue = getBankTypeUnitAndValue(categoryValue);
		var bankName = '<%=bankTypessRecord.getBankName()%>';
   
		$("label[for=bankName]").html(bankName + " " + unitValue[0]);
		$("#bankBalance").val(unitValue[1]);

		<%if(isAffiliate && !isAssociateAffiliateWithPlan) {%>
            $("#balance").val(parseFloat('<%=affiliateAllowanceRecord.getBalance()%>'));
        <%} else {%>
            $("#balance").val(parseFloat('<%=bankInstanceRecord.getBalance()%>'));
        <%}%>
	}

	function onChangeBigUnitToSmallUnit() {
		var bankCategory = '<%=bankTypessRecord.getBankCategory()%>';

		<%if(isAffiliate && !isAssociateAffiliateWithPlan) {%>
            var defaultValue = '<%=affiliateAllowanceRecord.getBalance()%>';
        <%} else {%>
            var defaultValue = '<%=bankInstanceRecord.getBalance()%>';
        <%}%>
		
		var categoryValue = getCategoryValue(bankCategory);
		var changeValue = $("#bankBalance").val();
		var convertedChangeValue = convertBigUnitToSmallUnit(categoryValue, changeValue);
		var transactionType = $("#transactionType").val();
		
		$("#transactionValue").val(parseFloat(convertedChangeValue));
		if(transactionType == "Credit") {
			convertedChangeValue = parseFloat(defaultValue) + parseFloat(convertedChangeValue);
		} else {
			convertedChangeValue = parseFloat(defaultValue) - parseFloat(convertedChangeValue);
		}
		$("#balance").val(parseFloat(convertedChangeValue));
	}

	function chkValidity(){
		<%if(isAffiliate && !isAssociateAffiliateWithPlan) {%>
            var defaultValue = '<%=affiliateAllowanceRecord.getBalance()%>';
            var totalLimit = '<%=(affiliateAllowanceRecord.getBalance()+affiliateAllowanceRecord.getCreditLimit())%>';
        <%}else {%>
            var defaultValue = '<%=bankInstanceRecord.getBalance()%>';
            var totalLimit = '<%=(bankInstanceRecord.getBalance()+bankInstanceRecord.getCreditLimit())%>';
        <%}%>
		
		var bankCategory = '<%=bankTypessRecord.getBankCategory()%>';
		var categoryValue = getCategoryValue(bankCategory);
		var changeValue = $("#bankBalance").val();
		var convertedChangeValue = convertBigUnitToSmallUnit(categoryValue, changeValue);
		var transactionType = $("#transactionType").val();
		
		$("#transactionValue").val(parseFloat(convertedChangeValue));
		if(transactionType == "Credit") {
			convertedChangeValue = parseFloat(defaultValue) + parseFloat(convertedChangeValue);
			$("#balance").val(parseFloat(convertedChangeValue));
			return true;
		} else {
			if(parseFloat(convertedChangeValue) > parseFloat(totalLimit)) {
				if(confirm('<liferay-ui:message key="BALANCE_GOING_NEGATIVE"/>')){
					convertedChangeValue = parseFloat(defaultValue) - parseFloat(convertedChangeValue);
					$("#balance").val(parseFloat(convertedChangeValue));
					return true;
				}else{
					return false;
				}	
			}else{
				convertedChangeValue = parseFloat(defaultValue) - parseFloat(convertedChangeValue);
				$("#balance").val(parseFloat(convertedChangeValue));
				return true;
			}
		}
	}
</script>

<div class="container-fluid">
        <form id="alepo-bankcrdb-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
                <div id="DataContainer" style="display : none;"><%=session.getAttribute("status")%></div>
                <input type="hidden" name="<portlet:namespace/><%=identifierName %>" value="<%=identifierValue %>" />
                <div class="row px-4 taglib-search-iterator">
                    <div class="col-md-6 pb-2">
                        <div class="row">
                            <label class="mr-5"><liferay-ui:message key="USER_ID" /></label>
                            <b><%=user_Id %></b>
                            <input type="hidden" name="<portlet:namespace/>crmSystemId" value="<%=userIndex_crdb %>" class="" id="crmSystemId"/>
                            <input type="hidden" name="<portlet:namespace/>subscriberId" value="<%=user_crdb.getSubscriberId() %>" />
                        </div>
                    </div>
                    <div class="col-md-6 pb-2">
                        <div class="row">
                            <label class="mr-4"><liferay-ui:message key="BANK_NAME" /></label>
                            <b for="bankName"><%=bankTypessRecord.getBankName() %></b>
                            <input type="hidden" name="<portlet:namespace/>BankName" value="<%=bankTypessRecord.getBankName() %>"/>
                            <input type="hidden" name="<portlet:namespace/>bankTypeIndex" value="<%=bankTypessRecord.getBankTypeIndex() %>" class=""   id="bankTypeIndex"/>
                        </div>
                    </div>
                    <div class="col-md-6 pb-2">
                        <div class="row">
                        	<label><liferay-ui:message key="TRANSACTION_TYPE"/></label>
                        </div>
                        <div class="row">
                            <select id="transactionType" name="<portlet:namespace/>transactionType" class=""   >
                                <option value="Credit">Credit</option>
                                <%if(!disableDebit){%>
                                    <option value="Debit">Debit</option>
                                <%}%>
                            </select>
                        </div>
                    </div>
                    <div class="col-md-6 pb-2">
                        <div class="row">
                            <label><liferay-ui:message key="TRANSACTION_VALUE"/> <font color="red">*</font></label>
                        </div>
                        <div class="row">
                            <%if(bankTypessRecord.getBankCategory()==1){%>
                                <input type="text" name="<portlet:namespace/>btest" class="required RegularExpression" expression="^[0-9\\.]*$"  id="bankBalance" />
                            <%}else{%>
                                <input type="text" name="<portlet:namespace/>btest" class="required RegularExpression" expression="^[0-9\\.:]*$" id="bankBalance" />
                            <%}%>
                            <input type="hidden" name="<portlet:namespace/>balance" id="balance" class="" />
                            <input type="hidden" name="<portlet:namespace/>transactionValue" id="transactionValue" class="" />
                        </div>
                    </div>
                    <div class="col-md-6 pb-2">
                        <div class="row">
                            <label><liferay-ui:message key="COMMENTS" />	<font color="red">*</font></label>
                        </div>
                        <div class="row">
                            <textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
                        </div>
                    </div>
                </div>
            <div class="actions alepo-card-footer p-3 mx-2">
                <input id="update-button" class="update-button" type="submit" onclick="return chkValidity()" value="<liferay-ui:message key="UPDATE" />" />
                <input id="cancel-button" class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);" />
            </div>
        </form>
    </div>
