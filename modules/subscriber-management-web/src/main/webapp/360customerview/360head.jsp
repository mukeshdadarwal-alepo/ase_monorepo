<%@page import="java.io.File"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState"%>
<%@page import="com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil" %>
<%@page import="com.alepo.se.crm.subscriber.model.UserDocuments" %>
<%@page import="com.liferay.portal.kernel.util.Base64" %>
<%@page import="java.nio.charset.StandardCharsets" %>

<!-- Include Tenant Country Configuration -->
<%@ include file="../tenant-country-config.jsp" %>

<!-- Include Phone Formatter JavaScript -->
<script src="<%=request.getContextPath()%>/js/phone-formats-config.js"></script>
<script src="<%=request.getContextPath()%>/js/phone-formatter-generic.js"></script>

<%
	String dir="documents"+File.separator;
	request.setAttribute("dir", dir);

	String recordId = new String(Base64.decode(request.getParameter("recId")), StandardCharsets.UTF_8);
	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recordId));
	SubscriberState subCurrentState = subscriberObj.getState();

	PortletRequest downloadPhotoReq=  (PortletRequest) request.getAttribute("javax.portlet.request");
	PortletURL downloadPhotoURL = PortletURLFactoryUtil.create(downloadPhotoReq, themeDisplay.getPortletDisplay().getId(),
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE, Copy.NONE);
	downloadPhotoURL.setParameter("dir", dir+subscriberObj.getSubscriberId());
	downloadPhotoURL.setParameter("downloadRequest", "downloadRequest");
	UserDocuments userDocuments=UserDocumentsLocalServiceUtil.getSubscriberPic(subscriberObj.getSubscriberIndex());

	long plidValUploadDocument=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"userdocuments_WAR_subscribermanagement");
%>

<script type="text/javascript">
    $(document).ready(function() {
        // Get the subscriber state from a data attribute
        var subscriberState = '<%= subCurrentState %>';

        if(subscriberState === 'FINALIZED') {
            $("#reload-account-summary").addClass("ml-10");
        }

        // Format the mobile number in the header if PhoneFormatter is available
        if (typeof PhoneFormatter !== 'undefined' && PhoneFormatter.format) {
            var mobileElement = document.getElementById('header-mobile-display');
            if (mobileElement && mobileElement.textContent) {
                var formattedNumber = PhoneFormatter.format(mobileElement.textContent.trim());
                if (formattedNumber) {
                    mobileElement.textContent = formattedNumber;
                }
            }
        }
    });
</script>
<liferay-portlet:renderURL windowState="pop_up" varImpl="uploadPhoto" plid="<%=plidValUploadDocument%>" portletName="userdocuments_WAR_subscribermanagement">
				<portlet:param name="mvcPath" value="/userdocuments/userdocuments_form.jsp" />
				<portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex}" />
				<portlet:param name="from360" value="true" />
				<portlet:param name="uploadPhoto" value="uploadPhoto" />
				<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
</liferay-portlet:renderURL>


<div class="container-fluid px-0">
    <div class="user-profile-card mb-3">
        <div class="row px-4">
            <div class="col-8" id="header_profile_pic" dependson="profile_pic">
                <div class="row align-items-center">
                    <div class="px-0 col-auto">
                        <%if(null!=userDocuments){ %>
                            <img onClick="modalPopup('<liferay-ui:message key="UPLOAD_PIC" />', '${uploadPhoto}&CMD=uploadPhoto', 650, 375);" src="<%= downloadPhotoURL%>&fileName=${cusPojo.profilePicDocument.filePathForBrowserDisplay}" class="profile-pic"/>
                        <%}else { %>
                            <a href="javascript: void(0);"><i class="fa-solid fa-circle-user profile-pic" onClick="modalPopup('<liferay-ui:message key="UPLOAD_PIC" />', '${uploadPhoto}&CMD=uploadPhoto', 650, 375);"></i></a>
                        <%} %>
                    </div>
                    <div class="col d-flex flex-nowrap">
                            <div class="profile-name text-truncate mr-2">
                                <label title="${cusPojo.subscriberDetail.firstName} ${cusPojo.subscriberDetail.lastName}">${cusPojo.subscriberDetail.firstName} ${cusPojo.subscriberDetail.lastName}</label>
                            </div>
                            <div class="profile-number mr-2">
                                <span id="header-mobile-display">${cusPojo.subscriberDetail.mobile}</span>
                            </div>
                            <div class="profile-email text-truncate">
                                <a href="javascript:;;" onClick="modalPopup('<liferay-ui:message key="Send Email" />', '${sendMailUrl}&CMD=sendemail','800','800');" title="${cusPojo.subscriberDetail.email}">${cusPojo.subscriberDetail.email}</a>
                            </div>
                    </div>
                </div>
            </div>
            <div class="col-4 row d-flex justify-content-end">

                <alepo-core:div class="col d-flex flex-column align-items-center profile-btn" id="reload-account-summary">
                    <div class="row profile-icon"><i class="fa-solid fa-arrow-rotate-right icon-color"></i></div>
                    <div class="row profile-text"><liferay-ui:message key="REFRESH"/></div>
                </alepo-core:div>
                <%if(subCurrentState != SubscriberState.FINALIZED){%>
                <alepo-core:div class="col d-flex flex-column align-items-center profile-btn" dependson="sendSMS" onclick="sendSms();">
                    <div class="row profile-icon"><i class="fa-regular fa-comment icon-color"></i></div>
                    <div class="row profile-text-sms"><liferay-ui:message key="CUSTOMER_DETAILS_SEND_SMS"/></div>
                </alepo-core:div>
                <alepo-core:div class="col d-flex flex-column align-items-center profile-btn" dependson="sendEmail" onclick="sendEmail();">
                    <div class="row profile-icon"><i class="fa-regular fa-envelope icon-color"></i> </div>
                     <div class="row profile-text-sms"><liferay-ui:message key="CUSTOMER_DETAILS_SEND_EMAIL"/></div>
                </alepo-core:div>
                <%} %>
                <alepo-core:div class="col d-flex flex-column align-items-center profile-btn" dependson="deleteSubscriber" onClick="javascript:openDeletePopupLink();">
                    <div class="row profile-icon"><i class="fa-regular fa-trash-can icon-color"></i></div>
                    <div class="row profile-text"><liferay-ui:message key="CUSTOMER_DETAILS_DELETECUSTOMER"/></div>
                </alepo-core:div>
            </div>
        </div>
    </div>
</div>
<style>
.fa-solid.fa-circle-user{
font-size:45px !important;
}
</style>