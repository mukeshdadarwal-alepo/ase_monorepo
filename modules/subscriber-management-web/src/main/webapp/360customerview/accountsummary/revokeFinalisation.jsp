	<%@page import="com.liferay.portlet.PortletURLImpl"%>
	<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
	<%@include file="../../init.jsp"%>
	<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
	<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
	<%@page import="com.liferay.portal.kernel.log.Log"%>
	<%@page import="java.text.SimpleDateFormat"%>
	<%@page import="org.apache.commons.lang.time.DateUtils"%>
	<%@page import="org.apache.velocity.runtime.directive.Parse"%>
	<jsp:directive.page import="javax.portlet.WindowState"/>
<%@page import="com.alepo.utils.AjaxHelper"%>
	<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>

	<jsp:directive.page isELIgnored="false"/>
	<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
	<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
	<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
	<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
	<jsp:directive.page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"/>
	<jsp:directive.page import="com.alepo.product.ase.model.SubscriberAccount" />
	<jsp:directive.page import="com.alepo.product.ase.service.SubscriberAccountLocalServiceUtil" />
	<jsp:directive.page import="com.alepo.product.ase.service.OperationsHistoryLocalServiceUtil" />	
	<jsp:directive.page import="com.alepo.product.ase.service.OperationsEventLocalServiceUtil" />	
	<jsp:directive.page import="com.alepo.product.ase.model.OperationsHistoryModel" />
	<jsp:directive.page import="com.alepo.action.RevokeEOPAction" />
	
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
		long plidValInv=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"viewinvoice_WAR_billing5231");
		String pName = "viewinvoice_WAR_billing5231";
		

		PortletURL revokeFinalisation = renderResponse.createActionURL();
		actionURL.setParameter("struts_action", "/ase/revokefinalize_action");
		actionURL.setParameter("CMD", "revokeFinalizeEOP");
		actionURL.setParameter("subscriberId", subscriber.getSubscriberId());

		
		PortletURL URLForEndFoPeriodFinalized = renderResponse.createActionURL();
		URLForEndFoPeriodFinalized.setParameter("struts_action", "/ase/customerview_action");
		URLForEndFoPeriodFinalized.setParameter("CMD", "setForfinalizeSubscriberEOP"); 
		URLForEndFoPeriodFinalized.setParameter("subscriberId", subscriber.getSubscriberId());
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
			modalPopup('View Invoices', '<%=viewInvoiceURL%>');
		}
	</script>

	<fieldset>	
		<form id="alepo-revokeFinalisation-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
			
			<input type="hidden" class="subscriberIndex" name="<portlet:namespace/>subscriberIndex" value="<%=recId%>" />
			 <input type="hidden" id="operation" name="<portlet:namespace/>onExpireAction" value="0">
			<table class="taglib-search-iterator" width="100%" id="nonembruser">
		 
			<alepo-core:div class="row nowrap"  dependson="revokefinaliseaccount" id="block1_revokefinalise_acc">
	<alepo-core:tr >
					<alepo-core:td>
					
						
						<label class="pull-text-right"><liferay-ui:message key="FINAL_REQUEST"/></"/></label>
						</alepo-core:td>
						<alepo-core:td>
						<%=(request.getAttribute("operationDate")!=null)?DateUtil.getDate((Date)request.getAttribute("operationDate"),AjaxHelper.getAlepoDateTimeFormat(),Locale.getDefault()):""%>
					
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
				</alepo-core:div>
			</table>
			
			<br/>
			<hr/>
			<br/>
			<div class="actions"> 
				<alepo-core:submit id="update-button" class="submitbutton" languageKey='REVOKE_FINAL'/>
				<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
			</div>
			
			
			
		</form>
	</fieldset>
