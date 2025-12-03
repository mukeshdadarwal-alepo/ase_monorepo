<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>


<div class="card" style="box-shadow: none;">
		<label class="component-title entry-title"><liferay-ui:message key="POPUP_HEADER"/></label>
 		<label>	<liferay-ui:message key="POPUP_MESSAGE"/></label>
	<div class="alepo-card-footer mx-2 d-flex flex-row-reverse row pt-1 pb-1">
		<button type="button" class="cancel-button" onclick="Liferay.Util.getWindow('loginDialog').destroy();"><i class="fa-solid fa-check btn-icon"></i><liferay-ui:message key="OK" />
		</button>
	</div>
</div>