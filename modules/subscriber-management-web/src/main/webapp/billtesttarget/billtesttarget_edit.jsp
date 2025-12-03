<%@ include file="../init.jsp"%>

<%
long recId = Long.valueOf(request.getParameter("recId"));
String pushVariables = "appFilter=table.billtestusers.billTestTargetIndex:" + recId;
			
BillTestTarget billTestTarget = BillTestTargetLocalServiceUtil.getBillTestTarget(recId);
%>

<script type="text/javascript">
function getBackUrl()
{
	location.href='<%=renderURL.toString()%>';
}
</script>

<div class="row">
	<div class="col-12 ">
		<a href="javascript: ;;" id="backUrl" style="float:right" onclick="getBackUrl();"><liferay-ui:message key="BACK" /></a>
	</div>
</div>

<div class="card">
	<div class="card-body">
		<alepo-core:div class="row px-4">
         <alepo-core:div class="col-md-12 pb-2" >
            <alepo-core:div class="row">
               <label><alepo-core:message key="TEST_TARGET" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <input type="text" id="testTargetName" style="width:25%" value="<%=billTestTarget.getBillTestTargetName()%>" readonly>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-12 pb-2" >
            <alepo-core:div class="row">
               <label><alepo-core:message key="DESCRIPTION" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea id="testTargetDescription" name="testTargetName" style="width:25%;height:40%" readonly class="required"><%=billTestTarget.getBillTestTargetDescription()%></textarea>
            </alepo-core:div>
         </alepo-core:div>
		</alepo-core:div>
	</div>
</div>

<br />
<alepo-datatable:datatable tableIdentifier="oTableTestTragetCustomer"
	datatableColumns="
				checkbox,
				table.billTestUsers.id,
				table.users.userid,
				table.UserDetails.firstName"
	searchColumns="
				table.users.userid"
	pushVariables="<%=pushVariables%>" queryId="testtargetcustomer.list"
	languageKeyPrefix="TESTTARGETCUSTOMERS"
	entityClass="<%=BillTestUsers.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="false"
	aaSorting="[[ 2, 'asc' ]]"
	deleteVisible="true"
	deleteCMD="DeleteSubscribersFromTestBIllTarget"
	hiddenColumnsIndex="1"
	deleteKeyColumnIndex="1"
	sAjaxSource="<%=cleanResourceURL.toString() %>">
</alepo-datatable:datatable>