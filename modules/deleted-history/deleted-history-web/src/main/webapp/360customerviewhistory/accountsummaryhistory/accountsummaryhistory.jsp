<%@ include file="../../init.jsp" %>

<%
    String recId = (String) request.getParameter("recId");
    SubscriberHistory usersHistoryObject = SubscriberHistoryLocalServiceUtil.getSubscriberHistory(Long.parseLong(recId));
    SubscriberDetailHistory userDetailsHistoryObject = SubscriberDetailHistoryLocalServiceUtil.getSubscriberDetailHistory(Long.parseLong(recId));
    request.setAttribute(SubscriberHistory.class.getName(), usersHistoryObject);
    request.setAttribute(SubscriberDetailHistory.class.getName(), userDetailsHistoryObject);
%>

<script type="text/javascript">
    function openTab(index) 
    {
        $("#alepo-tabs").tabs();
        $("#alepo-tabs").tabs("option", "active", index);
    }

    jQuery(document).ready(function() 
    {
        var form = $('.banksAndBalancesCard');
        form.find('.alepo-list-header').addClass('d-none');
    });
</script>

<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/custom.js"></script>

<div>
    <alepo-core:div class="row px-2">
        <div class="col-md-6 pr-4 pb-2">
            <%@ include file="accountsummaryhistory_includes/accountInformationHistory.jsp" %>
        </div>
        <div class="col-md-6 px-4 pb-2">
        	<div class="row">
            	<%@ include file="accountsummaryhistory_includes/banksAndBalances.jsp" %>
            	<div class="row">
                    <%@ include file="accountsummaryhistory_includes/serviceDetailsHistory.jsp" %>
            	</div>
        	</div>
        </div>
    </alepo-core:div>
</div>