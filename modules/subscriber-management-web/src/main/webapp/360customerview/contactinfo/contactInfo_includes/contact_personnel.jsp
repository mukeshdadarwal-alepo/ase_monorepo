<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.util.PropsValues"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.LocaleUtil"/>
<jsp:directive.page import="java.text.DateFormat"/>
<jsp:directive.page import="java.text.SimpleDateFormat"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import="java.util.Map"/>
<jsp:directive.page import="java.util.Iterator"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.constants.SubscriberState"/>

<%
    PortletURL personnelDetailsActionURL = renderResponse.createActionURL();
	personnelDetailsActionURL.setParameter("struts_action", "/ase/customerview_action");
	personnelDetailsActionURL.setParameter("CMD", "updatePersonalDetails");
	personnelDetailsActionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openUpdatePopup = renderResponse.createRenderURL();
	openUpdatePopup.setParameter("struts_action", "/ase/customerdetailsdelete_action");
	openUpdatePopup.setParameter("CMD", "OpenUpdatePopup"); 
	openUpdatePopup.setParameter("formId", "personneldetails-fm");
	openUpdatePopup.setParameter("operationComment", "operationComment1"); 
	openUpdatePopup.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	String _configDateFormat = GetterUtil.getString(ConfUtil.get("admin.date.format")).trim();
	Map<String, String> paramPreferredLanguage = ConfUtil.getInstance().getConfiguration("admin", "", "PreferredLanguage");
	
	SimpleDateFormat configDateFormater = new SimpleDateFormat(_configDateFormat);
	Map<String, String> securityQuestionMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","SecurityQuestion");
	Map<String, String> preferredCurrencyMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","PreferredCurrency");
	Map<String, String> userCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","UserCategory");
	Map<String, String>	userSubCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","UserSubCategory");
	try
    	{
	    	double unpaidAmount=0f;
	        DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(Bills.class);
	        dynamicQuery.add(RestrictionsFactoryUtil.eq("userIndex", subscriberOj.getSubscriberIndex()));
	        dynamicQuery.add(RestrictionsFactoryUtil.ne("unpaidAmount", unpaidAmount));
	        List<Bills> billsList = (List) BillsLocalServiceUtil.dynamicQuery(dynamicQuery);
	        request.setAttribute("pendingBillCount", billsList.size());
    }
    catch (Exception e)
    {
        //logger.info("Error occured : " + e.getStackTrace());
    }
	
    request.setAttribute("securityQuestionMap", securityQuestionMap);
    request.setAttribute("preferredCurrencyMap", preferredCurrencyMap);
    request.setAttribute("userCategoryMap", userCategoryMap);
    request.setAttribute("preferredLanguageMap", paramPreferredLanguage);
    SubscriberState currentState = subscriberOj.getState();
    String availableGlobalTags = ConfUtil.getInstance().getMapValuesAsCommaSeparatedString("admin", "", "SubscriberTags");
%>
<style type="text/css">
#personneldetails-fm input[type=text]{
	width: 200px;
}
#personneldetails-fm select{
	width: 200px;
}
</style>

<link href="<%=ctxPath %>/html/js/tagsinput/tagsinput.css?t=<%=new Date()%>" rel="stylesheet">
<script type="text/javascript" src="<%=ctxPath %>/html/js/tagsinput/tagsinput.js?t=<%=new Date()%>"></script>
<script>
var availableGlobalTagsArray = [];
var subscriberTags = '${subscriberDetailOj.tags}';
var subscriberTagsArray = subscriberTags.split(",");
<%
 for(String availableSubscriberTag: availableGlobalTags.split(",")){
	 if(!availableSubscriberTag.equalsIgnoreCase("")){
		 %>
		 availableGlobalTagsArray.push('<%=availableSubscriberTag.trim()%>');
		 <%
	 }
 }
%>
const tags = new Tags('#myTags', subscriberTagsArray,availableGlobalTagsArray,'tags');

jQuery(document).ready(function() {
	var val="${subscriberDetailOj.userCategory}";
	var attrVal = "${subscriberDetailOj.userCategory}";
	$("[name=<portlet:namespace/>userSubCategory] option").each(function(){
		$(this).remove();
	});
	if("${subscriberDetailOj.userSubCategory}"){
		$("[name=<portlet:namespace/>userSubCategory]").append('<option value="">${subscriberDetailOj.userSubCategory}</option>');
	}
	$("[name=<portlet:namespace/>userSubCategory]").append('<option value=""><liferay-ui:message key="--None--"/></option>');
	if(val!=""){
		<%
		if(userSubCategoryMap !=null ){
			Iterator<String> iter = userCategoryMap.keySet().iterator();
			while(iter.hasNext()){
				String key = iter.next();
				if(userSubCategoryMap.containsKey(key)){
					String values[] = userSubCategoryMap.get(key).split(",");
					for(String value : values){
						%>
						
						if(attrVal == '<%=key%>'){
							if("${subscriberDetailOj.userSubCategory}" != "<%=value%>"){
								$("[name=<portlet:namespace/>userSubCategory]").append('<option value="<%=value%>"><%=value%></option>');
							}		
						}
						<%
					}
				}
			}
		}
		%>
	}
}); 

