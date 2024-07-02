<%@page import="com.alepo.product.ase.model.EventVariables"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.alepo.se.utils.AseInfoLogger"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>

<%
	final Log logger = AseInfoLogger.getLogger();
	//added ajax specific code
	String strutsActionPath = "/notify/templatevar_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", EventVariables.class.getName());	
	actionURL.setParameter("CMD", "edit");
	
	
%>
<script type="text/javascript">
	// Ajax function for duplicacy check
	
	
	jQuery(document).ready(function() {		
		$('#variables-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){				
				$('.response').remove();
				if($('#variables-fm').valid()){
					$('[type=submit]').attr("disabled","disabled");
					return true;
				}
				return false;
			}, 
		    success:    function(data) { 
		    	resetTemplateForm();
		    	oTableevent.fnDraw(false);
		    	$('[type=submit]').removeAttr("disabled");
		    	if(isSucceeded(data.statusCode)){
					$("#variables-fm").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
		    	}
		    	else{
		    		$('#variables-fm').html('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
		    	}
		    	$('.response').fadeOut(10000);
			},
			error: function(data)
			{
				$('[type=submit]').removeAttr("disabled");
				$('#variables-fm').html('<span class="response portlet-msg-error"> Failed to Process Request </span>');
			}
		});		
	});
	
	
	
</script> 
	

	

<form id="variables-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<table class="taglib-search-iterator" width="90%">
		<tr>
			<td><liferay-ui:message key="VARIABLENAME"/></td>
			<td><input type="text" name="<portlet:namespace/>variableName"  class="required"></td>
		</tr>	
		
		<tr>
			<td><liferay-ui:message key="VARIABLESCRIPT"/></td>
			<td><textarea name="<portlet:namespace/>executeScript" class=""   cols="50" rows="5" style="width:300px;"   ></textarea></td>
		</tr>		
	</table>
	<br/>
	<hr/>
	<br/>
	<button type="submit">
		<i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE"/>
	</button>
	<button id="reset-button" type="reset" onClick="resetTemplateForm()">
		<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
	</button>
			
</form>
