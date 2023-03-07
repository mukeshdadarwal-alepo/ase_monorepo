<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import= "com.liferay.portal.kernel.util.ParamUtil"/>
<jsp:directive.page import= "org.apache.axis.utils.StringUtils"/>
<jsp:directive.page import= "com.alepo.util.BankTypesHelper"/>

<script src="${ctxPath}/html/js/bankTransaction.js"></script>
<%
	Map<String, String> bankCategoryMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
	request.setAttribute("categories",ConfUtil.getInstance().getConfiguration("admin","", "UserCategory"));
	request.setAttribute("bankTypesMap",ConfUtil.getInstance().getKeyValues("[BankTypes]","admin.conf"));
	request.setAttribute("types",BankTypesLocalServiceUtil.getBankTypeses(0, BankTypesLocalServiceUtil.getBankTypesesCount()));
 %>
<fieldset>
    <legend>
        <liferay-ui:message key="Bank Cr/Db Search" /> </legend>
    <form id="searchbankcrdb">
        <alepo-core:input class="search" name="table.urs.userIndex" searchCondition="userIndex" />
        <table class="taglib-search-iterator" id="form-table">
            <alepo-core:tr valign="top">
                <alepo-core:td>
                    <table class="taglib-search-iterator" WIDTH="100%">
                        <alepo-core:tr align="left">
                            <alepo-core:td>
                                <label>
                                    <liferay-ui:message key="USER_ID" />
                                </label>
                                <br />
                                <alepo-core:select id="userId" name="userId">
                                    <option value="eq">Is</option>
                                    <option value="sw">StartsWith</option>
                                    <option value="ew">EndsWith</option>
                                    <option value="like">Contains</option>
                                </alepo-core:select>
                                <alepo-core:input type="text" class="search" name="table.urs.userId" searchCondition="userId" id="userId" />

                            </alepo-core:td>
                            <alepo-core:td>
                                <label>
                                    <liferay-ui:message key="CUSTOMER_TYPE" />
                                </label>
                                <br/>
                                <alepo-core:input id="userCategory" value="eq" name="userCategory" />
                                <alepo-core:select class="search sort" maxlength="50" name="table.userDetails.userCategory" searchCondition="userCategory">
                                    <option value="" selected="selected">All</option>
                                    <c:forEach items="${categories}" var="category">
                                        <option value="${category.key}">${category.value}</option>
                                    </c:forEach>
                                </alepo-core:select>
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr>
                            <alepo-core:td>
                                <label>
                                    <liferay-ui:message key="BANK_NAME" />
                                </label>
                                <br/>
                                <alepo-core:select id="bankNameCheck" name="bankNameCheck">
                                    <option value="eq">Is</option>
                                    <option value="sw">StartsWith</option>
                                    <option value="ew">EndsWith</option>
                                    <option value="like">Contains</option>
                                </alepo-core:select>
                                <alepo-core:input type="text" id="bankName" class="search" maxlength="50" name="table.bt.bankName" searchCondition="bankNameCheck" />
                            </alepo-core:td>
                            <alepo-core:td>
                                <label>
                                    <liferay-ui:message key="BANK_CATEGORY" />
                                </label>
                                <br/>
                                <alepo-core:input id="bankCategoryCheck" value="eq" name="bankCategoryCheck" />
                                <alepo-core:select class="search sort" name="table.bt.bankCategory" searchCondition="bankCategoryCheck">
                                    <option value="" selected="selected">All</option>
                                    <c:forEach items="${types}" var="type">
                                        <option value="${type.key}">${type.value}</option>
                                    </c:forEach>
                                </alepo-core:select>
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr>
                            <alepo-core:td>
                                <label>
                                    <liferay-ui:message key="TRANSACTION_VALUE" /> (Between)</label>
                                <br />
                                <alepo-core:select id="transactionBankFromCheck" style="display:none" name="transactionBankFromCheck">
                                    <option value="ge" selected="selected">Greater Than Equals</option>
                                </alepo-core:select>
                                <alepo-core:input type="text" size="10" class="search" name="table.u.transactionValue" searchCondition="transactionBankFromCheck" /> &nbsp;
                                <label>
                                    <liferay-ui:message key="and" />
                                </label>&nbsp;
                                <alepo-core:select id="transactionBankToCheck" style="display:none" name="transactionBankToCheck">
                                    <option value="le" selected="selected">Less Than Equals</option>
                                </alepo-core:select>
                                <alepo-core:input type="text" size="10" class="search" name="table.u.transactionValue" searchCondition="transactionBankToCheck" />
                            </alepo-core:td>
                            <alepo-core:td>
                                <label>
                                    <liferay-ui:message key="TRANSACTION" />
                                </label>
                                <br />
                                <alepo-core:input id="transactionTypeCheck" name="transactionTypeCheck" />
                                <alepo-core:input class="search" name="table.u.transactionValue" searchCondition="transactionTypeCheck" value="0" />
                                <alepo-core:select id="transType" name="transType">
                                    <option value="">All</option>
                                    <option value="credit">Credit</option>
                                    <option value="debit">Debit</option>
                                </alepo-core:select>
                            </alepo-core:td>
                        </alepo-core:tr>
                    </table>
                </alepo-core:td>
                <alepo-core:td style="border-left: 2px groove;  padding: 10px;"></alepo-core:td>
                <alepo-core:td>
                    <table class="taglib-search-iterator" WIDTH="100%">
                        <alepo-core:tr align="left">
                            <alepo-core:td>
                                <label style="text-decoration: underline;"><big><liferay-ui:message key="ADJUSTMENT_DATE" /></big>
                                </label>
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr align="left">
                            <alepo-core:td>
                                <label>
                                    <liferay-ui:message key="from" />
                                </label>
                                <br/>
                                <alepo-core:input id="fromDateOfUseCheck" value="ge" name="fromDateOfUseCheck" />
                                <alepo-core:input type="text" class="fromDate search sqlDate" name="table.u.createDate" searchCondition="fromDateOfUseCheck" readonly="readonly" />
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr align="left">
                            <alepo-core:td>
                                <label>
                                    <liferay-ui:message key="to" />
                                </label>
                                <br/>
                                <alepo-core:input id="toDateOfUseCheck" value="le" name="toDateOfUseCheck" />
                                <alepo-core:input type="text" class="toDate search sqlDate" name="table.u.createDate" searchCondition="toDateOfUseCheck" readonly="readonly" />
                            </alepo-core:td>
                        </alepo-core:tr>
                    </table>
                </alepo-core:td>
            </alepo-core:tr>
        </table>
        <br />
        <hr/>
        <br/>
        <input class="search-button" TYPE="button" value="<liferay-ui:message key=" SEARCH "/>" onclick="doSearch(oTableBankStatement, 'searchbankcrdb');" />
        <input name="reset-button" id="reset-button" type="reset" value='<liferay-ui:message key=' RESET ' />' />
    </form>
</fieldset>
