<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.model.CreditTransferPolicy" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="javax.portlet.PortletURL"%>
<%
	    
    String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");
	long policyRecordId = GetterUtil.getLong(request.getParameter("recId"));
	String pushVariables ="appFilter=table.cdtl.CREDITTRANSFERPOLICYINDEX:" + policyRecordId;
	
	
	PortletURL addURL = renderResponse.createRenderURL();
    addURL.setParameter("struts_action","/ase/giftingpolicy_action");    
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
			popup("Add Limits",'<%=addURL.toString()%>');
			return false;
	    }
		
		
	})
	
	const unitsMap = [];
	
	function CreditTransferLimits_updateRecord(policyIndex){			
			var link="<%=addURL%>";
			link = link + "&&creditLimitsRecId="+policyIndex;	
			popup("Update Limits",link);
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
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="CreditTransferLimits"	 
	showUpdateLink="false" 
	hidddenColumnsIndex="0"
	sortedColumnIndex="0"
	addVisible="true" 
	deleteVisible="true" 
	addUpdateWithPopup="false">	
	<fnrender columnIndex="1"> 		
		var CREDITTRANSFERLIMITINDEX = oObj.aData[0];		
		return updateLink(CREDITTRANSFERLIMITINDEX,oObj.aData[1]);
	</fnrender>
	<fnrender columnIndex="3"> 		
		return getUnits(oObj.aData[0]);
	</fnrender>
	<fnrender columnIndex="4"> 		
		return oObj.aData[4] == 0.0?'NA':oObj.aData[4]
	</fnrender>
</alepo-datatable:datatable>