<%@page import="com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil"%>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import ="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"/>
<jsp:directive.page  import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"/>
<jsp:directive.page  import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page  import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page  import="com.liferay.portlet.PortletURLFactoryUtil"/>
<jsp:directive.page  import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.model.SystemUserExtended"/>
<jsp:directive.page  import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page  import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page  import="com.alepo.product.ase.service.PlanLocalServiceUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.model.BillingPolicy"/>
<jsp:directive.page  import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"/>
<%@include file="../init.jsp"%>

<%
	Affiliates affiliates = new AffiliatesImpl();
	long recordId = GetterUtil.getLong(request.getParameter("recId"));
	
	actionURL.setParameter("struts_action", "/ase/affiliates_view");
	actionURL.setParameter("ENTITY", Affiliates.class.getName());	
 	actionURL.setParameter("CMD", "updateAffiliates");	
 	affiliates = AffiliatesLocalServiceUtil.getAffiliates(recordId);
	
%>


<script type="text/javascript">	
	jQuery(document).ready(function() 
	{
		<% 	if(recordId != 0L) {	%>
				var recId = '<%=recordId%>';
				$("#affiliateName").attr('readonly','readonly');
				makeAjaxSubmit('alepo-customfields-fm', false, false);
		<%	} %>
    });
	function Close(){
		location.href='<%=renderURL.toString()%>';
	}
</script>
<fieldset>
	<form id="alepo-customfields-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<input type="hidden" name="<portlet:namespace/>userIndex" value ="<%=affiliates.getUserIndex() %>"/>
		<table class="taglib-search-iterator" width="100%">
			<customfields:customfields entity="Affiliates" recordId="<%=String.valueOf(affiliates.getAffiliateIndex())%>" />
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input type="hidden" name="<portlet:namespace/>affiliateIndex" value="<%=affiliates.getAffiliateIndex() %>" />
	 		<input type="hidden" name="<portlet:namespace/>firstName" class="firstName"/>
			<input type="hidden" name="<portlet:namespace/>lastName" class="lastName" />
			<input type="hidden" name="<portlet:namespace/>email" class="email" value="<%=affiliates.getEmail() %>"/>
			<input type="hidden" name="affiliateName" class=""  value ="<%=affiliates.getAffiliateName() %>"/>
			<alepo-core:submit  id="update-button" languageKey="UPDATE"  onclick="return chkFields();" dependson="update"/> 
			<alepo-core:button id="cancel-button" class="back-button" languageKey="CANCEL_BUTTON" onclick="Close()"  />
		</div>
	</form>
</fieldset>