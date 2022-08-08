<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.config.management.model.ConfNode" %>
<%@page import="com.alepo.se.config.management.service.*" %>
<%@page import="com.alepo.se.config.management.model.LogPath" %>

<%
	
	//added ajax specific code
	String strutsActionPath = "/ase/nodetypes_action";
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", LogPath.class.getName());	
	actionURL.setParameter("CMD", "editlog");	
	actionURL.setParameter("generatePrimaryKey", "true");	
	
	LogPath record = LogPathLocalServiceUtil.createLogPath(0);
	if(request.getParameter("recId")!=null){
		int recId = Integer.parseInt(request.getParameter("recId"));
		record = LogPathLocalServiceUtil.getLogPath(recId);
		actionURL.setParameter("CMD", "editlog");	
	}else{
		actionURL.setParameter("CMD", "processlog");	
	}
	
%>	

<script type="text/javascript">
	// Ajax function for duplicacy check
	
	
	jQuery(document).ready(function() {		
		$('#node-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){				
				$('.response').remove();
				if($('#node-fm').valid()){
					$('[type=submit]').attr("disabled","disabled");
					return true;
				}
				return false;
			}, 
		    success:  function(data) {	
		    		
		    	$('#node-fm').resetForm();
		    	$('[type=submit]').removeAttr("disabled");
		    	if(isSucceeded(data.statusCode)){	
		    		loadTreeView();
		    		$("#customstatusdiv").html('<span class="response portlet-msg-success"> '+ data.statusText +' </span>').css('display','block').fadeOut(10000);
		    		$("#cancel-button").click();		    			    		
			    	oTableevent.draw(false);				
		    	}
		    	else{
		    		$('#node-fm').html('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
		    	}
		    	$('.response').fadeOut(10000);
			},
			error: function(data)
			{
				$('[type=submit]').removeAttr("disabled");
				$('#node-fm').html('<span class="response portlet-msg-error"> Failed to Process Request </span>');
			}
		});	
		makeAjaxSubmit('node-fm',false,true);
	});
	function onSuccessExecute(data){
		oTableLogsList.draw(true);
	}
	
</script> 
	

<form id="node-fm" class="crudform" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		
	<table class="taglib-search-iterator" width="90%">
		<tr>
			<td><label><liferay-ui:message key="NODETYPES_PATH_IDENTIFIER" /> <font color="red">*</font></label></td>
			<td><input type="text" name="<portlet:namespace/>pathName" style="width: 280px;" value ="<%=record.getPathName() %>" class="required"></td>
		</tr>	
		
		<tr>
			<td> <liferay-ui:message key="NODETYPES_PATH" /></label><font color="red">*</font><label></td>
			<td><input type="text" name="<portlet:namespace/>path" value ="<%=record.getPath() %>" style="width: 280px;"  class="required"></td>
		</tr>		
	</table>
	<br/>
	<hr/>
	<br/>
	<input id="save-button" type="submit" value="Save" />
	<input id="cancel-button" type="button" value="Cancel"  onclick="javascript:  Liferay.Popup.close(this);" />
	<input type="hidden" id="recid" name="<portlet:namespace/>recId" value="<%=record.getRecId() %>" />
	<input type="hidden" name="<portlet:namespace/>nodeType" value="<%=request.getParameter("nodeType") %>" />
	<input id="reset-button" type="reset" value="Reset">			
</form>