<%@ include file="../init.jsp" %>
<%@ include file="../js/portlet_js.jsp" %>
<%@page import="com.liferay.portal.kernel.model.User" %>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.Base64" %>
<%@page import="java.nio.charset.StandardCharsets" %>

<%
    Long recId = ParamUtil.getLong(request, "recId");
	boolean fromUser360 = ParamUtil.getBoolean(request, "fromUser360");
	boolean fromAffiliate360 = ParamUtil.getBoolean(request, "fromAffiliate360");
	long affiliateIndex = ParamUtil.getLong(request, "affiliateIndex");
	long userIndexFrom360 = ParamUtil.getLong(request, "userIndexFrom360");
	
	TroubleTickets ticketObj = TroubleTicketsLocalServiceUtil.getTroubleTickets(recId);
    request.setAttribute(TroubleTickets.class.getName(), ticketObj);
   
    Date createDate = ticketObj.getCreateDate();
    int escalationLevel = AppliedEscalationRuleLocalServiceUtil.getAppliedEscalationRuleCount(ticketObj.getTroubleTicketIndex());
    int orgStatus = ticketObj.getStatus();
	
	String ticketCountQuery = SqlQueriesUtil.getInstance().getQuery("troubleticket.list");
	ticketCountQuery = ticketCountQuery.replace("SELECT_CLAUSE", "count(*)").replace("WHERE_CLAUSE", "MASTERTICKETID = " + recId);
	List<Object> ticketCount = (List) CustomQueryLocalServiceUtil.queryResultSet(ticketCountQuery, 0, 10);
	String countString = String.valueOf(ticketCount.get(0));
	Integer tCount = Integer.valueOf(countString);
	
	Order defaultOrderCategory = OrderFactoryUtil.asc("ttCategoryIndex");
	List<Object> categoryList = TroubleTicketCategoryLocalServiceUtil.dynamicQuery(TroubleTicketCategoryLocalServiceUtil.dynamicQuery().addOrder(defaultOrderCategory));
	
	Boolean showTTServiceOrder = GetterUtil.getBoolean(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "ExternalSystems","IsServiceOrderShowable"), true);
	
	String selectedTab = "EXTERNAL_NOTES";
	if(!isShowable("externalnotes"))
	{
	    selectedTab = "INTERNAL_NOTES";
	}
	
   	String userId = StringUtils.EMPTY;
   	String affiliateName = StringUtils.EMPTY;
   	
   	if(ticketObj.getSubscriberIndex() != 0)
   	{
   		Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber((long) ticketObj.getSubscriberIndex());
	    userId = subscriber.getSubscriberId();
   	}
   	if(ticketObj.getAffiliateIndex() != 0)
   	{
   		Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates((long) ticketObj.getAffiliateIndex());
	    affiliateName = affiliate.getAffiliateName();
   	}
	
	String assignedAffiliateName = ticketObj.getAssignedAffiliateIndex() !=0 ? AffiliatesLocalServiceUtil.getAffiliates(ticketObj.getAssignedAffiliateIndex()).getAffiliateName():"";
	
    long troubleTicketPlidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket");
	
    actionURL.setParameter("CMD", "updateTroubleTicket");
    actionURL.setParameter("ENTITY", TroubleTickets.class.getName());
    
    PortletURL ticketHierarchyURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    ticketHierarchyURL.setParameter("mvcPath","/troubleticket/ticketHierarchy.jsp");
 	ticketHierarchyURL.setParameter("CMD","ticketHierarchy");
	ticketHierarchyURL.setParameter("troubleTicketIndex","ticketIndex");
	ticketHierarchyURL.setWindowState(LiferayWindowState.POP_UP);
    
    PortletURL lockDetailsURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
 	lockDetailsURL.setParameter("CMD","getLockDetails");
	lockDetailsURL.setParameter("troubleTicketIndex",recId+"");
	lockDetailsURL.setParameter("entity",TroubleTickets.class.getName());
	
	PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	createURL.setParameter("mvcPath", "/troubleticket/view.jsp");
	createURL.setParameter("CMD", "view");
	createURL.setWindowState(WindowState.NORMAL);

	PortletURL selectMasterTicketURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    selectMasterTicketURL.setParameter("mvcPath", "/troubleticket/masterTicket_popup.jsp");
    selectMasterTicketURL.setParameter("CMD", "masterTicket");
    selectMasterTicketURL.setParameter("TroubleTicketIndex", String.valueOf(ticketObj.getTroubleTicketIndex()));
    selectMasterTicketURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL selectAffiliateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    selectAffiliateURL.setParameter("mvcPath", "/troubleticket/affiliates_popup.jsp");
    selectAffiliateURL.setParameter("CMD", "affiliates");
    selectAffiliateURL.setParameter("openfrom", "assginedTo");
    selectAffiliateURL.setWindowState(LiferayWindowState.POP_UP);
    
    PortletURL confirmStatusURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    confirmStatusURL.setParameter("mvcPath", "/troubleticket/confirm_child_statusUpdate_popup.jsp");
    confirmStatusURL.setParameter("CMD", "confirmationpopup");
    confirmStatusURL.setParameter("popupMode", "true");
    confirmStatusURL.setParameter("mbrTickets", recId.toString());
    confirmStatusURL.setParameter("updateChild", "[name=_troubleticket_WAR_troubleticket_updateChild]");
    confirmStatusURL.setWindowState(LiferayWindowState.POP_UP);

    PortletURL ttServiceOrderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	ttServiceOrderURL.setWindowState(LiferayWindowState.POP_UP);
	ttServiceOrderURL.setParameter("mvcPath", "/troubleticket/ttServiceOrder.jsp");
	ttServiceOrderURL.setParameter("CMD", "ttServiceOrder");
	ttServiceOrderURL.setParameter("recId", String.valueOf(recId));
	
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
	var Dept_Map = new Map();
	var deptInfoTooltip = "";
	var JSONObject = null;
	var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
	
	jQuery(document).ready(function() {
	  	var externalNotesVisibility =	document.getElementById("EXTERNAL_NOTES").style.display;
 	 	var internalNotesVisibility = document.getElementById("INTERNAL_NOTES").style.display;
	  	if(externalNotesVisibility == "none")
	  	{
     	  	$("li.first").css("display","none");
	  	}
	 	if(internalNotesVisibility == "none")
	  	{ 
		 	$("li.last").css("display","none");
	  	}
      	if(externalNotesVisibility == "none" && internalNotesVisibility == "none")
	  	{
		  	$(".ui-tabs").css("display","none");
	  	}
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		makeAjaxSubmit('alepo-troubleticket-fm', false, true);
		setUserDetails(troubleTicketPlid);
		$('#alepo-troubleticket-fm').find('input, textarea, button, select').attr('disabled','disabled');
		$('.attachments').find('textarea, select').attr('disabled','disabled');
		$('.lockButton').css('visibility','');
		$('.lockButton').removeAttr('disabled');
		$('.cancel-button').removeAttr('disabled');
		setCategory(troubleTicketPlid,'<%=ticketObj.getTroubleTicketType()%>','<%=ticketObj.getTtCategoryIndex()%>','<%=TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(ticketObj.getTtCategoryIndex()).getTtCategoryName()%>','<%=ticketObj.getRaisedFor()%>');
  		JSONObject = setSubcategory(troubleTicketPlid,true,'<%=ticketObj.getTtCategoryIndex()%>','<%=ticketObj.getAdditionalDetails()%>','<%=ticketObj.getRaisedFor()%>');
  		
		$('[name=<portlet:namespace/>ttCategoryIndex]').change(function (){
			JSONObject = setSubcategory(troubleTicketPlid,true,$('[name=<portlet:namespace/>ttCategoryIndex]').val(),null,'<%=ticketObj.getRaisedFor()%>');
			$('[name=<portlet:namespace/>userGroupIndex]').removeAttr('disabled');
		});
		
		$('[name=<portlet:namespace/>ttSubCategoryIndex]').change(function(){
			subcategoryOnChange(troubleTicketPlid,JSONObject,true,JSONObject,'<%=ticketObj.getAdditionalDetails()%>','<%=ticketObj.getTtSubCategoryIndex()%>');
		});
		
		$('[name=<portlet:namespace/>userGroupIndex]').change(function(){
			getMembers(troubleTicketPlid, JSONObject);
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
		
		$("#showHierarchy").click(function () {
			  if ($(this).is(":checked")) {
				if ($("#masterTid").val() !== '' && $("#masterTid").val() !== '0') {
			    	$("#uniqueId").show();
			    } else {
			    	$("#uniqueId").hide();
			    }
			  }
			  else {
			    $("#uniqueId").hide();
			  }
		});
		
		$('#makeIndividualTicket').click(function(){
		    if($(this).is(':checked')){
		        //disable the submit button.
		        $('#search-masterTicket').attr("disabled", true);
		        $("#uniqueId").hide();
		        if ($("#showHierarchy").is(':checked')) {
		            $("#showHierarchy").prop('checked', false);
		        }
		        $('#masterTid').val('0');
		    } else{
		        //If it is not checked, Enable the button.
		        $('#search-masterTicket').attr("disabled", false);
		        $('#masterTid').val('');
		    }
		});
		
	});
	
	$().ready(function(){
		if(<%=fromUser360%>){
			$("[name=<portlet:namespace/>subscriberIndex]").val("<%=userIndexFrom360%>");
	    }
	    setUserDetails(troubleTicketPlid);
	});
	
	function showdata(){
		$('.tooltiptextTT').remove();
	    var index = $("select[name='<portlet:namespace/>ttCategoryIndex']").val();
	    deptInfoTooltip='null';
		if(Dept_Map.has(index))
		{
			deptInfoTooltip = Dept_Map.get(index);
		}
		$('.tooltipTT').append("<span class='tooltiptextTT'>" + deptInfoTooltip + "</span>");
	}
	
	function redirectToPage() {	
		var url = "";
		if(<%=fromUser360%>){
			url = '<%=pUsersURL%>';
		}
		else if(<%=fromAffiliate360%>){
			url = '<%=afPUsersURL%>';
		}
		else{
	        url = '<%=createURL%>';
		}	
		return location.href=url;
	}
	
	function onSuccessExecute(data)
 	{
		if(data.statusText && data.statusText==="Attachment uploaded successfully"){
		}else{
		   redirectToPage();	
		}
 	}
	
	function showHierarchy()
	{
	 	var ticketHierarchyURL='<%=ticketHierarchyURL%>';
		if(document.getElementById("masterTid").value != "0")
			ticketHierarchyURL = ticketHierarchyURL.replace('ticketIndex', document.getElementById("masterTid").value);
		else 
			ticketHierarchyURL = ticketHierarchyURL.replace('ticketIndex', '<%=ticketObj.getTroubleTicketIndex()%>');
	 	modalPopup('View Hierarchy', ticketHierarchyURL, '400', '400');	
	}

	function showViewHierarchyForIndividualTicket(){
		if(document.getElementById("masterTid").value =="0"){
			$("#uniqueId").show();
			document.getElementById("makeIndividualTicket").checked = true;
		}
	}

	function clearcheckbox(){
		document.getElementById("showHierarchy").checked=false;
		$("#uniqueId").hide();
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
<script type="text/javascript">
	jQuery(document).ready(function() {
		
		var categoryIndex= $('[name=<portlet:namespace/>ttCategoryIndex]').val()
		var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val();
	   <%if(ticketObj.getRaisedFor().equals("Customer")){%>
		 $(".affilaiteSelection").css("display","none");
		 $(".leadSelection").hide();
		 <%}else if(ticketObj.getRaisedFor().equals("Affiliate")){%>
		 $(".customerSelection").css("display","none");
		 $(".leadSelection").hide();
		<%}else if(ticketObj.getRaisedFor().equals("Lead")){ %>
			$(".affilaiteSelection").css("display","none");
			$(".customerSelection").css("display","none");
			$(".raisedForSelction").css("display","none");
			$(".raisedForSelction").attr("disabled","true");
		<%}%>
			
		makeAjaxSubmit('alepo-troubleticket-fm', false, true);
		
		$('[name=<portlet:namespace/>raisedFor]').change(function(){
			var selectedValue =$(this).val();
			var categoryIndex= $('[name=<portlet:namespace/>ttCategoryIndex]').val()
			var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val();
			JSONObject = setSubcategory(troubleTicketPlid,true,categoryIndex,null,selectedValue);
			if(selectedValue=="Affiliate"){
				$("[name=<portlet:namespace/>subscriberIndex]").val("");
				$(".customerSelection").hide();
				$(".affilaiteSelection").css("display","table-cell");
				$("[name=<portlet:namespace/>affiliateName]").attr('readonly', true);
				$('[name=<portlet:namespace/>mobile]').val("");
				$(".leadSelection").hide();
				setCategory(troubleTicketPlid,ttType,null,null,selectedValue);
			}else if(selectedValue=="Customer"){
				$("#user-search").show();
				$(".customerSelection").show();
				$("[name=<portlet:namespace/>affiliateName]").attr('readonly', false)
				$("[name=<portlet:namespace/>affiliateName]").val("");
				$("[name=<portlet:namespace/>affiliateIndex]").val("");
				$(".affilaiteSelection").css("display","none");
				$('[name=<portlet:namespace/>mobile]').val("");
				$(".leadSelection").hide();
				setCategory(troubleTicketPlid,ttType,null,null,selectedValue);
			}
		})
		
		$('input[type=radio][name=<portlet:namespace/>assignedTo]').change(function(){
			$('[name=<portlet:namespace/>ticketOwner]').empty();

			var selectedValue =$(this).val();
			if(selectedValue=="Affiliate"){
				$('[name=<portlet:namespace/>userGroupIndex]').empty();
				$('[name=<portlet:namespace/>userGroupIndex]').val(0);
				$('[name=<portlet:namespace/>userGroupIndex] option:not(:selected)').attr('disabled', true);
		    	$('#affiliate-assign-search').show();
		    	$('[name=<portlet:namespace/>assignedAffiliateName]').addClass("required");
		    	$('[name=<portlet:namespace/>userGroupIndex]').removeClass("required");
				$('[name=<portlet:namespace/>userGroupIndex]').prop("disabled", true);
            	$('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", false);
            	$('[name=<portlet:namespace/>assignedAffiliateName]').val("<%=assignedAffiliateName%>");
            	$('[name=<portlet:namespace/>assignedAffiliateIndex]').val("<%=ticketObj.getAssignedAffiliateIndex()%>");
			}else{
				JSONObject=setSubcategory(troubleTicketPlid,true,categoryIndex,null,"Customer");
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
		
	  $('[name=<portlet:namespace/>troubleTicketType]').change(function(){
		   var ttType =$(this).val();
		   $(".subcategoryaddtionals").hide();
		   $("#subcateoryfields_0 tr").remove();
	       $("#subcateoryfields_1 tr").remove();
		   setCategory(troubleTicketPlid,ttType,null,null,$('[name=<portlet:namespace/>raisedFor]').val());
	  })
	  
	  $('[name=<portlet:namespace/>status]').change(function(){
			viewConfirmationPopup();
		});
		
		showViewHierarchyForIndividualTicket();
	   
	  	$("#uniqueId").hide();
	});
	
	function viewConfirmationPopup(){
		var orgStatus = <%=orgStatus%>;
		var curStatus = $('[name=<portlet:namespace/>status]').val(); 
		var tCount = <%=tCount%>;
		var url = "<%=confirmStatusURL%>";
		if(orgStatus != -1 && orgStatus != curStatus && tCount > 0) {
			modalPopup('<liferay-ui:message key="UPDATE_TICKET_STATUS" />',url, '500', '250');
		}
	}
	
	function subAdditonalFields(){	
		var updateChild = $('[name=<portlet:namespace/>updateChild]').val();
		if(updateChild == "true") {
			$('[name=<portlet:namespace/>updateChildrenStatus]').val("1");
		} else if(updateChild == "false") {
			$('[name=<portlet:namespace/>updateChildrenStatus]').val("0");
		} else if (updateChild == "0") {
			$('[name=<portlet:namespace/>status]').val(<%=orgStatus%>); 
		}
	
		var subcateoryfields0 = document.getElementById('subcateoryfields_0');  
 		var rCount0 = subcateoryfields0.rows.length;
        var additionalDetails = [] 
        for (var i = 0; i < rCount0; i++) {
			var jsonObj = {};
			// Check if the input field is present
			var inputField = subcateoryfields0.rows[i].cells[1].getElementsByTagName('input')[0];
			if (inputField) {
				jsonObj[inputField.name] = inputField.value;
			} else {
				// If input field is not present, it's a select field
				var selectField = subcateoryfields0.rows[i].cells[1].getElementsByTagName('select')[0];
				jsonObj[selectField.name] = selectField.options[selectField.selectedIndex].value;
			}
			additionalDetails.push(jsonObj);
		}
        var subcateoryfields1 = document.getElementById('subcateoryfields_1');  
 		var rCount1 = subcateoryfields1.rows.length;
 		for (var i = 0; i < rCount1; i++) {
			var jsonObj = {};
			// Check if the input field is present
			var inputField = subcateoryfields1.rows[i].cells[1].getElementsByTagName('input')[0];
			if (inputField) {
				jsonObj[inputField.name] = inputField.value;
			} else {
				// If input field is not present, it's a select field
				var selectField = subcateoryfields1.rows[i].cells[1].getElementsByTagName('select')[0];
				jsonObj[selectField.name] = selectField.options[selectField.selectedIndex].value;
			}
			additionalDetails.push(jsonObj);
		}
 		if(additionalDetails.length>0){
        	$('[name="<portlet:namespace/>additionalDetails"]').val(JSON.stringify(additionalDetails));
        }	
        var masterTicketIndex = document.getElementById("masterTid").value;
		if(masterTicketIndex>0)
		{
			document.getElementById("IsMbr").value = "0";
		}else{
   			document.getElementById("masterTid").value = "0";
			document.getElementById("IsMbr").value = "1";
		}
		if($('[name=<portlet:namespace/>userGroupIndex]').val()==null){
			$('[name="<portlet:namespace/>userGroupIndex"]').append($('<option>', {value: 0,text: 'None',selected: true}));
		}
		// removing disabled attribute from following fields to pass them as parameters in action request
		$('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", false);
		$('[name=<portlet:namespace/>userGroupIndex]').prop("disabled", false);
	}

	function enableDisableFields()
	{
		if ($("#makeIndividualTicket").is(':checked')) {
			$('#search-masterTicket').prop('disabled', true);
		}

		<% if(ticketObj.getUserGroupIndex()!=0){%>
			$('[name=<portlet:namespace/>assignedAffiliateName]').prop("disabled", true);
			$('#affiliate-assign-search').hide();
		<%}
		else if(ticketObj.getAssignedAffiliateIndex()!=0){%>
			$('[name=<portlet:namespace/>userGroupIndex]').prop("disabled", true);
		<%}%>
	}
	
</script>
<%for(int i=0;i<categoryList.size();i++){
	TroubleTicketCategory category = (TroubleTicketCategory)categoryList.get(i);
	String customQuery="select usergroup.name, usergroup.name from ttsubcategorydept join "+
	" usergroup on ttsubcategorydept.TTUSERGROUPINDEX=usergroup.userGroupId and ttsubcategorydept.companyId=usergroup.companyId where usergroup.companyId=${CompanyId} and TTCATEGORYINDEX="+category.getTtCategoryIndex();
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

   <form id="alepo-troubleticket-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST"  class="crudform">
	<input type="hidden" name="<portlet:namespace/>troubleTicketIndex" value="<%=ticketObj.getTroubleTicketIndex()%>"/>
	<input type="hidden" name="<portlet:namespace/>oldStatus" value = "<%=ticketObj.getStatus()%>" />
	<input type="hidden" name="<portlet:namespace/>ticketDueDate" value="<%=AjaxHelper.formatDate(ticketObj.getTicketDueDate()) %>" />
	<input type="hidden" name="<portlet:namespace/>lastUpdatedFromIP" value="<%=PortalUtil.getHttpServletRequest(renderRequest).getRemoteAddr()%>" />
	<input type="hidden" name="<portlet:namespace/>updateChildrenStatus" value="0" />
	<input type="hidden" name="<portlet:namespace/>updateChild" />
	<input type="hidden" name="IsMbr" id="IsMbr" value=""/>
 	<input type="hidden" name="<portlet:namespace/>ticketDueDateSecond" value="<%=createDate.getTime()%>" />
      <div class="alepo-card-body border-bottom card-border-color">
         <div class="row px-0">
			<div class="col-md-12 pb-2" <%=getDisplay("acquireLockButton")%>>
            	<div class="row">
					<button type="button" class="lockButton btn btn-primary" onclick="getLockStatus('<%=lockDetailsURL%>')">
						<i class="fa-solid fa-lock btn-icon"></i> <liferay-ui:message key="ACQUIRE_LOCK_BUTTON" />
					</button>
            	</div>
         	</div>
			<div class="col-6">
				<div class="row pb-2" <%=getDisplay("ticketType")%>>
					<div class="col-3">
						<label><liferay-ui:message key="TROUBLE_TICKET_TYPE" /></label>
					</div>
					<div class="col-9">
						<%=ticketObj.getTroubleTicketType()%>
						<input type="hidden" name="<portlet:namespace/>troubleTicketType" value="<%=ticketObj.getTroubleTicketType()%>">
					</div>
				</div>
				<div class="row pb-2" <%=getDisplay("ticketNumber")%>>
					<div class="col-3">
						<label><liferay-ui:message key="TROUBLETICKETS_TROUBLETICKETINDEX" /><%=getRequiredFont("ticketNumber")%></label>
					</div>
					<div class="col-9">
						<%=ticketObj.getTroubleTicketIndex()%>
						<a href="#" class="ml-2" onclick="$('#collapseTTHistory').collapse('show');">View History</a>
						<%if(recId>0 && showTTServiceOrder){%>
						/
						<a href="javascript: void(0);" onClick="modalPopup('<liferay-ui:message key="VIEW_TT_WORKFLOW_STATUS"/>','<%=ttServiceOrderURL%>', '800', '500');"><liferay-ui:message key="VIEW_TT_WORKFLOW_STATUS"/></a>
						<%}%>
					</div>
				</div>
				<div class="row pb-2" <%=getDisplay("creator")%>>
					<div class="col-3">
						<label><liferay-ui:message key="TROUBLETICKETS_CREATEDATE" /></label>
					</div>
					<div class="col-9">
						<%=AjaxHelper.formatDate(ticketObj.getCreateDate())%>
					</div>
				</div>
			<%if(ticketObj.getRaisedFor().equalsIgnoreCase("Customer")){ %>
				<div class="row pb-2 customerSelection" <%=getDisplay("customerUid")%>>
					<div class="col-3">
						<label><liferay-ui:message key="CUSTOMERS_USERID" /></label>
					</div>
					<div class="col-9">
						<%=userId%>
					</div>
				</div>
			<%}else if(ticketObj.getRaisedFor().equalsIgnoreCase("Affiliate")) {%>
				<div class="row pb-2 affilaiteSelection" <%=getDisplay("affiliateUid")%>>
					<div class="col-3">
						<label><liferay-ui:message key="TT_AFFILIATE_NAME" /><%=getRequiredFont("affiliateUid")%></label>
					</div>
					<div class="col-9">
						<%=affiliateName%>
					</div>
				</div>
			<% }else{%>
				<div class="row pb-2 leadSelection" <%=getDisplay("leadUid")%>>
					<div class="col-3">
						<label><liferay-ui:message key="TT_LEAD_MOBILE" /><%=getRequiredFont("leadUid")%></label>
					</div>
					<div class="col-9">
						<%=ticketObj.getMobile()%>
					</div>
				</div>
			<%}%>
			<%if(escalationLevel > 0) {%>
				<div class="row pb-2" <%=getDisplay("escalationLevel")%>>
					<div class="col-3">
						<label><liferay-ui:message key="ESCALATION_LEVEL" /><%=getRequiredFont("escalationLevel")%></label>
					</div>
					<div class="col-9">
						<label style="font-weight:BOLD;color:RED;"><%=String.valueOf(escalationLevel)%></label>
					</div>
				</div>
			<%}%>
			</div>
			<div class="col-6">
				<div class="row pb-2" <%=getDisplay("createDate")%>>
					<div class="col-3">
						<label><liferay-ui:message key="TROUBLETICKETS_CREATEDBY" /><%=getRequiredFont("creator")%></label>
					</div>
					<div class="col-9">
						<%=ticketObj.getCreatedBy()%>
					</div>
				</div>
				<div class="row pb-2" <%=getDisplay("lastStatusUpdateTime")%>>
					<div class="col-3">
						<label><liferay-ui:message key="ROUBLETICKETS_LASTMODIFY" /></label>
					</div>
					<div class="col-9">
						<%=(ticketObj.getLastStatusUpdateTime() == null) ? "--" : AjaxHelper.formatDate(ticketObj.getLastStatusUpdateTime())%>
					</div>
				</div>
				<div class="row pb-2" <%=getDisplay("masterTicketId")%>>
					<div class="col-3 pt-2">
						<label><liferay-ui:message key="MASTER_TICKET_ID" /><%=getRequiredFont("masterTicketId")%></label>
					</div>
					<div class="col-9">
					    <div class="search-input-container">
						<input id="masterTid" type="text" name="<portlet:namespace/>masterTicketId" readonly="readonly"
							value="<%=(ticketObj.getMasterTicketId() == null) ? "" : ticketObj.getMasterTicketId()%>" class="<%=getRequiredClass("masterTicketId")%>" <%=getDisabled("masterTicketId")%>/>
						<button id="search-masterTicket" type="button" onClick="clearcheckbox(); modalPopup('<liferay-ui:message key="OPEN_TICKETS" />',
						'<%=selectMasterTicketURL%>','1200','800','masterTidPopup');" class="search-icon-button">
						<i class="fa-solid fa-magnifying-glass gray-icon"></i>
					    </button>
					    </div>
					</div>
				</div>
				<div class="row pb-2">
					<div class="col-3">
						<input type=checkbox id="showHierarchy" value=1/>
						<alepo-core:message key="SHOW_HIERARCHY"/>
					</div>
					<div class="col-3">
						<a id="uniqueId" class="ml-2" onClick="javascript:showHierarchy();"><liferay-ui:message key="VIEW_HIERARCHY" /></a>
					</div>
					
				</div>
				<div class="row pb-2">
					<div class="col-12">
						<input type=checkbox id="makeIndividualTicket" value =1 />
						<alepo-core:message key="INDIVIDUAL_TICKET" />
					</div>
				</div>
			</div>
			<div class="col-md-12 pb-2 pt-1">
				<div class="service-divider">
				  <span><alepo-core:message key="TICKET_DETAILS"/></span>
				</div>
			</div>
			<div class="col-6">
				<div class="row pb-2">
					<div class="col-3">
						<label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /></label>
					</div>
					<div class="col-9">
						<%String categoryName_ = TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(ticketObj.getTtCategoryIndex()).getTtCategoryName(); %>
						<%=categoryName_%>
					</div>
				</div>
				<div class="row pb-2">
					<div class="col-3">
						<label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /></label>	
					</div>
					<div class="col-9">
						<%long subcatIndex = ticketObj.getTtSubCategoryIndex();
						String subCatName = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(subcatIndex).getTtSubcategoryName();%>
						<%=subCatName %>
					</div>
				</div>
				<div class="row pb-2">
					<div class="col-3">
						<label><liferay-ui:message key="PRIORITY_CONFIGVALUE" /></label>	
					</div>
					<div class="col-9">
					<%
						Map<String, String> priorityMap1 = ConfUtil.getInstance().getKeyValues("[TTpriority]", "Message.properties");
						Set<Map.Entry<String, String>> priorityValues1 = priorityMap1.entrySet();
						Iterator<Map.Entry<String, String>> priorityIterator1 = priorityValues1.iterator();
						while (priorityIterator1.hasNext())
						{
							Map.Entry<String, String> priorityEntry1 = priorityIterator1.next();
							if(priorityEntry1.getKey().equals(ticketObj.getPriority()+"")){
						%>
						<%=priorityEntry1.getValue()%>
						<%
						}}
						%>
					</div>
				</div>
				<div class="row pb-2">
					<div class="col-3">
						<label><liferay-ui:message key="SEVERITY_CONFIGVALUE" /></label>	
					</div>
					<div class="col-9">
						<%
						Map<String, String> severityMap1 = ConfUtil.getInstance().getKeyValues("[TTSeverity]", "Message.properties");
						Set<Map.Entry<String, String>> severityValues1 = severityMap1.entrySet();
						Iterator<Map.Entry<String, String>> severityIterator1 = severityValues1.iterator();
						while (severityIterator1.hasNext())
						{
							Map.Entry<String, String> severityEntry1 = severityIterator1.next();
							if(ticketObj.getSeverity().equals(severityEntry1.getKey())){
							%>
							<%=severityEntry1.getValue()%>
							<%
							}}
							%>
					</div>
				 </div>
			</div>
			<div class="col-6">
			<% if(ticketObj.getUserGroupIndex()!=0) {%>
				<div class="row pb-2">
					<div class="col-3">
						<label><liferay-ui:message key="DEPARTMENT_NAME" /></label>
					</div>
					<div class="col-9">
						<%long depIndex = ticketObj.getUserGroupIndex();
						String name = UserGroupLocalServiceUtil.getUserGroup(depIndex).getName(); %>
						<%=name %>
					</div>
				</div>
			<%}else{ %>
				<div class="row pb-2">
					<div class="col-3">
						<label><liferay-ui:message key="AFFILIATE_NAME" /></label></td>
					</div>
					<div class="col-9">
						<%long affIndex = ticketObj.getAssignedAffiliateIndex();
						String name = affIndex!=0?AffiliatesLocalServiceUtil.getAffiliates(affIndex).getAffiliateName():""; %>
						<%=name %>
					</div>
				</div>
			<%}%>
				<div class="row pb-2">
					<div class="col-3">
						<label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /></label>	
					</div>
					<div class="col-9">
						<%String ticketOwnerName = "Unassigned";
						if( !(ticketObj.getTicketOwner().equals("0"))&& !StringUtils.isEmpty(ticketObj.getTicketOwner())){
							User ticketOwnerUser = UserLocalServiceUtil.getUser(Long.parseLong(ticketObj.getTicketOwner()));
							ticketOwnerName = ticketOwnerUser.getScreenName();
						}%>
						<%=ticketOwnerName %>
					</div>
				</div>
				<div class="row pb-2">
					<div class="col-3">
						<label><liferay-ui:message key="STATUS_CONFIGVALUE" /></label>	
					</div>
					<div class="col-9">
						<%
						Map<String, String> statusMap1 = ConfUtil.getInstance().getKeyValues("[TTStatus]", "Message.properties");
						Set<Map.Entry<String, String>> statusValues1 = statusMap1.entrySet();
						Iterator<Map.Entry<String, String>> statusIterator1 = statusValues1.iterator();
						while (statusIterator1.hasNext())
						{
							Map.Entry<String, String> statusEntry1 = statusIterator1.next();
							if(Integer.parseInt(statusEntry1.getKey())==ticketObj.getStatus()){
						%>
						<%=statusEntry1.getValue()%>
						<%
						}}
						%>
					</div>
				</div>
				<div class="row pb-2">
					<div class="col-3">
						<label><liferay-ui:message key="TROUBLETICKETS_TICKETDUEDATE" /></label>	
					</div>
					<div class="col-9">
						<span id="dueDateLabel"><%=AjaxHelper.formatDate(ticketObj.getTicketDueDate() )%></span>
					</div>
				</div>	
			</div>
			<div class="col-md-12 pb-2 pt-1">
				<div class="service-divider">
				  <span><alepo-core:message key="ISSUE_SUMMARY"/></span>
				</div>
            </div>
            <div <%=getDisplay("synopsis")%> class="col-md-6 pb-2 px-4">
				<div class="row">
					<label><liferay-ui:message key="SYNOPSIS" /><%=getRequiredFont("synopsis")%></label>
				</div>
				<div class="row">
					<input name="<portlet:namespace/>synopsis" type="text" maxchars="255" value="<%=ticketObj.getSynopsis()%>" class="<%=getRequiredClass("synopsis")%>" <%=getDisabled("synopsis")%>/>
				</div>
            </div>
			<div <%=getDisplay("problemDescription")%> class="col-md-6 pb-2 px-4">
				<div class="row">
					<label><liferay-ui:message key="PROBLEM_DESCRIPTION" /><%=getRequiredFont("problemDescription")%></label>
				</div>
				<div class="row">
					<textarea name="<portlet:namespace/>problemDescription" maxchars="3500" class="<%=getRequiredClass("problemDescription")%>" <%=getDisabled("problemDescription")%>><%=ticketObj.getProblemDescription()%></textarea>
				</div>
            </div>
			<div class="col-md-12 pb-2">
				<div class="service-divider">
				  <span><alepo-core:message key="TICKET_ACTION"/></span>
				</div>
            </div>
			<div <%=getDisplay("ttCategoryIndex")%> class="col-md-6 px-4 pb-2">
				<div class="row">
					<label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /><font style="color:red">*</font></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>ttCategoryIndex"<%=getDisabled("ttCategoryIndex")%> class="required"></select>
					<div onmouseover="showdata(this);" class="tooltip">
						<liferay-ui:message key="_DEPARTMENT" />
						<span class="tooltiptext"></span>
					</div>
				</div>
            </div>
            <div class="col-md-6 pt-4 px-4" >
           		<div class="row">
              		<div class="tooltipTT" onmouseover="showdata(this);"><liferay-ui:message key="_DEPARTMENT" />
				 		<span class="tooltiptextTT"></span>
					</div>
           		</div>
         	</div>
			<div <%=getDisplay("ttSubCategoryIndex")%> class="col-md-6 pb-2 px-4">
				<div class="row">
					<label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /><font style="color:red">*</font></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>ttSubCategoryIndex" <%=getDisabled("ttSubCategoryIndex")%> class="required">
							<option value=''>-- Suggested Subcategories --</option>
					</select>
				</div>
			</div>
			<div <%=getDisplay("priority")%> class="col-md-6 pb-2 px-4">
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
							<option value="<%=priorityEntry.getKey()%>" <%=priorityEntry.getKey().equals(ticketObj.getPriority()+"") ? "selected" : ""%>><%=priorityEntry.getValue()%></option>
							<%
								}
							%>
					</select>
				</div>
			</div>
			<div <%=getDisplay("severity")%> class="col-md-6 pb-2 px-4">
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
							<option value="<%=severityEntry.getKey()%>" <%=ticketObj.getSeverity().equals(severityEntry.getKey()) ? "selected" : ""%>><%=severityEntry.getValue()%></option>
							<%
								}
							%>
					</select>
				</div>
			</div>
			<div class="col-md-6 pt-4 px-4">
				<div class="row">
					<label class="mr-3"><liferay-ui:message key="TICKET_BELONG_TO"/></label>
					<input <%=getDisplay("department")%> type="radio" class="mr-1" name="<portlet:namespace/>assignedTo" <%=ticketObj.getUserGroupIndex()!=0 ? "checked=checked" : "" %> value="Department">
					<div <%=getDisplay("department")%> class="mr-3"><liferay-ui:message key="Department"/></div>
					<input <%=getDisplay("affiliates")%> type="radio" class="mr-1" name="<portlet:namespace/>assignedTo"  <%= ticketObj.getAssignedAffiliateIndex()!=0 ? "checked=checked" : "" %> value="Affiliate">
					<div <%=getDisplay("affiliates")%> class="mr-3"><liferay-ui:message key="Affiliate"/></div>
				</div>
			</div>
			<div <%=getDisplay("department")%> class="col-md-6 pb-2 px-4">
				<div class="row">
					<label><liferay-ui:message key="DEPARTMENT_NAME" /></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>userGroupIndex" class="" <%=getDisabled("userGroupIndex")%>></select>
				</div>
			</div>
			<div <%=getDisplay("affiliates")%> class="col-md-6 pb-2 px-4">
				<div class="row">
					<label><liferay-ui:message key="AFFILIATE" /><%=getRequiredFont("affiliates")%></label>
				</div>
				<div class="row">
				    <div class="search-input-container">
					<input name="<portlet:namespace/>assignedAffiliateName"  readonly type="text" class="" value="<%=assignedAffiliateName%>">
					<button id="affiliate-assign-search" type="button" <%=getDisabled("affiliates")%> 
               			onClick="modalPopup('<liferay-ui:message key="SELECT_AFFILIATE" />','<%=selectAffiliateURL%>','800','800','affiliatePopup');" 
               			class="search-icon-button">
							<i class="fa-solid fa-magnifying-glass gray-icon"></i>
					</button>
					</div>
					<input type="hidden" name="<portlet:namespace/>assignedAffiliateIndex" value="<%=ticketObj.getAssignedAffiliateIndex()%>">
				</div>
			</div>
			<div <%=getDisplay("ticketOwner")%> class="col-md-6 pb-2 px-4">
				<div class="row">
					<label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /><%=getRequiredFont("ticketOwner")%></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>ticketOwner" class="<%=getRequiredClass("ticketOwner")%>"></select>
				</div>
			</div>
			<div <%=getDisplay("status")%> class="col-md-6 pb-2 px-4">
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
							<option value="<%=statusEntry.getKey()%>" <%= Integer.parseInt(statusEntry.getKey())==ticketObj.getStatus() ? "selected" : ""%>><%=statusEntry.getValue()%></option>
							<%
								}
							%>
						</select>
				</div>
			</div>
			<div class="col-md-12 pb-2 pt-1">
				<div class="service-divider">
				  <span><alepo-core:message key="NOTES"/></span>
				</div>
			</div>
			<div class="col-md-12">
					<div id="alepo-liferay-tabs">
						<liferay-ui:tabs names="EXTERNAL_NOTES,INTERNAL_NOTES" value="<%=selectedTab%>" refresh="false">
						 <div id="EXTERNAL_NOTES" <%=getDisplay("externalnotes")%>>
							<liferay-ui:section>	
								<div class="row px-3">
            						<div class="col-md-12 pt-1 pl-0 pb-2">
               							<div class="row">
               								<div class="col-6">
               									<select id="selectExternal"></select>
               								</div>
               								<div class="col-2 pt-2 px-4 ml-1">
               									<input type="checkbox" checked="checked" id="appendExternal"><liferay-ui:message key="APPEND" />
               								</div>
               								<div class="col-3 pt-2">
               									<a name="ExternalHistory" href="javascript:;;" onclick="viewNotes('EXTERNAL_NOTES');">(View History)</a>
               								</div>
               							</div>
            						</div>
            						<div class="col-md-6 pb-3 pr-3">
               							<div class="row mr-1">
               								<textarea name="<portlet:namespace/>externalComments" class="" value=""><%=ticketObj.getExternalComments()%></textarea>
               							</div>
            						</div>
            						<div class="col-md-6 pb-2 pt-2 px-3">
										<label><a href="javascript:;;" onclick="$('#collapseTTAttachment').collapse('show');">(<liferay-ui:message key="VIEW_ATTACHMENTS"/>)</a>
										<a href="javascript:;;" onclick="addAttachments();oTableAttachments.draw(true);">(<liferay-ui:message key="ADD_ATTACHMENTS"/>)</a></label>
            						</div>
         						</div>
							</liferay-ui:section>
						</div>	
						<div id="INTERNAL_NOTES" <%=getDisplay("internalnotes")%>>
							<liferay-ui:section>
								<div class="row px-3">
            						<div class="col-md-12 pt-1 pl-0 pb-2">
               							<div class="row">
               								<div class="col-6">
               									<select id="selectInternal"></select>
               								</div>
               								<div class="col-2 pt-2 px-4 ml-1">
               									<input type="checkbox" id="appendInternal"><liferay-ui:message key="APPEND" />
               								</div>
               								<div class="col-3 pt-2">
               									<a name="InternalHistory" href="javascript:;;" onclick="viewNotes('INTERNAL_NOTES');">(View History)</a>
               								</div>
               							</div>
            						</div>
            						<div class="col-md-6 pb-3 pr-3">
               							<div class="row mr-1">
											<textarea name="<portlet:namespace/>internalComments" class="" value=""><%=ticketObj.getInternalComments()%></textarea>	
               							</div>
            						</div>
            						<div class="col-md-6 pb-2 pt-2 px-3">
										<label><a href="javascript:;;" onclick="$('#collapseTTAttachment').collapse('show');">(<liferay-ui:message key="VIEW_ATTACHMENTS"/>)</a>
										<a href="javascript:;;" onclick="addAttachments();oTableAttachments.draw(true);">(<liferay-ui:message key="ADD_ATTACHMENTS"/>)</a></label>
            						</div>
         						</div>
							</liferay-ui:section>
						  </div>		
						</liferay-ui:tabs>
					</div>
			</div>
			<div class="col-md-12 pb-2 pt-1 px-4">
         		<div class="row">
         			<div class="service-divider subcategoryaddtionals" id="subcategoryaddtionals">
					  <span><alepo-core:message key="SUB_CATEGORY_ADDITIONAL_DETAILS"/></span>
					  <input name="<portlet:namespace/>additionalDetails"  type="hidden"  value="<%=ticketObj.getAdditionalDetails()%>"  />
					</div>					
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
         	<div class="col-md-12 pb-2 pt-1">
         		<div class="service-divider">
				  <span><alepo-core:message key="ADDITIONAL_DETAILS"/></span>
				</div>
         	</div>
         	<div class="col-md-12 px-0">
         		<customfields:customfields entity="TroubleTickets" recordId="<%=String.valueOf(ticketObj.getTroubleTicketIndex())%>" />
         	</div>
		</div>
     </div>
      <div class="actions alepo-card-footer mx-2">
	  	<%if(isShowable("update")){ %>
			<button class="save-button"  type="submit" onclick="subAdditonalFields()"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="UPDATE" />
			</button>
		<% }%>
		<button class="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon btn-outline-icon"></i><liferay-ui:message key='RESET'/>
		</button>
		<button class="cancel-button" type="button" onclick="redirectToPage();"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
		</button>
      </div>
   </form>
