<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>

<%
	Map<String, String> activityGroupMap = new TreeMap<String, String>();
	String[] activityGroupList = ConfUtil.getInstance().getKeyValue("PackageAdvisor","activityGroup","admin.conf").split(",");
%>

<script type="text/javascript">
	var activityGroupMap = new Map();
	
	<%    for(String activityGroup : activityGroupList)
	{
		String[] activityArr=activityGroup.split("=");
		String key = activityArr[0];
		String value = activityArr[1];
		activityGroupMap.put(key,value);
	%>
		activityGroupMap.set('<%= key%>', '<%= value%>');
	<%	} %>
	
	function getGroupId(groupID)
	{
		return activityGroupMap.get(groupID) != null ? activityGroupMap.get(groupID) :  "Undefined";
	}
	
</script>

<alepo-datatable:datatable tableIdentifier="oTableInternetUsageActivity"	
	datatableColumns="
		table.internetusageactivity.ACTIVITY-ID,
		table.internetusageactivity.activityName,
		table.internetusageactivity.ACTIVITY_DESCRIPTION,
		table.internetusageactivity.ACTIVITY_GROUP,
		table.internetusageactivity.ACTIVITY_UNIT_NAME,
		table.internetusageactivity.CALC_FACTOR_DATA_UNIT,
		table.internetusageactivity.USAGE_CALC_FACTOR,
		table.internetusageactivity.DAILY,
		table.internetusageactivity.WEEKLY,
		table.internetusageactivity.MONTHLY,
		table.internetusageactivity.IS_ACTIVE,
		checkbox"
	searchColumns="
		table.internetusageactivity.activityName,
		table.internetusageactivity.activityGroup"
	queryId="internetusage.list" 	
	languageKeyPrefix="INTERNETUSAGEACTIVITY"
	entityClass="<%=InternetUsageActivity.class.getName()%>"
	deleteCMD="deleteInternetUsageActivity"	
	hidddenColumnsIndex="0,2,5,7,8" 
	addVisible="true" 
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
	<fnServerDataAdditionalJS>
 		 { "name": "ADD_NO_SELECT",   "value": "ADD_NO_SELECT"},
 	</fnServerDataAdditionalJS>
	<fnrender columnIndex="2">
		return '<div style= "word-wrap: break-word; width: 200px">'+ oObj.aData[2]+'</div>'
	</fnrender>	
	<fnrender columnIndex="3">
		return getGroupId(oObj.aData[3]);
	</fnrender>
	<fnrender columnIndex="6">
		return oObj.aData[6]+' '+oObj.aData[5];
	</fnrender>	
	<fnrender columnIndex="7">
		return oObj.aData[7]+' '+oObj.aData[4];
	</fnrender>
	<fnrender columnIndex="8">
		return oObj.aData[8]+' '+oObj.aData[4];
	</fnrender>	
	<fnrender columnIndex="9">
		return oObj.aData[9]+' '+oObj.aData[4];
	</fnrender>	
	<fnrender columnIndex="10">
		return (oObj.aData[10] == 0) ? "No" : "Yes";
	</fnrender>
	<searchColumnCriterias columnName="table.internetusageactivity.activityGroup">
    </searchColumnCriterias>
	<searchColumnValues columnName="table.internetusageactivity.activityGroup">
         <%= SearchCriteriasHelper.getCriteriaByMap(activityGroupMap, true) %>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.internetusageactivity.activityName">like=Contains</searchColumnCriterias>
</alepo-datatable:datatable>