<%@ include file="../init.jsp"%>
<%
    String strutsPath = "/ase/systemconfiguration_action";
			PortletURL addURL = renderResponse.createRenderURL();
			addURL.setParameter("mvcPath", "/systemconfiguration/systemconfiguration_form.jsp");
			addURL.setParameter("CMD", "form");
			addURL.setWindowState(LiferayWindowState.POP_UP);
			//
			PortletURL editURL = renderResponse.createRenderURL();
			editURL.setParameter("mvcPath", "/systemconfiguration/systemconfiguration_form.jsp");
			editURL.setParameter("CMD", "edit");
			editURL.setParameter("recId", "recId_value");
			editURL.setWindowState(LiferayWindowState.POP_UP);
			//
			PortletURL cloneURL = renderResponse.createRenderURL();
			cloneURL.setParameter("mvcPath", "/systemconfiguration/systemconfiguration_form.jsp");
			cloneURL.setParameter("CMD", "clone");
			cloneURL.setParameter("recId", "recId_value");
			cloneURL.setWindowState(LiferayWindowState.POP_UP);

			PortletURL groupURL = renderResponse.createRenderURL();
			groupURL.setParameter("mvcPath", "/groupedconfiguration/groupedconfiguration_update.jsp");
			groupURL.setParameter("CMD", "groupconfiguration");
			groupURL.setWindowState(LiferayWindowState.POP_UP);

			ResourceURL resourceURL = renderResponse.createResourceURL();
			resourceURL.setParameter("BLOCK_MODE", "true");
			resourceURL.setParameter("queryId", "systemConguration.list");
			
			StringBuilder mapStringBuilder = new StringBuilder();
			String configGroupQuery = SqlQueriesUtil.getInstance().getQuery("ADMINISTRATOR.SYSTEM_CONFIGURATIONS.SELECT_DISTINCT_CONFIG_GROUPS");
			List<Object> configGroupList = CustomQueryLocalServiceUtil.queryResultSet(configGroupQuery, 1000); 
			for(Object obj:configGroupList)
			{
				mapStringBuilder.append(",");
				mapStringBuilder.append(((Object[])obj)[0]);
				mapStringBuilder.append("=");
				mapStringBuilder.append(((Object[])obj)[0]);
			}
			
			List<SubSystems> subSystemsList = SubSystemsLocalServiceUtil.getSubSystemses(0,SubSystemsLocalServiceUtil.getSubSystemsesCount());
			
			
