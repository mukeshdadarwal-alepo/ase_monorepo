


































<%@include file="banktypes.js.jsp" %>

<%
	PortletURL showxpiredBanks = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	showxpiredBanks.setParameter("mvcPath", "/360customerview/view.jsp");
	showxpiredBanks.setParameter("CMD", "ShowExpiredBanks"); 
	showxpiredBanks.setWindowState(LiferayWindowState.POP_UP);
	showxpiredBanks.setParameter("recId", recId);
	
	PortletURL recurringGift = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	recurringGift.setParameter("mvcPath", "/360customerview/view.jsp");
	recurringGift.setParameter("CMD", "RecurringGift"); 
	recurringGift.setWindowState(LiferayWindowState.POP_UP);
	recurringGift.setParameter("recId", recId);
	
	String userId1 = String.valueOf(subscriber.getSubscriberIndex());
	String userName = String.valueOf(subscriber.getSubscriberId());
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = constantsMap.get("CurrencySymbol");
    
	Map<String, String> creditTransferConfigMap = ConfUtil.getInstance().getKeyValues("[CreditTransfer]", "admin.conf");
	
    PortletURL editBankURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editBankURL.setParameter("mvcPath", "/bankcrdb/bankcrdb_view.jsp");
    editBankURL.setParameter("CMD", "form");
    editBankURL.setParameter("from360", "from360");
    editBankURL.setParameter("userId", userId1);
    editBankURL.setParameter("bankInstanceIndex", "bankInstanceValue");
    
    PortletURL editBankStatementURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editBankStatementURL.setParameter("mvcPath", "/bankcrdbview/bankcrdbview_list.jsp");
    editBankStatementURL.setParameter("CMD","list");
    editBankStatementURL.setParameter("from360","from360");
    editBankStatementURL.setParameter("userId",userName);
    editBankStatementURL.setParameter("userType","1");
    editBankStatementURL.setParameter("bankName","bankTypeVal");
    
    PortletURL editWalletURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editWalletURL.setParameter("mvcPath", "/bankcrdb/bankcrdb_view.jsp");
    editWalletURL.setParameter("CMD", "form");
    editWalletURL.setParameter("from360", "from360");
    editWalletURL.setParameter("userId", userId1);
    editWalletURL.setParameter("bankInstanceIndex", "bankInstanceValue");
    
    PortletURL editWalletStatementURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editWalletStatementURL.setParameter("mvcPath", "/bankcrdb/bankcrdb_view.jsp");
    editWalletStatementURL.setParameter("CMD", "view");
    editWalletStatementURL.setParameter("from360", "from360");
    editWalletStatementURL.setParameter("userId", userName);
    editWalletStatementURL.setParameter("userType", "1");
    
    
    boolean isRewardPolicyDefine=RewardPointPoliciesLocalServiceUtil.isRewardPointPolicyDefine(subscriber.getProductIndex());
    int maxPaymentDebt = 0;
    double userBonusPoints = 0;
    BillingPolicy billingPolicy =  BillingPolicyLocalServiceUtil.getBillingPolicy(Long.valueOf(subscriber.getBillingPolicyIndex()));
	maxPaymentDebt = billingPolicy.getMaxPaymentDebt();
    PortletURL creditTransferURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    creditTransferURL.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
    creditTransferURL.setParameter("CMD", "creditTransfer");
    creditTransferURL.setWindowState(LiferayWindowState.POP_UP);
    creditTransferURL.setParameter("userId", subscriber.getSubscriberId());
	
    PortletURL creditTransferHistoryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    creditTransferHistoryURL.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
    creditTransferHistoryURL.setParameter("CMD", "creditTransferHistory");
    creditTransferHistoryURL.setWindowState(LiferayWindowState.POP_UP);
    creditTransferHistoryURL.setParameter("sourceUserId", subscriber.getSubscriberId());
    
    PortletURL redeemURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    redeemURL.setParameter("mvcPath","/ase/pointsredemption_action");
    redeemURL.setParameter("CMD","pointsredemption");
    redeemURL.setWindowState(LiferayWindowState.POP_UP);
    redeemURL.setParameter("userId",subscriber.getSubscriberId());
    redeemURL.setParameter("bankInstanceValue","bankInstanceValue");
	    
    PortletURL redeemHistoryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    redeemHistoryURL.setParameter("mvcPath","/ase/pointsredemption_action");
    redeemHistoryURL.setParameter("CMD","pointsredemptionhistory");
    redeemHistoryURL.setWindowState(LiferayWindowState.POP_UP);
    redeemHistoryURL.setParameter("userIndex",String.valueOf(subscriber.getSubscriberIndex()));
	redeemHistoryURL.setParameter("from360", "from360");
    
	long plidPost=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231");
	long plidValInv=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"viewinvoice_WAR_billing5231");
	long plidValBalanceAdjustment=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"ManualBilling_WAR_billing5231");
	long plidValRewardStatement=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"rewardPointStatement_WAR_subscribermanagement5231");
	String pName1 = "viewinvoice_WAR_billing5231";
	
	PortletURL viewInvoiceURL = new PortletURLImpl(request, pName1, plidValInv, PortletRequest.RENDER_PHASE);
	viewInvoiceURL.setWindowState(LiferayWindowState.POP_UP);
	viewInvoiceURL.setParameter("mvcPath", "/viewinvoice/view.jsp");
	viewInvoiceURL.setParameter("userId",userId);
	viewInvoiceURL.setParameter("userType","1");
	viewInvoiceURL.setParameter("from360", "from360");
	viewInvoiceURL.setParameter("userIndex", recId);
	
    String totalBalance = "0";
    String userstotalbalance = "";
    Map<String, String> billingMap = ConfUtil.getInstance().getKeyValues("[ExternalSystems]", "admin.conf");
    Boolean externalChargingEnable = billingMap.get("Enable External Charging").equals("1") ? true : false;
    Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf");
    if (!externalChargingEnable)
    {
		double userTotalBalance = subscriber.getUserPaymentBalance();// + SubscriberLocalServiceImpl.getBankCost(subscriber.getSubscriberIndex());
	    DecimalFormat df = new DecimalFormat(currencySymbolMap.get(currencySymbolMap.get("currencyFormat")));
	    totalBalance = df.format(userTotalBalance);
	    userstotalbalance = currencySymbol + " " + totalBalance + "/" + maxPaymentDebt;
    }
   
    SimpleDateFormat formattor = new SimpleDateFormat("MMMMM dd,yyyy k:m:ss");
    String javascriptDate = formattor.format(new Date());
    int countColumn = 0;
    int countColumns = 1;
