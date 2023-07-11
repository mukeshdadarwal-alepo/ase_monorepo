<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>


<div class="card">
 		<label>	<liferay-ui:message key="POPUP_MESSAGE"/></label>
 		<br>
 		<br>
 		<br>
	<div class="alepo-card-footer mx-2 d-flex flex-row-reverse row pt-1 pb-1">
		<input type="button" class="cancel-button" value="<liferay-ui:message key="CLOSE" />" onclick="Liferay.Util.getWindow('loginDialog').destroy();"/>
	</div>
</div>	