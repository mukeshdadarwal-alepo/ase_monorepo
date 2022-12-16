<%@page import="com.alepo.se.workflow.utils.UIHelper"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.liferay.portal.kernel.service.*"%>
<%@page import="javax.portlet.*"%>
<%@page import="com.liferay.portal.kernel.portlet.*"%>
<%@page import="javax.servlet.http.*"%>
<%@page import="com.liferay.portal.kernel.util.*"%>

<% 
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
	Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/assignmembers");
	PortletURL portletURL1 = PortletURLFactoryUtil.create(httpRequest, "usergroup_WAR_liferayextension", layout1.getPlid(), PortletRequest.RENDER_PHASE);
	portletURL1.setParameter("p_p_state","pop_up");
	portletURL1.setParameter("recId",request.getParameter("recId"));
	portletURL1.setParameter("refreshTime",String.valueOf(System.currentTimeMillis()));
	portletURL1.setParameter("mvcPath","/usergroup/includes/usergroup_assignmembers.jsp");
	//
	PortletURL portletURL2 = PortletURLFactoryUtil.create(httpRequest, "usergroup_WAR_liferayextension", layout1.getPlid(), PortletRequest.RENDER_PHASE);
	portletURL2.setParameter("p_p_state","pop_up");
	portletURL2.setParameter("recId",request.getParameter("recId"));
	portletURL2.setParameter("refreshTime",String.valueOf(System.currentTimeMillis()));
	portletURL2.setParameter("mvcPath","/usergroup/includes/usergroup_members.jsp");
	
%>
	<div id="alepo-tabs">
		<ul class="nav nav-pills">
			<li><a data-toggle="pill" href="<%=portletURL1%>"><liferay-ui:message key="USERGROUPASSIGNMEMBERS"/></a></li>
			<li><a data-toggle="pill" href="<%=portletURL2%>"><liferay-ui:message key="USERGROUPMEMBERS"/></a></li>
		</ul>
	</div>
	
<script>
jQuery(document).ready(function(){    
	jQuery( "#alepo-tabs" ).tabs({
	            cache: true,
	            ajaxOptions: {
	                error: function( xhr, status, index, anchor ) {
	                    $( anchor.hash ).html(
	                        "Couldn't load this tab. We'll try to fix this as soon as possible. " );
	                }
	            },
	            load: function(event, ui) { 
	            }
	        });
	    });
  </script>