<%@ include file="../init.jsp" %>
<jsp:directive.page import="org.json.JSONObject"/>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<script type="text/javascript" language="javascript" src="/o/import-export/js/formatting.js"></script>
<%
   String mode=request.getParameter("CMD");
   PortletURL renderURL2 = renderResponse.createRenderURL();
   String strutsPath = "/importutility/importutility_action";
   actionURL.setParameter("CMD", "import");

  renderURL.setParameter("mvcPath", "/importutility/importutility_view.jsp");

	renderURL2.setWindowState(LiferayWindowState.POP_UP);
	renderURL2.setParameter("mvcPath","/importutility/importutility_template.jsp");
	renderURL2.setParameter("CMD", "viewtemplate");
	Map<String,String> importOperations = ConfUtil.getInstance().getKeyValues("ImportOperations","");

	PortletURL renderURL3 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
  	renderURL3.setWindowState(LiferayWindowState.POP_UP);
  	renderURL3.setParameter("mvcPath","/importutility/importutility_status.jsp");
   	renderURL3.setParameter("CMD", "edit");

    Map<String, String> postimportOperations = ConfUtil.getInstance().getKeyValues("PostImportOperations", "");
    JSONObject jsonPostimportOperations = new JSONObject();
    for (Map.Entry<String, String> entry : postimportOperations.entrySet()) {
        jsonPostimportOperations.put(entry.getKey(), entry.getValue());
    }
    String jsonStringPostimportOperations = jsonPostimportOperations.toString();
 %>
<script type="text/javascript">
   jQuery(document).ready(function() {
   	makeAjaxSubmitUpload('alepo-usersimport-form', true,false);
   	$("[name=<portlet:namespace/>commandName]").change(function(){
   		var templateId = $("[name=<portlet:namespace/>commandName]").val();
   		if(templateId !=""){
   			$(".importOperations").show();
   		}else{
   			$(".importOperations").hide();
   		}
   	});
    $('#fileInput').change(function() {
            var fileName = $(this).val().split('\\').pop();
            $('#fileName').text(fileName || '<liferay-ui:message key="NO_FILE_CHOSEN" />');
        });
   });
   function showTemplate(){
   	var templateId = $("[name=<portlet:namespace/>commandName]").val();
   	modalPopup('<liferay-ui:message key="BATCHIMPORT_TEMPLATE"/>','<%=renderURL2%>&templateName='+templateId,850,500);
   	return false;
   }

   function viewStatusInfo(entityData){
	   $("#importStatusDiv").show();
	    $("#importStatusDiv").html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
		displayPage('<%=renderURL3%>&fromimport=true&recId='+entityData.BatchImportLogIndex, 'importStatusDiv', 'viewStatusDummy','uploadContentsDiv');
   }
   function viewStatusDummy(data){}

   var postimportOperations = JSON.parse('<%= jsonStringPostimportOperations %>');

    function updatePostImportOperation() {
      var commandNameDropdown = document
          .querySelector('[name="<portlet:namespace/>commandName"]');
      var postImportOperationDropdown = document
          .getElementById('postImportOperation');

      postImportOperationDropdown.innerHTML = '<option value=""><liferay-ui:message key="None"/></option>';

      var selectedCommand = commandNameDropdown.value;
      var relatedValue = postimportOperations[selectedCommand];
      if (relatedValue) {
        postImportOperationDropdown.innerHTML = '';
        var optionElement = document.createElement('option');
        optionElement.value = relatedValue;
        optionElement.textContent = relatedValue;
        optionElement.selected = true;
        postImportOperationDropdown.appendChild(optionElement);
      }
    }

document.querySelector('[name="<portlet:namespace/>dataFile"]').addEventListener('change', function(e) {
    const file = e.target.files[0];
    if (!file) {
        return;
    }

    // Remove any existing error message
    const existingError = document.querySelector('label.error[for="fileInput"]');
    if (existingError) {
        existingError.remove();
    }

    // Function to show error
    const showError = (message) => {
        const errorLabel = document.createElement('label');
        errorLabel.className = 'error';
        errorLabel.setAttribute('for', 'fileInput');
        errorLabel.style.color = 'red';
        errorLabel.textContent = message;
        const fileNameSpan = document.getElementById('fileName');
        fileNameSpan.parentNode.insertBefore(errorLabel, fileNameSpan.nextSibling);
    };

    // Validate mime type
    const validMimeType = "text/plain";
    if (!file.type.match(validMimeType)) {
        showError('<liferay-ui:message key="INVALID_FILE_TYPE_TEXT" />');
        e.target.value = ''; // Clear the file input
        return;
    }

    // Validate file is not empty
    if (file.size === 0) {
        showError('<liferay-ui:message key="FILE_EMPTY" />');
        e.target.value = ''; // Clear the file input
        return;
    }

    const reader = new FileReader();
    reader.onload = function(e) {
        const content = e.target.result;
        const firstLine = content.split('\n')[0].trim();
        const regex = /^\s*@\s*(?:[^\s@]+\s*@\s*)(?:\|\s*@\s*[^\s@]+\s*@\s*)*$/;

        if (!regex.test(firstLine)) {
            showError('<liferay-ui:message key="INVALID_FILE_FORMAT" />');
            document.getElementById('import-button').disabled = true;
        } else {
            // Remove error label if exists
            const existingError = document.querySelector('label.error[for="fileInput"]');
            if (existingError) {
                existingError.remove();
            }
            // Enable submit button if all validations pass
            document.getElementById('import-button').disabled = false;
        }
    };

    reader.onerror = function() {
        showError('<liferay-ui:message key="ERROR_READING_FILE" />');
        e.target.value = ''; // Clear the file input
    };
    
    reader.readAsText(file);
});

