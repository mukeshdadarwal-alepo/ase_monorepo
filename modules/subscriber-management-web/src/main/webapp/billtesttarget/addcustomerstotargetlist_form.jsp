<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<jsp:directive.page import="com.liferay.portal.SystemException" />
<jsp:directive.page isELIgnored="false" />
<%
    actionURL.setParameter("struts_action", "/ase/billtesttarget_view");
			actionURL.setParameter("CMD", "addCustomersToTargetList");
			actionURL.setParameter("deleteItem", request.getParameter("deleteItem"));
			actionURL.setParameter("append", "true");
%>
<script type="text/javascript">

	var billTestTargetMap = new Map();
	<%List<BillTestTarget> billTestTargetList = null;

			try {
				billTestTargetList = BillTestTargetLocalServiceUtil.getBillTestTargets(0,
						BillTestTargetLocalServiceUtil.getBillTestTargetsCount());

				for (BillTestTarget billTestTarget : billTestTargetList) {%>
		
			billTestTargetMap.set("<%=billTestTarget.getBillTestTargetName()%>",
			"<%=billTestTarget.getBillTestTargetDescription()%>");

<%}

			} catch (SystemException e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
			}%>

		var dataList = document.getElementById("testTargetNameList");
		var keys = new String(billTestTargetMap.keys);
		var names = keys.split(",");
		names.forEach(function(item) {

		var option = document.createElement('option');
		option.value = item;
		dataList.appendChild(option);
	});
	function showImportOptions() {
		console.log(billTestTargetMap);
		var key = document.getElementById("testTargetName").value;
		if (billTestTargetMap.contains(key)) {
			document.getElementById("description").value = billTestTargetMap
					.get(key);
		} else {
			document.getElementById("description").value = '';
		}
	}
	jQuery(document).ready(function() {
		makeAjaxSubmit('addcustomer-form', true, true);
	});
	function onSuccessExecute(data) {

		$('#addcustomer-form').find('#cancel-button').click();
<%session.setAttribute("success", "true");%>
	$(location).attr('href', '/group/admin/test-bill-view')
	}
</script>



<form id="addcustomer-form" class="crudform" action="<%=actionURL%>"
	method="POST">
	<fieldset>
		<div class="flipbox">
			<table width="100%" class="taglib-search-iterator">

				<tr>
					<td><label><alepo-core:message key="TEST_TARGET" /><font
							color="red">*</font></label></td>
					<td><input type="text" list="testTargetNameList"
						id="testTargetName" name="testTargetName"
						onchange="showImportOptions()" class="required"> <datalist
							id="testTargetNameList">

						</datalist> </input></td>
				</tr>
				<tr>
					<td><label><liferay-ui:message key="Description" /><font
							color="red">*</font></label></td>
					<td><textarea name="<portlet:namespace/>description"
							id="description" class="required" maxchars="750"></textarea></td>
				</tr>
			</table>
			<br />
			<hr />
			<br />
			<div class="actions">
				<alepo-core:submit class="save-button" id="save-button" value="Save"
					languageKey="ADD_TO_TEST_TARGET" />
				<input type="reset" class="reset-button" id="reset-button"
					value="<liferay-ui:message key="RESET"/>" />
				<alepo-core:button id="cancel-button" languageKey="Cancel"
					dependson="cancel" onclick="Liferay.Popup.close(this);" />
			</div>
		</div>
	</fieldset>
</form>
