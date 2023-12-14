<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import= "org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import= "com.alepo.product.ase.common.utils.ConfUtil"/>
<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js?t=' + <%=request.getSession().getCreationTime()%> + '"></script>
<script type="text/javascript" src="<%=ctxPath%>/html/js/advanced_search.js?t=9"></script>

<%
    String userType = ParamUtil.get(request, "userType", "");
    String userIndex = ParamUtil.get(request, "userIndex", "");
    String proxyName = ParamUtil.get(request, "proxyName", "");
    String userId = ParamUtil.get(request, "userId", "");
    PortletURL renderURL3 = renderResponse.createRenderURL();
    String strutsPath1 = "/ase/customerdetails_action";
    renderURL3.setParameter("struts_action", strutsPath1);
    renderURL3.setParameter("recId", userIndex);
    renderURL3.setParameter("CMD", "viewpage");
%>

<form id="searchInvoices">
	<div class="taglib-search-iterator row px-4">
		<alepo-core:div align="left" class="col-md-6 pb-2">
			<alepo-core:div style="display: none;" class="row">
				<label><liferay-ui:message key="INVOICE_TYPE" /></label><br/>							
				<alepo-core:select  name="queryType" >
					<option value="user">User</option>
					<option value="group">Group</option>
					<option value="proxy">Proxy</option>															
				</alepo-core:select>
			</alepo-core:div>												
			<alepo-core:div class="row">
				<label><liferay-ui:message key="USER_ID" /></label><br/>
				<alepo-core:select id="userIdCheck" name="userIdCheck">
					<option value="eq">Is</option>
					<option value="sw">StartsWith</option>
					<option value="ew">EndsWith</option>
					<option value="like">Contains</option>
				</alepo-core:select>
				<alepo-core:input class="search" size="20" maxlength="253" name="table.b.UserId" searchCondition="userIdCheck"/>
			</alepo-core:div>	
			<alepo-core:div class="row">
				<label><liferay-ui:message key="INVOICE_NUMBER" /></label><br/>
				<input id="billNumberCheck" type="hidden" value="eq"/>
				<alepo-core:input class="search" type="text" size="20" maxlength="11" name="table.a.BillIndex" searchCondition="billNumberCheck"/>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2">
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div class="row">
				<label style="text-decoration: underline; "><big><liferay-ui:message key="BILLING_START_DATE"/></big></label><br/><br/>
				<label><liferay-ui:message key="FROM_DATE" /></label><br/>
				<input id="fromStartDateCheck"  type="hidden" value="ge"/>
				<alepo-core:input class="fromDate search sqlDate" readonly="readonly" name="table.a.BillStartDate" searchCondition="fromStartDateCheck" size="25"/>
				<br/>
				<br/>
				<label><liferay-ui:message key="TO_DATE" /></label><br/>
				<input id="toStartDateCheck"  type="hidden" value="le"/>
				<alepo-core:input class="toDate search sqlDate" readonly="readonly" name="table.a.BillStartDate" searchCondition="toStartDateCheck" size="25"/>
			</alepo-core:div>							
			<alepo-core:div class="row">
				<label style="text-decoration: underline; "><big><liferay-ui:message key="INVOICE_CREATE_DATE"/></big></label><br/><br/>
				<label><liferay-ui:message key="FROM_DATE" /></label><br/>
				<input id="fromCreateDateCheck"  type="hidden" value="ge"/>
				<alepo-core:input class="fromDate search sqlDate" readonly="readonly" name="table.a.CreateDate" searchCondition="fromCreateDateCheck" size="25"/>
				<br/>
				<br/>
				<label><liferay-ui:message key="TO_DATE" /></label><br/>
				<input id="toCreateDateCheck"  type="hidden" value="le"/>
				<alepo-core:input class="toDate search sqlDate" readonly="readonly" name="table.a.CreateDate" searchCondition="toCreateDateCheck" size="25"/>
			</alepo-core:div>							
			<alepo-core:div class="row">
				<label style="text-decoration: underline; "><big><liferay-ui:message key="INVOICE_DUE_DATE"/></big></label><br/><br/>
				<label><liferay-ui:message key="FROM_DATE" /></label><br/>
				<input id="fromDueDateCheck"  type="hidden" value="ge"/>
				<alepo-core:input class="fromDate search sqlDate" readonly="readonly" name="table.a.DueDate" searchCondition="fromDueDateCheck" size="25"/>
				<br/>
				<br/>
				<label><liferay-ui:message key="TO_DATE" /></label><br/>
				<input id="toDueDateCheck"  type="hidden" value="le"/>
				<alepo-core:input class="toDate search sqlDate" readonly="readonly" name="table.a.DueDate" searchCondition="toDueDateCheck" size="25"/>
			</alepo-core:div>							
		</alepo-core:div>
	</div>
	<br/>
	<hr>
	<br/>
	<alepo-core:button id="search-button"  languageKey="Search" value="Search" onclick="doSearch(oTableInvoices, 'searchInvoices');"/>
	<input id="reset-button" TYPE="button"	value="Reset" onclick="doReset(oTableInvoices, 'searchInvoices'); doSearch(oTableInvoices, 'searchInvoices');"/>
	<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onClick="Liferay.Popup.close(this)">
</form>


