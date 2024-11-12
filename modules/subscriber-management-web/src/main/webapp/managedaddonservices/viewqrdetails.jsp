<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.subscriber.service.QrCodeHistoryLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.QrCode"%>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.qrcode.QRCodeHelper"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@ page import="java.io.ByteArrayOutputStream" %>
<%@page import="java.util.Base64"%>

<%
    Long subscriberIndex = Long.parseLong(request.getParameter("subscriberIndex"));
    QrCode QRDetails = QrCodeLocalServiceUtil.getQrCodeBySubscriberIndex(subscriberIndex);
    String finalQRCodeString = QRCodeHelper.createQRCode(QRDetails.getQrcodeString());
    QRCodeGenerator qrGenerator = new QRCodeGenerator(finalQRCodeString);
    ByteArrayOutputStream baos = qrGenerator.generateQRCodeBuffer(200, 200, "png");
    byte[] byteArray = qrGenerator.getQrByteArray(baos);
    String base64QRCode = Base64.getEncoder().encodeToString(byteArray);
    String seperator = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "QRCodePolicy", "Separator"); 
    actionURL.setParameter("CMD", "sendQrEmail");
%>

<script type="text/javascript">
    document.addEventListener('DOMContentLoaded', function() {
        var codeString = '<%=finalQRCodeString%>';
        var seperator = '<%=seperator%>';
        var splitedString = codeString.split(seperator);
        var activationCode = splitedString[2]; // Assuming the activation code is at index 2
        var smdpAddress = splitedString[1];

        if (document.getElementById("code")) {
            document.getElementById("code").innerHTML = activationCode;
        }
        if (document.getElementById("smdpAddress")) {
            document.getElementById("smdpAddress").innerHTML = smdpAddress;
        }
        // Set the QR code image src
        if (document.getElementById("qrCodeImage")) {
            document.getElementById("qrCodeImage").src = "data:image/png;base64,"+'<%=base64QRCode%>';
        }
    });

    function resendCode()
    {
    	var postData = {
                "CMD": "sendQrEmail",
                "SUBSCRIBERINDEX": '<%=subscriberIndex%>'
            };
            $.ajax({
                type: "POST",
                url: "<%=actionURL%>",
                data: postData,
                dataType: "json",
                success: function(data) {
                    if (data.statusCode == 0) {
                        $('#response').html('<div class="response portlet-msg-success"><liferay-ui:message key="resend_activation_link_esim_success"/></div>');
                        return true;
                    } else {
                        $('#response').html('<div class="response portlet-msg-error"><liferay-ui:message key="resend_activation_link_esim_failure"/></div>');
                        return;
                    }
                },
                error: function(jqXHR, textStatus, errorThrown) {
                    $('#response').html('<div class="response portlet-msg-error"><liferay-ui:message key="resend_activation_link_esim_failure"/></div>');
                    console.error("AJAX error: " + textStatus + ' : ' + errorThrown);
                    return;
                }
            });
    }

</script>

<div class="content-tab" style="padding:20px;">
    <div id="response">    
    </div>
    <img id="qrCodeImage" class="px-7" alt="QR Code"/>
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
<div class="actions alepo-card-footer mx-2">
    <input type="button" class="cancel-button" 	value="<liferay-ui:message key="Cancel"/>" onclick="Liferay.Popup.close(this);"/>
</div>

<style>
    .activation_link:hover
    {
        cursor: pointer;
    }
</style>