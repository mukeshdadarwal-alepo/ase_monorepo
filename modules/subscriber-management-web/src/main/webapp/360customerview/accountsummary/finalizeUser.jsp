<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@include file="../../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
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
	long plidValInv=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"viewinvoice_WAR_billing5231");
	String pName = "viewinvoice_WAR_billing5231";
	

	PortletURL finalizeUser = renderResponse.createActionURL();
	actionURL.setParameter("struts_action", "/ase/customerdetails_action");
	actionURL.setParameter("CMD", "finalizeSubscriber");
	actionURL.setParameter("subscriberId", subscriber.getSubscriberId());
	
	PortletURL URLForEndFoPeriodFinalized = renderResponse.createActionURL();
	URLForEndFoPeriodFinalized.setParameter("struts_action", "/ase/customerview_action");
	URLForEndFoPeriodFinalized.setParameter("CMD", "setForfinalizeSubscriberEOP"); 
	URLForEndFoPeriodFinalized.setParameter("subscriberId", subscriber.getSubscriberId());
	URLForEndFoPeriodFinalized.setParameter("onExpireAction", "2");
	URLForEndFoPeriodFinalized.setParameter("ENTITY", SubscriberDetail.class.getName());

	PortletURL viewInvoiceURL = new PortletURLImpl(request, pName, plidValInv, PortletRequest.RENDER_PHASE);
	viewInvoiceURL.setWindowState(LiferayWindowState.POP_UP);
	viewInvoiceURL.setParameter("struts_action", "/ase/viewinvoice_view");
	viewInvoiceURL.setParameter("userId", subscriber.getSubscriberId());
	viewInvoiceURL.setParameter("userType", "1");
	viewInvoiceURL.setParameter("from360", "from360");
	viewInvoiceURL.setParameter("userIndex", recId);
%>

<script type="text/javascript">
	 jQuery(document).ready(function() 
	 {
		makeAjaxSubmit('alepo-finalizeUser-fm', true, true);
	    var userIsMBR="<%=subscriberDetails.isIsMbr()%>"
   		if(userIsMBR)
   		{
   		<%	int count = 0;
			DynamicQuery queryTogetTheChildUSers = DynamicQueryFactoryUtil.forClass(SubscriberDetail.class).add(PropertyFactoryUtil.forName("mbrUserIndex").eq(Integer.parseInt(recId)));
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
		
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
	}
	
	function showInvoices()
	{
		$('.cancel-button').click();
		modalPopup('View Invoices', '<%=viewInvoiceURL%>');
	}
</script>

<fieldset>	
	<form id="alepo-finalizeUser-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" class="isMBR" value="<%=subscriberDetails.getIsMbr()%>" />
		<input type="hidden" class="subscriberIndex" name="<portlet:namespace/>subscriberIndex" value="<%=recId%>" />
		<table class="taglib-search-iterator" width="100%" id="nonembruser">
		<%-- <%if(userDetails.getIsMbr()){ %>
			<alepo-core:tr> <alepo-core:td> <label><liferay-ui:message key="finalize.user.parent" /> </label></td> </tr>
		<%} %> --%>
			<alepo-core:tr>
				<alepo-core:td colspan="2">
					<label><liferay-ui:message key="finalize.user" /></label>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
					<label>	<liferay-ui:message key="Comments" /><font color="red">*</font> </label>
				</alepo-core:td>
				<alepo-core:td>
					<textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="100" rows="5" class="required"></textarea>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<div id="mbruser" style="display:none;">
			<label><font color="red"><liferay-ui:message key="FINALIZING_SUBSCRIBER_HAS_CHILD" /></font></label>
		</div>
		<br/>
		<hr/>
		<br/>
		<div class="actions"> 
			<alepo-core:submit id="update-button" class="submitbutton" languageKey='FINALISE_USER'/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
		</div>
	</form>
</fieldset>
