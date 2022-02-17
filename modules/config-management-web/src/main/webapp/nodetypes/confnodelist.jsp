<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="java.io.File"%>
<%
 	String struts_path = "/ase/nodetypes_action";
    actionURL.setParameter("struts_action", struts_path);
    actionURL.setParameter("CMD", "delete");
    actionURL.setParameter("ENTITY", ConfNode.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";

	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "CONFNODES.LIST");
	String allowedExtensions=".lic";
	ResourceURL downloadURL = renderResponse.createResourceURL();
	downloadURL.setParameter("downloadRequest", "downloadRequest");
	downloadURL.setParameter("struts_action", "/ase/nodetypes_action");
	downloadURL.setParameter("dir", "logs");
	downloadURL.setParameter("fileName", "LicenseStatus.txt");
	
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL2.setParameter("struts_action", strutsActionPath);
	actionURL2.setParameter("CMD", "savelic");
%>

<fieldset><h3><liferay-ui:message key="APPLY_LICENSE" /></h3>
<script type="text/javascript">
jQuery(document).ready(function() {	
	$("input[name='check']").each( function () {
		if($(this).attr('checked')==true){
		$(".action").show();
		}else{
		$(".action").hide();
		}
	});
	$("#entityName").hide();
	makeAjaxSubmit('alepo-confnodes-fm',false,true);		
	});
	
	function checkAllRev(elementName, checkBoxName, buttonIdToHideShow) {
	      	if (typeof(elementName) == "undefined" || typeof(elementName) != "string"){
			elementName = "deleteItem";
			}
		if(typeof(checkBoxName) == "undefined"){
				checkBoxName = "check";
		}
		var items = document.getElementsByName(elementName);
		size = items.length;
		if(size == getCheckedCount(elementName)) 
		{
			for(var i=0;i<document.getElementsByName(checkBoxName).length; i++)
			{
				document.getElementsByName(checkBoxName)[i].checked = true;
			}	
		} 
		else 
		{     for(var i=0;i<document.getElementsByName(checkBoxName).length; i++)
			{
				document.getElementsByName(checkBoxName)[i].checked = false;
			}	
		}
		checkDeleteAll(elementName,buttonIdToHideShow);
	}

	function checkDeleteAll(elementName,buttonIdToHideShow) {
		if (typeof(elementName) == "undefined"){
			elementName = "deleteItem";
		}
		var items = document.getElementsByName(elementName);
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	            checkedCount += 1;
	        }
		}
	   	if(checkedCount >= 1){
	   		if(typeof(buttonIdToHideShow) == "undefined"){
	   			$('#delete-button').css('display', '');
	   	   		$('.delete-button').css('display', '');
				$(".action").show();
	   			
	   		}else{
	   			$("#"+buttonIdToHideShow).show();
	   		}
	   	}else{
	   		if(typeof(buttonIdToHideShow) == "undefined"){
	   			$('#delete-button').css('display', 'none');
	   	   		$('.delete-button').css('display', 'none');
				$(".action").hide();
				$(".response").hide();
	   		}else{
	   			$("#"+buttonIdToHideShow).hide();
				$(".response").hide();
	   		}
	   	}
		return false;
	}

	function checkExtension(){
		$.validator.addMethod("configFile", function(value, element) {
					var param = '<%=allowedExtensions%>'.replace('.','');
					return this.optional(element) || value.match(new RegExp("(.(" + param + "))$", "i"));	
								
			 }, "Incorrect file type");
			 
			 jQuery.validator.addClassRules("configFile", {
			configFile: true,
			required:true
		}, "Field is required");
		
	}
	
	function downloadLicenseStatusFile(){
		var servername = '<%=request.getServerName()%>';
		var serverport = '<%=request.getServerPort()%>';
    	var urlpath="<a href="<%=downloadURL%>" + "Download File to view license's status of selected node/nodes" +"</a>";
    	$("#downloadFile").html('<span class="response portlet-msg-success"> '+ urlpath +' </span>').css('display','block');
	}

	$('#alepo-confnodes-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){		
					$('.response').remove();
					if($('#alepo-confnodes-fm').valid()){
						$.blockUI({ message: '<h4><img src="/wintersky-theme/images/ase/wait30trans.gif" /> Applying license on selected node.It might takes several minutes.Please Wait ...</h3>'});
						return true;
					}
						return false;
				},
		    success:  function(data) {		    	
				 $.unblockUI();
				 if(data.statusCode == 0){	    			
			    		$("#statusdiv").html('<span class="response portlet-msg-success"> '+ data.statusText +' </span>').css('display','block');
			    		downloadLicenseStatusFile();
			    	}
			    	else{
			    		if(data.statusText != undefined)
			    		{
			    			$("#statusdiv").before().html('<span class="response portlet-msg-error"> '+ data.statusText +' </span>').css('display','block');
				    		downloadLicenseStatusFile();
			    		}
			    	}
				},
			error: function(data){
				 $.unblockUI();	
				}
	});	
	
	function <portlet:namespace/>getCheckedCounts() {
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	checkedCount += 1;
	        }
		}
		return checkedCount;
	}

	function onSuccessExecute(data){
		oTableConfnodes.fnDraw(true);
	}

	var oTableConfnodes;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableConfnodes = jQuery('#alepo-nodes-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=resourceURL%>', 
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var ssearch = getSearchCriteria('searchconfnodetypes');
				$("#delete-button").css('display', 'none');
				$(".response").hide();
				$(".action").hide();
				aoData.push( 
						{ "name": "searchColumns", 		"value": ssearch['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": ssearch['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": ssearch['SEARCH_CONDITIONS']}
					);
					jQuery.getJSON( sSource, aoData, function (json) {
						fnCallback(json);
					} );
				}
			,
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [	
			             	
			                 	{"sName" : "table.confnodetypes.TYPENAME", "bVisible": true, "bSortable": true , "aTargets": [0]},
								{"sName" : "table.confnodes.RECID", "bVisible": true, "bSortable": true , "aTargets": [1]},
								{"sName" : "table.confnodes.HOST", "bVisible": true, "bSortable": true , "aTargets": [2]},
								{"sName" : "table.confnodes.HOSTADDRESS", "bVisible": false, "bSortable": true , "aTargets": [3]},
								{"sName" : "table.confnodes.JMXURI", "bVisible": true, "bSortable": true , "aTargets": [4]},
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [5],
                                    "fnRender": function ( oObj ) {									
				                			return '<input type="checkbox" name="deleteItem" value="'+ oObj.aData[1] + '" onClick="checkAllRev(this);" />';		
									}
								}
				     		]
		}).rowGrouping({
			iGroupingColumnIndex: 0,
			bExpandableGrouping:true			
		});;
	});
