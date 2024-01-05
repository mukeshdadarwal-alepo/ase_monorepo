<%@ include file="../../init.jsp"%>


<%	
%>

<script type="text/javascript" language="javascript"
	src="<%=ctxPath%>/js/custom.js"></script>
<link href="<%=ctxPath%>/css/custom.css?14" rel="stylesheet" type="text/css" />	
	
<form id="event-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<table class="taglib-search-iterator" width="50%">			
			<tr>
				<td> Send SMS? &nbsp; &nbsp; &nbsp; &nbsp; </td>
				<td> &nbsp; &nbsp; &nbsp; &nbsp; </td>
			</tr>
			<tr>
				<td> &nbsp; &nbsp; &nbsp; &nbsp; </td>
				<td> &nbsp; &nbsp; &nbsp; &nbsp; </td>
			</tr>
			<tr>
				<td> &nbsp; &nbsp; &nbsp; &nbsp; </td>
				<td>  <input type="submit" class="cancel-button" value="<liferay-ui:message key="OK"/>" >
					 			   <input type="submit" onClick="Liferay.Popup.close(this);" id="cancel-button" value="<liferay-ui:message key="CANCEL"/>" ></td>
			</tr>
		</table>
</form>