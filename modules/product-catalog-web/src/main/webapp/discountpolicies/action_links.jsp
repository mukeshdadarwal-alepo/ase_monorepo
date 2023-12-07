<%
 	renderURL.setParameter("struts_action", strutsPath);		
 	renderURL.setParameter("CMD", "form");
%>

<input type="button" value="Create New Discount policy" onClick="location.href='<%=renderURL.toString()%>'" />
