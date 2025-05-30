<%@ include file="../init.jsp" %>
<%@page import="java.util.List" %>
<%@page import="java.util.Optional" %>
<%@page import="com.alepo.se.notification.model.EventType" %>
<%@page import="com.alepo.se.notification.service.EventTypeLocalServiceUtil" %>
<%
	//added ajax specific code
	String strutsActionPath = "/notify/event_action";
	actionURL.setParameter("mvcPath", "/events/event_view.jsp");
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", Event.class.getName());
	actionURL.setParameter("mvcPath", "/events/event_view.jsp");
	//actionURL.setParameter("CMD", "process");	
	
	String[] eventTypesSupported = GetterUtil.getString(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","eventTypesSupported"), "") .split(",");
	String enableNotificationPreferences=SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","EnableNotificationPreferences");
	long eventId = 0;
	List<EventType> types = EventTypeLocalServiceUtil.getEventTypes(0,
			EventTypeLocalServiceUtil.getEventTypesCount());
	Optional<EventType> emailType = types.stream().filter(e -> "email".equalsIgnoreCase(e.getTypename()))
			.findFirst();

	if (emailType.isPresent()) {
		eventId = emailType.get().getEventtypeid();
	}
%>
<script type="text/javascript">
	// Ajax function for duplicacy check
	var eventTypesSupported  = new Map();
	
	<%for(String eventType:eventTypesSupported){%>
		eventTypesSupported.set('<%=eventType%>','<%=eventType%>');
	<%}%>
	
	var tinymceid = 'contents';
	jQuery(document).ready(function() {		
		$('#eventtype').on('change', function() {
		    if ($(this).val() === '<%=eventId%>') {
		      $('#fromText').addClass('email');
		      $('#custom1').addClass('email');
		    } else {
		      $('#fromText').removeClass('email');
		      $('#custom1').removeClass('email');
		    }
		  });
		if($("#eventtype option:selected").attr("htmlEnable")==1){	        
			mode = "exact";

		}else{
			mode = "none"; 
		}	

		if(eventTypesSupported.get($("#eventtype option:selected").text()))
		{
			setDisplayForNotPreferences("");
		}
		tinyMCE.init({
				// General options
			    mode : mode,
				elements : "contents",
				theme : "advanced",
			    plugins : "autolink,lists,spellchecker,pagebreak,style,layer,table,save,advhr,advimage,advlink,emotions,iespell,inlinepopups,insertdatetime,preview,media,searchreplace,print,contextmenu,paste,directionality,fullscreen,noneditable,visualchars,nonbreaking,xhtmlxtras,template",
			
			    // Theme options
			  	theme_advanced_buttons1 : "bold,italic,underline,strikethrough,|,justifyleft,justifycenter,justifyright,justifyfull,|,insertdate,inserttime,preview,|,forecolor,backcolor,cleanup",
			    theme_advanced_buttons2 : "search,replace,|,bullist,numlist,|,outdent,indent,blockquote,|,undo,redo,|,link,unlink,help,code",
			    theme_advanced_buttons3 : "formatselect,fontselect,fontsizeselect",	    
			    theme_advanced_toolbar_location : "top",
			    theme_advanced_toolbar_align : "left",
			    theme_advanced_statusbar_location : "bottom",
			    theme_advanced_resizing : true,
			
			    // Skin options
		        skin : "o2k7",
		        skin_variant : "silver",

		        //tinyMCE.init dark theme configuration
		        body_class : "moon",
		        content_css : "",
		        
		        // Drop lists for link/image/media/template dialogs
		        template_external_list_url : "js/template_list.js",
		        external_link_list_url : "js/link_list.js",
		        external_image_list_url : "js/image_list.js",
		        media_external_list_url : "js/media_list.js",

		        // Replace values for the template plugin
		        template_replace_values : {
		                username : "Some User",
		                staffid : "991234"
		        }
		});
		
	$('#event-fm').ajaxForm({
		dataType: 'json',
		beforeSubmit: function(){	
			$('.response').remove();
			if($('#event-fm').valid()){
				$('[type=submit]').attr("disabled","disabled");
				return true;
			}
			return false;
		}, 
	    success:    function(data) { 	    	
	    	
	    	if($("#eventtype option:selected").attr("htmlEnable")==1){	        
				if (!tinyMCE.get(tinymceid)) {    
					tinyMCE.execCommand('mceAddControl', false, tinymceid);
				}
		        
			}else{
				 if (tinyMCE.get(tinymceid)) {
			            tinyMCE.execCommand('mceRemoveControl', false, tinymceid); 
			     }	        
			}
	    	oTableEvent.draw(true);
	    	$('[type=submit]').removeAttr("disabled");
	    	if(isSucceeded(data.statusCode)){
	    		if(!$("input[name=<portlet:namespace/>eventname]").is('[readonly]')){
	    			resetEventForm();
	    		}
				//$("#event-fm").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
				showSuccessAlert($("#event-fm"), data.statusText)
	    	}
	    	else{
	    		//$('#event-fm').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
	    		showErrorAlert($('#event-fm'), data.statusText);
	    	}
	    	//$('.response').fadeOut(10000);
		},
		error: function(data)
		{
			$('[type=submit]').removeAttr("disabled");
			showErrorAlert($('#event-fm'), "Failed to Process Request ");
		}
	});
	
	$("#eventtype").change(function(){	
		if(eventTypesSupported.get($("#eventtype option:selected").text()))
		{
			setDisplayForNotPreferences("");
		}
		else{
			$("input[name=<portlet:namespace/>isUpdatableByCustomer]").val("false");
			$("input[name=<portlet:namespace/>isUpdatableByCustomer_checkBox]").attr('checked',false);
			$("input[name=<portlet:namespace/>displayName]").val("");
			$("select[name=<portlet:namespace/>eventCategory]").val("");
			setDisplayForNotPreferences("none");	
		}
		if($("#eventtype option:selected").attr("htmlEnable")==1){	        
			if (!tinyMCE.get(tinymceid)) {    
				tinyMCE.execCommand('mceAddControl', false, tinymceid);
			}
	        
		}else{
			 if (tinyMCE.get(tinymceid)) {
		            tinyMCE.execCommand('mceRemoveControl', false, tinymceid); 
		     }	        
		}			
	});
	
	
	$("#aneventvar").click(function(){
		var val = $("#eventvariable").val();	
		if(val!=null && val!=""){
			if (tinyMCE.get(tinymceid)) {    
				tinyMCE.activeEditor.selection.setContent("["+val+"]");
			}else{				
				$('#contents').insertAtCaret("["+val+"]");			
			}
		}
	
	});
	
	
	loadFieldInfo($("#eventtype").val());
	});
	
	function resetEventForm(){			
		jQuery("input[name=<portlet:namespace/>eventname]").removeAttr('readonly');
		var v = jQuery("select[name=<portlet:namespace/>eventtype]").css('display','block').next().html("");	
		
		if (tinyMCE.get(tinymceid))tinyMCE.get("contents").setContent("");
		jQuery("input[type=submit]",$("#event-fm")).val("Save");	
		
    	$('#event-fm').resetForm();
    	if($("#eventtype option:selected").attr("htmlEnable")==1){	        
			if (!tinyMCE.get(tinymceid)) {    
				tinyMCE.execCommand('mceAddControl', false, tinymceid);
			}	        
		}else{
			 if (tinyMCE.get(tinymceid)) {
		            tinyMCE.execCommand('mceRemoveControl', false, tinymceid); 
		     }	        
		}
    	
    	jQuery("#<portlet:namespace/>afterscdiv,#<portlet:namespace/>beforescdiv").html("");
    	jQuery("input[name=<portlet:namespace/>aftersc]").val("");
    	jQuery("input[name=<portlet:namespace/>beforesc]").val("");
    	
    	loadFieldInfo(jQuery("#eventtype").val());	
    	jQuery("[name=<portlet:namespace/>CMD]").val("addNotificationEvent");	
		/*$("select").removeClass("chzn-done").css('display', 'inline').data('chosen', null);
		$("*[class*=chzn]").remove();
    	$("select").chosen({no_results_text: "No results matched"});
		$("select").each(function(){$(this).trigger("liszt:updated");});	*/
	}	

	function CopyHTML()
	{	
		checkUserLoggedStatus(); //checking login status before proceeding
		if (tinyMCE.get(tinymceid)) {    
			$('#'+tinymceid).val(tinyMCE.get(tinymceid).getContent());
		}
		
		<%if(!(enableNotificationPreferences.equals("1"))){%>
			$("input[name=<portlet:namespace/>displayName]").val($("input[name=<portlet:namespace/>eventname]").val());
		<%}%>
		
	}
	
	function setDisplayForNotPreferences(displayProp)
	{
			$("#isUpdatableByCustomer").css("display",displayProp);
			$("#displayName").css("display",displayProp);
			$("#eventCategoryRow").css("display",displayProp);		
	}
</script>	 

<div class="card">
<form id="event-fm" class="crudform" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
  <h4 class="alepo-card-header generic-text-color">Event Configuration</h4>
	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-6 pb-2" style="display: none;">
	   			<div class="row">
	      	 		 <label><span class="eventindexLable"><liferay-ui:message key="EVENTINDEX"/></span> <font color="red">*</font></label>
	    		</div>
	   			<div class="row">
	    		    <input type="text" name="<portlet:namespace/>eventindex">
	   			</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><span class="eventnameLable"><liferay-ui:message key="EVENTNAME"/></span> <font color="red">*</font></label>
				</div>
				<div class="row">
					<input type="text" name="<portlet:namespace/>eventname"  class="required" style="width: 92% !important;" >
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><span class="eventtypeLable"><liferay-ui:message key="EVENTTYPE"/></span> <font color="red">*</font></label>
				</div>
				<div class="row w100">
					<select name="<portlet:namespace/>eventtype" id="eventtype" style="width: 92% !important;">
					<%
						List<EventType> list =EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil.getEventTypesCount());
						for (EventType type : list){
					%>
					<option value="<%=type.getEventtypeid()%>" htmlEnable="<%=type.getHtmlcontents()%>"><%=type.getTypename() %></option>
					<%
						}
					%>
				</select><div style="width: 100%;"></div>
				</div>
			</div>
			<%
		if(enableNotificationPreferences.equals("1"))
		{
		%>
			<div class="col-md-6 pb-2" id="isUpdatableByCustomer" style="display:none;" >
				<div class="row pt-4">
					<alepo-core:check name="isUpdatableByCustomer" checked="false"/>&nbsp;<b class="isUpdatableByCustomerLable"><liferay-ui:message key="UPDATABALE_AT_CUSTOMER_LEVEL"/></b>
					<span class="ml-2">
						<liferay-ui:icon-help message="Selecting this will give control to user for enabling/disabling this notification from front end (Selfcare, Customer 360)" />
					</span>
				</div>
			</div>
			<div class="col-md-6 pb-2" id="displayName" style="display:none;" >
				<div class="row">
					<label><span class="displayNameLable"><liferay-ui:message key="DISPLAY_NAME"/></span> <font color="red">*</font></label><liferay-ui:icon-help message="Name entered here will be displayed on customer facing channels (Customer 360, Selfcare)" />
				</div>
				<div class="row w100">
					<input type="text" class="required" maxchars="20" name="<portlet:namespace/>displayName">
				</div>
			</div>
			<div class="col-md-6 pb-2" id="eventCategoryRow" style="display:none;" >
				<div class="row">
					<label><span class="eventCategoryLable"><liferay-ui:message key="EVENT_CATEGORY"/></span></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>eventCategory" id="eventCategory" >
				  <%  Map<String, String> map = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "NotificationCategories");
					for (Entry<String, String> e : map.entrySet())
					{                
				  %>
			      <option value="<%=e.getKey()%>"> <%=e.getValue()%></option>
					<%}%>				  
			    </select>
				</div>
			</div>
			<%}
			else
			{%>
				<input type="hidden" maxchars="20" value="" name="<portlet:namespace/>displayName">
			<%}%>
			<div class="col-md-6 pb-2" id="fromField" style="width: 92% !important;">
				<div class="row">
					<label><span class="fromLable"><liferay-ui:message key="FROM"/></span></label>
				</div>
				<div class="row w100">
					<input type="text" id="fromText" class="email" name="<portlet:namespace/>sentfrom">
				</div>
			</div>
			<div class="col-md-6 pb-2" id="subjectField" style="width: 92% !important;" >
				<div class="row">
					<label><span class="subjectLable"><liferay-ui:message key="SUBJECT"/></span></label>
				</div>
				<div class="row">
					<input type="text" id="subjectText" name="<portlet:namespace/>subject">
				</div>
			</div>
		</div>
		<div class="px-0" id="contentsField">	
			<div class="row pl-4" >
				<label><span class="contentsLable"><liferay-ui:message key="CONTENTS"/></span></label>
			</div>
		</div>
		<div class="row pl-4">
			<textarea name="<portlet:namespace/>contents" id="contents" class=""   cols="50" rows="5" ></textarea>
		</div>
		<fieldset>
		<legend>
			<label><liferay-ui:message key="ADDITIONAL_DETAILS"/></label>
		</legend>
		<div class="row px-4">
			<div class="col-md-6 pb-2" id="shellField"  >
				<div class="row">
					<div class="col-md-4 pt-1 px-0">
						<label><liferay-ui:message key="BEAN_SHELL_SCRIPT"/></label>
					</div>
					<div class="col-md-3 pt-1">
						<input type="hidden" name="<portlet:namespace/>beforesc" />	
						<div style="display:none;width: 700px; padding:5px; height: 150px;border:#333 1px solid;margin:5px 0; overflow: auto;" id="<portlet:namespace/>beforescdiv"></div>				
						<i class="fa-solid fa-pen-to-square float-right mr-6 mt-1" id="<portlet:namespace/>beforesclnk"></i>
					</div>
				</div>
			</div>
			<div class="col-md-6 pb-2"  >
				<div class="row">
					<div class="col-md-4 pt-1 px-0">
						<label><liferay-ui:message key="AUDIT_SHELL_SCRIPT"/></label>
					</div>
					<div class="col-md-3 pt-1">
						<input type="hidden" name="<portlet:namespace/>aftersc" />							
						<div style="display:none;width: 700px;padding:5px; height: 150px;border:#333 1px solid;margin:5px 0; overflow: auto;" id="<portlet:namespace/>afterscdiv"></div>		
						<i class="fa-solid fa-pen-to-square float-right mr-6 mt-1" id="<portlet:namespace/>aftersclnk"></i>
					</div>
				</div>
			</div>
			<div class="col-md-6 pb-2" id="custom1Field"  >
				<div class="row">
					<label><span class="custom1Field"><liferay-ui:message key="CUSTOMFIELD1"/></span></label>
				</div>
				<div class="row">
					<input type="text" id="custom1" name="<portlet:namespace/>custom1" class="email" >
				</div>
			</div>
			<div class="col-md-6 pb-2" id="custom2Field"  >
				<div class="row">
					<label><span class="custom2Field"><liferay-ui:message key="CUSTOMFIELD2"/></span></label>
				</div>
				<div class="row w100">
					<input type="text" id="custom2" name="<portlet:namespace/>custom2" >
				</div>
			</div>
			<div class="col-md-6 pb-2" id="custom3Field"  >
				<div class="row">
					<label><span class="custom3Field"><liferay-ui:message key="CUSTOMFIELD3"/></span></label>
				</div>
				<div class="row">
					<input type="text" id="custom3" name="<portlet:namespace/>custom3">
				</div>
			</div>
			<div class="col-md-6 pb-2" id="custom4Field"  >
				<div class="row">
					<label><span class="custom4Field"><liferay-ui:message key="CUSTOMFIELD4"/></span></label>
				</div>
				<div class="row w100">
					<input type="text" id="custom4" name="<portlet:namespace/>custom4">
				</div>
			</div>	
		</div>
		</fieldset>
	</div>
	<div class="actions alepo-card-footer mx-2">
			<button id="save-button" type="submit"  onclick="CopyHTML();"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
			</button>
			<button class="reset-button" type="reset" onclick="resetEventForm()"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
			</button>
			<input type="hidden" name="<portlet:namespace/>CMD" value="addNotificationEvent"/>
	</div>
