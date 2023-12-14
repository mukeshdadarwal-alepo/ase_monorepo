<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import= "com.liferay.portal.kernel.util.ParamUtil"/>
<jsp:directive.page import= "org.apache.axis.utils.StringUtils"/>


<%
    String formReq = "";
    String userId = ParamUtil.get(request, "SubscriberIndex", "");
    formReq = GetterUtil.getString(request.getParameter("from360"));
    String httpReq = PortalUtil.getCurrentURL(request);
    String mode = (String) request.getParameter("CMD");
    String userTypeReq = request.getParameter("userType");
    Map<String, String> userCategories = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
    request.setAttribute("userCategories", userCategories);
    request.setAttribute("userId", userId);
%>

<script type="text/javascript">
    var userType = 1;
    var formReq = '<%=formReq%>';
    jQuery(document).ready(function() {
        $("#userId").val('<%=userId%>');
    });

    function changeTransactionValue() {
		var condition = $("#transactionTypeBox").val();
		var fieldVal = $("#transactionTypeSearch").val();
		if(fieldVal!=""){
			var searchVal =$("option:selected",$("#transactionTypeSearch")).attr("searchvalue");
			if(condition=="ge"){
				if(searchVal =='credit'){
					$("#transactionTypeCheck").val("lt");
				}else{
					$("#transactionTypeCheck").val("ge");
				}
			}else{
				if(searchVal =='credit'){
					$("#transactionTypeCheck").val("ge");
				}else{
					$("#transactionTypeCheck").val("lt");
				}

			}
		}
	}

	function resetFormValue() {
		resetForm('searchbankcrdb');
		if (formReq != null && formReq.length > 0 ) {
			$("#userId").val('<%=userId%>');
		}
		oTableManulaBillingStatement.fnDraw(true);
	}
</script>

<fieldset>
	<legend><liferay-ui:message key="Bank Cr/Db Search"/>  </legend>
	<form id="searchbankcrdb">
		<table class="taglib-search-iterator" id="form-table">
			<alepo-core:tr>
				<alepo-core:td>
					<table class="taglib-search-iterator" WIDTH="100%">
						<alepo-core:tr align="left">
							<alepo-core:td>	
								<label><liferay-ui:message key="USER_ID" /></label><br />
								<alepo-core:select name="userIdCheck">
								  <c:if test="userId != null && userId.equals("")">                    {
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								 </c:if>
								   <c:otherwise>
								   		<option value="equals">Is</option>
								   	</c:otherwise>
								</alepo-core:select>
							  <c:when test="${userId == ' '}">
									<alepo-core:input type="text" class="search" id="userId" name="table.users.userId" searchCondition="userIdCheck" size="25"/>
							</c:when>
							<c:otherwise>
									<alepo-core:input id="userId" class="search" name="table.users.userId" searchCondition="userIdCheck" 
									type="text" size="25" readonly="readonly" value="<%if (userId != null && !userId.equals("")) { out.write(userId); }%>"/>
							</c:otherwise>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td>			
								<label><liferay-ui:message key="MANUAL_BILLING_INDEX" /></label><br />
								<alepo-core:select name="manualBillingIndexCheck">
									<option value="eq">Is</option>
									<option value="ne">Is Not</option>
								</alepo-core:select>
								<alepo-core:input type="text" class="search" name="table.manualbilling.manualBillingIndex" searchCondition="manualBillingIndexCheck" size="25"/>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr align="left">
							<alepo-core:td>			
								<label><liferay-ui:message key="TRANSACTION" /></label><br />
								<alepo-core:select name="transactionTypeBox" onchange="changeTransactionValue()">
									<option value="ge">Is</option>
									<option value="le">Is Not</option>
								</alepo-core:select>
								<alepo-core:select style="width: 110px;" class="search" name="table.manualbilling.charge" id="transactionTypeSearch" searchCondition="transactionTypeCheck" onchange="changeTransactionValue()" >
									<option value="">All</option>
									<option searchvalue="credit" value="0">Credit</option>
									<option searchvalue="debit" value="0">Debit</option>
								</alepo-core:select>
								<alepo-core:select name="transactionTypeCheck" style="display:none">
									<option value="ge">Is</option>
									<option value="lt">Is Not</option>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td >
								<label><liferay-ui:message key="CUSTOMER_TYPE"  /></label><br/>
								<alepo-core:input name="userCategory" id="userCategory" style="width: 120px;" value="eq"></alepo-core:input>
									<alepo-core:select name="">
										<option value="eq">Is</option>
										<option value="ne">Is Not</option>
									</alepo-core:select>
									<alepo-core:select class="search" name="table.userDetails.userCategory" style="width: 110px;" searchCondition="userCategory">
										<option value="" selected="selected">All</option>
											<c:forEach var="userCategory" items="${userCategories}">
                        						<option value="${userCategory.key}">${userCategory.value}</option>
                  							 </c:forEach>
									</alepo-core:select>
							</alepo-core:td>
					  </alepo-core:tr>
					</table>
				</alepo-core:td>
				<alepo-core:td style="border-left: 2px groove;  padding: 10px;"></alepo-core:td>
				<alepo-core:td>
					<table class="taglib-search-iterator" WIDTH="100%">
						<alepo-core:tr>
						<alepo-core:td>
							<label style="text-decoration: underline; "><big><liferay-ui:message key="ADJUSTMENT_DATE"/></big></label>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td>
							<label><liferay-ui:message key="FROM_DATE" /></label>
							<br/>
							<alepo-core:select name="" id="fromDateOfUseCheck" style="display: none;">
								<option value="ge" selected="selected">Greater Than Equals</option>
							</alepo-core:select>
							<alepo-core:input type="text" class="fromDate search sqlDate" 	readonly="readonly" name="table.manualbilling.createDate" searchCondition="fromDateOfUseCheck"/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td>
							<label><liferay-ui:message key="TO_DATE" /></label>
							<br/>
							<alepo-core:select name="" id="toDateOfUseCheck" style="display: none;">
								<option value="le" selected="selected">Less Than Equals</option>
							</alepo-core:select>
							<alepo-core:input type="text" class="toDate search sqlDate" readonly="readonly" name="table.manualbilling.createDate" searchCondition="toDateOfUseCheck" />
						</alepo-core:td>
					</alepo-core:tr>
						
					</table>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<br />
		<hr/>
		<br/>
		<alepo-core:button id="search-button" TYPE="submit" languageKey="SEARCH" value="SEARCH" onclick="doSearch(oTableManulaBillingStatement, '#alepo-balanceadjustment-list');" />
		<input name="reset-button"  id="reset-button" type="reset" value='RESET'/>
	</form>
</fieldset>
