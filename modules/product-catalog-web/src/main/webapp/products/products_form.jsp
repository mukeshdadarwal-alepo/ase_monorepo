<jsp:directive.page import="com.alepo.product.ase.model.impl.PlanImpl"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/><jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.RoleBasedAccessUtility"/>
<jsp:directive.page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"/>
<jsp:directive.include file="../init.jsp"/>
<jsp:directive.page import="com.alepo.product.ase.service.PlanLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.DateUtil"/>
<jsp:directive.page import="com.liferay.portal.util.PropsUtil"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.persistence.TagsAndTokensPK"/>

<%	
	String sd = ""; 
	String ed = "";
	String fieldsetInfo = layout.getTypeSettingsProperties().getProperty("meta-keywords_en_US");
	String mode = request.getParameter("CMD");
	String clone = request.getParameter("clone");
	boolean isFormMode = mode.equals("form") ? true : false;
	boolean isEditMode = mode.equals("edit") ? true : false;
	Map<String,String[]> result = new HashMap<String,String[]>();
	int resultCount = 0;
	Plan record = null;
	Plan autoregAccounts = new PlanImpl();
	String tags="";
	PortletURL renderURL2 = renderResponse.createRenderURL();
	PortletURL cloneURL = renderResponse.createActionURL();
	PortletURL clonePlan = renderResponse.createRenderURL();
	long productIndex = 0L;
	ArrayList<BillingPolicy> activeBillinPolicies = BillingPolicyLocalServiceUtil.getActiveBillingPolicies();
	int availableOnDay = 254;
	List<Long> locationList= null;
	List<Long> affiliateList= null;
	long loggedInUserId = 0;
	
	autoregAccounts.setPlanIndex(0L);
	StringJoiner affiliateIndexes = new StringJoiner(",");
	StringJoiner affiliateNames = new StringJoiner(",");
	if (mode.equals("form") || mode.equals("360"))
	{
		mode = "form";
		actionURL.setParameter("struts_action", "/ase/products_action");
		actionURL.setParameter("CMD", "addPlan");
		actionURL.setParameter("ENTITY", Plan.class.getName());
		actionURL.setParameter("generatePrimaryKey", "true");
	}
	else if (mode.equals("edit")|| mode.equals("360edit"))
	{
		clonePlan.setParameter("struts_action", "/ase/products_action");
		clonePlan.setParameter("CMD", "clone");
		clonePlan.setWindowState(LiferayWindowState.POP_UP);
		clonePlan.setParameter("planIndexForClone", request.getParameter("planrecId"));
	
		productIndex = Long.parseLong(request.getParameter("planrecId"));
		mode = "edit";
		autoregAccounts = PlanLocalServiceUtil.getPlan(productIndex);
		request.setAttribute("autoregAccounts", autoregAccounts);
		if(clone != null)
		{
			actionURL.setParameter("CMD","clonePlan");
			actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
			actionURL.setParameter("planIndexForClone",request.getParameter("planrecId"));
		}
		else
		{
			actionURL.setParameter("CMD", "updatePlan");
		}
		actionURL.setParameter("struts_action", "/ase/products_action");
		actionURL.setParameter("planrecId", productIndex+"");
		renderURL.setParameter("struts_action", "/ase/products_view");
		actionURL.setParameter("ENTITY", Plan.class.getName());
		
		tags = TagsAndTokensLocalServiceUtil.getTag(productIndex,Plan.class);
		availableOnDay = autoregAccounts.getAvailableOnDays();
		locationList= LocationPlanMappingLocalServiceUtil.getLocations(productIndex);
		affiliateList=AffiliatePlanLocalServiceUtil.getAffiliates(productIndex);		
		for(Long index :affiliateList)
		{
			if(index!=0)
			{
				affiliateIndexes.add(String.valueOf(index));
				affiliateNames.add(AffiliatesLocalServiceUtil.getAffiliates(index).getAffiliateName());	
			}			
		}
	}
	
	request.setAttribute("activeBillinPolicies", activeBillinPolicies);
	request.setAttribute("autoregAccounts", autoregAccounts);
	request.setAttribute("isFormMode", isFormMode);
	request.setAttribute("isEditMode", isEditMode);
	request.setAttribute("tags", tags);
	
	if (null != session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSERID))
	{
		loggedInUserId = new Long(session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSERID).toString());
	}
	Map<String,Long> applicationRoleMap = RoleBasedAccessUtility.getInstance().getApplicationRoleMap(loggedInUserId);
    
	PortletURL affListURL = renderResponse.createRenderURL();
	affListURL.setParameter("struts_action", "/ase/products_action");
	affListURL.setParameter("CMD", "affiliateList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);
	affListURL.setParameter("affiliateELE", "input[name=_Products_WAR_productcatalog5231_productAffiliates]");
	affListURL.setParameter("affiliateDisplayELE", "#checkAffiliateNames");
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
	 	makeAjaxSubmit('alepo-products-fm', false, true); 
	 	$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		checkDaysValues('<%=availableOnDay %>');
		<%	if(clone != null) { %>
	 			$("#planName_to_display_on_tab").val("");
		<%	}	%>
	});

	
	function viewAccount(url) 
	{
		var accountIndex = document.getElementById('billingPolicyIndex');
		var selectedAccountIndex = accountIndex.options[accountIndex.selectedIndex].value;
	   	url = url.replace("recId_value",selectedAccountIndex);  
	   	var w = window.open(url, '','height=1000,width=800,scrollbars=yes' ); void(''); 
	    w.focus();
	}


 	function onSuccessExecute(data)
 	{
		var PlanName = $('#planName_to_display_on_tab').val();
		$(".tabs li").show();
		$('#PlanNameup').html('Plan: '+PlanName);
		var planIndex = data.entity.PlanIndex;
		$('#planIndex').val(planIndex);
		oTablePlanServicesCost.fnDraw(true);
	}

 	
 	function accountDetails()
 	{
		var accountIndex = document.getElementById('billingPolicyIndex');
		var selectedAccountIndex = accountIndex.options[accountIndex.selectedIndex].value;
		try
		{	
			if(selectedAccountIndex != "")
			{
				document.getElementById('accountDetailsLink').style.display='inline';
			}
			else
			{
				document.getElementById('accountDetailsLink').style.display='none';
			}
		}
		catch(err){}
	}
 	
	
 	function resetProductAddForm()
 	{
		try
		{
			document.getElementById('alepo-products-fm').reset();
			var accountIndex = document.getElementById('billingPolicyIndex');
			var selectedAccountIndex = accountIndex.options[accountIndex.selectedIndex].value;	
			document.getElementById('accountDetailsLink').style.display='none';
		}
		catch(err){}
	}
 	
 	
	function resetProductEditForm()
	{
		document.getElementById('alepo-products-fm').reset();
		groupDetails();
		accountDetails();
	}
	
	
	function check()
	{
		if(checkValidationsUpdate() )
		{
			return true;
		}
		return false;
	}
	
	
	function check1()
	{
		if(checkValidationsUpdate() )
		{
			$("#alepo-products-fm").attr("action", '<%=actionURL%>');
			return true;
		}
		return false;
	}
	
	<%	if (mode.equals("edit")) { %>
			function clone(){
				var productName=document.getElementById("planName_to_display_on_tab").value;
				var accountIndex = document.getElementById('billingPolicyIndex').value;
				return check();
			}
	<%	} %>
	
	
	function setDaysValues()
	{
		var availabilityVal = 0;
		$(".availableOnDayChK:checked").each(function(){
			availabilityVal += Math.pow(2, $(this).val());
		});
		$("#availableOnDay").val(availabilityVal);
	}
	
	
	function checkDaysValues(value)
	{
		for(i = 1; i <=7 ;i++)
		{
			if((value & Math.pow(2, i)) / Math.pow(2, i) == 1){
				$("#dayOfWeek_"+i).attr("checked","checked");
			}
		}
	}
	

	function checkValidationsUpdate()
	{
		 setDaysValues();
		 if(($('[name=<portlet:namespace/>startDate]', '#alepo-products-fm').val()!='') && ($('[name=<portlet:namespace/>endDate]', '#alepo-products-fm').val()!='')) {
		 
			var currentDate=new Date();
			var currentTime = Math.floor(currentDate.getTime()/1000);
			var startDate = Math.floor(Date.parse($('[name=<portlet:namespace/>startDate]', '#alepo-products-fm').val()).getTime()/1000);
			var endDate = Math.floor(Date.parse($('[name=<portlet:namespace/>endDate]', '#alepo-products-fm').val()).getTime()/1000);
			if(endDate <= startDate)
			{
				alert("Withdrawal Date should be greater than Activation Date.");
				return false;
			}
		}
		else
		{
			return true;
		}
		return true;
	 } 	
