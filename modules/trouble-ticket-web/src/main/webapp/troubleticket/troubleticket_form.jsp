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

<%
    Long recId = ParamUtil.getLong(request, "recId");
    int userIndex = ParamUtil.getInteger(request, "userIndex");
    long affiliateIndex = ParamUtil.getInteger(request, "affiliateIndex");
    String affiliateName=ParamUtil.getString(request, "affiliateName");
    TroubleTickets ticketObj = new TroubleTicketsImpl();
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
    actionURL.setParameter("struts_action", "/ase/troubleticket_action");
    actionURL.setParameter("ENTITY", TroubleTickets.class.getName());
    //
    TTStandardReply troubleTicketReplyList = null;
    List<Object> ttObj = null;
	com.liferay.portal.kernel.dao.orm.Order defaultOrderCategory = OrderFactoryUtil.asc("ttCategoryIndex");
	DynamicQuery queryCategory = DynamicQueryFactoryUtil.forClass(TroubleTicketCategory.class).addOrder(defaultOrderCategory);
	List<Object> categoryList = TroubleTicketCategoryLocalServiceUtil.dynamicQuery(queryCategory);
    long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket5231");
    long customerDetailsPlidVal = plidVal;
    long troubleTicketPlidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket5231");
    Map<String, String> templateMap = ConfUtil.getInstance().getConfiguration("admin", "", "TroubleTickets");
    String[] select = new String[]{};
    if(!templateMap.isEmpty()){
        select = templateMap.get("USERTEMPLATE").split(",");
    }
	
	    
    PortletURL ticketHierarchyURL = renderResponse.createRenderURL();
    ticketHierarchyURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    ticketHierarchyURL.setParameter("struts_action","/ase/troubleticket_action");
 	ticketHierarchyURL.setParameter("CMD","ticketHierarchy");
	ticketHierarchyURL.setParameter("troubleTicketIndex","ticketIndex");
    
	
    PortletURL lockDetailsURL = renderResponse.createActionURL();
    lockDetailsURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    lockDetailsURL.setParameter("struts_action","/ase/troubleticket_action");
 	lockDetailsURL.setParameter("CMD","getLockDetails");
	lockDetailsURL.setParameter("troubleTicketIndex",recId+"");
	lockDetailsURL.setParameter("entity",TroubleTickets.class.getName());
	
	renderURL.setParameter("struts_action","/ase/troubleticket_action"); 
	renderURL.setParameter("CMD","user");
	renderURL.setParameter("ENABLE_MBQ_QUERY","false");
	renderURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL renderAffiliateURL = renderResponse.createRenderURL();
	renderAffiliateURL.setParameter("struts_action","/ase/troubleticket_action"); 
	renderAffiliateURL.setParameter("CMD","affiliates");
	renderAffiliateURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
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
	PortletURL createURL = renderResponse.createRenderURL();
	createURL.setParameter("struts_action","/ase/troubleticket_action");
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
		   var index = $("select[name=_troubleticket_WAR_troubleticket5231_ttCategoryIndex]").val();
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
		popup('Update Ticket Status','<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=troubleTicketPlidVal%>" 
				portletName="troubleticket_WAR_troubleticket5231">
				<liferay-portlet:param name="struts_action" value="/ase/troubleticket_action" />
				<liferay-portlet:param name="CMD" value="confirmationpopup" />
				<liferay-portlet:param name="popupMode" value="true"/>
				<liferay-portlet:param name="mbrTickets" value="<%=recId.toString()%>"/>
				<liferay-portlet:param name="updateChild" value="[name=_troubleticket_WAR_troubleticket5231_updateChild]"/>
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
<form id="alepo-troubleticket-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST"  class="crudform">
	<input type="hidden" name="<portlet:namespace/>troubleTicketIndex" value="<%=ticketObj.getTroubleTicketIndex()%>"/>
	<input type="hidden" name="<portlet:namespace/>oldStatus" value = "<%=ticketObj.getStatus()%>" />
	<input type="hidden" name="<portlet:namespace/>ticketDueDate" value="<%=AjaxHelper.formatDate(ticketObj.getTicketDueDate()) %>" />
	<input type="hidden" name="<portlet:namespace/>lastUpdatedFromIP" value="<%=PortalUtil.getHttpServletRequest(renderRequest).getRemoteAddr()%>" />
	<input type="hidden" name="<portlet:namespace/>updateChildrenStatus" value="0" />
	<input type="hidden" name="<portlet:namespace/>updateChild" />
	<input type="hidden" name="IsMbr" id="IsMbr" value=""/>
<%if (!newTicket)
    {%>
 <input type="hidden" name="<portlet:namespace/>ticketDueDateSecond" value="<%=createDate.getTime()%>" />
	<div class="lockAlertBox" style="width: 100%" >
		<div align="left" <%=getDisplay("acquireLockButton")%>>
			<input type="button" class="lockButton" value="<liferay-ui:message key="ACQUIRE_LOCK_BUTTON" />"  onclick="getLockStatus('<%=lockDetailsURL%>')">
		</div>
		<div class="lockAlert" align="left"></div>
	</div>
<%
    }
%>
		<table class="taglib-search-iterator" width="100%">
			<tr>
				<td valign="top">
					<table class="taglib-search-iterator">
				<%	if (!newTicket) {	%>
				        <tr>
				           <td width="13%" <%=getDisplay("ticketType")%>>
								<label><liferay-ui:message key="TROUBLE_TICKET_TYPE" /></label>
							</td>
							<td width="37%" <%=getDisplay("ticketType")%>>
								<%=ticketObj.getTroubleTicketType()%>
								<input type="hidden" name="<portlet:namespace/>troubleTicketType" value="<%=ticketObj.getTroubleTicketType()%>">
							</td>
				        </tr>
						<tr>
							<td width="13%" <%=getDisplay("ticketNumber")%>>
								<label><liferay-ui:message key="TROUBLETICKETS_TROUBLETICKETINDEX" /><%=getRequiredFont("ticketNumber")%></label>
							</td>
							<td width="37%" <%=getDisplay("ticketNumber")%>>
								<%=ticketObj.getTroubleTicketIndex()%> &nbsp;
								<a href="#" onclick="$('#accordion').activate(2); viewHistory();">(View History)</a>
							</td>
							<td width="13%" <%=getDisplay("creator")%>>
								<label><liferay-ui:message key="TROUBLETICKETS_CREATEDBY" /><%=getRequiredFont("creator")%></label>
							</td>
							<td width="37%" <%=getDisplay("creator")%>>
								<%=ticketObj.getCreatedBy()%>
							</td>
						</tr>
						<tr>
							<td width="13%" <%=getDisplay("createDate")%>>
								<label><liferay-ui:message key="TROUBLETICKETS_CREATEDATE" /></label>
							</td>
							<td width="37%" <%=getDisplay("createDate")%>>
								<span id ="createDate" style="white-space: nowrap;"><%=AjaxHelper.formatDate(ticketObj.getCreateDate())%></span>
							</td>
							<td width="13%" <%=getDisplay("lastStatusUpdateTime")%>>
								<label><liferay-ui:message key="ROUBLETICKETS_LASTMODIFY" /></label>
							</td>
							<td width="37%" <%=getDisplay("lastStatusUpdateTime")%>>
								<span style="white-space: nowrap;"><%=(ticketObj.getLastStatusUpdateTime() == null) ? "--" : AjaxHelper.formatDate(ticketObj
                        		.getLastStatusUpdateTime())%></span>
                        	</td>
						</tr>
				<%	}	%>
					</table>
					<table class="taglib-search-iterator">
				    <%if (newTicket) { %>
				        <tr>
						   <td <%=getDisplay("ticketType")%> > 
							 <label><liferay-ui:message key="TROUBLE_TICKET_TYPE" /><%=getRequiredFont("ticketType")%></label>
						   </td>
						   <td <%=getDisplay("ticketType")%>> 
								<select name="<portlet:namespace/>troubleTicketType" <%=getDisabled("ticketType")%>>
								    <%
							    Map<String, String> severityMap = ConfUtil.getInstance().getKeyValues("[TTType]", "Message.properties");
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
						   </td>
						</tr>
						<tr>
						   <td <%=getDisplay("raisedFor")%> class="raisedForSelction"> 
							 <label><liferay-ui:message key="TICKET_RAISED_FOR" /><%=getRequiredFont("raisedFor")%></label>
						   </td>
						   <td <%=getDisplay("raisedFor")%> class="raisedForSelction"> 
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
						   </td>
						  
						</tr>
						<tr>
							<td width="13%" <%=getDisplay("customerUid")%> class="customerSelection">
								 <label><liferay-ui:message key="CUSTOMERS_USERID" /><%=getRequiredFont("customerUid")%></label>
							</td>
							<td width="37%" <%=getDisplay("customerUid")%> class="customerSelection">
								<input name="<portlet:namespace/>customerName"  type="text" class="<%=getRequiredClass("customerUid")%> " value=<%if(userId360!=null){%>"<%=userId360%>"<%}else{%>"<%=userId%>"<%}%>>						
								<input id="user-search" class="search-button demo" type="button" value="&nbsp;" onclick="getUserList('customer','<%=renderURL %>');">
								<input type="hidden" name="<portlet:namespace/>subscriberIndex" value=<%if(userId360!=null){%>"<%=userIndex%>"<%}else{%>"<%=userIndex%>"<%}%>>
							</td>
							<td width="13%" <%=getDisplay("affiliateUid")%> class="affilaiteSelection">
							 <label><liferay-ui:message key="TT_AFFILIATE_NAME" /><%=getRequiredFont("affiliateUid")%></label>
							</td>
							<td width="37%" <%=getDisplay("affiliateUid")%> class="affilaiteSelection">
								<input name="<portlet:namespace/>affiliateName"  type="text" class="<%=getRequiredClass("affiliateUid")%> " value="<%=affiliateName%>">						
								<input id="affiliate-search" class="search-button demo" type="button" value="&nbsp;" onclick="getUserList('affiliate','<%=renderAffiliateURL %>');">
							    <input type="hidden" name="<portlet:namespace/>affiliateIndex" value="<%=affiliateIndex%>">
							</td>
					<%}else {%>
						<tr>
						   
						</tr>
						<tr>
						  <%if(ticketObj.getRaisedFor().equalsIgnoreCase("Customer")){ %>
							<td width="13%" <%=getDisplay("customerUid")%> class="customerSelection">
								<label><liferay-ui:message key="CUSTOMERS_USERID" /></label>
							</td>
							<td width="37%" <%=getDisplay("customerUid")%> class="customerSelection">
							  <%if(userId360!=null){%><%=userId360%><%}else{%><%=userId%><%}%>
							</td>
						 <%}else if(ticketObj.getRaisedFor().equalsIgnoreCase("Affiliate")) {%>
							<td width="13%" <%=getDisplay("affiliateUid")%> class="affilaiteSelection">
								<label><liferay-ui:message key="TT_AFFILIATE_NAME" /><%=getRequiredFont("affiliateUid")%></label>
							</td>
							<td width="37%" <%=getDisplay("affiliateUid")%> class="affilaiteSelection">
							  <%=ticketObj.getAffiliateIndex()!=0?AffiliatesLocalServiceUtil.getAffiliates((long) ticketObj.getAffiliateIndex()).getAffiliateName():""%>						
							</td>
						<% }else{%>
							<td width="13%" <%=getDisplay("leadUid")%> class="leadSelection">
								<label><liferay-ui:message key="TT_LEAD_MOBILE" /><%=getRequiredFont("leadUid")%></label>
							</td>
							<td width="37%" <%=getDisplay("leadUid")%> class="leadSelection">
							  <%=ticketObj.getMobile()%>
							</td>
							
						<%}}%>
							<td width="13%" <%=getDisplay("masterTicketId")%>>
								<label><liferay-ui:message key="MASTER_TICKET_ID" /><%=getRequiredFont("masterTicketId")%></label>
							</td>
							<td width="37%" <%=getDisplay("masterTicketId")%>>
								<input id="masterTid" type="text" name="<portlet:namespace/>masterTicketId" readonly="readonly"
									value="<%=(ticketObj.getMasterTicketId() == null) ? "" : ticketObj.getMasterTicketId()%>"
									class="<%=getRequiredClass("masterTicketId")%>"
									<%=getDisabled("masterTicketId")%>>
								<input id="search-button" type="button" value="&nbsp;"
									onclick="clearcheckbox(); modalPopup('Open Tickets','<portlet:renderURL	windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>">
									<portlet:param name="struts_action" value="/ase/troubleticket_action" />
									<portlet:param name="CMD" value="masterTicket" />
									<portlet:param name="TroubleTicketIndex" value= "<%=String.valueOf(ticketObj.getTroubleTicketIndex())%>" />
									</portlet:renderURL>');">
							</td>

							
							                                                        
              <td>
						    <alepo-core:span>            
									<a id="uniqueId"  style="color:#0080C0" onClick="javascript:onclickFunction();">
										<liferay-ui:message key="VIEW_HIERARCHY" />
									</a>                             
								</alepo-core:span>               
             </td>              
                                                     
						</tr>
            <tr>
            <td></td>
            <td></td> 
						</tr>
						
						<%if(!newTicket){%>
						<tr>
							<td></td>
							<td></td>
							<td>
								<label style="float:right">
									<alepo-core:message key="Show_Hierarchy"/>
								</label>
							</td>
							<td>
								<input type=checkbox id="showHierarchy" value=1/>
							</td>
						</tr>
						<%}%>
						
						<tr>
									<td></td>
									<td></td>
									<td>
										<label style="float: right">
											<alepo-core:message key="INDIVIDUAL_TICKET" />
										</label>
									</td>
									<td>
										<input type=checkbox id="makeIndividualTicket" value =1 />
									</td>
							</tr>

							<tr>
						
					<%	if (!newTicket) {	
							if(escalationLevel > 0) {%>	
								<tr <%=getDisplay("escalationLevel")%>>
									<td width="13%">
										<label><liferay-ui:message key="ESCALATION_LEVEL" /><%=getRequiredFont("escalationLevel")%></label>
									</td>
									<td width="37%">
										<label style="font-weight:BOLD;color:RED;font-size:14px;text-align:left;"><%=String.valueOf(escalationLevel)%></label>
									</td>
									<td width="13%">
										&nbsp;
									</td>
									<td width="37%">
										&nbsp;
									</td>
								</tr>
					<%  	}
						} %>
					</table>
				</td>
			</tr>
		</table>
		<br/>
		
<%
   if (!newTicket)
    {%>
		<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="TICKET_DETAILS" /></label></a>
		<br/>
		<table class="taglib-search-iterator">
			<tr>
				<td valign="top">
					<table class="taglib-search-iterator">
						<tr>
							<td width="13%"><label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /></label></td>
							<td width="37%">
								<%String categoryName_ = TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(ticketObj.getTtCategoryIndex()).getTtCategoryName(); %>
								<%=categoryName_%>
							</td>
							<% if(ticketObj.getUserGroupIndex()!=0) {%>
							<td width="13%">
								<label><liferay-ui:message key="DEPARTMENT_NAME" /></label></td>
							<td width="37%">
								<%long depIndex = ticketObj.getUserGroupIndex();
									String name = UserGroupLocalServiceUtil.getUserGroup(depIndex).getName(); %>
									<%=name %>
							</td>
							<%}else{ %>
							<td width="13%">
								<label><liferay-ui:message key="AFFILIATE_NAME" /></label></td>
							<td width="37%">
								<%long affIndex = ticketObj.getAssignedAffiliateIndex();
								String name = affIndex!=0?AffiliatesLocalServiceUtil.getAffiliates(affIndex).getAffiliateName():""; %>
								<%=name %>
							</td>
							<%}%>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /></label></td>
							<td>
								<%	long subcatIndex = ticketObj.getTtSubCategoryIndex();
									String subCatName = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(subcatIndex).getTtSubcategoryName();%>
								 <%=subCatName %>
							</td>
							<td width="13%"><label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /></label></td>
							<td width="37%">
								<%String ticketOwnerName = "Unassigned";
									if( !(ticketObj.getTicketOwner().equals("0"))&& !StringUtils.isEmpty(ticketObj.getTicketOwner())){
										User ticketOwnerUser = UserLocalServiceUtil.getUser(Long.parseLong(ticketObj.getTicketOwner()));
										ticketOwnerName = ticketOwnerUser.getScreenName();
								}%>
								<%=ticketOwnerName %>
							</td>
						</tr>
						<tr>
							<td ><label><liferay-ui:message key="PRIORITY_CONFIGVALUE" /></label></td>
							<td >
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
							</td>
							<td ><label><liferay-ui:message key="STATUS_CONFIGVALUE" /></label></td>
							<td >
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
							</td>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="SEVERITY_CONFIGVALUE" /></label></td>
							<td>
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
							</td>
							<td ><label><liferay-ui:message key="TROUBLETICKETS_TICKETDUEDATE" /></label></td>
							<td ><span id="dueDateLabel"><%=AjaxHelper.formatDate(ticketObj.getTicketDueDate() )%></span></td>
						</tr>
					</table>
				</td>
		</table>
		<br/>
		
	<%} %>
		<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="ISSUE_SUMMARY" /></label></a>
		<br/>
		<table class="taglib-search-iterator" width="100%">
			<tr <%=getDisplay("synopsis")%>>
				<td width="13%">
					<label><liferay-ui:message key="SYNOPSIS" /><%=getRequiredFont("synopsis")%></label>
				</td>
				<td>
					<input name="<portlet:namespace/>synopsis" style="width: 80%;" type="text" maxchars="255" value="<%=ticketObj.getSynopsis()%>" class="<%=getRequiredClass("synopsis")%>" <%=getDisabled("synopsis")%>/>
				</td>
			</tr>
			<tr <%=getDisplay("problemDescription")%>  <%=(newTicket == true) ? "colspan='2'" : "" %>>
				<td width="13%">
					<label><liferay-ui:message key="PROBLEM_DESCRIPTION" /><%=getRequiredFont("problemDescription")%></label>
				</td>
				<td>
					<textarea name="<portlet:namespace/>problemDescription" style="width: 80%;height: 120px" maxchars="3500" class="<%=getRequiredClass("problemDescription")%>" <%=getDisabled("problemDescription")%>><%=ticketObj.getProblemDescription()%></textarea>
				</td>
			</tr>
		
		</table>
				<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="TICKET_ACTION" /></label></a>
		<br/>
		<table class="taglib-search-iterator">
			<tr>
				<td valign="top">
					<table class="taglib-search-iterator">
						<tr <%=getDisplay("ttCategoryIndex")%>>
							<td width="13%"><label><liferay-ui:message key="CATEGORY_TTCATEGORYNAME" /><font style="color:red">*</font></label></td>
							<td width="37%">
								<select name="<portlet:namespace/>ttCategoryIndex"<%=getDisabled("ttCategoryIndex")%> class="required">		    
								</select>
								<td>
								<div onmouseover="showdata(this);" class="tooltip"><liferay-ui:message key="_DEPARTMENT" />
									  <span class="tooltiptext"></span>
								</div>
								
							</td>
						</tr>
						<tr <%=getDisplay("ttSubCategoryIndex")%>>
							<td>
								<label><liferay-ui:message key="SUBCATEGORY_TTSUBCATEGORYNAME" /><font style="color:red">*</font></label></td>
							<td>
								<select name="<portlet:namespace/>ttSubCategoryIndex" <%=getDisabled("ttSubCategoryIndex")%> class="required">
									<option value=''>-- Suggested Subcategories --</option>
								</select>
							</td>
						</tr>
						<tr <%=getDisplay("priority")%>>
							<td ><label><liferay-ui:message key="PRIORITY_CONFIGVALUE" /><%=getRequiredFont("priority")%></label></td>
							<td >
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
							</td>
						</tr>
						<tr <%=getDisplay("severity")%>>
							<td>
								<label><liferay-ui:message key="SEVERITY_CONFIGVALUE" /><%=getRequiredFont("severity")%></label></td>
							<td>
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
							</td>
						</tr>
					</table>
				</td>
				<td valign="top">
					<table class="taglib-search-iterator">
					<%if(newTicket){ %>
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
								</td>
					 </tr>
					 <%} else {%>
					    <tr <%=getDisplay("department")%>>
					            <td width="5%">							
                                   <input type="radio" name="<portlet:namespace/>assignedTo" <%=ticketObj.getUserGroupIndex()!=0 ? "checked=checked" : "" %> value="Department" style="float:right">
								</td>
								<td width="9%">
								    <label><liferay-ui:message key="DEPARTMENT_NAME" /></label>
								</td>
								<td width="37%">
									<select name="<portlet:namespace/>userGroupIndex" class="" <%=getDisabled("userGroupIndex")%>>
									</select>
								</td>
					 </tr>
					 <tr <%=getDisplay("affiliates")%>>
								<td width="5%">							
								       <input type="radio" name="<portlet:namespace/>assignedTo"  <%= ticketObj.getAssignedAffiliateIndex()!=0 ? "checked=checked" : "" %> value="Affiliate" style="float:right">
								</td>
								<td width="9%">
									<label><liferay-ui:message key="AFFILIATE" /><%=getRequiredFont("affiliates")%></label>
								</td>
					             <td width="37%">
								   <input name="<portlet:namespace/>assignedAffiliateName"  type="text" class="" value="<%= ticketObj.getAssignedAffiliateIndex() !=0 ? AffiliatesLocalServiceUtil.getAffiliates(ticketObj.getAssignedAffiliateIndex()).getAffiliateName():""%>">						
								   <input id="affiliate-assign-search" class="search-button demo" type="button" value="&nbsp;" <%=getDisabled("affiliates")%>
									onclick="modalPopup('Select Affiliate','<portlet:renderURL	windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>">
									<portlet:param name="struts_action" value="/ase/troubleticket_action" />
									<portlet:param name="CMD" value="affiliates" />
									<portlet:param name="openfrom" value= "assginedTo" />
									</portlet:renderURL>');">
							       <input type="hidden" name="<portlet:namespace/>assignedAffiliateIndex" value="<%=ticketObj.getAssignedAffiliateIndex()%>">					
								</td>
					 </tr>
					   <%}%>
						<tr <%=getDisplay("ticketOwner")%>>
							<td></td>
							<td width="13%"><label><liferay-ui:message key="ASSIGNEDUSER_SCREENNAME" /><%=getRequiredFont("ticketOwner")%></label></td>
							<td width="37%">
								<select name="<portlet:namespace/>ticketOwner" class="<%=getRequiredClass("ticketOwner")%>" >
								</select>
							</td>
						</tr>
						<tr <%=getDisplay("status")%>>
							<td></td>	
							<td ><label><liferay-ui:message key="STATUS_CONFIGVALUE" /><%=getRequiredFont("status")%></label></td>
							<td >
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
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		
	<%
	if (!newTicket)
	{
	%>
    <table class="taglib-search-iterator" width="100%">
		<tr>
			<td colspan="2">
				<hr><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="NOTES" /></label></a>
			</td>
		</tr>	
		<tr>
			<td width="13%">
			</td>
			<td>			     
				<liferay-ui:tabs names="EXTERNAL_NOTES,INTERNAL_NOTES"  value="<%=selectedTab%>" refresh="<%= false %>">					
				<span id="EXTERNAL_NOTES" <%=getDisplay("externalnotes")%>>
				<liferay-ui:section >
				<table   class="taglib-search-iterator" width="80%">
					<tr>
						<td>
							<select id="selectExternal">			
										</select>
									
										<input type="checkbox" checked="checked" id="appendExternal" style="width: 50px;"><liferay-ui:message key="APPEND" />
										<a name="ExternalHistory" href="javascript:;;" onclick="viewNotes('<%=troubleTicketPlidVal%>', 'EXTERNAL_NOTES');">(View History)</a>
									</td>
								</tr>
								<tr>
									<td colspan="2">
										<textarea name="<portlet:namespace/>externalComments" value=""><%=ticketObj.getExternalComments()%></textarea>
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
									<select id="selectInternal">
										
									</select>
								
									<input type="checkbox" id="appendInternal" style="width: 50px;"><liferay-ui:message key="APPEND" />
									<a name="InternalHistory" href="javascript:;;" onclick="viewNotes('<%=troubleTicketPlidVal%>', 'INTERNAL_NOTES');">(View History)</a>
								</td>
							</tr>
							<tr >
								<td colspan="2" >
									<textarea name="<portlet:namespace/>internalComments" value=""><%=ticketObj.getInternalComments()%></textarea>	
								</td>
							</tr>
						</table>
						</liferay-ui:section>
						</span>
					</liferay-ui:tabs>
				</td>
			</tr>
			<tr>
				<td colspan="4">
				<label><a href="javascript:;;" onclick="$('#accordion').activate(1); viewAttachments();">(<liferay-ui:message key="VIEW_ATTACHMENTS"/>)</a>
				<a href="javascript:;;" onclick="addAttachments('<%=troubleTicketPlidVal%>', '<%=ticketObj.getTroubleTicketIndex()%>')">(<liferay-ui:message key="ADD_ATTACHMENTS"/>)</a></label>
				</td>
			</tr>
      </table>
	 <%
	  }
	%>
		
		<br/><hr class="subcategoryaddtionals"><a class="seperator subcategoryaddtionals" id="subcategoryaddtionals" href="javascript: return false;"  ><label><liferay-ui:message key="SUB_CATEGORY_ADDITIONAL_DETAILS"/></label></a>
		<input name="<portlet:namespace/>additionalDetails"  type="hidden"  value="<%=ticketObj.getAdditionalDetails()%>"  />
		<table class="taglib-search-iterator subcateoryfields">
		    <tr>
		    	<td width="50%">
		    		<table class="taglib-search-iterator" id="subcateoryfields_0">
		    		   
		    		</table>
		    	<td>
		    	<td width="50%">
		    		<table class="taglib-search-iterator" id="subcateoryfields_1">
		    		   
		    		</table>
		    	<td>
		    </tr>
		</table>
		<br/><hr><a class="seperator" href="javascript: return false;"  ><label><liferay-ui:message key="ADDITIONAL_DETAILS"/></label></a>
		
		<table class="taglib-search-iterator customfieldstable" width="100%">
			<tr><td >
					<customfields:customfields entity="TroubleTickets" recordId="<%=String.valueOf(ticketObj.getTroubleTicketIndex())%>" />
				</td>
				
			</tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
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
			    renderURL.setWindowState(LiferayWindowState.EXCLUSIVE);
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
</fieldset>		
</div>
<%if (!newTicket)
{
    request.setAttribute("ticketNumber", ticketObj.getTroubleTicketIndex());
%>
<h5 class="portlet-msg-accordian" id="ticket-attachment" onclick="viewAttachments();"><a href="#"><liferay-ui:message key="UPLOAD_ATTACHMENT"/></a></h5>
<div class="attachments">
	<jsp:include page="/html/troubleticket/troubleticket_attachment_list.jsp"></jsp:include>
</div>
<h5 class="portlet-msg-accordian" onclick="viewHistory()"><a href="#" id="ticket-history-list"><liferay-ui:message key="TROUBLE_TICKETS_HISTORY_LIST" /></a></h5>
<div>
	<jsp:include page="/html/troubleticket/troubletickethistory_list.jsp"></jsp:include>
</div>
<%
}
%>
</div>
</div>