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
	
	renderURL.setParameter("mvcPath", "/importutility/importutility_view.jsp");
	
   ConcurrentSkipListMap<Long, ImportFileProcessor> runningJobs = FileImporter.getRunningJobs() ;
   if(!runningJobs.isEmpty()){
   %>

<script>
    jQuery(document).ready(function(){
    	jQuery( "#alepo-tabs" ).tabs({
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

<div class="card">
  	<div class="alepo-card-body">
		<div class="row px-4">
			<div id="alepo-tabs" class="col-md-12 pb-2">
			<ul>
				<%	
				for (Map.Entry<Long, ImportFileProcessor> entry : runningJobs.entrySet())
				{ %>
				<li><a href="<%=renderURL3%>&recId=<%=entry.getKey()%>"><liferay-ui:message key="BATCHIMPORT_RUNNINGTAB"/> <%= entry.getKey()%></a></li>
				<% } %>
			</ul>
			</div>
			<div class="actions alepo-card-footer p-3 mx-2">
				<button type="button" class="cancel-button cancel btn btn-outline-secondary" onClick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-arrow-left btn-outline-icon"></i><liferay-ui:message key="BACK" />
				</button>
			</div>
		</div>
	</div>
<div>
				<%
				}else{
				%>
				<div class="card">
					<div class="alepo-card-body">
						<div class="row px-4">
							<div class="response portlet-msg-error col-md-12">
								<liferay-ui:message key="BATCHIMPORT_NOIMPORTRUNNING"/>
							</div>
						</div>
					</div>
					<div class="actions alepo-card-footer p-3 mx-2">
						<button type="button" class="cancel-button cancel btn btn-outline-secondary" onClick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-arrow-left btn-outline-icon"></i><liferay-ui:message key="BACK" />
						</button>
					</div>
				</div>
				<% 
				}
				%>