function populateSubType(field){
	var val = $(field).val();
	var attrVal = $("option[value="+val+"]",$(field)).attr("systemKey");
	console.log('value',val);
	console.log('attrVal',attrVal);
	$("[name=<portlet:namespace/>userSubCategory] option").each(function(){
		$(this).remove();
	});
	$("[name=<portlet:namespace/>userSubCategory]").append('<option value=""><liferay-ui:message key="--None--"/></option>');
	if(val!=""){
		<%
		if(userSubCategoryMap !=null ){
			Iterator<String> iter = userCategoryMap.keySet().iterator();
			while(iter.hasNext()){
				String key = iter.next();
				if(userSubCategoryMap.containsKey(key)){
					String values[] = userSubCategoryMap.get(key).split(",");
					for(String value : values){
						%>
						
						if(attrVal == '<%=key%>'){
							$("[name=<portlet:namespace/>userSubCategory]").append('<option value="<%=value%>"><%=value%></option>');
						}
						<%
					}
				}
			}
		}
		%>
	}
}

</script>

<fieldset>
	<legend><liferay-ui:message key="PERSONNEL_DETAILS"/></legend>
	<form id="personneldetails-fm" name="<portlet:namespace/>fm" action="<%= personnelDetailsActionURL %>" method="POST" >
		<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
		<table class="taglib-search-iterator" width="100%">
					<alepo-core:tr>
						<alepo-core:td width="50%">
							<table>
							<alepo-core:tr dependson="firstName"> 
								<%
									Map<String, String> SalutationOptions = new LinkedHashMap<String, String>();
									String salutationName = ConfUtil.getInstance().getKeyValue("salutation", "salutationKeys", "Message.properties");
									if(salutationName!=null){
										String[] salutations =  salutationName.split(",");
										for(String salutationKey: salutations ){
										SalutationOptions.put(salutationKey, salutationKey);
										}
									}
									String salutationSelected = subscriberDetailOj.getSalutation();
								%>		
									<alepo-core:td width="44%" dependson="firstName"><label for="firstName"><alepo-core:message key="FIRST_NAME" dependson="firstName"/></label></alepo-core:td>
									<alepo-core:td width="50%" dependson="firstName">
										<select style="width:45px;" name="<portlet:namespace/>salutation">
											<%
												for (String option : SalutationOptions.keySet())
													{
											%>
											<option
												<%=(salutationSelected.equalsIgnoreCase(option)) ? "selected" : ""%>
												value="<%=option%>"><%=SalutationOptions.get(option)%></option>
											<%}%>
										</select><span></span>
										<alepo-core:input type="text" style="width:152px;" maxchars="384"  id="firstName" name="firstName" value=""> </alepo-core:input>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="middleName">
									<alepo-core:td><label for="middleName"><alepo-core:message key="MIDDLE_NAME" dependson="middleName"/></label></alepo-core:td>
									<alepo-core:td dependson="middleName">	
										<alepo-core:input type="text" maxchars="120"  id="middleName" name="middleName" value=""> </alepo-core:input>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="lastName">
									<alepo-core:td> <label for="lastName"><alepo-core:message key="LAST_NAME" dependson="lastName"/>	</label></alepo-core:td>
									<alepo-core:td>
										<alepo-core:input type="text" maxchars="120" id="lastName" name="lastName" value=""> </alepo-core:input>										
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="dateOfBirth">	
								<%
									String displayDOB = "";
									String hiddenDOB = "";
									try{
										displayDOB = AjaxHelper.formatDate(subscriberDetailOj.getDateOfBirth());
										hiddenDOB = configDateFormater.format(subscriberDetailOj.getDateOfBirth());
									}
										catch(Exception e){
									}
								%>		                
								<alepo-core:td><label for="dateOfBirth1"><alepo-core:message key="DATE_OF_BIRTH" dependson="dateOfBirth1"/></label></alepo-core:td>
									<alepo-core:td dependson="dateOfBirth1">
										<input type="hidden" name="<portlet:namespace/>dateOfBirth" id="dateOfBirth_Field" readonly="readonly"   value="<%=displayDOB%>"/>
										<alepo-core:input name="dateOfBirth1" id="dateOfBirth" readonly="readonly" class="datePicker notFutureDOB"   value="<%=hiddenDOB%>"/>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="userIdentificationNo">
									<alepo-core:td><label for="userIdentificationNo"><alepo-core:message key="NATIONALID_PASSPORT" dependson="userIdentificationNo"/></label></alepo-core:td>
									<alepo-core:td id="test" dependson="userIdentificationNo">
										<alepo-core:input type="text" maxchars="50" id="userIdentificationNo" name="userIdentificationNo" value="${subscriberDetailOj.userIdentificationNo}"> </alepo-core:input>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="referralCount">
									<alepo-core:td><label for="referralCount"><alepo-core:message key="REFFERAL_COUNT" dependson="referralCount"/></label></alepo-core:td>
									<alepo-core:td>
										<span>${subscriberOj.referralCount == null ? '0':subscriberOj.referralCount}</span>	
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="referredByUserIndex">
									<alepo-core:td>
										<label for="referredByUserIndex"><alepo-core:message key="REFERRED_BY_USER"  dependson="referredByUserIndex"/></label></alepo-core:td>
									<alepo-core:td dependson="referredByUserIndex">											
										<span><%=(subscriberOj.getReferredByUserIndex()!=null)?SubscriberLocalServiceUtil	.getSubscriber(subscriberOj.getReferredByUserIndex().longValue()).getSubscriberId():""%></span>
										<input type="hidden" name="referredByUserIndex"  value="<%=(subscriberOj.getReferredByUserIndex()!=null)?subscriberOj.getReferredByUserIndex():""%>" />
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</alepo-core:td>
						<alepo-core:td width="50%">
							<table>
								<alepo-core:tr dependson="company">
									<alepo-core:td width="50%"><label for="company"><alepo-core:message key="COMPANY_NAME" dependson="company" /></label></alepo-core:td>
									<alepo-core:td width="50%" dependson="company">
										<alepo-core:input type="text" maxchars="180" id="company" name="company" value="${subscriberDetailOj.company}"> </alepo-core:input>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="preferredLanguage">
									<alepo-core:td><label for="language"><alepo-core:message key="LANGUAGE" dependson="preferredLanguage"/></label></alepo-core:td>
									<alepo-core:td dependson="preferredLanguage">
										<alepo-core:select name="language" >
											<c:forEach items="${preferredLanguageMap}" var="preferredLanguage">
												<option value="${preferredLanguage.key}" <c:out value="${subscriberDetailOj.language == preferredLanguage.key ? 'selected' : '' }"/> >${preferredLanguage.value}</option>
											</c:forEach>							
										</alepo-core:select>
										<span></span>
									</alepo-core:td>
								</alepo-core:tr>	
								<alepo-core:tr  dependson="preferredCurrency">
									<alepo-core:td><label for="preferredCurrency"><alepo-core:message key="PREFERRED_CURRENCY" dependson="preferredCurrency" /></label></alepo-core:td>
									<alepo-core:td dependson="preferredCurrency">
										<alepo-core:select name="preferredCurrency"  onchange="preferredCurrencySwitch();" id="preferredCurrency">
											<c:forEach items="${preferredCurrencyMap}" var="preferredCurrencyEntry">
												<option value="${preferredCurrencyEntry.key}" <c:out value="${subscriberDetailOj.preferredCurrency==preferredCurrencyEntry.key?'selected':''}"/>>${preferredCurrencyEntry.key}</option>
											</c:forEach>							
										</alepo-core:select>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="userCategory">
									<alepo-core:td><label for="userCategory"><alepo-core:message key="CUSTOMER_TYPE" dependson="userCategory"/></label></alepo-core:td>
									<alepo-core:td dependson="userCategory">
										<alepo-core:select name="userCategory" onchange="populateSubType(this)">
											<c:forEach items="${userCategoryMap}" var="userCategoryEntry">
												<option systemKey="${userCategoryEntry.key}" value="${userCategoryEntry.key}" <c:out value="${subscriberDetailOj.userCategory==userCategoryEntry.key?'selected':''}"/>>${userCategoryEntry.value}</option>
											</c:forEach>							
										</alepo-core:select>	
									</alepo-core:td>							
								</alepo-core:tr>
								<alepo-core:tr dependson="userSubCategory">
									<alepo-core:td>
										<label><alepo-core:message key="SUB_TYPE" dependson="userSubCategory"/></label>
									</alepo-core:td>
									<alepo-core:td>
										<alepo-core:select class="alepo-customtag-element" name="userSubCategory" id="userSubCategory">
											<option value=""><liferay-ui:message key="--None--"/></option>
										</alepo-core:select>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="securityQuestion">
									<alepo-core:td><label><alepo-core:message key="SECURITY_QUESTION" dependson="securityQuestion"/></label></alepo-core:td>
									<alepo-core:td dependson="securityQuestion">
										<alepo-core:select name="securityQuestion"   >
											<option value="">Choose One</option>
											<c:forEach items="${securityQuestionMap}" var="securityQuestionEntry">
												<option value="${securityQuestionEntry.key}" <c:out value="${subscriberDetailOj.securityQuestion==securityQuestionEntry.key?'selected':''}"/>>${securityQuestionEntry.value}</option>
											</c:forEach>							
										</alepo-core:select>								
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr	dependson="securityAnswer">
									<alepo-core:td><label><alepo-core:message key="SECURITY_ANSWER" dependson="securityAnswer"/></label></alepo-core:td>
									<alepo-core:td dependson="securityAnswer">									
										<alepo-core:input type="text" maxchars="150" id="securityAnswer" name="securityAnswer" value="${subscriberDetailOj.securityAnswer}"> </alepo-core:input>										
									</alepo-core:td>
								</alepo-core:tr>
								
								<alepo-core:tr	dependson="tags">
									<alepo-core:td><label><alepo-core:message key="SUBSCRIBER_TAGS" dependson="tags"/></label></alepo-core:td>
									<alepo-core:td dependson="tags">	
										<div class="scrollContainer">
											<div class="tagContainer">
												<div id="myTags" class="simple-tags autocomplete" ></div>
											</div>
										</div>
										<input type="hidden" id="tags" name="tags" value="${subscriberDetailOj.tags}"/>
									</alepo-core:td>
								</alepo-core:tr>
								
							</table>
						</alepo-core:td>
					</alepo-core:tr>
				</table>
			<br/>
		<hr/>
		<br/>
  <%if(currentState != SubscriberState.FINALIZED){%>
	<alepo-core:button class="update-button" id="update-button" languageKey="UPDATE" onclick="return dobValidate();" dependson="updatePersonalDetails"/>
  <%}%>
  <input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment1" />
 </form>
