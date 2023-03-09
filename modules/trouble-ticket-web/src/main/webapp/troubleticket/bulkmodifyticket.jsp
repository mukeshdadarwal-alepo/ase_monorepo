<%@page import="org.apache.commons.lang.StringUtils"%>
<%@ include file="../init.jsp" %>
<%@ include file="../js/portlet_js.jsp" %>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.model.User"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.model.impl.TroubleTicketsImpl"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.service.persistence.RoleUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.model.TTStandardReply"%>
<%@page import="com.alepo.product.ase.model.TroubleTicketSubcategory"%>
<%@page import="com.alepo.product.ase.model.TroubleTicketCategory"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.service.UserGroupLocalServiceUtil"%>
<%@page import="com.liferay.portal.model.UserGroup"%>
<%@page import="org.hibernate.criterion.Order"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.alepo.utils.SqlQueriesUtil"%>
<%@page import="java.util.StringJoiner"%>

<%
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
	
	String from360 = null;
    if(request.getParameter("from360") != null)
    {
    	from360= request.getParameter("from360");
    }
	String fromAffiliate360 = null;
    if(request.getParameter("fromAffiliate360") != null) {
    	fromAffiliate360= request.getParameter("fromAffiliate360");
    }
	
	Map<String, String> disallowedStatusMap = ConfUtil.getInstance().getKeyValues("[TTBulkModifyDisallowedStatus]", "Message.properties");
	String disallowedStatus = disallowedStatusMap.get("TTBulkModifyDisallowedStatus");
	List<String> disallowedStatusArray = Arrays.asList(disallowedStatus.split(","));
	
	long troubleTicketPlidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket5231");
	
	actionURL.setParameter("CMD", "bulkModifyTickets");
	actionURL.setParameter("struts_action", "/ase/troubleticket_action");
    actionURL.setParameter("ENTITY", TroubleTickets.class.getName());
	
	PortletURL lockDetailsURL = renderResponse.createActionURL();
    lockDetailsURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    lockDetailsURL.setParameter("struts_action","/ase/troubleticket_action");
 	lockDetailsURL.setParameter("CMD","getLockDetails");
	lockDetailsURL.setParameter("troubleTicketIndex",1+"");
	lockDetailsURL.setParameter("entity",TroubleTickets.class.getName());
	
	PortletURL createURL = renderResponse.createRenderURL();
	createURL.setParameter("struts_action","/ase/troubleticket_action");
	createURL.setWindowState(WindowState.NORMAL);
	createURL.setParameter("CMD","view");
	
	String selectedTab = "EXTERNAL_NOTES";
	if(!isShowable("externalnotes")) {
		selectedTab = "INTERNAL_NOTES";
	}
	
	String troubleTicketCategoryApplicableFor = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "TroubleTicketCategoryApplicableFor");
%>

