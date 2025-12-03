<%@ include file="/init.jsp" %>
<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
<%@ page import="com.liferay.portal.kernel.servlet.SessionErrors" %>
<%@ page import="com.liferay.portal.kernel.servlet.SessionMessages" %>

<%-- Retrieve existing configuration --%>

<div class="pt-4 px-4">
    <liferay-ui:error key="errorMsg" message='<%= (String)SessionErrors.get(renderRequest, "errorMsg") %>' />
    <liferay-ui:success key="successMsg" message="Color scheme updated successfully" />
</div>
<%-- Form to update configuration --%>
<form id="alepo-systemconfiguration-form" name="<portlet:namespace/>fm" action="<portlet:actionURL />" method="POST">
    <div class="container-fluid">
        <div class="row px-4">
            <div class="col-sm-12 pb-2">&nbsp;</div>
            <div class="col-sm-12 pb-2">
                <div class="row">
                    <h3><liferay-ui:message key="Color Palette"/><font color="red">*</font></h3>
                </div>
                <div class="row" >
                    <textarea class="mulsel-ht required" name="<portlet:namespace/>description" style="width: 550px;height: 325px;">${colorSchemeValue}</textarea>
                    <div class="error-message" style="display:none; color:red; margin-top: 5px;">This field is required</div>
                </div>
            </div>
            <div class="col-sm-12 pb-2">
                <input type="submit" class="btn btn-primary save-button" value="<liferay-ui:message key="UPDATE"/>" >
            </div>
        </div>
    </div>
</form>

<script>
$(document).ready(function() {
    var form = $('#alepo-systemconfiguration-form');
    var textarea = $('textarea[name="<portlet:namespace/>description"]');
    var errorMessage = textarea.siblings('.error-message');

    function validateForm() {
        if (!textarea.val().trim()) {
            textarea.addClass('is-invalid');
            errorMessage.show();
            return false;
        }
        textarea.removeClass('is-invalid');
        errorMessage.hide();
        return true;
    }

    form.on('submit', function(e) {
        if (!validateForm()) {
            e.preventDefault();
            return false;
        }
        return true;
    });

    textarea.on('input', function() {
        if (textarea.val().trim()) {
            textarea.removeClass('is-invalid');
            errorMessage.hide();
        }
    });
});
</script>