</fieldset>

<script type="text/javascript">
 	function dobValidate()
 	{
   		if($('#securityQuestion').val()!='' && $('#securityAnswer').val()=='')
  		{
			alert('Please enter security answer');
			$("#securityAnswer").focus();
			return false;
  		}
   		validateAndPopup('personneldetails-fm','Update Personnel Details', '<%=openUpdatePopup.toString() %>');
    	if($('#securityQuestion').val()=='')
		{
			$('[name="<portlet:namespace/>securityAnswer"]').val('');
		}
	}
 	function preferredCurrencySwitch(){
 		$("td#mytd").empty();
 		if('${pendingBillCount}'!=0){
 			if('${subscriberDetailOj.preferredCurrency}'==$('[name="<portlet:namespace/>preferredCurrency"]').val()){
 				document.getElementById("update-button").disabled = false;
 				
 			}else{
	 			$('#preferredCurrency').after('<td id="mytd"><span style="color: red;">Pay the outstanding invoice amount to change the preferred currency </span></td> ');
	 	 		document.getElementById("update-button").disabled = true; 
 			}
 		}
 		
 	}
	
	jQuery(document).ready(function() 
	{
		$('#firstName').val("<%=subscriberDetailOj.getFirstName()%>");
		$('#middleName').val("<%=subscriberDetailOj.getMiddleName()%>");
		$('#lastName').val("<%=subscriberDetailOj.getLastName()%>");
		makeAjaxSubmit('personneldetails-fm', false, true);
		$( ".datePicker" ).datepicker({
			showButtonPanel: true,
			showOn: "both",
			changeMonth: true,
			changeYear: true,
	        buttonImage: "/wintersky-theme/images/ase/calendar.png",
	        dateFormat: "MM dd, yy",
	        buttonImageOnly: true,
	        onSelect: function( selectedDate ) {	
	        	 if(selectedDate!=''){
	            	$(this).val(displayDateFormat.format(new Date(selectedDate + " 00:00:00")));
	            	$("#"+$(this).attr("id")+"_Field").val(searchDateFormat.format(new Date(selectedDate + " 00:00:00")));
	        	 }else{
	        		 $("#"+$(this).attr("id")+"_Field").val("");
	        	 }
	         }
		});
	});
</script>