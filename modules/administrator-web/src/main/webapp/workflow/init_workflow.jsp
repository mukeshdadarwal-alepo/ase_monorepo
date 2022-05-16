<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="javax.portlet.ResourceURL"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<%@ taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %>
<%@ taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
<liferay-theme:defineObjects />
<portlet:defineObjects />
<%
	String ctxPath = request.getContextPath();
	if (ctxPath != null && ctxPath.length()==1) {
		ctxPath = "";
	}
	
	PortletURL renderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	//PortletURL renderURL = renderResponse.createRenderURL();
	renderURL.setWindowState(WindowState.NORMAL);

	PortletURL actionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	//PortletURL actionURL = renderResponse.createActionURL();
	actionURL.setWindowState(WindowState.NORMAL);

	PortletURL actionURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	//PortletURL actionURL2 = renderResponse.createActionURL();
	actionURL2.setWindowState(WindowState.NORMAL);

	String plns = "";
	if (renderRequest != null) {
		plns = renderResponse.getNamespace();
	}
%>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/custom.js?<%=new java.util.Date() %>"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/codemirror.js"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/formatting.js"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/clike.js"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/dynotable.js?11"></script>

<link href="/o/administrator/workflow/css/custom-slider.css?1s1221"	rel="stylesheet">
<link href="/o/administrator/workflow/css/custom.css?1s1221"	rel="stylesheet">
<link href="/o/administrator/workflow/css/codemirror.css?21221222" rel="stylesheet">