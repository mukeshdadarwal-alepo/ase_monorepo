



















<%@ include file="../init.jsp" %>
<%
	boolean isGlobalSearchEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.globalsearch.enabled"), false);
%>

<style>
	select {
		min-width: 80px;
		max-width: 115px;
	}
	</style>

<script type="text/javascript">
jQuery(document).ready(function() 
{
	<%if(!isGlobalSearchEnabled){ %>
		jQuery('#advancedSearchOptions').css('display', '');
	<%}%>


	var queryParams = getQueryParameters();
	// Iterate over the query parameters and populate form fields
	for (var key in queryParams) {
	  if (queryParams.hasOwnProperty(key)) {
	    var value = queryParams[key];
	    $('[searchCondition="' + key + '"]').val(value);
	  }
	}
});

</script>

<form id="oTableCustomerDetails-search">
<div class="accordion" id="alepo-search-accordion-oTableCustomerDetails-Acc-searchtab">
	<div class="card">
		<div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse" data-target="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
			<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
			<liferay-ui:message key="CUSTOMER_DETAILS_SEARCH"/>
			</a>
		</div>
		<div id="collapse-oTableCustomerDetails-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-oTableCustomerDetails-Acc-searchtab" style="">
			<div class="card-body">
				<alepo-core:div class="taglib-search-iterator">
					<jsp:include page="advanceSearch.jsp"></jsp:include>					
				</alepo-core:div>
				<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
					<input id="search-button" class="search-button" TYPE="submit"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableCustomerDetails.draw(true); toggleSearch('#oTableCustomerDetails-search','#oTableCustomerDetails-list'); return false;"/>
					<input class="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('oTableCustomerDetails-search');oTableCustomerDetails.draw(true);"/>
				</alepo-core:div>
				</div>
			</div>	
		</div>
	</div>
</form>