<script type="text/javascript">

	var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
	var JSONObject = null;
	
	jQuery(document).ready(function() {
		
		getval();
		var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val()

		$('#affiliate-assign-search').hide();
		$('[name=<portlet:namespace/>assignedAffiliateName]').attr("readOnly",true);
		$('[name=<portlet:namespace/>assignedAffiliateIndex]').val("");
		
		<%if(fromAffiliate360!=null) {%>
	    	$("#affiliate-search").hide();
		<%}%>
		
		$('[name=<portlet:namespace/>troubleTicketType]').change(function(){
		   var ttType =$(this).val();
		   var customer = "Customer";
		   var affiliate = "Affiliate";
		   
		   if($("input[name='<portlet:namespace/>CategoryCustomerValue']").val() == customer && $("input[name='<portlet:namespace/>CategoryAffiliateValue']").val() != affiliate){
				setCategory(troubleTicketPlid,ttType,null,null,customer);
		   }
		   else if($("input[name='<portlet:namespace/>CategoryCustomerValue']").val() != customer && $("input[name='<portlet:namespace/>CategoryAffiliateValue']").val() == affiliate){
				setCategory(troubleTicketPlid,ttType,null,null,affiliate);
		   }
		   else if($("input[name='<portlet:namespace/>CategoryCustomerValue']").val() == customer && $("input[name='<portlet:namespace/>CategoryAffiliateValue']").val() == affiliate){  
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
			if(selectedValue=="Affiliate"){
				$('[name=<portlet:namespace/>userGroupIndex]').val(0);
				$('[name=<portlet:namespace/>userGroupIndex] option:not(:selected)').attr('disabled', true);
			    $('[name=<portlet:namespace/>assignedAffiliateName]').attr("readOnly",false)
			    $('#affiliate-assign-search').show();
				$('[name=<portlet:namespace/>assignedAffiliateName]').addClass("required");
			    $('[name=<portlet:namespace/>userGroupIndex]').removeClass("required");
			}else{
				$('[name=<portlet:namespace/>userGroupIndex] option:not(:selected)').attr('disabled', false);	
				$('[name=<portlet:namespace/>userGroupIndex]').addClass("required");
				$('[name=<portlet:namespace/>assignedAffiliateName]').removeClass("required");
				$('#affiliate-assign-search').hide();
				$('[name=<portlet:namespace/>assignedAffiliateName]').val("");
				$('[name=<portlet:namespace/>assignedAffiliateName]').attr("readOnly",true)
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
		
		makeAjaxSubmit('alepo-troubleticket-fm', false, true);
		
	});
	
	function getval(){
		
        var url = window.location.href;

        url = url.split('/')[0] + "//" + url.split('/')[1] + url.split('/')[2] +"/rest-services/generic/getApplicableForValues";
				$.ajax({
				type: "POST",
				url: url,
				dataType: 'json',
				data: {'ticketIds':'<%=request.getParameter("ticketIndex")%>'},
				beforeSend: function (xhr) {
					xhr.setRequestHeader ("Authorization", "Basic " + btoa("external:password"));
				},
				success: function(data)
				{
					
					var raisedForValue = data.response.raisedFor;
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
	
	function renderURLfun() {
		var url = "";
		if("<%=from360%>" == "true")
		{
			var userindex360 = $('[name=<portlet:namespace/>subscriberIndex]').val();
			var userId360= $('[name=<portlet:namespace/>customerName]').val();
			if(userindex360 != null && userId360 != null)
			{
				<% String pName = "customerview_WAR_subscribermanagement5231";
				long plidValcustomerview = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement5231");
		        PortletURL pUsersURL = new PortletURLImpl(request, pName, plidValcustomerview, PortletRequest.RENDER_PHASE);
		        pUsersURL.setWindowState(WindowState.NORMAL);
		        pUsersURL.setParameter("struts_action", "/ase/customerview_action");
		        pUsersURL.setParameter("CMD", "view");
		        String currentTime = String.valueOf(System.currentTimeMillis()); %>
		        url = '<%=pUsersURL%>' +
		            '&userIndex=' + userindex360 +
		            '&_' + '<%=pName%>' +
		            '_recId=' + userindex360 +
		            '&userId=' +userId360+
		            '&refreshTime=<%=currentTime%>';
			}	
		}
		else if("<%=fromAffiliate360%>" == "true"){
			var affiliateIndex = $('[name=<portlet:namespace/>affiliateIndex]').val();
			var affiliateName= $('[name=<portlet:namespace/>affiliateName]').val();
			if(userindex360 != null && userId360 != null)
			{
			<% String apName = "affiliates_WAR_resellermanagement5231";
			long plidValaffilaiteView = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement5231");
	        PortletURL afPUsersURL = new PortletURLImpl(request, apName, plidValaffilaiteView, PortletRequest.RENDER_PHASE);
	        afPUsersURL.setWindowState(WindowState.NORMAL);
	        afPUsersURL.setParameter("struts_action", "/ase/affiliates_view");
	        afPUsersURL.setParameter("CMD", "form");
	        
	        %>
	        url = "<%=afPUsersURL%>&recId="+affiliateIndex+"&affiliateName="+affiliateName;
	        }  
	        
		}
		else
		{
	        url = '<%=createURL%>';	
		}	
		return location.href=url
	}
	
	function viewConfirmationPopup(){
		var curStatus = $('[name=<portlet:namespace/>status]').val(); 
		
		<%if(!StringUtils.isEmpty(mbrTickets.toString())) {%>
			if(curStatus != '') {
				
				popup('Update Ticket Status','<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=troubleTicketPlidVal%>" 
						portletName="troubleticket_WAR_troubleticket5231">
						<liferay-portlet:param name="struts_action" value="/ase/troubleticket_action" />
						<liferay-portlet:param name="CMD" value="confirmationpopup" />
						<liferay-portlet:param name="popupMode" value="true"/>
						<liferay-portlet:param name="mbrTickets" value="<%=mbrTickets.toString()%>"/>
						<liferay-portlet:param name="updateChild" value="[name=_troubleticket_WAR_troubleticket5231_updateChild]"/>
						</liferay-portlet:renderURL >');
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
				console.log(JSON.stringify(affName));				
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
	}
	
	function onSuccessExecute(data) {
		renderURLfun();
 	}
</script>


<div id="troubleTicketDiv" class="ui-dialog-container">
	<div id="accordion">
		<br/>
		<legend><liferay-ui:message key="Bulk Modify" /><legend>
		<div>
			<fieldset>
				<form id="alepo-troubleticket-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST"  class="crudform">
					<div class="lockAlertBox" style="width: 100%" >
						<h5>For the selected tickets, fields that are not modified will remain unchanged.</h5>
						<br>
					</div>
					<input id="ticketIds" type="hidden" name="<portlet:namespace/>ticketIds" readonly="readonly"
											value="<%=tickets%>" class="<%=getRequiredClass("ticketIds")%>"
											<%=getDisabled("ticketIds")%>>
					<input type="hidden" name="<portlet:namespace/>updateChildrenStatus" value="0" />
					<input type="hidden" name="<portlet:namespace/>mbrTickets" />
					<input type="hidden" name="<portlet:namespace/>updateChild" />
					<input type="hidden" name="<portlet:namespace/>CategoryCustomerValue" />
					<input type="hidden" name="<portlet:namespace/>CategoryAffiliateValue" />
					<input type="hidden" name="<portlet:namespace/>SubCategoryCustomerValue" />
					<input type="hidden" name="<portlet:namespace/>SubCategoryAffiliateValue" />
					<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="TICKET_ACTION" /></label></a>
					<br/>
					<table class="taglib-search-iterator">
						<tr>
							<td valign="top">
								<table class="taglib-search-iterator">
									<tr>
										<td width="13%" <%=getDisplay("ticketType")%>>
											<label><liferay-ui:message key="TROUBLE_TICKET_TYPE" /><%=getRequiredFont("ticketType")%></label>
										</td>
										<td width="37%" <%=getDisplay("ticketType")%>>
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
										</td>
									</tr>
									<tr>
										<td width="13%" <%=getDisplay("masterTicketId")%>>
											<label><liferay-ui:message key="MASTER_TICKET_ID" /><%=getRequiredFont("masterTicketId")%></label>
										</td>
										<td width="37%" <%=getDisplay("masterTicketId")%>>
											<input id="masterTid" type="text" name="<portlet:namespace/>masterTicketId" readonly="readonly"
											value="" class="<%=getRequiredClass("masterTicketId")%>"
											<%=getDisabled("masterTicketId")%>>
											<input id="search-button" type="button" value="&nbsp;"
											onclick="modalPopup('Open Tickets','<portlet:renderURL	windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>">
											<portlet:param name="struts_action" value="/ase/troubleticket_action" />
											<portlet:param name="CMD" value="masterTicket" />
											</portlet:renderURL>');">
										</td>										
									</tr>
									<tr <%=getDisplay("ttCategoryIndex")%>>
										<td width="13%"><label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /></td>
										<td width="37%">
											<select name="<portlet:namespace/>ttCategoryIndex"<%=getDisabled("ttCategoryIndex")%> >		    
											</select>
											<legend id="errorMsgTtCategoryIndex"></legend>
										</td>
									</tr>
									<tr <%=getDisplay("ttSubCategoryIndex")%>>
										<td><label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /></label></td>
										<td>
											<select name="<portlet:namespace/>ttSubCategoryIndex" <%=getDisabled("ttSubCategoryIndex")%> >
												<option value=''>-- Suggested Subcategories --</option>
											</select>
											<legend id="errorMsgTtSubCategoryIndex"></legend>
										</td>
									</tr>
									<tr <%=getDisplay("priority")%>>
										<td><label><liferay-ui:message key="PRIORITY_CONFIGVALUE" /><%=getRequiredFont("priority")%></label></td>
										<td>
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
										</td>
									</tr>
									<tr <%=getDisplay("severity")%>>
										<td><label><liferay-ui:message key="SEVERITY_CONFIGVALUE" /><%=getRequiredFont("severity")%></label></td>
										<td>
											<select name="<portlet:namespace/>severity"
												class="<%=getRequiredClass("severity")%>"
												<%=getDisabled("severity")%>>
												<option value=''>-- Severity Unchanged --</option>
												<%
													Map<String, String> severityMap = ConfUtil.getInstance().getKeyValues("[TTSeverity]", "Message.properties");
													Set<Map.Entry<String, String>> severityValues = severityMap.entrySet();
													Iterator<Map.Entry<String, String>> severityIterator = severityValues.iterator();
													while (severityIterator.hasNext())
													{
														Map.Entry<String, String> severityEntry = severityIterator.next();
												%>
												<option value="<%=severityEntry.getKey()%>">
													<%=severityEntry.getValue()%>
												</option>
												<%
													}
												%>
											</select>
										</td>
									</tr>
								</table>
							</td>
							<td valign="top">
								<table class="taglib-search-iterator">
									<tr>
										<td></td>
										<td width="13%"><label><liferay-ui:message key="Make As Individual Ticket" /></label></td>
										<td width="37%">
											<input type="checkbox" name="<portlet:namespace/>convertToInd" style="float:left">
										</td>
									</tr>
									<tr <%=getDisplay("department")%>>
										<td width="5%">
											<input type="radio" name="<portlet:namespace/>assignedTo" checked="true" value="Department" style="float:right">
										</td>
										<td width="9%">
											<label><liferay-ui:message key="DEPARTMENT_NAME" /></label>
										</td>
										<td width="37%">
											<select name="<portlet:namespace/>userGroupIndex" class="" <%=getDisabled("userGroupIndex")%>>
											</select>
											<legend id="errorMsgUserGroupIndex"></legend>
										</td>
									</tr>
									<tr <%=getDisplay("affiliates")%>>
										<td width="5%">
											<input type="radio" name="<portlet:namespace/>assignedTo"  value="Affiliate" style="float:right">
										</td>
										<td width="9%">
											<label><liferay-ui:message key="AFFILIATE" /><%=getRequiredFont("affiliates")%></label>
										</td>
										<td width="37%">
											<input name="<portlet:namespace/>assignedAffiliateName"  type="text" class="" value="">						
											<input id="affiliate-assign-search" class="search-button demo" type="button" value="&nbsp;" <%=getDisabled("affiliates")%>
											onclick="modalPopup('Select Affiliate','<portlet:renderURL	windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>">
											<portlet:param name="struts_action" value="/ase/troubleticket_action" />
											<portlet:param name="CMD" value="affiliates" />
											<portlet:param name="openfrom" value= "assginedTo" />
											</portlet:renderURL>');">
											<input type="hidden" name="<portlet:namespace/>assignedAffiliateIndex" value="">
											<legend id="errorMsgAssignedAffiliateName"></legend>
										</td>
									</tr>
									<tr <%=getDisplay("ticketOwner")%>>
										<td></td>
										<td width="13%"><label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /><%=getRequiredFont("ticketOwner")%></label></td>
										<td width="37%">
											<select name="<portlet:namespace/>ticketOwner" class="<%=getRequiredClass("ticketOwner")%>" >
												<option value=''>-- Owner Unchanged --</option>
											</select>
										</td>
									</tr>
									<tr <%=getDisplay("status")%>>
										<td></td>
										<td><label><liferay-ui:message key="STATUS_CONFIGVALUE" /><%=getRequiredFont("status")%></label></td>
										<td>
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
															<option value="<%=statusEntry.getKey()%>">
															<%=statusEntry.getValue()%></option>
												
												<%
														}
													}
												%>
											</select>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					
					<table class="taglib-search-iterator" width="100%">
						<tr>
							<td colspan="2">
								<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="NOTES" /></label></a>
							</td>
						</tr>
						<tr>
							<td width="13%"></td>
							<td>
								<liferay-ui:tabs names="EXTERNAL_NOTES,INTERNAL_NOTES"  value="<%=selectedTab%>" refresh="<%= false %>">
								<span id="EXTERNAL_NOTES" <%=getDisplay("externalnotes")%>>
								<liferay-ui:section>
								<table class="taglib-search-iterator" width="80%">
									<tr>
										<td>
											<select id="selectExternal"></select>
											<input type="checkbox" checked="checked" id="appendExternal" style="width: 50px;"><liferay-ui:message key="APPEND" />
										</td>
									</tr>
									<tr>
										<td colspan="2">
											<textarea name="<portlet:namespace/>externalComments" value=""></textarea>
										</td>
									</tr>
								</table>
								</liferay-ui:section>
								</span>
								<span  id="INTERNAL_NOTES"	<%=getDisplay("internalnotes")%>>
								<liferay-ui:section>
								<table class="taglib-search-iterator" width="100%">
									<tr>
										<td width="13%">
											<select id="selectInternal"></select>
											<input type="checkbox" id="appendInternal" style="width: 50px;"><liferay-ui:message key="APPEND" />
										</td>
									</tr>
									<tr>
										<td colspan="2" >
											<textarea name="<portlet:namespace/>internalComments" value=""></textarea>	
										</td>
									</tr>
								</table>
								</liferay-ui:section>
								</span>
								</liferay-ui:tabs>
							</td>
						</tr>
					</table>
					
					<br/><hr>
					<a class="seperator" href="javascript: return false;">
						<label><liferay-ui:message key="ADDITIONAL_DETAILS"/></label>
					</a>
					<table class="taglib-search-iterator customfieldstable" width="100%">
						<tr><td>
							<customfields:customfields entity="TroubleTickets" recordId="" />
						</td></tr>
					</table>
					
					<br/><hr/><br/>
					<div class="actions">
						<input class="save-button" type="submit" value="<liferay-ui:message key='UPDATE' />" onclick="return validateOnSubmit();">
						<input class="reset-button" type="reset" value="<liferay-ui:message key='RESET' />">
						<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL' />" onclick="renderURLfun();">
					</div>
					
				</form>
			</fieldset>
		</div>
	</div>
</div>