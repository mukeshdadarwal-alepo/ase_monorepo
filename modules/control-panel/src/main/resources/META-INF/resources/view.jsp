<%@ include file="/init.jsp" %>

<%-- Retrieve existing configuration --%>


<%-- Form to update configuration --%>
<form id="alepo-systemconfiguration-form" name="<portlet:namespace/>fm" action="<portlet:actionURL />" method="POST">
    <div class="container-fluid">
        <div class="row px-4">
            <div class="col-sm-12 pb-2">&nbsp;</div>
            <div class="col-sm-12 pb-2">
                <div class="row">
                    <h3><liferay-ui:message key="Color Palette"/></h3>
                </div>
                <div class="row" >
                    <textarea class="mulsel-ht" name="<portlet:namespace/>description" style="width: 550px;height: 325px;">${colorSchemeValue} </textarea>
                </div>
            </div>
            <div class="col-sm-12 pb-2">
                <input type="submit" class="btn btn-primary save-button" value="<liferay-ui:message key="UPDATE"/>" >
            </div>
        </div>
    </div>
</form>
