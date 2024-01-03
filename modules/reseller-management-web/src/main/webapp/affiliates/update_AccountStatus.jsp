











<%@include file="../init.jsp"%>

<%
	Log logger = LogFactoryUtil.getLog("accountStatus");
	String affiliateName = GetterUtil.getString(request.getParameter("affiliateName"),"");
	actionURL.setParameter("mvcPath", "/ase/affiliates_view");
	actionURL.setParameter("ENTITY", Affiliates.class.getName());	
	actionURL.setParameter("CMD", "updateAffiliateAccountStatus");
	actionURL.setParameter("affiliateName", affiliateName);	
	
	Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(affiliateName);
	String affliateAccount = String.valueOf(affiliates.getAccountStatus());
	Map<String, String> affiliateStateMap = new HashMap<String, String>();

	String strutsPath = "/ase/affiliates_view";
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setWindowState(LiferayWindowState.NORMAL);
	addURL.setParameter("mvcPath", strutsPath);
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
	<form id="alepo-affiliate-status-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" style="max-width: 500px;">
		<table  class="taglib-search-iterator">
			<alepo-core:tr>
				<alepo-core:td width="20%">
					<label><alepo-core:message key="CHANGE_TO"  dependson="accountStatus"/></label>
				</alepo-core:td>
				<alepo-core:td width="30%" dependson="accountStatus">
					
					<alepo-core:select name="accountStatus"  id="accountStatus" class="" >
						<option value="">--Select--</option>
					<%for (Iterator<String> iterator = affiliateStateKey.iterator(); iterator.hasNext();)
						{
							String key = iterator.next();
					%>
							<option <%=(affliateAccount+"").equals(key) ? "selected" : ""%> value="<%=key%>"><%=affiliateStateMap.get(key)%></option>
					<%	}	%>
					</alepo-core:select>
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