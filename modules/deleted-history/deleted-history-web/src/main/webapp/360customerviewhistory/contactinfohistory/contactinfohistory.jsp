<%@ include file="../../init.jsp" %>

<%	
	String recId = (String) request.getParameter("recId");	
	SubscriberHistory usersHistoryObject = SubscriberHistoryLocalServiceUtil.getSubscriberHistory(Long.parseLong(recId));
	SubscriberDetailHistory userDetailsHistoryObject = SubscriberDetailHistoryLocalServiceUtil.getSubscriberDetailHistory(Long.parseLong(recId));
	request.setAttribute(SubscriberHistory.class.getName(), usersHistoryObject);
	request.setAttribute(SubscriberDetailHistory.class.getName(), userDetailsHistoryObject);
%>	

<script type="text/javascript">
	jQuery(document).ready(function() 
	{
        // Set all input fields to readonly
        $('input').prop('readonly', true);

        // Set all select fields to disabled
        $('select').prop('disabled', true);
    });
</script>

<div>
    <% if (isShowable("PERSONNELDETAILS")) { %>
        <alepo-core:div class="row">
            <alepo-core:div class="col-md-12 pb-2">
                <%@ include file="contactInfoHistory_includes/contact_personnelHistory.jsp" %>
            </alepo-core:div>
        </alepo-core:div>
    <% } %>

    <% if (isShowable("ADDRESSDETAILS")) { %>
        <alepo-core:div class="row">
            <alepo-core:div class="col-md-12 pb-2">
                <%@ include file="contactInfoHistory_includes/contact_addressHistory.jsp" %>
            </alepo-core:div>
        </alepo-core:div>
    <% } %>

    <% if (isShowable("CONTACTDETAILS")) { %>
        <alepo-core:div class="row">
            <alepo-core:div class="col-md-12 pb-2">
                <%@ include file="contactInfoHistory_includes/contact_contactHistory.jsp" %>
            </alepo-core:div>
        </alepo-core:div>
    <% } %>
</div>