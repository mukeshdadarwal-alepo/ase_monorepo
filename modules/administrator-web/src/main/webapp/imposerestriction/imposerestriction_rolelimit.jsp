<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.model.OperationLimits"/>
<jsp:directive.include file="../init.jsp" />
<%
	String operationEventIndex = ParamUtil.getString(request, "recId");
	
	renderURL.setParameter("struts_action", "/ase/imposerestriction_view");
	renderURL.setParameter("CMD", "updatelimit");
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", "/ase/imposerestriction_view");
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
		modalPopup('<liferay-ui:message key="EDIT_OPERATION_LIMIT" />','${updatelimitURL}&operationLimitIndex=' + index + '');
	}
	
	function addOperationLimit() {
		modalPopup('<liferay-ui:message key="ADD_OPERATION_LIMIT" />','${addURL}');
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
		table.ol.Description,
		checkbox"
	searchColumns=""
	queryId="OPERATIONLIMITS.LIST"
	languageKeyPrefix="OperationLimits"
	entityClass="${entityClassName}"
	pushVariables="${pushVariables}"
	hidddenColumnsIndex="0,1,2,5" 
	addVisible="false" 
	deleteVisible="true"
	deleteCMD="deleteRoleLimit" 
	showUpdateLink="true" addUpdateWithPopup="true">
	<fnrender columnIndex="3">
		return createCustomerUpdateLink(oObj.aData[0], oObj.aData[3]);
	</fnrender>
	<fnrender columnIndex="4">
		return createRoleUpdateLink(oObj.aData[0], oObj.aData[4]);
	</fnrender>
	<fnrender columnIndex="6">
		
		if(oObj.aData[5] == '0') {
			return "Not Allowed";
		} 
		else if(oObj.aData[5] == '1') {
			return "Unlimited";
		}
		else if(oObj.aData[5] == '2') {
			if(oObj.aData[6] !== "") {
				return parseLimitData(oObj.aData[6], 'DAY');
			} else {
				return "-";
			}
		}
	</fnrender>
	<fnrender columnIndex="7">
		if(oObj.aData[5] == '0') {
			return "Not Allowed";
		} 
		else if(oObj.aData[5] == '1') {
			return "Unlimited";
		}
		else if(oObj.aData[5] == '2') {
			if(oObj.aData[7] !== "") {
				return parseLimitData(oObj.aData[7], 'WEEK');
			} else {
				return "-";
			}
		}
	</fnrender>
	<fnrender columnIndex="8">
		if(oObj.aData[5] == '0') {
			return "Not Allowed";
		} 
		else if(oObj.aData[5] == '1') {
			return "Unlimited";
		}
		else if(oObj.aData[5] == '2') {
			if(oObj.aData[8] !== "") {
				return parseLimitData(oObj.aData[8], 'MONTH');
			} else {
				return "-";
			}
		}
	</fnrender>
	<fnrender columnIndex="9">
		if(oObj.aData[5] == '0') {
			return "Not Allowed";
		} 
		else if(oObj.aData[5] == '1') {
			return "Unlimited";
		}
		else if(oObj.aData[5] == '2') {
			if(oObj.aData[9] !== "") {
				return parseLimitData(oObj.aData[9], 'YEAR');
			} else {
				return "-";
			}
		}
	</fnrender>
	<fnrender columnIndex="11"> 
		var checkBox = '<input type="checkbox" name="deleteItem" value="'+ oObj.aData[0] + '" onClick="checkAllRev(this);" />';
		return checkBox;
	</fnrender>
	<actionHTML>
    	<alepo-core:button id="addLimit-button" class="add-button" languageKey="ADD_CONFIGURATIONS" onClick="addOperationLimit();"/>
    </actionHTML>
</alepo-datatable:datatable>