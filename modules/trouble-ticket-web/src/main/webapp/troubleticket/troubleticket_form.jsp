<%@ include file="../init.jsp" %>
<%@ include file="../js/portlet_js.jsp" %>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>

<%
	long userIndex = ParamUtil.getLong(request, "userIndex");
	long affiliateIndex = ParamUtil.getInteger(request, "affiliateIndex");
	String affiliateName = ParamUtil.getString(request, "affiliateName");
	int orgStatus = -1;
	actionURL.setParameter("CMD", "addTroubleTicket");
	actionURL.setParameter("ENTITY", TroubleTickets.class.getName());
	//
	com.liferay.portal.kernel.dao.orm.Order defaultOrderCategory = OrderFactoryUtil.asc("ttCategoryIndex");
	List <Object> categoryList = TroubleTicketCategoryLocalServiceUtil.dynamicQuery(TroubleTicketCategoryLocalServiceUtil.dynamicQuery().addOrder(defaultOrderCategory));
	
	long troubleTicketPlidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket");
	
	PortletURL renderCustomerURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderCustomerURL.setParameter("mvcPath", "/troubleticket/user_popup.jsp");
	renderCustomerURL.setParameter("CMD", "user");
	renderCustomerURL.setParameter("ENABLE_MBQ_QUERY", "false");
	renderCustomerURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL renderAffiliateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderAffiliateURL.setParameter("mvcPath", "/troubleticket/affiliates_popup.jsp");
	renderAffiliateURL.setParameter("CMD", "affiliates");
	renderAffiliateURL.setWindowState(LiferayWindowState.POP_UP);
	
	String userIdFrom=request.getParameter("userID");
	String userId360 = null;
	if (userIdFrom != null && !userIdFrom.equals("")) {
	  Subscriber user360 = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIdFrom));
	  userId360 = user360.getSubscriberId();
	}
	
	PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	createURL.setParameter("mvcPath", "/troubleticket/view.jsp");
	createURL.setParameter("CMD", "view");
	createURL.setWindowState(WindowState.NORMAL);
	
	boolean fromCust360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("from360")),false);
	boolean fromAffiliate360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("fromAffiliate360")),false);
	
	String userId = "";
	
	try {
	  Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(userIndex);
	  userId = subscriber.getSubscriberId();
	  Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
	  affiliateName = affiliate.getAffiliateName();
	} catch (Exception e) {}
	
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
%>

<script type="text/javascript">
var Dept_Map = new Map();
var deptInfoTooltip = "";
var JSONObject = null;
var troubleTicketPlid = '<%=troubleTicketPlidVal%>';

