<jsp:directive.include file="../../init.jsp"/>

<%
	String recId = request.getParameter("recId");
	Subscriber recordU = SubscriberLocalServiceUtil.getSubscriber(Long.valueOf(recId));
%>

<alepo-core:div class="container">
<form id="fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<alepo-core:div class=" taglib-search-iterator">
			 <alepo-core:div class="row px-4">
		        <alepo-core:div class="col-md-6 pb-2">
		            <label id="userID"><alepo-core:message key="USER_ID"/></label>
		        </alepo-core:div>
		        <alepo-core:div class="col-md-6 pb-2">
		            <%=recordU.getSubscriberId()%>
		        </alepo-core:div>
			</alepo-core:div>
		   	
			 <alepo-core:div class="row px-4">
		        <alepo-core:div class="col-md-6 pb-2">
		            <label id="password"><alepo-core:message key="PASSWORD"/></label>
		        </alepo-core:div>
		        <alepo-core:div class="col-md-6 pb-2">
		            <%=recordU.getPassword()%>
		        </alepo-core:div>
   			</alepo-core:div>
		   </alepo-core:div>
		   
		   <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		            <alepo-core:button class="cancel-button float-right" languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/>
		    </alepo-core:div>
		

</form>
</alepo-core:div>