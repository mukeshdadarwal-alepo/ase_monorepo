

<jsp:directive.include file="../init.jsp" />






<%
	    
    String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");
	long policyRecordId = GetterUtil.getLong(request.getParameter("recId"));
	String pushVariables ="appFilter=table.cdtl.CREDITTRANSFERPOLICYINDEX:" + policyRecordId;
	
	
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath","/ase/giftingpolicy_action");    
	addURL.setParameter("CMD", "addLimit");
	addURL.setParameter("policyIndex", policyRecordId+"");
    addURL.setWindowState(LiferayWindowState.POP_UP);
	String CurrencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
	
	Map<String, String> bankCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "BankCategory");
	List<BankTypes>	walletBanksList = BankTypesLocalServiceUtil.getActiveBanks();
	Map<String, String> bankTypeUnits = new HashMap<String, String>();
	
	for(BankTypes bt : walletBanksList) {
		String unit = "";
		if(bt.getBankCategory() == 1) {
			unit = CurrencySymbol;
		} else if(bt.getBankCategory() == 2) {
			unit = "mins";
		} else if(bt.getBankCategory() == 3) {
			unit = "MB";
		}
		bankTypeUnits.put(bt.getBankName(), unit);
	}
%>
<script type="text/javascript">

	const bankNameUnits = [];

	jQuery(document).ready(function() {
		$("#oTableCreditTransferLimits-list").prev().html("Apply Limits");
		$(".oTableCreditTransferLimits-list_addbutton").removeAttr('onClick');
		$(".oTableCreditTransferLimits-list_addbutton").click(function (){
			CreditTransferLimits_addRecord();
		});
		
		<%
			for(String name : bankTypeUnits.keySet()) {
				String u = bankTypeUnits.get(name);
				%>bankNameUnits["<%=name%>"] = "<%=u%>";<%
			}
		%>
		
		function CreditTransferLimits_addRecord(){
			modalPopup("Add Limits",'<%=addURL.toString()%>');
			return false;
	    }
		
		
	})
	
	const unitsMap = [];
	
	function CreditTransferLimits_updateRecord(policyIndex){			
			var link="<%=addURL%>";
			link = link + "&&creditLimitsRecId="+policyIndex;	
			modalPopup("Update Limits",link);
	}
	
	function updateLink(policyIndex,bankName)
	{
		var str='<a href="#" onclick="CreditTransferLimits_updateRecord('+policyIndex+')">'+bankName+'</a>';
		unitsMap[policyIndex] = bankName;
		return str;
	}
	
	function getUnits(index) {
		var bankName = unitsMap[index];
		var unit = bankNameUnits[bankName];
		return unit;
	}
</script>
  
<alepo-datatable:datatable tableIdentifier="oTableCreditTransferLimits"
	datatableColumns="
		table.cdtl.CREDITTRANSFERLIMITINDEX,
		table.bnkt.BANKNAME@GIFTER_BANK,		
		table.s.configvalue@LIMIT_TYPE,
		Unit,
		table.cdtl.MINIMUMTRANSACTIONVALUE@MIN_TRANSACTION_VALUE,
		table.cdtl.MAXIMUMTRANSACTIONVALUE@MAX_TRANSACTION_VALUE,
		checkbox"	
	queryId="CREDITTRANSFERLIMITS.LIST"	
	deleteCMD="deleteCreditTransferLimits"
	entityClass="<%=CreditTransferLimits.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="CreditTransferLimits"	 
	showUpdateLink="false" 
	hidddenColumnsIndex="0"
	sortedColumnIndex="0"
	addVisible="true" 
	deleteVisible="true" 
	addUpdateWithPopup="false">	
	<fnrender columnIndex="1"> 		
		var CREDITTRANSFERLIMITINDEX = row[0];		
		return updateLink(CREDITTRANSFERLIMITINDEX,row[1]);
	</fnrender>
	<fnrender columnIndex="3"> 		
		return getUnits(row[0]);
	</fnrender>
	<fnrender columnIndex="4"> 		
		return row[4] == 0.0?'NA':row[4]
	</fnrender>
</alepo-datatable:datatable>