
<%@ include file="../init.jsp"%>
<jsp:directive.page import="com.alepo.product.ase.model.ZoneRateNames" />
<jsp:directive.page import="com.alepo.product.ase.model.ZoneRates" />
<jsp:directive.page import="com.alepo.product.ase.model.BankTypes" />
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<alepo-core:help name="voiceCallRate-guide"></alepo-core:help>
<%
	String strutsPathVoicerateNames = "/ase/voiceratenames_action";
	String strutsPathVoiceRate = "/ase/voicerates_action";

	PortletURL addURLVoiceRateName = renderResponse.createRenderURL();
	addURLVoiceRateName.setParameter("struts_action", strutsPathVoicerateNames);
	addURLVoiceRateName.setParameter("CMD", "form");
	
	PortletURL addVoiceRateURL = renderResponse.createRenderURL();
	addVoiceRateURL.setParameter("struts_action", strutsPathVoiceRate);
	addVoiceRateURL.setParameter("CMD", "voiceratesform");
	
	actionURL.setParameter("struts_action", strutsPathVoiceRate);
	actionURL.setParameter("CMD", "CMDVAL");
	actionURL.setParameter("ENTITY",ZoneRates.class.getName());
	
	PortletURL renderURLVoiceRateName = renderResponse.createRenderURL();
	renderURLVoiceRateName.setParameter("struts_action", strutsPathVoiceRate);
	renderURLVoiceRateName.setParameter("CMD", "delete");
	renderURLVoiceRateName.setParameter("ENTITY", ZoneRateNames.class.getName());
	
	PortletURL updateVoiceRateURL = renderResponse.createRenderURL();
	updateVoiceRateURL.setParameter("CMD","voiceratesedit");
	updateVoiceRateURL.setParameter("struts_action", strutsPathVoiceRate);
	updateVoiceRateURL.setParameter("ENTITY", ZoneRates.class.getName());
	updateVoiceRateURL.setParameter("recId", "recId_value");
	updateVoiceRateURL.setParameter("zonerateIndex", "recId_value1");
	updateVoiceRateURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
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
		modalPopup('Update Voice Call Rates', url);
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
		deleteParams,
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
		table.zonerates.destinationBanks, 
		checkbox"
	searchColumns="table.zoneratenames.zoneRateName,table.zonerates.numberPrefix,table.zonerates.area,table.zonerates.blockNumberPrefix"
	queryId="zoneratesocs.list" 
	languageKeyPrefix="ZONERATE"
	entityClass="<%=ZoneRates.class.getName()%>" 		
	hidddenColumnsIndex="0,1" 
	addVisible="false" 
	deleteVisible="false"
	deleteCMD="deleteVoiceRate"
    addUpdateWithPopup="false"
	showUpdateLink="false">
	<searchColumnCriterias columnName="table.zonerates.blockNumberPrefix">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.zonerates.blockNumberPrefix">
       <%=SearchCriteriasHelper.getCriteriaByMap(statusMap, true) %>
	 </searchColumnValues>
	<fnrender columnIndex="0"> 
		return "zoneRateID="+oObj.aData[1]+",numberPrefix="+oObj.aData[3];
	</fnrender>
	<fnrender columnIndex="2"> 
		return getZoneRateNameEditUrl(oObj.aData[1], oObj.aData[2]);
	</fnrender>
	<fnrender columnIndex="3"> 
		return "<a onclick=\"getZonerateEditUrl(\'"+ oObj.aData[3] + "\',\'" + oObj.aData[1] +"\');\">" + oObj.aData[3] + "</a>";
	</fnrender>
	<fnrender columnIndex="10"> 
		return showStatus(oObj.aData[10]);
	</fnrender>
	<fnrender columnIndex="12"> 
		return showBanks(oObj.aData[12]);
	</fnrender>
	<dataTableAdditionalJs>
		"oColVis": {
		   "aiExclude" : [0]
		},
	</dataTableAdditionalJs>
	<actionHTML>
		<alepo-core:button  id="add-voiceratename" class="add-button" languageKey="ZONERATENAMES_ADD_ZONE_RATE_NAMES" onClick="goToAddZoneRateName()" dependson="add-voiceratename"/>
		<alepo-core:button  id="add-voicerate" class="add-button" languageKey="ZONERATES_ADD" onClick="goToAddZoneRate()" dependson="add-voicerate"/>
		<alepo-core:button  id="delete-voiceratename" class="delete-button delete-voiceratename" onClick="deleteZoneRateName()" languageKey="ZONERATENAMES_DELETE_ZONE_RATE_NAMES" style="width:150px" dependson="delete-voiceratename"/>
		<alepo-core:span >
		<input type="Button" id="block-button" class="delete-button"  value="<liferay-ui:message key="ZONERATE_BLOCK"/>"
			onClick="javascript:confirmDelRecords('delmultiple',getActionURL(2),oTableZoneRates,'#oTableZoneRates-table','Are you sure you want to Block selected Voice Rates?','json');"  />
		
		<input type="Button" id="unblock-button" class="delete-button"  value="<liferay-ui:message key="ZONERATE_UNBLOCK"/>"
			onClick="javascript:confirmDelRecords('delmultiple',getActionURL(3),oTableZoneRates,'#oTableZoneRates-table','Are you sure you want to Unblock selected subscribers?','json');"  />
		
		<input class="delete-button" type="Button" value="<liferay-ui:message key="ZONERATE_DELETE_ZONE_RATE"/>" 
			onClick="javascript:confirmDelRecords('delmultiple',getActionURL(1),oTableZoneRates,'#oTableZoneRates-table','','json');"  />
		</alepo-core:span>	
	</actionHTML>
</alepo-datatable:datatable>

<style type="text/css">
	#block-button{
		background:transparent url("/wintersky-theme/images/ase/Lock.png") no-repeat scroll 5px 50% !important;
		padding-left: 25px!important;
	}
	#unblock-button{
		background:transparent url("/wintersky-theme/images/ase/Unlock.png") no-repeat scroll 5px 50%!important;
		padding-left: 25px!important;
	}
	#delete-voiceratename{
		background:transparent url("/wintersky-theme/images/ase/Trash.png") no-repeat scroll 5px 50% 
	}
</style>