<%@include file="../init.jsp" %>

<%
PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
addURL.setParameter("mvcPath", "");
addURL.setParameter("CMD", "form");
addURL.setWindowState(LiferayWindowState.NORMAL);

PortletURL associatedServiceOptionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
associatedServiceOptionURL.setParameter("mvcPath", "");
associatedServiceOptionURL.setParameter("CMD", "assasoisiatedServiceOptions");
associatedServiceOptionURL.setWindowState(LiferayWindowState.NORMAL);

PortletURL planIndicatorURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
planIndicatorURL.setParameter("mvcPath", "");
planIndicatorURL.setParameter("CMD", "planIndicator");
planIndicatorURL.setWindowState(LiferayWindowState.NORMAL);
%>
<script>

   function loadTabs(){
	   jQuery( "#alepo-tabs" ).tabs({
		   beforeLoad: function(event, ui) {
			      if (ui.panel.html() === "") {
			        return true;
			      } else {
			        return false;
			      }
			    }
			}
		});
   }

    jQuery(document).ready(function(){    
    	loadTabs();
	});
	
</script>


	<div id="alepo-tabs">
		<ul  class="tabs-select">
			<li id="first"><a id='alepo-tabs-1' href="<%=addURL%>" ><liferay-ui:message key='GENERAL'/></a></li>
			<li id="demo" style="display:none"><a id='alepo-tabs-2' href="<%=associatedServiceOptionURL%>" ><liferay-ui:message key='AVAILABLE_WITH_SERVICEOPTION'/></a></li>
			<%-- <li id="pi" style="display:none"><a id='alepo-tabs-3' href="<%=planIndicatorURL%>" ><liferay-ui:message key='PKG_ADVISOR'/></a></li> --%>
		</ul>
	</div>
