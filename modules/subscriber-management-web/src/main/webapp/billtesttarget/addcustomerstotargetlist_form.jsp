<%@ include file="../init.jsp"%>




<%
    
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



<div class="card">
    <form id="addcustomer-form" class="crudform" action="<%=actionURL%>" method="POST">
        <h4 class="alepo-card-header generic-text-color"></h4>
        <div class="alepo-card-body">
            <div class="flipbox">
                <div class="taglib-search-iterator row px-4">

                    <div class="col-md-6 pb-2">
                        <div class="row"><label><alepo-core:message key="TEST_TARGET" /><font color="red">*</font></label></div>
                        <div class="row">
                            <input type="text" list="testTargetNameList" id="testTargetName" name="testTargetName"
                                onchange="showImportOptions()" class="required">
                            <datalist id="testTargetNameList"></datalist>
                        </div>
                    </div>
                    <div class="col-md-6 pb-2">
                        <div class="row"><label><liferay-ui:message key="Description" /><font color="red">*</font></label></div>
                        <div class="row">
                            <textarea name="<portlet:namespace/>description" id="description" class="required"
                                maxchars="750"></textarea>
                        </div>
                    </div>
                </div>
                <br />
                <hr />
                <br />
                <div class="actions alepo-card-footer p-3 mx-2">
                    <alepo-core:submit class="save-button" id="save-button" value="Save"
                        languageKey="ADD_TO_TEST_TARGET" />
                    <input type="reset" class="reset-button" id="reset-button" value="<liferay-ui:message key="RESET"/>" />
                    <alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel"
                        onclick="Liferay.Popup.close(this);" />
                </div>
            </div>
        </div>
    </form>
</div>