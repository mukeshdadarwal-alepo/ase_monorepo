<%@ include file="../init.jsp"%>

<%
    String recId = (String) request.getParameter("recId"); 
    SubscriberHistory usersHistoryObject = SubscriberHistoryLocalServiceUtil.getSubscriberHistory(Long.parseLong(recId));
    SubscriberDetailHistory userDetailsHistoryObject = SubscriberDetailHistoryLocalServiceUtil.getSubscriberDetailHistory(Long.parseLong(recId));
    request.setAttribute(SubscriberHistory.class.getName(), usersHistoryObject);
    request.setAttribute(SubscriberDetailHistory.class.getName(), userDetailsHistoryObject);   
%>

<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/custom.js"></script>

<alepo-core:div class="card customer360card">
    <h4 class="alepo-card-header rose-gradient-background generic-text-color">
        <liferay-ui:message key="ADDITIONAL_INFORMATION" />
    </h4>
    <div class="alepo-card-body">
        <alepo-core:div class="row">
            <alepo-core:div class="col-md-6 pb-2 px-3">
                <%-- Loop for custom fields 1 to 15 --%>
                <% for(int i = 1; i <= 15; i++) { %>
                    	<alepo-core:div class="row nowrap">
                            <label>
                                <liferay-ui:message key="360HISTORY_CUSTOMFIELDS_CUSTOMINFO" arguments="<%=i%>"/>
                            </label>
                  		</alepo-core:div>
                   		<alepo-core:div class="row nowrap">    
                            <input type="text" readonly="readonly" class="multiSelect" value="<%= userDetailsHistoryObject.getClass().getMethod("getCustomInfo" + i).invoke(userDetailsHistoryObject) %>">
                    	</alepo-core:div>
                <% } %>
            </alepo-core:div>

            <alepo-core:div class="col-md-6 pb-2">
                <%-- Loop for custom fields 16 to 30 --%>
                <% for(int i = 16; i <= 30; i++) { %>
                    <alepo-core:div class="row nowrap">
                            <label>
                                <liferay-ui:message key="360HISTORY_CUSTOMFIELDS_CUSTOMINFO" arguments="<%=i%>"/>
                            </label>
                      </alepo-core:div>
                      <alepo-core:div class="row nowrap">
                            <input type="text" readonly="readonly" class="multiSelect" value="<%= userDetailsHistoryObject.getClass().getMethod("getCustomInfo" + i).invoke(userDetailsHistoryObject) %>">
                    </alepo-core:div>
                <% } %>
            </alepo-core:div>
        </alepo-core:div>
    </div>  
</alepo-core:div>