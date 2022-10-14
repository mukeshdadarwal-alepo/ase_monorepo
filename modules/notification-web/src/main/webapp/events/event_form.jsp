<%@ include file="../init.jsp" %>
<%	
	//added ajax specific code
	String strutsActionPath = "/notify/event_action";
	actionURL.setParameter("mvcPath", "/events/event_view.jsp");
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", Event.class.getName());
	actionURL.setParameter("mvcPath", "/events/event_view.jsp");
	//actionURL.setParameter("CMD", "process");	
	
	 String[] eventTypesSupported = GetterUtil.getString(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","eventTypesSupported"), "") .split(",");
%>
<script type="text/javascript">
	// Ajax function for duplicacy check
	var eventTypesSupported  = new Map();
	
	<%for(String eventType:eventTypesSupported){%>
		eventTypesSupported.set('<%=eventType%>','<%=eventType%>');
	<%}%>
	
	var tinymceid = 'contents';
	jQuery(document).ready(function() {		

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
	    		showErrorAlert($('#event-fm'), getResponseMessageWithCovertedCode(data));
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
		if (tinyMCE.get(tinymceid)) {    
			$('#'+tinymceid).val(tinyMCE.get(tinymceid).getContent());
		}
	}
	
	function setDisplayForNotPreferences(displayProp)
	{
			$("#isUpdatableByCustomer").css("display",displayProp);
			$("#displayName").css("display",displayProp);
			$("#eventCategoryRow").css("display",displayProp);		
	}
</script>	 

<form id="event-fm" class="crudform" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<table class="taglib-search-iterator">
		<tr>
			<td width="165"><label><span class="eventnameLable"><liferay-ui:message key="EVENTNAME"/></span> <font color="red">*</font></label> </td>
			<td><input type="text" name="<portlet:namespace/>eventname"  class="required" style="width: 672px;"></td>
		</tr>		
		<tr>
				<td><label><span class="eventtypeLable"><liferay-ui:message key="EVENTTYPE"/></span> <font color="red">*</font></label> </td>
				<td><select name="<portlet:namespace/>eventtype" id="eventtype" style="width: 679px;">
					<%
						List<EventType> list =EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil.getEventTypesCount());
						for (EventType type : list){
					%>
					<option value="<%=type.getEventtypeid()%>" htmlEnable="<%=type.getHtmlcontents()%>"><%=type.getTypename() %></option>
					<%
						}
					%>
				</select><span></span>
				</td>
				
		</tr>
		<%
		if("1".equals(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","EnableNotificationPreferences")))
		{
		%>
        <tr id="isUpdatableByCustomer" style="display:none;">
			<td></td>
			<td><alepo-core:check name="isUpdatableByCustomer" checked="false"/>&nbsp;<b class="isUpdatableByCustomerLable"><liferay-ui:message key="UPDATABALE_AT_CUSTOMER_LEVEL"/></b> 
			<liferay-ui:icon-help message="Selecting this will give control to user for enabling/disabling this notification from front end (Selfcare, Customer 360)" />
			</td>
		</tr>
		<tr id="displayName" style="display:none;" >
			<td><label><span class="displayNameLable"><liferay-ui:message key="DISPLAY_NAME"/></span> <font color="red">*</font></label></td>
			<td><input type="text" class="required" maxchars="20" name="<portlet:namespace/>displayName" style="width: 672px;">
			<liferay-ui:icon-help message="Name entered here will be displayed on customer facing channels (Customer 360, Selfcare)" />
			</td>
		</tr>
		<tr id="eventCategoryRow" style="display:none;" >
			<td><label><span class="eventCategoryLable"><liferay-ui:message key="EVENT_CATEGORY"/></span></label> </td>
			<td>
			    <select name="<portlet:namespace/>eventCategory" id="eventCategory" style="width: 679px;" >
				  <%  Map<String, String> map = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "NotificationCategories");
					for (Entry<String, String> e : map.entrySet())
					{                
				  %>
			      <option value="<%=e.getKey()%>"> <%=e.getValue()%></option>
					<%}%>				  
			    </select>
			</td>
		</tr>	
		<%}%>
		<tr id="fromField">
			<td><label><span class="fromLable"><liferay-ui:message key="FROM"/></span></label> </td>
			<td><input type="text" id="fromText" name="<portlet:namespace/>sentfrom" style="width: 672px;"></td>
		</tr>
		<tr id="subjectField">
			<td><label><span class="subjectLable"><liferay-ui:message key="SUBJECT"/></span></label></td>
			<td><input type="text" id="subjectText" name="<portlet:namespace/>subject" style="width: 672px;"></td>
		</tr>
		<tr id="contentsField">
			<td><label><span class="contentsLable"><liferay-ui:message key="CONTENTS"/></span></label></td>
			<td>
					<textarea name="<portlet:namespace/>contents" id="contents" class=""   cols="50" rows="5" style="width:679px;"   ></textarea>
					<%-- <br />
					<select id="eventvariable">
						<%
							List<EventVariables> list1 =EventVariablesLocalServiceUtil.getEventVariableses(0, EventVariablesLocalServiceUtil.getEventVariablesesCount());
							for (EventVariables type : list1){
						%>
						<option value="<%=type.getVariableName()%>"><%=type.getVariableName() %></option>
						<%
							}
						%>
					</select>				
					<a href="##" id="aneventvar">Insert Into Contents</a>	 --%>	
					
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<hr><a class="seperator"  href="#" onclick="return false;"><label>Additional Details</label></a>
			</td>
		</tr>
		<tr id="shellField">
			<td ><label><liferay-ui:message key="BEAN_SHELL_SCRIPT"/></label> </td>
			<td>
				<input type="hidden" name="<portlet:namespace/>beforesc" />	
				<div style="display:none;width: 700px; padding:5px; height: 150px;border:#333 1px solid;margin:5px 0; overflow: auto;" id="<portlet:namespace/>beforescdiv"></div>				
				<input type="button" class="edit-button" id="<portlet:namespace/>beforesclnk" value="Edit"/>
			</td>
		</tr>
		<tr>
			<td ><label><liferay-ui:message key="AUDIT_SHELL_SCRIPT"/></label></td>
			<td><input type="hidden" name="<portlet:namespace/>aftersc" />							
				<div style="display:none;width: 700px;padding:5px; height: 150px;border:#333 1px solid;margin:5px 0; overflow: auto;" id="<portlet:namespace/>afterscdiv"></div>		
				<input type="button" class="edit-button" id="<portlet:namespace/>aftersclnk" value="Edit"/>
			</td>
		</tr>
		
		<tr id="custom1Field">
			<td ><label><span class="custom1Field"><liferay-ui:message key="CUSTOMFIELD1"/></span></label> </td>
			<td><input type="text" id="custom1" name="<portlet:namespace/>custom1" style="width: 672px;" ></td>
		</tr>
		<tr id="custom2Field">
			<td><label><span class="custom2Field"><liferay-ui:message key="CUSTOMFIELD2"/></span></label></td>
			<td><input type="text" id="custom2" name="<portlet:namespace/>custom2" style="width: 672px;"></td>
		</tr>
		<tr id="custom3Field">
			<td><label><span class="custom3Field"><liferay-ui:message key="CUSTOMFIELD3"/></span></label></td>
			<td><input type="text" id="custom3" name="<portlet:namespace/>custom3" style="width: 672px;"></td>
		</tr>
		<tr id="custom4Field">
			<td><label><span class="custom4Field"><liferay-ui:message key="CUSTOMFIELD4"/></span></label></td>
			<td><input type="text" id="custom4" name="<portlet:namespace/>custom4" style="width: 672px;"></td>
		</tr>
	</table>
		
		
		
	<br/>
	<hr/>
	<br/>
	<input type="submit" value="Save" id="save-button" onclick="CopyHTML();"/>
	<input id="reset-button" type="button" onclick="resetEventForm()" value="Reset">	
	<input type="hidden" name="<portlet:namespace/>CMD" value="addNotificationEvent"/>
</form>

<div id="<portlet:namespace/>afterscdialog" title="Bean Shell Editor">
	<div style="width:95%;border:#ddd 1px solid;background:#FFF">
		<textarea name="<portlet:namespace/>afterscdialog"  id="<portlet:namespace/>afterscdialog_field" style="width:100%;"></textarea>
	</div>
	<br />
	<div ><input type="button" class="update-button btn btn-outline-primary updatebuttonimg" onClick="return updateData('aftersc')" value="Update" /> 
	<input type="button" class="cancel-button btn btn-outline-danger cancel-buttonimg" value="Close" onClick="return closeDialog('<portlet:namespace/>afterscdialog')"/>
	</div>
	<div style="clear:both"></div>
</div>
<div id="<portlet:namespace/>beforescdialog" title="Bean Shell Editor">
		<div style="width:95%;border:#ddd 1px solid;background:#FFF">
		<textarea name="<portlet:namespace/>beforescdialog" id="<portlet:namespace/>beforescdialog_field" style="width:100%;"></textarea>		
		
		
		</div>
		<br />
		<div ><input type="button" onClick="return updateData('beforesc')" value="Update" class="update-button btn btn-outline-primary updatebuttonimg"/> 
		<input type="button"  value="Close" class="cancel-button btn btn-outline-danger cancel-buttonimg" onClick="return closeDialog('<portlet:namespace/>beforescdialog')"/>
		</div>
	    <div style="clear:both"></div>
</div>
<script>
var editor1 ;
var editor2 ;
$(function() {			
	


$( "#<portlet:namespace/>afterscdialog,#<portlet:namespace/>beforescdialog" ).dialog({
	autoOpen: false,
	height: 400,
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