%>

<script type="text/javascript">
	function createAdjustLink(bankInstanceId)
	{
		var url='<%=editBankURL%>';
		url = url.replace("bankInstanceValue", bankInstanceId);
		modalPopup('<liferay-ui:message key="POST_BANK_CR_DB" />', url);
		return url;
	}

	function createStatementLink(bankInstanceId)
	{
		var url='<%=editBankStatementURL%>';
		url=url.replace('bankTypeVal',encodeURI(bankInstanceId));
		modalPopup('<liferay-ui:message key="VIEW_BANK_CR_DB" />', url);
		return url;
	}
	
	function createRedeemLink(bankInstanceId)
	{
		var url='<%=redeemURL%>';
		url = url.replace("bankInstanceValue", bankInstanceId);
		modalPopup('<liferay-ui:message key="BONUSPOINTSREDMPTION" />', url);
		return url;
	}
	
	function createWalletAdjustLink(bankInstanceId) 
	{
		var url='<%=editWalletURL%>';
		url = url.replace("bankInstanceValue", bankInstanceId);
		modalPopup('<liferay-ui:message key="POST_BALANCE_CR_DB" />', url);
		return url;
	}

	function createWalletStatementLink(bankInstanceId) 
	{
		var url='<%=editWalletStatementURL%>';
		url = url.replace("bankInstanceValue", bankInstanceId);
		modalPopup('<liferay-ui:message key="VIEW_BALANCE_CR_DB" />', url);
		return url;
	}

	function validateCreditTransferHistory()
	{
		modalPopup('<liferay-ui:message key="POPUP_CREDIT_TRANSFER_HISTORY"/>', '<%=creditTransferHistoryURL.toString()%>');
		return true;
	}
	
	function getIndex(columns, column, index)
	{
		var returnindex = index - (parseInt(columns) - parseInt(column));
		return returnindex;
	}
	
	function createValidityAdjustLink(bankName)
	{
		var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("POP_UP");
		urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "useraccumulatedays_WAR_billing5231")%>');
		urledit.setPortletId('useraccumulatedays_WAR_billing5231');
		urledit.setParameter("CMD","form");
		urledit.setPortletMode("view");
		urledit.setParameter("mvcPath", "/useraccumulatedays/useraccumulatedays_form.jsp");
		urledit.setParameter("ENTITY",'<%=UserAccumulateDays.class.getName()%>');
		urledit.setParameter("userId","<%=userId%>");
		urledit.setParameter("bankName",bankName);
		var localizedLang = '<liferay-ui:message key="ADJUST_VALIDITY" />';
		modalPopup(localizedLang, urledit.toString());
	}
	
	
	function createValidityStatementLink(bankName)
	{
		var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("POP_UP");
		urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "useraccumulatedays_WAR_billing5231")%>');
		urledit.setPortletId('useraccumulatedays_WAR_billing5231');
		urledit.setParameter("CMD","view");
		urledit.setPortletMode("view");
		urledit.setParameter("mvcPath", "/useraccumulatedays/useraccumulatedays_form.jsp");
		urledit.setParameter("ENTITY",'<%=UserAccumulateDays.class.getName()%>');
		urledit.setParameter("userId","<%=userId%>");
		urledit.setParameter("bankName",bankName);
		var localizedLang = '<liferay-ui:message key="ADJUST_VALIDITY" />';
		modalPopup(localizedLang, urledit.toString());
		return false;
	}
	
