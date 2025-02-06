
<%@page import="com.alepo.se.batchjob.importutil.TemplateContentGenerator"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.se.batchjob.model.ExportTemplate"%>
<%@page import="com.alepo.se.workflow.utils.AjaxHelper"%>
<%@page import="java.util.Date"%>
<%@page import="org.json.JSONObject"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.liferay.portal.kernel.util.PortalUtil"%>

<%@ include file="../init.jsp" %>
<%@ include file="../js/multiselect.jsp" %>

<%
	//String mode=request.getParameter("CMD");
	String strutsPath = "/querybuilder/querybuilder_action"; 
	List<String> tableName = TemplateContentGenerator.fetchTables();
	//actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "export");
	//actionURL.setParameter("forward", mode);
	
	//PortletURL ajaxRenderURL = renderResponse.createRenderURL();
	PortletURL ajaxRenderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	ajaxRenderURL.setParameter("mvcPath","/querybuilder/querybuilder_form.jsp");
	ajaxRenderURL.setParameter("CMD", "processAjax");
	ajaxRenderURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL addUrl = renderResponse.createActionURL();
	addUrl.setParameter("mvcPath","/querybuilder/querybuilder_form.jsp");
	addUrl.setParameter("CMD", "process");
	addUrl.setWindowState(LiferayWindowState.EXCLUSIVE);
	addUrl.setParameter("ENTITY",ExportTemplate.class.getName());
	addUrl.setParameter("generatePrimaryKey", "true");
	
	PortletURL editUrl = renderResponse.createActionURL();
	//editUrl.setParameter("mvcPath","/querybuilder/querybuilder_edit.jsp");
	editUrl.setParameter("CMD", "edit");
	editUrl.setWindowState(LiferayWindowState.EXCLUSIVE);
	editUrl.setParameter("ENTITY",ExportTemplate.class.getName());
	
	//PortletURL templateListUrl = renderResponse.createRenderURL();
	PortletURL templateListUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	templateListUrl.setParameter("mvcPath","/querybuilder/querybuilder_form.jsp");
	templateListUrl.setParameter("CMD", "templateList");
	templateListUrl.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	
	//PortletURL showUrl = renderResponse.createRenderURL();
	PortletURL showUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	showUrl.setParameter("mvcPath","/querybuilder/querybuilder_form.jsp");
	//showUrl.setParameter("struts_action",strutsPath);
	showUrl.setParameter("CMD", "show");
	showUrl.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	//PortletURL cancelUrl = renderResponse.createRenderURL();
	PortletURL cancelUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cancelUrl.setParameter("mvcPath","/querybuilder/querybuilder_view.jsp");
	cancelUrl.setParameter("CMD", "view");
%>

<%@page import="com.alepo.se.batchjob.importutil.TemplateContentGenerator"%>

<script type="text/javascript">
var processAjax = "<%=ajaxRenderURL%>";
var addUrl = "<%=addUrl%>";
var editUrl = "<%=editUrl%>";
var showUrl = "<%=showUrl%>";
var actionUrl = "<%=actionURL%>";

function cancelPage(){
 	window.location = "<%=cancelUrl%>";
}

