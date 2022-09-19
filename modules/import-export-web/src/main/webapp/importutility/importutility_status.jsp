<%@page import="com.alepo.se.batchjob.model.BatchImportedRecords"%>
<%@page import="com.alepo.se.batchjob.model.BatchImportLogs"%>
<%@page import="com.alepo.se.batchjob.service.BatchImportLogsLocalServiceUtil"%>
<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%
   long logindex = ParamUtil.getLong(request,"recId");
   boolean fromimport = ParamUtil.getBoolean(request,"fromimport");
   boolean fromDeleteSubscriber = GetterUtil.getBoolean(request.getParameter("fromDeleteSubscriber"),false);
   String tableIdentifier = "otable"+logindex;
   BatchImportLogs batchImportStatusObj = BatchImportLogsLocalServiceUtil.getBatchImportLogs(logindex);
   String strutsPath = "/importutility/importutility_action"; 
   //actionURL.setParameter("struts_action",strutsPath);
   actionURL.setParameter("CMD", "getImportStatus");   
   
   //String pushVariables = "table.BatchImportedRecords.BatchImportLogIndex:"+batchImportStatusObj.getBatchImportLogIndex();
	 
%>
<fieldset style="width:45%;float:left;min-height:205px;" class="fl crudform" id="statusFieldset_<%=batchImportStatusObj.getBatchImportLogIndex() %>">
            <legend>
                <label><liferay-ui:message key="BATCHIMPORT_DETAILS"/></label>
            </legend>         
	         <table class="taglib-search-iterator" width="90%">
	            <tr>
	               <td width="200"> <label> <liferay-ui:message key="BatchImportLogs_BatchImportLogIndex"/></label> </td>
	               <td align="LEFT">
	               		<span id="import_status_identifier_<%=batchImportStatusObj.getBatchImportLogIndex() %>"><%=batchImportStatusObj.getBatchImportLogIndex() %></span>
	               </td>	               
	            </tr>
	             <tr>
	               <td width="200"> <label><liferay-ui:message key="BatchImportLogs_CURRENTSTUTS"/></label> </td>
	               <td align="LEFT">
	               		<span id="status_<%=batchImportStatusObj.getBatchImportLogIndex() %>"><% if(batchImportStatusObj.getStatus() == 1){ %>
	               			Running
	               		<% }else if(batchImportStatusObj.getStatus() == 2){ %>
	               			Finished
	               		<% }else if(batchImportStatusObj.getStatus() == 3){ %>
	               			Cancelled
	               		<% }else if(batchImportStatusObj.getStatus() == 5){ %>
	               			Failed
	               		<% } %>	</span>               		
	               </td>	               
	            </tr>
	            <tr>
	               <td width="200"> <label> <liferay-ui:message key="BatchImportLogs_ImportedBy"/></label> </td>
	               <td align="LEFT">
	               		<%=batchImportStatusObj.getImportedBy() %>
	               </td>	               
	            </tr>
	             <tr>
	               <td width="200"> <label> <liferay-ui:message key="NUMBER_OF_THREADS"/></label> </td>
	               <td align="LEFT">
	               		<%=batchImportStatusObj.getNumOfThreads() %>
	               </td>	               
	            </tr>
	             <tr>
	               <td width="200"> <label> <liferay-ui:message key="BatchImportLogs_ImportFileName"/></label> </td>
	               <td align="LEFT">
	               		<%=batchImportStatusObj.getImportFileName() %>
	               </td>	               
	            </tr>
	            <tr>
	               <td> <label> <liferay-ui:message key="BatchImportLogs_DOWNLOADFILE"/></label> </td>
	               <td align="LEFT">
	               		<div id="downloadFileLink_<%=batchImportStatusObj.getBatchImportLogIndex() %>">
	               			<a href="#" onclick="return downloadFile('<%=batchImportStatusObj.getBatchImportLogIndex() %>');"><liferay-ui:message key="BatchImportLogs_DOWNLOADFILE_LINK"/></a>
	               		</div>
	               </td>	               
	            </tr>	            
       		  </table>
       		  <br />
       		  
       		  <hr />  
       		   		 
       		  <div class="actions">
       		  	 <% if(batchImportStatusObj.getStatus() == 1 && !fromDeleteSubscriber){ %>
       		  	 	<input type="button" class="remove-button btn btn-danger" onclick="return cancelImport('<%=batchImportStatusObj.getBatchImportLogIndex() %>')" id="cancel_button_<%=batchImportStatusObj.getBatchImportLogIndex() %>" value="<liferay-ui:message key="BATCHIMPORT_CANCELIMPORT" />"/>
       		  	 <% } %>       		  	 
       		  	<% if(!fromimport){ %>
       		  	 	<input id="cancel-button" type="button" class="cancel" onclick="obatchimporttable_cancelPage()" value="<liferay-ui:message key="BACK" />" />
       		  	 <% } %>
       		  	  <% if(fromDeleteSubscriber){ %>
                  <input id="cancel-button" type="button" class="cancel" onclick="redirectToDelSubcscriber()" value="<liferay-ui:message key="BACK" />" />
                <%}%>
       		  	  <% if(batchImportStatusObj.getStatus() == 1){ %>
       		  			 <span id="import_in_progress_<%=batchImportStatusObj.getBatchImportLogIndex() %>"><span class="processing" style="display:inline;padding:0 200px 0 0">&nbsp;</span></span>
       		  	 	 <% } %>  
       		  </div>
         </fieldset>
     
         <fieldset style="width:50%;float:right;min-height:205px" class="fl">
            <legend>
                <label><liferay-ui:message key="BATCHIMPORT_STATUSINFO"/></label>
            </legend>
            <span id="importInfo_<%=batchImportStatusObj.getBatchImportLogIndex() %>">
            	<%=batchImportStatusObj.getImportInfo() %>
            </span>
         </fieldset>
     <div style="clear:both"></div>
