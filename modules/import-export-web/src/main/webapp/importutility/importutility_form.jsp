<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<script type="text/javascript" language="javascript" src="/o/import-export/js/formatting.js"></script>
<%
   String mode=request.getParameter("CMD");
   PortletURL renderURL2 = renderResponse.createRenderURL();
   String strutsPath = "/importutility/importutility_action"; 
   //actionURL.setParameter("struts_action",strutsPath);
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
   
   document.getElementById('fileInput').addEventListener('change', function(event) {
       // Get the selected file
       const file = event.target.files[0];
       const fileNameDisplay = document.getElementById('fileName');
       if (file) {
    	   fileNameDisplay.textContent = file.name;
       }
       else{
    	   fileNameDisplay.textContent = 'No file chosen';
       }
   });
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
              <select name="<portlet:namespace/>commandName" class="required" >
                <option value=""><liferay-ui:message key="SELECT"/></option>
                <% 
                if(importOperations!=null){
                  for (Map.Entry<String, String> entry : importOperations.entrySet())
                { %>
                  <option value="<%=entry.getKey() %>"><%=entry.getValue() %></option>
                  console.log("Key: " + <%=entry.getKey() %> + "value " + <%=entry.getValue() %>);
                <% }} %>                           
              </select>
              
              <a href="#" onclick="return showTemplate();" class="importOperations" style="display:none">View Template</a>
            </div>
          </div>
          <div class="row px-4 pb-2">
            <div class="col-md-3">
              <label> <liferay-ui:message key="DATA_FILE"/><font color="red">*</font> (Only *.txt file)</label>
            </div>
            <div class="col-md-3">
              <input style="display:none;" type="file" id="fileInput" name="<portlet:namespace/>dataFile" class="required" accept="text/plain">
              <button type ="button" class="btn btn-primary required" onclick="document.getElementById('fileInput').click();" name="<portlet:namespace/>dataFile"><i class="fa-solid fa-file"></i> Choose File</button>
              <span class="file-name" id="fileName">No file chosen</span>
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