jQuery(document).ready(function() {
	 //$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	populateTemplateList();
	$('#alepo-managetemplates-form').ajaxForm({
		dataType: 'json',
		beforeSubmit: function(){
			$('.response').remove();
			if($('#alepo-managetemplates-form').valid()){
				$.blockUI({ message: '<h3><i class="fa fa-spinner fa-spin"></i><br/> Processing...</h3>' });
				return true;
			}
			return false;
		}, 
	    success:    function(data) { 
	    	populateTemplateList();
	    	doReset();
	    	$("#tSelect").change();
	    	if(data.statusCode == 0)
	    	{
				$("#alepo-managetemplates-form").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
			}
			else
			{
				$("#alepo-managetemplates-form").before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
			}
			$.unblockUI();
		}
		
	});

	$("select[name='<portlet:namespace/>queryId']").change(function() {
		var selectedQuery = $(this).val();

		if(selectedQuery) {
			$("#save-button").removeAttr("disabled");
		} else {
			$("#save-button").attr("disabled", "disabled");
		}
	});

    $("select[name='<portlet:namespace/>queryId']").trigger('change');

	$('#tSelect').change(function(){
		if($(this).val()=="-1"){
			$("#templateName").val("");
			$("#templateDescription").val("");
			$("#fieldList").html("");
			$("#selectedFields").html("");
			$("#whereclause").val("1=1");
			$("#add-button").show();
			$("#edit-button").hide();
			$("#save-button").hide();
			$("#table-list option").each(function(i, option){ 
				$(option).removeAttr("selected");
			});
			$("#save-button").hide();
		}else{
			$("#table-list option").each(function(i, option){ 
				$(option).removeAttr("selected");
			});
			$("#add-button").hide();
			$("#edit-button").show();
			$("#save-button").show();
			getObject($(this).val() );
		}
	
	});
	
	$('#and').click(function(){
		$('#whereclause').val($('#whereclause').val() + " AND ");	
	});
	$('#or').click(function(){
		$('#whereclause').val($('#whereclause').val() + " OR ");	
	});
	$('#openbrace').click(function(){
		$('#whereclause').val($('#whereclause').val() + " ( ");	
	});
	$('#closebrace').click(function(){
		$('#whereclause').val($('#whereclause').val() + " ) ");	
	});
	$('#clear').click(function(){
		$('#whereclause').val('1=1');	
	});
	$('#condition').change(function(){
		if($('#condition').val() != "" || $('#condition').val() != "isnull" || $('#condition').val() != "isnotnull")
		{
			$('#value').removeAttr('disabled');
			$('#value').val('');
		}
		else
		{
			$('#value').val('');
			$('#value').attr('disabled','disabled');
		}	
	});
	$('#addToClause').click(function(){
		$('#whereclause').val($('#whereclause').val() + " " + $('[name=<portlet:namespace/>columnList]').val() + " " + getCondition($('[name=<portlet:namespace/>conditon]').val()) + " " + $('#value').val() + " ");
		$('#value').val('');	
	});
	$('#table-list').change(function() {
		$('#save-button').removeAttr("disabled");
		fetchColumnList('table-list');
	});
	$('#addColumnsToClause').click(function(){
		$('#whereclause').val($('#whereclause').val() + " " + $('[name=<portlet:namespace/>leftColumnList]').val() + " " + getCondition($('[name=<portlet:namespace/>columnConditon]').val()) + " " + $('[name=<portlet:namespace/>rightColumnList]').val() + " ");
		$('#value').val('');	
	});
	$("#save-button").click(function(){
		$("#alepo-managetemplates-form").attr("action",addUrl);
	
	});
	$("#edit-button").click(function(){
		$("#alepo-managetemplates-form").attr("action",editUrl);
	
	});
	$("#export-button").click(function(){
		$("#alepo-managetemplates-form").attr("action",actionUrl);
	});
	document.getElementById('radioButtonWithCondition').addEventListener('change', toggleQueryFieldset);
    document.getElementById('radioButtonAlwaysSend').addEventListener('change', toggleQueryFieldset);
	toggleQueryFieldset();
	checkWhereClauseAndQueryId();

	$('input[name="<portlet:namespace/>queryType"]:checked').trigger('change');

	$('input[name="<portlet:namespace/>outputFormat"]').change(function() {
		var outputFormat = $(this).val();

		if(outputFormat === '0') {
			$('input[name="<portlet:namespace/>queryType"][value="0"]').prop('checked', true);
			const dropdown = document.getElementById('table-list');
			const selectedValues = Array.from(dropdown.options).filter(option => option.selected && option.value);

			if (selectedValues.length > 0) {
				$("#save-button").removeAttr("disabled");
			} else {
				$("#save-button").attr("disabled", "disabled");
			}
		}
		else if (outputFormat === '1') {
			$('input[name="<portlet:namespace/>queryType"][value="1"]').prop('checked', true);
			checkWhereClauseAndQueryId();
		}
		toggleQueryFieldset();
	});


	$('input[name="<portlet:namespace/>queryType"]').change(function() {
		var queryType = $(this).val();
		if(queryType === '0') { 
			$('input[name="<portlet:namespace/>outputFormat"][value="0"]').prop('checked', true);
			const dropdown = document.getElementById('table-list');
			const selectedValues = Array.from(dropdown.options).filter(option => option.selected && option.value);

			if (selectedValues.length > 0) {
				$("#save-button").removeAttr("disabled");
			} else {
				$("#save-button").attr("disabled", "disabled");
			}
		}
		else if (queryType === '1') { 
			$('input[name="<portlet:namespace/>outputFormat"][value="1"]').prop('checked', true);
			checkWhereClauseAndQueryId();
		}
	});
});
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-managetemplates-form', true, true);
});

