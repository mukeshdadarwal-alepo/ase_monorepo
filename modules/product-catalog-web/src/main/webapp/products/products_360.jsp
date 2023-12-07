<%@include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%
String strutsPath = "/ase/products_action";
PortletURL addURL = renderResponse.createRenderURL();
addURL.setParameter("struts_action", strutsPath);
addURL.setParameter("CMD", "form");
addURL.setWindowState(LiferayWindowState.EXCLUSIVE);

PortletURL associatedServiceOptionURL = renderResponse.createRenderURL();
associatedServiceOptionURL.setParameter("struts_action", strutsPath);
associatedServiceOptionURL.setParameter("CMD", "assasoisiatedServiceOptions");
associatedServiceOptionURL.setWindowState(LiferayWindowState.EXCLUSIVE);

PortletURL planIndicatorURL = renderResponse.createRenderURL();
planIndicatorURL.setParameter("struts_action", strutsPath);
planIndicatorURL.setParameter("CMD", "planIndicator");
planIndicatorURL.setWindowState(LiferayWindowState.EXCLUSIVE);
%>
<script>

   function loadTabs(){
	   jQuery( "#plantabs" ).tabs({
			cache: true,
			ajaxOptions: {
				error: function( xhr, status, index, anchor ) {
					$( anchor.hash ).html(
						"Couldn't load this tab. We'll try to fix this as soon as possible. " );
				}
			},
			load: function(event, ui) { 
				$("#plantabs").append('<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js" />');
			}
		});
   }

    jQuery(document).ready(function(){    
    	loadTabs();
	});
	
</script>


<div class="customtabs">
	<div id="plantabs">
		<ul  class="tabs ui-tabs">
			<li id="first"><a id='planTabs-1' href="<%=addURL%>" ><liferay-ui:message key='GENERAL'/></a></li>
			<li id="demo" style="display:none"><a id='planTabs-2' href="<%=associatedServiceOptionURL%>" ><liferay-ui:message key='AVAILABLE_WITH_SERVICEOPTION'/></a></li>
			<%-- <li id="pi" style="display:none"><a id='planTabs-3' href="<%=planIndicatorURL%>" ><liferay-ui:message key='PKG_ADVISOR'/></a></li> --%>
		</ul>
	</div>
</div>
