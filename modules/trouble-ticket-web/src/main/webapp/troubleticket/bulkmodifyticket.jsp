<%@ include file="../init.jsp" %>
<%@ include file="../js/portlet_js.jsp" %>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.Base64" %>
<%@page import="java.nio.charset.StandardCharsets" %>

<%
	boolean fromUser360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("fromUser360")),false);
	boolean fromAffiliate360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("fromAffiliate360")),false);
	long affiliateIndex = ParamUtil.getLong(request, "affiliateIndex");
	long userIndexFrom360 = ParamUtil.getLong(request, "userIndexFrom360");
	
	List<String> tickets = null;	
	StringJoiner mbrTickets = new StringJoiner(",");
	if(request.getParameter("ticketIndex") != null)
    {
    	tickets = Arrays.asList(request.getParameter("ticketIndex").split(","));
    }
	String ticketCountQuery = SqlQueriesUtil.getInstance().getQuery("troubleticket.list");
	ticketCountQuery = ticketCountQuery.replace("SELECT_CLAUSE", "count(*)");
	for(String ticket : tickets) {
		if(!"undefined".equals(ticket)) {
			String whereClause = "MASTERTICKETID = " + ticket;
			String ticketCountQueryWhere = ticketCountQuery.replace("WHERE_CLAUSE", whereClause);
			List<Object> ticketCount = (List) CustomQueryLocalServiceUtil.queryResultSet(ticketCountQueryWhere, 0, 10);
			String countString = String.valueOf(ticketCount.get(0));
			Integer tCount = Integer.valueOf(countString);
			if(tCount > 0) {
				mbrTickets.add(ticket);
			}
		}
	}
    
	String selectedTab = "EXTERNAL_NOTES";
	if(!isShowable("externalnotes")) {
		selectedTab = "INTERNAL_NOTES";
	}
	String troubleTicketCategoryApplicableFor = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "TroubleTicketCategoryApplicableFor");
	
	Map<String, String> disallowedStatusMap = ConfUtil.getInstance().getKeyValues("[TTBulkModifyDisallowedStatus]", "Message.properties");
	String disallowedStatus = disallowedStatusMap.get("TTBulkModifyDisallowedStatus");
	List<String> disallowedStatusArray = Arrays.asList(disallowedStatus.split(","));
	
	long troubleTicketPlidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket");
	actionURL.setParameter("CMD", "bulkModifyTickets");
    actionURL.setParameter("ENTITY", TroubleTickets.class.getName());
    
	PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	createURL.setWindowState(WindowState.NORMAL);
	createURL.setParameter("mvcPath", "/troubleticket/view.jsp");
	createURL.setParameter("CMD","view");
	
	PortletURL selectMasterTicketURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    selectMasterTicketURL.setParameter("mvcPath", "/troubleticket/masterTicket_popup.jsp");
    selectMasterTicketURL.setParameter("CMD", "masterTicket");
    selectMasterTicketURL.setParameter("TroubleTicketIndex", "0");
    selectMasterTicketURL.setWindowState(LiferayWindowState.POP_UP);
    
    PortletURL selectAffiliateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    selectAffiliateURL.setParameter("mvcPath", "/troubleticket/affiliates_popup.jsp");
    selectAffiliateURL.setParameter("CMD", "affiliates");
    selectAffiliateURL.setParameter("openfrom", "assginedTo");
    selectAffiliateURL.setWindowState(LiferayWindowState.POP_UP);
    
    PortletURL getApplicableForURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	getApplicableForURL.setParameter("CMD", "getApplicableForValues");
	getApplicableForURL.setParameter("ENTITY", TroubleTickets.class.getName());
	
	PortletURL confirmStatusURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    confirmStatusURL.setParameter("mvcPath", "/troubleticket/confirm_child_statusUpdate_popup.jsp");
    confirmStatusURL.setParameter("CMD", "confirmationpopup");
    confirmStatusURL.setParameter("popupMode", "true");
    confirmStatusURL.setParameter("mbrTickets", mbrTickets.toString());
    confirmStatusURL.setParameter("updateChild", "[name=_troubleticket_WAR_troubleticket_updateChild]");
    confirmStatusURL.setWindowState(LiferayWindowState.POP_UP);
    
	String pName = "customerview_WAR_subscribermanagement";
    long plidValcustomerview = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pName);
    PortletURL pUsersURL = PortletURLFactoryUtil.create(request, pName, plidValcustomerview, PortletRequest.RENDER_PHASE);
    pUsersURL.setWindowState(WindowState.NORMAL);
    pUsersURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
    pUsersURL.setParameter("CMD", "view");
    String encodedRecId = Base64.encode(String.valueOf(userIndexFrom360).getBytes(StandardCharsets.UTF_8));
    pUsersURL.setParameter("recId", encodedRecId);
    pUsersURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
   
    String apName = "affiliates_WAR_resellermanagement";
    long plidValaffilaiteView = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, apName);
    PortletURL afPUsersURL = PortletURLFactoryUtil.create(request, apName, plidValaffilaiteView, PortletRequest.RENDER_PHASE);
    afPUsersURL.setWindowState(WindowState.NORMAL);
    afPUsersURL.setParameter("mvcPath", "/affiliates/affiliates_form.jsp");
    afPUsersURL.setParameter("CMD", "form");
    afPUsersURL.setParameter("recId", String.valueOf(affiliateIndex));
