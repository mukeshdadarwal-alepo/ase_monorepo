<%@page import="com.alepo.product.ase.model.ActionLog"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.alepo.action.audit.helper.AuditTrailVO"%>
<%@page import="com.alepo.action.audit.helper.AuditTrailDetailVO"%>
<%@ include file="../init.jsp" %>

<%
Log logger=LogFactoryUtil.getLog(ActionLog.class);
List<AuditTrailDetailVO> items = new ArrayList<AuditTrailDetailVO>();
logger.info("auditTrailDetailList : "+session.getAttribute("auditTrailDetailList"));
if( session.getAttribute("auditTrailDetailList") != null ) {
	items = (List) session.getAttribute("auditTrailDetailList");
}
String recId="";
if(session.getAttribute("recId")!= null){
	recId = (String) session.getAttribute("recId");
}
logger.info("recId : "+recId);
PortletURL renderBackURL = renderResponse.createRenderURL();
renderBackURL.setParameter("struts_action", "/ase/auditTrail_action");
%>

<fieldset>
	<legend><big><liferay-ui:message key="AUDIT_TRAIL_DETAIL"/> </big></legend>
	<table class="taglib-search-iterator" width="90%" border="1">
		<tr class="portlet-section-header results-header">
			<TH style="height: 25px;"><FONT FACE="Verdana,Arial,Serif,Tahoma" SIZE="1" CLASS="small"><B>Column Name</B></FONT></TH>
			<TH style="height: 25px;"><FONT FACE="Verdana,Arial,Serif,Tahoma" SIZE="1" CLASS="small"><B>Column Value</B></FONT></TH>
		</tr>
		<%
		int i=0;
		for(AuditTrailDetailVO atd:items){ 
			if(atd.getColumn_name().equalsIgnoreCase("encryptedPassword")){
				 continue;
			}	
		%>
		
		<tr class="portlet-section-body results-row <%= (i%2) == 0 ? "alt" : "" %>">
			<td style="height: 25px;"><%=atd.getColumn_name() %></td>
			<td style="height: 25px;"><%=atd.getColumn_value() %></td>
		</tr>
		<%
		i++;
		} %>
	</table>
	<br>
	<hr/>
	<br/>
	<input type="button" class="cancel-button" value="<liferay-ui:message key='CANCEL'/>"  onClick="location.href='<%=renderBackURL.toString()%>'" >
</fieldset>


