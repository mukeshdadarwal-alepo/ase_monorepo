
<%@ include file="../init.jsp" %>
<%@ include file="../js/portlet_js.jsp" %>






















<%
    Long recId = ParamUtil.getLong(request, "recId");
    int userIndex = ParamUtil.getInteger(request, "userIndex");
    long affiliateIndex = ParamUtil.getInteger(request, "affiliateIndex");
    String affiliateName=ParamUtil.getString(request, "affiliateName");
    TroubleTickets ticketObj = TroubleTicketsLocalServiceUtil.createTroubleTickets(0L);
    ticketObj.setSubscriberIndex(userIndex);
    ticketObj.setAffiliateIndex(affiliateIndex);
    ticketObj.setCreatedBy(user.getScreenName());
    boolean newTicket = true;
    int escalationLevel = 0;
	Date createDate = null;
	int orgStatus = -1;
	Integer tCount = 0;
	try
	{
	    if(recId>0){
		    ticketObj = TroubleTicketsLocalServiceUtil.getTroubleTickets(recId);
		    request.setAttribute(TroubleTickets.class.getName(), ticketObj);
		    actionURL.setParameter("CMD", "updateTroubleTicket");
			createDate = ticketObj.getCreateDate();
		    newTicket = false;
		    escalationLevel = AppliedEscalationRuleLocalServiceUtil.getAppliedEscalationRuleCount(ticketObj.getTroubleTicketIndex());
			orgStatus = ticketObj.getStatus();
			
			String ticketCountQuery = SqlQueriesUtil.getInstance().getQuery("troubleticket.list");
			ticketCountQuery = ticketCountQuery.replace("SELECT_CLAUSE", "count(*)");
			String whereClause = "MASTERTICKETID = " + recId;
			ticketCountQuery = ticketCountQuery.replace("WHERE_CLAUSE", whereClause);
			List<Object> ticketCount = (List) CustomQueryLocalServiceUtil.queryResultSet(ticketCountQuery, 0, 10);
			String countString = String.valueOf(ticketCount.get(0));
			tCount = Integer.valueOf(countString);
	    }else{
	        //ticketObj.setTroubleTicketIndex(CounterLocalServiceUtil.increment(TroubleTickets.class.getName()));
	        actionURL.setParameter("CMD", "addTroubleTicket");
	    }
	}
	catch (Exception e)
	{
	    log("", e);
        actionURL.setParameter("CMD", "addTroubleTicket");
	}
    actionURL.setParameter("ENTITY", TroubleTickets.class.getName());
    //
    TTStandardReply troubleTicketReplyList = null;
    List<Object> ttObj = null;
	com.liferay.portal.kernel.dao.orm.Order defaultOrderCategory = OrderFactoryUtil.asc("ttCategoryIndex");
	DynamicQuery queryCategory = TroubleTicketCategoryLocalServiceUtil.dynamicQuery().addOrder(defaultOrderCategory);
	List<Object> categoryList = TroubleTicketCategoryLocalServiceUtil.dynamicQuery(queryCategory);
    long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket");
    long customerDetailsPlidVal = plidVal;
    long troubleTicketPlidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket");
    Map<String, String> templateMap = ConfUtil.getInstance().getConfiguration("admin", "", "TroubleTickets");
    String[] select = new String[]{};
    if(!templateMap.isEmpty()){
        select = templateMap.get("USERTEMPLATE").split(",");
    }
	
	    
    PortletURL ticketHierarchyURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    ticketHierarchyURL.setWindowState(LiferayWindowState.POP_UP);
    ticketHierarchyURL.setParameter("mvcPath","/troubleticket/ticketHierarchy.jsp");
 	ticketHierarchyURL.setParameter("CMD","ticketHierarchy");
	ticketHierarchyURL.setParameter("troubleTicketIndex","ticketIndex");
    
	
    PortletURL lockDetailsURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    lockDetailsURL.setWindowState(LiferayWindowState.POP_UP);
 	lockDetailsURL.setParameter("CMD","getLockDetails");
	lockDetailsURL.setParameter("troubleTicketIndex",recId+"");
	lockDetailsURL.setParameter("entity",TroubleTickets.class.getName());
	
	renderURL.setParameter("mvcPath","/troubleticket/user_popup.jsp"); 
	renderURL.setParameter("CMD","user");
	renderURL.setParameter("ENABLE_MBQ_QUERY","false");
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL renderAffiliateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderAffiliateURL.setParameter("mvcPath","/troubleticket/affiliates_popup.jsp"); 
	renderAffiliateURL.setParameter("CMD","affiliates");
	renderAffiliateURL.setWindowState(LiferayWindowState.POP_UP);
	
	String userIdFrom=request.getParameter("userID");
	SubscriberDetail subscriberDetail=null;
	String values[]=new String[5];
	
	String userId360=null;
	if( userIdFrom !=null && !userIdFrom.equals("")){
		Subscriber user360 = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIdFrom));
		 userId360=user360.getSubscriberId();
		 subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userIdFrom));
		 values[0]=subscriberDetail.getFirstName()!=null?subscriberDetail.getFirstName():"";
		 values[1]=subscriberDetail.getLastName()!=null?subscriberDetail.getLastName():"";
		 values[2]=subscriberDetail.getPhoneHome()!=null?subscriberDetail.getPhoneHome():"";
		 values[3]=subscriberDetail.getPhoneWork()!=null?subscriberDetail.getPhoneWork():"";
		 values[4]=subscriberDetail.getEmail()!=null?subscriberDetail.getEmail():"";
		
	}
	PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	createURL.setParameter("mvcPath","/troubleticket/view.jsp");
	createURL.setWindowState(WindowState.NORMAL);
	createURL.setParameter("CMD","view");
    String from360 = "";
    if(request.getParameter("from360") != null)
    {
    	from360= request.getParameter("from360");
    }
    String fromAffiliate360 = null;
    if(request.getParameter("fromAffiliate360") != null)
    {
    	fromAffiliate360= request.getParameter("fromAffiliate360");
    }
	  String selectedTab = "EXTERNAL_NOTES";
	   if(!isShowable("externalnotes"))
	   {selectedTab = "INTERNAL_NOTES";}
	   String userId = "";
		
		try
		{
		    Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber((long) ticketObj.getSubscriberIndex());
		    userId = subscriber.getSubscriberId();
		    Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates((long) ticketObj.getAffiliateIndex());
		    affiliateName = affiliate.getAffiliateName();
		}
		catch (Exception e)
		{}
