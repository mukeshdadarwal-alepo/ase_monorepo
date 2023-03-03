<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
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
	#pcrfSearchsessionCalls input[type="text"],input[type="password"] {
		width: 185px;
	}
	#pcrfSearchsessionCalls textarea 
	{
	    height: 30px;
		width: 185px;
	    min-width: 80px;
	}
	#pcrfSearchsessionCalls select {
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
<form id="pcrfSearchsessionCalls" class="searchForm">
	<table class="taglib-search-iterator">
		<tr>
			<td >
				<table class="taglib-search-iterator">
					<tr ><td>
							<label><liferay-ui:message key="ACCOUNTING_LOG_USER_ID" /></label>
							<br />
							<select id="SUBSCRIBERID" >
								<option value="eq">Is</option>							
							</select>
							<input id="customerID" type="text" size="25" name="replace.SUBSCRIBERID" maxlength="253" searchCondition="SUBSCRIBERID">
					</td></tr>
					<tr ><td>
							<label>
								<liferay-ui:message key="ACCOUNTING_LOG_IP_ADDRESS" />
							</label>
							<br />
							<select id="framedAddress" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search ipAddress" type="text" size="25" name="table.a.FRAMEDADDRESS" maxlength="20" searchCondition="framedAddress">
					</td></tr>
				</table>
			</td >
			<td >
				<table class="taglib-search-iterator">
					<tr><td>
							<label>
								<liferay-ui:message key="PCRFACCOUNTING_LOG_MSISDN" />
							</label>
							<br />
							<select id="imsi" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="25" name="table.a.MSISDN" searchCondition="msisdn">
					</td></tr>
					<tr><td>
							<label>
								<liferay-ui:message key="ACCOUNTING_LOG_IMSI" />
							</label>
							<br />
							<select id="imsi" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="25" name="table.a.imsi" searchCondition="imsi">
					</td></tr>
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
							<input type="text" class="fromDate search sqlDate" name="table.a.acctDate" searchCondition="fromDateCheck" readonly="readonly"/>
							<label><liferay-ui:message key="to" /></label>
							<select id="toDateCheck" style="display: none;">
			                    <option value="le">Less Than Equals</option>
			                </select>
							<input  type="text" class="toDate search sqlDate" name="table.a.acctDate" searchCondition="toDateCheck" readonly="readonly"/>
						</td>	
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
	<input class="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="if(chkCustomerID()){oTablePCRFAccountingSummaryLog.fnDraw(true);oTableSummaryLog.fnDraw(true);}"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('pcrfSearchsessionCalls');oTablePCRFAccountingSummaryLog.fnDraw(true);oTableSummaryLog.fnDraw(true);"/>
	<input class="reset-button"  type="button" value="<liferay-ui:message key="REFRESH_DATA"/>" onclick="oTablePCRFAccountingSummaryLog.fnDraw(true);oTableSummaryLog.fnDraw(true);">
	<input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onClick="toggleSearch('#pcrfSearchsessionCalls','#pcrfSessioncalls_list');" />
</form>


