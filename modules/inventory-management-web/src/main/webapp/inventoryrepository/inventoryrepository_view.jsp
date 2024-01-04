<%@ include file="../init.jsp"%>

<alepo-core:help name="inventoryRepository-guide"/>
<div id="search-list-panel">
	<fieldset style="display:none;">
		<legend>
			<liferay-ui:message key="SEARCH" />
		</legend>
		<jsp:include page="repository_search.jsp"></jsp:include>
	</fieldset>
	<fieldset>
		<legend>
			<liferay-ui:message key="INVENTORY_REPOSITORY_LIST" />
		</legend>
		<jsp:include page="repository_list.jsp"></jsp:include>
	</fieldset>
</div>
<div id="content-panel" style="display:none"></div>