%>
<style>
.tooltip {
  position: relative;
  display: inline-block;
  border-bottom: 1px dotted black;
}

.tooltip .tooltiptext {
  visibility: hidden;
  width: 120px;
  background-color: #555;
  color: #fff;
  text-align: center;
  border-radius: 6px;
  padding: 7px 0;
  position: absolute;
  z-index: 1;
  bottom: 125%;
  left: 50%;
  margin-left: -60px;
  opacity: 0;
   word-wrap: break-word;
  transition: opacity 0.3s;
}

.tooltip .tooltiptext::after {
  content: "";
  position: absolute;
  top: 100%;
  left: 50%;
  margin-left: -5px;
  border-width: 5px;
  border-style: solid;
  border-color: #555 transparent transparent transparent;
}

.tooltip:hover .tooltiptext {
  visibility: visible;
  opacity: 1;
}
</style>
<script type="text/javascript">
	var Dept_Map = new Map();
	var deptInfoTooltip = "";
	var JSONObject = null;
	function showdata(){
		 $('.tooltiptext').remove();
		   var index = $("select[name=_troubleticket_WAR_troubleticket_ttCategoryIndex]").val();
           var dataToshow =  Dept_Map.get(index);
		  deptInfoTooltip=dataToshow;
		 
		  $('.tooltip').append("<span class='tooltiptext'>"+dataToshow+"</span>");
		}
	var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
	jQuery(document).ready(function() {
		
			<%if (!newTicket){%>
	 var externalNotesVisibility =	document.getElementById("EXTERNAL_NOTES").style.display;
	 var internalNotesVisibility = document.getElementById("INTERNAL_NOTES").style.display;
		  if(externalNotesVisibility == "none")
		  {
      	  $("li.first").css("display","none");
			}
		 if(internalNotesVisibility == "none")
		  { $("li.last").css("display","none");}
	      if(externalNotesVisibility == "none" && internalNotesVisibility == "none")
		  {
			  $(".ui-tabs").css("display","none");
		  }
			<%}%>
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		jQuery( "#accordion" ).accordion({header: 'h5',autoHeight: false});
		makeAjaxSubmit('alepo-troubleticket-fm', false, true);
		setUserDetails(troubleTicketPlid);
		<%if (!newTicket){%>
			$('#alepo-troubleticket-fm').find('input, textarea, button, select').attr('disabled','disabled');
			$('.attachments').find('textarea, select').attr('disabled','disabled');
			$('.lockButton').css('visibility','');
			$('.lockButton').removeAttr('disabled');
			$('.cancel-button').removeAttr('disabled');
		<%}%>
		<%if(newTicket){%>
   			var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val();
			var userId360= <%=userId360%>;
			var fromAffiliate360 = <%=fromAffiliate360%>;
			if(userId360 == null  && fromAffiliate360 == null )
			{
			  var tRaisedFor = "Customer";
  		      setCategory(troubleTicketPlid,ttType,null,null,tRaisedFor);
			}
  		<%}else{%>
		
  			setCategory(troubleTicketPlid,'<%=ticketObj.getTroubleTicketType()%>','<%=ticketObj.getTtCategoryIndex()%>','<%=TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(ticketObj.getTtCategoryIndex()).getTtCategoryName()%>','<%=ticketObj.getRaisedFor()%>');
  			JSONObject = setSubcategory(troubleTicketPlid,true,'<%=ticketObj.getTtCategoryIndex()%>','<%=ticketObj.getAdditionalDetails()%>','<%=ticketObj.getRaisedFor()%>');
  		 <%}%>
		$('[name=<portlet:namespace/>ttCategoryIndex]').change(function (){
			<%if (!newTicket){%>
				JSONObject = setSubcategory(troubleTicketPlid,true,$('[name=<portlet:namespace/>ttCategoryIndex]').val(),null,'<%=ticketObj.getRaisedFor()%>');
				$('[name=<portlet:namespace/>userGroupIndex]').removeAttr('disabled');
			<%}else {%>
				JSONObject = setSubcategory(troubleTicketPlid,false,null,null,$('[name=<portlet:namespace/>raisedFor]').val());
			<%}%>
		});
		$('[name=<portlet:namespace/>ttSubCategoryIndex]').change(function(){
			<%if (!newTicket){%>
				subcategoryOnChange(troubleTicketPlid,JSONObject,true,JSONObject,'<%=ticketObj.getAdditionalDetails()%>','<%=ticketObj.getTtSubCategoryIndex()%>');
			<%}else {%>
				subcategoryOnChange(troubleTicketPlid,JSONObject,false,null);
			<%}%>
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
		
	});
	
	
	function raisedForFn(raisedForValue){
		
	}
	
	function updateHistoryList(data){
		$('.response').remove();
		reload(troubleTicketPlid ,'<%=from360%>');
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
	$().ready(function(){
		var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
		var userId360="<%=userId360%>";
		var userindex360="<%=userIdFrom%>";
		
	    	if(userId360!="" && userId360 !='null'){
			
	    		$(".demo").hide();
				$("[name=<portlet:namespace/>subscriberIndex]").val(userindex360);
	    	}else{
	    		$(".demo").show();
	    		$("#usersInfo").hide();
	    	}
	    	setUserDetails(troubleTicketPlid);
	});
	
	function renderURLfun() {	
		var url = "";
		if("<%=from360%>" == "true")
		{
			var userindex360 = $('[name=<portlet:namespace/>subscriberIndex]').val();
			var userId360= $('[name=<portlet:namespace/>customerName]').val();
			if(userindex360 != null && userId360 != null)
			{
				<% String pName = "customerview_WAR_subscribermanagement";
				long plidValcustomerview = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement");
		        PortletURL pUsersURL = new PortletURLImpl(request, pName, plidValcustomerview, PortletRequest.RENDER_PHASE);
		        pUsersURL.setWindowState(WindowState.NORMAL);
		        pUsersURL.setParameter("mvcPath", "/ase/customerview_action");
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
			<% String apName = "affiliates_WAR_resellermanagement";
			long plidValaffilaiteView = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement");
	        PortletURL afPUsersURL = new PortletURLImpl(request, apName, plidValaffilaiteView, PortletRequest.RENDER_PHASE);
	        afPUsersURL.setWindowState(WindowState.NORMAL);
	        afPUsersURL.setParameter("mvcPath", "/affiliates/affiliates_form.jsp");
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
	function onSuccessExecute(data)
 	{
		if(data.statusText && data.statusText==="Attachment uploaded successfully"){
		}else{
		   renderURLfun();	
		}

 	}
	
	$('#makeIndividualTicket').click(function(){

    if($(this).is(':checked')){
        //disable the submit button.
        $('#search-button').attr("disabled", true);
document.getElementById("uniqueId").style.visibility="hidden";
		document.getElementById("masterTid").value="0";
    } else{
        //If it is not checked, Enable the button.
        $('#search-button').attr("disabled", false);
		document.getElementById("masterTid").value="";

    }
});



$("#showHierarchy").click(function () {
  if ($(this).is(":checked")) {
    if (
      "" != document.getElementById("masterTid").value &&
      document.getElementById("masterTid").value >= 0
    ) {
      document.getElementById("uniqueId").style.visibility = "visible";
    } else {
      document.getElementById("uniqueId").style.visibility = "hidden";
    }
  } else {
    if (
      "" != document.getElementById("masterTid").value &&
      document.getElementById("masterTid").value >= 0
    ) {
      document.getElementById("uniqueId").style.visibility = "hidden";
    } else {
      document.getElementById("uniqueId").style.visibility = "visible";
    }
  }
});

function onclickFunction()
{
	var ticketHierarchyURL='<%=ticketHierarchyURL%>';
	if(document.getElementById("masterTid").value != "0")
		ticketHierarchyURL = ticketHierarchyURL.replace('ticketIndex', document.getElementById("masterTid").value);
	else 
		ticketHierarchyURL = ticketHierarchyURL.replace('ticketIndex', '<%=ticketObj.getTroubleTicketIndex()%>');
	modalPopup('View Hierarchy', ticketHierarchyURL);	
}


function showViewHierarchyForNewTicket(){
	if(document.getElementById("masterTid").value =="0"){
	document.getElementById("uniqueId").style.visibility="visible";
 document.getElementById("makeIndividualTicket").checked = false;
}
}

function showViewHierarchyForIndividualTicket(){
	if(document.getElementById("masterTid").value =="0"){
	document.getElementById("uniqueId").style.visibility="visible";
	document.getElementById("makeIndividualTicket").checked = true;
}
}
function clearcheckbox(){
	<%if (!newTicket) {%>
		document.getElementById("showHierarchy").checked=false;
		document.getElementById("uniqueId").style.visibility="hidden";
	<%}%>
}

</script>
<script type="text/javascript">
	jQuery(document).ready(function() {
		
			var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
			var categoryIndex= $('[name=<portlet:namespace/>ttCategoryIndex]').val()
			var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val();
	   <%if (newTicket) {%>
	   $(".subcategoryaddtionals").hide();
	   $('[name=<portlet:namespace/>raisedFor]').val("Customer");
		$(".affilaiteSelection").css("display","none");
		$(".leadSelection").css("display","none");
		$('#affiliate-assign-search').hide();
		$('[name=<portlet:namespace/>assignedAffiliateName]').attr("readOnly",true);
		$('[name=<portlet:namespace/>assignedAffiliateIndex]').val("");
		$('[name=<portlet:namespace/>userGroupIndex]').addClass("required");
			<%if(fromAffiliate360!=null) {%>
	    		$(".customerSelection").css("display","none");
	    		$(".affilaiteSelection").show();
	    		$(".raisedForSelction").css("display","none");
	    		$("#affiliate-search").hide();
	    		$('[name=<portlet:namespace/>raisedFor]').val("Affiliate");
				$('[name=<portlet:namespace/>ttCategoryIndex]').empty();
				setCategory(troubleTicketPlid,ttType,null,null,$('[name=<portlet:namespace/>raisedFor]').val());
				setSubcategory(troubleTicketPlid,true,categoryIndex,null,$('[name=<portlet:namespace/>raisedFor]').val());
			<%}%>
			<%if(userId360!=null) {%>
				$(".raisedForSelction").css("display","none");
				$('[name=<portlet:namespace/>raisedFor]').val("Customer");
				setCategory(troubleTicketPlid,ttType,null,null,$('[name=<portlet:namespace/>raisedFor]').val());
				setSubcategory(troubleTicketPlid,true,categoryIndex,null,$('[name=<portlet:namespace/>raisedFor]').val());
	        <%}%>
			
		<%}else{if(ticketObj.getRaisedFor().equals("Customer")){%>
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
		<%}}%>
			
		  
		makeAjaxSubmit('alepo-troubleticket-fm', false, true);
		
		$('.customfieldstable td').each(function(){
			$(this).removeAttr("width");
		});
		$('.customfieldstable label').each(function () { 
			$(this).parents("tr:first").attr("width","53%");
			$(this).parents("td:first").attr("width","26%");
			
		});
		$('.customfieldstable table').each(function () { 
			$(this).parents("td:first").attr("width","50%");
			
		});
		$('[name=<portlet:namespace/>raisedFor]').change(function(){
			var selectedValue =$(this).val();
			var troubleTicketPlid = '<%=troubleTicketPlidVal%>';
			var categoryIndex= $('[name=<portlet:namespace/>ttCategoryIndex]').val()
			var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val();
			JSONObject = setSubcategory(troubleTicketPlid,true,categoryIndex,null,selectedValue);
			if(selectedValue=="Affiliate"){
				$("[name=<portlet:namespace/>customerName]").attr('readonly', false)
				$("[name=<portlet:namespace/>customerName]").val("");
				$("[name=<portlet:namespace/>subscriberIndex]").val("");
				$(".customerSelection").hide();
				$(".affilaiteSelection").css("display","table-cell");
				$("[name=<portlet:namespace/>affiliateName]").attr('readonly', true);
				$('[name=<portlet:namespace/>mobile]').val("");
				$(".leadSelection").hide();
				setCategory(troubleTicketPlid,ttType,null,null,selectedValue);
				
			   
			}else if(selectedValue=="Customer"){
				$("#user-search").show();
				$("[name=<portlet:namespace/>customerName]").show();
				$("[name=<portlet:namespace/>customerName]").attr('readonly', true)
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
				<%if(!newTicket){%>
					$('[name=<portlet:namespace/>userGroupIndex]').empty();
					$('[name=<portlet:namespace/>userGroupIndex]').val(0);
					$("[name=<portlet:namespace/>ticketOwner]").empty();
				<%}else{%>
					$('[name=<portlet:namespace/>userGroupIndex]').empty();
				<%}%>

				$('[name=<portlet:namespace/>userGroupIndex]').val(0);
				$('[name=<portlet:namespace/>userGroupIndex] option:not(:selected)').attr('disabled', true);
			    	$('[name=<portlet:namespace/>assignedAffiliateName]').attr("readOnly",false)
			    	$('#affiliate-assign-search').show();
			    	$('[name=<portlet:namespace/>assignedAffiliateName]').addClass("required");
			    	$('[name=<portlet:namespace/>userGroupIndex]').removeClass("required");
			    
			}else{

				<%if(!newTicket){%>
					$("[name=<portlet:namespace/>ticketOwner]").empty();
					JSONObject=setSubcategory(troubleTicketPlid,true,categoryIndex,null,"Customer");
				<%}else{%>
					JSONObject=setSubcategory(troubleTicketPlid,false,null,null,$('[name=<portlet:namespace/>raisedFor]').val());
				<%}%>
				
				$('[name=<portlet:namespace/>userGroupIndex] option:not(:selected)').attr('disabled', false);	
				$('[name=<portlet:namespace/>userGroupIndex]').addClass("required");
				$('[name=<portlet:namespace/>assignedAffiliateName]').removeClass("required");
				$('#affiliate-assign-search').hide();
				$('[name=<portlet:namespace/>assignedAffiliateName]').val("");
				$('[name=<portlet:namespace/>assignedAffiliateName]').attr("readOnly",true)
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
		  <%if (!newTicket) {%>
			viewConfirmationPopup();
		  <%}%>
		});
		

		<%if (!newTicket) {%>
			showViewHierarchyForIndividualTicket();
	   <%}%>
	   
	   <%if (newTicket) {%>
	   showViewHierarchyForNewTicket();
	    <%}%>
	  document.getElementById("uniqueId").style.visibility="hidden";
	});
	
	function viewConfirmationPopup(){
		var orgStatus = <%=orgStatus%>;
		var curStatus = $('[name=<portlet:namespace/>status]').val(); 
		var tCount = <%=tCount%>;
		if(orgStatus != -1 && orgStatus != curStatus && tCount > 0) {
		modalPopup('<liferay-ui:message key="UPDATE_TICKET_STATUS"/>', '<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=troubleTicketPlidVal%>" 
				portletName="troubleticket_WAR_troubleticket">
				<liferay-portlet:param name="mvcPath" value="/troubleticket/confirm_child_statusUpdate_popup.jsp" />
				<liferay-portlet:param name="CMD" value="confirmationpopup" />
				<liferay-portlet:param name="popupMode" value="true"/>
				<liferay-portlet:param name="mbrTickets" value="<%=recId.toString()%>"/>
				<liferay-portlet:param name="updateChild" value="[name=_troubleticket_WAR_troubleticket_updateChild]"/>
				</liferay-portlet:renderURL >');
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
        for(var i=0;i<rCount0;i++){
            var jsonObj = {};
            jsonObj[subcateoryfields0.rows[i].cells[1].getElementsByTagName('input')[0].name]= subcateoryfields0.rows[i].cells[1].getElementsByTagName('input')[0].value;
            additionalDetails.push(jsonObj);
          }
        var subcateoryfields1 = document.getElementById('subcateoryfields_1');  
 		var rCount1 = subcateoryfields1.rows.length;
 		for(var i=0;i<rCount1;i++){
            var jsonObj = {};
            jsonObj[subcateoryfields1.rows[i].cells[1].getElementsByTagName('input')[0].name]= subcateoryfields1.rows[i].cells[1].getElementsByTagName('input')[0].value;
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
<style>
.ui-tabs{
	width: 78%;
}
</style>
<div id="troubleTicketDiv" class="ui-dialog-container">
<div id="accordion">
<br/>
<legend><liferay-ui:message key="TROUBLE_TICKET_INFORMATION" /><legend>
<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="TROUBLE_TICKET_INFORMATION"/></a></h5>
<div>
<fieldset>
```html
<div class="card">
    <form id="alepo-troubleticket-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" class="crudform">
        <input type="hidden" name="<portlet:namespace/>troubleTicketIndex" value="<%=ticketObj.getTroubleTicketIndex()%>"/>
        <input type="hidden" name="<portlet:namespace/>oldStatus" value="<%=ticketObj.getStatus()%>"/>
        <input type="hidden" name="<portlet:namespace/>ticketDueDate" value="<%=AjaxHelper.formatDate(ticketObj.getTicketDueDate())%>"/>
        <input type="hidden" name="<portlet:namespace/>lastUpdatedFromIP" value="<%=PortalUtil.getHttpServletRequest(renderRequest).getRemoteAddr()%>"/>
        <input type="hidden" name="<portlet:namespace/>updateChildrenStatus" value="0"/>
        <input type="hidden" name="<portlet:namespace/>updateChild"/>
        <input type="hidden" name="IsMbr" id="IsMbr" value=""/>
        <%if (!newTicket) {%>
        <input type="hidden" name="<portlet:namespace/>ticketDueDateSecond" value="<%=createDate.getTime()%>"/>
        <div class="lockAlertBox">
            <div align="left" <%=getDisplay("acquireLockButton")%>>
                <input type="button" class="lockButton" value="<liferay-ui:message key="ACQUIRE_LOCK_BUTTON"/>" onclick="getLockStatus('<%=lockDetailsURL%>')">
            </div>
            <div class="lockAlert" align="left"></div>
        </div>
        <%}%>
        <div class="alepo-card-body">
            <h4 class="alepo-card-header generic-text-color"><legend content></h4>
            <div class="row px-4 taglib-search-iterator">
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <div valign="top">
                            <div class="row px-4 taglib-search-iterator">
                                <% if (!newTicket) { %>
                                <div class="col-md-6 pb-2">
                                    <div class="row" <%=getDisplay("ticketType")%>>
                                        <label><liferay-ui:message key="TROUBLE_TICKET_TYPE"/></label>
                                    </div>
                                    <div class="row" <%=getDisplay("ticketType")%>>
                                        <%=ticketObj.getTroubleTicketType()%>
                                        <input type="hidden" name="<portlet:namespace/>troubleTicketType" value="<%=ticketObj.getTroubleTicketType()%>">
                                    </div>
                                </div>
                                <!-- Additional <div> elements representing <tr> and <td> tags with their respective classes and content -->
                                <!-- ... -->
                                <%}%>
                            </div>
                            <div class="row px-4 taglib-search-iterator">
                                <%if (newTicket) {%>
                                <!-- <div> elements representing <tr> and <td> tags with their respective classes and content for newTicket -->
                                <!-- ... -->
                                <%}else {%>
                                <!-- <div> elements representing <tr> and <td> tags with their respective classes and content for else condition -->
                                <!-- ... -->
                                <%}}%>
                                <div class="col-md-6 pb-2">
                                    <div class="row" <%=getDisplay("masterTicketId")%>>
                                        <label><liferay-ui:message key="MASTER_TICKET_ID"/><%=getRequiredFont("masterTicketId")%></label>
                                    </div>
                                    <div class="row" <%=getDisplay("masterTicketId")%>>
                                        <input id="masterTid" type="text" name="<portlet:namespace/>masterTicketId" readonly="readonly" value="<%=(ticketObj.getMasterTicketId() == null) ? "" : ticketObj.getMasterTicketId()%>" class="<%=getRequiredClass("masterTicketId")%>" <%=getDisabled("masterTicketId")%>>
                                        <input id="search-button" type="button" value="&nbsp;" onclick="clearcheckbox(); modalPopup('<liferay-ui:message key="OPEN_TICKETS"/>', '<portlet:renderURL windowState="<%= LiferayWindowState.POP_UP.toString() %>"><portlet:param name="mvcPath" value="/troubleticket/masterTicket_popup.jsp"/><portlet:param name="CMD" value="masterTicket"/><portlet:param name="TroubleTicketIndex" value="<%=String.valueOf(ticketObj.getTroubleTicketIndex())%>"/></portlet:renderURL>');">
                                    </div>
                                    <!-- Additional <div> elements representing <tr> and <td> tags with their respective classes and content -->
                                    <!-- ... -->
                                </div>
                                <div class="col-md-6 pb-2">
                                    <div class="row">
                                        <alepo-core:span>
                                            <a id="uniqueId" style="color:#0080C0" onClick="javascript:onclickFunction();">
                                                <liferay-ui:message key="VIEW_HIERARCHY"/>
                                            </a>
                                        </alepo-core:span>
                                    </div>
                                </div>
                                <!-- Additional <div> elements representing <tr> and <td> tags with their respective classes and content -->
                                <!-- ... -->
                                <%if(!newTicket){%>
                                <div class="col-md-6 pb-2">
                                    <div class="row"></div>
                                    <div class="row"></div>
                                    <div class="row">
                                        <label style="float:right">
                                            <alepo-core:message key="Show_Hierarchy"/>
                                        </label>
                                    </div>
                                    <div class="row">
                                        <!-- Content for the last <td> -->
                                    </div>
                                </div>
                                <%}%>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="alepo-card-footer p-3 mx-2 actions">
            <!-- Content for the actions div -->
        </div>
    </form>
</div>
``````html
<div class="card">
	<div class="alepo-card-body">
		<input type=checkbox id="showHierarchy" value=1/>
		</div>
		</div>
		<%}%>
		
		<div class="col-md-6 pb-2">
			<div class="row"></div>
			<div class="row"></div>
			<div class="row">
				<label>
					<alepo-core:message key="INDIVIDUAL_TICKET" />
				</label>
			</div>
			<div class="row">
				<input type=checkbox id="makeIndividualTicket" value =1 />
			</div>
		</div>

		<div class="col-md-6 pb-2">
	
<%	if (!newTicket) {	
		if(escalationLevel > 0) {%>	
			<div <%=getDisplay("escalationLevel")%> class="col-md-6 pb-2">
				<div class="row">
					<label><liferay-ui:message key="ESCALATION_LEVEL" /><%=getRequiredFont("escalationLevel")%></label>
				</div>
				<div class="row">
					<label style="font-weight:BOLD;color:RED;font-size:14px;text-align:left;"><%=String.valueOf(escalationLevel)%></label>
				</div>
				<div class="row">
					&nbsp;
				</div>
				<div class="row">
					&nbsp;
				</div>
			</div>
<%  	}
	} %>
		</div>
		</div>
		</div>
	<br/>
	
<%
   if (!newTicket)
    {%>
		<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="TICKET_DETAILS" /></label></a>
		<br/>
		<div class="row px-4 taglib-search-iterator">
			<div class="col-md-6 pb-2">
				<div class="row px-4 taglib-search-iterator">
					<div class="col-md-6 pb-2">
						<div class="row"><label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /></label></div>
						<div class="row">
							<%String categoryName_ = TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(ticketObj.getTtCategoryIndex()).getTtCategoryName(); %>
							<%=categoryName_%>
						</div>
						<% if(ticketObj.getUserGroupIndex()!=0) {%>
						<div class="row">
							<label><liferay-ui:message key="DEPARTMENT_NAME" /></label></div>
						<div class="row">
							<%long depIndex = ticketObj.getUserGroupIndex();
								String name = UserGroupLocalServiceUtil.getUserGroup(depIndex).getName(); %>
								<%=name %>
						</div>
						<%}else{ %>
						<div class="row">
							<label><liferay-ui:message key="AFFILIATE_NAME" /></label></div>
						<div class="row">
							<%long affIndex = ticketObj.getAssignedAffiliateIndex();
							String name = affIndex!=0?AffiliatesLocalServiceUtil.getAffiliates(affIndex).getAffiliateName():""; %>
							<%=name %>
						</div>
						<%}%>
					</div>
					<div class="col-md-6 pb-2">
						<div class="row">
							<label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /></label></div>
						<div class="row">
							<%	long subcatIndex = ticketObj.getTtSubCategoryIndex();
								String subCatName = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(subcatIndex).getTtSubcategoryName();%>
							 <%=subCatName %>
						</div>
						<div class="row"><label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /></label></div>
						<div class="row">
							<%String ticketOwnerName = "Unassigned";
								if( !(ticketObj.getTicketOwner().equals("0"))&& !StringUtils.isEmpty(ticketObj.getTicketOwner())){
									User ticketOwnerUser = UserLocalServiceUtil.getUser(Long.parseLong(ticketObj.getTicketOwner()));
									ticketOwnerName = ticketOwnerUser.getScreenName();
							}%>
							<%=ticketOwnerName %>
						</div>
					</div>
					<div class="col-md-6 pb-2">
						<div class="row"><label><liferay-ui:message key="PRIORITY_CONFIGVALUE" /></label></div>
						<div class="row">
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
						<div class="row"><label><liferay-ui:message key="STATUS_CONFIGVALUE" /></label></div>
						<div class="row">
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
					<div class="col-md-6 pb-2">
						<div class="row">
							<label><liferay-ui:message key="SEVERITY_CONFIGVALUE" /></label></div>
						<div class="row">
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
						<div class="row"><label><liferay-ui:message key="TROUBLETICKETS_TICKETDUEDATE" /></label></div>
						<div class="row"><span id="dueDateLabel"><%=AjaxHelper.formatDate(ticketObj.getTicketDueDate() )%></span></div>
					</div>
				</div>
		</div>
		<br/>
		
	<%} %>
		<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="ISSUE_SUMMARY" /></label></a>
		<br/>
		<div class="row px-4 taglib-search-iterator" width="100%">
			<div <%=getDisplay("synopsis")%> class="col-md-6 pb-2">
				<div class="row">
					<label><liferay-ui:message key="SYNOPSIS" /><%=getRequiredFont("synopsis")%></label>
				</div>
				<div class="row">
					<input name="<portlet:namespace/>synopsis" style="width: 80%;" type="text" maxchars="255" value="<%=ticketObj.getSynopsis()%>" class="<%=getRequiredClass("synopsis")%>" <%=getDisabled("synopsis")%>/>
				</div>
			</div>
			<div <%=getDisplay("problemDescription")%>  <%=(newTicket == true) ? "colspan='2'" : "" %> class="col-md-6 pb-2">
				<div class="row">
					<label><liferay-ui:message key="PROBLEM_DESCRIPTION" /><%=getRequiredFont("problemDescription")%></label>
				</div>
				<div class="row">
					<textarea name="<portlet:namespace/>problemDescription" style="width: 80%;height: 120px" maxchars="3500" class="<%=getRequiredClass("problemDescription")%>" <%=getDisabled("problemDescription")%>><%=ticketObj.getProblemDescription()%></textarea>
				</div>
			</div>
		
		</div>
				<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="TICKET_ACTION" /></label></a>
		<br/>
		<div class="row px-4 taglib-search-iterator">
			<div class="col-md-6 pb-2">
				<div class="row px-4 taglib-search-iterator">
					<div <%=getDisplay("ttCategoryIndex")%> class="col-md-6 pb-2">
						<div class="row"><label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /><font style="color:red">*</font></label></div>
						<div class="row">
							<select name="<portlet:namespace/>ttCategoryIndex"<%=getDisabled("ttCategoryIndex")%> class="required">		    
							</select>
							<div>
							<div onmouseover="showdata(this);" class="tooltip"><liferay-ui:message key="_DEPARTMENT" />
								  <span class="tooltiptext"></span>
							</div>
							
						</div>
					</div>
					<div <%=getDisplay("ttSubCategoryIndex")%> class="col-md-6 pb-2">
						<div class="row">
							<label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /><font style="color:red">*</font></label></div>
						<div class="row">
``````html
<div class="card">
	<h4 class="alepo-card-header generic-text-color">NOTES</h4>
	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-6 pb-2">
				<div class="row"><select name="<portlet:namespace/>ttSubCategoryIndex" <%=getDisabled("ttSubCategoryIndex")%> class="required">
						<option value=''>-- Suggested Subcategories --</option>
					</select>
				</div>
			</div>
			<div class="col-md-6 pb-2" <%=getDisplay("priority")%>>
				<div class="row"><label><liferay-ui:message key="PRIORITY_CONFIGVALUE" /><%=getRequiredFont("priority")%></label></div>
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
						<option value="<%=priorityEntry.getKey()%>"
							<%=priorityEntry.getKey().equals(ticketObj.getPriority()+"") ? "selected" : ""%>>
						<%=priorityEntry.getValue()%></option>
						<%
						    }
						%>
					</select>
				</div>
			</div>
			<div class="col-md-6 pb-2" <%=getDisplay("severity")%>>
				<div class="row">
					<label><liferay-ui:message key="SEVERITY_CONFIGVALUE" /><%=getRequiredFont("severity")%></label></div>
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
						<option value="<%=severityEntry.getKey()%>" 
							<%=ticketObj.getSeverity().equals(severityEntry.getKey()) ? "selected" : ""%>>
							<%=severityEntry.getValue()%>
						</option>
						<%
						    }
						%>
					</select>
				</div>
			</div>
		</div>
		<div class="row px-4">
			<div class="col-md-6 pb-2">
				<div class="row px-4">
					<%if(newTicket){ %>
					<div class="col-md-6 pb-2" <%=getDisplay("department")%>>
						<div class="row">							
							<input type="radio" name="<portlet:namespace/>assignedTo" checked="true" value="Department">
						</div>
						<div class="row">
							<label><liferay-ui:message key="DEPARTMENT_NAME" /></label>
						</div>
						<div class="row">
							<select name="<portlet:namespace/>userGroupIndex" class="" <%=getDisabled("userGroupIndex")%>>
							</select>
						</div>
					</div>
					<div class="col-md-6 pb-2" <%=getDisplay("affiliates")%>>
						<div class="row">							
							<input type="radio" name="<portlet:namespace/>assignedTo"  value="Affiliate">
						</div>
						<div class="row">
							<label><liferay-ui:message key="AFFILIATE" /><%=getRequiredFont("affiliates")%></label>
						</div>
						<div class="row">
							<input name="<portlet:namespace/>assignedAffiliateName"  type="text" class="" value="">						
							<input id="affiliate-assign-search" class="search-button demo" type="button" value="&nbsp;" <%=getDisabled("affiliates")%>
								onclick="modalPopup('<liferay-ui:message key="SELECT_AFFILIATE"/>', '<portlet:renderURL	windowState="<%= LiferayWindowState.POP_UP.toString() %>">
								<portlet:param name="mvcPath" value="/troubleticket/affiliates_popup.jsp" />
								<portlet:param name="CMD" value="affiliates" />
								<portlet:param name="openfrom" value= "assginedTo" />
								</portlet:renderURL>');">
							<input type="hidden" name="<portlet:namespace/>assignedAffiliateIndex" value="">					
						</div>
					</div>
					<%} else {%>
					<div class="col-md-6 pb-2" <%=getDisplay("department")%>>
						<div class="row">							
							<input type="radio" name="<portlet:namespace/>assignedTo" <%=ticketObj.getUserGroupIndex()!=0 ? "checked=checked" : "" %> value="Department">
						</div>
						<div class="row">
							<label><liferay-ui:message key="DEPARTMENT_NAME" /></label>
						</div>
						<div class="row">
							<select name="<portlet:namespace/>userGroupIndex" class="" <%=getDisabled("userGroupIndex")%>>
							</select>
						</div>
					</div>
					<div class="col-md-6 pb-2" <%=getDisplay("affiliates")%>>
						<div class="row">							
							<input type="radio" name="<portlet:namespace/>assignedTo"  <%= ticketObj.getAssignedAffiliateIndex()!=0 ? "checked=checked" : "" %> value="Affiliate">
						</div>
						<div class="row">
							<label><liferay-ui:message key="AFFILIATE" /><%=getRequiredFont("affiliates")%></label>
						</div>
						<div class="row">
							<input name="<portlet:namespace/>assignedAffiliateName"  type="text" class="" value="<%= ticketObj.getAssignedAffiliateIndex() !=0 ? AffiliatesLocalServiceUtil.getAffiliates(ticketObj.getAssignedAffiliateIndex()).getAffiliateName():""%>">						
							<input id="affiliate-assign-search" class="search-button demo" type="button" value="&nbsp;" <%=getDisabled("affiliates")%>
								onclick="modalPopup('<liferay-ui:message key="SELECT_AFFILIATE"/>', '<portlet:renderURL	windowState="<%= LiferayWindowState.POP_UP.toString() %>">
								<portlet:param name="mvcPath" value="/troubleticket/affiliates_popup.jsp" />
								<portlet:param name="CMD" value="affiliates" />
								<portlet:param name="openfrom" value= "assginedTo" />
								</portlet:renderURL>');">
							<input type="hidden" name="<portlet:namespace/>assignedAffiliateIndex" value="<%=ticketObj.getAssignedAffiliateIndex()%>">					
						</div>
					</div>
					<%}%>
					<div class="col-md-6 pb-2" <%=getDisplay("ticketOwner")%>>
						<div class="row"></div>
						<div class="row"><label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /><%=getRequiredFont("ticketOwner")%></label></div>
						<div class="row">
							<select name="<portlet:namespace/>ticketOwner" class="<%=getRequiredClass("ticketOwner")%>" >
							</select>
						</div>
					</div>
					<div class="col-md-6 pb-2" <%=getDisplay("status")%>>
						<div class="row"></div>	
						<div class="row"><label><liferay-ui:message key="STATUS_CONFIGVALUE" /><%=getRequiredFont("status")%></label></div>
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
								<option value="<%=statusEntry.getKey()%>" <%= Integer.parseInt(statusEntry.getKey())==ticketObj.getStatus() ? "selected" : ""%>>
								<%=statusEntry.getValue()%></option>
								
								<%
								    }
								%>
							</select>
						</div>
					</div>
				</div>
			</div>
		</div>
		<%
		if (!newTicket)
		{
		%>
		<div class="row px-4">
			<div class="col-md-6 pb-2">
				<div class="row">
					<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="NOTES" /></label></a>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
				</div>
				<div class="row">			     
					<liferay-ui:tabs names="EXTERNAL_NOTES,INTERNAL_NOTES"  value="<%=selectedTab%>" refresh="<%= false %>">					
					<span id="EXTERNAL_NOTES" <%=getDisplay("externalnotes")%>>
					<liferay-ui:section >
					<div class="row px-4">
						<div class="col-md-6 pb-2">
							<div class="row">
								<select id="selectExternal">			
											</select>
										
											<input type="checkbox" checked="checked" id="appendExternal"><liferay-ui:message key="APPEND" />
											<a name="ExternalHistory" href="javascript:;;" onclick="viewNotes('<%=troubleTicketPlidVal%>', 'EXTERNAL_NOTES');">(View History)</a>
										</div>
									</div>
									<div class="col-md-6 pb-2">
										<div class="row" colspan="2">
											<textarea name="<portlet:namespace/>externalComments" value=""><%=ticketObj.getExternalComments()%></textarea>
										</div>
									</div>
								</div>
							</liferay-ui:section>
							</span>
							<span  id="INTERNAL_NOTES"	<%=getDisplay("internalnotes")%>>
							<liferay-ui:section>
							<div class="row px-4">
								<div class="col-md-6 pb-2">
									<div class="row">
										<select id="selectInternal">
											
										</select>
									
										<input type="checkbox" id="appendInternal"><liferay-ui:message key="APPEND" />
										<a name="InternalHistory" href="javascript:;;" onclick="viewNotes('<%=troubleTicketPlidVal%>', 'INTERNAL_NOTES');">(View History)</a>
									</div>
								</div>
							</div>
							</liferay-ui:section>
							</span>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer p-3 mx-2">
	</div>
</div>
``````html
<div class="card">
	<form>
		<div class="alepo-card-body">
			<div class="row px-4">
				<div class="col-md-6 pb-2">
					<div class="row">
						<textarea name="<portlet:namespace/>internalComments" value=""><%=ticketObj.getInternalComments()%></textarea>	
					</div>
				</div>
				<div class="col-md-6 pb-2">
					<div class="row">
						<label><a href="javascript:;;" onclick="$('#accordion').activate(1); viewAttachments();">(<liferay-ui:message key="VIEW_ATTACHMENTS"/>)</a>
						<a href="javascript:;;" onclick="addAttachments('<%=troubleTicketPlidVal%>', '<%=ticketObj.getTroubleTicketIndex()%>')">(<liferay-ui:message key="ADD_ATTACHMENTS"/>)</a></label>
					</div>
				</div>
			</div>
			<br/><hr class="subcategoryaddtionals"><a class="seperator subcategoryaddtionals" id="subcategoryaddtionals" href="javascript: return false;"  ><label><liferay-ui:message key="SUB_CATEGORY_ADDITIONAL_DETAILS"/></label></a>
			<input name="<portlet:namespace/>additionalDetails"  type="hidden"  value="<%=ticketObj.getAdditionalDetails()%>"  />
			<div class="row px-4 taglib-search-iterator subcateoryfields">
				<div class="col-md-6 pb-2">
					<div class="row taglib-search-iterator" id="subcateoryfields_0">
					   
					</div>
				</div>
				<div class="col-md-6 pb-2">
					<div class="row taglib-search-iterator" id="subcateoryfields_1">
					   
					</div>
				</div>
			</div>
			<br/><hr><a class="seperator" href="javascript: return false;"  ><label><liferay-ui:message key="ADDITIONAL_DETAILS"/></label></a>
			
			<div class="row px-4 taglib-search-iterator customfieldstable">
				<div class="col-md-6 pb-2">
					<div class="row">
						<customfields:customfields entity="TroubleTickets" recordId="<%=String.valueOf(ticketObj.getTroubleTicketIndex())%>" />
					</div>
				</div>
			</div>
			<br/>
			<hr/>
			<br/>
		</div>
		<div class="actions alepo-card-footer p-3 mx-2">
			<%
			if (newTicket){%>
			<%if(isShowable("save")){ %>
				<input class="save-button" type="submit" onclick="subAdditonalFields()" value="<liferay-ui:message key="SAVE" />">
			<% }%>
				<%}else
				{ %>
				<%if(isShowable("update")){ %>
					 <input class="save-button"  type="submit" onclick="subAdditonalFields()" value="<liferay-ui:message key="UPDATE" />">
				<% }%>
				<% }%>
				<input class="reset-button" type="reset" value="<liferay-ui:message key="RESET" />">
				<%
					renderURL.setWindowState(LiferayWindowState.POP_UP);
					if( userIdFrom !=null && !userIdFrom.equals("")){
					  renderURL.setParameter("recId", userIdFrom); 
					 }
					if(ticketObj.getSubscriberIndex()!=0){
						 renderURL.setParameter("recId", ticketObj.getSubscriberIndex()+"");	
					}
				%>
				<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="renderURLfun();">
		</div>
	</form>
</div>
```
</fieldset>		
</div>
<%if (!newTicket)
{
    request.setAttribute("ticketNumber", ticketObj.getTroubleTicketIndex());
%>
<h5 class="portlet-msg-accordian" id="ticket-attachment" onclick="viewAttachments();"><a href="#"><liferay-ui:message key="UPLOAD_ATTACHMENT"/></a></h5>
<div class="attachments">
	<jsp:include page="/troubleticket/troubleticket_attachment_list.jsp"></jsp:include>
</div>
<h5 class="portlet-msg-accordian" onclick="viewHistory()"><a href="#" id="ticket-history-list"><liferay-ui:message key="TROUBLE_TICKETS_HISTORY_LIST" /></a></h5>
<div>
	<jsp:include page="/troubleticket/troubletickethistory_list.jsp"></jsp:include>
</div>
<%
}
%>
</div>
</div>