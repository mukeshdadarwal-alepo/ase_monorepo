<%
 	renderURL.setParameter("struts_action", strutsPath);		
 	renderURL.setParameter("CMD", "form");
%>

<input type="button" value="Add New Tax type" onClick="location.href='<%=renderURL.toString()%>'" />
<c:if test="<%= items.size()!=0 %>">

</c:if>