</script>

<liferay-portlet:renderURL var="viewPayments" windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"payments_WAR_ase5231")%>'  
	portletName="payments_WAR_ase5231">
	<liferay-portlet:param name="mvcPath" value="/ase/payments_view" />
	<liferay-portlet:param name="userId" value="<%=userId%>"/>
	<liferay-portlet:param name="from360" value="from360"/>
	<liferay-portlet:param name="CMD" value="view"/>
</liferay-portlet:renderURL >


<liferay-portlet:renderURL var="viewTotalTransaction" windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"viewtransactions_WAR_ase5231")%>' 
	portletName="viewtransactions_WAR_ase5231">
	<liferay-portlet:param name="mvcPath" value="/ase/viewtransactions_view" />
	<liferay-portlet:param name="userId" value="<%=userId%>"/>
	<liferay-portlet:param name="CMD" value="view"/>
</liferay-portlet:renderURL >


<script type="text/javascript">
	var oTablebankInstances;
	var count =  parseInt('0');
	var dafaultCurrencySymbol = '<%=currencySymbol%>';
	jQuery(document).ready(function() 
	{
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTablebankInstances = jQuery('#alepo-bankInstances-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "processorType",    "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",		  "value": "vanillabankinstances.list"},
						{ "name": "searchColumns", 	  "value": 'table.bi.crmSystemId'},
						{ "name": "searchValues", 	  "value": '<%=userId1%>'},
						{ "name": "DISPLAY_ALL", 	  "value": 'true'},
						{ "name": "searchConditions", "value": 'eq'}
				);
				$.ajax( {
					"dataType": 'json',
					"type": "POST",
					"url": sSource,
					"data": aoData,
					"success": function (json) {
						fnCallback(json);
					}
				});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'rRt',
			"bAutoWidth": false,
			"iDisplayLength" : 50,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.bi.bankInstanceIndex", "bVisible": false, "bSortable": false , "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
								{"sName" : "table.bt.isSharedBank", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
										if(row[getIndex('<%=countColumns%>','<%=countColumn%>',1)] == 1) {
											return '<img src="<%=ctxPath%>/images/group.png" />';
										} else {
											return '';
										}
									}
								},<%countColumns++;%>
								{"sName" : "table.bt.bankName", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
								{"sName" : "table.bt.bankCategory", "bVisible": false, "bSortable": false , "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
								{"sName" : "table.bi.balance", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
										if((row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] != null) || (row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] != "")) {
											if(row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] == "0") {
												var isNegative = false;
												if((row[getIndex('<%=countColumns%>','<%=countColumn%>',4)] != null) || (row[getIndex('<%=countColumns%>','<%=countColumn%>',4)] != "") || (row[getIndex('<%=countColumns%>','<%=countColumn%>',4)] != 0)) {
													var convertedValue = "";
													var objValue = 0;
													var categoryValue = getCategoryValue(row[getIndex('<%=countColumns%>','<%=countColumn%>',3)]);
													objValue = parseFloat(row[getIndex('<%=countColumns%>','<%=countColumn%>',4)]);
													objValue=Math.floor(objValue);
													if(parseFloat(objValue) < 0) {
														isNegative = true;
														objValue = parseFloat(objValue) * (-1);
													}
													convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(objValue));
													var unitValue = getBankTypeUnitAndValue(categoryValue)[0];
													if(isNegative == true) {
													   
														return "-"+convertedValue + " " +unitValue;
													} else {
														return convertedValue + " " +unitValue;
													}
												} else {
													return "0";
												}
											} else if (row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] == "1"){
												return "Unlimited";
											}
										} else {
											return "";
										}
									}
								},<%countColumns++;%>	
								{"sName" : "table.CAST(bi.creditLimit AS CHAR CHARACTER SET utf8)", "bVisible": true, "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
									if((row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] != null) || (row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] != "")) {
										if(row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] == "0") {
											var isNegative = false;
											if((row[getIndex('<%=countColumns%>','<%=countColumn%>',5)] != null) || (row[getIndex('<%=countColumns%>','<%=countColumn%>',5)] != "") || (row[getIndex('<%=countColumns%>','<%=countColumn%>',5)] != 0)) {
												var convertedValue = "";
												var objValue = 0;
												var categoryValue = getCategoryValue(row[getIndex('<%=countColumns%>','<%=countColumn%>',3)]);
												objValue = parseFloat(row[getIndex('<%=countColumns%>','<%=countColumn%>',5)]);
												objValue=Math.floor(objValue);
												if(parseFloat(objValue) < 0) {
													isNegative = true;
													objValue = parseFloat(objValue) * (-1);
												}
												convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(objValue));
												var unitValue = getBankTypeUnitAndValue(categoryValue)[0];
												if(isNegative == true) {
												   
													return "-"+convertedValue + " " +unitValue;
												} else {
													return convertedValue + " " +unitValue;
												}
											} else {
												return "0";
											}
										} else if (row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] == "1"){
											return "Unlimited";
										}
									} else {
										return "";
									}
								}
							},<%countColumns++;%>	
								{"sName" : "table.bi.accumulatedusage", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
										if((row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] != null) || (row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] != "")) {
											if(row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] == "0") {
												var isNegative = false;
												if((row[getIndex('<%=countColumns%>','<%=countColumn%>',6)] != null) || (row[getIndex('<%=countColumns%>','<%=countColumn%>',6)] != "") || (row[getIndex('<%=countColumns%>','<%=countColumn%>',6)] != 0)) {
													var convertedValue = "";
													var objValue = 0;
													var categoryValue = getCategoryValue(row[getIndex('<%=countColumns%>','<%=countColumn%>',3)]);
													objValue = parseFloat(row[getIndex('<%=countColumns%>','<%=countColumn%>',6)]);
													if(parseFloat(objValue) < 0) {
														isNegative = true;
														objValue = parseFloat(objValue) * (-1);
													}
													convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(objValue));
													var unitValue = getBankTypeUnitAndValue(categoryValue)[0];
													if(isNegative == true) {
														return "-"+convertedValue + " " +unitValue;
													} else {
														return convertedValue + " " +unitValue;
													}
												} else {
													return "0";
												}
											} else if (row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] == "1"){
												return "Unlimited";
											}
										} else {
											return "";
										}
									}
								},<%countColumns++;%>
								{"sName" : "[d]table.bi.validityDate", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
									 	return toDateTimeFormat((row[getIndex('<%=countColumns%>','<%=countColumn%>',7)]));
									}
								},<%countColumns++;%>
								{"sName" : "label" , "bSortable": false, "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
										var currentDate = new Date('<%=javascriptDate%>');
										var targetDate = new Date((row[getIndex('<%=countColumns%>','<%=countColumn%>',7)]));
											if((row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] != null) || (row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] != "")) {
												if(row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] == "0") {
													if(row[getIndex('<%=countColumns%>','<%=countColumn%>',3)] == '1') {
														if(row[getIndex('<%=countColumns%>','<%=countColumn%>', 10)] != '1') {
															return '<a href="javascript: ;;" class="adjust" onclick=createWalletAdjustLink("'+row[0]+'") >Adjust</a>/' + '' + '<a href="javascript: void(0);" class="statement" onclick="javascript:createStatementLink(\''+row[2]+'\')" >Statement</a>';
															
														} else {
															return "";
														}
													}
													else if(row[getIndex('<%=countColumns%>','<%=countColumn%>',3)] == '8') {
														return '<a href="javascript: ;;" class="adjust" onclick=createAdjustLink("'+row[0]+'") >Adjust</a>/' + '' + '<a href="javascript: void(0);" class="statement" onclick="javascript:createStatementLink(\''+row[2]+'\')">Statement</a>/';
														
													}
													 else 
													{
														return '<a href="javascript: ;;" class="adjust" onclick=createAdjustLink("'+row[0]+'") >Adjust</a>/' + '' + '<a href="javascript: void(0);" class="statement" onclick="javascript:createStatementLink(\''+row[2]+'\')">Statement</a>';
														
													}
												} else if (row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] == "1"){
													return "";
												}
											} else {
												return "";
											}
									 	
										 	if(row[getIndex('<%=countColumns%>','<%=countColumn%>',9)] == "0") {
												if(row[getIndex('<%=countColumns%>','<%=countColumn%>',3)] == '1') {
													if(row[getIndex('<%=countColumns%>','<%=countColumn%>', 10)] != '1') {
														return '<a href="javascript: void(0);" class="statement" onclick="javascript:createStatementLink(\''+row[2]+'\')" style="display:none" > Statement</a>';
														
													} else {
														return "";
													}
												} else {
													return '<a href="javascript: void(0);" class="statement" onclick="javascript:createStatementLink(\''+row[2]+'\')"> Statement</a>';
													
												}
											}
											else
											{
												return "";
											}
										
									}
								},<%countColumns++;%>
								{"sName" : "table.bi.isUnlimitedBank", "bVisible": false, "bSortable": true , "aTargets": [<%=countColumn++%>]
									},<%countColumns++;%>
								{"sName" : "table.bt.isExternalBank", "bVisible": false, "bSortable": true , "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
								{"sName" : "label1" , "bSortable": false, "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
										return  '<a href="javascript: ;;" class="adjust" onclick="javascript:createValidityAdjustLink(\''+row[2]+'\')">Adjust</a>/' + '' + '<a href="javascript: void(0);" class="statement" onclick="javascript:createValidityStatementLink(\''+row[2]+'\')">Statement</a>';
									}
								}<%countColumns++;%>
								
							]
		});
		
		isExternalChargingEnable();
	});
	function onSuccessExecute(data){
		count =  parseInt('0');
		oTablebankInstances.draw(true);
	}
	
	function isExternalChargingEnable()
	{
		var externalChargingEnable = '<%=externalChargingEnable%>';
		var userId = '<%=userId%>';
		if(externalChargingEnable == 'true')
		{
			$.ajax({
				type: 'POST',
				url:  '<%=ctxPath%>/360customerview/accountsummary/accountsummary_includes/getUserBalance.jsp?userid='+userId, 
				dataType: 'json',
				async: false,
				success: function(data) 
				{
					try
					{
						var userBalance = data.usersTotalBalance;
						$("label[for=userTotalBalance]").html(userBalance);
					}
					catch(err)
					{}
				},
				error: function(error, data)
				{}
			});
		}
	}
	
	
