<%@ include file="../init.jsp"%>

<script type="text/javascript">

	var billTestTargetMap = new Map();
	<%
	
	Log logger = LogFactoryUtil.getLog("importtargetlist_form_jsp");
	
	String pNameImportTarget = "importutility_WAR_importexport"; 
    long plidValImportTarget=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pNameImportTarget);
	PortletURL importTargetURL = PortletURLFactoryUtil.create(request, pNameImportTarget, plidValImportTarget, PortletRequest.ACTION_PHASE);
	importTargetURL.setParameter("CMD", "importUserList");
	
	List<BillTestTarget> billTestTargetList = null;
	
	try {
		billTestTargetList = BillTestTargetLocalServiceUtil.getBillTestTargets(0,BillTestTargetLocalServiceUtil.getBillTestTargetsCount());
		
		for(BillTestTarget billTestTarget : billTestTargetList){%>
		
			billTestTargetMap.set("<%=billTestTarget.getBillTestTargetName()%>",
			"<%=billTestTarget.getBillTestTargetDescription()%>");
			
		<%}
		
	} catch (SystemException e) {
		logger.error("Error occurred: "+e.getMessage());
	}	
 %>
	


jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-usersimport-form', true,true);
	
	for (var key of billTestTargetMap.keys()) {
	    var option = $("<option>");
		option.val(key);
		$("#testTargetNameList").append(option);
	}
});

function submitForm(){
	if ($('#appendCheck').prop('checked')) {
		$('#append').val('false');
    } 
}

function showImportOptions(){
	var key = $("#testTargetName").val();
	if (billTestTargetMap.has(key)) {
		$("#description").val(billTestTargetMap.get(key));
		$('#importOptions').css('display', '');
	} else {
		$("#description").val('');
		$('#importOptions').css('display', 'none');
	}
}
function onSuccessExecute(data){
		<%session.setAttribute("success", "true");%>
		parent.window.$('#backUrl').click();
}
</script>

<div class="uploadContentsDiv">
   		<form id="alepo-usersimport-form" class="crudform card" enctype="multipart/form-data" action="<%=importTargetURL %>" method="POST" onLoad="onLoad()">
      		<alepo-core:div class="row px-4 pt-2">
         		<alepo-core:div class="col-md-6 pb-2" >
            		<alepo-core:div class="row">
               			<label><alepo-core:message key="TEST_TARGET" /><font color="red">*</font> </label>
            		</alepo-core:div>
            		<alepo-core:div class="row">
               			<input type="text" list="testTargetNameList" id="testTargetName" name="testTargetName"
               			onchange="showImportOptions()" class="required"></input> <datalist id="testTargetNameList"></datalist>
            		</alepo-core:div>
         		</alepo-core:div>
         		<alepo-core:div class="col-md-6 pb-2" >
           			 <alepo-core:div class="row">
           			 	<div class="col-3 pl-0">
           			 		<label> <liferay-ui:message key="DATA_FILE" /> <font color="red">*</font> <br> (Only *.txt file)</label>
           			 	</div>
              		 	<div class="col-9 pt-2">
              		 		<input type="file" name="dataFile" class="dataInputFile required" style="display:none;" id="fileInput" accept="text/plain">
              		 		<button type ="button" class="btn btn-primary chooseButton required" onclick="$('#fileInput').click();" name="dataFile"><i class="fa-solid fa-file btn-icon"></i>
              		 		<liferay-ui:message key="CHOOSE_FILE" /></button>
                            <span class="file-name" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
              		 	</div>
            		</alepo-core:div>
         		</alepo-core:div>
         		<alepo-core:div class="col-md-6 pb-2" >
            		<alepo-core:div class="row">
              			<label><liferay-ui:message key="Description" /><font color="red">*</font></label>
            		</alepo-core:div>
           			 <alepo-core:div class="row">
               			<textarea name="description" id="description" class="required" maxchars="750"></textarea>
            		</alepo-core:div>
         		</alepo-core:div>
         		<alepo-core:div class="col-md-6 pb-2" id="importOptions" style="display: none">
            		<alepo-core:div class="row">
              			<alepo-core:check id="appendCheck" name="appendCheck" checked="false" />
              			<input type="hidden" id="append" name="append" value="true">
              			<label><alepo-core:message key="OVERWRITE" /></label>
            		</alepo-core:div>
         		</alepo-core:div>
         		<alepo-core:div class="col-md-6 pb-2 uploadProgressDiv" style="display: none">
            		<alepo-core:div class="row">
              			<label> <liferay-ui:message key="FILE_UPLOAD_STATUS" /></label>
            		</alepo-core:div>
           			 <alepo-core:div class="row">
               			<div class="progress">
							<div class="bar"></div>
							<div class="percent">0%</div>
						</div>
						<div id="status"></div>
						<div style="clear: both"></div>
            		</alepo-core:div>
         		</alepo-core:div>
      		</alepo-core:div>
      		<div class="actions alepo-card-footer p-3 mx-2"> 
				<alepo-core:submit id="save-button" class="save-button" value="Save" iconClass="fa-solid fa-floppy-disk btn-icon" languageKey="SAVE" onClick="submitForm();" />
				<button type="reset" class="reset-button" id="reset-button"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
				</button>
				<alepo-core:button id="cancel-button" languageKey="Cancel" iconClass="fa-solid fa-xmark btn-outline-icon"  dependson="cancel" onclick="Liferay.Popup.close(this);" />
      		</div>
   		</form>
</div>