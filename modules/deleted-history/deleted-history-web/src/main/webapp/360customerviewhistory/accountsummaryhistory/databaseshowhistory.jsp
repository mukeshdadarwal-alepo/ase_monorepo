<%@ include file="../../init.jsp"%>


<%
	String recId = request.getParameter("recId");
	System.out.println("rec id on databaseshow jsp is:"+recId);	
	UsersHistory usersHistoryObject = null;
	DynamicQuery userHistoryQuery = UsersHistoryLocalServiceUtil.dynamicQuery().add(
	        PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
	List<UsersHistory> usersHistoryObjecthistoryList = (List)UsersHistoryLocalServiceUtil.dynamicQuery(userHistoryQuery);
	for (Object object : usersHistoryObjecthistoryList) {
	     usersHistoryObject = (UsersHistory) object;
	}
	long productIndex = usersHistoryObject.getProductIndex();
	long userIndex = usersHistoryObject.getUserIndex();
	
%>

<script type="text/javascript" language="javascript"
	src="<%=ctxPath%>/js/custom.js"></script>
<link href="<%=ctxPath%>/css/custom.css?14" rel="stylesheet" type="text/css" />	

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
				<td colspan="2"><button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="Close"/>
				</button></td>
			</tr>
		</table>
	</fieldset>
</div>		
