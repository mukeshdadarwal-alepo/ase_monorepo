<%@ include file="../init.jsp"%>

<script src="${pageContext.request.contextPath}/js/service_helper.js?<%=new Date()%>"></script>
<script type="text/javascript">
    jQuery(document).ready(function(){
    	loadTabs("alepo-tabs");
	});
	
</script>
<style>
.nav-link{
position:unset !important;
}
</style>
<alepo-core:div  class="customtabs card">
<alepo-core:div  id="alepo-liferay-tabs">
		<liferay-ui:tabs names="GENERAL,"   refresh="false" >
			<liferay-ui:section>
				<alepo-core:div class="card-body">
					<alepo-core:div class="container-fluid px-4">
						<jsp:include page="/services/services_form.jsp"/>
					</alepo-core:div>
				</alepo-core:div>
			</liferay-ui:section>
		</liferay-ui:tabs>
	</alepo-core:div>	
</alepo-core:div>