%>
<script type="text/javascript">
	var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
	var JSONObject = null;
	jQuery(document).ready(function() {
		getval();
		var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val()
		$('#affiliate-assign-search').hide();
		$('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", true);
	    $('[name=<portlet:namespace/>assignedAffiliateIndex]').val("");
		$('[name=<portlet:namespace/>troubleTicketType]').change(function(){
		   var ttType =$(this).val();
		   var customer = "Customer";
		   var affiliate = "Affiliate";
		   var categoryCustomerValue = $("input[name='<portlet:namespace/>CategoryCustomerValue']").val();
		   var categoryAffiliateValue = $("input[name='<portlet:namespace/>CategoryAffiliateValue']").val();
		   if(categoryCustomerValue == customer && categoryAffiliateValue != affiliate){
				setCategory(troubleTicketPlid,ttType,null,null,customer);
		   }
		   else if(categoryCustomerValue != customer && categoryAffiliateValue == affiliate){
				setCategory(troubleTicketPlid,ttType,null,null,affiliate);
		   }
		   else if(categoryCustomerValue == customer && categoryAffiliateValue == affiliate){  
				setCategoryForBothCustomerAndAffiliate(troubleTicketPlid,ttType,null,null);
		   }
		   if(ttType=='') {
			   $('[name=<portlet:namespace/>ttCategoryIndex]').removeClass("required");
			   $('[name=<portlet:namespace/>ttSubCategoryIndex]').removeClass("required");
			   $('[name=<portlet:namespace/>userGroupIndex]').removeClass("required");
		   } else {
			   $('[name=<portlet:namespace/>ttCategoryIndex]').addClass("required");
			   $('[name=<portlet:namespace/>ttSubCategoryIndex]').addClass("required");
			   $('[name=<portlet:namespace/>userGroupIndex]').addClass("required");
		   }
		   document.getElementById("errorMsgTtCategoryIndex").innerHTML = "";
		   document.getElementById("errorMsgTtSubCategoryIndex").innerHTML = "";
		   document.getElementById("errorMsgUserGroupIndex").innerHTML = "";
		});
		$('[name=<portlet:namespace/>ttCategoryIndex]').change(function (){			
			var customer = "Customer";
			var affiliate = "Affiliate";
			if($("input[name='<portlet:namespace/>SubCategoryCustomerValue']").val() == customer && $("input[name='<portlet:namespace/>SubCategoryAffiliateValue']").val() != affiliate){
			   JSONObject = setSubcategory(troubleTicketPlid,false,null,null,customer);
		   }
		   else if($("input[name='<portlet:namespace/>SubCategoryCustomerValue']").val() != customer && $("input[name='<portlet:namespace/>SubCategoryAffiliateValue']").val() == affiliate){
			  JSONObject = setSubcategory(troubleTicketPlid,false,null,null,affiliate);
		   }
		   else if($("input[name='<portlet:namespace/>SubCategoryCustomerValue']").val() == customer && $("input[name='<portlet:namespace/>SubCategoryAffiliateValue']").val() == affiliate){
			   JSONObject=setSubcategoryForBothCustomerAndAffiliate(troubleTicketPlid,false,null,null,'<%=troubleTicketCategoryApplicableFor%>');
		   }
			document.getElementById("errorMsgTtCategoryIndex").innerHTML = "";
			document.getElementById("errorMsgTtSubCategoryIndex").innerHTML = "";
			document.getElementById("errorMsgUserGroupIndex").innerHTML = "";
		});
		$('[name=<portlet:namespace/>ttSubCategoryIndex]').change(function(){
			subcategoryOnChange(troubleTicketPlid,JSONObject,false,null);
			document.getElementById("errorMsgTtCategoryIndex").innerHTML = "";
			document.getElementById("errorMsgTtSubCategoryIndex").innerHTML = "";
			document.getElementById("errorMsgUserGroupIndex").innerHTML = "";
		});
		$('input[type=radio][name=<portlet:namespace/>assignedTo]').change(function(){
			var selectedValue =$(this).val();
			$('[name=<portlet:namespace/>ticketOwner]').empty();
			if(selectedValue=="Affiliate"){
				$('[name=<portlet:namespace/>userGroupIndex]').val(0);
				$('[name=<portlet:namespace/>userGroupIndex] option:not(:selected)').attr('disabled', true);
			    $('#affiliate-assign-search').show();
				$('[name=<portlet:namespace/>assignedAffiliateName]').addClass("required");
			    $('[name=<portlet:namespace/>userGroupIndex]').removeClass("required");
				$('[name=<portlet:namespace/>userGroupIndex]').prop("disabled", true);
				$('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", false);
			}else{
				$('[name=<portlet:namespace/>userGroupIndex] option:not(:selected)').attr('disabled', false);	
				$('[name=<portlet:namespace/>userGroupIndex]').addClass("required");
				$('[name=<portlet:namespace/>assignedAffiliateName]').removeClass("required");
				$('#affiliate-assign-search').hide();
				$('[name=<portlet:namespace/>assignedAffiliateName]').val("");
				$('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", true);
				$('[name=<portlet:namespace/>userGroupIndex]').prop("disabled", false);
				$('[name=<portlet:namespace/>assignedAffiliateIndex]').val("");
			}
		});
		$('[name=<portlet:namespace/>userGroupIndex]').change(function(){
			getMembers(troubleTicketPlid, JSONObject);
			document.getElementById("errorMsgTtCategoryIndex").innerHTML = "";
			document.getElementById("errorMsgTtSubCategoryIndex").innerHTML = "";
			document.getElementById("errorMsgUserGroupIndex").innerHTML = "";
		});
		$('[name=<portlet:namespace/>status]').change(function(){
			viewConfirmationPopup();
		});
		$('#selectInternal').change(function(){
			var currentText = "";
			if ($('#appendInternal').is(':checked')){
				currentText = $('[name=<portlet:namespace/>internalComments]').val() + " ";
			}
			currentText = currentText + " " + JSONObject['reply'][$('#selectInternal').val()].ReplyText;
			$('[name=<portlet:namespace/>internalComments]').val(currentText );
			$('#selectInternal').val("");
		});
		$('#selectExternal').change(function(){
			var currentText = "";
			if ($('#appendExternal').is(':checked')){
				currentText = $('[name=<portlet:namespace/>externalComments]').val() + " ";
			}
			currentText = currentText + JSONObject['reply'][$('#selectExternal').val()].ReplyText;
			$('[name=<portlet:namespace/>externalComments]').val(currentText);
			$('#selectExternal').val("");
		});
		$('#makeIndividualTicket').click(function() {
	        if ($(this).is(':checked')) {
	            //disable the submit button.
	            $('#search-masterTicket').prop("disabled", true);
	            document.getElementById("masterTid").value = "0";
	        } else {
	            //If it is not checked, Enable the button.
	            $('#search-masterTicket').prop("disabled", false);
	            document.getElementById("masterTid").value = "";

	        }
	    });
		makeAjaxSubmit('alepo-troubleticket-fm', false, true);
	});
	
	function getval(){
        var url = "<%=getApplicableForURL%>";
				$.ajax({
				type: "POST",
				url: url,
				dataType: 'json',
				data: {'ticketIds':'<%=request.getParameter("ticketIndex")%>'},
				success: function(data)
				{
					var raisedForValue = data.additional.raisedFor;
					var customer = "Customer";
					var affiliate = "Affiliate";
					if(raisedForValue == '<%=troubleTicketCategoryApplicableFor%>'){
						$("input[name='<portlet:namespace/>CategoryCustomerValue']").val(customer);
						$("input[name='<portlet:namespace/>CategoryAffiliateValue']").val(affiliate);
						$("input[name='<portlet:namespace/>SubCategoryCustomerValue']").val(customer);
						$("input[name='<portlet:namespace/>SubCategoryAffiliateValue']").val(affiliate);
					}
					else if(raisedForValue == customer){
						$("input[name='<portlet:namespace/>CategoryCustomerValue']").val(raisedForValue);
						$("input[name='<portlet:namespace/>SubCategoryCustomerValue']").val(raisedForValue);
					}else if(raisedForValue == affiliate){
						$("input[name='<portlet:namespace/>CategoryAffiliateValue']").val(raisedForValue);
						$("input[name='<portlet:namespace/>SubCategoryAffiliateValue']").val(raisedForValue);
					}
				},
				error: function(data)
				{
					console.log('error:',data);
				}
			});	
	}
	function setAssignedAffiliate(affiliateIndex, affiliateName){
		$('[name=<portlet:namespace/>assignedAffiliateIndex]').val(affiliateIndex);
		$('[name=<portlet:namespace/>assignedAffiliateName]').val(affiliateName);
		getMembers(troubleTicketPlid, JSONObject);
	}
	function redirectToPage() {
		var url = "";
	    if (<%=fromUser360%>) {
	       url = '<%=pUsersURL%>';
	    } else if (<%=fromAffiliate360%>) {
	       url = '<%=afPUsersURL%>';
	    } else {
	       url = '<%=createURL%>';
	    }
	    return location.href = url;
	}
	function viewConfirmationPopup(){
		var curStatus = $('[name=<portlet:namespace/>status]').val();
		var url = "<%=confirmStatusURL%>";
		<%if(!StringUtils.isEmpty(mbrTickets.toString())) {%>
			if(curStatus != '') {
				modalPopup('<liferay-ui:message key="UPDATE_TICKET_STATUS" />',url, '500', '250');
			}
		<%}%>
	}
	function validateOnSubmit() {
		var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val();
		if(ttType=='') {
		} else {
			var category = $('[name=<portlet:namespace/>ttCategoryIndex]').val();
			var subCategory = $('[name=<portlet:namespace/>ttSubCategoryIndex]').val();
			var group = $('[name=<portlet:namespace/>userGroupIndex]').val();
			if(category==null || category == '') {
				document.getElementById("errorMsgTtCategoryIndex").innerHTML = "<p style='color: red; font-size: 0.500em;'>Please select Category, since you have selected Ticket Type</p>";
				$('[name=<portlet:namespace/>ttCategoryIndex]').focus();
				return false;
			}
			if(subCategory==null || subCategory == '') {
				document.getElementById("errorMsgTtSubCategoryIndex").innerHTML = "<p style='color: red; font-size: 0.500em;'>Please select SubCategory, since you have selected Ticket Type</p>";
				$('[name=<portlet:namespace/>ttSubCategoryIndex]').focus();
				return false;
			}
			var rb = $('[name=<portlet:namespace/>assignedTo]:checked').val();
			if(rb == 'Department') {
				if(group==null || group == '') {
					document.getElementById("errorMsgUserGroupIndex").innerHTML = "<p style='color: red; font-size: 0.500em;'>Please select Department, since you have selected Ticket Type</p>";
					$('[name=<portlet:namespace/>userGroupIndex]').focus();
					return false;
				}
			} else if(rb == 'Affiliate') {
				var affName = $('<portlet:namespace/>assignedAffiliateName').val();
				if(affName === undefined) {
					//document.getElementById("errorMsgAssignedAffiliateName").innerHTML = "<p style='color: red; font-size: 0.500em;'>Please select Affiliate, since you have selected Ticket for Affiliate</p>";
					//$('[name=<portlet:namespace/>assignedAffiliateName]').focus();
					//return false;
				}
			}
		}
		var updateChild = $('[name=<portlet:namespace/>updateChild]').val();
		if(updateChild == "true") {
			$('[name=<portlet:namespace/>updateChildrenStatus]').val("1");
			$('[name=<portlet:namespace/>mbrTickets]').val("<%=mbrTickets%>");
		} else if(updateChild == "false") {
			$('[name=<portlet:namespace/>updateChildrenStatus]').val("0");
		} else if (updateChild == "0") {
			$('[name=<portlet:namespace/>status]').val(''); 
		}

		// removing disabled attribute from following fields to pass them as parameters in action request
		$('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", false);
		$('[name=<portlet:namespace/>userGroupIndex]').prop("disabled", false);
	}
	function onSuccessExecute(data) {
		redirectToPage();
 	}
</script>

<div class="card">
   <form id="alepo-troubleticket-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST"  class="crudform">
      <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="BULK_MODIFY"/></h4>
      <input id="ticketIds" type="hidden" name="<portlet:namespace/>ticketIds" readonly="readonly"
		value="<%=tickets%>" class="<%=getRequiredClass("ticketIds")%>" <%=getDisabled("ticketIds")%>>
	  <input type="hidden" name="<portlet:namespace/>updateChildrenStatus" value="0" />
	  <input type="hidden" name="<portlet:namespace/>mbrTickets" />
	  <input type="hidden" name="<portlet:namespace/>updateChild" />
	  <input type="hidden" name="<portlet:namespace/>CategoryCustomerValue" />
	  <input type="hidden" name="<portlet:namespace/>CategoryAffiliateValue" />
	  <input type="hidden" name="<portlet:namespace/>SubCategoryCustomerValue" />
	  <input type="hidden" name="<portlet:namespace/>SubCategoryAffiliateValue" />
      <div class="alepo-card-body border-bottom card-border-color">
         <div class="row px-4">
         	<div class="col-md-12 pb-2" >
            	<div class="row lockAlertBox">
               		<h5>For the selected tickets, fields that are not modified will remain unchanged.</h5>
            	</div>
         	</div>
         	<div class="col-md-12">
         		<div class="row">
            		<hr class="line-seperator"><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="TICKET_ACTION" /></label></a>
            	</div>
         	</div>
            <div <%=getDisplay("ticketType")%> class="col-md-6 pb-2">
               <div class="row">
               		<label><liferay-ui:message key="TROUBLE_TICKET_TYPE" /><%=getRequiredFont("ticketType")%></label>
               </div>
               <div class="row">
               		<select name="<portlet:namespace/>troubleTicketType" <%=getDisabled("ticketType")%> >
						<option value=''>-- Ticket Type Unchanged --</option>
						<%
						Map<String, String> ttTypeMap = ConfUtil.getInstance().getKeyValues("[TTType]", "Message.properties");
						Set<Map.Entry<String, String>> ttTypeValues = ttTypeMap.entrySet();
						Iterator<Map.Entry<String, String>> ttTypeIterator = ttTypeValues.iterator();
						while (ttTypeIterator.hasNext()) {
							Map.Entry<String, String> ttTypeEntry = ttTypeIterator.next();
						%>
						<option value="<%=ttTypeEntry.getKey()%>"><%=ttTypeEntry.getValue()%></option>
						<%
						}
						%>
					</select>
               	</div>
            </div>
           	<div <%=getDisplay("masterTicketId")%> class="col-md-6 pb-2">
           		<div class="row">
           			<label><liferay-ui:message key="MASTER_TICKET_ID" /><%=getRequiredFont("masterTicketId")%></label>
           		</div>
           		<div class="row">
           		   <div class="search-input-container">
           			<input id="masterTid" type="text" name="<portlet:namespace/>masterTicketId" readonly="readonly"
					value="" class="<%=getRequiredClass("masterTicketId")%>" <%=getDisabled("masterTicketId")%>>
                    <button id="search-masterTicket" type="button" onClick="modalPopup('<liferay-ui:message key="OPEN_TICKETS" />','<%=selectMasterTicketURL%>','1200','800','masterTidPopup');" class="search-icon-button">
						<i class="fa-solid fa-magnifying-glass gray-icon"></i>
		   			</button>
		   		  </div>
           		</div>
           	</div>
           	<div <%=getDisplay("ttCategoryIndex")%> class="col-md-6 pb-2">
           		<div class="row">
           			<label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /><font style="color:red">*</font></label>
           		</div>
           		<div class="row">
           			<select name="<portlet:namespace/>ttCategoryIndex"<%=getDisabled("ttCategoryIndex")%>></select>
           			<legend id="errorMsgTtCategoryIndex"></legend>
           		</div>
           	</div>
           	<div class="col-md-6 pt-4">
           		<div class="row">
           			<input type="checkbox" id="makeIndividualTicket" name="<portlet:namespace/>convertToInd">
           			<label><alepo-core:message key="INDIVIDUAL_TICKET" /></label>
           		</div>
            </div>
           	<div <%=getDisplay("ttSubCategoryIndex")%> class="col-md-6 pb-2">
           		<div class="row">
           			<label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /></label>
           		</div>
           		<div class="row">
           			<select name="<portlet:namespace/>ttSubCategoryIndex" <%=getDisabled("ttSubCategoryIndex")%> >
						<option value=''>-- Suggested Subcategories --</option>
					</select>
					<legend id="errorMsgTtSubCategoryIndex"></legend>
           		</div>
           	</div>
           	<div <%=getDisplay("priority")%> class="col-md-6 pb-2">
           		<div class="row">
              		<label><liferay-ui:message key="PRIORITY_CONFIGVALUE" /><%=getRequiredFont("priority")%></label>	
              	</div>
              	<div class="row">
              		<select id="priority" name="<portlet:namespace/>priority" class="<%=getRequiredClass("priority")%>" <%=getDisabled("priority")%>>
						<option value=''>-- Priority Unchanged --</option>
						<%
						Map<String, String> priorityMap = ConfUtil.getInstance().getKeyValues("[TTpriority]", "Message.properties");
						Set<Map.Entry<String, String>> priorityValues = priorityMap.entrySet();
						Iterator<Map.Entry<String, String>> priorityIterator = priorityValues.iterator();
						while (priorityIterator.hasNext())
						{
							Map.Entry<String, String> priorityEntry = priorityIterator.next();
							%>
							<option value="<%=priorityEntry.getKey()%>">
								<%=priorityEntry.getValue()%>
							</option>
							<%
						}
						%>			
					</select>
              	</div>
           	</div>
           	<div <%=getDisplay("severity")%> class="col-md-6 pb-2">
           		<div class="row">
           			<label><liferay-ui:message key="SEVERITY_CONFIGVALUE" /><%=getRequiredFont("severity")%></label>
           		</div>
           		<div class="row">
           			<select name="<portlet:namespace/>severity" class="<%=getRequiredClass("severity")%>" <%=getDisabled("severity")%>>
						<option value=''>-- Severity Unchanged --</option>
						<%
						Map<String, String> severityMap = ConfUtil.getInstance().getKeyValues("[TTSeverity]", "Message.properties");
						Set<Map.Entry<String, String>> severityValues = severityMap.entrySet();
						Iterator<Map.Entry<String, String>> severityIterator = severityValues.iterator();
						while (severityIterator.hasNext())
						{
							Map.Entry<String, String> severityEntry = severityIterator.next();
						%>
							<option value="<%=severityEntry.getKey()%>"><%=severityEntry.getValue()%></option>
						<%}%>
					</select>
           		</div>
           	</div>
           	<div class="col-md-6 pt-4">
           		<div class="row">
           			<label class="mr-3"><liferay-ui:message key="TICKET_BELONG_TO"/></label>
           			<input <%=getDisplay("department")%> type="radio" class="mr-1" name="<portlet:namespace/>assignedTo" checked="true" value="Department">
           			<div <%=getDisplay("department")%> class="mr-3"><liferay-ui:message key="Department"/></div>
           			<input <%=getDisplay("affiliates")%> type="radio" class="mr-1" name="<portlet:namespace/>assignedTo" value="Affiliate">
           			<div <%=getDisplay("affiliates")%> class="mr-3"><liferay-ui:message key="Affiliate"/></div>
           		</div>
           	</div>
           	<div <%=getDisplay("department")%> class="col-md-6 pb-2">
           		<div class="row">
           			<label><liferay-ui:message key="DEPARTMENT_NAME" /></label>
           		</div>
           		<div class="row">
           			<select name="<portlet:namespace/>userGroupIndex" class="" <%=getDisabled("userGroupIndex")%>></select>
           			<legend id="errorMsgUserGroupIndex"></legend>
           		</div>
           	</div>
           	<div <%=getDisplay("affiliates")%> class="col-md-6 pb-2">
           		<div class="row">
           			<label><liferay-ui:message key="AFFILIATE" /><%=getRequiredFont("affiliates")%></label>
           		</div>
           		<div class="row">
           		  <div class="search-input-container">
           			<input name="<portlet:namespace/>assignedAffiliateName"  readonly type="text" class="" value="">
           			<button id="affiliate-assign-search" type="button" <%=getDisabled("affiliates")%> 
           				onClick="modalPopup('<liferay-ui:message key="SELECT_AFFILIATE" />','<%=selectAffiliateURL%>','800','800','affiliatePopup');" 
           				class="search-icon-button">
						<i class="fa-solid fa-magnifying-glass demo gray-icon"></i>
					</button>
           			<input type="hidden" name="<portlet:namespace/>assignedAffiliateIndex" value="">
           			<legend id="errorMsgAssignedAffiliateName"></legend>
           		</div>
           		</div>
           	</div>
           	<div <%=getDisplay("ticketOwner")%> class="col-md-6 pb-2">
           		<div class="row">
           			<label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /><%=getRequiredFont("ticketOwner")%></label>
           		</div>
           		<div class="row">
           			<select name="<portlet:namespace/>ticketOwner" class="<%=getRequiredClass("ticketOwner")%>" >
						<option value=''>-- Owner Unchanged --</option>
					</select>
           		</div>
           	</div>
            <div <%=getDisplay("status")%> class="col-md-6 pb-2">
           		<div class="row">
           			<label><liferay-ui:message key="STATUS_CONFIGVALUE" /><%=getRequiredFont("status")%></label>
           		</div>
           		<div class="row">
           			<select name="<portlet:namespace/>status">
						<option value=''>-- Status Unchanged --</option>
						<%
						Map<String, String> statusMap = ConfUtil.getInstance().getKeyValues("[TTStatus]", "Message.properties");
						Set<Map.Entry<String, String>> statusValues = statusMap.entrySet();
						Iterator<Map.Entry<String, String>> statusIterator = statusValues.iterator();
						while (statusIterator.hasNext())
						{
							Map.Entry<String, String> statusEntry = statusIterator.next();
							if(!disallowedStatusArray.contains(statusEntry.getKey())) {
						%>
							<option value="<%=statusEntry.getKey()%>"><%=statusEntry.getValue()%></option>
						<%}
						}%>
					</select>
           		</div>
            </div>
            <div class="col-md-12">
				<div class="row">
					<hr class="line-seperator"><a class="seperator"  href="javascript: return false;"><label><liferay-ui:message key="NOTES" /></label></a>
				</div>
			</div>
			<div class="col-md-12">
				<div id="alepo-liferay-tabs">
					<liferay-ui:tabs names="EXTERNAL_NOTES,INTERNAL_NOTES" value="<%=selectedTab%>" refresh="false">
					 <div id="EXTERNAL_NOTES" <%=getDisplay("externalnotes")%>>
						<liferay-ui:section>	
							<div class="row px-4">
           						<div class="col-md-6 pt-1 pl-0">
              							<div class="row">
              								<div class="col-6">
              									<select id="selectExternal"></select>
              								</div>
              								<div class="col-3 pt-2">
              									<input type="checkbox" checked="checked" id="appendExternal"><liferay-ui:message key="APPEND" />
              								</div>
              							</div>
           						</div>
           						<div class="col-md-12 pb-2">
              							<div class="row">
              								<textarea name="<portlet:namespace/>externalComments" value=""></textarea>
              							</div>
           						</div>
        						</div>
						</liferay-ui:section>
					</div>	
					<div id="INTERNAL_NOTES" <%=getDisplay("internalnotes")%>>
						<liferay-ui:section>
							<div class="row px-4">
           						<div class="col-md-6 pt-1 pl-0">
              							<div class="row">
              								<div class="col-6">
              									<select id="selectInternal"></select>
              								</div>
              								<div class="col-3 pt-2">
              									<input type="checkbox" id="appendInternal"><liferay-ui:message key="APPEND" />
              								</div>
              							</div>
           						</div>
           						<div class="col-md-12 pb-2">
              							<div class="row">
              								<textarea name="<portlet:namespace/>internalComments" value=""></textarea>
              							</div>
           						</div>
        						</div>
						</liferay-ui:section>
					  </div>		
					</liferay-ui:tabs>
				</div>
			</div>
			<div class="col-md-12">
         		<div class="row">
            		<hr class="line-seperator"><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="ADDITIONAL_DETAILS" /></label></a>
            	</div>
         	</div>
         	<div class="col-md-12">
         		<customfields:customfields entity="TroubleTickets" recordId="0" />
         	</div>
      </div>
      <div class="actions alepo-card-footer mx-2">
		<button class="save-button" type="submit" onclick="return validateOnSubmit();"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key='UPDATE' />
		</button>
		<button class="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key='RESET' />
		</button>
		<button class="cancel-button" type="button" onclick="redirectToPage();"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL' />
		</button>
      </div>
   </form>
</div>
<style>
body.moon .seperator {
    background: var(--alepo-gray-dark-icon) !important;
}
</style>