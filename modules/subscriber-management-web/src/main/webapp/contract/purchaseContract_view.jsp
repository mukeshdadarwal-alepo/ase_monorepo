<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.billing.service.InstalmentChargeLocalServiceUtil"%>


	
<%
Log logger=LogFactoryUtil.getLog("com.alepo.purchaseContract_view_jsp");
String subscriberIndexdTC = (String) request.getParameter("subscriberIndex");
Subscriber subscriberTC = SubscriberLocalServiceUtil.getSubscriber(new Long(subscriberIndexdTC));
String productIndex=String.valueOf(subscriberTC.getProductIndex());

PortletURL renderServices=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
renderServices.setParameter("CMD","contractServicelist");
renderServices.setParameter("mvcPath", "/contract/contractServicelist.jsp");
renderServices.setParameter("planIndex",productIndex);
renderServices.setParameter("subscriberIndex",subscriberIndexdTC);
renderServices.setWindowState(LiferayWindowState.POP_UP);

PortletURL purchaseContractURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
purchaseContractURL.setParameter("mvcPath", "/contract/purchaseContract_view.jsp");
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
            $.blockUI({ message: "<h2><img src='/o/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>" });
            $("#avptreepane").html($("#loadingdivcontent").html());                
            
            
			var previousrequest=$.get('<%=renderServices%>&contractIndex='+contractIndex+'',function(data){	
				$("#ServiceViewer").html(data);				
				$.unblockUI();
				$("#ServiceViewer").css("height","115px");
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
#service-renderer{
    margin-right: 2em !important;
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

<alepo-core:div class="container-fluid">
<form id="alepo-purchasecontract-fm" name="<portlet:namespace/>fm" action="<%=purchaseContractURL%>" method="POST">
<alepo-core:div class="row px-4 taglib-search-iterator">
    <alepo-core:div class="col-md-6 pb-2">
    <alepo-core:div class="row">
        <label><liferay-ui:message key="USER_ID" /></label>
        <alepo-core:div class="ml-6"> <span id="subscriberId"><b><%=subscriberTC.getSubscriberId()%></b></span> </alepo-core:div>
    </alepo-core:div>
</alepo-core:div>
    <alepo-core:div class="col-md-6 pb-2">
    <alepo-core:div class="row">
        <label><liferay-ui:message key="CONTRACT_NAME" /><font color="red">*</font></label>
    </alepo-core:div>
    <alepo-core:div class="row">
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
    </alepo-core:div>
</alepo-core:div>
<alepo-core:div class="col-md-6 pb-2">
    <alepo-core:div class="row">
        <label><liferay-ui:message key="CONTRACT_DESCRIPTION" /></label>
        </alepo-core:div>
        <alepo-core:div class="row"> <span id="contractDescription"> </span></alepo-core:div>
</alepo-core:div>
<alepo-core:div class="col-md-6 pb-2 mr-3 ml-1 pt-2">
<alepo-core:div class="row">
    <div id="ServiceViewer"></div>
</alepo-core:div>
</alepo-core:div>
<alepo-core:div class="col-md-6 pb-2">
<alepo-core:div class="row">
    <label><liferay-ui:message key="COMMENTS" /><font color="red">*</font></label>
</alepo-core:div>
<alepo-core:div class="row">   
    <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="100" rows="5" class="required"></textarea>
</alepo-core:div>
</alepo-core:div>
 </alepo-core:div>
 <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
    <button type="submit" class="save-button" id="purchaseContractSubmitBTN"><i class="fa-solid fa-circle-check btn-icon"></i><liferay-ui:message key="SUBMIT"/>
    </button>
    <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
    </button>
 </alepo-core:div>
</form>
</alepo-core:div>
