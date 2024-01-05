<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "java.time.temporal.ChronoUnit"/>
<jsp:directive.page import= "org.apache.commons.lang.time.DateUtils"/>
<jsp:directive.page import= "com.alepo.utils.AjaxHelper"/>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.constants.FeesTypeGLCodeConstant"%>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>	
<%
Log logger=LogFactoryUtil.getLog("com.alepo.purchaseContract_view_jsp");
String subscriberIndexdTC = (String) request.getParameter("subscriberIndex");
Subscriber subscriberTC = SubscriberLocalServiceUtil.getSubscriber(new Long(subscriberIndexdTC));
String productIndex=String.valueOf(subscriberTC.getProductIndex());

PortletURL renderServices=renderResponse.createRenderURL();
renderServices.setParameter("CMD","contractServicelist");
renderServices.setParameter("struts_action","/ase/openPageOn360Action");
renderServices.setParameter("planIndex",productIndex);
renderServices.setParameter("subscriberIndex",subscriberIndexdTC);
renderServices.setWindowState(LiferayWindowState.EXCLUSIVE);

PortletURL purchaseContractURL = renderResponse.createActionURL();
purchaseContractURL.setParameter("struts_action", "/ase/openPageOn360Action");
purchaseContractURL.setParameter("subscriberId", subscriberTC.getSubscriberId());
purchaseContractURL.setParameter("CMD", "purchaseContract");

Map<String, Object> responseMap = new HashMap<String, Object>();
Map<String, String>[] rowMap = null;
DelegateContext context = new DelegateContext();
context.setOperationCode("getPurchasePlansContractList");
context.setValue("planIndex",subscriberTC.getProductIndex());
context.setValue("subscriberIndex", subscriberTC.getSubscriberIndex());
DelegateResponse delegateResponse = DelegateHandler.getInstance()
        .process(context);
if (delegateResponse.getStatusCode() == 0) {
    if (delegateResponse.getKeyparamMap().size() != 0) {
        responseMap = delegateResponse.getKeyparamMap();
        if (responseMap.containsKey("rowMap")) {
            rowMap = (Map<String, String>[]) responseMap.get("rowMap");
            
        }
    }
}
%>
<script type="text/javascript">

function refreshAfterAutoRenewPage()
{
    $('#reload-account-summary').click();
}

function onSuccessExecute(data) 
{
    $("#purchaseContractSubmitBTN").hide();
    refreshAfterAutoRenewPage();
}

$(document).ready(function()
{
    makeAjaxSubmit('alepo-purchasecontract-fm', true, true);
    $("#contractViewer").css("display","none");  
    $("select").change(function()
    {
        var contractIndex=$("#contractIndex option:selected").val();
        if($("#contractIndex option:selected").val() !=0)
        {
            
            $("#contractDescription").html($("#"+contractIndex).val());
            $("#contractViewer").css("display","block"); 
            $.blockUI({ message: "<h2><img src='/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>" });
            $("#avptreepane").html($("#loadingdivcontent").html());                
            
            
			var previousrequest=$.get('<%=renderServices%>&contractIndex='+contractIndex+'',function(data){	
				$("#ServiceViewer").html(data);				
				$.unblockUI();	
			});
                 
        }
        else
        {
            $("#contractViewer").css("display","none");               
        }
   });
 });
</script>
<style type="text/css">
#contractViewer table th, #contractViewer table td {
	padding: 4px;
}

#contractViewer table tr.header {
	font-weight: bold;
	background: #eee;
	border: #999 1px solid;
}

#contractViewer table tr.header td, #contractViewer table tr.header th {
	padding: 6px;
}

#contractViewer table {
	border: #999 1px solid;
}

#ServiceViewer table th, #ServiceViewer table td {
	padding: 4px;
}

#ServiceViewer table tr.header {
	font-weight: bold;
	background: #eee;
	border: #999 1px solid;
}

#ServiceViewer table tr.header td, #ServiceViewer table tr.header th {
	padding: 6px;
}

#ServiceViewer table {
	border: #999 1px solid;
}

.contractSubHeader {
	font-weight: bold;
	background: #eee;
	border: 0;
	text-align: left;
	color: #000000;
}
</style>
<fieldset>
<form id="alepo-purchasecontract-fm" name="<portlet:namespace/>fm" action="<%=purchaseContractURL%>" method="POST">
    <table style="width:100%" class="taglib-search-iterator">
        <tr>
        <td>
            <label><liferay-ui:message key="USER_ID" /></label>
        </td>
        <td>
           <span id="subscriberId"><b><%=subscriberTC.getSubscriberId()%></b></span>
        </td>
    </tr>
        <tr>
        <td>
            <label><liferay-ui:message key="ContractName" /><font color="red">*</font></label>
        </td>
        <td>
            <select name="<portlet:namespace/>contractIndex"  class="alepo-customtag-element" id="contractIndex"  class="required sort" >
                <option value=""> --- Select --- </option>
                    <%
                    for (int index = 0; (rowMap!=null && index < rowMap.length); index++)
                    {
                        Map<String, String> objMap = rowMap[index];
                    %>          
                        <option value="<%=objMap.get("contractIndex")%>"><%=objMap.get("contractname")%></option>
                        <option value="<%=objMap.get("description")%>" hidden="true" id="<%=objMap.get("contractIndex")%>" ></option>
                    <%}%>
                </select>
            </td>
    </tr>
	 <tr>
        <td>
            <label><liferay-ui:message key="Contract Description" /></label>
        </td>
        <td>
             <span id="contractDescription"> </span>
        </td>
    </tr> 
    <tr><td colspan=2>
    	<div id="ServiceViewer"></div>
    </td>
</tr>
<tr>
<td>
    <label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
</td>
<td>    
    <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="100" rows="5" class="required"></textarea>
</td>
</tr>
     </table>
     <div class="actions">
     <hr>
     <input type="submit" class="save-button" id="purchaseContractSubmitBTN" value="<liferay-ui:message key="SUBMIT"/>" /> 
     <input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);" />
 </div>
</form>
</fieldset>