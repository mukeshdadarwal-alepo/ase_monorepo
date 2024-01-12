<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>

<%@page import="com.alepo.product.ase.service.BundledPackagesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.BundledPackages"%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/advanced_search.js?t=16899"></script>
<form id="searchBundledPkgTransHistory">
	
				<table class="taglib-search-iterator">
					<tr align="left">
						<td>
							<label><liferay-ui:message key="USER_ID" /></label><br/>
							<select id="userIdCheck" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>								
							</select>
							<input class="search" type="text" size="20" name="table.b.userid" searchCondition="userIdCheck">
						</td>						
					</tr>
					<tr>
						<td>
							<label><liferay-ui:message key="TRANSACTION_STATUS" /></label><br/>
							<select id="typeCheck" style="display:none" >
								<option value="like">Contains</option>
							</select>
							<select class="search"   name="table.a.provScriptResult" searchCondition="typeCheck">
								<option value="">All</option>
								<option value="0">Success</option>
								<option value="1">Failed</option>															
							</select>								
						</td>
						<td>
							<label><liferay-ui:message key="BUNDLE_PACKAGE_NAME" /></label><br/>
							<select id="bundledName" >
								<option value="eq">Is</option>
								<option value="ne">Is Not</option>								
							</select>
							<select class="search" name="table.c.bundledName" searchCondition="bundledName">
								<option value="">All</option>
									<% int count = BundledPackagesLocalServiceUtil.getBundledPackagesesCount();
			   						List<BundledPackages> list= BundledPackagesLocalServiceUtil.getBundledPackageses(0,count);
			   						for(BundledPackages obj : list) {
		       						%>
									<option value="<%=obj.getBundledName() %>"><%=obj.getBundledName() %></option>
			  						<%} %>
							</select>						
						</td>
					</tr>
					<tr>
						<td>
								<label><liferay-ui:message key="FROM_DATE" /></label><br/>
								<select id="fromDateCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</select>
								<input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.a.purchaseDate" searchCondition="fromDateCheck" size="30">
						</td>
						<td>
								<label><liferay-ui:message key="TO_DATE" /></label><br/>
								<select id="toDateCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>									
								</select>
								<input type="text" class="toDate search sqlDate" readonly="readonly" name="table.a.purchaseDate" searchCondition="toDateCheck" size="30">
						</td>
							
					</tr>
					</table>
					<br/>
	<hr>
	<br/>
	<input id="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH"/>" onclick="doSearch(oTableBundledPkgTransHistory, 'searchBundledPkgTransHistory');"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableBundledPkgTransHistory, 'searchBundledPkgTransHistory');"/>
					
</form>


