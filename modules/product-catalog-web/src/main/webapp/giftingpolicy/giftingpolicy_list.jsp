<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.model.CreditTransferPolicy" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<%
	String strutsPath = "/ase/credittransferpolicy_action";
	List<Plan> planList=PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
	List<BankTypes> bankTypesList = BankTypesLocalServiceUtil.getBankTypeses(0,BankTypesLocalServiceUtil.getBankTypesesCount());
    BankTypes bankTypesObj = null;	
    
    String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");
%>
<script type="text/javascript">
	function getAllowedTransferNames(id)
	{
		var bankIds=id.split(",");		
		var i=0;
		var bankNames='';
		for(i=0;i<bankIds.length;i++)
		{
		<%	for(Object obj : bankTypesList) {
            	bankTypesObj = (BankTypes)obj;
		%>
			if(bankIds[i]=='<%=bankTypesObj.getBankTypeIndex()%>')
			{
				if(bankNames != '')
					bankNames=bankNames+", "+"<%=bankTypesObj.getBankName()%>";
				else
					bankNames="<%=bankTypesObj.getBankName()%>";
			}
			<% } %>
			if(bankIds[i] == '0')
			{
				if(bankNames != '')
					bankNames=bankNames+", "+"<%=pcrfDataBank%>";
				else
					bankNames="<%=pcrfDataBank%>";
			}
		}
		return bankNames==""?"None":bankNames;
	}
	function getAllowedPlanNames(id)
	{
		var planName='';
		if(id==0)
		{
			planName='All';
		}
		else
		{
			<%for(Object obj : planList) 
			{
			    Plan planObj = (Plan)obj;%>
			    if(id.toString()=='<%=String.valueOf(planObj.getPlanIndex())%>')
			    {
			    	planName="<%=planObj.getPlanName()%>";
			    }
			<%}%>
		}
		return planName==''?"None":planName;
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableCreditTransferPolicy"
	datatableColumns="
		table.cr.creditTransferPolicyIndex,
		link,
		table.cr.PolicyName,
		table.cr.chargeAmount,
		table.cr.allowedTransfer,
		table.cr.allowedPlanIndex,
		table.cr.destPlanIndex,
		checkbox"
	sortedColumnIndex="2,4,5"
	queryId="GIFTINGPOLICY.LIST"
	languageKeyPrefix="CREDITTRANSFERPOLICY"
	deleteCMD="deleteGiftingPolicy"
	entityClass="<%=CreditTransferPolicy.class.getName()%>"
	hidddenColumnsIndex="0,1" showUpdateLink="true" addVisible="true" deleteVisible="true" addUpdateWithPopup="false">
	<fnrender columnIndex="2"> 		
		var planName = oObj.aData[2];
		var link = oObj.aData[1].replace('"></','">'+planName+'</');
		return link;
	</fnrender>
	<fnrender columnIndex="3"> 
		return oObj.aData[3] == ""?'All':oObj.aData[3];
	</fnrender>
	<fnrender columnIndex="4"> 
		return getAllowedTransferNames(oObj.aData[4]);
	</fnrender>
	<fnrender columnIndex="5"> 
		return getAllowedPlanNames(oObj.aData[5]);
	</fnrender>
	<fnrender columnIndex="6"> 
		return getAllowedPlanNames(oObj.aData[6]);
	</fnrender>	 
</alepo-datatable:datatable>