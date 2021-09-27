<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="javax.portlet.ResourceURL"%>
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

	PortletURL renderURL = renderResponse.createRenderURL();
	renderURL.setWindowState(WindowState.NORMAL);

	PortletURL actionURL = renderResponse.createActionURL();
	actionURL.setWindowState(WindowState.NORMAL);

	PortletURL actionURL2 = renderResponse.createActionURL();
	actionURL2.setWindowState(WindowState.NORMAL);

	String plns = "";
	if (renderRequest != null) {
		plns = renderResponse.getNamespace();
	}
%>
Init_workflow.jsp

<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/jquery-1.9.1.js"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/jquery-ui-1.10.3.custom.js"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/jquery.pageslide.js"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/custom.js?<%=new java.util.Date() %>"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/codemirror.js"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/formatting.js"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/clike.js"></script>
<script type="text/javascript" language="javascript" src="/o/administrator/workflow/js/dynotable.js?1"></script>

<link href="/o/administrator/workflow/css/start/jquery-ui-1.10.3.custom.css?11121" rel="stylesheet">
<link href="/o/administrator/workflow/css/custom.css?1s1221" rel="stylesheet">
<link href="/o/administrator/workflow/css/codemirror.css?21221222" rel="stylesheet">