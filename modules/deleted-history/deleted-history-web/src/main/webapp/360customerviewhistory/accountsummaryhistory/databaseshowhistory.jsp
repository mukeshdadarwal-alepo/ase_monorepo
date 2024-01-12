<%@ include file="../../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%
	String recId = request.getParameter("recId");
	System.out.println("rec id on databaseshow jsp is:"+recId);	
	UsersHistory usersHistoryObject = null;
	DynamicQuery userHistoryQuery = DynamicQueryFactoryUtil.forClass(UsersHistory.class).add(
	        PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
	List<UsersHistory> usersHistoryObjecthistoryList = (List)UsersHistoryLocalServiceUtil.dynamicQuery(userHistoryQuery);
	for (Object object : usersHistoryObjecthistoryList) {
	     usersHistoryObject = (UsersHistory) object;
	}
	long productIndex = usersHistoryObject.getProductIndex();
	long userIndex = usersHistoryObject.getUserIndex();
	
%>

<script type="text/javascript" language="javascript"
	src="<%=ctxPath%>/html/js/custom.js"></script>
<link href="<%=ctxPath%>/html/css/custom.css?14" rel="stylesheet" type="text/css" />	

<div style="width : 250px;">
	<fieldset>
		<legend> <big><liferay-ui:message key="Info"/> </big> </legend>
		<table class="taglib-search-iterator" width="100%">
			<tr>
				<td><label> Account ID</label></td>
				<td> <%=userIndex %></td>				
			</tr>
			</label>	<td><label> Product ID</label></td>
				<td> <%=productIndex %></td>
			</tr>
			<tr>
				<td colspan="2"> <hr/></td>
			</tr>
			<tr>
				<td colspan="2"> <input type="button" id="cancel-button" onClick="Liferay.Popup.close(this);" value="<liferay-ui:message key="Close"/>" ></td>
			</tr>
		</table>
	</fieldset>
</div>		