</script>
 
<form id="alepo-products-fm" name="<portlet:namespace/>fm" action="<%=actionURL %>" method="POST">
	<fieldset>
		<table  class="taglib-search-iterator">
			<tr>
				<td width="49%" style="background:#EFEFEF;padding:10px" valign="top">
					<legend style="padding-bottom: 5px"><alepo-core:message key="GENERAL_INFORMATION" /></legend>
					<table class="taglib-search-iterator">
						<alepo-core:tr dependson="planName">
							<alepo-core:td width="27%">
								<label><alepo-core:message key="PRODUCTS_PRODUCT_NAME"  dependson="planName"/></label>
							</alepo-core:td>
							<alepo-core:td width="23%">
								<alepo-core:input type="text"  maxchars="240" id='planName_to_display_on_tab' name="planName" class="" value="${autoregAccounts.planName}"> </alepo-core:input>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="description">
							<alepo-core:td width="27%">
								<label><alepo-core:message key="PRODUCTS_DESCRIPTION" dependson="description"/></label>
							</alepo-core:td>
							<alepo-core:td width="23%">
								<alepo-core:textarea name="description" id="description" maxchars="720"	class="">${autoregAccounts.description}</alepo-core:textarea>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="billingPolicyIndex">
							<alepo-core:td width="27%">
								<label><alepo-core:message key="PRODUCTS_ACCOUNTINDEX" dependson="billingPolicyIndex"/></label>
							</alepo-core:td>
							<alepo-core:td width="23%">
								<alepo-core:select name="billingPolicyIndex" id="billingPolicyIndex" onchange="accountDetails();">
									<option value="">None</option>
									<c:forEach items="${activeBillinPolicies}" var="billingPolicy">
										<option value="${billingPolicy.billingPolicyIndex}" <c:out value="${billingPolicy.billingPolicyIndex == autoregAccounts.billingPolicyIndex?
												'selected':''}"/>>${billingPolicy.billingPolicyName}</option>
									</c:forEach>
								</alepo-core:select>
							</alepo-core:td>
							<alepo-core:tr dependson="autoApprove">
								<alepo-core:td width="27%">
									<label><alepo-core:message key="PRODUCTS_AUTO_APPROVE" /></label>
								</alepo-core:td>
								<alepo-core:td width="23%">
									<alepo-core:check  id="autoApprove" dependson="autoApprove" checked="${autoregAccounts.autoApprove eq true}" name="autoApprove" />
								</alepo-core:td>
							</alepo-core:tr>
						</alepo-core:tr>
						<alepo-core:tr dependson="active">
						   	<alepo-core:td width="27%">
						   		<label><alepo-core:message key="ACTIVE"/></label>
						   	</alepo-core:td>
							<alepo-core:td width="23%">
					   	<% if (mode.equals("form") || mode.equals("360")) { %>
					    		<alepo-core:check name="active" checked="true"/>
					    <% } else { %>
					    		<alepo-core:check name="active" checked="${autoregAccounts.active eq true}"/>
					    <% } %>
						   </alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td colspan="3" id="alepo-products-fm-customfields" >								
									<customfields:customfields entity="Plan" recordId="<%=String.valueOf(autoregAccounts.getPlanIndex())%>" />
					      	</alepo-core:td>
				      	</alepo-core:tr>
					</table>
				</td>
				<td></td>
				<td width="50%" style="background:#EFEFEF;" valign="top">
					<legend style="padding-bottom: 5px"><alepo-core:message key="PURCHASE_AVAILABILITY_OPTION" /></legend>
					<table>
				<%	if(autoregAccounts.getStartDate() != null) {
						sd = AjaxHelper.formatDate(autoregAccounts.getStartDate());
					}
					if(autoregAccounts.getEndDate() != null) {
						ed = AjaxHelper.formatDate(autoregAccounts.getEndDate());
					}	%>
						<alepo-core:tr>
							<alepo-core:td>
								<label><alepo-core:message key="PRODUCTS_AVAILABLE_DATES"/></label>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="startDate">
							<alepo-core:td style="text-align:left;">
								<label><alepo-core:message key="PRODUCTS_START_DATE"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" name="startDate" readonly="readonly"  id="startDate"  class="dateTime notPastDate" value="<%=sd%>"></alepo-core:input> 
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="endDate">
							<alepo-core:td style="text-align:left;">
								<label><alepo-core:message key="PRODUCTS_END_DATE"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" name="endDate"  readonly="readonly" id="endDate"  class="dateTime notPastDate" value="<%=ed%>"></alepo-core:input> 
							</alepo-core:td>
						</alepo-core:tr>
					</table>
					<br/>
					<table class="taglib-search-iterator">
						<alepo-core:tr>
							<alepo-core:td dependson="availableOnDay">
								<label style="float: left"><alepo-core:message key="RESTRICT_AVAIBILITY_TO"/></label>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="availableOnDay" class="daysLabel">
							<alepo-core:td colspan="2">
						<% 	for(int i = 1; i <= 7; i++) { %>
								<label class="daysLabel"  style="display: inline;"><%=LanguageUtil.get(pageContext, "PRODUCT_DAY_"+i) %>&nbsp;&nbsp;<input type="checkbox" id="dayOfWeek_<%=i %>" class="availableOnDayChK" value="<%=i%>"/>&nbsp;&nbsp;&nbsp;&nbsp;</label>
						<%	}	 %>
								<input type="hidden" id="availableOnDay" value="<%=availableOnDay %>" name="<portlet:namespace/>availableOnDays" />
							</alepo-core:td>
						</alepo-core:tr>
					</table>
					<br />
					  <div id="alepo-products-fm-lowerpart" >
					<table class="taglib-search-iterator"  >
						<alepo-core:tr>
							<alepo-core:td dependson="productLocation">
								<label><alepo-core:message key="ALLOWED_LOCATIONS" dependson="productLocation"/></label>
							</alepo-core:td>
						<% 	if (mode.equals("form") || mode.equals("360")) { %>
								<alepo-core:td dependson="productLocation">
									<alepo-core:select name="productLocations" multiple="multiple" style="display: inline-block; margin-right: 36em;">
									<option  selected value="All">All</option>
								<% 	Map<String, String> allowedLocations = ConfUtil.getInstance().getKeyValues("allowedplanlocations", ""); 
								allowedLocations.remove("All","All");															
									for(Map.Entry<String,String> entry : allowedLocations.entrySet()) 
									{%>	
										<option value="<%=entry.getValue()%>"> <%=entry.getKey() %> </option>
									<%} %>
									</alepo-core:select>
								</alepo-core:td>
						<% } else { %>
								<alepo-core:td dependson="productLocation">
									<alepo-core:select name="productLocations"  multiple="multiple" style="display: inline-block; margin-right: 36em;">
									<option value="All" <%= locationList.contains(Long.parseLong("0")) ? "selected" :"" %>> All</option>
								<%	Map<String, String> allowedLocations = ConfUtil.getInstance().getKeyValues("allowedplanlocations", ""); 
								allowedLocations.remove("All","All");								
									for(Map.Entry<String,String> entry : allowedLocations.entrySet()) 
									{
								    %>  
											<option value="<%=entry.getValue()%>" <%= locationList.contains(Long.parseLong(entry.getValue())) ? "selected" :"" %>> <%=entry.getKey() %> </option>
								    <%} %> 											
								</alepo-core:select>
							</alepo-core:td>
						<%	}	%>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td dependson="productAffiliates">
								<label><alepo-core:message key="ALLOWED_AFFILIATES"/></label>
							</alepo-core:td>
						<% 	if (mode.equals("form") || mode.equals("360")) { %>
								<alepo-core:td dependson="productAffiliates" style="display:inline-block; margin-right:21em;">
									<input readonly="readonly" id="checkAffiliateNames" type="text" value="All"/>
										<input id="affiliate-assign-search" class="search-button" type="button" value="&nbsp;"
										onclick="javascript:modalPopup('Select Affiliate','<%=affListURL%>');"/>
										<input id="checkAffiliateIndexValue"  name="_Products_WAR_productcatalog5231_productAffiliates" type="hidden" value="All"/>					
								</alepo-core:td>
						<%	} else { %>
								<alepo-core:td dependson="productAffiliates" style="display:inline-block; margin-right:21em;">
									
								<%	if(affiliateList.size() == 1 && affiliateList.get(0) == 0) { %>
										<input readonly="readonly" id="checkAffiliateNames" type="text" value="All"/>
										<input id="affiliate-assign-search" class="search-button" type="button" value="&nbsp;"
										onclick="javascript:modalPopup('Select Affiliate','<%=affListURL%>');"/>
										<input id="checkAffiliateIndexValue"  name="_Products_WAR_productcatalog5231_productAffiliates" type="hidden" value="All"/>														
								<%}
								 else { %>
								 <input readonly="readonly" id="checkAffiliateNames" type="text" value="<%=affiliateNames%>"/>
										<input id="affiliate-assign-search" class="search-button" type="button" value="&nbsp;"
										onclick="javascript:modalPopup('Select Affiliate','<%=affListURL%>');"/>
										<input id="checkAffiliateIndexValue"  name="_Products_WAR_productcatalog5231_productAffiliates" type="hidden" value="<%=affiliateIndexes%>"/>					
										
								<% }
							    %>
									
								</alepo-core:td>
						<%	} %>			
						</alepo-core:tr>
						<alepo-core:tr dependson="allowedRoles">
							<alepo-core:td>
								<label><liferay-ui:message key="ALLOWED_ROLES" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:select name="allowedRoles"  multiple="multiple">
							<%	Set<String> preSelectedRoles = new HashSet();
								for(Map.Entry<String,Long> entry : applicationRoleMap.entrySet()) 
								{
									if(autoregAccounts.getAllowedRoles()!=null){
										preSelectedRoles = new HashSet<String>(Arrays.asList(autoregAccounts.getAllowedRoles().split(",")));
									}
							%>
									<option value="<%=entry.getKey() %>" <%=preSelectedRoles.contains(entry.getKey())?"selected='selected'":"" %>> <%=entry.getKey() %> </option>
							<% 	} %>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="tagToken">
							<alepo-core:td>
								<label><alepo-core:message key="PLAN_TAG" dependson="tagToken"/></label>
							</alepo-core:td>
							<alepo-core:td  style="display: inline-block; margin-right: 4em;">
								<alepo-core:textarea name="tagToken">${tags}</alepo-core:textarea>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
					</div>
				</td>
			</tr>
		</table>
		<input type="hidden" id='planIndex' name="planIndex" value="<%=autoregAccounts.getPlanIndex()%>"/>
		<hr/>
		<div class="actions">
	<%	if (mode.equals("form")) { %>
			<alepo-core:submit id="save-button" languageKey="SAVE" onclick="return check();" dependson="save"/>
			<input id="reset-button" type="button" value="<alepo-core:message key="RESET" />" onclick="resetProductAddForm();">
			<!--this is to add the back button for serviceoption360 this onclick function defination is writtern on servicecost_plan_include_form.jsp-->
		<%	if (request.getParameter("openingthrough360") != null) { %>
				<input id="cancel-button" class='backOnReload' type="button" value="<alepo-core:message key="CANCEL" />" onclick="bindBackButton();">
		<%	} else { %>
				<input id="cancel-button" type="button" value="<alepo-core:message key="CANCEL" />" onClick="location.href='<%=renderURL.toString() %>'">
		<%	} 
		}
		else if (mode.equals("edit")) 
		{ 
	    	if(request.getParameter("clone") != null) { %>
				<input id="clone-button" type="submit" value="<alepo-core:message key="CLONE" />" onclick="return clone();">
				<input id="cancel-button" type="button" value="<alepo-core:message key="CANCEL" />" onClick="location.href='<%=renderURL2.toString()%>'">
	<%		} else { %>
				<alepo-core:submit id="update-button" languageKey="UPDATE" onclick="return check1();" dependson="update"/>
				<input id="clone-button" class="save-button" type="button" value='<alepo-core:message key="CLONE" />' onclick="return modalPopup('<liferay-ui:message key="CLONE" />','<%=clonePlan%>');"/>
		
			<!--this is to add the back button for serviceoption360-->
			<%	if (request.getParameter("openingthrough360") != null) { %>
					<input id="cancel-button" class='backOnReload' type="button" value="<alepo-core:message key="CANCEL" />">
			<%	} else { %>
					<input id="cancel-button" type="button" value="<alepo-core:message key="CANCEL" />" onClick="location.href='<%=renderURL2.toString()%>'">	
	<%			}
			}
	    }	%>
		</div>
	</fieldset>
</form>
<style type="text/css">
	.daysLabel{
		padding-right:10px;
	}
	
	.crudform .daysLabel label {
		display: inline;
	}
</style>