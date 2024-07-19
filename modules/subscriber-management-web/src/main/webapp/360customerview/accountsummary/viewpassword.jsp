<jsp:directive.include file="../../init.jsp"/>

<%
	String recId = request.getParameter("recId");
	Subscriber recordU = SubscriberLocalServiceUtil.getSubscriber(Long.valueOf(recId));
%>

<alepo-core:div class="container fluid">
<form id="fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<alepo-core:div class=" pt-3 taglib-search-iterator">
		        <alepo-core:div class="row pb-2">
		            <alepo-core:div class="col-6">
		                <label id="userID"><alepo-core:message key="USER_ID"/></label>
		            </alepo-core:div>
			        <alepo-core:div class="text-break col-6">
			            <%=recordU.getSubscriberId()%>
			        </alepo-core:div>
		        </alepo-core:div>			
		   	
		        <alepo-core:div class="row pb-4">
		            <alepo-core:div class="col-6">
		                <label id="password"><alepo-core:message key="PASSWORD"/></label>
		            </alepo-core:div>
			        <alepo-core:div class="col-6 text-break w-50">
			            <%=recordU.getPassword()%>
			        </alepo-core:div>
		        </alepo-core:div>
		  </alepo-core:div> 
		   <alepo-core:div class="actions alepo-card-footer p-1 mx-2">
		            <alepo-core:button class="cancel-button float-right" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onClick="Liferay.Popup.close(this);"/>
		    </alepo-core:div>
	
</form>
</alepo-core:div>