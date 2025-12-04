<%@page import="com.liferay.portal.kernel.model.User" %>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@page import="java.util.Date"%>
<%@page import="java.text.Format"%>
<%@page import="java.text.DateFormatSymbols"%>
<%@ include file="../init.jsp" %>

<%
	String mode=request.getParameter("CMD");
	PortletURL renderURL2 = renderResponse.createRenderURL();
	String strutsPath = "/ase/usersimport_action"; 
	//actionURL.setParameter("struts_action",strutsPath);
	actionURL.setParameter("CMD", "import");
	actionURL.setParameter("ENTITY", User.class.getName());
%>
<script type="text/javascript">
jQuery(document).ready(function() {
	$('#alepo-usersimport-form').ajaxForm({
		dataType: 'json',
		beforeSubmit: function(){
			$('.response').remove();
			if($('#alepo-usersimport-form').valid()){
				actionHTML = $('.actions').html();
				var $button = $('#import-button');
                $button.prop('disabled', true);
                // Find existing icon and replace with spinner
                var $icon = $button.find('i');
                if ($icon.length > 0) {
                    $icon.data('original-class', $icon.attr('class'));
                    $icon.attr('class', 'spin-icon fa fa-spinner fa-spin mr-1');
                } else {
                    // If no icon exists, prepend spinner
                    $button.prepend('<i class="spin-icon fa fa-spinner fa-spin mr-1"></i> ');
                }
				return true;
			}
			return false;
		}, 
	    success:    function(data) { 
	    	
	    	if(data.statusCode == 0)
	    	{
				//$("#alepo-usersimport-form").before('<span class="response portlet-msg-success"> '+ htmlDecode(data.statusText) +' </span>');
	    		Liferay.Util.openToast({
	    			title: 'Success:',
	    			message: data.statusText,
	    			toastProps: {
	    				autoClose: 5000,
	    			},
	    			type: 'success',
	    		});
			}
			else
			{
				//$("#alepo-usersimport-form").before('<span class="response portlet-msg-error"> '+ htmlDecode(data.statusText) +' </span>');
				Liferay.Util.openToast({
					title: 'Error:',
					message: data.statusText,
					toastProps: {
						autoClose: 5000,
					},
					type: 'danger',
				});
			}
	    	$('.actions').html(actionHTML);
		},
		error: function(data)
		{
			$("#alepo-usersimport-form").before('<span class="response portlet-msg-error"> Unknown Error </span>');
			$('.actions').html(actionHTML);
		}
	});
});
function htmlDecode(input){
  var e = document.createElement('div');
  e.innerHTML = input;
  return e.childNodes.length === 0 ? "" : e.childNodes[0].nodeValue;
}
</script>

<div class="container-fluid">
<form id="alepo-usersimport-form" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<div class="row px-4 taglib-search-iterator">
		<div class="col-sm-6 pb-2" >
				<label><liferay-ui:message key="DATA_FILE"/><font color="red">*</font></label>
				<input type="file" name="<portlet:namespace/>dataFile" id="importUser" style="display:none;" class="dataInputFile required">
				<button type ="button" class="btn btn-primary chooseButton required" onclick="$('#importUser').click();" name="<portlet:namespace/>dataFile"><i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" /></button>
                <span class="file-name" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
		</div>
	</div>
	<br>
	<div class="actions alepo-card-footer mr-0">
		 <button type="submit" id="import-button" class="save-button"><i class="fa-solid fa-file-import btn-icon"></i><liferay-ui:message key="IMPORT_RECORDS"/>
		  </button>     
		  <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		  </button>
	</div>
</form>
</div>