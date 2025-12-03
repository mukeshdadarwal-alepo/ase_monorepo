<alepo-core:div class="card customer360card">
	<alepo-core:div class="customer-card-header">
		<h4>
			<liferay-ui:message key="PERSONNEL_DETAILS"/>
		</h4>
	</alepo-core:div>
    <alepo-core:div class="alepo-card-body">
        <alepo-core:div class="row px-4">
            <input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
        </alepo-core:div>
        <alepo-core:div class="row px-4">
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                    	<label>
                        	<liferay-ui:message key="REFFERAL_COUNT" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="referralCount" class="multiSelect" readonly="readonly" value="<%=(usersHistoryObject.getReferralCount()!=null)? usersHistoryObject.getReferralCount():"0"%>" />
                    </alepo-core:div>
             </alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                    	<label>
                    		<liferay-ui:message key="COMPANY_NAME" />
                    	</label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>company" class="<%=getRequiredClass("company")%> multiSelect" <%=getDisabled("company")%> value="<%=userDetailsHistoryObject.getCompany()%>" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                        <label>
                        	<liferay-ui:message key="REFERRED_BY_USER" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="referredByUserIndex" class="multiSelect" readonly="readonly" value="<%=(usersHistoryObject.getReferredByUserIndex()!=null && usersHistoryObject.getReferralCount() > 0)?SubscriberLocalServiceUtil.getSubscriber(usersHistoryObject.getReferredByUserIndex().longValue()).getSubscriberId():""%>" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                        <label>
                        	<liferay-ui:message key="LANGUAGE" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>language" class="multiSelect" value="<%=userDetailsHistoryObject.getLanguage()%>" readonly = "readonly"/>
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                        <label>
                                <liferay-ui:message key="FIRST_NAME" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                            <input type="text" name="<portlet:namespace/>firstName" class="<%=getRequiredClass("firstName")%> multiSelect" value="<%=userDetailsHistoryObject.getFirstName()%>" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                        <label>
                        	<liferay-ui:message key="PREFERRED_CURRENCY" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>preferredCurrency" class="multiSelect" value="<%=userDetailsHistoryObject.getPreferredCurrency()%>" readonly = "readonly"/>
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                    	<label>
                    		<liferay-ui:message key="MIDDLE_NAME" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                         <input type="text" name="<portlet:namespace/>middleName" class="<%=getRequiredClass("middleName")%> multiSelect" value="<%=userDetailsHistoryObject.getMiddleName()%>" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                        <label>
                        	<liferay-ui:message key="NATIONALID_PASSPORT" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>userIdentificationNo" id="userIdentificationNo" class="<%=getRequiredClass("userIdentificationNo")%> multiSelect" <%=getDisabled("userIdentificationNo")%> value="<%=userDetailsHistoryObject.getUserIdentificationNo()%>" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                		<label>
                			<liferay-ui:message key="LAST_NAME" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>lastName" class="<%=getRequiredClass("lastName")%> multiSelect" value="<%=userDetailsHistoryObject.getLastName()%>" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        </alepo-core:div>
    </alepo-core:div>
</alepo-core:div>