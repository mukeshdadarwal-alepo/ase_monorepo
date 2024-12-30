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
		window.parent.location.reload();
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
	 

<div class="container-fluid">
    <form id="alepo-hierarchy-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" >
            <div class="taglib-search-iterator row px-4">
                <alepo-core:div class="col-md-6 pb-2">
                	<alepo-core:div class="row">
	                	<label class="mr-3"><alepo-core:message key="AFFILIATE_NAME"  dependson="affiliateName"/></label>
	                    <span><%=affiliateHierarchy.getAffiliateName() %></span>
	                    <input type="hidden" name="<portlet:namespace/>affiliateIndex" value="<%=affiliateHierarchy.getAffiliateIndex() %>" />
                   	</alepo-core:div> 
                </alepo-core:div>
                
                <alepo-core:div class="col-md-6 pb-2" dependson="hierarchy">
                    <alepo-core:div class="row">
        	            <input type="radio" class="mr-2" name="<portlet:namespace/>hierarchy" id="parent"  checked="checked" dependson="hierarchy" onchange="javascript:modifyParent();"/>
                        <label><alepo-core:message key="MOVE_AS_PARENT"  dependson="MOVE_AS_PARENT"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2" dependson="hierarchy">
                    <alepo-core:div class="row">
                        <input type="radio" class="mr-2" name="<portlet:namespace/>hierarchy" id="child" dependson="hierarchy" onchange="javascript:modifyParent();"/>
                        <label><alepo-core:message key="MOVE_AS_Child"  dependson="MOVE_AS_PARENT"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                    </alepo-core:div>
                </alepo-core:div>
                
                <alepo-core:div class="col-md-6 pb-2 selectParent">
                    <alepo-core:div class="row">
                        <label><alepo-core:message key="PARENT_AFFILIATE"  dependson="parentAffiliateIndex"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row"  dependson="parentAffiliateIndex">
                        <div class="search-input-container">
                        <input type="text"  name="parentAffiliateName" readonly id="parentAffiliateName" <%if(parentAffiliateHierarchy!=null){%> value="<%=parentAffiliateHierarchy.getAffiliateName()%>" <%}%>>
	                    <button type="button" id="parent-affiliate-assign" class="search-icon-button" value="&nbsp;"
	                    onclick="javascript:modalPopup('<liferay-ui:message key="SELECT_NEW_PARENT"/>','<%=parentAffiliateRenderURL%>',800,800);">
						<i class="fa-solid fa-magnifying-glass gray-icon"></i>
						</button>
						</div>
					</alepo-core:div>	
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2">
                    <div class="row">
                        <label><liferay-ui:message key="COMMENTS" />    <font color="red">*</font></label>
                    </div>
                    <div class="row">
                        <textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
                    </div>
                </alepo-core:div>
            </div>

        <div class="actions alepo-card-footer mx-2">
        <%if(isShowable("update")){ %>
            <alepo-core:submit  id="update-button" iconClass="fa-solid fa-floppy-disk btn-icon" languageKey="UPDATE" dependson="update"/> 
          <%} %>
            <alepo-core:button id="cancel-button" class="back-button"  iconClass="fa-solid fa-xmark btn-outline-icon" languageKey="CANCEL_BUTTON" onclick="Liferay.Popup.close(this);"  />
        </div>
    </form>
</div>
