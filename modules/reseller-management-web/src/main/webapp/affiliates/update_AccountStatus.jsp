











<%@include file="../init.jsp"%>

<%
	Log logger = LogFactoryUtil.getLog("accountStatus");
	String affiliateName = GetterUtil.getString(request.getParameter("affiliateName"),"");
	actionURL.setParameter("ENTITY", Affiliates.class.getName());	
	actionURL.setParameter("CMD", "updateAffiliateAccountStatus");
	actionURL.setParameter("affiliateName", affiliateName);	
	
	Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(affiliateName);
	String affliateAccount = String.valueOf(affiliates.getAccountStatus());
	Map<String, String> affiliateStateMap = new HashMap<String, String>();

	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setWindowState(LiferayWindowState.NORMAL);
	addURL.setParameter("mvcPath", "/affiliates/affiliates_form.jsp");
	addURL.setParameter("CMD", "form");
	addURL.setParameter("recId", String.valueOf(affiliates.getAffiliateIndex()));
	
	AffiliateState[] values = AffiliateState.values();
	for (AffiliateState affiliateStatus : values)
     {
	    affiliateStateMap.put(affiliateStatus.getIntValue().toString(),affiliateStatus.toString()); 
	}
	Set<String> affiliateStateKey = affiliateStateMap.keySet();
	
%>

<script type="text/javascript">	
	jQuery(document).ready(function() 
	{
		
    makeAjaxSubmit('alepo-affiliate-status-fm', false, true);
    });
	function onSuccessExecute(data){
		Liferay.Popup.close(this);
		var URL = "<%=addURL%>";
		window.location = URL; 
	}
	
</script>
<fieldset>
	
    <div class="card">
        <form id="alepo-affiliate-status-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" style="max-width: 500px;">
            <div class="alepo-card-body">
                <div class="taglib-search-iterator row px-4">
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div width="20%" class="row">
                            <label><alepo-core:message key="CHANGE_TO"  dependson="accountStatus"/></label>
                        </alepo-core:div>
                        <alepo-core:div width="30%" dependson="accountStatus" class="row">
                            <alepo-core:select name="accountStatus"  id="accountStatus" class="" >
                                <option value="">--Select--</option>
                            <%for (Iterator<String> iterator = affiliateStateKey.iterator(); iterator.hasNext();)
                                {
                                    String key = iterator.next();
                            %>
                                    <option <%=(affliateAccount+"").equals(key) ? "selected" : ""%> value="<%=key%>"><%=affiliateStateMap.get(key)%></option>
                            <%	}	%>
                            </alepo-core:select>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2">
                        <div class="row">
                            <label><liferay-ui:message key="Comments" />	<font color="red">*</font></label>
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