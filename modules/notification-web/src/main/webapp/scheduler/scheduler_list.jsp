<%@page import="com.alepo.se.notification.processor.SchedulerAjaxProcessor"%>
<%@ include file="../init.jsp"%>
<%
    //added ajax specific code
    actionURL.setParameter("CMD", "RemoveScheduleEvent");
    actionURL.setParameter("ENTITY", Event.class.getName());
    //
    ResourceURL serverProcessingPath = renderResponse.createResourceURL();
    serverProcessingPath.setParameter("CMD", "ListScheduledEvents");
    //
    PortletURL actionURLPause = renderResponse.createActionURL();
    actionURLPause.setWindowState(WindowState.NORMAL);
    actionURLPause.setParameter("CMD", "PauseEvent");
    actionURLPause.setParameter("ENTITY", Event.class.getName());
    //
    PortletURL actionURLResume = renderResponse.createActionURL();
    actionURLResume.setWindowState(WindowState.NORMAL);
    actionURLResume.setParameter("CMD", "ResumeEvent");
    actionURLResume.setParameter("ENTITY", Event.class.getName());
    //
    PortletURL actionURLExecute = renderResponse.createActionURL();
    actionURLExecute.setWindowState(WindowState.NORMAL);
    actionURLExecute.setParameter("CMD", "ExecuteNow");
    actionURLExecute.setParameter("ENTITY", Event.class.getName());
%>
<script type="text/javascript">
	function changeStatus(status,jobid){
		if(status=="NORMAL"){
			$.ajax({
				url:  '<%=actionURLPause%>',
				type: 'POST',
				dataType: 'json',
				data: {'jobId':jobid},
				beforeSend: function(){
					$(".response").remove();
					$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Processing...</h3>' });
					return true;
				},
				success: function(result) {
					oTableScheduler.draw(false);
					$.unblockUI();
				},
				error: function(data)
				{
					oTableScheduler.draw(false);
					$.unblockUI();
				}
			});
		}else{
			$.ajax({
				url:  '<%=actionURLResume%>',
				type: 'POST',
				dataType: 'json',
				data: {'jobId':jobid},
				beforeSend: function(){
					$(".response").remove();
					$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Processing...</h3>' });
					return true;
				},
				success: function(result) {
					oTableScheduler.draw(false);
					$.unblockUI();
				},
				error: function(data)
				{
					oTableScheduler.draw(false);
					$.unblockUI();
				}
			});
		}
		return false;
	}
	function executeNow(jobid){
		$.ajax({
			url:  '<%=actionURLExecute%>',
			type: 'POST',
			dataType: 'json',
			data: {'jobId':jobid},
			beforeSend: function(){
				$(".response").remove();
				$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Processing...</h3>' });
				return true;
			},
			success: function(result) {
				//$('#alepo-nodes-list').parent('<filedset>').before('<span class="response portlet-msg-success"> Event triggered successfully. </span>');
				showSuccessAlert($('#alepo-nodes-list'), "Event triggered successfully");
				$.unblockUI();
				oTableScheduler.draw(false);
			},
			error: function(data)
			{		
				showErrorAlert($('#alepo-nodes-list'), getResponseMessageWithCovertedCode(data));
				//$('#alepo-nodes-list').parent('<filedset>').before('<span class="response portlet-msg-error"> Failed to trigger event. </span>');		
				$.unblockUI();
			}
		});
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableScheduler"
	datatableColumns="
	checkBox,
	jobName,
	eventId,
	cronText,
	startDate,
	endDate,
	lastFireDate,
	nextFireDate,
	state"
	searchColumns="eventId"
	queryId="notification.event_list" 
	languageKeyPrefix="EVENT"
	sortedColumnIndex="1,2"
	hiddenColumnsIndex="1" 
	aaSorting="[[ 1, 'asc' ]]"
	deleteKeyColumnIndex="1"
	processorClass="<%=SchedulerAjaxProcessor.class.getName()%>"
	deleteVisible="false" 
	addVisible="false"
	entityClass="<%=Event.class.getName()%>"
	showSearchColumnPreferences="false">
	
	<searchColumnCriterias columnName="eventId">
		eq=Equals,ne=Not Equals,like=Contains
	</searchColumnCriterias>
	
	<fnrender columnIndex="8">
		var link ='';
		var status = data;
		if(status=="NORMAL"){
			link +=  "Running - "+"[<a href='#' onclick='return changeStatus(\""+status+"\",\""+row['jobName']+"\")'><liferay-ui:message key='SCHEDULER_CLICK_TO_PAUSE'/></a>]<br>" ;
		}else{
			link +="Paused - "+"[<a href='#' onclick='return changeStatus(\""+status+"\",\""+row['jobName']+"\")'><liferay-ui:message key='SCHEDULER_CLICK_TO_START'/></a>]<br>" ;
		}
		return link + "<a href='#' onclick='return executeNow(\""+row['eventId']+"\")'><liferay-ui:message key='SCHEDULER_TRIGGER_NOW'/></a>";
	</fnrender>
	<actionHTML>
		 <button type="button" class="delete-button float-right" id="oTableScheduler_delete-button" 
        onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableScheduler,'oTableScheduler-list','','json');" 
        style="display: none;"><i class="fa-regular fa-trash-can btn-icon"></i><liferay-ui:message key="DELETE"/>
       </button>
	</actionHTML> 
</alepo-datatable:datatable>