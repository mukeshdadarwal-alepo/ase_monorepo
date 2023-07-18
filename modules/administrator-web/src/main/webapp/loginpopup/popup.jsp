<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>


<div class="card" style="box-shadow: none;">
		<label class="component-title entry-title"><liferay-ui:message key="POPUP_HEADER"/></label>
 		<label>	<liferay-ui:message key="POPUP_MESSAGE"/></label>
	<div class="alepo-card-footer mx-2 d-flex flex-row-reverse row pt-1 pb-1">
		<input type="button" class="cancel-button" value="<liferay-ui:message key="OK" />" onclick="Liferay.Util.getWindow('loginDialog').destroy();"/>
	</div>
</div>