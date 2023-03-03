<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@include file="../init.jsp" %>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%
	String userId = "";
	if(request.getParameter("userId") != null && !request.getParameter("userId").equals(""))
	{
		userId = request.getParameter("userId");
	}
	String ocsId = "4";
 %>
 <script type="text/javascript">
	 function chkCustomerID()
	 {
		 if(!($('#customerID').val()))
		 {
			 alert('Customer ID is required');
			 return false;
		 }
		 return true;
	 }
 </script>
 <style type="text/css">
	#ocsSearchsessionCalls input[type="text"],input[type="password"] {
		width: 185px;
	}
	
	#ocsSearchsessionCalls textarea {
	    height: 30px;
		width: 185px;
	    min-width: 80px;
	}
	
	#ocsSearchsessionCalls select {
		min-width: 50px;
		width: 50px;
		max-width: 192px;
	}

.main {
	width: 280px;
}

.left {
	width: 140px;
	float: left;
	text-align: left;
}

.right {
	width: 140px;
	float: right;
	text-align: right;
}
</style>

<form id="ocsSearchsessionCalls" class="searchForm">
    <table class="taglib-search-iterator">
        <tr>
            <td>
                <table class="taglib-search-iterator">
                    <tr>
                        <td>
                            <label>
                                <liferay-ui:message key="ACCOUNTING_LOG_USER_ID" />
                            </label>
                            <br />
                            <select id="userId" style="width: 80px;">
                                <option value="eq">Is</option>
                            </select>
                            <input type="text" id="customerID" size="25" name="replace.userId" maxlength="253" searchCondition="userId">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <label>
                                <liferay-ui:message key="ACCOUNTING_LOG_IP_ADDRESS" />
                            </label>
                            <br />
                            <select id="framedAddress">
                                <option value="eq">Is</option>
                                <option value="sw">StartsWith</option>
                                <option value="ew">EndsWith</option>
                                <option value="like">Contains</option>
                            </select>
                            <input class="search ipAddress" type="text" size="25" name="table.a.framedAddress" maxlength="20" searchCondition="framedAddress">
                        </td>
                    </tr>
                </table>
            </td>
            <td>
                <table class="taglib-search-iterator">
                    <tr>
                        <td>
                            <label>
                                <liferay-ui:message key="ACCOUNTING_LOG_CALLER_ID" />
                            </label>
                            <br />
                            <select id="accountinglog_callerId">
                                <option value="eq">Is</option>
                                <option value="sw">StartsWith</option>
                                <option value="ew">EndsWith</option>
                                <option value="like">Contains</option>
                            </select>
                            <input class="search" name="table.a.callerId" type="text" size="25" maxlength="20" searchCondition="accountinglog_callerId">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <label>
                                <liferay-ui:message key="ACCOUNTING_LOG_IMSI" />
                            </label>
                            <br />
                            <select id="imsi">
                                <option value="eq">Is</option>
                                <option value="sw">StartsWith</option>
                                <option value="ew">EndsWith</option>
                                <option value="like">Contains</option>
                            </select>
                            <input class="search" type="text" size="25" name="table.a.imsi" searchCondition="imsi">
                        </td>
                    </tr>
                </table>
            </td>
            <td valign="top">
                <table class="taglib-search-iterator">
                    <tr align="left">
                        <td>
                            <div class="main">
								<div class="left">
									<label><liferay-ui:message key="START_TIME" /></label>
								</div>
								<div class="right">
									<label><liferay-ui:message key="ACCOUNTING_LOG_ACCT_DATE" /></label>
								</div>
							</div>  
                            <br/>
                            <select id="fromDateCheck" style="display: none;">
                                <option value="ge">Greater Than Equals</option>
                            </select>
                            <input type="text" size="25" class="fromDate search sqlDate" name="table.a.acctDate" searchCondition="fromDateCheck" readonly="readonly" />
                            <label>
                                <liferay-ui:message key="to" />
                            </label>
                            <select id="toDateCheck" style="display: none;">
                                <option value="le">Less Than Equals</option>
                            </select>
                            <input type="text" size="25" class="toDate search sqlDate" name="table.a.acctDate" searchCondition="toDateCheck" readonly="readonly" />
                        </td>
                    </tr>
                </table>
            </td>
        </tr>
    </table>
    <br/>
    <hr>
    <br/>
    <input class="search-button" TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="chkCustomerID(); oTableOCSAccountingSummaryLog.fnDraw(true);oTableOCSSummaryLog.fnDraw(true);return false;" />
    <input id="reset-button" TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="resetForm('ocsSearchsessionCalls'); oTableOCSAccountingSummaryLog.fnDraw(true);oTableOCSSummaryLog.fnDraw(true);" />
    <input class="reset-button" type="button" value="<liferay-ui:message key="REFRESH_DATA"/>" onclick="oTableOCSAccountingSummaryLog.fnDraw(true); oTableOCSSummaryLog.fnDraw(true);">
    <input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onClick="toggleSearch('#ocsSearchsessionCalls','#ocssessioncalls_list');" />
</form>