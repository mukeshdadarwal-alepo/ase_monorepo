<%@page import="com.alepo.se.batchjob.importutil.ImportFileProcessor"%>
<%@page import="com.alepo.se.batchjob.importutil.FileImporter"%>
<%@page import="java.util.concurrent.ConcurrentSkipListMap"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<%
	PortletURL renderURL3 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL3.setWindowState(LiferayWindowState.POP_UP);
	renderURL3.setParameter("CMD", "edit");
	renderURL3.setParameter("mvcPath", "/importutility/importutility_status.jsp");
	
   ConcurrentSkipListMap<Long, ImportFileProcessor> runningJobs = FileImporter.getRunningJobs() ;
   if(!runningJobs.isEmpty()){
   %>
   
	<div class="customtabs">
	<div id="tabs">
		<ul>
		<%	
		for (Map.Entry<Long, ImportFileProcessor> entry : runningJobs.entrySet())
		   { %>
		   <li><a href="<%=renderURL3%>&recId=<%=entry.getKey()%>"><liferay-ui:message key="BATCHIMPORT_RUNNINGTAB"/> <%= entry.getKey()%></a></li>
		<% } %>
	</ul>	
	</div>
	</div>
	<script>
    jQuery(document).ready(function(){
    	jQuery( "#tabs" ).tabs({
			cache: true,
			ajaxOptions: {
				error: function( xhr, status, index, anchor ) {
					$( anchor.hash ).html("Couldn't load this tab. We'll try to fix this as soon as possible. " );
				}
			},
			load: function(event, ui) { 				
			}
		});
	});	
</script>
<%
   }else{
   %>
<span class="response portlet-msg-error">
   <liferay-ui:message key="BATCHIMPORT_NOIMPORTRUNNING"/>
</span>
<% 
   }
   %>
   <br />
     <input id="cancel-button" type="button" class="cancel" onclick="obatchimporttable_cancelPage()" value="<liferay-ui:message key="BACK" />" />