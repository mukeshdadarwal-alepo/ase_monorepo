<alepo-core:div class="card customer360card">
    <alepo-core:div class="customer-card-header">
        <h4>
            <liferay-ui:message key="CONTACT_DETAILS"/>
        </h4>
    </alepo-core:div>
    <alepo-core:div class="alepo-card-body">
        <input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
        <alepo-core:div class="row px-4">
            <alepo-core:div class="col-md-6 pb-2 nowrap">
            		<alepo-core:div class="row">
                        <label>
                            <liferay-ui:message key="PHONE_HOME" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>phoneHome" id="phonehome" class="<%=getRequiredClass("phoneHome")%> multiSelect" <%=getDisabled("phoneHome")%> value="<%=userDetailsHistoryObject.getPhoneHome()%>" />
                    </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2 nowrap">
            		<alepo-core:div class="row">
                        <label>
                            <liferay-ui:message key="EMAIL" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>email" id="email" maxlength="128" class="<%=getRequiredClass("email")%> multiSelect" <%=getDisabled("email")%> value="<%=userDetailsHistoryObject.getEmail()%>" />
                    </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2 nowrap">
            		<alepo-core:div class="row">
                        <label>
                            <liferay-ui:message key="PHONE_WORK" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>phoneWork" id="phonework" class="<%=getRequiredClass("phoneWork")%> multiSelect" <%=getDisabled("phoneWork")%> value="<%=userDetailsHistoryObject.getPhoneWork()%>" />
                    </alepo-core:div>
            </alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2 nowrap">    
				<alepo-core:div class="row">
                        <label>
                            <liferay-ui:message key="PHONE_FAX" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>phoneFax" id="phonefax" class="<%=getRequiredClass("phoneFax")%> multiSelect" <%=getDisabled("phoneFax")%> value="<%=userDetailsHistoryObject.getPhoneFax()%>" />
                    </alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2 nowrap">
			        <alepo-core:div class="row">
                        <label>
                            <liferay-ui:message key="CUSTOM_INFO6" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>customInfo6" id="customInfo6" class="<%=getRequiredClass("customInfo6")%> multiSelect" <%=getDisabled("customInfo6")%> value="<%=userDetailsHistoryObject.getCustomInfo6()%>" />
                    </alepo-core:div>
			</alepo-core:div>        
			<alepo-core:div class="col-md-6 pb-2 nowrap">      
					<alepo-core:div class="row">
                        <label>
                            <liferay-ui:message key="FAX_HOME" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>faxHome" id="faxHome" class="<%=getRequiredClass("faxHome")%> multiSelect" <%=getDisabled("faxHome")%> value="<%=userDetailsHistoryObject.getFaxHome()%>" />
                    </alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2 nowrap"> 
					<alepo-core:div class="row">
                        <label>
                            <liferay-ui:message key="CUSTOMER_DETAILS_MOBILE" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>mobile" id="mobile" class="<%=getRequiredClass("mobile")%> digits multiSelect" <%=getDisabled("mobile")%> value="<%=userDetailsHistoryObject.getMobile()%>" />
                    </alepo-core:div>
			</alepo-core:div> 
        </alepo-core:div>
    </alepo-core:div>
</alepo-core:div>