









<style type="text/css">
.personneldetails-fm input[type="text"],input[type="password"] {
	width: 185px;
}
.personneldetails-fm textarea 
{
    height: 30px;
	width: 185px;
    min-width: 80px;
}
.personneldetails-fm select {
 min-width: 192px;
 width: 185px;
 max-width: 192px;
}
</style>
<div id="personneldetails<%=updatePage%>">
<fieldset>
	<legend><liferay-ui:message key="PERSONNEL_DETAILS"/></legend>
	<div class="card">
    <form id="personneldetails-fm<%=updatePage%>" name="<portlet:namespace/>fm" class="personneldetails-fm" method="POST">
        <input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
        <div class="row px-4">
            <div class="col-md-6 pb-2">
                <div class="row">
                    <div class="row px-4">
                        <div class="col-md-6 pb-2">
                            <div class="row"><label><liferay-ui:message key="REFFERAL_COUNT" /></label> </div>
                            <div class="row">
                                <input type="text" name="referralCount" readonly="readonly" value="<%=(usersHistoryObject.getReferralCount()!=null)? usersHistoryObject.getReferralCount():"0"%>" />
                            </div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row">
                                <label><liferay-ui:message key="REFERRED_BY_USER" /></label><%=getRequiredFont("referredByUser")%>
                            </div>
                            <div class="row">
                                <input type="text" name="referredByUserIndex" readonly="readonly" value="<%=(usersHistoryObject.getReferredByUserIndex()!=null)?SubscriberLocalServiceUtil.getSubscriber(usersHistoryObject.getReferredByUserIndex().longValue()).getSubscriberId():""%>" />
                            </div>
                        </div>
                        <% 
                        	Map<String, String> SalutationOptions = new LinkedHashMap<String, String>(); 
                        	String salutationName = ConfUtil.getInstance().getKeyValue("[salutation]", "salutationKeys", "admin.conf"); 
                        	if(salutationName!=null)
                        	{ 
                        	    String[] salutations = salutationName.split(","); 
                        	    for(String salutationKey: salutations)
                        	    {
                        	        SalutationOptions.put(salutationKey, salutationKey);
                        	    }
                        	} 
                        	String salutationSelected = userDetailsHistoryObject.getSalutation(); 
                        %>
                        <div class="col-md-6 pb-2">
                            <div class="row"><label><liferay-ui:message key="FIRST_NAME" /></label><%=getRequiredFont("firstName")%></div>
                            <div class="row">
                                <input type="text" name="<portlet:namespace/>firstName" class="<%=getRequiredClass("firstName")%>" <%=getDisabled("firstName")%> value="<%=userDetailsHistoryObject.getFirstName()%>" />
                            </div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><label> <liferay-ui:message key="MIDDLE_NAME" /></label> <%=getRequiredFont("middleName")%></div>
                            <div class="row">
                                <input type="text" name="<portlet:namespace/>middleName" class="<%=getRequiredClass("middleName")%>" <%=getDisabled("middleName")%> value="<%=userDetailsHistoryObject.getMiddleName()%>" />
                            </div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><label><liferay-ui:message key="LAST_NAME" /></label> <%=getRequiredFont("lastName")%></div>
                            <div class="row">
                                <input type="text" name="<portlet:namespace/>lastName" class="<%=getRequiredClass("lastName")%>" <%=getDisabled("lastName")%> value="<%=userDetailsHistoryObject.getLastName()%>" />
                            </div>
                        </div>
                    </div>
                </div>
                <div class="row">
                    <div class="row px-4">
                        <div class="col-md-6 pb-2">
                            <div class="row"><label><liferay-ui:message key="COMPANY_NAME" /></label> <%=getRequiredFont("company")%></div>
                            <div class="row">
                                <input type="text" name="<portlet:namespace/>company" class="<%=getRequiredClass("company")%>" <%=getDisabled("company")%> value="<%=userDetailsHistoryObject.getCompany()%>" />
                            </div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <% String[] locales = PropsValues.LOCALES; %>
                            <div class="row"><label><liferay-ui:message key="LANGUAGE" /></label> <%=getRequiredFont("language")%></div>
                            <div class="row">
                                <% String optionIdpi1 = userDetailsHistoryObject.getLanguage(); %>
                                <select name="<portlet:namespace/>language" class="<%=getRequiredClass("language")%>" <%=getDisabled("language")%>>
                                    <% for (String loc : locales) { %>
                                    <option <%=(optionIdpi1.equalsIgnoreCase(LocaleUtil.fromLanguageId(loc).getDisplayLanguage())) ? "selected" : ""%> value="<%=LocaleUtil.fromLanguageId(loc).getDisplayLanguage()%>"><%=LocaleUtil.fromLanguageId(loc).getDisplayLanguage()%></option>
                                    <% } %>
                                </select><span></span>
                            </div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><label><liferay-ui:message key="PREFERRED_CURRENCY" /></label> <%=getRequiredFont("preferredCurrency")%></div>
                            <div class="row">
                                <% 
                                	Map<String, String> PreferredCurrencyOptions = new LinkedHashMap<String, String>(); 
                                	String LocalCurrencyName = ConfUtil.getInstance().getKeyValue("[Constants]", "CurrencyName", "rbs.conf"); 
                                	String ForeignCurrencyName = ConfUtil.getInstance().getKeyValue("[Constants]", "ForeignCurrencyName", "rbs.conf"); 
                                	PreferredCurrencyOptions.put(LocalCurrencyName, LocalCurrencyName); 
                                	PreferredCurrencyOptions.put(ForeignCurrencyName, ForeignCurrencyName); 
                                	String optionIdpi2 = userDetailsHistoryObject.getPreferredCurrency(); 
                                %>
                                <select name="<portlet:namespace/>preferredCurrency" class="<%=getRequiredClass("preferredCurrency")%>" <%=getDisabled("preferredCurrency")%>>
                                    <% for (String option : PreferredCurrencyOptions.keySet()) { %>
                                    <option <%=(optionIdpi2.equalsIgnoreCase(option)) ? "selected" : ""%> value="<%=option%>"><%=PreferredCurrencyOptions.get(option)%></option>
                                    <% } %>
                                </select><span></span>
                            </div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><label><liferay-ui:message key="NATIONALID_PASSPORT" /></label> <%=getRequiredFont("userIdentificationNo")%></div>
                            <div class="row">
                                <input type="text" name="<portlet:namespace/>userIdentificationNo" id="userIdentificationNo" class="<%=getRequiredClass("userIdentificationNo")%>" <%=getDisabled("userIdentificationNo")%> value="<%=userDetailsHistoryObject.getUserIdentificationNo()%>" />
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </form>
</div>
</fieldset>
</div>

