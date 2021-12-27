
<%@page import="com.alepo.action.audit.helper.AuditTrailDetailVO"%>
<%@page import="com.alepo.action.audit.helper.AuditTrailCompareVO"%>
<%@page import="com.alepo.action.audit.helper.AuditTrailVO"%>
<%@page import="com.alepo.action.audit.helper.AuditTrailHistoryVO"%>
<%@ include file="../init.jsp" %>

<%
List items = new ArrayList();
if( session.getAttribute("auditTrailCompareList") != null ) {
	items = (List) session.getAttribute("auditTrailCompareList");
}
List columnDataList = new ArrayList();
if( session.getAttribute("columnHeaderlist") != null ) {
	columnDataList = (List) session.getAttribute("columnHeaderlist");
}
String recId="";
if(session.getAttribute("recId")!= null){
	recId = (String) session.getAttribute("recId");
}
AuditTrailCompareVO header1 = (AuditTrailCompareVO)columnDataList.get(0);
AuditTrailCompareVO header2 = (AuditTrailCompareVO)columnDataList.get(1);
List columnList1 = new ArrayList();
columnList1 = (List) items.get(0);
int size1 = columnList1.size();
List columnList2 = new ArrayList();
columnList2 = (List) items.get(1);
Map<String,String> columnNameMap = new HashMap<String,String>();
Map<String,String> record1 = new HashMap<String,String>();
Map<String,String> record2 = new HashMap<String,String>();



for(Object obj1:columnList1){
	AuditTrailDetailVO auditTrailDetailVO = (AuditTrailDetailVO) obj1;
	record1.put(auditTrailDetailVO.getColumn_name(),auditTrailDetailVO.getColumn_value());
	columnNameMap.put(auditTrailDetailVO.getColumn_name(),auditTrailDetailVO.getColumn_name());
}
for(Object obj2:columnList2){
	AuditTrailDetailVO auditTrailDetailVO = (AuditTrailDetailVO) obj2;
	record2.put(auditTrailDetailVO.getColumn_name(),auditTrailDetailVO.getColumn_value());
	columnNameMap.put(auditTrailDetailVO.getColumn_name(),auditTrailDetailVO.getColumn_name());
}

PortletURL renderURL2 = renderResponse.createRenderURL();
renderURL2.setParameter("struts_action", "/ase/auditTrail_action");
renderURL2.setParameter("CMD", "history");
renderURL2.setParameter("recId", recId);
%>
<fieldset>
	<legend><big><liferay-ui:message key="AUDIT_TRAIL_COMPARE"/> </big></legend>
	

	<table class="taglib-search-iterator" width="90%" border="1">
		<tr class="portlet-section-header results-header">
			<th ><liferay-ui:message key="FIELD_NAME"/></th>
			<th>
				<table class="taglib-search-iterator" width="90%">
					<tr><td><liferay-ui:message key="OPERATION_NAME"/>: <%=header1.getOperationName()%></td></tr>
					<tr><td><liferay-ui:message key="PERFORMED_BY"/>: <%=header1.getPerformedBy() %></td></tr>
					<tr><td><liferay-ui:message key="ACTION_TIME"/>: <%=header1.getActionTime() %></td></tr>
				</table>
			</th>
			<th>
				<table class="taglib-search-iterator" width="90%">
					<tr><td><liferay-ui:message key="OPERATION_NAME"/>: <%=header2.getOperationName()%></td></tr>
					<tr><td><liferay-ui:message key="PERFORMED_BY"/>: <%=header2.getPerformedBy() %></td></tr>
					<tr><td><liferay-ui:message key="ACTION_TIME"/>: <%=header2.getActionTime() %></td></tr>
				</table>
			</th>
		</tr>
		<%for(String fieldName:columnNameMap.keySet()){
		String classvalue="style=\"background-color: #EDF7D4;height: 25px;\"";
		if(fieldName.equalsIgnoreCase("encryptedPassword")){
			 continue;
		}
		String columnValue1 = record1.get(fieldName);
		String columnValue2 = record2.get(fieldName);
		if(columnValue1==null) columnValue1="";
		if(columnValue2==null) columnValue2="";
		if(!columnValue1.equals(columnValue2)) classvalue="style=\"background-color: #FFDDDD;height: 25px;\"";
		%>
		<tr>
			<td <%=classvalue%>><%=fieldName%></td>
			<td <%=classvalue%>><%=columnValue1%></td>
			<td <%=classvalue%>><%=columnValue2%></td>
		</tr>
		<%} %>
	</table>
	<br/>
	<hr/>
	<br/>
	<input type="button" class="cancel-button" value="<liferay-ui:message key='CANCEL'/>"  onClick="location.href='<%=renderURL2.toString()%>'" ></td>
</fieldset>

