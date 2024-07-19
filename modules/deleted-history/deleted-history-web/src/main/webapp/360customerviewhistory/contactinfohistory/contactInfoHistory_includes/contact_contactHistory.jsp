<alepo-core:div class="card customer360card">
    <div class="alepo-card-header rose-gradient-background generic-text-color">
        <h4>
            <liferay-ui:message key="CONTACT_DETAILS"/>
        </h4>
    </div>
    <div class="alepo-card-body">
        <input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
        <div class="row px-4 ml-4">
            <alepo-core:div class="col-md-6 pb-2">
            
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="PHONE_HOME" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>phoneHome" id="phonehome" class="<%=getRequiredClass("phoneHome")%>" <%=getDisabled("phoneHome")%> value="<%=userDetailsHistoryObject.getPhoneHome()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="PHONE_WORK" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>phoneWork" id="phonework" class="<%=getRequiredClass("phoneWork")%>" <%=getDisabled("phoneWork")%> value="<%=userDetailsHistoryObject.getPhoneWork()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="PHONE_FAX" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>phoneFax" id="phonefax" class="<%=getRequiredClass("phoneFax")%>" <%=getDisabled("phoneFax")%> value="<%=userDetailsHistoryObject.getPhoneFax()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="FAX_HOME" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>faxHome" id="faxHome" class="<%=getRequiredClass("faxHome")%>" <%=getDisabled("faxHome")%> value="<%=userDetailsHistoryObject.getFaxHome()%>" />
                    </div>
                </alepo-core:div>
                
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2">
            
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="EMAIL" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>email" id="email" maxlength="128" class="<%=getRequiredClass("email")%>" <%=getDisabled("email")%> value="<%=userDetailsHistoryObject.getEmail()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="CUSTOM_INFO5" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>customInfo5" id="customInfo5" class="<%=getRequiredClass("customInfo5")%>" <%=getDisabled("customInfo5")%> value="<%=userDetailsHistoryObject.getCustomInfo5()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="CUSTOM_INFO6" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>customInfo6" id="customInfo6" class="<%=getRequiredClass("customInfo6")%>" <%=getDisabled("customInfo6")%> value="<%=userDetailsHistoryObject.getCustomInfo6()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
                    <div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="CUSTOMER_DETAILS_MOBILE" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <input type="text" name="<portlet:namespace/>mobile" id="mobile" class="<%=getRequiredClass("mobile")%> digits" <%=getDisabled("mobile")%> value="<%=userDetailsHistoryObject.getMobile()%>" />
                    </div>
                </alepo-core:div>
                
            </alepo-core:div>
            
        </div>
    </div>
</alepo-core:div>