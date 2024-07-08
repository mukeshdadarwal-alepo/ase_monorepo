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
				//e.printStackTrace();
			}%>

	function showImportOptions() {
		var key = $("#testTargetName").val();
		if (billTestTargetMap.has(key)) {
			$("#description").val(billTestTargetMap.get(key));
		} else {
			$("#description").val('');
		}
	}
	
	jQuery(document).ready(function() {
		makeAjaxSubmit('addcustomer-form', true, true);
		
		for (var key of billTestTargetMap.keys()) {
		    var option = $("<option>");
			option.val(key);
			$("#testTargetNameList").append(option);
		}
	});
	
	function onSuccessExecute(data) {
		<%session.setAttribute("success", "true");%>
		parent.window.$('#backUrl').click();
	}
</script>

<div class="container-fluid">
   <form id="addcustomer-form" class="crudform" action="<%=actionURL%>" method="POST">
      <alepo-core:div class="row px-4">
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <div class="row"><label><alepo-core:message key="TEST_TARGET" /><font color="red">*</font></label></div>
            </alepo-core:div>
            <alepo-core:div class="row">
               <input type="text" list="testTargetNameList" id="testTargetName" name="testTargetName" onchange="showImportOptions()" class="required">
               <datalist id="testTargetNameList"></datalist>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <div class="row"><label><liferay-ui:message key="Description" /><font color="red">*</font></label></div>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea name="<portlet:namespace/>description" id="description" class="required" maxchars="750"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
		<alepo-core:submit class="save-button" id="save-button" value="Save" languageKey="ADD_TO_TEST_TARGET" iconClass="fa-solid fa-plus btn-icon"  />	
		<button type="reset" class="reset-button" id="reset-button"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
		</button>
		<alepo-core:button id="cancel-button" languageKey="Cancel" iconClass="fa-solid fa-xmark btn-outline-icon"  dependson="cancel" onclick="Liferay.Popup.close(this);" />
      </div>
   </form>
</div>