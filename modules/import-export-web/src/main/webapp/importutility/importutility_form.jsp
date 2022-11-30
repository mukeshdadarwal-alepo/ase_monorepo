<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%
   String mode=request.getParameter("CMD");
   PortletURL renderURL2 = renderResponse.createRenderURL();
   String strutsPath = "/importutility/importutility_action"; 
   //actionURL.setParameter("struts_action",strutsPath);
   actionURL.setParameter("CMD", "import");
   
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
	    $("#importStatusDiv").html('<span class="processing">&nbsp;</span>');
		displayPage('<%=renderURL3%>&fromimport=true&recId='+entityData.BatchImportLogIndex, 'importStatusDiv', 'viewStatusDummy','uploadContentsDiv');
   }
   function viewStatusDummy(data){}
</script>

   <div class="uploadContentsDiv">
      <form id="alepo-usersimport-form" class="crudform" enctype="multipart/form-data" name="<portlet:namespace/>fm" action="<%=actionURL %>" method="POST">
         <fieldset> 
            <legend>
               <liferay-ui:message key="IMPORT_DATA"/>
            </legend>
            <div class="flipbox">
               <table class="taglib-search-iterator" width="90%">
                  <tr>
                     <td >
                       <label><liferay-ui:message key="COMMAND_NAME"/> <font color="red">*</font></label>
                     </td>
                     <td align="LEFT">
                        <select name="<portlet:namespace/>commandName" style="width: 210px;" class="required" >
                         	  <option value=""><liferay-ui:message key="SELECT"/></option>
                              <% 
                              if(importOperations!=null){
                             	 for (Map.Entry<String, String> entry : importOperations.entrySet())
                              { %>
                              		  <option value="<%=entry.getKey() %>"><%=entry.getValue() %></option>
                              <% }} %>                           
                        </select>
                        <a href="#" onclick="return showTemplate();" class="importOperations" style="display:none">View Template</a>
                     </td>
                  </tr>
                <tr>
                 <td width="250">
                       <label> <liferay-ui:message key="DATA_FILE"/>
                        <font color="red">*</font> (Only *.txt file)</label>
                     </td>
                     <td><input type="file" name="<portlet:namespace/>dataFile" class="required" accept="*.txt"></td>
                  </tr>
                  <tr>
                     <td >
                        <label><liferay-ui:message key="NUMBER_OF_THREADS"/></label>
                     </td>
                     <td align="LEFT">
                        <select name="<portlet:namespace/>numberOfThreads" style="width: 50px;" class="required">
                           <option value="1">1</option>
                           <option value="10">10</option>
                           <option value="20">20</option>
                           <option value="30">30</option>
                        </select>
                     </td>
                  </tr>
                  <tr class="uploadProgressDiv" style="display:none">
                  	<td>  			      
	                    <label> <liferay-ui:message key="FILE_UPLOAD_STATUS"/></label>
	                  </td>
	                  <td >
	                     <div class="progress">
	                        <div class="bar"></div >
	                        <div class="percent">0%</div >
	                     </div>
	                     <div id="status"></div>
	                     <div style="clear:both"></div>				                
                  	</td>
                  </tr>
               </table>
               <br/>
               <hr/>
               <br/>
               <div class="actions">
                  <input type="submit" class="add-button" id="import-button" value="<liferay-ui:message key="UPLOAD_AND_IMPORT"/>" />    
                  <input type="button" style="display:none" class="cancel-button" id="cancel-import-button" value="<liferay-ui:message key="STOP_IMPORT"/>" />
                  <input id="cancel-button" type="button" class="back" onclick="obatchimporttable_cancelPage()" value="<liferay-ui:message key="CANCEL" />" /> 
               </div>
            </div>
         </fieldset>
      </form>
   </div>
  
<div id="importStatusDiv"></div>
  