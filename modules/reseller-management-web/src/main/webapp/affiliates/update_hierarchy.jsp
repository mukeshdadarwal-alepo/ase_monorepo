
















<%@include file="../init.jsp"%>

<%
	Log logger = LogFactoryUtil.getLog("hierarchy");
	long affiliateIndex = GetterUtil.getLong(request.getParameter("affiliateIndex"),0);
	actionURL.setParameter("ENTITY", Affiliates.class.getName());	
	actionURL.setParameter("CMD", "updateAffiliateHierarchy");	
	AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
	AffiliateHierarchy parentAffiliateHierarchy = null;
	if(affiliateHierarchy.getParentAffiliateIndex() != 0)
	{
		parentAffiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateHierarchy.getParentAffiliateIndex());
	}
	String strutsPath = "/ase/affiliates_view";
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setWindowState(LiferayWindowState.NORMAL);
	addURL.setParameter("mvcPath", "/affiliates/affiliates_form.jsp");
	addURL.setParameter("CMD", "form");
	addURL.setParameter("recId", String.valueOf(affiliateIndex));
	
   	PortletURL	parentAffiliateRenderURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	parentAffiliateRenderURL.setWindowState(LiferayWindowState.POP_UP);
	parentAffiliateRenderURL.setParameter("mvcPath", "/affiliates/popups/parentAffiliate_popup.jsp");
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
	 

<div class="card">
    <form id="alepo-hierarchy-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" style="max-width: 500px;">
        <div class="alepo-card-body">
            <div class="taglib-search-iterator row px-4">
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row" width="20%">
                        <label><alepo-core:message key="AFFILIATE_NAME"  dependson="affiliateName"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" width="30%">
                        <span><%=affiliateHierarchy.getAffiliateName() %></span>
                        <input type="hidden" name="<portlet:namespace/>affiliateIndex" value="<%=affiliateHierarchy.getAffiliateIndex() %>" />
                    </alepo-core:div>
                </alepo-core:div>
                
                <alepo-core:div class="col-md-6 pb-2" dependson="hierarchy">
                    <alepo-core:div class="row" width="20%">
                        <label><alepo-core:message key="MOVE_AS_PARENT"  dependson="MOVE_AS_PARENT"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                    <input type="radio" name="<portlet:namespace/>hierarchy" id="parent"  checked="checked" dependson="hierarchy" onchange="javascript:modifyParent();"/>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2" dependson="hierarchy">
                    <alepo-core:div class="row" width="20%">
                        <label><alepo-core:message key="MOVE_AS_Child"  dependson="MOVE_AS_PARENT"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="radio" name="<portlet:namespace/>hierarchy" id="child" dependson="hierarchy" onchange="javascript:modifyParent();"/>
                    </alepo-core:div>
                </alepo-core:div>
                
                <alepo-core:div class="col-md-6 pb-2 selectParent">
                    <alepo-core:div class="row" width="20%">
                        <label><alepo-core:message key="PARENT_AFFILIATE"  dependson="parentAffiliateIndex"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" width="30%" dependson="parentAffiliateIndex">
                        
                        <input type="text"  name="parentAffiliateName" <%if(parentAffiliateHierarchy!=null){%> value="<%=parentAffiliateHierarchy.getAffiliateName()%>" <%}%>>
                        <input id="parent-affiliate-assign" class="search-button" type="button" value="&nbsp;"
                        onclick="javascript:modalPopup('<liferay-ui:message key="SELECT_NEW_PARENT"/>', '<%=parentAffiliateRenderURL%>');">    
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2">
                    <div class="row">
                        <label><liferay-ui:message key="Comments" />    <font color="red">*</font></label>
                    </div>
                    <div class="row">
                        <textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
                    </div>
                </alepo-core:div>
            </div>
            <br/>
            <hr/>
            <br/>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <alepo-core:submit  id="update-button" languageKey="UPDATE" dependson="update"/> 
            <alepo-core:button id="cancel-button" class="back-button" languageKey="CANCEL_BUTTON" onclick="Liferay.Popup.close(this);"  />
        </div>
    </form>
</div>
</fieldset>