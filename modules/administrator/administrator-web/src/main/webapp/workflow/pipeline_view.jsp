<%@page import="com.alepo.se.administrator.model.PipelineOperations"%>
<%@page import="com.alepo.se.administrator.util.ClassFinder"%>
<%@page
	import="com.alepo.se.workflow.processor.base.RequestProcessorAbstract"%>
<%@page
	import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@ include file="init_workflow.jsp"%>
<%@ page import="java.util.*"%>
<%
	Set<String> processorImplClasses = new HashSet(); 
	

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


<div style="width: 100%; height: 100%">
	<table width="100%" height="100%">
		<tr>
			<td width="1px"><a href="#modal" class="second"
				onclick="$('.second').hide();getOperations('',0,10);">
					<div
						style="padding: 45px 3px; border-bottom-right-radius: 5px; border-top-right-radius: 5px; background: none repeat scroll 0 0 #E8F2F8; border: 1px solid #A6C9E2;">
						<span class="ui-icon ui-icon-circle-arrow-e"></span>
					</div>
			</a></td>
			<td valign="top" class="ui-form">
				<div class="wrapper" style="width: 94%">
					<div class="statusDivPanel"></div>
					<div class="controllsToolbar">
						<div style="float: left; width: 70%; padding-top: 5px;">
							<label>Operation</label> <input type="text" style="width: 70%"
								name="operationName" placeholder="Enter Operation Name" />
							<button class="descriptionButton">Button with icon only</button>
							<input type="hidden" name="operationCommand" value="add" /> <input
								type="hidden" name="operationIndex" value="0" />
						</div>
						<ul id="menu">
							<li><a href="#" class="testOperation"><span
									class="ui-icon ui-icon-flag"></span> Test</a></li>
							<li><a href="#" class="saveOperation"><span
									class="ui-icon ui-icon-circle-plus"></span> Save</a></li>
							<li><a href="#" class="cancelOperation"><span
									class="ui-icon ui-icon-closethick"></span> Cancel</a></li>
						</ul>
						<div style="clear: both"></div>
						<div class="descriptionPanel">
							<label>Description</label> <br />
							<textarea name="description" style="width: 100%"></textarea>
						</div>
					</div>

					<div class="contentDiv"
						style="border: 1px solid #A6C9E2; border-radius: 5px; height: 500px; padding: 5px; overflow: auto;">
						<div class="dropable operationsContainser" style="margin: 0px;">
							<ol class="mainOL">
								<li class="placeholder" style="padding: 5px">Add operation
									processors here</li>
							</ol>
						</div>
					</div>
				</div>
			</td>
		</tr>
	</table>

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

	<div id="modal" style="min-height: 400px">
		<h3 class="ui-widget-header">
			Operations <a href="#" style="float: right"
				onclick="$.pageslide.close();$('.second').show()"><span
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
	<div id="dialog-form" title="Insert Script">
		<fieldset>
			<textarea style="width: 100%; height: 380px" id="beanshelltextarea"></textarea>
			<input type="hidden" name="beanshelltextarea" />
		</fieldset>
	</div>

	<div id="operation-response-dialog" title="Operation Response"></div>


	<div id="import-form" title="Import Operation(s)">
		<div class="dialogcontainer" style="margin-bottom: 5px"></div>
		<form action="<%=importAction%>" method="post"
			target="importform_frame" enctype="multipart/form-data"
			name="importform" id="importform">
			Import File : <input type="file" name="importfile" />
		</form>
		<iframe name="importform_frame" style="display: none"></iframe>
		<div id="operation_response"
			style="display: none; overflow: auto; height: 300px;"></div>
	</div>


	<div id="SqlConfigDialog" title="SQL Table Processor Config">
		<div class="dialogcontainer" style="margin-bottom: 5px"></div>
		<form onsubmit="return false;" id="sqltableform">
			<fieldset>
				<legend>Processor Configurations</legend>
				<table width="100%">
					<tr>
						<td><label for="requestParam">Request Paramters <font
								color="red">*</font></label> <br /> <textarea style="width: 100%"
								name="requestParam"></textarea><br /> <input type="checkbox"
							name="withoutWhereClauseParam" value="1" />Is Without Where
							Clause<br /></td>
					</tr>
					<tr>
						<td><label>Response Paramters <font color="red">*</font></label>
							<br /> <textarea style="width: 100%" name="responseParam"></textarea>
						</td>
					</tr>
					<tr>
						<td><label>Query <font color="red">*</font></label> <br /> <textarea
								style="width: 100%" name="queryParam"></textarea></td>
					</tr>
					<tr>
						<td><label>Max Results Count</label>
							<div style="float: left; padding-left: 10px">
								<input type="text" style="width: 200px" value=""
									name="resultsetParam" />
							</div>
							<div style="clear: both"></div></td>
					</tr>
					<tr>
						<td><label style="width: 120px">Order By</label>
							<div style="float: left; padding-left: 10px">
								<select style="width: 200px" name="orderbyParam">
									<option value="ASC">Ascending</option>
									<option value="DESC">Decending</option>
								</select>
							</div>
							<div style="clear: both"></div></td>
					</tr>
				</table>
			</fieldset>
		</form>
	</div>

	<div id="test-dialog" title="Test Operation">
		<div class="dialogcontainer" style="margin-bottom: 5px"></div>
		<button id="add-row">Add Key Value Pair</button>
		<br /> <br />
		<table id="t1" class="example" width="100%">
			<thead>
				<tr>
					<th>Key</th>
					<th>Value</th>
					<th>X</th>
				</tr>
			</thead>
			<tbody>
				<tr>
					<td><input type="text" style="width: 100%" class="namedkey" />
					</td>
					<td><input type="text" style="width: 100%" class="namedvalue" />
					</td>
					<td><img class="row-remover"
						src="/o/administrator/images/remove.png" alt="Remove Row" /></td>
				</tr>
				<tr id="add-template">
					<td><input type="text" style="width: 100%" class="namedkey" />
					</td>
					<td><input type="text" style="width: 100%" class="namedvalue" />
					</td>
					<td><img class="row-remover"
						src="/o/administrator/images/remove.png" alt="Remove Row" /></td>
				</tr>
			</tbody>
		</table>

	</div>

	<div style="display: none">
		<select class="allprocessorsList">
		processorImplClasses <%=processorImplClasses %>
			<%
				for (String processor : processorImplClasses) {
					System.out.println("processor"+processor);
			%>
			<option value="<%=processor%>" title="<%=processor%>"><%=processor.substring(processor.lastIndexOf(".") + 1)%></option>
			<%
				}
			%>
		</select> <select class="allOperationsList operationProcessorClass">
		</select>
	</div>
	<div id="loading-div-background">
		<div id="loading-div" class="ui-corner-all">
			<span class="processing">&nbsp;</span><br>PROCESSING. PLEASE
			WAIT...
		</div>
	</div>