<script type="text/javascript">
function pushfunction(form, data){
       data['appFilter'] = "table.BatchImportedRecords.BatchImportLogIndex:"+ <%=batchImportStatusObj.getBatchImportLogIndex()%>
}
</script>
<alepo-datatable:datatable tableIdentifier="<%=tableIdentifier %>"
   datatableColumns="
	   table.BatchImportedRecords.RecordIndex,
	   table.BatchImportedRecords.ErrorCode,
	   table.BatchImportedRecords.ErrorMessage,	
	   table.BatchImportedRecords.RecordData"
   sDom = '<\"alptabletop\"l>r<\"alptablewrapper\"t>ip<\"alptablebottom\">'	   	
   languageKeyPrefix="BATCHIMPORTROWS"
   addUpdateWithPopup="false"
   aaSorting="[[ 0, 'desc' ]]"	
   addVisible="false"
   beforecallbackfunction="pushfunction"
   entityClass="<%=BatchImportedRecords.class.getName() %>"
   sAjaxSource="<%=cleanResourceURL.toString() %>"
   processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
   queryId="importlogs.recordslist">
   <fnrender columnIndex="1">
      return row['ErrorCode'];
   </fnrender>
</alepo-datatable:datatable>
<script>
   jQuery(document).ready(function() {		
	 <% if(batchImportStatusObj.getStatus() == 1){ %>		 	
	 	updateImportStatus('<%=batchImportStatusObj.getBatchImportLogIndex() %>');
	 <% }else if(fromimport){%>
		updateImportStatus('<%=batchImportStatusObj.getBatchImportLogIndex() %>');
	 <% }%>	
	});
   
   function redirectToDelSubcscriber(){
	    $(location).attr('href', '/group/admin/add-end-customer')
	  }
	  function updateImportStatus(importLogIndex){    
	    if($("#import_status_identifier_"+importLogIndex).length > 0){          
	      $.ajax({
	        url:  '<%=actionURL%>',
	        type: 'POST', 
	        dataType: 'json',
	        data: {"batchImportLogIndex" : importLogIndex},
	        async: false,      
	        success: function(data) {
	          var entity = data.entity;
	          var status;
	          if((entity.Status == 2)) {
	            status =  "Finished";  
	          }else if((entity.Status == 3)) {
	            status = "Cancelled";  
	          }else if((entity.Status == 5)) {
	            status =  "Failed";  
	          }else if((entity.Status == 1)) {
	            status =  "Running";  
	          }else{
	            status =  "Queued";
	          }
	          $("#status_"+entity.BatchImportLogIndex).html(status);
	          $("#importInfo_"+entity.BatchImportLogIndex).html(entity.ImportInfo);
	          if(entity.Status !=1 ){
	            $("#cancel_button_"+entity.BatchImportLogIndex).remove();
	            $("#import_in_progress_"+entity.BatchImportLogIndex).remove();
	          }
	          if(entity.Status == 1){            
	            setTimeout(function(){updateImportStatus(entity.BatchImportLogIndex);}, 1000);
	          }  
	          window['otable'+ entity.BatchImportLogIndex].draw(true);    
	        },
	        error: function(error, data){
	        }
	      });
	    }
	  }
	  
</script> 

