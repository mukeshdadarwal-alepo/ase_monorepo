<%@ include file="../init.jsp"%>
<%@ page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper"%>

<%
	PortletURL addURLVoiceRateName = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURLVoiceRateName.setParameter("mvcPath", "/voiceratenames/voiceratenames_form.jsp");
	addURLVoiceRateName.setParameter("CMD", "form");
	
	PortletURL addVoiceRateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addVoiceRateURL.setParameter("mvcPath", "/voicerates/voicerates_form.jsp");
	addVoiceRateURL.setParameter("CMD", "voiceratesform");
	
	actionURL.setParameter("CMD", "CMDVAL");
	actionURL.setParameter("ENTITY",ZoneRates.class.getName());
	
	PortletURL renderURLVoiceRateName = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURLVoiceRateName.setParameter("mvcPath", "/voiceratenames/deletevoiceratenames.jsp");
	renderURLVoiceRateName.setParameter("CMD", "delete");
	renderURLVoiceRateName.setParameter("ENTITY", ZoneRateNames.class.getName());
	
	PortletURL updateVoiceRateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	updateVoiceRateURL.setParameter("CMD","voiceratesedit");
	updateVoiceRateURL.setParameter("mvcPath", "/voicerates/voicerates_edit.jsp");
	updateVoiceRateURL.setParameter("ENTITY", ZoneRates.class.getName());
	updateVoiceRateURL.setParameter("recId", "recId_value");
	updateVoiceRateURL.setParameter("zonerateIndex", "recId_value1");
	updateVoiceRateURL.setWindowState(LiferayWindowState.POP_UP);
	
	List<BankTypes> activeBankList= BankTypesLocalServiceUtil.getActiveBanks();
	Map<String,String> statusMap=new HashMap<String,String>();
	statusMap.put("0","UnBlocked");
	statusMap.put("1","Blocked");
	
%>
<script type="text/javascript">
	function goToAddZoneRateName()
	{
		var url = '<%=addURLVoiceRateName.toString()%>';
		url.replace('recId_value1',$("#zoneRateIdAdded").val())
		location.href = url;
	}

	function goToAddZoneRate()
	{
		location.href = '<%=addVoiceRateURL.toString()%>';
	}
	
	function getZoneRateNameEditUrl(zoneRateId, zoneRateName)
	{
		var url = '<%=addURLVoiceRateName%>'; 
		url = url + "&recId=" + zoneRateId;
		return '<a href="' + url + '">' + zoneRateName + '</a>';
	}
	
	function getZonerateEditUrl(pKey, zonerateId)
	{
		var url = '<%= updateVoiceRateURL %>';
		pKey = pKey.replace('+', '%2B');
		url = url.replace('recId_value', (pKey));
		url = url.replace('recId_value1', zonerateId);
		modalPopup('<liferay-ui:message key="UPDATE_VOICE_CALL_RATES" />', url,'800','700');
		return url;
	}
	
	function deleteZoneRateName(){
		location.href='<%=renderURLVoiceRateName.toString()%>';
	}
		
	function getActionURL(actionType){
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
	
	function showStatus(status){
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
			<%	for(BankTypes bankType : activeBankList)
				{
				%>
					if(bankIndexArray[i] == '<%=bankType.getBankTypeIndex()%>')
					{
						if(name != '')
							name = name + ", " + "<%=bankType.getBankName()%>";
						else
							name = "<%=bankType.getBankName()%>";
					}
			<% 	} %>
			}
			return name;
		}
		else{
			return '';
		}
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
	searchColumns="table.zoneratenames.zoneRateName,
	table.zonerates.numberPrefix,
	table.zonerates.area,
	table.zonerates.blockNumberPrefix"
	queryId="zoneratesocs.list" 
	languageKeyPrefix="ZONERATE"
	entityClass="<%=ZoneRates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>" 	
	deleteKeyColumnIndex="1"	
	hiddenColumnsIndex="1" 
	deleteVisible="false"
	addVisible="false">
	<searchColumnCriterias columnName="table.zonerates.blockNumberPrefix">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.zonerates.blockNumberPrefix">
       <%=SearchCriteriasHelper.getCriteriaByMap(statusMap, true) %>
	 </searchColumnValues>
	<fnrender columnIndex="2"> 
		return getZoneRateNameEditUrl(row['zonerateId'], row['zoneRateName']);
	</fnrender>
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
		<button type="button" id="add-voiceratename" class="add-button float-right" onclick="goToAddZoneRateName()" dependson="add-voiceratename"><i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="ZONERATENAMES_ADD_ZONE_RATE_NAMES"/>
		</button>
		<button type="button" id="add-voicerate" class="add-button float-right" onclick="goToAddZoneRate()" dependson="add-voicerate"><i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="ZONERATES_ADD"/>
		</button>
		<button type="button" id="delete-voiceratename" class="delete-button delete-voiceratename oTableZoneRates_delete-button float-right" onclick="deleteZoneRateName()" style="width:150px;display:none;" dependson="delete-voiceratename"><i class="fa-regular fa-trash-can btn-icon"></i> <alepo-core:message key="ZONERATENAMES_DELETE_ZONE_RATE_NAMES"/>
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