<%@page import="java.text.DateFormat"%>
<%@page import="com.liferay.portal.model.Layout"%>
<%@page import="java.io.File"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.constants.SubscriberState"%>
<jsp:directive.page isELIgnored="false"/>

<%
String dir="documents"+File.separator;
request.setAttribute("dir", dir);

	String recordId = (String) request.getParameter("recId");
	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recordId));
	SubscriberState subCurrentState = subscriberObj.getState();
%>

<liferay-portlet:renderURL windowState="exclusive" varImpl="uploadPhoto">
				<portlet:param name="struts_action" value="/ase/openPageOn360Action" />
				<portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex}" />
				<portlet:param name="uploadPhoto" value="uploadPhoto" />
				<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
			</liferay-portlet:renderURL>
			
<liferay-portlet:resourceURL  varImpl="downloadPhoto">
				<portlet:param name="struts_action" value="/ase/openPageOn360Action" />
				<portlet:param name="dir" value="${dir}${cusPojo.subscriber.subscriberId}" />
				<portlet:param name="downloadRequest" value="downloadRequest" />
				<portlet:param name="fileName" value="${cusPojo.profilePicDocument.filePathForBrowserDisplay}" />
			</liferay-portlet:resourceURL>

<div  class="boxshadowWrapper">			
<table class="taglib-search-iterator 360head" style="width:100%">
	<alepo-core:tr>
		<alepo-core:td width="65%">
			<table>
				<alepo-core:tr id="header_profile_pic" dependson="profile_pic">
					<alepo-core:td>
					<c:if test="${not empty cusPojo.profilePicDocument}">
						<img onClick="modalPopup('<liferay-ui:message key="UPLOAD_PIC" />','${uploadPhoto}&CMD=uploadPhoto');" src="${downloadPhoto}" class="profile-pic"  />
					</c:if>
					<c:if test="${empty cusPojo.profilePicDocument}">
					<a href="javascript: void(0);">						
					<div onClick="modalPopup('<liferay-ui:message key="UPLOAD_PIC" />','${uploadPhoto}&CMD=uploadPhoto');"  class="profile-pic"  ></div>
					</a>
					</c:if>
					</alepo-core:td>
					<alepo-core:td valign="top;">
						<table>
							<tr>
								<td class="boldName">${cusPojo.subscriberDetail.firstName} ${cusPojo.subscriberDetail.lastName}</td>
							</tr>
							<tr>
								<td>${cusPojo.subscriberDetail.mobile}</td>
							</tr>
							<tr>
								<td>
									<a style="color:#0080C0" href="javascript: void(0);" onClick="modalPopup('<liferay-ui:message key="Send Email" />','${sendMailUrl}&CMD=sendemail');">${cusPojo.subscriberDetail.email}</a>
								</td>
							</tr>
						
						</table>
					</alepo-core:td>					
				</alepo-core:tr>
			</table>
		</alepo-core:td>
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
		
		<alepo-core:td width="35%">
	<div id="actions-alepo-acountSummary-fm">
		<!-- Will refresh the current tab on 360 and 360 head -->
		<input id="reload-account-summary" class="reset-button" type="button" onclick="reloadAccountSummary();" value="<liferay-ui:message key="REFRESH"/>" />
		<alepo-core:button id="delete-button"  class="delete-button" dependson="deleteSubscriber" languageKey="CUSTOMER_DETAILS_DELETECUSTOMER"  onClick="javascript:openDeletePopupLink();" />
		<%if(subCurrentState != SubscriberState.FINALIZED){%>
			<alepo-core:button id="sendSMS-button" dependson="sendSMS" class="sms-button" languageKey="CUSTOMER_DETAILS_SEND_SMS" onclick="sendSms();"/>
			<alepo-core:button id="sendEmail-button" dependson="sendEmail" class="email-button" languageKey="CUSTOMER_DETAILS_SEND_EMAIL" onclick="sendEmail();"/>
		<%} %>
	</div>
	 </alepo-core:td>
		
	</alepo-core:tr>

</table>
</div>