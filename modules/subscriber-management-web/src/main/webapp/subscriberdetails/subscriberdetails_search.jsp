



















<%@ include file="../init.jsp" %>
<%
	/* boolean isGlobalSearchEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.globalsearch.enabled"), false); */
%>


<script type="text/javascript">
jQuery(document).ready(function() 
{
	<%-- // TODO: Review the usage of isGlobalSearchEnabled 
	// <%if(!isGlobalSearchEnabled){ %>
	// 	jQuery('#advancedSearchOptions').css('display', '');
	// <%}%> --%>


	var queryParams = getQueryParameters();
	// Iterate over the query parameters and populate form fields
	for (var key in queryParams) {
	  if (queryParams.hasOwnProperty(key)) {
	    var value = queryParams[key];
	    $('[searchCondition="' + key + '"]').val(value);
	    if (key === 'userId') {
            $('#userId').val('sw');
        }
	  }
	}
});

function clearErrorMessage()
{
	$("#oTableCustomerDetails-search").validate().resetForm();
}
</script>
<%-- TODO: Review the usage of isGlobalSearchEnabled
<table class="taglib-search-iterator">
	<%if(isGlobalSearchEnabled){ %>
	<tr id="advancedSearchOptionsLink" >
		<td colspan="3">
			<a href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', 'none');jQuery('#advancedSearchOptions').css('display', '');return false;"><liferay-ui:message key="SHOW_ADVANCED_SEARCH" /></a>
		</td>
	</tr>
	<%} %>
	
	<tr id="advancedSearchOptions" style="display: none;">
		<td colspan="3">
			<br/>
			<%if(isGlobalSearchEnabled){ %>
			<hr><a class="seperator" class="seperator" href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', '');jQuery('#advancedSearchOptions').css('display', 'none');return false;"><liferay-ui:message key="HIDE_ADVANCED_SEARCH" /></a>
			<%} %>
		</td>
	</tr>
</table> --%>			

<form id="oTableCustomerDetails-search" class="searchCustomerDetails searchForm">
<div class="accordion" id="alepo-search-accordion-oTableCustomerDetails-Acc-searchtab">
	<div class="card">
		<div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse" data-target="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
			<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
			<liferay-ui:message key="SEARCH"/>
			</a>
		</div>
		<div id="collapse-oTableCustomerDetails-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-oTableCustomerDetails-Acc-searchtab" style="">
			<div class="alepo-card-body">
				<alepo-core:div class="taglib-search-iterator">
					<jsp:include page="advanceSearch.jsp"></jsp:include>
				</alepo-core:div>
			</div>
			<alepo-core:div class="actions alepo-card-footer">
                <button type="submit" id="search-button" class="search-button list-button-search" onclick="callSearch(); toggleSearch('#oTableCustomerDetails-search','#oTableCustomerDetails-list'); return false;"><i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key="SEARCH_BUTTON"/></button>
                <button type="button" class="reset-button" onclick="resetForm('oTableCustomerDetails-search');oTableCustomerDetails.draw(true);"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/></button>
            </alepo-core:div>
		</div>

	</div>
</form>