<script>
<% if(!updatePage.equals("")){%>
	$(document).ready(function() {		
			makeAjaxSubmit('personneldetails-fm<%=updatePage%>', false, true);
	});	
	function onSuccessExecute(data){		
				$("#personneldetails-fm<%=updatePage%> input,#personneldetails-fm<%=updatePage%> textarea").each(function(){
					$("#personneldetails-fm [name="+jQuery(this).attr('name')+"]").val(jQuery(this).val());	
					if($(this).attr('name') =='<portlet:namespace/>firstName' ){
						$(".firstnameofuser").html(jQuery(this).val());
					}else if($(this).attr('name') =='<portlet:namespace/>lastName' ){
						$(".lastnameofuser").html(jQuery(this).val());
					}
				});	
				$("#personneldetails-fm<%=updatePage%> select").each(function(){
					if($(this).attr('name')=='<portlet:namespace/>salutation'){
						$("#personneldetails-fm [name="+jQuery(this).attr('name')+"]").next().html("<input type='text' readonly='readonly' size='4' value='"+jQuery(":selected",this).text()+"' />");
					}else{
						$("#personneldetails-fm [name="+jQuery(this).attr('name')+"]").next().html("<input type='text' readonly='readonly' value='"+jQuery(":selected",this).text()+"' />");
					}
				});	
	}
	<% }else{ %>
		$(document).ready(function() {	
		// script to show readonly form
			jQuery(".changeBut").click(function(){
					modalPopup('<liferay-ui:message key="PERSONNEL_DETAILS"/>','<%=updateUrl%>');			
			});
			$("#personneldetails-fm<%=updatePage%> input,#personneldetails-fm<%=updatePage%> textarea").each(function(){
				jQuery(this).attr('readonly','readonly');			
			});	
			$("#personneldetails-fm<%=updatePage%> select").each(function(){
				if($(this).attr('name')=='<portlet:namespace/>salutation'){					
					jQuery(this).hide().next().html("<input type='text' readonly='readonly' size='4' value='"+jQuery(":selected",this).text()+"' />");;
				}else{
					jQuery(this).hide().next().html("<input type='text' readonly='readonly' value='"+jQuery(":selected",this).text()+"' />");;
				}
				
			});	
		});			
	<% }%>

</script>