<%--
/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
--%>

<%@ include file="/init.jsp" %>
<%@ page import="com.liferay.document.library.kernel.service.DLAppLocalServiceUtil" %>
<%@ page import="com.liferay.document.library.kernel.model.DLFolderConstants" %>
<%@ page import="com.liferay.portal.kernel.repository.model.FileEntry" %>
<%@ page import="com.liferay.portal.kernel.util.CookieKeys" %>
<%@ page import="com.liferay.portal.kernel.util.Validator" %>
<c:choose>
	<c:when test="<%= themeDisplay.isSignedIn() %>">

		<%
		String signedInAs = HtmlUtil.escape(user.getFullName());

		if (themeDisplay.isShowMyAccountIcon() && (themeDisplay.getURLMyAccount() != null)) {
			String myAccountURL = String.valueOf(themeDisplay.getURLMyAccount());

			signedInAs = "<a class=\"signed-in\" href=\"" + HtmlUtil.escape(myAccountURL) + "\">" + signedInAs + "</a>";
		}
		%>

		<liferay-ui:message arguments="<%= signedInAs %>" key="you-are-signed-in-as-x" translateArguments="<%= false %>" />
	</c:when>
	<c:otherwise>

		<%
		String formName = "loginForm";

		if (windowState.equals(LiferayWindowState.EXCLUSIVE)) {
			formName += "Modal";
		}

		String redirect = ParamUtil.getString(request, "redirect");

		String login = (String)SessionErrors.get(renderRequest, "login");

		if (Validator.isNull(login)) {
			login = LoginUtil.getLogin(request, "login", company);
		}

		String password = StringPool.BLANK;
		boolean rememberMe = ParamUtil.getBoolean(request, "rememberMe");

		if (Validator.isNull(authType)) {
			authType = company.getAuthType();
		}
		%>
		<%
        String logoLightPath = themeDisplay.getTheme().getSetting("light-logo");
        String logoDarkPath = themeDisplay.getTheme().getSetting("dark-logo");
        String defaultLightPath = themeDisplay.getPathThemeImages() + "/logo/logo-light.png";
        String defaultDarkPath = themeDisplay.getPathThemeImages() + "/logo/logo-dark.png";
        boolean isDarkTheme = GetterUtil.getBoolean(CookieKeys.getCookie(request, "darkTheme"), false);

        // Generate document library URLs if custom logos exist
        if (Validator.isNotNull(logoLightPath)) {
            try {
                FileEntry lightFileEntry = DLAppLocalServiceUtil.getFileEntry(
                    themeDisplay.getScopeGroupId(),
                    DLFolderConstants.DEFAULT_PARENT_FOLDER_ID,
                    logoLightPath);
                logoLightPath = "/documents/" + themeDisplay.getScopeGroupId() + "/" +
                    lightFileEntry.getFolderId() + "/" + lightFileEntry.getTitle();
            } catch (Exception e) {
                logoLightPath = defaultLightPath;
            }
        }

        if (Validator.isNotNull(logoDarkPath)) {
            try {
                FileEntry darkFileEntry = DLAppLocalServiceUtil.getFileEntry(
                    themeDisplay.getScopeGroupId(),
                    DLFolderConstants.DEFAULT_PARENT_FOLDER_ID,
                    logoDarkPath);
                logoDarkPath = "/documents/" + themeDisplay.getScopeGroupId() + "/" +
                    darkFileEntry.getFolderId() + "/" + darkFileEntry.getTitle();
            } catch (Exception e) {
                logoDarkPath = defaultDarkPath;
            }
        }
        %>
        <aui:script>
            function loadLoginLogo(isDark) {
                var logoPath = isDark ?
                    '<%= Validator.isNotNull(logoDarkPath) ? logoDarkPath : defaultDarkPath %>' :
                    '<%= Validator.isNotNull(logoLightPath) ? logoLightPath : defaultLightPath %>';

                $('#loginLogo').attr('src', logoPath);
            }

            $(document).ready(function() {
                // Listen for theme changes through cookie
                document.cookie.split(';').forEach(function(c) {
                    if (c.trim().startsWith('darkTheme=')) {
                        loadLoginLogo(c.trim().split('=')[1] === 'true');
                    }
                });

                // Watch for cookie changes
                var cookieObserver = setInterval(function() {
                    document.cookie.split(';').forEach(function(c) {
                        if (c.trim().startsWith('darkTheme=')) {
                            loadLoginLogo(c.trim().split('=')[1] === 'true');
                        }
                    });
                }, 1000);
            });
        </aui:script>
		<div class="login-container">
			<portlet:actionURL name="/login/login" secure="<%= PropsValues.COMPANY_SECURITY_AUTH_REQUIRES_HTTPS || request.isSecure() %>" var="loginURL">
				<portlet:param name="mvcRenderCommandName" value="/login/login" />
			</portlet:actionURL>

			<aui:form action="<%= loginURL %>" autocomplete='<%= PropsValues.COMPANY_SECURITY_LOGIN_FORM_AUTOCOMPLETE ? "on" : "off" %>' cssClass="sign-in-form" method="post" name="<%= formName %>" onSubmit="event.preventDefault();" validateOnBlur="<%= false %>">
				<aui:input name="saveLastPath" type="hidden" value="<%= false %>" />
				<aui:input name="redirect" type="hidden" value="<%= redirect %>" />
				<aui:input name="doActionAfterLogin" type="hidden" value="<%= portletName.equals(PortletKeys.FAST_LOGIN) ? true : false %>" />

				<div class="inline-alert-container lfr-alert-container"></div>

				<liferay-util:dynamic-include key="com.liferay.login.web#/login.jsp#alertPre" />

				<c:choose>
					<c:when test='<%= SessionMessages.contains(request, "passwordSent") %>'>
						<div class="alert alert-success">
							<liferay-ui:message key="your-password-was-sent-to-the-provided-email-address" />
						</div>
					</c:when>
					<c:when test='<%= SessionMessages.contains(request, "userAdded") %>'>

						<%
						String userEmailAddress = (String)SessionMessages.get(request, "userAdded");
						String userPassword = (String)SessionMessages.get(request, "userAddedPassword");
						%>

						<div class="alert alert-success">
							<c:choose>
								<c:when test="<%= company.isStrangersVerify() || Validator.isNull(userPassword) %>">
									<liferay-ui:message key="thank-you-for-creating-an-account" />

									<c:if test="<%= company.isStrangersVerify() %>">
										<liferay-ui:message arguments="<%= HtmlUtil.escape(userEmailAddress) %>" key="your-email-verification-code-was-sent-to-x" translateArguments="<%= false %>" />
									</c:if>
								</c:when>
								<c:otherwise>
									<liferay-ui:message arguments="<%= HtmlUtil.escape(userPassword) %>" key="thank-you-for-creating-an-account.-your-password-is-x" translateArguments="<%= false %>" />
								</c:otherwise>
							</c:choose>

							<c:if test="<%= PrefsPropsUtil.getBoolean(company.getCompanyId(), PropsKeys.ADMIN_EMAIL_USER_ADDED_ENABLED) %>">
								<liferay-ui:message arguments="<%= HtmlUtil.escape(userEmailAddress) %>" key="your-password-was-sent-to-x" translateArguments="<%= false %>" />
							</c:if>
						</div>
					</c:when>
					<c:when test='<%= SessionMessages.contains(request, "userPending") %>'>

						<%
						String userEmailAddress = (String)SessionMessages.get(request, "userPending");
						%>

						<div class="alert alert-success">
							<liferay-ui:message arguments="<%= HtmlUtil.escape(userEmailAddress) %>" key="thank-you-for-creating-an-account.-you-will-be-notified-via-email-at-x-when-your-account-has-been-approved" translateArguments="<%= false %>" />
						</div>
					</c:when>
				</c:choose>
				
				<liferay-ui:error exception="<%= ConcurrentLoginException.class %>" message="max-sessions-exceeded" />
				<liferay-ui:error exception="<%= AuthException.class %>">
					<c:choose>
						<c:when
							test="<%=SessionMessages.contains(request, "license-expired")%>">
							<%
							    String licenseExpired = (String) SessionMessages.get(request, "license-expired");
							%>
							<liferay-ui:message key="<%=HtmlUtil.escape(licenseExpired)%>" />
						</c:when>
						<c:otherwise>
							<liferay-ui:message key="authentication-failed" />
						</c:otherwise>
					</c:choose>
				</liferay-ui:error>
				<liferay-ui:error exception="<%= CompanyMaxUsersException.class %>" message="unable-to-log-in-because-the-maximum-number-of-users-has-been-reached" />
				<liferay-ui:error exception="<%= CookieNotSupportedException.class %>" message="authentication-failed-please-enable-browser-cookies" />
				<liferay-ui:error exception="<%= NoSuchUserException.class %>" message="authentication-failed" />
				<liferay-ui:error exception="<%= PasswordExpiredException.class %>" message="your-password-has-expired" />
				<liferay-ui:error exception="<%= UserEmailAddressException.MustNotBeNull.class %>" message="please-enter-an-email-address" />
				<liferay-ui:error exception="<%= UserLockoutException.LDAPLockout.class %>" message="this-account-is-locked" />

				<liferay-ui:error exception="<%= UserLockoutException.PasswordPolicyLockout.class %>">

					<%
					UserLockoutException.PasswordPolicyLockout ule = (UserLockoutException.PasswordPolicyLockout)errorException;
					%>

					<c:choose>
						<c:when test="<%= ule.passwordPolicy.isRequireUnlock() %>">
							<liferay-ui:message key="this-account-is-locked" />
						</c:when>
						<c:otherwise>
							<liferay-ui:message arguments="<%= ule.user.getUnlockDate() %>" key="this-account-is-locked-until-x" translateArguments="<%= false %>" />
						</c:otherwise>
					</c:choose>
				</liferay-ui:error>

				<liferay-ui:error exception="<%= UserPasswordException.class %>" message="authentication-failed" />
				<liferay-ui:error exception="<%= UserScreenNameException.MustNotBeNull.class %>" message="the-screen-name-cannot-be-blank" />

				<liferay-util:dynamic-include key="com.liferay.login.web#/login.jsp#alertPost" />

				<aui:fieldset>

					<%
					String loginLabel = null;

					if (authType.equals(CompanyConstants.AUTH_TYPE_EA)) {
						loginLabel = "email-address";
					}
					else if (authType.equals(CompanyConstants.AUTH_TYPE_SN)) {
						loginLabel = "screen-name";
					}
					else if (authType.equals(CompanyConstants.AUTH_TYPE_ID)) {
						loginLabel = "id";
					}
					%>
					<div class="mb-3">
                            <img id="loginLogo"
                                 alt="<%= company.getName() %>"
                                 class="mr-2"
                                 height="65"
                                 src="<%= isDarkTheme ? (Validator.isNotNull(logoDarkPath) ? logoDarkPath : defaultDarkPath) :
                                                      (Validator.isNotNull(logoLightPath) ? logoLightPath : defaultLightPath) %>" />
                    </div>
					<p class="login">Login</p>
					<aui:input autoFocus="<%= windowState.equals(LiferayWindowState.EXCLUSIVE) || windowState.equals(WindowState.MAXIMIZED) %>" cssClass="clearable" label="<%= loginLabel %>" name="login" showRequiredLabel="<%= false %>" type="text" value="<%= login %>">
						<aui:validator name="required" />
					</aui:input>

					<aui:input name="password" showRequiredLabel="<%= false %>" type="password" value="<%= password %>">
						<aui:validator name="required" />
					</aui:input>
					<%@ include file="/navigation.jspf" %>
					<span id="<portlet:namespace />passwordCapsLockSpan" style="display: none;color: #ff3d57;font-weight: 700;">*<liferay-ui:message key="caps-lock-is-on" /></span>

					<c:if test="<%= company.isAutoLogin() && !PropsValues.SESSION_DISABLED %>">
						<aui:input style="padding-top: 15px !important;" checked="<%= rememberMe %>" name="rememberMe" type="checkbox" />
					</c:if>
				</aui:fieldset>

				<aui:button-row>
					<aui:button type="submit" style="width: 100% !important;" value="sign-in" />
				</aui:button-row>
				<c:if test="<%= keycloakEnabled %>">
					<aui:button-row>
						<hr>
						<div class="form-group form-inline or-sign-in-with-wrapper"> 
							<label><liferay-ui:message key="or-sign-in-with" /></label>
						</div>
					</aui:button-row>
					<aui:button-row>
						<aui:button type="button" style="width: 100% !important;" value="sign-in-with-sso" onclick="location.href='/c/portal/login'" />
					</aui:button-row>	
				</c:if>
			</aui:form>
		</div>

		<aui:script sandbox="<%= true %>">
			var form = AUI.$(document.<portlet:namespace /><%= formName %>);

			form.on(
				'submit',
				function(event) {
					<c:if test="<%= Validator.isNotNull(redirect) %>">
						var redirect = form.fm('redirect');

						if (redirect) {
							var redirectVal = redirect.val();

							redirect.val(redirectVal + window.location.hash);
						}
					</c:if>

					submitForm(form);
				}
			);

			form.fm('password').on(
				'keypress',
				function(event) {
					Liferay.Util.showCapsLock(event, '<portlet:namespace />passwordCapsLockSpan');
				}
			);
		</aui:script>
	</c:otherwise>
</c:choose>
<!-- Remove craete account link from login page based on the property setting in portal-ext.properties  -->
<script type="text/javascript">
<%if(!alepoStrangersAllowed){%>
	$('.login-container .navigation ul').children().each(function(){
		var navigationLink = $(this).children('a').attr('href');
		if(navigationLink.indexOf('create_account')>0){
			$(this).remove();
		}
	});
<%}%>
</script>
<style>
.or-sign-in-with-wrapper{
	padding: 10px;
	display: block;
	text-align: center;
	text-transform: uppercase;
}
</style>