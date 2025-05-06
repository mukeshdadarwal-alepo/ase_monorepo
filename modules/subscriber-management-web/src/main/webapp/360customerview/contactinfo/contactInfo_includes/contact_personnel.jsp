
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.alepo.se.crm.billing.service.*"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>

<%
    PortletURL personnelDetailsActionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	personnelDetailsActionURL.setParameter("CMD", "updatePersonalDetails");
	personnelDetailsActionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openUpdatePopup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	openUpdatePopup.setParameter("mvcPath", "/360customerview/contactinfo/updateUsers.jsp");
	openUpdatePopup.setParameter("CMD", "OpenUpdatePopup"); 
	openUpdatePopup.setParameter("formId", "personneldetails-fm");
	openUpdatePopup.setParameter("operationComment", "operationComment1"); 
	openUpdatePopup.setWindowState(LiferayWindowState.POP_UP);
	
	String _configDateFormat = GetterUtil.getString(ConfUtil.get("admin.date.format")).trim();
	Map<String, String> paramPreferredLanguage = ConfUtil.getInstance().getConfiguration("admin", "", "PreferredLanguage");
	
	SimpleDateFormat configDateFormater = new SimpleDateFormat(_configDateFormat);
	Map<String, String> securityQuestionMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","SecurityQuestion");
	Map<String, String> preferredCurrencyMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","PreferredCurrency");
	Map<String, String> userCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","UserCategory");
	Map<String, String>	userSubCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","UserSubCategory");
	Map<String, String>	userGenderMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","UserGender");
	try
    	{
	    	double unpaidAmount=0f;
	        DynamicQuery dynamicQuery = BillsLocalServiceUtil.dynamicQuery();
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
    request.setAttribute("userGenderMap", userGenderMap);
    SubscriberState currentState = subscriberOj.getState();
    String availableGlobalTags = ConfUtil.getInstance().getMapValuesAsCommaSeparatedString("admin", "", "SubscriberTags");
%>


 <link href="<%=ctxPath %>/js/tagsinput/tagsinput.css?t=<%=new Date()%>" rel="stylesheet">
<script type="text/javascript" src="<%=ctxPath %>/js/tagsinput/tagsinput.js?t=<%=new Date()%>"></script>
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

jQuery(document).ready(function() {
	var val="${subscriberDetailOj.userCategory}";
	var attrVal = "${subscriberDetailOj.userCategory}";
	$("#userSubCategory").find('option').each(function(){
		$(this).remove();
	});
	if("${subscriberDetailOj.userSubCategory}"){
		$("#userSubCategory").append('<option value="">${subscriberDetailOj.userSubCategory}</option>');
	}
	$("#userSubCategory").append('<option value=""><liferay-ui:message key="--None--"/></option>');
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
								$("#userSubCategory").append('<option value="<%=value%>"><%=value%></option>');
							}		
						}
						<%
					}
				}
			}
		}
		%>
	}
	$('#firstName').val("<%=subscriberDetailOj.getFirstName()%>");
	$('#middleName').val("<%=subscriberDetailOj.getMiddleName()%>");
	$('#lastName').val("<%=subscriberDetailOj.getLastName()%>");
	makeAjaxSubmit('personneldetails-fm', false, true);
	Tags('#myTags', subscriberTagsArray,availableGlobalTagsArray,'tags');


}); 

function populateSubType(field){
	var val = $(field).val();
	var attrVal = $("option[value="+val+"]",$(field)).attr("systemKey");
	console.log('value',val);
	console.log('attrVal',attrVal);
	$("#userSubCategory").find('option').each(function(){
		$(this).remove();
	});
	$("#userSubCategory").append('<option value=""><liferay-ui:message key="--None--"/></option>');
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
							$("#userSubCategory").append('<option value="<%=value%>"><%=value%></option>');
						}
						<%
					}
				}
			}
		}
		%>
	}
}

