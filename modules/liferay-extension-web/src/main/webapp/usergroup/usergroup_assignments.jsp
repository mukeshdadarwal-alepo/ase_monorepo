
<liferay-ui:tabs names="USERGROUPASSIGNMEMBERS,USERGROUPMEMBERS" refresh="false">
	<liferay-ui:section>
			<jsp:include page="includes/usergroup_assignmembers.jsp" />
	</liferay-ui:section>
	
	
	<liferay-ui:section>
		<jsp:include page="includes/usergroup_members.jsp" />
	</liferay-ui:section>
	
		
</liferay-ui:tabs>	
<br />
<br />
<script>
	function onSuccessExecute(){
		oTableUserGroupAssign.fnDraw(true);
		oTableUserGroupAssigned.fnDraw(true);
	}
</script>