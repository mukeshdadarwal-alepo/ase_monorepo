<%@ include file="../init.jsp"%>

			<%
				System.out.println("I am in Audit Trail Form Page");
				actionURL.setParameter("struts_action", "/ase/auditTrail_action");
				actionURL.setParameter("CMD", "process");
			%>
			<form id="fm" name="<portlet:namespace/>fm" action="<%=actionURL%>"
				method="POST">
				<fieldset>
					<legend>
						<big><liferay-ui:message key="AUDIT_TRAIL_PAGE" /> </big>
					</legend>
					<table class="taglib-search-iterator" width="90%">
						<tr valign="top">
							<td>
								<table class="taglib-search-iterator">
									<tr <%=getDisplay("")%>>
										<td valign="middle">
											<liferay-ui:message key="ACTIONS" /><%=getRequiredFont("")%></td>
									</tr>
								</table>
							</td>
							<td>
								<table class="taglib-search-iterator">
									<tr>
										<td>
											<input type="checkbox" name="<portlet:namespace/>add"
												class="<%=getRequiredClass("add")%>" <%=getDisabled("add")%>
												value="true" />
											<liferay-ui:message key="ADD" />
										</td>
									</tr>
									<tr>
										<td>
											<input type="checkbox" name="<portlet:namespace/>update"
												class="<%=getRequiredClass("update")%>"
												<%=getDisabled("update")%> value="true" />
											<liferay-ui:message key="UPDATE" />
										</td>
									</tr>
									<tr>
										<td>
											<input type="checkbox" name="<portlet:namespace/>delete"
												class="<%=getRequiredClass("delete")%>"
												<%=getDisabled("delete")%> value="true" />
											<liferay-ui:message key="DELETE" />
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>

					<table class="taglib-search-iterator" width="90%">
						<tr valign="top">
							<td>
								<table class="taglib-search-iterator">
									<tr <%=getDisplay("userId")%>>
										<td>
											<liferay-ui:message key="USER_ID" /><%=getRequiredFont("userId")%></td>
										<td>
											<input type="text" name="<portlet:namespace/>userId"
												class="<%=getRequiredClass("userId")%>"
												<%=getDisabled("userId")%> />
										</td>
									</tr>
									<tr <%=getDisplay("tableName")%>>
										<td>
											<liferay-ui:message key="TABLE_NAME" /><%=getRequiredFont("tableName")%></td>
										<td>
											<input type="text" name="<portlet:namespace/>tableName"
												class="<%=getRequiredClass("tableName")%>"
												<%=getDisabled("tableName")%> />
										</td>
									</tr>
									<tr <%=getDisplay("recordId")%>>
										<td>
											<liferay-ui:message key="RECORD_ID" /><%=getRequiredFont("recordId")%></td>
										<td>
											<input type="text" name="<portlet:namespace/>recordId"
												class="<%=getRequiredClass("recordId")%>"
												<%=getDisabled("recordId")%> />
										</td>
									</tr>
									<tr <%=getDisplay("fromDate")%>>
										<td>
											<liferay-ui:message key="FROM_DATE" /><%=getRequiredFont("fromDate")%></td>
										<td>
											<input type="text" name="<portlet:namespace/>fromDate"
												class="<%=getRequiredClass("fromDate")%>" id="fromDate"
												<%=getDisabled("fromDate")%>
												onfocus="jQuery('#fromDate').datepicker();" />
										</td>
									</tr>
									<tr <%=getDisplay("toDate")%>>
										<td>
											<liferay-ui:message key="TO_DATE" /><%=getRequiredFont("toDate")%></td>
										<td>
											<input type="text" name="<portlet:namespace/>toDate"
												class="<%=getRequiredClass("toDate")%>" id="toDate"
												<%=getDisabled("toDate")%>
												onfocus="jQuery('#toDate').datepicker();" />
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<table class="form-table-nostyle">
						<tr>
							<td class="form-table-td-nostyle" style="width: 5%;">
								<input type="submit" value="Search">
							</td>
							<td class="form-table-td-nostyle" style="width: 0%;">
								<input type="reset" value="Reset">
							</td>
						</tr>
					</table>
				</fieldset>
			</form>