jQuery(document).ready(function() {

    makeAjaxSubmit('alepo-troubleticket-fm', false, true);
    setUserDetails(troubleTicketPlid);

    var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val();
    var userId360 = "<%=userId360%>" ;
    var fromAffiliate360 = <%=fromAffiliate360%> ;
    if (userId360 == "null" && !fromAffiliate360) {
        var tRaisedFor = "Customer";
        setCategory(troubleTicketPlid, ttType, null, null, tRaisedFor);
    } 
    $('[name=<portlet:namespace/>ttCategoryIndex]').change(function() {
        JSONObject = setSubcategory(troubleTicketPlid, false, null, null, $('[name=<portlet:namespace/>raisedFor]').val());
    });
    $('[name=<portlet:namespace/>ttSubCategoryIndex]').change(function() {
        subcategoryOnChange(troubleTicketPlid, JSONObject, false, null);
    });
    $('[name=<portlet:namespace/>userGroupIndex]').change(function() {
        getMembers(troubleTicketPlid, JSONObject);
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

});

$().ready(function() {
    var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
    var userId360 = "<%=userId360%>";
    var userindex360 = "<%=userIdFrom%>";

    if (userId360 != "" && userId360 != 'null') {

        $(".demo").hide();
        $("[name=<portlet:namespace/>subscriberIndex]").val(userindex360);
    } else {
        $(".demo").show();
    }
    setUserDetails(troubleTicketPlid);
});

jQuery(document).ready(function() {
    var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
    var categoryIndex = $('[name=<portlet:namespace/>ttCategoryIndex]').val();
    var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val();
    $(".subcategoryaddtionals").hide();
    $('[name=<portlet:namespace/>raisedFor]').val("Customer");
    $(".affilaiteSelection").css("display", "none");
    $('#affiliate-assign-search').hide();
    $('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", true);
    $('[name=<portlet:namespace/>assignedAffiliateIndex]').val("");
    $('[name=<portlet:namespace/>userGroupIndex]').addClass("required"); 
    <%
    if (fromAffiliate360) {
        %>
        $(".customerSelection").css("display", "none");
        $(".affilaiteSelection").show();
        $(".raisedForSelction").css("display", "none");
        $("#affiliate-search").hide();
        $('[name=<portlet:namespace/>raisedFor]').val("Affiliate");
        $('[name=<portlet:namespace/>ttCategoryIndex]').empty();
        setCategory(troubleTicketPlid, ttType, null, null, $('[name=<portlet:namespace/>raisedFor]').val());
        setSubcategory(troubleTicketPlid, true, categoryIndex, null, $('[name=<portlet:namespace/>raisedFor]').val()); 
    <%
    } %>
    <%
    if (userId360 != null) {
        %>
        $(".raisedForSelction").css("display", "none");
        $('[name=<portlet:namespace/>raisedFor]').val("Customer");
        setCategory(troubleTicketPlid, ttType, null, null, $('[name=<portlet:namespace/>raisedFor]').val());
        setSubcategory(troubleTicketPlid, true, categoryIndex, null, $('[name=<portlet:namespace/>raisedFor]').val()); 
        <%
    } %>

    makeAjaxSubmit('alepo-troubleticket-fm', false, true);

    $('[name=<portlet:namespace/>raisedFor]').change(function() {
        var selectedValue = $(this).val();
        var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
        var categoryIndex = $('[name=<portlet:namespace/>ttCategoryIndex]').val()
        var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val();
        JSONObject = setSubcategory(troubleTicketPlid, true, categoryIndex, null, selectedValue);
        if (selectedValue == "Affiliate") {
            $("[name=<portlet:namespace/>customerName]").attr('readonly', false)
            $("[name=<portlet:namespace/>customerName]").val("");
            $("[name=<portlet:namespace/>subscriberIndex]").val("");
            $(".customerSelection").hide();
            $(".affilaiteSelection").css("display", "table-cell");
            $("[name=<portlet:namespace/>affiliateName]").attr('readonly', true);
            setCategory(troubleTicketPlid, ttType, null, null, selectedValue);


        } else if (selectedValue == "Customer") {
            $("#user-search").show();
            $("[name=<portlet:namespace/>customerName]").show();
            $("[name=<portlet:namespace/>customerName]").attr('readonly', true)
            $(".customerSelection").show();
            $("[name=<portlet:namespace/>affiliateName]").attr('readonly', false)
            $("[name=<portlet:namespace/>affiliateName]").val("");
            $("[name=<portlet:namespace/>affiliateIndex]").val("");
            $(".affilaiteSelection").css("display", "none");
            setCategory(troubleTicketPlid, ttType, null, null, selectedValue);
        }
    })

    $('input[type=radio][name=<portlet:namespace/>assignedTo]').change(function() {
        $('[name=<portlet:namespace/>ticketOwner]').empty();

        var selectedValue = $(this).val();
        if (selectedValue == "Affiliate") {
            $('[name=<portlet:namespace/>userGroupIndex]').empty();
            $('[name=<portlet:namespace/>userGroupIndex]').val(0);
            $('[name=<portlet:namespace/>userGroupIndex] option:not(:selected)').attr('disabled', true);
            $('#affiliate-assign-search').show();
            $('[name=<portlet:namespace/>assignedAffiliateName]').addClass("required");
            $('[name=<portlet:namespace/>userGroupIndex]').removeClass("required");
            $('[name=<portlet:namespace/>userGroupIndex]').prop("disabled", true);
            $('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", false);

        } else {
            JSONObject = setSubcategory(troubleTicketPlid, false, null, null, $('[name=<portlet:namespace/>raisedFor]').val());

            $('[name=<portlet:namespace/>userGroupIndex] option:not(:selected)').attr('disabled', false);
            $('[name=<portlet:namespace/>userGroupIndex]').addClass("required");
            $('[name=<portlet:namespace/>assignedAffiliateName]').removeClass("required");
            $('#affiliate-assign-search').hide();
            $('[name=<portlet:namespace/>assignedAffiliateName]').val("");
            $('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", true);
            $('[name=<portlet:namespace/>userGroupIndex]').prop("disabled", false);
            $('[name=<portlet:namespace/>assignedAffiliateIndex]').val("");
        }
    })

    $('[name=<portlet:namespace/>troubleTicketType]').change(function() {
        var ttType = $(this).val();
        $(".subcategoryaddtionals").hide();
        $("#subcateoryfields_0 tr").remove();
        $("#subcateoryfields_1 tr").remove();
        setCategory(troubleTicketPlid, ttType, null, null, $('[name=<portlet:namespace/>raisedFor]').val());
    })

    $('[name=<portlet:namespace/>status]').change(function() {});
});

function showdata() {
    $('.tooltiptextTT').remove();
    var index = $("select[name=_troubleticket_WAR_troubleticket_ttCategoryIndex]").val();
    deptInfoTooltip='null';
	if(Dept_Map.has(index))
	{
		deptInfoTooltip = Dept_Map.get(index);
	}
	$('.tooltipTT').append("<span class='tooltiptextTT'>" + deptInfoTooltip + "</span>");
}

function redirectToPage() {
    var url = "";
    if (<%=fromCust360%>) {
        var userindex360 = $('[name=<portlet:namespace/>subscriberIndex]').val();
        var userId360 = $('[name=<portlet:namespace/>customerName]').val();
        if (userindex360 != null && userId360 != null) {
            <% String pName = "customerview_WAR_subscribermanagement";
            long plidValcustomerview = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement");

            PortletURL pUsersURL = PortletURLFactoryUtil.create(request, pName, plidValcustomerview, PortletRequest.RENDER_PHASE);
            pUsersURL.setWindowState(WindowState.NORMAL);
            pUsersURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
            pUsersURL.setParameter("CMD", "view");
            String currentTime = String.valueOf(System.currentTimeMillis()); %>
            url = '<%=pUsersURL%>' +
                '&userIndex=' + userindex360 +
                '&_' + '<%=pName%>' +
                '_recId=' + userindex360 +
                '&userId=' + userId360 +
                '&refreshTime=<%=currentTime%>';
        }
    } else if (<%=fromAffiliate360%>) {
        var affiliateIndex = $('[name=<portlet:namespace/>affiliateIndex]').val();
        var affiliateName = $('[name=<portlet:namespace/>affiliateName]').val();
        if (userindex360 != null && userId360 != null) {
            <% String apName = "affiliates_WAR_resellermanagement";
            long plidValaffilaiteView = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement");
            PortletURL afPUsersURL = PortletURLFactoryUtil.create(request, apName, plidValaffilaiteView, PortletRequest.RENDER_PHASE);
            afPUsersURL.setWindowState(WindowState.NORMAL);
            afPUsersURL.setParameter("mvcPath", "/affiliates/affiliates_form.jsp");
            afPUsersURL.setParameter("CMD", "form");
            %>
            url = "<%=afPUsersURL%>&recId=" + affiliateIndex + "&affiliateName=" + affiliateName;
        }

    } else {
        url = '<%=createURL%>';
    }
    return location.href = url
}

function onSuccessExecute(data) {
    if (data.statusText && data.statusText === "Attachment uploaded successfully") {} else {
        redirectToPage();
    }
}

function subAdditonalFields() {

    var updateChild = $('[name=<portlet:namespace/>updateChild]').val();
    if (updateChild == "true") {
        $('[name=<portlet:namespace/>updateChildrenStatus]').val("1");
    } else if (updateChild == "false") {
        $('[name=<portlet:namespace/>updateChildrenStatus]').val("0");
    } else if (updateChild == "0") {
        $('[name=<portlet:namespace/>status]').val( <%= orgStatus %> );
    }

    var subcateoryfields0 = document.getElementById('subcateoryfields_0');
    var rCount0 = subcateoryfields0.rows.length;
    var additionalDetails = []
    for (var i = 0; i < rCount0; i++) {
        var jsonObj = {};
        jsonObj[subcateoryfields0.rows[i].cells[1].getElementsByTagName('input')[0].name] = subcateoryfields0.rows[i].cells[1].getElementsByTagName('input')[0].value;
        additionalDetails.push(jsonObj);
    }
    var subcateoryfields1 = document.getElementById('subcateoryfields_1');
    var rCount1 = subcateoryfields1.rows.length;
    for (var i = 0; i < rCount1; i++) {
        var jsonObj = {};
        jsonObj[subcateoryfields1.rows[i].cells[1].getElementsByTagName('input')[0].name] = subcateoryfields1.rows[i].cells[1].getElementsByTagName('input')[0].value;
        additionalDetails.push(jsonObj);
    }
    if (additionalDetails.length > 0) {
        $('[name="<portlet:namespace/>additionalDetails"]').val(JSON.stringify(additionalDetails));
    }
    var masterTicketIndex = document.getElementById("masterTid").value;
    if (masterTicketIndex > 0) {
        document.getElementById("IsMbr").value = "0";
    } else {
        document.getElementById("masterTid").value = "0";
        document.getElementById("IsMbr").value = "1";
    }
    if ($('[name=<portlet:namespace/>userGroupIndex]').val() == null) {
        $('[name="<portlet:namespace/>userGroupIndex"]').append($('<option>', {
            value: 0,
            text: 'None',
            selected: true
        }));
    }
    // removing disabled attribute from following fields to pass them as parameters in action request
	$('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", false);
	$('[name=<portlet:namespace/>userGroupIndex]').prop("disabled", false);
}

function setUser(userIndex, userId){
	$('[name=<portlet:namespace/>subscriberIndex]').val(userIndex);
	$('[name=<portlet:namespace/>customerName]').val(userId);
	setUserDetails(troubleTicketPlid);
}
function setAffiliate(affiliateIndex, affiliateName){
	$('[name=<portlet:namespace/>affiliateIndex]').val(affiliateIndex);
	$('[name=<portlet:namespace/>affiliateName]').val(affiliateName);
	setUserDetails(troubleTicketPlid);
}
function setAssignedAffiliate(affiliateIndex, affiliateName){
	$('[name=<portlet:namespace/>assignedAffiliateIndex]').val(affiliateIndex);
	$('[name=<portlet:namespace/>assignedAffiliateName]').val(affiliateName);
	getMembers(troubleTicketPlid, JSONObject);
}

</script>

<%for(int i=0;i<categoryList.size();i++){
	TroubleTicketCategory category = (TroubleTicketCategory)categoryList.get(i);
	String customQuery="select usergroup.name, usergroup.name from ttsubcategorydept join "+
	" usergroup on ttsubcategorydept.TTUSERGROUPINDEX=usergroup.userGroupId where TTCATEGORYINDEX="+category.getTtCategoryIndex();
	List<Object> membersResultSet = CustomQueryLocalServiceUtil.queryResultSet(customQuery, null, null, null);
	Set<String> keySet=new TreeSet<String>();
	 for (Object item : membersResultSet)
	 {
		 Object[] columns = (Object[]) item;
		 keySet.add(String.valueOf(columns[0]));
	 }   
										
%>									
<script type="text/javascript">								
	 Dept_Map.set('<%=category.getTtCategoryIndex()%>','<%=keySet%>');
</script>
<%} %>

<link href="<%=ctxPath %>/css/custom.css?t=<%=System.currentTimeMillis() %>" rel="stylesheet">

<div class="card">
   <form id="alepo-troubleticket-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST"  class="crudform">
      <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="TROUBLE_TICKET_INFORMATION"/></h4>
      <input type="hidden" name="<portlet:namespace/>troubleTicketIndex" value="0"/>
      <input type="hidden" name="<portlet:namespace/>oldStatus" value = "0" />
      <input type="hidden" name="<portlet:namespace/>ticketDueDate" value="" />
      <input type="hidden" name="<portlet:namespace/>lastUpdatedFromIP" value="<%=PortalUtil.getHttpServletRequest(renderRequest).getRemoteAddr()%>" />
      <input type="hidden" name="<portlet:namespace/>updateChildrenStatus" value="0" />
      <input type="hidden" name="<portlet:namespace/>updateChild" />
      <input type="hidden" name="IsMbr" id="IsMbr" value=""/>
      <div class="alepo-card-body border-bottom card-border-color">
         <div class="row px-4">
            <div <%=getDisplay("ticketType")%> class="col-md-6 pb-2">
               <div class="row">
               		<label><liferay-ui:message key="TROUBLE_TICKET_TYPE" /><%=getRequiredFont("ticketType")%></label>
               </div>
               <div class="row">
               		<select name="<portlet:namespace/>troubleTicketType" <%=getDisabled("ticketType")%>>
                     <%
                      Map<String, String> ticketTypeMap = ConfUtil.getInstance().getKeyValues("[TTType]", "Message.properties");
                      Set<Map.Entry<String, String>> ticketTypeValues = ticketTypeMap.entrySet();
                      Iterator<Map.Entry<String, String>> ticketTypeIterator = ticketTypeValues.iterator();
                      while (ticketTypeIterator.hasNext())
                      {
                       	Map.Entry<String, String> ticketTypeEntry = ticketTypeIterator.next();
                      %>
                      	<option value="<%=ticketTypeEntry.getKey()%>"><%=ticketTypeEntry.getValue()%></option>
                      <%
                       }
                       %>
                     </select>
               	</div>
            	</div>
            	<div <%=getDisplay("raisedFor")%> class="col-md-6 pb-2 raisedForSelction">
               		<div class="row">
               			<label><liferay-ui:message key="TICKET_RAISED_FOR" /><%=getRequiredFont("raisedFor")%></label>
               		</div>
               		<div class="row">
               			<select name="<portlet:namespace/>raisedFor" id="raisedFor"class="<%=getRequiredClass("raisedFor")%>" <%=getDisabled("raisedFor")%> >
                        	<%
                               Map<String, String> raisedForMap = ConfUtil.getInstance().getKeyValues("[TTCategoryAvailableFor]", "Message.properties");
                               Set<Map.Entry<String, String>> raisedForValues = raisedForMap.entrySet();
                               Iterator<Map.Entry<String, String>> raisedForIterator = raisedForValues.iterator();
                               while (raisedForIterator.hasNext())
                               {
                               		Map.Entry<String, String> raisedForEntry = raisedForIterator.next();
                                    if(!raisedForEntry.getValue().equalsIgnoreCase("Enterprise")){
                               %>
                              		<option value="<%=raisedForEntry.getKey()%>"><%=raisedForEntry.getValue()%></option>
                              <%
                               }}
                               %>
                        </select>
               		</div>
            	</div>
            	<div <%=getDisplay("customerUid")%> class="col-md-6 pb-2 customerSelection">
               		<div class="row">
               			<label><liferay-ui:message key="CUSTOMERS_USERID" /><%=getRequiredFont("customerUid")%></label>
               		</div>
               		<div class="row">
               			<input name="<portlet:namespace/>customerName"  type="text" class="<%=getRequiredClass("customerUid")%>" value=<%if(userId360!=null){%>"<%=userId360%>"<%}else{%>"<%=userId%>"<%}%>>						
                        <button id="user-search" type="button" onclick="getUserList('customer','<%=renderCustomerURL %>');" class="btn btn-outline-primary input-search-icon demo mt-4 mr-4">
							<i class="fa-solid fa-magnifying-glass pt-1 pr-3"></i>
						</button>
                        <input type="hidden" name="<portlet:namespace/>subscriberIndex" value=<%if(userId360!=null){%>"<%=userIndex%>"<%}else{%>"<%=userIndex%>"<%}%>>
               		</div>
            	</div>
            	<div <%=getDisplay("affiliateUid")%> class="col-md-6 pb-2 affilaiteSelection">
               		<div class="row">
               			<label><liferay-ui:message key="TT_AFFILIATE_NAME" /><%=getRequiredFont("affiliateUid")%></label>
               		</div>
               		<div class="row">
               			<input name="<portlet:namespace/>affiliateName"  type="text" class="<%=getRequiredClass("affiliateUid")%>" value="<%=affiliateName%>">						
                        <button id="affiliate-search" type="button" onclick="getUserList('affiliate','<%=renderAffiliateURL %>');" class="btn btn-outline-primary input-search-icon demo mt-4 mr-4">
							<i class="fa-solid fa-magnifying-glass pt-1 pr-3"></i>
						</button>
                        <input type="hidden" name="<portlet:namespace/>affiliateIndex" value="<%=affiliateIndex%>">
               		</div>
            	</div>
            	<div <%=getDisplay("masterTicketId")%> class="col-md-6 pb-2">
               		<div class="row">
               			<label><liferay-ui:message key="MASTER_TICKET_ID" /><%=getRequiredFont("masterTicketId")%></label>
               		</div>
               		<div class="row">
               			<input id="masterTid" type="text" name="<portlet:namespace/>masterTicketId" readonly="readonly" value=""
                              class="<%=getRequiredClass("masterTicketId")%>" <%=getDisabled("masterTicketId")%>>
                        <button id="search-masterTicket" type="button" onClick="modalPopup('<liferay-ui:message key="OPEN_TICKETS" />','<%=selectMasterTicketURL%>','1200','800','masterTidPopup');" class="btn btn-outline-primary input-search-icon mt-4 mr-4">
							<i class="fa-solid fa-magnifying-glass pt-1 pr-3"></i>
						</button>
               		</div>
            	</div>
            	<div class="col-md-6"></div>
            	<div class="col-md-6 mb-2 pt-2">
               		<div class="row">
               			<input type=checkbox id="makeIndividualTicket" value =1 />
               			<label><alepo-core:message key="INDIVIDUAL_TICKET" /></label>
               		</div>
            	</div>
            	<div class="col-md-12">
               		<div class="row">
               			<hr class="line-seperator"><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="ISSUE_SUMMARY" /></label></a>
               		</div>
            	</div>
            	<div <%=getDisplay("synopsis")%> class="col-md-12 pb-2">
               		<div class="row">
               			<label><liferay-ui:message key="SYNOPSIS" /><%=getRequiredFont("synopsis")%></label>
               		</div>
               		<div class="row">
               			<input name="<portlet:namespace/>synopsis" type="text" maxchars="255" value="" class="<%=getRequiredClass("synopsis")%>" <%=getDisabled("synopsis")%>/>
               		</div>
            	</div>
            	<div <%=getDisplay("problemDescription")%> class="col-md-12 mb-3">
               		<div class="row">
               			<label><liferay-ui:message key="PROBLEM_DESCRIPTION" /><%=getRequiredFont("problemDescription")%></label>
               		</div>
               		<div class="row">
               			<textarea name="<portlet:namespace/>problemDescription" maxchars="3500" class="<%=getRequiredClass("problemDescription")%>" <%=getDisabled("problemDescription")%>></textarea>
               		</div>
            	</div>
            	<div class="col-md-12">
               		<div class="row">
               			<hr class="line-seperator"><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="TICKET_ACTION" /></label></a>
               		</div>
            	</div>
            	<div <%=getDisplay("ttCategoryIndex")%> class="col-md-6 pb-2">
               		<div class="row">
               			<label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /><font style="color:red">*</font></label>
               		</div>
               		<div class="row">
               			<select name="<portlet:namespace/>ttCategoryIndex"<%=getDisabled("ttCategoryIndex")%> class="required"></select>
               		</div>
            	</div>
            	<div class="col-md-6 pt-4" >
            		<div class="row">
               			<div class="tooltipTT" onmouseover="showdata(this);"><liferay-ui:message key="_DEPARTMENT" />
 				 			<span class="tooltiptextTT"></span>
						</div>
            		</div>
         		</div>
            	<div <%=getDisplay("ttSubCategoryIndex")%> class="col-md-6 pb-2">
               		<div class="row">
               			<label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /><font style="color:red">*</font></label>
               		</div>
               		<div class="row">
               			<select name="<portlet:namespace/>ttSubCategoryIndex" <%=getDisabled("ttSubCategoryIndex")%> class="required">
                              <option value=''>-- Suggested Subcategories --</option>
                        </select>
               		</div>
            	</div>
            	<div <%=getDisplay("priority")%> class="col-md-6 pb-2">
               		<div class="row">
               			<label><liferay-ui:message key="PRIORITY_CONFIGVALUE" /><%=getRequiredFont("priority")%></label>	
               		</div>
               		<div class="row">
               			<select id="priority" name="<portlet:namespace/>priority" class="<%=getRequiredClass("priority")%>" <%=getDisabled("priority")%>>
                              <%
                                 Map<String, String> priorityMap = ConfUtil.getInstance().getKeyValues("[TTpriority]", "Message.properties");
                                 Set<Map.Entry<String, String>> priorityValues = priorityMap.entrySet();
                                 Iterator<Map.Entry<String, String>> priorityIterator = priorityValues.iterator();
                                 while (priorityIterator.hasNext())
                                 {
                                     Map.Entry<String, String> priorityEntry = priorityIterator.next();
                                 %>
                              <option value="<%=priorityEntry.getKey()%>"><%=priorityEntry.getValue()%></option>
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
               			<select name="<portlet:namespace/>severity"
                              class="<%=getRequiredClass("severity")%>"
                              <%=getDisabled("severity")%>>
                              <%
                                 Map<String, String> severityMap = ConfUtil.getInstance().getKeyValues("[TTSeverity]", "Message.properties");
                                 Set<Map.Entry<String, String>> severityValues = severityMap.entrySet();
                                 Iterator<Map.Entry<String, String>> severityIterator = severityValues.iterator();
                                 while (severityIterator.hasNext())
                                 {
                                     Map.Entry<String, String> severityEntry = severityIterator.next();
                                 %>
                              <option value="<%=severityEntry.getKey()%>"><%=severityEntry.getValue()%></option>
                              <%
                                 }
                                 %>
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
               		</div>
            	</div>
            	<div <%=getDisplay("affiliates")%> class="col-md-6 pb-2">
               		<div class="row">
               			<label><liferay-ui:message key="AFFILIATE" /><%=getRequiredFont("affiliates")%></label>
               		</div>
               		<div class="row">
               			<input name="<portlet:namespace/>assignedAffiliateName"  readonly type="text" class="" value="">
               			<button id="affiliate-assign-search" type="button" <%=getDisabled("affiliates")%> 
               			onClick="modalPopup('<liferay-ui:message key="SELECT_AFFILIATE" />','<%=selectAffiliateURL%>','800','800','affiliatePopup');" 
               			class="btn btn-outline-primary input-search-icon mt-4 mr-4">
							<i class="fa-solid fa-magnifying-glass demo pt-1 pr-3"></i>
						</button>
               			<input type="hidden" name="<portlet:namespace/>assignedAffiliateIndex" value="">
               		</div>
            	</div>
            	<div <%=getDisplay("ticketOwner")%> class="col-md-6 pb-2">
               		<div class="row">
               			<label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /><%=getRequiredFont("ticketOwner")%></label>
               		</div>
               		<div class="row">
               			<select name="<portlet:namespace/>ticketOwner" class="<%=getRequiredClass("ticketOwner")%>"></select>
               		</div>
            	</div>
            	<div <%=getDisplay("status")%> class="col-md-6 pb-2">
               		<div class="row">
               			<label><liferay-ui:message key="STATUS_CONFIGVALUE" /><%=getRequiredFont("status")%></label>
               		</div>
               		<div class="row">
               			<select name="<portlet:namespace/>status">
                              <%
                                 Map<String, String> statusMap = ConfUtil.getInstance().getKeyValues("[TTStatus]", "Message.properties");
                                 Set<Map.Entry<String, String>> statusValues = statusMap.entrySet();
                                 Iterator<Map.Entry<String, String>> statusIterator = statusValues.iterator();
                                 while (statusIterator.hasNext())
                                 {
                                     Map.Entry<String, String> statusEntry = statusIterator.next();
                                 %>
                              <option value="<%=statusEntry.getKey()%>"><%=statusEntry.getValue()%></option>
                              <%
                                 }
                                 %>
                         </select>
               		</div>
            	</div>
         </div>
         <div class="col-md-12">
         	<div class="row">
            	<hr class="line-seperator subcategoryaddtionals"><a class="seperator subcategoryaddtionals" id="subcategoryaddtionals" href="javascript: return false;"  ><label><liferay-ui:message key="SUB_CATEGORY_ADDITIONAL_DETAILS"/></label></a>
                <input type="hidden" name="<portlet:namespace/>additionalDetails" value=""  />
            </div>
         </div>
         <table class="taglib-search-iterator subcateoryfields">
		    <tr>
		    	<td width="50%">
		    		<table class="taglib-search-iterator" id="subcateoryfields_0"></table>
		    	<td>
		    	<td width="50%">
		    		<table class="taglib-search-iterator" id="subcateoryfields_1"></table>
		    	<td>
		    </tr>
		</table>
         <div class="col-md-12">
         	<div class="row">
            	<hr class="line-seperator"><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="ADDITIONAL_DETAILS" /></label></a>
            </div>
         </div>
         <div class="col-md-12">
         		<customfields:customfields entity="TroubleTickets" recordId="0" />
         </div>
      </div>
      <div class="actions alepo-card-footer p-3 mx-2">
            <%if(isShowable("save")){ %>
            <input class="save-button" type="submit" onclick="subAdditonalFields()" value="<liferay-ui:message key="SAVE" />">
            <% }%>
            <input class="reset-button" type="reset" value="<liferay-ui:message key="RESET" />">
            <input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="redirectToPage();">
      </div>
   </form>
</div>