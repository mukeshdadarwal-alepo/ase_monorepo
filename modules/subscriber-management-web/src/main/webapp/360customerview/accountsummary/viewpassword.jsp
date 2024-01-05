<jsp:directive.include file="../../init.jsp"/>

<%
	String recId = request.getParameter("recId");
	Subscriber recordU = SubscriberLocalServiceUtil.getSubscriber(Long.valueOf(recId));
%>

<fieldset>
<form id="fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<div>
		<table class="taglib-search-iterator" >
			<alepo-core:tr >
				<alepo-core:td class="viewpassword-fm-right"    > <label id="userID"><alepo-core:message key="USER_ID"/> </label></alepo-core:td>
				<alepo-core:td  class="viewpassword-fm-left"   > <%=recordU.getSubscriberId()%></alepo-core:td>		
			</alepo-core:tr>
			<alepo-core:tr   >
				<alepo-core:td class="viewpassword-fm-right"   > <label id="password"><alepo-core:message key="PASSWORD"/></label></alepo-core:td>
				<alepo-core:td class="viewpassword-fm-left"  >  <%=recordU.getPassword()%> </alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td colspan="2"> <hr/></alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td colspan="2"> 
					<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
				</alepo-core:td>
			</alepo-core:tr>
			
		</table>	
	</div>
</form>
</fieldset>