function onSuccessExecute(data){
	
	if(isSucceeded(data.statusCode)){
		$('#alepo-managetemplates-form')
		.before(
				'<div class="alert alert-dismissible alert-success" role="alert"><div class="alert-autofit-row autofit-row">'
				+'<div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Success:</strong>'
						+ data.statusText  
						+ '</div></div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>');
	}else{
		console.log('Not succedded');
	}
	
}
</script>
<script type="text/javascript">

	function getObject(index){
		$.ajax({
				type: "POST",
				url: showUrl,
				data:"index="+index,
				dataType: 'json',
				beforeSend: function(){
					return true;
				}, 
				success: function(response)
				{
					
					var jsonObj = response["obj"];
					$("#templateName").val(jsonObj.TemplateName);
					$("#whereclause").val(jsonObj.WhereClause);
					$("#templateDescription").val(jsonObj.TemplateDescription);
					$("#templateIndex").val(jsonObj.TemplateIndex);
					var tplTables = jsonObj.TplTables;
					var arrTplTables = tplTables.split(",");
					var selectedFields = jsonObj.SelectedFields;
					$("#table-list option").each(function(i, option){ 
						  for(var k=0;k<arrTplTables.length;k++){
							  s_op = arrTplTables[k];
							  	if(s_op==$(option).text()){
							  		$(option).attr("selected","selected");
							  		fetchColumnList('table-list', selectedFields);
							  	}
						  
						  }
					});
					
				},
				error: function(data)
				{
					doReset();
				}
			});
	}
	function populateTemplateList(){
		$.ajax({
				type: "POST",
				url: '<%=templateListUrl%>',
				dataType: 'json',
				beforeSend: function(){
					return true;
				}, 
				success: function(response)
				{
						var optionList = "<option value='-1'>Define Template</option>";
						var templateArray = response.templateList;
						for(var i=0;i<templateArray.length;i++){
							var temp = "<option value='"+templateArray[i].templateIndex+"'>"+templateArray[i].templateName+"</option>"
							optionList = optionList+temp;
						}
						$("#tSelect").html(optionList);
				},
				error: function(data)
				{
					doReset();
				}
			});
	
	}
	function fetchColumnList(tableName, selectedFields)
	{		
		if($("#"+tableName+" option:selected").val()!="") {		  
			$.ajax({
				type: "POST",
				url: '<%=ajaxRenderURL%>',
				dataType: 'json',
				data: "tableName="+$("#"+tableName).val(),
				beforeSend: function(){
					return true;
				}, 
				success: function(response)
				{
					var allFields = response.columnList;
					$('[name=<portlet:namespace/>selectedFields]').empty();
					$('[name=<portlet:namespace/>fieldList]').empty();
					$('[name=<portlet:namespace/>leftColumnList]').empty();
					$('[name=<portlet:namespace/>rightColumnList]').empty();
					$('[name=<portlet:namespace/>columnList]').empty();
					for(var j=0;j<allFields.length;j++)
					{
					
						if(allFields[j]!="UserDetails.Comments")
						{
							var sField = new Array();
							var isAllowed = true;
							if((selectedFields+'')!='undefined'){
								sField = selectedFields.split(",");
							}
							for(var count=0;count<sField.length;count++ ){
								if(sField[count]==allFields[j]){
									isAllowed = false;
								}
							}
							if(isAllowed){
	  							$('[name=<portlet:namespace/>fieldList]').append("<option value='"+allFields[j]+"'>"+allFields[j]+"</option>");
	  						}else{
	  							$('[name=<portlet:namespace/>selectedFields]').append("<option value='"+allFields[j]+"'>"+allFields[j]+"</option>");
	  						}
	  					}
					}
					$('[name=<portlet:namespace/>fieldList] option').each(function(){
						$(this).attr("selected","selected");
					});
					if($('[name=<portlet:namespace/>tplTables]').attr('multiple'))
					{
						$('#showColumns').css('display','');
						for(var j=0;j<allFields.length;j++)
						{
							if(allFields[j]!="UserDetails.Comments")
							{
		  						$('[name=<portlet:namespace/>leftColumnList]').append("<option value='"+allFields[j]+"' selected=\"selected\">"+allFields[j]+"</option>");
		  						$('[name=<portlet:namespace/>columnList]').append("<option value='"+allFields[j]+"' selected=\"selected\">"+allFields[j]+"</option>");
		  						$('[name=<portlet:namespace/>rightColumnList]').append("<option value='"+allFields[j]+"' selected=\"selected\">"+allFields[j]+"</option>");
		  					}
						}
						$('[name=<portlet:namespace/>columnConditon]').removeAttr('disabled');
					}
					$('[name=<portlet:namespace/>conditon]').removeAttr('disabled');
					//sortOptions();
				},
				error: function(data)
				{
					doReset();
				}
			});
		}
		else
		{
			doReset();
		}
	}
	function selectOption(theSel)
	{
		$("#"+theSel+" option").each( function(i) {
	  	$(this).attr("selected","selected");
	  });
	}

	function doReset(){
		$('.response').remove();
		var formId = '#alepo-managetemplates-form';
		$(':password, :file', formId).val('');
		// $(':input', formId).removeAttr('checked');
		$("select", formId).each(function() {
				$(this).val($("#" + $(this).attr("id") + " option:first").val());
			});
		$('[name=<portlet:namespace/>tplIndex]').val('0');
		$('[name=<portlet:namespace/>tplDescription]').val('');
		$('[name=<portlet:namespace/>fieldList]').empty();
		$('[name=<portlet:namespace/>selectedFields]').empty();
		$('[name=<portlet:namespace/>columnList]').empty();
		$('#showColumns').css('display','none');
		$('[name=<portlet:namespace/>leftColumnList]').empty();
		$('[name=<portlet:namespace/>rightColumnList]').empty();
		$('[name=<portlet:namespace/>columnConditon]').attr('disabled','disabled');
		$('[name=<portlet:namespace/>conditon]').attr('disabled','disabled');
		$('[name=<portlet:namespace/>value]').attr('disabled','disabled');
		$('#save-button').attr('disabled','disabled');
		$('#whereclause').val('1=1');
		$('#templateDescription').val('');
	}
	
	function getCondition(reverse)
	{
		if (reverse == "like"){
			return "LIKE";
		} else if(reverse == "equals"){
			return "="
		} else if(reverse == "notequals"){
			return "<>"
		} else if(reverse == "lessthan"){
			return "<";
		} else if(reverse == "lessthanequal"){
			return "<=";
		} else if(reverse == "greaterthan"){
			return ">";
		} else if(reverse == "greaterthanequal"){
			return ">=";
		} else if(reverse == "isnull"){
			return "= null";
		} else if(reverse == "isnotnull"){
			return "<> null";
		}
	}

	function toggleQueryFieldset() {
		var radioButtonWithCondition = document.getElementById('radioButtonWithCondition').checked;
		var buildQueryFieldset = document.getElementById('handleBuildQuery');
		var customQueryFieldset = document.getElementById('handleCustomQuery');

		if (radioButtonWithCondition) {
			buildQueryFieldset.style.display = 'none';
			customQueryFieldset.style.display = '';
		} else {
			buildQueryFieldset.style.display = '';
			customQueryFieldset.style.display = 'none';
		}
	}

	function handleSubmit() {
		var buildQueryRadioButton = document.getElementById('radioButtonAlwaysSend');

		var fieldsets = {
			'build': document.getElementById('handleBuildQuery').querySelectorAll('input, select, textarea'),
			'custom': document.getElementById('handleCustomQuery').querySelectorAll('input, select, textarea')
		};

		if (buildQueryRadioButton.checked) {
			Array.from(fieldsets.custom).forEach(function(element) { element.disabled = true; });
			Array.from(fieldsets.build).forEach(function(element) { element.disabled = false; });
		} else {
			Array.from(fieldsets.build).forEach(function(element) { element.disabled = true; });
			Array.from(fieldsets.custom).forEach(function(element) { element.disabled = false; });
		}
		return true; 
	}

	function checkWhereClauseAndQueryId(){
		var whereClauseCustomQuery = jQuery('#whereClauseCustomQuery').val();
        var queryId = jQuery("select[name='<portlet:namespace/>queryId']").val();

        if (whereClauseCustomQuery && whereClauseCustomQuery.trim() !== "" && queryId) {
            jQuery('#save-button').prop('disabled', false);
        } else {
            jQuery('#save-button').prop('disabled', true);
        }
	}
