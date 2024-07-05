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
		parent.showSuccessAlert('',  data.statusText);
		Liferay.Popup.close(this);
	}
	
</script>
	
    <div class="container-fluid">
        <form id="alepo-affiliate-status-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" style="max-width: 500px;">
            <div>
                <div class="taglib-search-iterator row px-4">
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row">
                            <label><alepo-core:message key="CHANGE_TO"  dependson="accountStatus"/></label>
                        </alepo-core:div>
                        <alepo-core:div dependson="accountStatus" class="row">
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

            </div>
            <div class="actions alepo-card-footer p-3 mx-2">
                <alepo-core:submit  id="update-button" iconClass="fa-solid fa-floppy-disk btn-icon" languageKey="UPDATE" dependson="update"/> 
                <alepo-core:button id="cancel-button"  iconClass="fa-solid fa-xmark btn-outline-icon" class="back-button" languageKey="CANCEL_BUTTON" onclick="Liferay.Popup.close(this);"  />
            </div>
        </form>
    </div>
