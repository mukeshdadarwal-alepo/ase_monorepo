<%@page import="com.liferay.portal.util.PropsUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.WindowState"%>
<script type="text/javascript" src="<%=ctxPath%>/html/js/custom.js"></script>
<%
WindowState state = renderRequest.getWindowState();
if (state != null && state.toString().equals(LiferayWindowState.POP_UP.toString())){%>
    

<script type="text/javascript" language="javascript" src="/wintersky-theme/javascript/ase/common.js?t=<%=request.getSession().getCreationTime()%>"></script>
    <style type="text/css">
            @import "/wintersky-theme/css/ase/common.css";
    </style>
<%
}else if(state != null && state.toString().equals(LiferayWindowState.EXCLUSIVE.toString())){
%>
<script type="text/javascript" language="javascript" src="/wintersky-theme/javascript/ase/onload.js?t=<%=request.getSession().getCreationTime()%>"></script>
<% } %>