// Disable submit button initially
document.getElementById('import-button').disabled = true;
</script>

<div class="card uploadContentsDiv">
<form id="alepo-usersimport-form" class="crudform" enctype="multipart/form-data" name="<portlet:namespace/>fm" action="<%=actionURL %>" method="POST">
  <h4 class="alepo-card-header generic-text-color"> <liferay-ui:message key="IMPORT_DATA"/></h4>
  	  <div class="alepo-card-body taglib-search-iterator">
		      <div class="row px-4 pb-2">
            <div class="col-md-3">
              <label><liferay-ui:message key="COMMAND_NAME"/> <font color="red">*</font></label>
            </div>
            <div class="col-md-3">
              <select name="<portlet:namespace/>commandName" class="required" onchange="updatePostImportOperation()">
                <option value=""><liferay-ui:message key="SELECT"/></option>
                <%
                if(importOperations!=null){
                  for (Map.Entry<String, String> entry : importOperations.entrySet())
                { %>
                  <option value="<%=entry.getKey() %>"><%=entry.getValue() %></option>
                  console.log("Key: " + <%=entry.getKey() %> + "value " + <%=entry.getValue() %>);
                <% }} %>
              </select>

              <a href="#" onclick="return showTemplate();" class="importOperations" style="display:none" title="<liferay-ui:message key="VIEW_TEMPLATE_DISCLAIMER"/>" data-toggle="popover" data-trigger="hover" data-placement="right">View Template</a>
            </div>
          </div>
          <div class="row px-4 pb-2">
            <div class="col-md-3">
              <label> <liferay-ui:message key="DATA_FILE"/><font color="red">*</font> (Only *.txt file)</label>
            </div>
            <div class="col-md-3">
              <input style="display:none;" type="file" id="fileInput" name="<portlet:namespace/>dataFile" class=" dataInputFile required" accept="text/plain">
              <button type ="button" class="btn btn-primary chooseButton required" onclick="document.getElementById('fileInput').click();" name="<portlet:namespace/>dataFile"><i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" /></button>
              <span class="file-name" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
            </div>
          </div>
          <div class="row px-4 pb-4">
            <div class="col-md-3">
              <label><liferay-ui:message key="NUMBER_OF_THREADS"/></label>
            </div>
            <div class="col-md-3">
              <select name="<portlet:namespace/>numberOfThreads" class="required">
                <option value="1">1</option>
                 <option value="10">10</option>
                 <option value="20">20</option>
                 <option value="30">30</option>
              </select>
            </div>
          </div>
          <div class="row px-4 pb-2" style="display: none;">
            <div class="col-md-3">
              <label><liferay-ui:message key="POST_IMPORT_OPERATIONS"/></label>
            </div>
            <div class="col-md-3">
              <select name="<portlet:namespace/>postImportOperation" id="postImportOperation">
                <option value=""><liferay-ui:message key="None"/></option>
            </select>
            </div>
          </div>
          <div class="row px-4 pb-2 uploadProgressDiv" style="display:none">
             <div class="col-md-3">
              <label> <liferay-ui:message key="FILE_UPLOAD_STATUS"/></label>
            </div>
            <div class="col">
              <div class="progress">
	              <div class="bar"></div >
	              <div class="percent">0%</div >
	            </div>
	            <div id="status"></div>
	            <div style="clear:both"></div>
            </div>
          </div>
      </div>
      <div class="actions alepo-card-footer p-3 mx-2">
      	<div id="importStatusDiv"></div>
        <button type="submit" class="btn btn-primary" id="import-button"> <i class="fa-solid fa-upload btn-icon"></i><liferay-ui:message key="UPLOAD_AND_IMPORT"/>
        </button>
        <button type="button" style="display:none" class="cancel-button" id="cancel-import-button"><i class="fa-solid fa-stop btn-outline-icon"></i><liferay-ui:message key="STOP_IMPORT"/>
        </button>
        <button class="cancel-button cancel btn btn-outline-secondary" type="button" onClick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
        </button>
      </div>
</form>
</div>