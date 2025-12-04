<%@ include file="../init.jsp"%>

<%
	Map<String, String> priorityMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTpriority");
	Map<String, String> severityMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTSeverity");
	Map<String, String> statusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTStatus");
	Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTType");
	
	boolean fromUser360 = ParamUtil.getBoolean(request, "isFromCust360");
%>

<script type="text/javascript">
$(document).ready(function () {
    $("#showMoreSearchOptions").click(function () {
        $("#showMoreSearchOptions").fadeOut(function () {
            $("#showMoreSearchOptions").text(($("#showMoreSearchOptions").text() == 'Hide Advanced Options') ? 'Show Advanced Options' : 'Hide Advanced Options').fadeIn();
        })
    })
    
    setDefaultSearchDate('oTroubleTicket-search', 'LASTMODIFYFromCheck', 'LASTMODIFYToCheck', 1);
});

function showMoreSearchOptions(obj) {
    var content = document.getElementById("showAdvancedSearch");  
    if (content.style.display == "none") {
        content.style.display = "";
    } else {
        content.style.display = "none";
    }
}

function overrideReset(datatableName, formId){
	resetForm(formId);
	<%if(fromUser360){%>
		$("[name='table.RAISEDFOR']").val("<%=request.getParameter("userId")%>");
		$("[name='table.CUSTOMERS.USERID']").val("<%=request.getParameter("userId")%>"); 
	<%}%>
	call_ajax_search(datatableName);
}
</script>
<style>
   .rounded-input{
      border-radius: 8px;
   }
</style>

