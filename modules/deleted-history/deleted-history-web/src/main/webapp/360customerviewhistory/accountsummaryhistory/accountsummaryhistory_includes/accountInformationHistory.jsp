<alepo-core:div class="card customer360card accountInformationCard">
    <div class="alepo-card-header rose-gradient-background generic-text-color">
        <h4>
            <liferay-ui:message key="ACCOUNT_INFORMATION"/>
        </h4>
    </div>
    <div class="alepo-card-body">
        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="NAME"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="firstnameofuser"><%= userDetailsHistoryObject.getFirstName() %></span>
                <span class="lastnameofuser"><%= userDetailsHistoryObject.getLastName() %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="USER_ID"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="<portlet:namespace/>userId"><%= usersHistoryObject.getUserId() %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="PASSWORD"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <input type="password" readonly="readonly" value="<%= usersHistoryObject.getPassword() %>">
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="CUSTOMER_TYPE"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <%  
                    String optionIdpi12 = userDetailsHistoryObject.getUserCategory();
                    String category = "";
                    Map<String, String> paramOption1 = ConfUtil.getConfiguration("admin", "", "UserCategory");
                    for (Map.Entry<String, String> e : paramOption1.entrySet()) {
                        if (optionIdpi12.equals(e.getKey())) {
                            category = e.getValue();
                            break;
                        }
                    }
                %>
                <span class="category"><%= category %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="SUB_TYPE"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="userSubCategory"><%= userDetailsHistoryObject.getUserSubCategory() %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="ENABLE_SELF_CARE_ACCESS"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="<portlet:namespace/>enableSelfCare"><%= (usersHistoryObject.isEnableSelfCare()) ? "Enable" : "Disable" %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="LOCKOUT"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="lockoutStatus"><%= usersHistoryObject.isLockout() %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="LOCKOUT_TIME"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="lockoutTime"><%= AjaxHelper.formatDate(usersHistoryObject.getLockoutTime()) %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <hr>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="EXPIRY_DATE"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="manualExpirationDateSP"><%= AjaxHelper.formatDate(usersHistoryObject.getExpiryDate()) %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="SUSPEND_DATE"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="suspendDate"><%= AjaxHelper.formatDate(usersHistoryObject.getSuspendDate()) %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="ACTIVATION_DATE"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="activationDate"><%= AjaxHelper.formatDate(userDetailsHistoryObject.getCreateDate()) %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="FIRST_LOGON"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="firstLogonDate"><%= AjaxHelper.formatDate(usersHistoryObject.getStartDate()) %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="LAST_MODIFIED"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="lastModifiedDate"><%= AjaxHelper.formatDate(userDetailsHistoryObject.getLastModify()) %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <hr>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="DSL_STATE_ARCHIVED"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <% Date suspendDate = usersHistoryObject.getSuspendDate(); %>
                <span class="<portlet:namespace/>userActive">
                    <%= usersHistoryObject.isUserActive() ? "Active" : "Inactive" %>
                    <% if (usersHistoryObject.isUserActive() && suspendDate != null) { %>
                        : On Freeze till <%= AjaxHelper.formatDate(usersHistoryObject.getSuspensionEndDate()) %>
                    <% } %>
                </span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="DISCOUNT_POLICY_INDEX"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="discountPolicy">
                    <% 
                        String discountIndex = usersHistoryObject.getDiscountPolicyIndex();
                        if (discountIndex != null && !discountIndex.isEmpty()) {
                            String policyName = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(discountIndex)).getDiscountPolicyName();
                            out.print(policyName);
                        } else {
                            out.print("None");
                        }
                    %>
                </span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="GRACE_PERIOD_EXPIRATION"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="gracePeriodExpiration"><%= AjaxHelper.formatDate(usersHistoryObject.getGracePeriodExpiration()) %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="GRACE_PERIOD_DAYS"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <span class="gracePeriodDays"><%= usersHistoryObject.getGracePeriodDays() %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-6 col-md-6 col-xs-6">
                <label>
                    <liferay-ui:message key="USER_ACCOUNT_TYPE"/>
                </label>
            </div>
            <div class="col-lg-6 col-md-6 col-xs-6">
                <%-- Determine the user account type and display the appropriate message --%>
                <span class="userAccountType">
                    <% if (userDetailsHistoryObject.isIsMbr()) { %>
                        <liferay-ui:message key="PARENT_ACCOUNT" />
                    <% } else if (userDetailsHistoryObject.getMbrUserIndex() == 0) { %>
                        <liferay-ui:message key="INDIVIDUAL_ACCOUNT" />
                    <% } else { %>
                        <liferay-ui:message key="CHILD_ACCOUNT" />
                    <% } %>
                </span>
            </div>
        </alepo-core:div>
    </div> 
</alepo-core:div>