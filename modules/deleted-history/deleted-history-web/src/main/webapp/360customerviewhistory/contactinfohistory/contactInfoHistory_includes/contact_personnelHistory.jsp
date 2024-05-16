<alepo-core:div class="card customer360card">
	<div class="alepo-card-header rose-gradient-background generic-text-color">
		<h4>
			<liferay-ui:message key="PERSONNEL_DETAILS"/>
		</h4>
	</div>
    <div class="alepo-card-body">
        <div class="row px-4">
            <input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
        </div>
        <div class="row px-4 ml-4">
        	<alepo-core:div class="col-md-6 pb-2">
        	
        		<alepo-core:div class="row nowrap">
        			<div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                    	<label>
                        	<liferay-ui:message key="REFFERAL_COUNT" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="referralCount" readonly="readonly" value="<%=(usersHistoryObject.getReferralCount()!=null)? usersHistoryObject.getReferralCount():"0"%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                        	<liferay-ui:message key="REFERRED_BY_USER" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="referredByUserIndex" readonly="readonly" value="<%=(usersHistoryObject.getReferredByUserIndex()!=null && usersHistoryObject.getReferralCount() > 0)?SubscriberLocalServiceUtil.getSubscriber(usersHistoryObject.getReferredByUserIndex().longValue()).getSubscriberId():""%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                                <liferay-ui:message key="FIRST_NAME" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                            <input type="text" name="<portlet:namespace/>firstName" class="<%=getRequiredClass("firstName")%>" value="<%=userDetailsHistoryObject.getFirstName()%>" />
                    </div>
                </alepo-core:div>    
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                    	<label>
                    		<liferay-ui:message key="MIDDLE_NAME" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                         <input type="text" name="<portlet:namespace/>middleName" class="<%=getRequiredClass("middleName")%>" value="<%=userDetailsHistoryObject.getMiddleName()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                	<div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                		<label>
                			<liferay-ui:message key="LAST_NAME" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>lastName" class="<%=getRequiredClass("lastName")%>" value="<%=userDetailsHistoryObject.getLastName()%>" />
                    </div>
                </alepo-core:div>
                
            </alepo-core:div>
    		<alepo-core:div class="col-md-6 pb-2">
    		
            	<alepo-core:div class="row nowrap">
                	<div class="col-lg-4 col-md-4 col-xs-4">
                    	<label>
                    		<liferay-ui:message key="COMPANY_NAME" />
                    	</label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>company" class="<%=getRequiredClass("company")%>" <%=getDisabled("company")%> value="<%=userDetailsHistoryObject.getCompany()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                        	<liferay-ui:message key="LANGUAGE" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>language" value="<%=userDetailsHistoryObject.getLanguage()%>" readonly = "readonly"/>
                    </div>
               </alepo-core:div>
               <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                        	<liferay-ui:message key="PREFERRED_CURRENCY" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>preferredCurrency" value="<%=userDetailsHistoryObject.getPreferredCurrency()%>" readonly = "readonly"/>
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                        	<liferay-ui:message key="NATIONALID_PASSPORT" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>userIdentificationNo" id="userIdentificationNo" class="<%=getRequiredClass("userIdentificationNo")%>" <%=getDisabled("userIdentificationNo")%> value="<%=userDetailsHistoryObject.getUserIdentificationNo()%>" />
                    </div>
                </alepo-core:div>
                
        	</alepo-core:div>
        	
        </div>
    </div>
</alepo-core:div>