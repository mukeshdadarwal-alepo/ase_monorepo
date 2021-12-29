<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.alepo.se.administrator.portlet.helper.audit.*"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@ include file="../init.jsp"%>
<%
    String auditTrailDetail = GetterUtil.getString(request.getAttribute("auditTrailDetail"), StringPool.BLANK);
	JSONObject jsonObject = JSONFactoryUtil.createJSONObject(auditTrailDetail);
	PortletURL renderBackURL = renderResponse.createRenderURL();
%>
<div class="container-fluid container-fluid-max-xl">
	<fieldset>
		<legend>
			<big><liferay-ui:message key="AUDIT_TRAIL_DETAIL" /> </big>
		</legend>
		<table class="taglib-search-iterator" width="90%" border="1">
		<tr class="portlet-section-header results-header">
			<TH style="height: 25px;"><FONT FACE="Verdana,Arial,Serif,Tahoma" SIZE="1" CLASS="small"><B>Column Name</B></FONT></TH>
			<TH style="height: 25px;"><FONT FACE="Verdana,Arial,Serif,Tahoma" SIZE="1" CLASS="small"><B>Column Value</B></FONT></TH>
		</tr>
		<%
		int i=0;
		Iterator<String> iterator = jsonObject.keys();
		while(iterator.hasNext()) {
		    String key = iterator.next();
		%>
		
		<tr class="portlet-section-body results-row <%= (i%2) == 0 ? "alt" : "" %>">
			<td style="height: 25px;"><%=key %></td>
			<td style="height: 25px;"><%=jsonObject.get(key) %></td>
		</tr>
		<%
		i++;
		} %>
	</table>
		<br>

		<hr />
		<br /> <input type="button" class="cancel-button"
			value="<liferay-ui:message key='CANCEL'/>"
			onClick="location.href='<%=renderBackURL.toString()%>'">
	</fieldset>
</div>