%>
<script type="text/javascript">

	var subSystemsMap = new Map();
	<%	for(SubSystems system:subSystemsList){%>
		subSystemsMap.set("<%=system.getSubSystemIndex()%>","<%=system.getSubSystemId()%>");
	<%}	%>

	var aoData = {};
    function returnRenderURL(dataValue, displayValue) {
        var renderURL = '<%=editURL.toString()%>';
        renderURL = renderURL.replace("recId_value", dataValue);
        var popup_url = renderURL;
        var return_url = 'onclick="modalPopup(\'Update\',\'' + popup_url + '\',650,560,\'systemConfigPopup\')"';
        return "<a href='javascript:;;' " + return_url + ">" + displayValue + "</a>";
    }
	function returnCloneURL(dataValue, displayValue)
	{
		var renderURL = '<%=cloneURL.toString()%>';
		renderURL.replace("recId_value", dataValue);
		var popup_url = renderURL.replace("recId_value", dataValue);
		var return_url = 'onclick="modalPopup(\'Clone\',\'' + popup_url
				+ '\' ,650,560)"';
		return "<a href='javascript:;;' "+return_url +"><i class='fa-regular fa-clone gray-icon'></i>"
				+ "</a>";
	}
	$(document).ready(function() {
		// Add event listener for opening and closing details
		$('#oTableSystemConfiguration-table tbody').on('click', 'td.dt-control', function() {
			var tr = $(this).closest('tr');
			var row = oTableSystemConfiguration.row(tr);
            var icon = $(this).find('i');

			if (row.child.isShown()) {
				// This row is already open - close it
				row.child.hide();
				tr.removeClass('shown');
                icon.removeClass('fa-angle-up').addClass('fa-angle-down'); // Change icon back to down
			} else {
				// Open this row
				row.child(fnFormatSystemConfigurationDetails(row.data())).show();
				tr.addClass('shown');
                icon.removeClass('fa-angle-down').addClass('fa-angle-up'); // Change icon to up
			}
		});
	});
	function expandRow(elem){
		var tr = $(elem).closest('tr');
		var row = oTableSystemConfiguration.row(tr);

		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			row.child(fnFormatSystemConfigurationDetails(row.data())).show();
			tr.addClass('shown');
		}		
	}
	function updateGroup(elem){
		modalPopup('Update','<%=groupURL%>&configGroup='+elem,480,525);
		event.stopPropagation();
		return false;
	}

	function fnFormatSystemConfigurationDetails(row) {
		// `d` is the original data object for the row
		return '<table class="w-100" cellpadding="5" cellspacing="0" border="0" style="padding-left:50px;">'
				+ '<tr>'
				+ '<td nowrap><label><liferay-ui:message key="SUBSYSTEM_TYPE" /></label>:</td>'
				+ '<td> '+ row['configGroup']+' </td>'
				+ '</tr>'
				+ '<tr>'
				+ '<td><label><liferay-ui:message key="b_configValue" /></label>:</td>'
				+ '<td> <div style="max-width:600px; word-wrap: break-word;">' + row['configValue'] + '</div> </td>'
				+ '</tr>'
				+ '<tr>'
				+ '<td><label><liferay-ui:message key="b_listValue" /></label>:</td>'
				+ '<td> '+ row['listValue']+' </td>'
				+ '<tr>'
				+ '<td><label><liferay-ui:message key="b_description" /></label>:</td>'
				+ '<td> '+row['description']+'</td>'
				+ '</tr>' + '</table>';
	}
	function onSuccessExecute(data){	
		//In the popup it was not able to redirect complete page.
		//Manual reload will be needed to get the latest system configuration 
		//Or ajax should be implemented to get new config group
		oTableSystemConfiguration.draw(false);
	}
	function wrapAndShrinkWord(data){
		if(data.length>100){
			var firstPart = data.substring(0, 100);
			return '<div style="max-width:300px; word-wrap: break-word;" title="'+data+'">' + firstPart + '<a href="#" onclick="expandRow(this);return false">...</a></div>';
		}else{
			return '<div style="max-width:300px; word-wrap: break-word;">' + data + '</div>';	
		}
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableSystemConfiguration"	
	datatableColumns="
		table.b.subSystemIndex,
		table.b.configGroup,
		table.b.configKey,
		table.b.configValue,
		table.b.valueType,
		table.b.listValue,
		table.b.description,
		table.b.disabled,
		Actions,
		null"
	searchColumns="
		table.b.subSystemIndex,
		table.b.configGroup,
		table.b.configKey,
		table.b.configValue,
		table.b.valueType"
	queryId="systemConguration.list" 	
	languageKeyPrefix="SYSTEM_CONFIGURATION"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=SystemConfigurations.class.getName()%>"
	hiddenColumnsIndex="1,4,5,6,7"
	sortedColumnIndex="1,2,7"
	addVisible="true"
	addMvcPath="/systemconfiguration/systemconfiguration_form.jsp"
	updateMvcPath="/systemconfiguration/systemconfiguration_form.jsp"
	aaSorting="[[ 1, 'asc' ],[ 2, 'asc' ],[ 7, 'asc' ]]"
	deleteVisible="false" showUpdateLink="true" 
	popupWidthHeight = "650,560">
	<searchColumnValues columnName="table.b.subSystemIndex">
          <%=SearchCriteriasHelper.getCriteriaByList(subSystemsList, "subSystemIndex", "subSystemId")%>
	 </searchColumnValues>
	 <searchColumnValues columnName="table.b.configGroup">
          =All<%=mapStringBuilder.toString()%>
	 </searchColumnValues>
	 <searchColumnCriterias columnName="table.b.subSystemIndex">
            [hidden]eq=Equals
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.b.configGroup">
            [hidden]eq=Equals
    </searchColumnCriterias>
	<fnrender columnIndex="0">
		return returnRenderURL(data + ','+ row['configGroup'] + ','+ row['configKey'],subSystemsMap.get(data));
	</fnrender>
	<fnrender columnIndex="3">
		return wrapAndShrinkWord(data);
	</fnrender>
	<fnrender columnIndex="6">
		return '<div style="max-width:300px; word-wrap: break-word;">' + data + '</div>';
	</fnrender>
	<fnrender columnIndex="7">
		if(data == '1'){
			return 'Yes';
		}else{
			return 'No';
		}
	</fnrender>
	<fnrender columnIndex="8">
		return returnCloneURL(row['subSystemIndex'] + ','+ row['configGroup'] + ','+ row['configKey'],'Clone');
	</fnrender>
	<rowGroupingJS columnName="configGroup">
			return group +' ('+rows.count()+')' + '<a href="javascript:;;" class="edit-icon" style="float: right;" onclick="return updateGroup('+"'"+group+"'"+')"><i class="fa-solid fa-pen gray-icon"></i></a>' ;
	</rowGroupingJS>
</alepo-datatable:datatable>	
<style>
    tr.dtrg-group.dtrg-start.dtrg-level-0 > td {
        width: 100% !important;
    }
</style>
