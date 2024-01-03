<%@page import="com.sun.xml.internal.bind.v2.runtime.unmarshaller.XsiNilLoader.Array"%>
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
	Log logger = LogFactoryUtil.getLog("hierarchy");
	long affiliateIndex = GetterUtil.getLong(request.getParameter("affiliateIndex"),0);
	actionURL.setParameter("struts_action", "/ase/affiliates_view");
	actionURL.setParameter("ENTITY", Affiliates.class.getName());	
	actionURL.setParameter("CMD", "updateAffiliateHierarchy");	
	AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
	AffiliateHierarchy parentAffiliateHierarchy = null;
	if(affiliateHierarchy.getParentAffiliateIndex() != 0)
	{
		parentAffiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateHierarchy.getParentAffiliateIndex());
	}
	String strutsPath = "/ase/affiliates_view";
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setWindowState(LiferayWindowState.NORMAL);
	addURL.setParameter("struts_action", strutsPath);
	addURL.setParameter("CMD", "form");
	addURL.setParameter("recId", String.valueOf(affiliateIndex));
	
   	PortletURL	parentAffiliateRenderURL= renderResponse.createRenderURL();
	parentAffiliateRenderURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	parentAffiliateRenderURL.setParameter("struts_action", "/ase/affiliates_view");
	parentAffiliateRenderURL.setParameter("CMD", "parentAffiliate");
	parentAffiliateRenderURL.setParameter("affiliateELE", "#alepo-hierarchy-fm input[name=parentAffiliateName]");
	parentAffiliateRenderURL.setParameter("affiliateIndex",String.valueOf(affiliateIndex));
	parentAffiliateRenderURL.setParameter("requestFrom","updateHierarchy");
	
	
%>

<script type="text/javascript">	
	jQuery(document).ready(function() 
	{
		$('.selectParent').hide();
			$('[name=parentAffiliateName]').val('0');
		makeAjaxSubmit('alepo-hierarchy-fm', false, true);
    });
	function onSuccessExecute(data){
		Liferay.Popup.close(this);
		var URL = "<%=addURL%>";
		window.location = URL; 
	}
	function modifyParent()
	{
		if($('#child').is(":checked")){
			
			<%if(parentAffiliateHierarchy != null){%>
				$('[name=parentAffiliateName]').val('<%=parentAffiliateHierarchy.getAffiliateName()%>');
			<%}else{%>
				$('[name=parentAffiliateName]').val('');
			<%}%>
			$('.selectParent').show();
		}
		else
		{
			$('.selectParent').hide();
			$('[name=parentAffiliateName]').val('0');
		}
	}
</script>
<fieldset>
	<form id="alepo-hierarchy-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" style="max-width: 500px;">
		<table  class="taglib-search-iterator">
			<alepo-core:tr>
				<alepo-core:td width="20%">
					<label><alepo-core:message key="AFFILIATE_NAME"  dependson="affiliateName"/></label>
				</alepo-core:td>
				<alepo-core:td width="30%">
					<span><%=affiliateHierarchy.getAffiliateName() %></span>
					<input type="hidden" name="<portlet:namespace/>affiliateIndex" value="<%=affiliateHierarchy.getAffiliateIndex() %>" />
				</alepo-core:td>
			</alepo-core:tr>
			
			<alepo-core:tr dependson="hierarchy">
				<alepo-core:td width="20%">
					<label><alepo-core:message key="MOVE_AS_PARENT"  dependson="MOVE_AS_PARENT"/></label>
				</alepo-core:td>
				<alepo-core:td>
				<input type="radio" name="<portlet:namespace/>hierarchy" id="parent"  checked="checked" dependson="hierarchy" onchange="javascript:modifyParent();"/>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="hierarchy">
				<alepo-core:td width="20%">
					<label><alepo-core:message key="MOVE_AS_Child"  dependson="MOVE_AS_PARENT"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<input type="radio" name="<portlet:namespace/>hierarchy" id="child" dependson="hierarchy" onchange="javascript:modifyParent();"/>
				</alepo-core:td>
			</alepo-core:tr>
			
			<alepo-core:tr  class="selectParent">
				<alepo-core:td width="20%">
					<label><alepo-core:message key="PARENT_AFFILIATE"  dependson="parentAffiliateIndex"/></label>
				</alepo-core:td>
				<alepo-core:td width="30%" dependson="parentAffiliateIndex">
					
					<input type="text"  name="parentAffiliateName" <%if(parentAffiliateHierarchy!=null){%> value="<%=parentAffiliateHierarchy.getAffiliateName()%>" <%}%>>
					<input id="parent-affiliate-assign" class="search-button" type="button" value="&nbsp;"
					onclick="javascript:modalPopup('Select New Parent','<%=parentAffiliateRenderURL%>');">	
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<td>
					<label><liferay-ui:message key="Comments" />	<font color="red">*</font></label>
				</td>
				<td>
					<textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
				</td>
			</alepo-core:tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<alepo-core:submit  id="update-button" languageKey="UPDATE" dependson="update"/> 
			<alepo-core:button id="cancel-button" class="back-button" languageKey="CANCEL_BUTTON" onclick="Liferay.Popup.close(this);"  />
		</div>
	</form>
</fieldset>