</script>
<div id="statusdiv" style="display:none"></div>
<div id="downloadFile" style="display:none"></div>
<form id="alepo-confnodes-fm" name="<portlet:namespace/>fm" action="<%=actionURL2 %>" method="post">
	<div class="action">
		<table class="taglib-search-iterator" style="width:50%;">
			<tr>				
				<td>
					<label><liferay-ui:message key="UPLOAD_LICENCE_FILE"/><font color="red">*</font></label>
				</td>
				<td>
					<input type="file" name="licensefile"  size="35" value="upload" class="configFile"/>
					<input  class="delete-button" type="submit" value="Apply license" id="save-button" onclick="return checkExtension();" style="display:none" />
					<%	if(isShowable("delete")){%>	
					<%} %>
				</td>
			</tr>
			<tr>
				<td></td>
				<td>
					<div style="font-weight:bold;color:#ff7d00;">Allowed Extension <%=allowedExtensions %> </div>
				</td>
			</tr>
		</table>
		<hr/>
	</div>
	<table id="alepo-nodes-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="NODETYPES_CLUSTERNAME" /></th>
				<th><liferay-ui:message key="NODETYPES_RECORDID" /></th>
				<th><liferay-ui:message key="NODETYPES_HOST" /></th>
				<th><liferay-ui:message key="NODETYPES_HOST_ADDRESS" /></th>
				<th><liferay-ui:message key="NODETYPES_JMX_URL" /></th>
				<th><liferay-ui:message key="SELECT_ALL" /><br/><%=checkBox1%></th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="3" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
</form>
</fieldset>
<br /><br />