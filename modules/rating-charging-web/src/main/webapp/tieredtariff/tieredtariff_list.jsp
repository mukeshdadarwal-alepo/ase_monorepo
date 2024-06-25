<%@ include file="../init.jsp"%>
<%
	String recordId = "", name = "";
	String mode = request.getParameter("CMD");
	

	recordId = GetterUtil.getString(request.getParameter("recId"));
	
	TieredTariffPolicy objTieredTariffPolicy = null;
	
	if(StringUtils.isNotEmpty(recordId))
	{
		objTieredTariffPolicy = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicy(new Long(recordId));
	}
	
	if (mode != null && !(mode.equals("form")))
	{
		name = objTieredTariffPolicy.getName();
	}
	
	PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	editURL.setParameter("mvcPath", "/tieredtariff/tieredtariff_form.jsp");
	editURL.setParameter("CMD","tieredtariffedit");
	editURL.setParameter("recId","recId_value");
	editURL.setParameter("tieredTariffPolicyIndex",recordId);
	editURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", "/tieredtariff/tieredtariff_form.jsp");
	addURL.setParameter("CMD","tieredtariffform");
	addURL.setWindowState(LiferayWindowState.POP_UP);
%>

<script type="text/javascript">
   function returnRenderURL(recId,timeOnline, unit)
	{
		var tier;
        if (unit == 4)
        {
            tier = timeOnline / (1024.0 * 1024);
        }
        else if (unit == 3)
        {
            tier = timeOnline / (1024.0);
        }
        else if (unit == 0)
        {
            tier = timeOnline / 3600;
        }
        else if (unit == 1)
        {
            tier = timeOnline / 60;
        }
        else if (unit == 5)
        {
            tier = parseInt(timeOnline);
        }
        else{
        	tier = parseInt(timeOnline);
        }
		var renderURL = '<%=editURL.toString()%>';
		var tieredTariffPolicyIndex = document.getElementById('tieredTariffPolicyIndex').value;
		renderURL = renderURL +'&recordId=' +tieredTariffPolicyIndex;
		renderURL = renderURL.replace("recId_value", recId);
		var return_url = 'onclick="modalPopup(\'<liferay-ui:message key="DETAILS"/>\',\'' + renderURL + '\',\'450\',\'450\')"';
		return "<a href='javascript:;;' "+return_url +">"+ tier+ "</a>";
	}
   
	function addRecIdtoUrl()
	{
		var tieredTariffPolicyIndex = document.getElementById('tieredTariffPolicyIndex').value;
		var url = "<%= addURL %>";
		url = url +'&recordId=' +tieredTariffPolicyIndex;
		modalPopup('<liferay-ui:message key="ADD_TIER"/>',url,'450','450');
	}
	
	function getAppFilterForTieredTariff(formId, data){
		var tieredTariffPolicyIndex = $("#tieredTariffPolicyIndex").val() == "" ? "-1" : $("#tieredTariffPolicyIndex").val();
		data['appFilter']="table.tieredtariff.tieredTariffPolicyIndex:"+ tieredTariffPolicyIndex;
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableTieredTariff"	
	datatableColumns="
		checkbox,
		table.tieredtariff.tieredTariffIndex,
		table.tieredtariffpolicy.name,
		table.tieredtariff.tier,
		table.tieredtariff.tierUnit,
		table.rateplan.name@ratePlanName,
		table.tieredtariff.fixedCharge"
		
	queryId="TIEREDTARIFF.LIST" 	
	languageKeyPrefix="TIEREDTARIFF_TIEREDTARIFFLIST"
	entityClass="<%=TieredTariff.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	beforecallbackfunction="getAppFilterForTieredTariff"
	hiddenColumnsIndex="1"
	aaSorting="[[ 1, 'asc' ]]"
	addVisible="false"
	deleteVisible="true"
	deleteKeyColumnIndex="1"
	deleteCMD="deleteTieredTariff">
	
	<fnrender columnIndex="3">
		return returnRenderURL(row['tieredTariffIndex'],row['tier'],row['tierUnit']);
	</fnrender>
	<fnrender columnIndex="4">
		if(row['tierUnit']==0)
		{								
			return 'Hours';								
		}else if(row['tierUnit']==1){								
			return 'Minutes';								
		}else if(row['tierUnit']==2){
			return 'Seconds';
		}else if(row['tierUnit']==3){
			return 'KB';
		}else if(row['tierUnit']==4){
			return 'MB';
		}else if(row['tierUnit']==5){
			return 'Event';
		}
	</fnrender>
	
	<actionHTML>
    	<%if(mode.equals("form")){%>
			<button type="button" id="add-button" class="add-button float-right" onclick="addRecIdtoUrl();" disabled><i class="fa-solid fa-plus btn-icon"></i><alepo-core:message key="TIEREDTARIFF_ADD_TIERED_TARRIF"/></button>
		<%}else{ %>
			<button type="button" id="add-button" class="add-button float-right" onclick="addRecIdtoUrl();"><i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="TIEREDTARIFF_ADD_TIERED_TARRIF"/></button>
		<%}%>
    </actionHTML>
		
</alepo-datatable:datatable>