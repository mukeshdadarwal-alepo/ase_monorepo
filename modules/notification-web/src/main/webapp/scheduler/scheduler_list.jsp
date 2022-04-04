<%@page import="com.alepo.se.notification.utils.SchedulerAjaxProcessor"%>
<%@ include file="../init.jsp"%>
<%
 	
	//added ajax specific code
	String strutsActionPath = "/notify/scheduler_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("CMD", "RemoveScheduleEvent");
	actionURL.setParameter("ENTITY", Event.class.getName());	
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	
	ResourceURL serverProcessingPath = renderResponse.createResourceURL();
	//serverProcessingPath.setParameter("struts_action", strutsActionPath);
	serverProcessingPath.setParameter("CMD", "ListScheduledEvents");	
	
	PortletURL actionURLPause = renderResponse.createActionURL();
	actionURLPause.setWindowState(WindowState.NORMAL);
	actionURLPause.setParameter("struts_action", strutsActionPath);
	actionURLPause.setParameter("CMD", "PauseEvent");
	actionURLPause.setParameter("ENTITY", Event.class.getName());	
	
	PortletURL actionURLResume = renderResponse.createActionURL();
	actionURLResume.setWindowState(WindowState.NORMAL);
	actionURLResume.setParameter("struts_action", strutsActionPath);
	actionURLResume.setParameter("CMD", "ResumeEvent");
	actionURLResume.setParameter("ENTITY", Event.class.getName());	
	
	
	PortletURL actionURLExecute = renderResponse.createActionURL();
	actionURLExecute.setWindowState(WindowState.NORMAL);
	actionURLExecute.setParameter("struts_action", strutsActionPath);
	actionURLExecute.setParameter("CMD", "ExecuteNow");
	actionURLExecute.setParameter("ENTITY", Event.class.getName());	
	
 %>
 
 <alepo-datatable:datatable tableIdentifier="oTableScheduler"	
	datatableColumns="jobName,
	messageBody,
	cronText,
	startDate,
	endDate,
	lastFireDate,
	nextFireDate,
	state,
	checkbox"
	queryId="notification.event_list" 	
	languageKeyPrefix="EVENT"
	sortedColumnIndex="0,1"
	aaSorting="[[ 0, 'asc' ]]"
	sAjaxSource="<%=serverProcessingPath.toString() %>"
	deleteVisible="false"
	addVisible="false"
	entityClass="<%=Event.class.getName()%>">
</alepo-datatable:datatable>