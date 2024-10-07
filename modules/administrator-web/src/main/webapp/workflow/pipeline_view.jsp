<%@page import="com.liferay.portal.kernel.portlet.PortletURLFactoryUtil"%>
<%@page import="com.alepo.se.administrator.model.PipelineOperations"%>
<%@page
	import="com.alepo.se.administrator.util.DelegateProcessorClassFinder"%>
<%@page
	import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@ include file="init_workflow.jsp"%>
<%@ page import="java.util.*"%>
<%
    Set<String> processorImplClasses = DelegateProcessorClassFinder.findDelegateProcessorSubclasses();

			ResourceURL operationsUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
			//ResourceURL operationsUrl = renderResponse.createResourceURL();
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
<div class="pipeline jiten aleposewrapper">
	  
	<div id="pipeline-content">

		<a href="#modal" class="second" onclick="toggleSlide();getOperations('',0,10);">
		    <div><span class="drawer-span ui-icon ui-icon-circle-arrow-e"></span></div>
		</a>

		<div class="configuration-area">
			<div class="wrapper">
					<div class="statusDivPanel"></div>
					<div class="controllsToolbar">
						<div style="display: flex;"> 
						    <label>Operation</label> 
						    <input type="text" class="form-control" style="width: 60%" name="operationName" placeholder="Enter Operation Name"> 
						    <button class="px-4 mt-1 btn btn-outline-secondary descriptionButton ui-button ui-corner-all ui-widget ui-button-icon-only" title="Button with icon only"><span class="ui-button-icon ui-icon ui-icon-minusthick"></span><span class="ui-button-icon-space"> </span>Button with icon only</button> 
						    <input type="hidden" name="operationCommand" value="add"> 
						    <input type="hidden" name="operationIndex" value="0"> 
						    <div style="padding:5px;display: flex;">
						    	<button type="button" class="mx-1 testOperation  btn-outline-secondary"><i class="ui-icon ui-icon-flag btn-icon"></i> Test</button>
						    	<button type="button" class="mx-1 saveOperation btn-outline-secondary"><i class="ui-icon ui-icon-circle-plus btn-icon"></i>Save</button>
						    	<button type="button" class="mx-1 cancelOperation btn-outline-secondary"><i class="ui-icon ui-icon-closethick btn-icon"></i>Cancel</button>
						    </div>
						   </div>
						<div class="descriptionPanel">
							<label>Description</label> <br />
							<textarea name="description" style="width: 100%"></textarea>
						</div>
					</div>

					<div class="contentDiv"
						style="border: 2px solid #dde2e3; border-radius: 5px; height: 500px; padding: 5px; overflow: auto;">
						<div class="dropable operationsContainser" style="margin: 0px;">
							<ol class="mainOL">
								<li class="placeholder" style="padding: 5px">Add operation
									processors here</li>
							</ol>
						</div>
					</div>
				</div>
		</div>

	</div>
	
	<div class="fixed-controls">
		<div class="draggable">
			<div class="draggable-control">
				<img src="/o/administrator/images/beanshell.png" />
				<span>BeanShell</span>
			</div>
		</div>
		<div class="draggable">
			<div class="draggable-control">
				<img src="/o/administrator/images/processor.png" /> <span>Processor</span>
			</div>
		</div>
		<div class="draggable">
			<div class="draggable-control">
				<img src="/o/administrator/images/condition.png" /> <span>Condition</span>
			</div>
		</div>
		<div class="draggable">
			<div class="draggable-control">
				<img src="/o/administrator/images/looped.png" /> &nbsp;<span>Loop</span>
			</div>
		</div>
		<div class="draggable">
			<div class="draggable-control">
				<img src="/o/administrator/images/Operation.png" /> <span>Operation</span>
			</div>
		</div>
	</div>
	
	<div id="modal">
            <h3 class="ui-widget-header">Operations</h3>
			<div class="ui-widget-content">
				<div class="searchContainser">
					<input type="text" name="searchterm" style="width: 100%"
						class="searchfield form-control" placeholder="Search Operation"></input>
				</div>
				<div class="operationsSearchPanel"></div>
	
			</div>
			<div class="import_export_container" >
			   <div class="pt-2"> 
			      <a href="#" onclick="importOperations();return false;"> <img src="/o/administrator/images/Pipe-export.png"><br><br> <span style="margin-left: 16px;">Import</span> </a> 
			   </div>
			   <div class="pt-2"> 
			      <a href="#" onclick="exportOperation();return false;"> <img src="/o/administrator/images/Pipe-import.png"> <br><br><span style="margin-left: 16px;">Export</span> </a> 
			   </div>
			   <div> 
			      <a href="#" onclick="reinitializeOperation();return false;" style="padding-left: 0px;"> <img src="/o/administrator/images/Pipe-reinit.png"> <br><br> <span>Re-Initialize</span> </a> 
			   </div>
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
			style="display: none; overflow: auto; height: 300px;padding-top: 10px;"></div>
	</div>
	<div id="SqlConfigDialog" title="SQL Table Processor Config">
		<div class="dialogcontainer" style="margin-bottom: 5px"></div>
		<form onsubmit="return false;" id="sqltableform">
			<fieldset>
				<table width="100%">
					<tr>
						<td><label for="requestParam">Request Paramters <font
								color="red">*</font></label> <br /> <textarea style="width: 100%;height: 50px;"
								name="requestParam" class="form-control"></textarea><br /> <input type="checkbox"
							name="withoutWhereClauseParam" value="1"  class="control-input"/>Is Without Where
							Clause<br /></td>
					</tr>
					<tr>
						<td><label>Response Paramters <font color="red">*</font></label>
							<br /> <textarea style="width: 100%;height: 50px;" name="responseParam" class="form-control"></textarea>
						</td>
					</tr>
					<tr>
						<td><label>Query <font color="red">*</font></label> <br /> <textarea
								style="width: 100%;height: 50px;" name="queryParam"  class="form-control"></textarea></td>
					</tr>
					<tr>
						<td style="display:flex;padding-top:5px"> 
							<label style="vertical-align: middle;padding: 10px;width:150px">Max Results Count</label>
							<input type="text" style="width: 150px" value="" name="resultsetParam" class="form-control"> 
						</td>
					</tr>
					<tr>
						<td style="display:flex"> 
							<label style="vertical-align: middle;padding: 10px;width:150px">Order By</label>
							<select style="width: 150px" name="orderbyParam" class="form-control"> <option value="ASC">Ascending</option> <option value="DESC">Decending</option> </select> 
						</td>		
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
			<span class="processing"><i class="fa fa-spinner fa-spin"></i></span><br>PROCESSING. PLEASE
			WAIT...
		</div>
	</div>
</div>

<script type="text/javascript" language="javascript"
	src="/o/administrator/workflow/js/jquery.pageslide.js"></script>

<script type="text/javascript">
var editor1 ;
var eventTextArea;
var portletActionURL = '<%=portletAction%>';
var operationsUrl = '<%=operationsUrl%>';
var exportAction = '<%=exportAction%>';
var importAction = '<%=importAction%>'

	$(function() {

		$("#loading-div-background").show();
		$(".second").pageslide({
			direction : "right",
			modal : true
		});
		//$('.second').click();
		//$("#menu").menu();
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
		}).click(function() {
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
	
	function toggleSlide() {
		  if(!$('.searchContainser').is(':visible')){
			  $('.drawer-span').addClass('ui-icon-circle-arrow-w').removeClass('ui-icon-circle-arrow-e');
		  }else{
			  $('.drawer-span').addClass('ui-icon-circle-arrow-e').removeClass('ui-icon-circle-arrow-w');
		  }
	};
</script>
