<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<%
	String operationEventIndex = ParamUtil.getString(request, "recId");
	
	renderURL.setParameter("mvcPath", "/imposerestriction/imposerestriction_updatelimit.jsp");
	renderURL.setParameter("CMD", "updatelimit");
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("mvcPath", "/imposerestriction/imposerestriction_addlimit.jsp");
	addURL.setParameter("CMD", "addlimit");
	addURL.setParameter("ENTITY", OperationLimits.class.getName());
	addURL.setParameter("operationEventIndex", ParamUtil.getString(request,"recId"));
	addURL.setWindowState(LiferayWindowState.POP_UP);
	
	String pushVariables = "appFilter=table.ol.operationsEventIndex:" + operationEventIndex;
	
	request.setAttribute("updatelimitURL", renderURL);
	request.setAttribute("addURL", addURL);
	request.setAttribute("pushVariables", pushVariables);
	request.setAttribute("entityClassName", OperationLimits.class.getName());
%>
<script type="text/javascript">
	
	function createCustomerUpdateLink(index, applyLimitFor) {
		if(applyLimitFor === '1') {
			return '<a href="javascript: ;;" onClick="editOperationLimitPopup('+ index +');"> Customer </a>';
		} else {
			return '<a href="javascript: ;;" onClick="editOperationLimitPopup('+ index +');"> System User </a>';
		}
	}
	
	function createRoleUpdateLink(index, limitFor) {
		if(limitFor === '' || limitFor === '0') {
			return '-';
		} else {
			return limitFor;
		}
	}
	
	function editOperationLimitPopup(index) {
		modalPopup('<liferay-ui:message key="EDIT_OPERATION_LIMIT" />','${updatelimitURL}&operationLimitIndex=' + index + '',550,630);
	}
	
	function addOperationLimit() {
		modalPopup('<liferay-ui:message key="ADD_OPERATION_LIMIT" />','${addURL}',550,630);
	}
	
	function parseLimitData(data, property)
	{
		var tempData = data;
		var actualValue = "-";
		if(tempData !== "") {
			var arrayData = tempData.split(",");
			jQuery.each(arrayData, function(i, val) {
				if(val.indexOf(property) > -1) {
					actualValue = val.split("-")[1];
				}
			});
			return actualValue;
		}
		else
			return "-";
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableOperationLimits"	
	datatableColumns="
		checkbox,
		table.ol.operationLimitIndex,
		table.ol.operationsEventIndex,
		table.ol.applyLimitFor,
		table.ol.applyLimitFor@UserType,
		table.r.name@RoleName,
		table.ol.limitType,
		table.ol.limitConfiguration@LimitForDay,
		table.ol.limitConfiguration@LimitForWeek,
		table.ol.limitConfiguration@LimitForMonth,
		table.ol.limitConfiguration@LimitForYear,
		table.ol.Description"
	searchColumns=""
	queryId="OPERATIONLIMITS.LIST"
	languageKeyPrefix="OperationLimits"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="${entityClassName}"
	hidddenColumnsIndex="1,2,3,6" 
	addVisible="false" 
	deleteVisible="true"
	deleteCMD="deleteRoleLimit"
	deleteKeyColumnIndex="1"
	showUpdateLink="true" addUpdateWithPopup="true">
	<fnrender columnIndex="4">
		return createCustomerUpdateLink(row['operationLimitIndex'], row['applyLimitFor@UserType']);
	</fnrender>
	<fnrender columnIndex="5">
		return createRoleUpdateLink(row['operationLimitIndex'], row['name@RoleName']);
	</fnrender>
	<fnrender columnIndex="7">
		if(row['limitType'] == '0') {
			return "Not Allowed";
		} 
		else if(row['limitType'] == '1') {
			return "Unlimited";
		}
		else if(row['limitType'] == '2') {
			if(row['limitConfiguration@LimitForDay'] !== "") {
				return parseLimitData(row['limitConfiguration@LimitForDay'], 'DAY');
			} else {
				return "-";
			}
		}
	</fnrender>
	<fnrender columnIndex="8">
		if(row['limitType'] == '0') {
			return "Not Allowed";
		} 
		else if(row['limitType'] == '1') {
			return "Unlimited";
		}
		else if(row['limitType'] == '2') {
			if(row['limitConfiguration@LimitForWeek'] !== "") {
				return parseLimitData(row['limitConfiguration@LimitForWeek'], 'WEEK');
			} else {
				return "-";
			}
		}
	</fnrender>
	<fnrender columnIndex="9">
		if(row['limitType'] == '0') {
			return "Not Allowed";
		} 
		else if(row['limitType'] == '1') {
			return "Unlimited";
		}
		else if(row['limitType'] == '2') {
			if(row['limitConfiguration@LimitForMonth'] !== "") {
				return parseLimitData(row['limitConfiguration@LimitForMonth'], 'MONTH');
			} else {
				return "-";
			}
		}
	</fnrender>
	<fnrender columnIndex="10">
		if(row['limitType'] == '0') {
			return "Not Allowed";
		} 
		else if(row['limitType'] == '1') {
			return "Unlimited";
		}
		else if(row['limitType'] == '2') {
			if(row['limitConfiguration@LimitForYear'] !== "") {
				return parseLimitData(row['limitConfiguration@LimitForYear'], 'YEAR');
			} else {
				return "-";
			}
		}
	</fnrender>
	<fnrender columnIndex="12"> 
		var checkBox = '<input type="checkbox" name="deleteItem" value="'+ row['operationLimitIndex'] + '" onClick="checkAllRev(this);" />';
		return checkBox;
	</fnrender>
	<actionHTML>
    	<alepo-core:button id="addLimit-button" class="add-button float-right" languageKey="ADD_CONFIGURATIONS" onClick="addOperationLimit();"/>
    </actionHTML>
</alepo-datatable:datatable>