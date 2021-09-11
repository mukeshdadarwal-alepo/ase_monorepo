<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="javax.portlet.ResourceURL"%>
<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>

<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<%@ taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %>
<%@ taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
<%@ taglib uri="http://www.alepo.com/tld/core" prefix="alepo-core"%>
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
<script>
	var loadListInLast;
</script>
<script type="text/javascript" src="https://code.jquery.com/jquery-3.6.0.min.js"/>
<script type="text/javascript" src="//cdn.datatables.net/1.7.5/js/jquery.dataTables.min.js"/>
<script type="text/javascript" src="/o/administrator/js/datatable/jquery.datatable.grouping.js"/>
<script type="text/javascript" src="/o/administrator/js/datatable/advanced_search.js"/>
<script type="text/javascript" src="/o/administrator/js/ase/jquery.validate.js"/>