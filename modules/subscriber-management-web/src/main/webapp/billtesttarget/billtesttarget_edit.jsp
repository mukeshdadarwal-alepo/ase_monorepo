<jsp:directive.page isELIgnored="false" />
<jsp:directive.page
	import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page
	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.model.BillTestUsers" />
<jsp:directive.page
	import="com.alepo.product.ase.service.BillTestTargetLocalServiceUtil" />
<jsp:directive.page import="java.util.List" />
<jsp:directive.page import="com.liferay.portal.SystemException" />

<%
long recId = Long.valueOf(request.getParameter("recId"));
String pushVariables = "appFilter=table.billtestusers.billTestTargetIndex:" + recId;
			
BillTestTarget billTestTarget = BillTestTargetLocalServiceUtil.getBillTestTarget(recId);
%>

<liferay-portlet:renderURL windowState="exclusive"
	varImpl="importTargetListURL">
	<portlet:param name="struts_action" value="/ase/billtesttarget_view" />
	<portlet:param name="CMD" value="importtargetlist" />
	<portlet:param name="command" value="replaceCommand" />
	<portlet:param name="input" value="replacetargetListName" />
</liferay-portlet:renderURL>

<script type="text/javascript">
function onSuccessExecute(data){
	var form = document.getElementById("oTableTestTragetCustomer-list");
	var check = form.elements.namedItem("check");
	$(check).attr('checked', false);
 }
function checkAll(obj){
	var form = document.getElementById("oTableTestTragetCustomer-list");
	var check = form.elements.namedItem("check");
	var items = form.elements.namedItem("deleteItem");
	
	if(check.checked){
		if(typeof items.length === 'undefined'){
			$(items).attr('checked', true);
		}
		else{
			for (i=0; i< items.length && !items[i].disabled;i++)
			{
				$(items[i]).attr('checked', true);
				//alert(items[i].value);
			}

		}
		form.elements.namedItem("delete-button").style.display = '';
	}
	else{
		if(typeof items.length === 'undefined'){
			$(items[i]).attr('checked', false);
		}
		else{
			for (i=0; i< items.length;i++)
			{
				$(items).attr('checked', false);
				//alert(items[i].value);
			}

		}
		form.elements.namedItem("delete-button").style.display = 'none';
	}

}
</script>

<ul class="tabs ui-tabs">

	<li class="current first"
		id="_subscriberdetails_WAR_subscribermanagement5231_tabs1ListTabsId">
		<span> List </span>
	</li>
	<li class="toggle last"><a href="/group/admin/test-bill-view"
		id="tabs1TabsBack">Back</a></li>
</ul>

<fieldset>
	<div class="flipbox">
		<table class="taglib-search-iterator" style="width: 30%">

			<tr>
				<td width="5%" align="right"><label><alepo-core:message
							key="TEST_TARGET" /></label></td>
				<td width="20%"><input type="text" id="testTargetName"
					value="<%=billTestTarget.getBillTestTargetName()%>" readonly
					style="width: 200px"></td>
			</tr>
			<tr>
				<td width="5%" align="right"><label><alepo-core:message
							key="DESCRIPTION" /></label></td>
				<td width="20%"><textarea id="testTargetDescription"
						name="testTargetName" readonly class="required"
						style="width: 200px;"><%=billTestTarget.getBillTestTargetDescription()%></textarea>

				</td>
			</tr>

		</table>
	</div>
</fieldset>

<hr />
<br />
<alepo-datatable:datatable tableIdentifier="oTableTestTragetCustomer"
	datatableColumns="
				table.billTestUsers.id,
				table.users.userid,
				table.userdetails.firstname,
				checkbox
				"
	searchColumns="
				table.users.userid
				"
	pushVariables="<%=pushVariables%>" queryId="testtargetcustomer.list"
	languageKeyPrefix="TESTTARGETCUSTOMERS"
	entityClass="<%=BillTestUsers.class.getName()%>" addVisible="false"
	deleteVisible="true" deleteCMD="DeleteSubscribersFromTestBIllTarget"
	hidddenColumnsIndex="0">
</alepo-datatable:datatable>

