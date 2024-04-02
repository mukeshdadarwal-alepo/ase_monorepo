<%@page import="java.io.File"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState"%>

<%
String dir="documents"+File.separator;
request.setAttribute("dir", dir);

	String recordId = (String) request.getParameter("recId");
	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recordId));
	SubscriberState subCurrentState = subscriberObj.getState();
	
	PortletRequest downloadPhotoReq=  (PortletRequest) request.getAttribute("javax.portlet.request");
	PortletURL downloadPhotoURL = PortletURLFactoryUtil.create(downloadPhotoReq, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE, Copy.NONE);
	downloadPhotoURL.setParameter("dir", dir+subscriberObj.getSubscriberId());
	downloadPhotoURL.setParameter("downloadRequest", "downloadRequest");
%>

<style>
.profile-pic{
	width:65px;
	height:65px; 
	border-radius: 100px;
	background-size: cover;
}
</style>
<liferay-portlet:renderURL windowState="pop_up" varImpl="uploadPhoto">
				<portlet:param name="mvcPath" value="/userdocuments/userdocuments_form.jsp" />
				<portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex}" />
				<portlet:param name="from360" value="true" />
				<portlet:param name="uploadPhoto" value="uploadPhoto" />
				<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
</liferay-portlet:renderURL>


<div class="container-fluid px-0">
    <div class="card p-4">
        <div class="row">
            <div class="col-6" id="header_profile_pic" dependson="profile_pic">
                <div class="row">
                    <div class="col-md-2">
                        <c:if test="${not empty cusPojo.profilePicDocument}">
                            <img onClick="modalPopup('<liferay-ui:message key="UPLOAD_PIC" />', '${uploadPhoto}&CMD=uploadPhoto');" src="<%= downloadPhotoURL%>&fileName=${cusPojo.profilePicDocument.filePathForBrowserDisplay}" class="profile-pic"/>
                        </c:if>
                        <c:if test="${empty cusPojo.profilePicDocument}">
                        <a href="javascript: void(0);">	<i class="fa-regular fa-circle-user profile-pic p-2" onClick="modalPopup('<liferay-ui:message key="UPLOAD_PIC" />', '${uploadPhoto}&CMD=uploadPhoto');"></i></a>
                        </c:if>
                    </div>
                    <div class="col-md-6">
                        <div class="row pb-1">${cusPojo.subscriberDetail.firstName} ${cusPojo.subscriberDetail.lastName}</div>
                        <div class="row pb-1">${cusPojo.subscriberDetail.mobile}</div>
                        <div class="row pb-1"><a href="javascript:;;" onClick="modalPopup('<liferay-ui:message key="Send Email" />', '${sendMailUrl}&CMD=sendemail','800','800');">${cusPojo.subscriberDetail.email}</a></div>
                    </div>
                </div>
            </div>
            <!--
            <alepo-core:td width="25%">
                <table>
                    <alepo-core:tr dependson="header_address1" id="header_address1">
                        <alepo-core:td style="padding-bottom: 0px;">
                            ${cusPojo.subscriberDetail.address1}
                        </alepo-core:td>
                    </alepo-core:tr>
                    <alepo-core:tr dependson="state" id="header_state">
                        <alepo-core:td style="padding-bottom: 0px;">
                            ${cusPojo.subscriberDetail.city}  ${cusPojo.subscriberDetail.regionName}
                        </alepo-core:td>
                    </alepo-core:tr>
                    <alepo-core:tr dependson="country" id="header_country">
                        <alepo-core:td style="padding-bottom: 0px;">
                            ${cusPojo.subscriberDetail.countryName}  ${cusPojo.subscriberDetail.zip}
                        </alepo-core:td>
                    </alepo-core:tr>
                </table>
            </alepo-core:td>
            <alepo-core:td width="25%">
                <table>
                    <alepo-core:tr dependson="header_accountStatus" id="header_accountStatus">
                        <alepo-core:td style="padding-bottom: 0px;">
                            <liferay-ui:message key="ACCOUNT_STATUS"/>:
                            <c:if test="${ cusPojo.subscriber.state eq 'ACTIVE'  }">
                                <span style="color:#31B404;font-weight:bold" class='stateOfUser'><liferay-ui:message key="${cusPojo.subscriber.state}"/>  </span>
                            </c:if>
                            <c:if test="${ cusPojo.subscriber.state ne 'ACTIVE'  }">
                                <span style="color:#980000;font-weight:bold" class='stateOfUser'><liferay-ui:message key="${cusPojo.subscriber.state}"/>  </span>
                            </c:if>
                        </alepo-core:td>
                    </alepo-core:tr>
                    <c:if test="${not empty cusPojo.subscriberDetail.affiliateName}">
                        <alepo-core:tr dependson="header_affiliate" id="header_affiliate">
                            <alepo-core:td style="padding-bottom: 0px;">
                                <liferay-ui:message key="Affiliate"/>: <liferay-ui:message key="${cusPojo.subscriberDetail.affiliateName}"/>
                            </alepo-core:td>
                        </alepo-core:tr>
                    </c:if>
                    <alepo-core:tr dependson="header_aon" id="header_aon">
                        <alepo-core:td style="padding-bottom: 0px;">
                            <liferay-ui:message key="AON"/>: <liferay-ui:message key="${cusPojo.subscriber.ageOnNetwork}"/>
                        </alepo-core:td>
                    </alepo-core:tr>
                    <alepo-core:tr dependson="header_dob" id="header_dob">
                        <c:if test="${cusPojo.subscriberDetail.isBirthDay }">
                            <alepo-core:td style="padding-bottom: 0px;">
                                <liferay-ui:message key="DOB"/>: <font style="color:#31B404;"> <b> <liferay-ui:message key="${cusPojo.subscriberDetail.dateOfBirthString}"/></b> </font>
                            </alepo-core:td>
                        </c:if>
                        <c:if test="${not cusPojo.subscriberDetail.isBirthDay }">
                            <alepo-core:td style="padding-bottom: 0px;">
                                <liferay-ui:message key="DOB"/>: <liferay-ui:message key="${cusPojo.subscriberDetail.dateOfBirthString}"/>
                            </alepo-core:td>
                        </c:if>

                    </alepo-core:tr>
                </table>
            </alepo-core:td>
            <alepo-core:td width="25%">
                <table>
                    <alepo-core:tr dependson="header_productName" id="header_productName">
                        <alepo-core:td>
                            <liferay-ui:message key="SUBSCRIPTION_NAME"/>:
                        </alepo-core:td>
                        <alepo-core:td class="td-plan">
                            ${cusPojo.subscriber.productName}
                        </alepo-core:td>
                    </alepo-core:tr>
                    <alepo-core:tr>
                        <alepo-core:td dependson="header_startDate" id="header_startDate">
                            <liferay-ui:message key="SUBSCRIBED_FROM"/>:
                        </alepo-core:td>
                        <alepo-core:td dependson="header_startDate" id="header_startDate">
                            ${cusPojo.subscriber.startDateString}
                        </alepo-core:td>
                    </alepo-core:tr>
                    <alepo-core:tr dependson="header_troubleTicket" id="header_troubleTicket">
                        <alepo-core:td colspan="2">
                            <liferay-ui:message key="TROUBLE_TICKETS"/>: <liferay-ui:message key="OPEN_ISSUES"/> ${cusPojo.troubleTicketOpenCount} | <liferay-ui:message key="ALL"/>
                            <a  style="color:#0080C0 ;cursor: pointer;" id="ttAll"  >${cusPojo.troubleTicketCount}</a>
                        </alepo-core:td>

                    </alepo-core:tr>
                </table>
            </alepo-core:td> -->
            <div class="col-6 pt-4">
                <div id="actions actions-alepo-acountSummary-fm">
                    <%if(subCurrentState != SubscriberState.FINALIZED){%>
                        <alepo-core:button id="sendSMS-button" dependson="sendSMS" class="sms-button btn btn-primary float-right" languageKey="CUSTOMER_DETAILS_SEND_SMS" onclick="sendSms();"/>
                        <alepo-core:button id="sendEmail-button" dependson="sendEmail" class="email-button btn btn-primary float-right" languageKey="CUSTOMER_DETAILS_SEND_EMAIL" onclick="sendEmail();"/>
                    <%} %>
                     <alepo-core:button id="delete-button"  class="delete-button float-right" dependson="deleteSubscriber" languageKey="CUSTOMER_DETAILS_DELETECUSTOMER"  onClick="javascript:openDeletePopupLink();" />
                     <input id="reload-account-summary" class="reset-button float-right" type="button" value="<liferay-ui:message key="REFRESH"/>" />
                </div>
            </div>
        </div>
    </div>
</div>
<style>
.fa-regular.fa-circle-user{
font-size:50px !important;
}
</style>