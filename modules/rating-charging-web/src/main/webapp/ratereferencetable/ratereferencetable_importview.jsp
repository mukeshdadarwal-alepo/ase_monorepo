<%@ include file="../init.jsp"%>
<div class="card">
	<div class="card-body">
	<liferay-ui:tabs names="SEARCH,IMPORT" refresh="false">
		<liferay-ui:section>
			<jsp:include page="/ratereferencetable/ratereferencetable_importsearch.jsp"></jsp:include>
		</liferay-ui:section>
		<liferay-ui:section>
			<jsp:include page="/ratereferencetable/ratereferencetable_import.jsp"></jsp:include>
		</liferay-ui:section>
	</liferay-ui:tabs>
	</div>
</div>


	