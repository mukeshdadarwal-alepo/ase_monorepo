<%@ include file="../init.jsp" %>
<%
	String strutsPath = "/ase/credittransferpolicy_action";
	List<Plan> planList=PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
	List<BankTypes> bankTypesList = BankTypesLocalServiceUtil.getBankTypeses(0,BankTypesLocalServiceUtil.getBankTypesesCount());
    BankTypes bankTypesObj = null;	
    
    String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");
	PortletURL gifterPlanUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
        	themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	gifterPlanUrl.setParameter("ENTITY", CreditTransferPolicy.class.getName());
	gifterPlanUrl.setParameter("mvcPath", "/giftingpolicy/giftingpolicy_form.jsp");
	gifterPlanUrl.setParameter("CMD", "edit");
	
	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL2.setParameter("CMD", "addGiftingPolicy");
	renderURL2.setParameter("ENTITY", CreditTransferPolicy.class.getName());
	renderURL2.setParameter("mvcPath","/giftingpolicy/giftingpolicy_form.jsp");
%>
<script type="text/javascript">
function getGifterPlanUrl(gifterPlan,recId)
{
	var url = '<%=gifterPlanUrl%>'; 
	url = url + "&recId=" + recId;
	return '<a href="' + url + '">' + gifterPlan + '</a>';
}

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
		checkbox,
		table.cr.creditTransferPolicyIndex,
		link,
		table.cr.PolicyName,
		table.cr.chargeAmount,
		table.cr.allowedTransfer,
		table.cr.allowedPlanIndex,
		table.cr.destPlanIndex,
		checkbox"
	sortedColumnIndex="3,5,6"
	queryId="GIFTINGPOLICY.LIST"
	languageKeyPrefix="CREDITTRANSFERPOLICY"
	deleteCMD="deleteGiftingPolicy"
	entityClass="<%=CreditTransferPolicy.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	linkColumnIndex="3"
	updateCMD="updateGiftingPolicy"
	hiddenColumnsIndex="1,2"
	deleteKeyColumnIndex="1"
	addVisible="false" deleteVisible="true" addUpdateWithPopup="false">
	<fnrender columnIndex="3">
		var gifterPlan = (row['PolicyName'] == ""?'All':row['PolicyName']);
		return getGifterPlanUrl(gifterPlan,row['creditTransferPolicyIndex']); 
	</fnrender>
	<fnrender columnIndex="4"> 
		return row['planName@GifteePlan'] == ""?'All':row['planName@GifteePlan'];
	</fnrender>
	<fnrender columnIndex="5"> 
		return getAllowedTransferNames(row['allowedTransfer']);
	</fnrender>
	<fnrender columnIndex="7"> 
		return getAllowedPlanNames(row['destPlanIndex']);
	</fnrender>	  
	<actionHTML>
       <button type="button" id="add-button" class="float-right" onclick="location.href='<%=renderURL2.toString()%>'">
         <i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="CREDITTRANSFERPOLICY_ADD"/>
       </button>
    </actionHTML>
</alepo-datatable:datatable>