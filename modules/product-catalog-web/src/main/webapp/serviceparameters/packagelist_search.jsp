	

<%@ include file="../init.jsp" %>

<style type="text/css">
select {
 max-width: 100px;
 min-width: 90px !important;
 border-bottom-right-radius: 0px !important;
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

	function resetClicked() {
        // Clear the tags value as in your original code
        var hiddenInput = document.getElementById("tags");
        hiddenInput.removeAttribute("value");
    }

    // Modify the onclick handler in the reset button to properly handle both form and table reset
    function handleCompleteReset() {
        // First reset the form and clear tags
        resetForm('searchPCPackage');
        resetClicked();

        // Clear the current table data
        oPcPackageTable.fnClearTable(false);

        // Call listAllPackages to reload default data
        listAllPackages();
    }

</script>

<form id="searchPCPackage" class="searchForm">
   <div class="accordion" id="alepo-search-accordion-PCPackage-Acc-searchtab">
      <div class="card">
         <div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse"
            data-target="#collapse-PCPackage-Acc-searchtab" aria-expanded="false">
            <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-PCPackage-Acc-searchtab"
               aria-expanded="false">
               <liferay-ui:message key="SEARCH" />
            </a>
         </div>
         <div id="collapse-PCPackage-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-PCPackage-Acc-searchtab"
            style="">
            <div class="card-body">
               <alepo-core:div class="taglib-search-iterator">
                  <alepo-core:div class="row px-4">
                     <alepo-core:div class="col-md-4 pb-2">
                        <label>
                           <liferay-ui:message key="Name" />
                        </label>
                        <br />
                        <div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
                           <div class="input-group-prepend">
                              <select id="packageNameCheck" style="border-top-right-radius:0px">
                                 <option value="eq">Is</option>
                              </select>
                           </div>
                           <input class="search" type="text" size="20" name="name" searchCondition="packageNameCheck">
                        </div>
                     </alepo-core:div>
                     <alepo-core:div class="col-md-4 pb-2">
                        <label>
                           <liferay-ui:message key="ITEM_TAGS" />
                        </label>
                        <br />
                        <div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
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
                     </alepo-core:div>
                     <alepo-core:div class="col-md-4 pb-2">
                        <label>
                           <liferay-ui:message key="OFFER_CATEGORY" />
                        </label>
                        <br />
                        <div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
                           <div class="input-group-prepend">
                              <select id="packageCategoryCheck" style="border-top-right-radius: 0px">
                                 <option value="eq">Is</option>
                              </select>
                           </div>
                           <input class="search" type="text" size="20" name="category" searchCondition="packageCategoryCheck">
                        </div>
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
               <alepo-core:div class="alepo-card-footer">
                  <br />
                  <button class="search-button" type="button" onclick="addTags(); doSearchAndRenderList();">
                     <i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key="SEARCH_BUTTON"/>
                 </button>
                 <button class="reset-button" type="button" onclick="handleCompleteReset();">
                     <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key='RESET'/>
                 </button>
               </alepo-core:div>
            </div>
         </div>
      </div>
   </div>
</form>