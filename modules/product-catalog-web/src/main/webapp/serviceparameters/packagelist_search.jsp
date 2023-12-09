

<%@ include file="../init.jsp" %>

<style type="text/css">
select {
 max-width: 100px;
}
input[type=text] {
     width: 90px;
}

</style>

<%
	Log logger = LogFactoryUtil.getLog("packagelist_search.jsp");
	String itemOffersTags = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PCTAGS", "itemOffers");
	String[] configuredTags = itemOffersTags.split(",");
%>

<script type="text/javascript">

	jQuery(document).ready(function(){
		var tagsList = document.getElementsByName("packageTagsCheck_hidden")[0];
		tagsList.value ="<%=itemOffersTags%>";
	})
    function addTags(){
      var dropdown = document.getElementById("packageTagsCheck");
      if(dropdown.value != ''){
        var hiddenInput = document.getElementById("tags");
        hiddenInput.value = dropdown.value;
      }
    }

	function resetClicked(){
		var hiddenInput = document.getElementById("tags");
      	hiddenInput.removeAttribute("value");
	}
</script>


        <form id="searchPCPackage">
	<div class="taglib-search-iterator row px-4">
		<div class="col-md-6 pb-2">
			<div class="row">
				<div>
					<label><liferay-ui:message key="Name" /></label><br/>
							<select  style="width:80px;" id="packageNameCheck">
									<option value="eq">Is</option>
							</select>
					<input class="search" type="text" size="20" name="name" searchCondition="packageNameCheck">
				</div>
			</div>
			<div class="row">
				<div>
					<label><liferay-ui:message key="ITEM_TAGS" /></label><br/>
					<select name="packageTagsCheck" id="packageTagsCheck" multiple="multiple" class="">
						<option value = "">None</option>
						<%
							for(String elem : configuredTags){
						%>
						<option value = "<%=elem%>"><%=elem%></option>
						<%
							}
						%>
					</select>
					<input class="search" type="hidden" size="20" name="tags" id="tags" searchCondition="packageTagsCheck">
				</div>
			</div>
		</div>
		<div class="col-md-6 pb-2">
			<div class="row">
				<div>
					<label><liferay-ui:message key="OFFER_CATEGORY" /></label><br/>
							<select  style="width:80px;" id="packageCategoryCheck">
									<option value="eq">Is</option>
							</select>
					<input class="search" type="text" size="20" name="category" searchCondition="packageCategoryCheck">
				</div>
			</div>
		</div>
		<div class="col-md-6 pb-2">
			<div class="row">
				<input class="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="addTags(); doSearch();"/>
				<input class="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchPCPackage');listAllPackages();resetClicked();"/>
			</div>
		</div>
	</div>
	<br/>
	<hr>
	<br/>
</form>
