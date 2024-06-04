<%@page import="com.alepo.se.batchjob.model.BatchImportLogs"%>
<%@page import="com.alepo.se.batchjob.importutil.helper.BatchImportHelper"%>
<%@ include file="../init.jsp"%>
<%@page import="java.util.Date"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%

	BatchImportHelper.getInstance().cancelImportsPendingInShutdown();

%>
<!-- //TODO: Multiple jQuery references to be removed -->
<script>

var oldJQuery = jQuery.noConflict();
</script>
<script src="<%=ctxPath %>/js/jquery.js"></script>
<script src="<%=ctxPath %>/js/ajaxFormUpload.js"></script>
<script src="<%=ctxPath %>/js/script.js"></script>
<script>
var jqnew = jQuery.noConflict();
$ = jQuery = oldJQuery;
</script>
<style>
	.progress { position:relative; width:400px; border: 1px solid #ddd; padding: 1px; border-radius: 3px; float:left;}
	.bar { background-color: #B4F5B4; width:0%; height:20px; border-radius: 3px; }
	.percent { position:absolute; display:inline-block; top:3px; left:48%; }
	#status {float:left;padding:5px;}	
</style>
<%

	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL2.setParameter("CMD", "current");
	renderURL2.setParameter("mvcPath","/importutility/importutility_current.jsp");
	renderURL2.setWindowState(LiferayWindowState.POP_UP);
	
	String strutsPath = "/importutility/importutility_action"; 
    actionURL.setParameter("mvcPath","/importutility/importutility_status.jsp");
    actionURL.setParameter("CMD", "getImportStatus");   
    //actionURL2.setParameter("mvcPath",strutsPath);
    actionURL2.setParameter("CMD", "cancelImport");  
    
    ResourceURL actionURL3 = renderResponse.createResourceURL();
  //actionURL3.setParameter("mvcPath",strutsPath);
    actionURL3.setParameter("CMD", "downloadImportFile"); 
    
	   
%>
<script>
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
						setTimeout(function(){updateImportStatus(entity.BatchImportLogIndex);}, 10000);
					}	
					window['otable'+ entity.BatchImportLogIndex].draw(true);		
				},
				error: function(error, data){
				}
			});
		}
	}
	function cancelImport(importLogIndex){	
		var actionHTMLCancel;
		$.ajax({
			url:  '<%=actionURL2%>',
			type: 'POST', 
			dataType: 'json',
			data: {"batchImportLogIndex" : importLogIndex},
			async: false,		
			beforeSend: function(){
				$('.response').remove();
				actionHTMLCancel = $('#statusFieldset_'+importLogIndex).find('.actions').html();
				$('#statusFieldset_'+importLogIndex).find('.actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
				return true;
			}, 	
			success: function(data) {
				if(data.statusCode == 0)
		    	{				
					$('#statusFieldset_'+importLogIndex).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
					$('#statusFieldset_'+importLogIndex).find('.actions').html(actionHTMLCancel);
					updateImportStatus(importLogIndex);
					$("#cancel_button_"+importLogIndex).remove();
		    	}else{
		    		$('#statusFieldset_'+importLogIndex).before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
		    		$('#statusFieldset_'+importLogIndex).find('.actions').html(actionHTMLCancel);
			    }
			    
			},
			error: function(error, data){
				$('#statusFieldset_'+importLogIndex).before('<span class="response portlet-msg-error"> Unkown Error </span>');
				$('#statusFieldset_'+importLogIndex).find('.actions').html(actionHTMLCancel);	
			}
		});
	}
	
	function downloadFile(importLogIndex)
	{	
		window.open('<%=actionURL3%>&batchImportLogIndex='+importLogIndex);
	}
	jQuery(document).ready(function() {
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
</script>
<div id="content-panel">
<alepo-datatable:datatable 
	tableIdentifier="obatchimporttable"
	datatableColumns="
		checkbox,
		table.BatchImportLogs.BatchImportLogIndex,
		table.BatchImportLogs.ImportFileName,	
		table.BatchImportLogs.Status,	
		[d]table.BatchImportLogs.ImportDate,	
		table.BatchImportLogs.ImportedBy"	
	searchColumns="
		table.BatchImportLogs.BatchImportLogIndex,
		table.BatchImportLogs.Status,		
		table.BatchImportLogs.ImportFileName,
		[d]table.BatchImportLogs.ImportDate"
	languageKeyPrefix="BATCHIMPORT"
	addUpdateWithPopup="false"
	aaSorting="[[ 4, 'desc' ]]"	
	entityClass="<%=BatchImportLogs.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	addMvcPath="/importutility/importutility_form.jsp"
	updateMvcPath="/importutility/importutility_status.jsp"
	queryId="importlogs.list"
	deleteCMD="delete"
	deleteKeyColumnIndex="1"
	addVisible="true"
	deleteVisible="true"
	showUpdateLink = "true"
	dataColumnToAddDefaultDateSearch="table.BatchImportLogs.ImportDate">			
	<actionHTML>	
		 <input type="Button" class="btn btn-outline-primary float-right" value="<liferay-ui:message key="VIEW_IMPORTS_IN_PROGRESS"/>" onclick="displayPage('<%=renderURL2 %>','view-content-panel','showPageData');return false;"/>		
	</actionHTML>
	<searchColumnValues columnName="table.BatchImportLogs.Status">
		[multiselect]=All,2=Finished,3=Cancelled,5=Failed,0=Queued
	</searchColumnValues>
	<fnrender columnIndex="3">
		if((row['Status'] == 2)) {
			return "Finished";	
		}else if((row['Status'] == 3)) {
			return "Cancelled";	
		}else if((row['Status'] == 5)) {
			return "Failed";	
		}
		return "Queued";
	</fnrender>
</alepo-datatable:datatable>
</div>