</form>
</div>

<div id="<portlet:namespace/>afterscdialog" title="Bean Shell Editor" class="aleposewrapper">
	<div class="codemirrdialog">
		<textarea name="<portlet:namespace/>afterscdialog"  id="<portlet:namespace/>afterscdialog_field" style="width:100%;"></textarea>
	</div>
	<br />
	<div class="dialogbutton actions">
		<button type="button" class="float-right update-button btn btn-primary" onClick="return updateData('aftersc')">
			<i class="fa-solid fa-floppy-disk btn-icon"></i> <alepo-core:message key='UPDATE' />
		</button> 
		<button type="button" class="float-right cancel-button btn btn-outline-secondary" onClick="return closeDialog('<portlet:namespace/>afterscdialog')">
			<i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key='CLOSE' />
		</button>
	</div>
	<div style="clear:both"></div>
</div>
<div id="<portlet:namespace/>beforescdialog" title="Bean Shell Editor" class="aleposewrapper">
		<div class="codemirrdialog">
		<textarea name="<portlet:namespace/>beforescdialog" id="<portlet:namespace/>beforescdialog_field" style="width:100%;"></textarea>		
		
		
		</div>
		<br />
		<div class="dialogbutton actions">
			<button type="button" onClick="return updateData('beforesc')" class="float-right update-button btn btn-primary"><i class="fa-solid fa-floppy-disk btn-icon"></i> <alepo-core:message key='UPDATE' />
			</button> 
			<button type="button" class="float-right cancel-button btn btn-outline-secondary" onClick="return closeDialog('<portlet:namespace/>beforescdialog')"><i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key='CLOSE' />
			</button>
		</div>
	    <div style="clear:both"></div>