</div>
<script type="text/javascript">
var editor1 ;
var eventTextArea;
var portletActionURL = '<%=portletAction%>';
var operationsUrl = '<%=operationsUrl%>';
var exportAction = '<%=exportAction%>';

	$(function() {

		$("#loading-div-background").show();
		$(".second").pageslide({
			direction : "right",
			modal : true
		});
		$('.second').click();
		$("#menu").menu();
		$(".draggable div").draggable({
			appendTo : "body",
			helper : "clone"
		});

		dropableEvent($(".dropable ol"));
		$("[name=searchterm]").keyup(function() {
			getOperations($(this).val(), 0, 10);
		});
		getOperations("", 0, 10);
		$(".cancelOperation").click(function() {
			cancelCurrentOperation();
			return false;
		});
		createBeanShellDialog();
		createTestScreenDialog();
		createImportDialog();
		createSQLTableConfigDialog();
		createResponseDialog();
		$("#loading-div-background").css({
			opacity : 1.0
		});
		$(".saveOperation").click(function() {
			return saveCurrentOperation();

		});
		$(".testOperation").click(function() {
			testCurrentOperation();
			return false;
		});
		getAllOperations();
		$("#loading-div-background").hide();
		$(".descriptionButton").button({
			icons : {
				primary : "ui-icon-plusthick"
			},
			text : false
		}).css('margin-top', '-4px').click(function() {
			if ($(".descriptionPanel").is(":visible")) {
				$(this).button('option', {
					icons : {
						primary : "ui-icon-plusthick"
					}
				});
				parent.$("iframe.auto-height").attr('height', '616px');
			} else {
				parent.$("iframe.auto-height").attr('height', '671px');
				$(this).button('option', {
					icons : {
						primary : "ui-icon-minusthick"
					}
				});
			}
			$(".descriptionPanel").toggle('slow');
		});
		$(".descriptionPanel").hide();
	});
</script>
