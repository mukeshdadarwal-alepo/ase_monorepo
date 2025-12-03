<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.subscriber.service.QrCodeHistoryLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.QrCode"%>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.qrcode.QRCodeHelper"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@ page import="java.io.ByteArrayOutputStream" %>
<%@page import="java.util.Base64"%>

<%
    String finalQRCodeString = null;
    String base64QRCode = "";
    String seperator = "";
    long serviceTransactionIndex = Long.parseLong(request.getParameter("serviceTransactionIndex"));
    try {
        Long subscriberIndex = Long.parseLong(request.getParameter("subscriberIndex"));
        QrCode QRDetails = QrCodeLocalServiceUtil.getQrCodeBySubscriberAndEntity(subscriberIndex, ServicesTransactions.class.getName(),
                serviceTransactionIndex);

        if (QRDetails != null) {
            finalQRCodeString = QRCodeHelper.createQRCode(QRDetails.getQrcodeString());
        }

        if (finalQRCodeString != null && !finalQRCodeString.trim().isEmpty()) {
            QRCodeGenerator qrGenerator = new QRCodeGenerator(finalQRCodeString);
            ByteArrayOutputStream baos = qrGenerator.generateQRCodeBuffer(200, 200, "png");
            byte[] byteArray = qrGenerator.getQrByteArray(baos);
            base64QRCode = Base64.getEncoder().encodeToString(byteArray);
            seperator = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "QRCodePolicy", "Separator");
            actionURL.setParameter("CMD", "sendQrEmail");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
%>

<script type="text/javascript">
    document.addEventListener('DOMContentLoaded', function() {
        var codeString = '<%=finalQRCodeString != null ? finalQRCodeString : ""%>';

        if (!codeString || codeString.trim() === '') {
            document.getElementById('response').innerHTML = '<div class="response portlet-msg-error">QR code is not available.</div>';
            document.getElementById('qrContent').style.display = 'none';
            return;
        }

        var seperator = '<%=seperator%>';
        var splitedString = codeString.split(seperator);
        var activationCode = splitedString[2] || ''; // Default to empty string if undefined
        var smdpAddress = splitedString[1] || ''; // Default to empty string if undefined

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

    function resendCode() {
        var codeString = '<%=finalQRCodeString != null ? finalQRCodeString : ""%>';

        if (!codeString || codeString.trim() === '') {
            $('#response').html('<div class="response portlet-msg-info"><liferay-ui:message key="QR_CODE_NOT_AVAILABLE"/></div>');
            return;
        }

        var postData = {
            "CMD": "sendQrEmail",
            "SUBSCRIBERINDEX": '<%=request.getParameter("subscriberIndex")%>',
            "serviceTransactionIndex": '<%=String.valueOf(serviceTransactionIndex)%>'
        };
        $.ajax({
            type: "POST",
            url: "<%=actionURL%>",
            data: postData,
            dataType: "json",
            success: function(data) {
                if (data.statusCode == 0) {
                    $('#response').html('<div class="response portlet-msg-success"><liferay-ui:message key="resend_activation_link_esim_success"/></div>');
                } else {
                    $('#response').html('<div class="response portlet-msg-error"><liferay-ui:message key="resend_activation_link_esim_failure"/></div>');
                }
            },
            error: function(jqXHR, textStatus, errorThrown) {
                $('#response').html('<div class="response portlet-msg-error"><liferay-ui:message key="resend_activation_link_esim_failure"/></div>');
                console.error("AJAX error: " + textStatus + ' : ' + errorThrown);
            }
        });
    }
</script>

<div class="content-tab" >
    <div id="response">
    </div>
    <div id="qrContent">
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

        <div class="activationLink pt-2" style="text-align: center;">
            <a class="activation_link" onclick="resendCode()"><liferay-ui:message key="resend_activation_link"/></a>
        </div>
    </div>
</div>
<div class="actions alepo-card-footer mx-2">
    <button type="button" id="cancel" class="cancel-button" onclick="Liferay.Popup.close(this);">
        <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
    </button>
</div>

<style>
    .activation_link:hover {
        cursor: pointer;
    }
</style>