</script>

<div class="card">
<form id="alepo-managetemplates-form" class="crudform"  name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST" onsubmit="return handleSubmit();">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="QUERY_BUILDER"/></h4>
	<div class="alepo-card-body">
		<div id="downloadcontainer" class="alert alert-dismissible alert-success" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section">
		<div><strong class="lead">Success:</strong><a id="downloadLink" target="_blank"> Download</a></div>
	    </div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>
		<input type="hidden" name="<portlet:namespace/>tplIndex" value="0"/>
		<input type="hidden" id="templateIndex" name="templateIndex"/>	
		<select style="display:none;" name="tSelect" id="tSelect" >
			<option value="-1">Define Template</option>
		</select>
		<div class="row px-4"><%String currDate = AjaxHelper.formatDate(new Date());%>
			<input type="hidden" value="<%=PortalUtil.getUser(request).getUserId()%>" name="<portlet:namespace/>createdBy"/>
			<input type="hidden" name="<portlet:namespace/>lastUpdatedOn" readonly="readonly" value="<%=currDate%>" />
			<div class="col-md-6 pb-2 taglib-search-iterator">
				<div class="row">
					<label><liferay-ui:message key="TEMPLATE_NAME"/><font style="color:red">*</font></label>
				</div>
				<div class="row">
					<input type="text" class="required" id="templateName" name="templateName" maxlength="16"/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>	<liferay-ui:message key="TEMPLATE_DESC"/><font style="color:red">*</font></label>
				</div>
				<div class="row">
					<textarea name="templateDescription" id="templateDescription" class="required"> </textarea>
				</div>
			</div>
			<div class="col-md-6 pb-2">
                <div class="row">
                    <label><liferay-ui:message key="CHOOSE_OUTPUT_FORMAT"/></label>
                    <input type="radio" name="<portlet:namespace/>outputFormat" value="0" checked="checked"/>&nbsp;&nbsp;csv&nbsp;
                    <input type="radio" name="<portlet:namespace/>outputFormat" value="1" />&nbsp;&nbsp;txt
                </div>
            </div>
            <div class="col-md-6 pb-2">
                <div class="row">
                    <label><liferay-ui:message key="CHOOSE_QUERY_TYPE"/></label>
                    <input type="radio" name="<portlet:namespace/>queryType" id="radioButtonAlwaysSend" value="0" checked="checked"/>&nbsp;&nbsp;Build query&nbsp;
                    <input type="radio" name="<portlet:namespace/>queryType" id="radioButtonWithCondition" value="1" />&nbsp;&nbsp;Custom query
                </div>
            </div>
			<fieldset style="width: 96%" id="handleBuildQuery">
				<legend><liferay-ui:message key="BUILD_QUERY"/></legend>
					<!-- Query Builder Section -->
                    <div id="showQueryBuilder" class="container-fluid px-0">
                        <div class="row">
                            <!-- Tables Selection -->
                            <div class="col-12 col-md-6 col-lg-3 mb-3">
                                <div class="form-group">
                                    <label><liferay-ui:message key="LIST_OF_TABLES"/></label>
                                    <select id="table-list" name="<portlet:namespace/>tplTables" class="form-control" size="8" multiple="multiple">
                                        <option value="" disabled selected>Select Table</option>
                                        <%
										for (Iterator iterator = tableName.iterator(); iterator.hasNext();)
										{
                                                String tableNameValue = (String) iterator.next();
                                        %>
                                            <option value="<%=tableNameValue%>"><%=tableNameValue%></option>
                                        <%
                                            }
                                        %>
                                    </select>
                                </div>
                            </div>

                            <!-- Fields Selection -->
                            <div class="col-12 col-md-6 col-lg-3 mb-3">
                                <div class="form-group">
                                    <label><liferay-ui:message key="LIST_OF_FIELDS"/></label>
                                    <select id="fieldList" name="<portlet:namespace/>fieldList" class="form-control" size="8" multiple="multiple">
                                    </select>
                                </div>
                            </div>

                            <!-- Control Buttons -->
                            <div class="col-12 col-md-12 col-lg-2 mb-3 d-flex flex-lg-column justify-content-center align-items-center">
                                <input type="hidden" name="defaultValue" id="defaultValue"/>
                                <input type="hidden" name="dataTypes" id="dataTypes"/>
                                <div class="btn-group-vertical">
                                    <input type="button" value="&nbsp;&nbsp;&nbsp;&nbsp;<liferay-ui:message key="ADD_SELECTED" />&gt;&gt;&nbsp;" class="btn btn-outline-secondary mb-2" id="btn-add" to="<portlet:namespace/>selectedFields" from="<portlet:namespace/>fieldList">
                                    <input type="button" value="&lt;&lt; <liferay-ui:message key="REMOVE_DATA" />" class="btn btn-outline-secondary" id="btn-remove" to="<portlet:namespace/>selectedFields" from="<portlet:namespace/>fieldList">
                                </div>
                            </div>

                            <!-- Selected Fields -->
                            <div class="col-12 col-md-6 col-lg-3 mb-3">
                                <div class="form-group">
                                    <label><b><liferay-ui:message key="SELECTED_FIELDS"/></b></label>
                                    <div class="d-flex">
                                        <select id="selectedFields" name="<portlet:namespace/>selectedFields" class="form-control" size="8" multiple="multiple">
                                        </select>
                                        <div class="d-flex flex-column justify-content-center ml-2">
                                            <i class="btn-up fa-regular fa-circle-up gray-icon iconssize mb-2" to="<portlet:namespace/>selectedFields"></i>
                                            <i class="btn-down fa-regular fa-circle-down gray-icon iconssize" to="<portlet:namespace/>selectedFields"></i>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Where Clause Section -->
                        <div class="row mt-3">
                            <div class="col-12">
                                <div class="form-group">
                                    <label><liferay-ui:message key="WHERE_CLAUSE"/></label>
                                    <textarea name="<portlet:namespace/>whereClause" id="whereclause" class="form-control">1=1</textarea>
                                </div>
                            </div>
                        </div>

                        <!-- Clause Buttons -->
                        <div class="row mt-2">
                            <div class="col-12">
                                <div class="btn-group">
                                    <button type="button" class="btn btn-outline-secondary" id="and"><liferay-ui:message key="AND" /></button>
                                    <button type="button" class="btn btn-outline-secondary" id="or"><liferay-ui:message key="OR" /></button>
                                    <button type="button" class="btn btn-outline-secondary" id="openbrace">(</button>
                                    <button type="button" class="btn btn-outline-secondary" id="closebrace">)</button>
                                    <button type="button" class="btn btn-outline-secondary" id="clear"><liferay-ui:message key="CLEAR" /></button>
                                </div>
                            </div>
                        </div>

                        <!-- Column Conditions Section -->
                        <div id="showColumns" class="row mt-3" style="display: none;">
                            <div class="col-12">
                                <div class="row">
                                    <div class="col-12 col-md-4 mb-2">
                                        <select name="<portlet:namespace/>leftColumnList" id="leftColumnList" class="form-control">
                                            <option></option>
                                        </select>
                                    </div>
                                    <div class="col-12 col-md-4 mb-2">
                                        <select name="<portlet:namespace/>columnConditon" id="columnConditon" class="form-control" disabled="disabled">
                                            <option value="" selected="selected">Choose Condition</option>
                                            <option value="like">Contains</option>
                                            <option value="lessthan">Less Than</option>
                                            <option value="lessthanequal">Less Than Equal</option>
                                            <option value="equals">Equals</option>
                                            <option value="notequals">Not Equals</option>
                                            <option value="greaterthan">Greater Than</option>
                                            <option value="greaterthanequal">Greater Than Equal</option>
                                            <option value="isnull">Is Null</option>
                                            <option value="isnotnull">Is not Null</option>
                                        </select>
                                    </div>
                                    <div class="col-12 col-md-4 mb-2">
                                        <div class="input-group">
                                            <select name="<portlet:namespace/>rightColumnList" id="rightColumnList" class="form-control">
                                                <option></option>
                                            </select>
                                            <div class="input-group-append">
                                                <button type="button" id="addColumnsToClause" class="btn btn-outline-secondary">
                                                    <i class="fa-solid fa-plus btn-outline-icon"></i> <liferay-ui:message key="ADD"/>
                                                </button>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Value Conditions Section -->
                        <div class="row mt-3">
                            <div class="col-12">
                                <div class="row">
                                    <div class="col-12 col-md-4 mb-2">
                                        <select name="<portlet:namespace/>columnList" id="columnList" class="form-control">
                                            <option></option>
                                        </select>
                                    </div>
                                    <div class="col-12 col-md-4 mb-2">
                                        <select name="<portlet:namespace/>conditon" id="condition" class="form-control" disabled="disabled">
                                            <option value="" selected="selected">Choose Condition</option>
                                            <option value="like">Contains</option>
                                            <option value="lessthan">Less Than</option>
                                            <option value="lessthanequal">Less Than Equal</option>
                                            <option value="equals">Equals</option>
                                            <option value="notequals">Not Equals</option>
                                            <option value="greaterthan">Greater Than</option>
                                            <option value="greaterthanequal">Greater Than Equal</option>
                                            <option value="isnull">Is Null</option>
                                            <option value="isnotnull">Is not Null</option>
                                        </select>
                                    </div>
                                    <div class="col-12 col-md-4 mb-2">
                                        <div class="input-group">
                                            <input type="text" id="value" name="<portlet:namespace/>value" class="form-control" disabled="disabled"/>
                                            <div class="input-group-append">
                                                <button type="button" class="btn btn-outline-secondary" id="addToClause">
                                                    <i class="fa-solid fa-plus btn-outline-icon"></i> <liferay-ui:message key="ADD"/>
                                                </button>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
			</fieldset>
		</div>	
		<fieldset style="width: 96%" id="handleCustomQuery">
			<legend><liferay-ui:message key="CUSTOM_QUERY"/></legend>
			<div class="row"  style="padding-left: 10px;">
				<div class="col-md-6 pb-2">
					<div class="row">
						<label><liferay-ui:message key="SELECT_QUERY"/><font style="color:red">*</font></label>
					</div>
					<div class="row">
						<Select name="<portlet:namespace/>queryId" class="required">
							<option value="">None</option>
							<%
								DynamicQuery query = SqlQueryLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("exportEnabled").eq(true));
								List<SqlQuery> sqlQueryList = SqlQueryLocalServiceUtil.dynamicQuery(query);
						
								for (Object obj : sqlQueryList)
								{
									SqlQuery sqlQueryObj = (SqlQuery) obj;
							%>
							<option value="<%=sqlQueryObj.getQueryid()%>"><%=sqlQueryObj.getQueryid()%></option>
							
							<%
								}
							%>
						</Select>
					</div>
				</div>
			</div>	
			<div class="col-md-12 pb-2">
				<div class="row">
					<label><liferay-ui:message key="WHERE_CLAUSE"/><font style="color:red">*</font></label>
				</div>
				<div class="row">
					<textarea name="<portlet:namespace/>whereClause" id="whereClauseCustomQuery" style="width: 100%; height: 65px;" class="required">1=1</textarea>
				</div>
			</div>
		</fieldset>	
	</div>
	<div class="actions alepo-card-footer pt-3 mr-0 pr-4 pb-4">
		<button type="submit" id="save-button"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE"/>
		</button>
		<button type="submit" id="export-button" class="btn btn-primary"><i class="fa-solid fa-file-export btn-icon"></i><liferay-ui:message key="EXPORT"/>
		</button>
		<button type="button" id="cancel-button" onClick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>
	</div>
</form>
</div>

<style>
/* Custom styles for select boxes */
select[multiple] {
    height: 200px !important;
}

/* Adjust icon sizes */
.iconssize {
    font-size: 1.2rem;
    cursor: pointer;
}

/* Ensure consistent button spacing */
.btn-group-vertical > .btn {
    margin-bottom: 0.5rem;
}

/* Textarea height */
#whereclause {
    min-height: 65px;
}

/* Responsive adjustments for smaller screens */
@media (max-width: 768px) {
    .btn-group {
        display: flex;
        flex-wrap: wrap;
    }

    .btn-group > .btn {
        flex: 1 1 auto;
        margin: 2px;
    }
}
</style>