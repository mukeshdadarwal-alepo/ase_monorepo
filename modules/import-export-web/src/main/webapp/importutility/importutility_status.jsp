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
   
	renderURL.setParameter("mvcPath", "/importutility/importutility_view.jsp");
   //String pushVariables = "table.BatchImportedRecords.BatchImportLogIndex:"+batchImportStatusObj.getBatchImportLogIndex();
%>
<div class="container-fluid">
<div class="row">
	<div class="col-md-6 pl-0">
		<div class="card">
  <h4 class="alepo-card-header generic-text-color"><label><liferay-ui:message key="BATCHIMPORT_DETAILS"/></label></h4>
  		<div class="alepo-card-body">
				<div class="row px-4">
					<div class="col-md-6">
						 <label> <liferay-ui:message key="BatchImportLogs_BatchImportLogIndex"/></label>
					</div>
					<div class="col-md-6">
						<span id="import_status_identifier_<%=batchImportStatusObj.getBatchImportLogIndex() %>"><%=batchImportStatusObj.getBatchImportLogIndex() %></span>
					</div>
					<div class="col-md-6">
						 <label><liferay-ui:message key="BatchImportLogs_CURRENTSTUTS"/></label>
					</div>
					<div class="col-md-6">
						<span id="status_<%=batchImportStatusObj.getBatchImportLogIndex() %>"><% if(batchImportStatusObj.getStatus() == 1){ %>
	               			Running
	               		<% }else if(batchImportStatusObj.getStatus() == 2){ %>
	               			Finished
	               		<% }else if(batchImportStatusObj.getStatus() == 3){ %>
	               			Cancelled
	               		<% }else if(batchImportStatusObj.getStatus() == 5){ %>
	               			Failed
	               		<% } %>	</span>  
					</div>
					<div class="col-md-6">
						 <label> <liferay-ui:message key="BatchImportLogs_ImportedBy"/></label>
					</div>
					<div class="col-md-6">
						<%=batchImportStatusObj.getImportedBy() %>
					</div>
					<div class="col-md-6">
						 <label> <liferay-ui:message key="NUMBER_OF_THREADS"/></label>
					</div>
					<div class="col-md-6">
						<%=batchImportStatusObj.getNumOfThreads() %>
					</div>
					<div class="col-md-6">
						 <label> <liferay-ui:message key="BatchImportLogs_ImportFileName"/></label>
					</div>
					<div class="col-md-6">
						<%=batchImportStatusObj.getImportFileName() %>	
					</div>
					<div class="col-md-6">
						 <label> <liferay-ui:message key="BatchImportLogs_DOWNLOADFILE"/></label>
					</div>
					<div class="col-md-6">
						<div id="downloadFileLink_<%=batchImportStatusObj.getBatchImportLogIndex() %>">
							<a href="#" onclick="return downloadFile('<%=batchImportStatusObj.getBatchImportLogIndex() %>');"><liferay-ui:message key="BatchImportLogs_DOWNLOADFILE_LINK"/></a>
						</div>	
					</div>
				</div>
			</div>
			<div class="actions alepo-card-footer p-3 mx-2">
       		  	 <% if(batchImportStatusObj.getStatus() == 1 && !fromDeleteSubscriber){ %>
					<button type="button" class="remove-button btn btn-danger" onclick="return cancelImport('<%=batchImportStatusObj.getBatchImportLogIndex() %>')" id="cancel_button_<%=batchImportStatusObj.getBatchImportLogIndex() %>"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="BATCHIMPORT_CANCELIMPORT" />
					</button>
       		  	 <% } %>       		  	 
       		  	<% if(!fromimport){ %>
					<button type="button" class="cancel-button btn btn-outline-secondary" onClick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-arrow-left btn-outline-icon"></i><liferay-ui:message key="BACK" />
					</button>
       		  	 <% } %>
       		  	  <% if(fromDeleteSubscriber){ %>
				  <button id="cancel-button" type="button" class="cancel" onclick="redirectToDelSubcscriber()"><i class="fa-solid fa-arrow-left btn-outline-icon"></i><liferay-ui:message key="BACK" />
				  </button>
                <%}%>
       		  	  <% if(batchImportStatusObj.getStatus() == 1){ %>
       		  			 <span id="import_in_progress_<%=batchImportStatusObj.getBatchImportLogIndex() %>"><span class="processing" style="display:inline;padding:0 200px 0 0"><i class="fa fa-spinner fa-spin"></i></span></span>
       		  	 	 <% } %>  
      </div>
</div>
	</div>
	<div class="col-md-6 pr-0">
		<div class="card">
  <h4 class="alepo-card-header generic-text-color"><label><liferay-ui:message key="BATCHIMPORT_DETAILS"/></label></h4>
  		<div class="alepo-card-body" style="min-height: 260px;">
				<div class="row px-4">
					<div class="col-md-3">
						 <label><liferay-ui:message key="BATCHIMPORT_STATUSINFO"/></label>
					</div>
					<div class="col-md-9">
						 <span id="importInfo_<%=batchImportStatusObj.getBatchImportLogIndex() %>">
            	<%=batchImportStatusObj.getImportInfo() %>
            </span>
					</div>
				</div>
			</div>
</div> 
	</div>
</div>
</div>
<div style="clear:both"></div>
<script type="text/javascript">
function pushfunction(form, data){
       data['appFilter'] = "table.BatchImportedRecords.BatchImportLogIndex:"+ <%=batchImportStatusObj.getBatchImportLogIndex()%> + ",table.BatchImportedRecords.ErrorCode:0:!="   ; 
}
</script>
<alepo-datatable:datatable tableIdentifier="<%=tableIdentifier %>"
   datatableColumns="
	   table.BatchImportedRecords.RecordIndex,
	   table.BatchImportedRecords.RecordData,
	   table.BatchImportedRecords.ErrorCode,
	   table.BatchImportedRecords.ErrorMessage"
   sDom = '<\"alptabletop\"l>r<\"alptablewrapper\"t>ip<\"alptablebottom\">'	   	
   languageKeyPrefix="BATCHIMPORTROWS"
   addUpdateWithPopup="false"
   aaSorting="[[ 0, 'desc' ]]"	
   addVisible="false"
   beforecallbackfunction="pushfunction"
   entityClass="<%=BatchImportedRecords.class.getName() %>"
   sAjaxSource="<%=cleanResourceURL.toString() %>"
   processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
   queryId="importlogs.recordslist"
   hiddenColumnsIndex="0"
   sortedColumnIndex="1"
   aaSorting="[[1,'asc']]">
   <fnrender columnIndex="2">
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

