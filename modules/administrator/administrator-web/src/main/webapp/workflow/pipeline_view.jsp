<%@page import="com.alepo.se.administrator.model.PipelineOperations"%>
<%@page
	import="com.alepo.se.administrator.util.DelegateProcessotClassFinder"%>
<%@page
	import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@ include file="init_workflow.jsp"%>
<%@ page import="java.util.*"%>
<%
    Set<String> processorImplClasses = DelegateProcessotClassFinder.findDelegateProcessorSubclasses();

			ResourceURL operationsUrl = renderResponse.createResourceURL();
			operationsUrl.setParameter("struts_action", "/ase/pipelineportlet_action");
			operationsUrl.setParameter("processorType", SQLTableAjaxProcessor.class.getName());
			operationsUrl.setParameter("queryId", "operation.names");
			operationsUrl.setParameter("sColumns",
					"table.pipelineoperations.operationIndex,table.pipelineoperations.operationName");
			operationsUrl.setParameter("BLOCK_MODE", "true");

			PortletURL portletAction = renderResponse.createActionURL();
			portletAction.setParameter("struts_action", "/ase/pipelineportlet_action");
			portletAction.setParameter("ENTITY", PipelineOperations.class.getName());

			ResourceURL exportAction = renderResponse.createResourceURL();
			exportAction.setParameter("struts_action", "/ase/pipelineportlet_action");
			exportAction.setParameter("CMD", "exportOperations");

			ResourceURL importAction = renderResponse.createResourceURL();
			importAction.setParameter("struts_action", "/ase/pipelineportlet_action");
			importAction.setParameter("CMD", "importOperations");
%>
<div class="jiten" style="margin-left: -400px !important;">
	  
	<div id="pipeline-content">

		<a href="#modal" class="second">Pane.</a>
		
		<div class="fixed-controls">
			<div class="draggable">
				<div class="draggable-control">
					<img src="/o/administrator/images/Actions-office-chart-pie-icon.png" />
					<span>BeanShell</span>
				</div>
			</div>
			<div class="draggable">
				<div class="draggable-control">
					<img src="/o/administrator/images/bar-chart-icon.png" /> <span>Processor</span>
				</div>
			</div>
			<div class="draggable">
				<div class="draggable-control">
					<img src="/o/administrator/images/Pie-chart-icon.png" /> <span>Condition</span>
				</div>
			</div>
			<div class="draggable">
				<div class="draggable-control">
					<img src="/o/administrator/images/loop.png" /> &nbsp;<span>Loop</span>
				</div>
			</div>
			<div class="draggable">
				<div class="draggable-control">
					<img src="/o/administrator/images/chart-icon.png" /> <span>Operation</span>
				</div>
			</div>
		</div>
		
		<div id="modal">
            <h3 class="ui-widget-header">
				Operations <a href="#" style="float: right"
					onclick="$.pageslide.close();"><span
					class="ui-icon ui-icon-circle-arrow-w"></span></a> <span
					style="clear: both"></span>
			</h3>
			<div class="ui-widget-content">
				<div class="searchContainser">
					<input type="text" name="searchterm" style="width: 100%"
						class="searchfield" placeholder="Enter Search Term"></input>
				</div>
				<div class="operationsSearchPanel"></div>
	
			</div>
			<div class="import_export_container">
				<div class="draggable-control"
					style="border-right: 1px solid #A6C9E2; padding-right: 20px">
					<a href="#" onclick="importOperations();return false;"> <img
						src="/o/administrator/images/database-arrow-down-icon.png" /> <span>Import</span>
					</a>
				</div>
				<div class="draggable-control"
					style="border-right: 1px solid #A6C9E2; padding-right: 20px">
					<a href="#" onclick="exportOperation();return false;"> <img
						src="/o/administrator/images/database-arrow-up-icon.png" /> <span>Export</span>
					</a>
				</div>
				<div class="draggable-control"
					style="width: 50px; padding-left: 13px;">
					<a href="#" onclick="reinitializeOperation();return false;"> <img
						src="/o/administrator/images/PasswordResetIcon.png" /> <span>Re-Initialize</span>
					</a>
				</div>
				<div style="clear: both"></div>
			</div>
        </div>
	</div>
</div>
<script type="text/javascript" language="javascript"
	src="/o/administrator/workflow/js/jquery.pageslide.js"></script>
<script>

	/* Slide to the left, and make it model (you'll have to call $.pageslide.close() to close) */
	$(".second").pageslide({
		direction : "right",
		modal : true
	});
</script>
