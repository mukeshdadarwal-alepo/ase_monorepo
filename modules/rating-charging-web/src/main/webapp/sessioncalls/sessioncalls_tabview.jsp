<%@ include file="../init.jsp"%>

<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>

<script>
$(document).ready(function() {
 	  	jQuery( ".accordion" ).accordion({header: 'h5',autoHeight: false});
  	$( ".selector" ).accordion({ icons: { 'header': 'ui-icon-plus', 'headerSelected': 'ui-icon-minus' } });

  	<%
  		HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
		String sessioncallsPortlet= "sessioncalls_WAR_ase5231";
		String activesessionsPortlet= "activesessions_WAR_ase5231";
		long sessioncalls = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), sessioncallsPortlet);
		long activesessions = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), activesessionsPortlet);
		PortletURL sessioncallsURL = PortletURLFactoryUtil.create(httpRequest ,sessioncallsPortlet, sessioncalls ,PortletRequest.RENDER_PHASE);
		sessioncallsURL.setParameter("p_p_state","exclusive");
		sessioncallsURL.setParameter("CMD","view");
		PortletURL activesessionsURL = PortletURLFactoryUtil.create(httpRequest ,activesessionsPortlet, activesessions ,PortletRequest.RENDER_PHASE);
		activesessionsURL.setParameter("p_p_state","exclusive");
		activesessionsURL.setParameter("CMD","view");
	%>
		jQuery.get('<%=sessioncallsURL%>',function(data){
			jQuery("#sessioncalls-portlet").html(data);				
		});
		
		jQuery.get('<%=activesessionsURL%>',function(data){
			jQuery("#activesession-portlet").html(data);				
		});
});
</script>

<div class="accordion">
	<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="SESSION_CALLS"/></a></h5>
	<div id="sessioncalls-portlet">
		<div style="padding:50px 0px;margin:0 auto;text-align:center">
			<img src="/wintersky-theme/images/ase/ajax-loader.gif" />
		</div>
	</div>
	<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="ACTIVE_SESSIONS"/></a></h5>
	<div id="activesession-portlet">
		<div style="padding:50px 0px;margin:0 auto;text-align:center">
			<img src="/wintersky-theme/images/ase/ajax-loader.gif" />
		</div>
	</div>
</div>
