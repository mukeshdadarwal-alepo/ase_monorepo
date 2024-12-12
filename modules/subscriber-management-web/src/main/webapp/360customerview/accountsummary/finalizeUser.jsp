<%@include file="../../init.jsp"%>
<%
	final Log logger = LogFactoryUtil.getLog("finalizeUser.jsp");
	
	String recId = (String) request.getParameter("recId");
	if(recId == null)
	{
		recId = (String) request.getAttribute("recId");
	}
		
	Subscriber subscriber  = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
	SubscriberDetail subscriberDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId));		
	String endPeriod = request.getParameter("endPeriod");
	String pName = "viewinvoice_WAR_billing";
	long plidValInv=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,pName );



	PortletURL finalizeUser = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	//
	actionURL.setParameter("CMD", "finalizeSubscriber");
	actionURL.setParameter("subscriberId", subscriber.getSubscriberId());
	
	PortletURL URLForEndFoPeriodFinalized = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	//URLForEndFoPeriodFinalized.setParameter("mvcPath", "/360customerview/view.jsp");
	URLForEndFoPeriodFinalized.setParameter("CMD", "setForfinalizeSubscriberEOP"); 
	URLForEndFoPeriodFinalized.setParameter("subscriberId", subscriber.getSubscriberId());
	URLForEndFoPeriodFinalized.setParameter("onExpireAction", "2");
	URLForEndFoPeriodFinalized.setParameter("ENTITY", SubscriberDetail.class.getName());

	PortletURL viewInvoiceURL = PortletURLFactoryUtil.create(request, pName, plidValInv, PortletRequest.RENDER_PHASE);
	viewInvoiceURL.setWindowState(LiferayWindowState.POP_UP);
	viewInvoiceURL.setParameter("mvcPath", "/viewinvoice/view.jsp");
	viewInvoiceURL.setParameter("userId", subscriber.getSubscriberId());
	viewInvoiceURL.setParameter("userType", "1");
	viewInvoiceURL.setParameter("isFromCust360", "true");
	viewInvoiceURL.setParameter("userIndex", recId);

	PortletURL esimURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	esimURL.setWindowState(LiferayWindowState.POP_UP);
	esimURL.setParameter("mvcPath", "/managedaddonservices/esimswitchservice.jsp");
	esimURL.setParameter("userId", subscriber.getSubscriberId());
	esimURL.setParameter("finalize", "true");
%>

<script type="text/javascript">

	jQuery(document).ready(function()
	 {
		makeAjaxSubmit('alepo-finalizeUser-fm', true, true,false,false,false,false,true);
	    var userIsMBR="<%=subscriberDetails.isIsMbr()%>"
   		if(userIsMBR)
   		{
   		<%	int count = 0;
			DynamicQuery queryTogetTheChildUSers = SubscriberDetailLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("mbrUserIndex").eq(Integer.parseInt(recId)));
			List<Object> listOfchildUser = SubscriberDetailLocalServiceUtil.dynamicQuery(queryTogetTheChildUSers);
			if(listOfchildUser.size() > 0)
			{
   				for(Object obj : listOfchildUser)
   				{
   					SubscriberDetail uDetails = (SubscriberDetail)obj;
					Subscriber childUser = SubscriberLocalServiceUtil.getSubscriber(uDetails.getUserIndex()); 
					if(childUser.getAccountStatus() != 5)
					{
						count++;
					}
				}
			}
		%>
   		}
    	var noOfChildUserAccountStatusNotEqualTofive = "<%=count%>";	 
    	if(noOfChildUserAccountStatusNotEqualTofive != 0)
    	{
    		$("#nonembruser").hide();
    		$("#mbruser").show();
    		$("#update-button").hide();
    	}
    	else
    	{
    		$("#nonembruser").show();
    		$("#mbruser").hide();
    		$("#update-button").show();
    	}
		<%	if(endPeriod != null && endPeriod.equalsIgnoreCase("true")) {	%>
				$("#alepo-finalizeUser-fm").attr("action",'<%=URLForEndFoPeriodFinalized%>');
	  	<%	} %>
 	});
	 function onErrorExecute(data)
	 {
		 if (data.statusCode == 900100206){

			 modalPopup('<liferay-ui:message key="ESIM_SWITCH_SERVICES"/>', '<%=esimURL%>','500','310','esimPopup');
		 }
		 else{
			 showErrorAlert($('#' + formId), data.statusText);
		 }
	 }

	function onSuccessExecute(data)
	{
	<%	if(endPeriod != null && endPeriod.equalsIgnoreCase("true")) { %>
			$('.response').html("Finalization is succeeded, invoice will be generated at the end of period");
	<%	} 
		else
		{	
	%>
			$('.response').html("Finalization is succeeded, <a href='#' onclick='showInvoices();'>click here</a> to see invoices!");
	<%	} %>
		
		//$('#reload-account-summary').click();
		$('#update-button').css('display','none');
	}
	
	function showInvoices()
	{
		$('.cancel-button').click();
		modalPopup('<liferay-ui:message key="VIEW_INVOICES"/>', '<%=viewInvoiceURL%>');
	}
	function forceCancellationOfEsimService()
	{
		var actionForm = document.getElementById('alepo-finalizeUser-fm');
		actionForm.action = actionForm.action + '&forceCancellationOfEsimService=true';
		document.getElementById('update-button').click();
	}
</script>

<alepo-core:div class="container-fluid">	
	<form id="alepo-finalizeUser-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" class="isMBR" value="<%=subscriberDetails.getIsMbr()%>" />
		<input type="hidden" class="subscriberIndex" name="<portlet:namespace/>subscriberIndex" value="<%=recId%>" />
		<alepo-core:div class="row taglib-search-iterator" id="nonembruser">
		<%-- <%if(userDetails.getIsMbr()){ %>
			<alepo-core:tr> <alepo-core:td> <label><liferay-ui:message key="finalize.user.parent" /> </label></td> </tr>
		<%} %> --%>
			<alepo-core:div class="col-md-12 pb-2 px-4">
				<alepo-core:div class="row mt-1">
					<label><liferay-ui:message key="finalize.user" /></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<label>	<liferay-ui:message key="Comments" /><font color="red">*</font> </label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="100" rows="5" class="required"></textarea>
				</alepo-core:div>
			</alepo-core:div>
			
		</alepo-core:div>
		<alepo-core:div id="mbruser" style="display:none;">
			<label><font color="red"><liferay-ui:message key="FINALIZING_SUBSCRIBER_HAS_CHILD" /></font></label>
		</alepo-core:div>
		
		<alepo-core:div class="actions alepo-card-footer mx-2">
			<alepo-core:submit id="update-button" class="submitbutton" iconClass="fa-solid fa-circle-check btn-icon" languageKey='FINALISE_USER'/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" iconClass="fa-solid  fa-xmark btn-outline-icon" onClick="Liferay.Popup.close(this);"/>
		</alepo-core:div>
	</form>
</alepo-core:div>