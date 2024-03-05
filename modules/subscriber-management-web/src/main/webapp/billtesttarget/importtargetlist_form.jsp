<%@ include file="../init.jsp"%>





<script type="text/javascript">



	
	
	var billTestTargetMap = new Map();
	<%
	
	Log logger = LogFactoryUtil.getLog("importtargetlist_form_jsp");
	actionURL.setParameter("CMD", "importUserList");
	List<BillTestTarget> billTestTargetList = null;
	
	try {
		billTestTargetList = BillTestTargetLocalServiceUtil.getBillTestTargets(0,BillTestTargetLocalServiceUtil.getBillTestTargetsCount());
		
		for(BillTestTarget billTestTarget : billTestTargetList){%>
		
			billTestTargetMap.set("<%=billTestTarget.getBillTestTargetName()%>",
			"<%=billTestTarget.getBillTestTargetDescription()%>");
			//alert("qwerty");
			
		<%}
		
	} catch (SystemException e) {
		// TODO Auto-generated catch block
		logger.error("Error occurred: "+e.getMessage());
	}
 %>
	//alert(billTestTargetMap.keys);
	var dataList = document.getElementById("testTargetNameList");
	var keys = new String(billTestTargetMap.keys);
	var names = keys.split(",");
	names.forEach(function(item){
		//alert(item);
		var option = document.createElement('option');
		option.value = item;
		dataList.appendChild(option);
	});



function submitForm(){
	
	var actionURL = '${actionURL}';
	var append = 'true';
	if(document.getElementById("append").checked){
		append = 'false';
	}
	//alert(append);
	document.getElementById("append").value = append;
	jQuery(document).ready(function() {
   	makeAjaxSubmit('alepo-usersimport-form', true,true);
   });
}




function showImportOptions(){
	console.log(billTestTargetMap);
	var key = document.getElementById("testTargetName").value;
	if(billTestTargetMap.contains(key)){
		document.getElementById("description").value = billTestTargetMap.get(key);
		document.getElementById("importOptions").style.display = 'table-row';
	}
	else{
		document.getElementById("description").value = '';
		document.getElementById("importOptions").style.display = 'none';
	}
}
function onSuccessExecute(data){
		$('#alepo-usersimport-form').find('#cancel-button').click();	
		<%session.setAttribute("success", "true");%>
		$(location).attr('href', '/group/admin/test-bill-view')
		
		
	}

</script>
<div class="uploadContentsDiv">
	
         

<div class="card">
<form id="alepo-usersimport-form" class="crudform card"
		enctype="multipart/form-data" action="<%=actionURL %>" method="POST"
		onLoad="onLoad()">
        <h4 class="alepo-card-header generic-text-color">
			<div class="alepo-card-body">
				<div class="flipbox">
					<div class="taglib-search-iterator row px-4">
						<div class="col-md-6 pb-2">
							<div class="row"><label><alepo-core:message key="TEST_TARGET" /><font
									color="red">*</font> </label></div>
							<div class="row"><input type="text" list="testTargetNameList"
								id="testTargetName" name="testTargetName"
								onchange="showImportOptions()" class="required"> <datalist
									id="testTargetNameList">

								</datalist> </input></div>
						</div>
						<div class="col-md-6 pb-2">
							<div class="row"><label> <liferay-ui:message key="DATA_FILE" /> <font
									color="red">*</font> (Only *.txt file)
							</label></div>
							<div class="row"><input type="file" name="<portlet:namespace/>dataFile"
								class="required" accept="txt"></div>
						</div>
						<div class="col-md-6 pb-2">
							<div class="row"><label><liferay-ui:message key="Description" /><font
									color="red">*</font></label></div>
							<div class="row"><textarea name="<portlet:namespace/>description"
									id="description" class="required" maxchars="750"></textarea></div>
						</div>
						<div id="importOptions" class="col-md-6 pb-2" style="display: none">
							<div class="row"><label><input type="checkbox" id="append"
									name="append"></label></div>
							<div class="row"><label><alepo-core:message
										key="OVERWRITE" /><label>
										</div>
						</div>
						<div class="uploadProgressDiv col-md-6 pb-2" style="display: none">
							<div class="row"><label> <liferay-ui:message
										key="FILE_UPLOAD_STATUS" /></label></div>
							<div class="row">
								<div class="progress">
									<div class="bar"></div>
									<div class="percent">0%</div>
								</div>
								<div id="status"></div>
								<div style="clear: both"></div>
							</div>
						</div>
					</div>
					<br />
					<hr />
					<br />
					<div class="actions alepo-card-footer p-3 mx-2">
						<alepo-core:submit id="save-button" class="save-button"
							value="Save" languageKey="SAVE" onClick="submitForm();" />
						<input type="reset" class="reset-button" id="reset-button"
							value="<liferay-ui:message key="RESET"/>" />
						<alepo-core:button id="cancel-button" languageKey="Cancel"
							dependson="cancel" onclick="Liferay.Popup.close(this);" />
					</div>
				</div>
			</div>
	</form>
</div>
</div>