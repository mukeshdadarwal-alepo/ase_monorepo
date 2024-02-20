<%@include file="../../init.jsp"%>
	
	<%
		final Log logger = LogFactoryUtil.getLog("revokeFinalisation.jsp");
		
		String recId = (String) request.getParameter("recId");
		if(recId == null)
		{
			recId = (String) request.getAttribute("recId");
		}
		
		Subscriber subscriber  = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
		SubscriberDetail subscriberDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId));
	
		String endPeriod = request.getParameter("endPeriod");
		long plidValInv=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"viewinvoice_WAR_billing");
		String pName = "viewinvoice_WAR_billing";
		
		actionURL.setParameter("CMD", "revokeFinalizeEOP");
		actionURL.setParameter("subscriberId", subscriber.getSubscriberId());
		
		PortletURL viewInvoiceURL = PortletURLFactoryUtil.create(request, pName, plidValInv, PortletRequest.RENDER_PHASE);
		viewInvoiceURL.setWindowState(LiferayWindowState.POP_UP);
		viewInvoiceURL.setParameter("mvcPath", "/viewinvoice/view.jsp");
		viewInvoiceURL.setParameter("userId", subscriber.getSubscriberId());
		viewInvoiceURL.setParameter("userType", "1");
		viewInvoiceURL.setParameter("from360", "from360");
		viewInvoiceURL.setParameter("userIndex", recId);
	%>

	<script type="text/javascript">
		 jQuery(document).ready(function() 
		 {
			makeAjaxSubmit('alepo-revokeFinalisation-fm', true, true);
			
			<%	if(endPeriod != null && endPeriod.equalsIgnoreCase("true")) {	%>
					$("#alepo-revokeFinalisation-fm").attr("action",'<%=actionURL%>');
			<%	} %>
		});
		
		function onSuccessExecute(data)
		{
		
		<%	if(endPeriod != null && endPeriod.equalsIgnoreCase("true")) { %>
				$('.response').html("The finalization request is revoked successfully.");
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
			modalPopup('<liferay-ui:message key="VIEW_INVOICES"/>', '<%=viewInvoiceURL%>');
		}
	</script>

<div class="container-fluid">
   <form id="alepo-revokeFinalisation-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
   	<input type="hidden" class="subscriberIndex" name="<portlet:namespace/>subscriberIndex" value="<%=recId%>" />
	<input type="hidden" id="operation" name="<portlet:namespace/>onExpireAction" value="0">
      <alepo-core:div class="row px-4" id="nonembruser">
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <label><liferay-ui:message key="FINAL_REQUEST"/></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <%=(request.getAttribute("operationDate")!=null)?DateUtil.getDate((Date)request.getAttribute("operationDate"),AjaxHelper.getAlepoDateTimeFormat(),Locale.getDefault()):""%>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <label><liferay-ui:message key="COMMENTS" /><font color="red">*</font> </label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="100" rows="5" class="required"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
         <alepo-core:submit id="update-button" class="submitbutton" languageKey='REVOKE_FINAL'/>
		 <alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/>
      </div>
   </form>
</div>