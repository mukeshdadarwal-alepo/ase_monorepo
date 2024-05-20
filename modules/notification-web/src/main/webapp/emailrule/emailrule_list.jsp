<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>	
<%@page import="com.liferay.portlet.PortletURLImpl"%>

<%@page import="com.alepo.product.ase.model.EmailRule"%>

<%@ include file="../init.jsp"%>

<%
	String strutsPath = "/notify/emailrule_action";
    
    String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
 
    PortletURL editURL = renderResponse.createRenderURL();
    editURL.setParameter("struts_action", strutsPath);
    editURL.setParameter("CMD", "form");
    editURL.setParameter("recId", "recId_value");
    editURL.setWindowState(LiferayWindowState.POP_UP);
    editURL.setParameter("ENTITY", EmailRule.class.getName());
%>

<script type="text/javascript">
	
	function returnRenderURL(recId, dataValue)
	{
		var renderURL = '<%=editURL.toString()%>';
		renderURL = renderURL.replace("recId_value", recId);
		var popup_url = renderURL.replace("recId_value", recId);
		var return_url = 'onclick="modalPopup(\'Edit Email rule\',\'' + popup_url + '\' )"';
		return "<a href='javascript:;;' "+ return_url +"><i class='fa-solid fa-pen pr-1'></i>"+ dataValue + "</a>";
	}
	
</script>
	<alepo:datatable tableIdentifier="oTableEmailRule"
		datatableColumns="
			table.emailrule.ruleIndex,
			table.emailrule.ruleName,
			table.emailrule.run,
			table.emailrule.runSchedule,
			table.emailrule.runScheduleDescription,
			table.emailrule.emailEventName,
			table.emailrule.smsEventName,
			table.emailrule.deliveryReports,
			table.emailrule.sendDeliveryReportTo,
			table.emailrule.successfulEmails,
			table.emailrule.toSqlStatement,
			checkbox"
		searchColumns="
			table.emailrule.ruleName"
		queryId="emailrule.list"
		hidddenColumnsIndex="0,4,7,8,9,10"
		entityClass="<%=EmailRule.class.getName()%>"
		languageKeyPrefix=""
		addVisible="false">
		<searchColumnCriterias columnName="table.emailrule.ruleName">
	        eq=Is,like=Contains
		</searchColumnCriterias>
		<fnrender columnIndex="1"> 
			return returnRenderURL(oObj.aData[0], oObj.aData[1]);
		</fnrender>
		<fnrender columnIndex="11">
			return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
		</fnrender>
	</alepo:datatable>
</form>