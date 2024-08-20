<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.subscriber.service.QrCodeHistoryLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.QrCode"%>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.qrcode.QRCodeHelper"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>

<%
    Long subscriberIndex = Long.parseLong(request.getParameter("subscriberIndex"));
    QrCode QRDetails = QrCodeLocalServiceUtil.getQrCodeBySubscriberIndex(subscriberIndex); 
    String finalQRCodeString = QRCodeHelper.createQRCode(QRDetails.getQrcodeString());
    String seperator = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "QRCodePolicy", "Separator"); 
%>

<script type="text/javascript">
    var codeString = '<%=finalQRCodeString%>';
    var splitedString =  codeString.split('<%=seperator%>');
    var activationCode = splitedString[3];
    var smdpAddress = splitedString[1];
    document.getElementById("code").innerHTML = activationCode;
    document.getElementById("smdpAddress").innerHTML = smdpAddress;

    function resendCode()
    {
    	var postData={
                "CMD":"sendQrEmail",
                "SUBSCRIBERINDEX":'<%=subscriberIndex%>'
            }
    	processAjaxPostRequest(postRequest, postData, function(err,data){
    		if(err){
    			$('#response').html('<div class="response portlet-msg-error"><liferay-ui:message key="resend_activation_link_esim_failure"/></div>');
				return;
			}
    		if(data.statusCode==0){
				$('#response').html('<div class="response portlet-msg-success"><liferay-ui:message key="resend_activation_link_esim_success"/></div>');	
                return true;
			}
		});
    }
</script>

<div class="content-tab" style="padding:20px;">
    <div id="response">    
    </div>
    <table class="taglib-search-iterator" style="white-space: nowrap;width:100%">
        <tr>
            <td style="font-weight: bold;"><liferay-ui:message key="activation_code" /></td>
            <td id="code"></td>
        </tr>
        <tr>
            <td style="font-weight: bold;"><liferay-ui:message key="smdp_address"/></td>
            <td id="smdpAddress"></td>
        </tr>
    </table>

    <div class="activationLink" style="text-align: center;padding-top: 30px;">
        <label class="activation_link" style="color:#BF0000" onclick="resendCode()"><liferay-ui:message key="resend_activation_link"/></label>
    </div>  
</div>
<div class="actions">	
    <input type="button" class="cancel-button" 	value="<liferay-ui:message key="Cancel"/>" onclick="Liferay.Popup.close(this);"/>
</div>

<style>
    .activation_link:hover
    {
        cursor: pointer;
    }
</style>