</script>
<div class="content-tab">
	<h2><label><liferay-ui:message key="BILL_BALANCES_AND_BANK"/></label></h2> 
	<table id="alepo-bankInstancesTotalBalance-table" class="display">
		<alepo-core:tr>
			<alepo-core:td nowrap="nowrap">
				<label><liferay-ui:message key="TOTAL_BALANCE"/></label>&nbsp;&nbsp;&nbsp;
				<label for="userTotalBalance"><%=currencySymbol+" "+totalBalance + "/" +maxPaymentDebt %></label>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td nowrap="nowrap">
			<%	if(subscriberDetail.getMbrUserIndex() == 0 && subscriber.getAccountStatus() != 6) { %>					
							<a href="javascript: void(0);" class="postPayment" onClick="modalPopup('<liferay-ui:message key="POST_PAYMENT"/>', '<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidPost%>" 
								portletName="customerview_WAR_subscribermanagement5231">
								<liferay-portlet:param name="mvcPath" value="/ase/postpayment_action" />
								<liferay-portlet:param name="recId" value="<%=recId%>"/>
								<liferay-portlet:param name="CMD" value="form"/>
								<liferay-portlet:param name="autoRenew" value="1"/>
								<liferay-portlet:param name="userId" value="<%=userId%>"/>
								<liferay-portlet:param name="userType" value="1"/>
								</liferay-portlet:renderURL >');  return false;">
								<liferay-ui:message key="POSTPAYMENTS"/>
							</a> &nbsp;
			<%	} %>	
							
					<a href="javascript: void(0);" class="viewInvoices" onClick="modalPopup('<liferay-ui:message key="VIEW_INVOICES"/>', '<%=viewInvoiceURL%>');" >
					<liferay-ui:message key="CUSTOMER_VIEWINVOICES" /></a>
							<!-- 		&nbsp; <a href="javascript: void(0);" class="viewPayments" onClick="modalPopup('<liferay-ui:message key="VIEW_PAYMENTS"/>', '<%=viewPayments%>');" >
										<liferay-ui:message key="CUSTOMER_VIEWPAYMENTS" /></a> 
									&nbsp; <a href="javascript: void(0);" class="viewTotalTrasactions" onClick="modalPopup('<liferay-ui:message key="TOTAL_TRANSACTION"/>', '<%=viewTotalTransaction%>');" >
										<liferay-ui:message key="CUSTOMER_TOTALTRANSACTION" /></a>  -->
										
							<!-- link to adjust subscriebr balance for in case of refund -->
			<%	if(currentState!=SubscriberState.BLOCKED || currentState!=SubscriberState.UNAPPROVED) { %>
					 &nbsp;	
				     <a href="javascript: void(0);" class="postPayment" onClick="modalPopup('<liferay-ui:message key="<LIFERAY-UI:MESSAGE_KEY="MANUAL_BILLING_INFORMATION"/>_"/>', '<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidValBalanceAdjustment%>" 
									portletName="ManualBilling_WAR_billing5231">
									<liferay-portlet:param name="mvcPath" value="/ase/balanceadjustment_action" />
									<liferay-portlet:param name="recId" value="<%=recId%>"/>
									<liferay-portlet:param name="CMD" value="form"/>
									<liferay-portlet:param name="userId" value="<%=userId%>"/>								
									</liferay-portlet:renderURL >');  return false;">
									<liferay-ui:message key="MANUAL_BILLING_INFORMATION"/>
					 </a> &nbsp;	
			<%	} %>		
			</alepo-core:td>
			
			
		</alepo-core:tr>
		
		<alepo-core:tr>
		   <alepo-core:td >
		   	 <label><liferay-ui:message key="REWARD_POINT"/></label>&nbsp;&nbsp;&nbsp;
				<label><%=subscriber.getRewardPoints()%></label> &nbsp;
		<%	if(currentState != SubscriberState.FINALIZED || currentState!=SubscriberState.BLOCKED || currentState!=SubscriberState.UNAPPROVED  || currentState!=SubscriberState.INACTIVE) { %>
			    <%if(isRewardPolicyDefine){ %>
			          <a href="javascript: void(0);" class="postPayment" onClick="modalPopup('<liferay-ui:message key="<LIFERAY-UI:MESSAGE_KEY="REWARD_POINT_REDEEM"/>_"/>', '<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidValRewardStatement%>" 
									portletName="rewardPointStatement_WAR_subscribermanagement5231">
									<liferay-portlet:param name="mvcPath" value="/ase/rewardPointStatement_action" />
									<liferay-portlet:param name="CMD" value="form"/>
									<liferay-portlet:param name="userId" value="<%=userId%>"/>
									<liferay-portlet:param name="subscriberRewardPoint" value="<%=String.valueOf(subscriber.getRewardPoints())%>"/>								
									</liferay-portlet:renderURL >');  return false;">
			         				 <liferay-ui:message key="REWARD_POINT_REDEEM"/></a>
			     <%}} %> 
			   		 &nbsp; <a href="javascript: void(0);" class="postPayment" onClick="modalPopup('<liferay-ui:message key="<LIFERAY-UI:MESSAGE_KEY="REWARD_POINT_STATEMENT"/>_"/>', '<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidValRewardStatement%>" 
									portletName="rewardPointStatement_WAR_subscribermanagement5231">
									<liferay-portlet:param name="mvcPath" value="/ase/rewardPointStatement_action" />
									<liferay-portlet:param name="CMD" value="view"/>
									<liferay-portlet:param name="userId" value="<%=userId%>"/>								
									</liferay-portlet:renderURL >');  return false;">
									<liferay-ui:message key="REWARD_POINT_STATEMENT"/></a>
			</alepo-core:td>
	   </alepo-core:tr>
		<!-- 
		<tr>
			<td ><label><liferay-ui:message key="CREDIT_TRANSFER"/></label> &nbsp;&nbsp;&nbsp;
				
						 <a id="creditTarnsferHistoryLink" href="javascript: void(0);" class="creditTransferHistory" onClick="validateCreditTransferHistory(); return false;"><liferay-ui:message key="CREDIT_TRANSFER_HISTORY"/></a> 
			</td>
		</tr>
		 -->
	</table>
	<table id="alepo-bankInstances-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="BANKINSTANCEINDEX" /></th>
			<th><liferay-ui:message key="SHARED_BANK" /></th>
			<th><liferay-ui:message key="BANK_NAME"/></th>
			<th><liferay-ui:message key="BANK_CATEGORY"/></th>
			<th><liferay-ui:message key="REMAINING_BALANCE"/></th>
			<th><liferay-ui:message key="BANK_CREDIT_LIMIT"/></th>
			<th><liferay-ui:message key="ACCUMULATE_USAGE"/></th>
			<th><liferay-ui:message key="BILL_BALANCE_VALIDITY"/></th>
			<th><liferay-ui:message key="BALACNE_ADJUSTMENT"/></th>
			<th><liferay-ui:message key="UNLIMITED"/></th>
			<th><liferay-ui:message key="IS_EXTERNALBANK"/></th>
			<th><liferay-ui:message key="VALITIY_ADJUSTMENT"/></th>
		</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="7" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
	<table width="100%">
		<alepo-core:tr>
			<%if(currentState != SubscriberState.FINALIZED){%>
				<alepo-core:td class="summary-action" align="right">
					<label style="text-decoration: underline"><a href="javascript: void(0);" class="expiredBanks" onclick="modalPopup('<liferay-ui:message key="EXPIRED_BANKS"/>', '<%=showxpiredBanks.toString() %>');"><liferay-ui:message key="SHOW_EXPIRED_BANKS"/></a></label>			
				</alepo-core:td>
			<%}%>
		</alepo-core:tr>
	</table>
</div>