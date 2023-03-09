<%@page import="com.liferay.portal.kernel.util.StringPool"%>
<%@ include file="../init.jsp" %>
<%
	String category = ParamUtil.getString(request,"category",StringPool.BLANK);
	String helptype = ParamUtil.getString(request,"helptype",StringPool.BLANK);

%>

<div style="width:800px">	
	<div style="padding: 10px 10px 0px;">		
		<div style="padding:0 0 10px 0"><liferay-ui:message key="PaymentGatewayConfig_HelpPageMessage"/></div>
	
				
				<!-- Table goes in the document BODY -->
				<div style="max-height:500px;overflow:auto">
					<table class="gridtable" width="100%">
					<tr>
						<th width="150">Parameter / Variable</th><th>Information</th>
					</tr>	
					<% if(helptype.equals("parameters")){ %>			
					<tr>
						<td>Static Values</td><td>Any static value will be considered as request parameter</td>
					</tr>
					<tr>
						<td>Request Parameters</td><td>[cardNumber], [cvv], [expirationMonth], [expirationShortYear], [expirationYear], [paymentAmount], [RETURNURL]
					</tr>	
					<tr>
						<td>User</td><td>[USER.customField1], [USER.customField10], [USER.customField2 ], [USER.customField3 ], [USER.customField4 ], [USER.customField5 ], [USER.customField6 ], [USER.customField7 ], [USER.customField8 ], [USER.customField9 ], [USER.userId], [USER.userIndex]</td>
					</tr>
					<tr>
						<td>UserDetails</td><td>[USERDETAILS.address1], [USERDETAILS.address2], [USERDETAILS.ccEncryptionMethod], [USERDETAILS.city], [USERDETAILS.company], [USERDETAILS.country], [USERDETAILS.creditCardNumber], [USERDETAILS.creditExpiration], [USERDETAILS.creditHolderAddress], [USERDETAILS.creditHolderCity], [USERDETAILS.creditHolderCityZip], [USERDETAILS.creditHolderCountry], [USERDETAILS.creditHolderName], [USERDETAILS.creditHolderState], [USERDETAILS.customInfo1], [USERDETAILS.customInfo10], [USERDETAILS.customInfo11], [USERDETAILS.customInfo12], [USERDETAILS.customInfo13], [USERDETAILS.customInfo14], [USERDETAILS.customInfo15], [USERDETAILS.customInfo16], [USERDETAILS.customInfo17], [USERDETAILS.customInfo18], [USERDETAILS.customInfo19], [USERDETAILS.customInfo2], [USERDETAILS.customInfo20], [USERDETAILS.customInfo21], [USERDETAILS.customInfo22], [USERDETAILS.customInfo23], [USERDETAILS.customInfo24], [USERDETAILS.customInfo25], [USERDETAILS.customInfo26], [USERDETAILS.customInfo27], [USERDETAILS.customInfo28], [USERDETAILS.customInfo29], [USERDETAILS.customInfo3], [USERDETAILS.customInfo30], [USERDETAILS.customInfo4], [USERDETAILS.customInfo5], [USERDETAILS.customInfo6], [USERDETAILS.customInfo7], [USERDETAILS.customInfo8], [USERDETAILS.customInfo9], [USERDETAILS.dateOfBirth], [USERDETAILS.email], [USERDETAILS.faxHome], [USERDETAILS.firstName], [USERDETAILS.lastName], [USERDETAILS.middleName], [USERDETAILS.mobile], [USERDETAILS.phoneFax], [USERDETAILS.phoneHome], [USERDETAILS.phoneWork], [USERDETAILS.preferredCurrency], [USERDETAILS.salutation], [USERDETAILS.state], [USERDETAILS.zip]</td>
					</tr>
					<tr>
						<td>PaymentLog</td><td>[PAYMENTLOG.amount], [PAYMENTLOG.gatewayIndex], [PAYMENTLOG.paymentDate], [PAYMENTLOG.paymentLogIndex], [PAYMENTLOG.txn_ref]</td>
					</tr>
					<% if(!category.equals("paymentParam")){%>
						<tr>
							<td>Payment Parameters</td><td>Any payment parameter can be used as placeholder, eg. [&lt;&lt;Payment Parameter Name&gt;&gt;]</td>
						</tr>
					<%}%>
						<% }else if(helptype.equals("beanshell")){%>							
							<% if(category.equals("s2sbeanshell")){%>
							<tr>
								<td>Implicit Objects</td><td>FAILED,APPROVED,DECLINED,TXN_REF,PAYMENTDATE,PAYMENT_INDEX,User,UserDetails,logger_,response</td>
							</tr>
							<%}else if(category.equals("additionParams")){%>
								<tr>
									<td>Implicit Objects</td><td>User,UserDetails,logger_,response,GatewayConfig,PaymentLog,Params</td>
								</tr>
							<%}else{%>
							<tr>
								<td>Implicit Objects</td><td>User,UserDetails,logger_,response,ResponseParam,RequestParams,PaymentLog,GatewayConfig</td>
							</tr>	
							<%}%>
						<% } %>	
					</table>
					</div>

					
		</div>
</div>

<!-- CSS goes in the document HEAD or added to your external stylesheet -->
<style type="text/css">
table.gridtable {
	font-family: verdana,arial,sans-serif;
	font-size:11px;
	color:#333333;
	border-width: 1px;
	border-color: #666666;
	border-collapse: collapse;
}
table.gridtable th {
	border-width: 1px;
	padding: 8px;
	border-style: solid;
	border-color: #666666;
	background-color: #dedede;
}
table.gridtable td {
	border-width: 1px;
	padding: 8px;
	border-style: solid;
	border-color: #666666;
	background-color: #ffffff;
}
</style>