function dobValidate()
	{
		if($('#securityQuestion').val()!='' && $('#securityAnswer').val()=='')
		{
		alert('Please enter security answer');
		$("#securityAnswer").focus();
		return false;
		}
		validateAndPopup('personneldetails-fm','Update Personal Details', '<%=openUpdatePopup.toString() %>',410,300);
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

</script>

<form id="personneldetails-fm" name="<portlet:namespace/>fm" action="<%= personnelDetailsActionURL %>" method="POST" class="crudform">
	<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
	<div class="taglib-search-iterator row px-4">
		<alepo-core:div class="col-md-6 pb-2">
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
			<alepo-core:div class="row" dependson="firstName"><label for="firstName"><alepo-core:message key="FIRST_NAME" dependson="firstName"/></label></alepo-core:div>
            <alepo-core:div class="row" dependson="firstName">
                <alepo-core:div class="col-md-3">
                    <alepo-core:div class="row" dependson="firstName">
                        <select name="<portlet:namespace/>salutation">
                            <option value=""><liferay-ui:message key=""/></option>
                            <%
                                for (String option : SalutationOptions.keySet())
                                    {
                            %>
                            <option
                                <%=(salutationSelected.equalsIgnoreCase(option)) ? "selected" : ""%>
                                value="<%=option%>"><%=SalutationOptions.get(option)%></option>
                            <%}%>
                        </select>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-9 pr-4">
                    <alepo-core:div class="row pb-2" dependson="firstName">
                        <alepo-core:input type="text" maxchars="384"  id="firstName" name="firstName" value="${subscriberDetailOj.firstName}"> </alepo-core:input>
                    </alepo-core:div>
                </alepo-core:div>
                
            </alepo-core:div>

            <alepo-core:div class="row"><label for="middleName"><alepo-core:message key="MIDDLE_NAME" dependson="middleName"/></label></alepo-core:div>
            <alepo-core:div class="row pb-2" dependson="middleName">
                <alepo-core:input type="text" maxchars="120"  id="middleName" name="middleName" value="${subscriberDetailOj.middleName}"> </alepo-core:input>
            </alepo-core:div>

            <alepo-core:div class="row"> <label for="lastName"><alepo-core:message key="LAST_NAME" dependson="lastName"/>    </label></alepo-core:div>
            <alepo-core:div class="row pb-2">
                <alepo-core:input type="text" maxchars="120" id="lastName" name="lastName" value="${subscriberDetailOj.lastName}"> </alepo-core:input>
            </alepo-core:div>
			<alepo-core:div dependson="gender">
    			<alepo-core:div class="row">
        			<label for="gender">
		            	<alepo-core:message key="GENDER" />
	        		</label>
    			</alepo-core:div>
    			<alepo-core:div dependson="gender" class="row pb-2">
        			<alepo-core:select name="Gender">
            			<option value="">
                			<liferay-ui:message key="--None--"/>
            			</option>
            			<c:forEach items="${userGenderMap}" var="userGenderEntry">
                			<option value="${userGenderEntry.key}" <c:out value="${subscriberDetailOj.gender==userGenderEntry.key?'selected':''}"/>>
                    			${userGenderEntry.value}
                			</option>
            			</c:forEach>                            
        			</alepo-core:select>    
    			</alepo-core:div>                            
			</alepo-core:div>
			<alepo-core:div dependson="dateOfBirth">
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
            <alepo-core:div class="row"><label for="dateOfBirth1"><alepo-core:message key="DATE_OF_BIRTH" dependson="dateOfBirth1"/></label></alepo-core:div>
            <alepo-core:div class="row pb-2" dependson="dateOfBirth">
            	<input type="hidden" name="<portlet:namespace/>dateOfBirth1" id="dateOfBirth_Field" readonly="readonly"   value="<%=displayDOB%>"/>
				<alepo-core:input type="text" name="dateOfBirth" readonly="readonly"  id="dateOfBirth"  class="dateTime notFutureDate" value="<%=hiddenDOB%>"></alepo-core:input> 
            </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row"><label for="userIdentificationNo"><alepo-core:message key="NATIONALID_PASSPORT" dependson="userIdentificationNo"/></label></alepo-core:div>
            <alepo-core:div id="test" class="row pb-2" dependson="userIdentificationNo">
                <alepo-core:input type="text" maxchars="50" id="userIdentificationNo" name="userIdentificationNo" value="${subscriberDetailOj.userIdentificationNo}"> </alepo-core:input>
            </alepo-core:div>

			<% if(subscriberOj.getReferredByUserIndex() == null || subscriberOj.getReferredByUserIndex() == 0) { %>
			        <alepo-core:div class="row" dependson="referredByUserIndex"><label> <alepo-core:message key="REFERRED_BY_USER" /></label></alepo-core:div>
			        <alepo-core:div class="row pb-2"><input type="hidden" name="referredByUserIndex" id="userIndex"/>
			            <portlet:renderURL var="referredByUrl" windowState="pop_up">
			                <portlet:param name="mvcPath" value="/addcustomerwizard/referredByUser_popup.jsp" />
			                <portlet:param name="CMD" value="referreduser_popup" />
			                <portlet:param name="currentUserIndex" value="<%=String.valueOf(subscriberOj.getSubscriberIndex())%>" />
			            </portlet:renderURL>
			            <alepo-core:buttonsearch id="referredByUserId" readOnly="readonly" buttonId="affiliate-TRANSFERTO-search" buttonName="searchReferingUser" buttonClass="" name="referredByUserId" popuptitle="REFERRED_BY_USER" modalurl="<%=referredByUrl.toString()%>" popupwidth="900" popupheight="600" popupId="" />
			        </alepo-core:div>
			<% } else { %>
			    <alepo-core:div class="row pt-2" dependson="referredByUserIndex">
			        <alepo-core:div class="col-md-3 px-0">
			            <label for="referredByUserIndex"><alepo-core:message key="REFERRED_BY_USER" dependson="referredByUserIndex"/></label>
			        </alepo-core:div>
			        <alepo-core:div class="col-md-9 px-0">
			            <span><%=(subscriberOj.getReferredByUserIndex()!=null && subscriberOj.getReferredByUserIndex()!=0)?SubscriberLocalServiceUtil.getSubscriber(subscriberOj.getReferredByUserIndex().longValue()).getSubscriberId():""%></span>
			            <input type="hidden" name="referredByUserIndex" value="<%=(subscriberOj.getReferredByUserIndex()!=null)?subscriberOj.getReferredByUserIndex():""%>" />
			        </alepo-core:div>
			    </alepo-core:div>
			<% } %>
			<alepo-core:div class="row pb-2 pt-3">
        		<alepo-core:div class="col-md-3 px-0">
            		<label for="referralCount"><alepo-core:message key="REFFERAL_COUNT" dependson="referralCount"/></label>
        		</alepo-core:div>
        		<alepo-core:div class="col-md-9 px-0">
            		<span>${subscriberOj.referralCount == null ? '0':subscriberOj.referralCount}</span>
        		</alepo-core:div>
    		</alepo-core:div>
		</alepo-core:div>
        <alepo-core:div class="col-md-6 pb-2">
            <alepo-core:div class="row"><label for="company"><alepo-core:message key="COMPANY_NAME" dependson="company" /></label></alepo-core:div>
            <alepo-core:div class="row pb-2" dependson="company">
                <alepo-core:input type="text" maxchars="180" id="company" name="company" value="${subscriberDetailOj.company}"> </alepo-core:input>
            </alepo-core:div>
            <alepo-core:div class="row"><label for="language"><alepo-core:message key="LANGUAGE" dependson="preferredLanguage"/></label></alepo-core:div>
            <alepo-core:div class="row pb-2" dependson="preferredLanguage">
                <alepo-core:select name="language" >
                    <c:forEach items="${preferredLanguageMap}" var="preferredLanguage">
                        <option value="${preferredLanguage.key}" <c:out value="${subscriberDetailOj.language == preferredLanguage.key ? 'selected' : '' }"/> >${preferredLanguage.value}</option>
                    </c:forEach>
                </alepo-core:select>
                <span></span>
            </alepo-core:div>
            <alepo-core:div class="row"><label for="preferredCurrency"><alepo-core:message key="PREFERRED_CURRENCY" dependson="preferredCurrency" /></label></alepo-core:div>
            <alepo-core:div class="row pb-2" dependson="preferredCurrency">
                <alepo-core:select name="preferredCurrency"  onchange="preferredCurrencySwitch();" id="preferredCurrency">
                    <c:forEach items="${preferredCurrencyMap}" var="preferredCurrencyEntry">
                        <option value="${preferredCurrencyEntry.key}" <c:out value="${subscriberDetailOj.preferredCurrency==preferredCurrencyEntry.key?'selected':''}"/>>${preferredCurrencyEntry.key}</option>
                    </c:forEach>
                </alepo-core:select>
            </alepo-core:div>
            <alepo-core:div class="row"><label for="userCategory"><alepo-core:message key="CUSTOMER_TYPE" dependson="userCategory"/></label></alepo-core:div>
            <alepo-core:div class="row pb-2" dependson="userCategory">
                <alepo-core:select name="userCategory" onchange="populateSubType(this)">
                    <c:forEach items="${userCategoryMap}" var="userCategoryEntry">
                        <option systemKey="${userCategoryEntry.key}" value="${userCategoryEntry.key}" <c:out value="${subscriberDetailOj.userCategory==userCategoryEntry.key?'selected':''}"/>>${userCategoryEntry.value}</option>
                    </c:forEach>
                </alepo-core:select>
            </alepo-core:div>
            <alepo-core:div class="row">
                <label><alepo-core:message key="SUB_TYPE" dependson="userSubCategory"/></label>
            </alepo-core:div>
            <alepo-core:div class="row pb-2">
                <alepo-core:select class="alepo-customtag-element" name="userSubCategory" id="userSubCategory">
                    <option value=""><liferay-ui:message key="--None--"/></option>
                </alepo-core:select>
            </alepo-core:div>
            <alepo-core:div class="row"><label><alepo-core:message key="SECURITY_QUESTION" dependson="securityQuestion"/></label></alepo-core:div>
            <alepo-core:div class="row pb-2" dependson="securityQuestion">
                <alepo-core:select name="securityQuestion"   >
                    <option value="">Choose One</option>
                    <c:forEach items="${securityQuestionMap}" var="securityQuestionEntry">
                        <option value="${securityQuestionEntry.key}" <c:out value="${subscriberDetailOj.securityQuestion==securityQuestionEntry.key?'selected':''}"/>>${securityQuestionEntry.value}</option>
                    </c:forEach>
                </alepo-core:select>
            </alepo-core:div>
            <alepo-core:div class="row"><label><alepo-core:message key="SECURITY_ANSWER" dependson="securityAnswer"/></label></alepo-core:div>
            <alepo-core:div class="row pb-2" dependson="securityAnswer">
                <alepo-core:input type="text" maxchars="150" id="securityAnswer" name="securityAnswer" value="${subscriberDetailOj.securityAnswer}"> </alepo-core:input>
            </alepo-core:div>
            <alepo-core:div class="row"><label><alepo-core:message key="SUBSCRIBER_TAGS" dependson="tags"/></label></alepo-core:div>
			<alepo-core:div class="row" dependson="tags">
				<div class="scrollContainer">
					<div class="tagContainer">
						<div id="myTags" class="simple-tags autocomplete" ></div>
					</div>
				</div>
				<input type="hidden" id="tags" name="tags" value="${subscriberDetailOj.tags}"/>
			</alepo-core:div>
        </alepo-core:div>
	</div>
	<br/>
	<br/>
	<div class="actions alepo-card-footer mx-2">
		<%if(currentState != SubscriberState.FINALIZED && isShowable("updatePersonalDetails")){%>
			<alepo-core:button class="update-button" id="update-button" languageKey="UPDATE" onclick="return dobValidate();" iconClass="fa-solid fa-floppy-disk btn-icon" dependson="updatePersonalDetails"/>
		<%}%>
		<input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment1" />
	</div>
</form>