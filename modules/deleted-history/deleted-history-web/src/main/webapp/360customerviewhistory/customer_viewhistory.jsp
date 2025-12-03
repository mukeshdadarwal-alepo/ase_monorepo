<%@ include file="../init.jsp" %>

<%
HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);
String recId = (String) request.getParameter("recId");
SubscriberHistory userHistory = null;
SubscriberDetailHistory userDetailsHistory = null;
String name = "";

if (recId == null) 
{
    recId = (String) request.getAttribute("recId");
}
if (recId == null || StringUtils.isEmpty(recId)) 
{
    recId = (String) session.getAttribute("sessionRecId");
}
if (session.getAttribute("sessionRecId") == null) 
{
    session.setAttribute("sessionRecId", recId);
}

userHistory = SubscriberHistoryLocalServiceUtil.getSubscriberHistory(Long.parseLong(recId));
userDetailsHistory = SubscriberDetailHistoryLocalServiceUtil.getSubscriberDetailHistory(Long.parseLong(recId));

if (userHistory != null) 
{
    name = userHistory.getUserId() + " (" + userDetailsHistory.getFirstName() + " " + userDetailsHistory.getLastName() + ")";
}
%>

<script type="text/javascript" src="<%=ctxPath%>/js/custom.js"></script>

<script type="text/javascript">
jQuery(document).ready(function() 
{
    var userName = "<%=StringEscapeUtils.escapeJavaScript(name)%>";
    $("#lfr-tools-right ul li a:last").before('<span id="lfr-tools-name">' + userName + '</span>').remove();
    $('#lfr-tools-right ul li a').attr('href', 'javascript: void(0);');

    jQuery("#alepo-tabs").tabs({
        cache: true,
        ajaxOptions: {
            error: function(xhr, status, index, anchor) {
                $(anchor.hash).html("Couldn't load this tab. We'll try to fix this as soon as possible.");
            }
        }
    });
}); 
</script>

<alepo-core:div class="card customtabs">
    <alepo-core:div class="user-card-body">
        <alepo-core:div id="alepo-tabs">
            <ul>
                <% 
                List<CustomerViewHistoryTab> historyTabs = CustomerViewHistoryTabLocalServiceUtil.getCustomerViewHistoryTabs(0, CustomerViewHistoryTabLocalServiceUtil.getCustomerViewHistoryTabsCount());
                for (CustomerViewHistoryTab historyTab : historyTabs) {
                    String historyPortletId = historyTab.getPortletId();
                    long historyPlid = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, historyPortletId);
                    PortletURL historyPortletURL = PortletURLFactoryUtil.create(httpRequest, historyPortletId, historyPlid, PortletRequest.RENDER_PHASE);
                    String[] cmdArray = historyTab.getCmd().split("&");
                    historyPortletURL.setParameter("mvcPath", cmdArray[0]);

                    for (int index = 1; index < cmdArray.length; index++) {
                        String[] parameterKeyValue = cmdArray[index].split("=");
                        historyPortletURL.setParameter(parameterKeyValue[0], parameterKeyValue[1]);
                    }
                    
                    historyPortletURL.setParameter("recId", recId);
                    historyPortletURL.setParameter("userId", userHistory.getUserId());
                    historyPortletURL.setParameter("displayActive", String.valueOf(false));
                    historyPortletURL.setParameter("displayDeleted", String.valueOf(true));
                    historyPortletURL.setParameter("isFromCust360","true");
                    historyPortletURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
                    historyPortletURL.setWindowState(LiferayWindowState.POP_UP);
                %>
                    <li id='tabId-<%=historyTab.getTabIndex()%>'>
                        <a id='tab-<%=historyTab.getTabIndex()%>' href="<%=historyPortletURL%>"><liferay-ui:message key="<%=historyTab.getTabName()%>"/></a>
                    </li>
                <% } %>       
            </ul>   
        </alepo-core:div>
    </alepo-core:div>
</alepo-core:div>