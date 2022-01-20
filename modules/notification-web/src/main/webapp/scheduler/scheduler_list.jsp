<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.product.ase.model.Event"%>
<alepo-core:help name="eventScheduler-guide"/>
<%
 	
	//added ajax specific code
	String strutsActionPath = "/notify/scheduler_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("CMD", "RemoveScheduleEvent");
	actionURL.setParameter("ENTITY", Event.class.getName());	
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	
	ResourceURL serverProcessingPath = renderResponse.createResourceURL();
	serverProcessingPath.setParameter("struts_action", strutsActionPath);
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
		<form id="alepo-nodes-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
			method="post">
			<div class="actions">			
				<input type="button" class="delete-button" value='Delete' onclick="confirmAndDeleteMultiple('<%=actionURL.toString()%>',oTableevent);" style="display: none">
			</div>
			<br/><br/>	
			<table id="alepo-nodes-table" class="display">
				<thead>
					<tr class="portlet-section-header results-header">
						<th>
							<liferay-ui:message key="JOB_NAME"/>
						</th>
						<th>
							<liferay-ui:message key="EVENT"/>
						</th>						
						<th>
							<liferay-ui:message key="CRON_TEXT"/>
						</th>
						<th>
							<liferay-ui:message key="START_DATE"/>
						</th>
						<th>
							<liferay-ui:message key="END_DATE"/>
						</th>
						<th>
							<liferay-ui:message key="LAST_FIRE_DATE"/>
						</th>
						<th>
							<liferay-ui:message key="NEXT_FIRE_DATE"/>
						</th>
						<th>
							<liferay-ui:message key="STATUS"/>
						</th>	
						<th>
							
						</th>					
						<th>
							<center><%=checkBox1%></center>
						</th>																	
					</tr>
				</thead>
				<tbody>
					<tr>
						<td colspan="2" class="dataTables_empty">
							Loading data from server
						</td>
					</tr>
				</tbody>
			</table>
		</form>	

<script type="text/javascript">
var searchColumns='';
var searchValues='';
var searchConditions='';
	var oTableevent	;
	jQuery(document).ready(function() {			
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableevent = jQuery('#alepo-nodes-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=serverProcessingPath%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {	
				 aoData.push( { "name": "noCache", "value":'<%=System.currentTimeMillis()%>' } );
				jQuery.getJSON( sSource, aoData, function (json) { 				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'flCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "jobName"  , "aTargets": [0], "bVisible": false},
								{"sName" : "messageBody"  , "aTargets": [1], "bSortable": false,
									"fnRender": function ( oObj ) {
										var obj = $.parseJSON(oObj.aData[1]);
										return obj.EventId;
									}	
								},
								{"sName" : "cronText"  , "aTargets": [2], "bSortable": false},
								{"sName" : "startDate"  , "aTargets": [3], "bSortable": false,
									"fnRender": function ( oObj ) {
										return (oObj.aData[3]) ;
									}	
								},
								{"sName" : "endDate"  , "aTargets": [4], "bSortable": false,
									"fnRender": function ( oObj ) {
										return (oObj.aData[4]) ;
									}	
								},		
								{"sName" : "lastFireDate"  , "aTargets": [5], "bSortable": false},
								{"sName" : "nextFireDate"  , "aTargets": [6], "bSortable": false},
								{"sName" : "state"  , "aTargets": [7], "bSortable": false,
									"fnRender": function ( oObj ) {
										var status = oObj.aData[7];
										if(status=="Running"){
											return "Running - "+"[<a href='#' onclick='return changeStatus(\""+status+"\",\""+oObj.aData[0]+"\")'>Click to Pause</a>]" ;
										}else{
											return "Paused - "+"[<a href='#' onclick='return changeStatus(\""+status+"\",\""+oObj.aData[0]+"\")'>Click to Start</a>]" ;
										}
									}
								},		
								{"sName" : "state"  , "aTargets": [8], "bSortable": false,
									"fnRender": function ( oObj ) {
										return "<a href='#' onclick='return executeNow(\""+oObj.aData[0]+"\")'>Trigger Now</a>";
									}
								},							
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [9],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
                  						return checkboxHtml;
									}
								}
				     		]
		});
	});	
	function changeStatus(status,jobid){
		if(status=="Running"){
			$.ajax({
				url:  '<%=actionURLPause%>',
				type: 'POST',
				dataType: 'json',
				data: {'jobId':jobid},
				beforeSend: function(){
					$(".response").remove();
					$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Processing...</h3>' });
					return true;
				},
				success: function(result) {
					oTableevent.fnDraw(false);
					$.unblockUI();
				},
				error: function(data)
				{
					oTableevent.fnDraw(false);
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
					$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Processing...</h3>' });
					return true;
				},
				success: function(result) {
					oTableevent.fnDraw(false);
					$.unblockUI();
				},
				error: function(data)
				{
					oTableevent.fnDraw(false);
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
				$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Processing...</h3>' });
				return true;
			},
			success: function(result) {
				$('#alepo-nodes-list').parent('<filedset>').before('<span class="response portlet-msg-success"> Event triggered successfully. </span>');
				$.unblockUI();
				oTableevent.fnDraw(false);
			},
			error: function(data)
			{		
				$('#alepo-nodes-list').parent('<filedset>').before('<span class="response portlet-msg-error"> Failed to trigger event. </span>');		
				$.unblockUI();
			}
		});
	}
</script>