<div class="accordion" id="alepo-search-accordion-oTroubleTicket-Acc-searchtab">
   <div class="card">
      <div class="alepo-list-search alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse" data-target="#collapse-oTroubleTicket-Acc-searchtab" aria-expanded="false">
         <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-oTroubleTicket-Acc-searchtab" aria-expanded="false">Search</a>
      </div>
      <div id="collapse-oTroubleTicket-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-oTroubleTicket-Acc-searchtab" style="">
         <div class="card-body">
            <form id="oTroubleTicket-search" class="searchForm" novalidate="novalidate" autocomplete="off">
               <div class="form-group">
                  <div class="row px-4">
                     <div class="col-md-4">
                        <label><liferay-ui:message key="TROUBLETICKETS_TROUBLETICKETINDEX" /></label>
                        <br>
                        <input class="search form-control rounded-input" type="text" size="39" name="table.TROUBLETICKETS.TROUBLETICKETINDEX" searchcondition="TROUBLETICKETS_TROUBLETICKETINDEX">
                     </div>
                     <div class="col-md-4">
                        <label><liferay-ui:message key="STATUS_CONFIGKEY" /></label>
                        <br>
                        <select class="search-condition-select form-control" id="status" style="display: none;">
                        	<option value="eq">Is</option>
                        	<option value="ne">Not Equals</option>
                        </select> 
                        <select class="search form-control" name="table.STATUS.CONFIGKEY" searchcondition="status">
                              <option value="">All</option>
                              <%for (String statusKey : statusMap.keySet()) {%>
						 	  <option value="<%=statusKey%>"><%=statusMap.get(statusKey) %></option>
						 	  <%}%>
                        </select>
                     </div>
                     <div class="col-md-4">
                        <label><liferay-ui:message key="PRIORITY_CONFIGKEY" /></label>
                        <br>
                        <select class="search form-control" name="table.PRIORITY.CONFIGKEY" searchcondition="PRIORITY_CONFIGKEY">
                           <option value="">All</option>
                           <%for (String priorityKey : priorityMap.keySet()) {%>
						 	  <option value="<%=priorityKey%>"><%=priorityMap.get(priorityKey) %></option>
						   <%}%>
                        </select>
                     </div>
                     <div class="col-md-4 pt-3">
                        <label><liferay-ui:message key="SEVERITY_CONFIGVALUE" /></label>
                        <br>
                        <select class="search form-control" name="table.SEVERITY.CONFIGVALUE" searchcondition="SEVERITY_CONFIGVALUE">
                           <option value="">All</option>
                           <%for (String severityKey : severityMap.keySet()) {%>
						 	  <option value="<%=severityKey%>"><%=severityMap.get(severityKey) %></option>
						   <%}%>
                        </select>
                     </div>
                     <div class="col-md-4 pt-3">
                        <label><liferay-ui:message key="TROUBLETICKETS_CREATEDATE_FROM" /></label>
                        <br>
                        <div class="form-group search-date-group input-group">
                           <select id="CREATEDATEFromCheck" style="display: none;" class="form-control">
                              <option value="ge">Greater Than Equals</option>
                           </select>
                           <input type="text" class="fromDate search sqlDate inp-bdr-rad" readonly="" name="table.TROUBLETICKETS.CREATEDATE" searchcondition="CREATEDATEFromCheck" size="11">
                        </div>
                     </div>
                     <div class="col-md-4 pt-3">
                        <label><liferay-ui:message key="TROUBLETICKETS_CREATEDATE_TO" /></label>
                        <br>
                        <div class="form-group search-date-group input-group">
                           <select id="CREATEDATEToCheck" style="display: none;" class="form-control">
                              <option value="le">Less Than Equals</option>
                           </select>
                           <input type="text" class="toDate search sqlDate inp-bdr-rad" readonly="" name="table.TROUBLETICKETS.CREATEDATE" searchcondition="CREATEDATEToCheck" size="11">
                        </div>
                     </div>
                     <div class="col-md-4">
                        <select id="TICKETDUEDATEToCheck" style="display:none;" class="form-control">
                           <option value="le">Less than</option>
                        </select>
                        <input type="text" class="toDate search sqlDate inp-bdr-rad" readonly="" name="table.TROUBLETICKETS.TICKETDUEDATE" searchcondition="TICKETDUEDATEToCheck" size="20" style="display:none;">
                     </div>
                     <div class="col-md-12 pt-3 pb-2">
                        <a id="showMoreSearchOptions" onclick="showMoreSearchOptions(this);">
                           <liferay-ui:message key="SHOW_ADVANCED_OPTIONS"/>
                        </a>
                     </div>
                  </div>
                  <div class="row px-4 mb-3" id="showAdvancedSearch" style="display: none;">
                     <div class="col-md-4">
                        <label><liferay-ui:message key="RAISEDFOR" /></label>
                        <br>
                        <div class="search-input-container w-100">
                        <input name="table.RAISEDFOR" type="text" readonly="true" class="form-control rounded-input">
                        <input type="text" class="search form-control" name="table.CUSTOMERS.USERID" searchcondition="userId" style="display:none">
                        <input type="text" class="search form-control" name="table.AFFILIATES.AFFILIATENAME" searchcondition="affiliateName" style="display:none">
                        <portlet:renderURL var="raisedforUrl" windowState="pop_up">
				 			<portlet:param name="mvcPath" value="/troubleticket/raisedfor_popup.jsp" />
				 			<portlet:param name="CMD" value="raisedfor" />
				 			<portlet:param name="openfrom" value= "searchFilter" />
						</portlet:renderURL>
                        <button id="customer-assign-search" type="button" class="demo search-icon-button" onclick="modalPopup('<liferay-ui:message key="SELECT_RAISED_FOR"/>', '${raisedforUrl}','800','800','raisedPopup');">
							<i class="fa-solid fa-magnifying-glass gray-icon"></i>
						</button>
					   </div>
                     </div>
                     <div class="col-md-4">
                        <label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /></label>
                        <br> 
                        <div class="form-group search-field-group input-group ">
                           <div class="input-group-prepend">
                              <select class="search-condition-select form-control" id="category">
                                 <option value="eq">Is</option>
                                 <option value="sw">StartsWith</option>
                                 <option value="ew">EndsWith</option>
                                 <option value="like">Contains</option>
                                 <option value="ne">Not Equals</option>
                              </select>
                           </div>
                           <input class="search form-control" type="text" size="25" name="table.CATEGORY.TTCATEGORYNAME" searchcondition="category">
                        </div>
                     </div>
                     <div class="col-md-4">
                        <label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /></label>
                        <br> 
                        <div class="form-group search-field-group input-group ">
                           <div class="input-group-prepend">
                              <select class="search-condition-select form-control" id="SUBCATEGORY_TTSUBCATEGORYNAME">
                                 <option value="eq">Is</option>
                                 <option value="sw">StartsWith</option>
                                 <option value="ew">EndsWith</option>
                                 <option value="like">Contains</option>
                                 <option value="ne">Not Equals</option>
                              </select>
                           </div>
                           <input class="search form-control" type="text" size="25" name="table.SUBCATEGORY.TTSUBCATEGORYNAME" searchcondition="SUBCATEGORY_TTSUBCATEGORYNAME">
                        </div>
                     </div>
                     <div class="col-md-4">
                        <label><liferay-ui:message key="TROUBLETICKETS_CREATEDBY" /></label>
                        <br> 
                        <div class="form-group search-field-group input-group ">
                           <div class="input-group-prepend">
                              <select class="search-condition-select form-control" id="TROUBLETICKETS_CREATEDBY">
                                 <option value="eq">Is</option>
                                 <option value="sw">StartsWith</option>
                                 <option value="ew">EndsWith</option>
                                 <option value="like">Contains</option>
                                 <option value="ne">Not Equals</option>
                              </select>
                           </div>
                           <input class="search form-control" type="text" size="25" name="table.TROUBLETICKETS.CREATEDBY" searchcondition="TROUBLETICKETS_CREATEDBY">
                        </div>
                     </div>
                     <div class="col-md-4 ">
                         <label><liferay-ui:message key="TROUBLETICKETS_LASTMODIFY_FROM" /></label>
                         <br>
                         <div class="form-group search-date-group input-group">
                            <select id="LASTMODIFYFromCheck" style="display: none;" class="form-control">
                               <option value="ge">Greater Than Equals</option>
                            </select>
                            <input type="text" class="fromDate search sqlDate inp-bdr-rad" readonly="" name="table.TROUBLETICKETS.LASTMODIFY" searchcondition="LASTMODIFYFromCheck" size="11">
                         </div>
                      </div>
                      <div class="col-md-4">
                         <label><liferay-ui:message key="TROUBLETICKETS_LASTMODIFY_TO" /></label>
                         <br>
                         <div class="form-group search-date-group input-group">
                            <select id="LASTMODIFYToCheck" style="display: none;" class="form-control">
                               <option value="le">Less Than Equals</option>
                            </select>
                            <input type="text" class="toDate search sqlDate inp-bdr-rad" readonly="" name="table.TROUBLETICKETS.LASTMODIFY" searchcondition="LASTMODIFYToCheck" size="11">
                         </div>
                      </div>
                     <div class="col-md-4">
                        <label><liferay-ui:message key="DEPARTMENT_NAME" /></label>
                        <br> 
                        <div class="form-group search-field-group input-group ">
                           <div class="input-group-prepend">
                              <select class="search-condition-select form-control" id="department">
                                 <option value="eq">Is</option>
                                 <option value="sw">StartsWith</option>
                                 <option value="ew">EndsWith</option>
                                 <option value="like">Contains</option>
                                 <option value="ne">Not Equals</option>
                              </select>
                           </div>
                           <input class="search form-control" type="text" size="25" name="table.DEPARTMENT.NAME" searchcondition="department">
                        </div>
                     </div>
                     <div class="col-md-4">
                        <label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /></label>
                        <br>
                        <div class="search-input-container w-100">
                        <input class="search form-control rounded-input" name="table.ASSIGNEDUSER.SCREENNAME" searchcondition="assigneduser" type="text" readonly="true">
                        <portlet:renderURL	var="systemUserUrl" windowState="pop_up">
				 			<portlet:param name="mvcPath" value="/troubleticket/systemusers_popup.jsp" />
				 			<portlet:param name="CMD" value="systemusers" />
							<portlet:param name="openfrom" value= "searchFilter" />
						</portlet:renderURL>
                        <button id="systemuser-assign-search" type="button" class="search-icon-button" onclick="modalPopup('<liferay-ui:message key="SELECT_ASSIGNTO"/>', '${systemUserUrl}','800','800','systemUserPopup');">
							<i class="fa-solid fa-magnifying-glass gray-icon"></i>
						</button>
						</div>
                     </div>
                     <div class="col-md-4 pb-4">
                        <label><liferay-ui:message key="ASSGINEDAFFILIATES_AFFILIATENAME" /></label>
                        <br>
                        <div class="search-input-container w-100">
                        <input class="search form-control rounded-input" name="table.ASSGINEDAFFILIATES.AFFILIATENAME" type="text" readonly="true" searchcondition="assignedaffiliateindex">
                        <portlet:renderURL	var="affiliateUrl" windowState="pop_up">
				 			<portlet:param name="mvcPath" value="/troubleticket/affiliates_popup.jsp" />
				 			<portlet:param name="CMD" value="affiliates" />
							<portlet:param name="openfrom" value= "searchFilter" />
						</portlet:renderURL>
                        <button id="affiliate-assign-search" type="button" class="demo search-icon-button" onclick="modalPopup('<liferay-ui:message key="SELECT_ASSIGNTO"/>', '${affiliateUrl}','800','800','affiliatePopup');">
							<i class="fa-solid fa-magnifying-glass gray-icon"></i>
						</button>
						</div>
                     </div>
                     <div class="col-md-4">
                        <label><liferay-ui:message key="TROUBLETICKETS_TROUBLETICKETTYPE" /></label>
                        <br>
                        <select class="search form-control" name="table.TROUBLETICKETS.TROUBLETICKETTYPE" searchcondition="TROUBLETICKETS_TROUBLETICKETTYPE">
                           <option value="">All</option>
                           <%for (String ticketTypeKey : ticketTypeMap.keySet()) {%>
						 	  <option value="<%=ticketTypeKey%>"><%=ticketTypeMap.get(ticketTypeKey) %></option>
						   <%}%>
                        </select>
                     </div>
                     <div class="col-md-4 pb-4">
                        <label><liferay-ui:message key="TROUBLETICKETS_hierarchyType" /></label>
                        <br>
                        <select class="search form-control" name="table.TROUBLETICKETS.hierarchyType" searchcondition="hierarchyType">
                           <option value="">All</option>
                           <option value="0">Individual Tickets</option>
                           <option value="1">Master Tickets</option>
                           <option value="2">Child Tickets</option>
                        </select>
                     </div>
                  </div>
                  <div class="alepo-card-footer px-3 pt-3 d-flex flex-row-reverse row border-top pt-2">
                     <button id="search-button" class="search-button btn btn-primary" type="submit" onclick="oTroubleTicket.draw(true); return false;"><i class="fa-solid fa-magnifying-glass btn-icon"></i><liferay-ui:message key="SEARCH"/>
                     </button>
                     <button class="reset-button btn btn-outline-secondary" type="button" onclick="overrideReset(oTroubleTicket, 'oTroubleTicket-search');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
                     </button>
                  </div>
               </div>
            </form>
         </div>
      </div>
   </div>
</div>