</div>
<script>
var editor1 ;
var editor2 ;
$(function() {			
	


$( "#<portlet:namespace/>afterscdialog,#<portlet:namespace/>beforescdialog" ).dialog({
	autoOpen: false,
	height: 450,
	width: 700,
	modal: true,
	stack: true,
	resizable: false
});
editor1 = CodeMirror.fromTextArea(document.getElementById("<portlet:namespace/>beforescdialog_field"), {
	lineNumbers: true,
	matchBrackets: true,
	mode: "text/x-java"
	}); 
editor2 = CodeMirror.fromTextArea(document.getElementById("<portlet:namespace/>afterscdialog_field"), {
	lineNumbers: true,
	matchBrackets: true,
	mode: "text/x-java"
	}); 
$( "#<portlet:namespace/>beforesclnk" ).click(function() {		
	editor1.setValue(jQuery("input[name=<portlet:namespace/>beforesc]").val());	
	$( "#<portlet:namespace/>beforescdialog" ).dialog( "open" );
	editor1.refresh();
});
$( "#<portlet:namespace/>aftersclnk" ).click(function() {
	editor2.setValue(jQuery("input[name=<portlet:namespace/>aftersc]").val());	
	$( "#<portlet:namespace/>afterscdialog" ).dialog( "open" );
	editor2.refresh();
});
});
function closeDialog(id){
	$( "#"+id ).dialog( "close" );
	return false;
}
function updateData(id){
	var val;
	if(id =='beforesc'){
		val = editor1.getValue();
	}else{
		val = editor2.getValue();
	}
	
	jQuery("input[name=<portlet:namespace/>"+id+"]").val(val);
	jQuery("#<portlet:namespace/>"+id+"div").html(val);
	
	$( "#<portlet:namespace/>"+id+"dialog" ).dialog( "close" );
	if($("input[name=<portlet:namespace/>eventname]").is('[readonly]')){
		$('#event-fm').submit();
	}
	return false;
}


</script>

<style>
#contents_parent, #contents_tbl{
	width: 96% !important;
}
.codemirrdialog{
	background:#FFF;
	max-height: 300px;
}
.fieldsetbox{
	width:93% !important;
}
.fa-pen-to-square {
	color: var(--alepo-color500) !important;
}
</style>