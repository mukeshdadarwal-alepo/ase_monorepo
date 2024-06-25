<jsp:directive.include file="../init.jsp" />

<%
	    
    String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");
	long policyRecordId = GetterUtil.getLong(request.getParameter("recId"));

	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath","/giftingpolicy/giftingpolicylimits_form.jsp");    
	addURL.setParameter("CMD", "addLimit");
	addURL.setParameter("policyIndex", policyRecordId+"");
	addURL.setParameter("ENTITY", CreditTransferLimits.class.getName());
    addURL.setWindowState(LiferayWindowState.POP_UP);
	String CurrencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
	
	bankCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "BankCategory");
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

		
		
		
	})
	
	const unitsMap = [];
	
	function CreditTransferLimits_updateRecord(policyIndex){			
			var link="<%=addURL%>";
			link = link + "&&creditLimitsRecId="+policyIndex;	
			modalPopup("Update Limits",link,470,420);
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
	
	function CreditTransferLimits_addRecord(){
		modalPopup("Add Limits",'<%=addURL.toString()%>',470,420);
		return false;
    }
	
	function getPolicyIndex(formId, data){
		data['appFilter']="table.cdtl.CREDITTRANSFERPOLICYINDEX:" + <%=policyRecordId %>;
	}
</script>
  
<alepo-datatable:datatable tableIdentifier="oTableCreditTransferLimits"
	datatableColumns="
		checkbox,
		table.cdtl.CREDITTRANSFERLIMITINDEX,
		table.bnkt.BANKNAME,
		table.s.configvalue,
		Unit,
		table.cdtl.MINIMUMTRANSACTIONVALUE,
		table.cdtl.MAXIMUMTRANSACTIONVALUE"
	queryId="CREDITTRANSFERLIMITS.LIST"	
	deleteCMD="deleteCreditTransferLimits"
	entityClass="<%=CreditTransferLimits.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	languageKeyPrefix="CreditTransferLimits"	
	beforecallbackfunction="getPolicyIndex" 
	showUpdateLink="false" 
	hiddenColumnsIndex="1"
	sortedColumnIndex="1"
	addVisible="false" 
	deleteVisible="true" 
	deleteKeyColumnIndex="1"
	addUpdateWithPopup="false">	
	<fnrender columnIndex="2"> 		
		var CREDITTRANSFERLIMITINDEX = row['CREDITTRANSFERLIMITINDEX'];		
		return updateLink(CREDITTRANSFERLIMITINDEX,row['BANKNAME']);
	</fnrender>
	<fnrender columnIndex="4"> 		
		return getUnits(row['CREDITTRANSFERLIMITINDEX']);
	</fnrender>
	<fnrender columnIndex="5"> 		
		return row['MINIMUMTRANSACTIONVALUE'] == 0.0?'NA':row['MINIMUMTRANSACTIONVALUE']
	</fnrender>
	<actionHTML>
    	<button type="button" id="add-button" class="add-button float-right" onclick="CreditTransferLimits_addRecord();">
            <i class="fa-solid fa-plus btn-icon"></i><liferay-ui:message key="CreditTransferLimits_ADD" />
        </button>
    </actionHTML>
</alepo-datatable:datatable>