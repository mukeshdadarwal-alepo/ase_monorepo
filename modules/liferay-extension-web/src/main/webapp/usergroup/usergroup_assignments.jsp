<alepo-core:div class="card">
	<alepo-core:div  id="alepo-liferay-tabs">
		<liferay-ui:tabs names="USERGROUPASSIGNMEMBERS,USERGROUPMEMBERS" param="recId" refresh="false" >
			<liferay-ui:section>
					<alepo-core:div class="container-fluid px-4">
						<% request.setAttribute("recId", request.getParameter("recId")); %>
						<jsp:include page="/usergroup/includes/usergroup_assignmembers.jsp"/>
					</alepo-core:div>
			</liferay-ui:section>
			<liferay-ui:section>
					<alepo-core:div class="container-fluid px-4">
						<% request.setAttribute("recId", request.getParameter("recId")); %>
						<jsp:include page="/usergroup/includes/usergroup_members.jsp"/>
					</alepo-core:div>
			</liferay-ui:section>
		</liferay-ui:tabs>
	</alepo-core:div>
</alepo-core:div>	