<%@ include file="../init.jsp"%>

<%
	PortletURL addVoiceRateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addVoiceRateURL.setParameter("mvcPath","/voicerates/voicerates_form.jsp");
	addVoiceRateURL.setParameter("CMD", "voiceratesform");
	addVoiceRateURL.setParameter("zonerateName", "recId_value1");
	addVoiceRateURL.setParameter("mode", "VoiceRatenamePage");
	
	actionURL.setParameter("CMD", "CMDVAL");
	actionURL.setParameter("ENTITY",ZoneRates.class.getName());
	
	PortletURL updateVoiceRateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	updateVoiceRateURL.setParameter("CMD","voiceratesedit");
	updateVoiceRateURL.setParameter("mvcPath","/voicerates/voicerates_edit.jsp");
	updateVoiceRateURL.setParameter("ENTITY", ZoneRates.class.getName());
	updateVoiceRateURL.setParameter("recId", "recId_value");
	updateVoiceRateURL.setParameter("zonerateIndex", "recId_value1");
	updateVoiceRateURL.setWindowState(LiferayWindowState.POP_UP);
	
	List<BankTypes> activeBankList= BankTypesLocalServiceUtil.getActiveBanks();
	
%>
<script type="text/javascript">
	
	function filterZoneRates(formId, data){
		var zoneRateName = document.getElementById('zoneRateName').value;
		if(zoneRateName != "")
			data['appFilter']="table.zoneratenames.zoneRateName:"+ zoneRateName;
		else
			data['appFilter']="table.zoneratenames.zoneRateName:"+ "-1";
	}
	
	function goToAddZoneRate()
	{
		var url = '<%=addVoiceRateURL.toString()%>';
		url = url.replace('recId_value1',$("#zoneRateName").val());
		location.href = url;
	}
	
	
	function getZonerateEditUrl(pKey, zonerateId)
	{
		var url = '<%= updateVoiceRateURL %>';
		pKey = pKey.replace('+', '%2B');
		url = url.replace('recId_value',(pKey));
		url = url.replace('recId_value1',zonerateId);
		modalPopup('<liferay-ui:message key="UPDATE_VOICE_CALL_RATES" />',url,'800','700');
		return url;
	}
	
	function getActionURL(actionType)
	{
		var url = '<%=actionURL%>';
		if(actionType == 1){
			url = url.replace('CMDVAL','deleteVoiceRate');
		}else if(actionType == 2){
			url = url.replace('CMDVAL','blockVoiceRate');
		}else if(actionType == 3){
			url = url.replace('CMDVAL','unblockVoiceRate');
		}
		return url;
	}
	
	function showStatus(status)
	{
		if(status==1){
			return 'Blocked';
		}
		else{
			return 'UnBlocked';
		}
	}
		
	function showBanks(bankIndex)
	{
		var bankIndexArray;
		var i = 0;
		var name = '';
		
		if(bankIndex.length != 0)
		{
			bankIndexArray = bankIndex.split(",");
			for(i = 0; i < bankIndexArray.length; i++)
			{
			<%	for(BankTypes bankType:activeBankList)
				{
				%>
					if(bankIndexArray[i]=='<%=bankType.getBankTypeIndex()%>')
					{
						if(name != '')
							name = name + ", " + "<%=bankType.getBankName()%>";
						else
							name = "<%=bankType.getBankName()%>";
					}
			<% 	} %>
			}
		}
		return name;
	}
</script>



<alepo-datatable:datatable tableIdentifier="oTableZoneRates"	
	datatableColumns="
		checkbox,
		table.zonerates.zonerateId,	
		table.zoneratenames.zoneRateName,
		table.zonerates.numberPrefix,
		table.zonerates.area,
		table.zonerates.connectFee,
		table.zonerates.firstUnitSec,
		table.zonerates.nextUnitSec,
		table.zonerates.perMinFeeFirstUnit,
		table.zonerates.perMinFeeNextUnit,
		table.zonerates.blockNumberPrefix,
		table.zonerates.routeHints,
		table.zonerates.destinationBanks"
	queryId="zoneratesocs.list" 
	beforecallbackfunction="filterZoneRates"	
	languageKeyPrefix="ZONERATE"
	entityClass="<%=ZoneRates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>" 		
	hiddenColumnsIndex="1"
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"	
	deleteVisible="false"
	addVisible="false">
	<fnrender columnIndex="3"> 
       return "<a onclick=\"getZonerateEditUrl(\'"+ row['numberPrefix'] + "\',\'" + row['zonerateId'] +"\');\">" + row['numberPrefix'] + "</a>";
	</fnrender>
	<fnrender columnIndex="10"> 
       return showStatus(row['blockNumberPrefix']);
	</fnrender>
	<fnrender columnIndex="12"> 
       return showBanks(row['destinationBanks']);
	</fnrender>
	<fnrender columnIndex="0"> 
		var checkBox = "<input type='checkbox' name='deleteItem1' value='zoneRateID="+row['zonerateId']+"@@numberPrefix="+row['numberPrefix']+"'"+" onclick=\"checkAllRev('deleteItem1','check','oTableZoneRates_delete-button','oTableZoneRates-table');\" />";
		return checkBox;
	</fnrender>
	<actionHTML>
		<button type="button" id="add-voicerate" class="add-button float-right" dependson="add-voicerate" onclick="goToAddZoneRate();">
            <i class="fa-solid fa-plus btn-icon"></i><liferay-ui:message key="ZONERATES_ADD"/>
        </button>
		<alepo-core:span >
			<button type="button" id="block-button" class="delete-button oTableZoneRates_delete-button float-right" style="display:none;" onclick="javascript:confirmDelRecords('delmultiple',getActionURL(2),oTableZoneRates,'#oTableZoneRates-table','Are you sure you want to Block selected Voice Rates?','json','deleteItem1','check');"><i class="fa-solid fa-ban btn-icon"></i> <liferay-ui:message key="ZONERATE_BLOCK"/>
			</button>
			<button type="button" id="unblock-button" class="delete-button oTableZoneRates_delete-button float-right" style="display:none;" onclick="javascript:confirmDelRecords('delmultiple',getActionURL(3),oTableZoneRates,'#oTableZoneRates-table','Are you sure you want to Unblock selected Voice Rates?','json','deleteItem1','check');"><i class="fa-solid fa-unlock btn-icon"></i> <liferay-ui:message key="ZONERATE_UNBLOCK"/>
			</button>
			<button type="button" class="delete-button oTableZoneRates_delete-button float-right" style="display:none;" onclick="javascript:confirmDelRecords('delmultiple',getActionURL(1),oTableZoneRates,'#oTableZoneRates-table','','json','deleteItem1','check');"><i class="fa-regular fa-trash-can btn-icon"></i> <liferay-ui:message key="ZONERATE_DELETE_ZONE_RATE"/>
			</button>
		</alepo-core:span>
	</actionHTML>
</alepo-datatable:datatable>