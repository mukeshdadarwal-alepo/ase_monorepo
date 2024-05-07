<%@page import="java.text.DecimalFormat"%>
<%@page import="com.liferay.portal.kernel.json.*"%>	
<%
	DecimalFormat decimalFormat = new DecimalFormat("0.00");
	double setupFeeInEachInstalmet = 0d;
	double setupFee = 0d;
	int setupFeeInstallmentPeriod = 1;
	Map<String, String> currencyOptionList = ConfUtil.getInstance().getKeyValues("[Supported_Currencies]",
			"admin.conf");
%>
<style>
	#ServiceViewer table th,#ServiceViewer table td{
		padding:4px;	
	}
	
	#ServiceViewer table tr.header{
		font-weight:bold;
		background:#eee;
		border:#999 1px solid; 
	}
	
	#ServiceViewer table tr.header td,#ServiceViewer table tr.header th{
		padding:6px;
	}
	
	#ServiceViewer table{
		border:#999 1px solid;
	}
	#ServiceViewer{
     padding-right: 5em !important;
     padding-top: 1em !important;
	}
</style>
<%!public String getServiceOptionCurrency(String serviceOptionIndex) throws Exception {
		ServiceOptions serviceOptionObj = ServiceOptionsLocalServiceUtil
				.getServiceOptions(Long.parseLong(serviceOptionIndex));
		return serviceOptionObj.getCurrency();
	}%>

<div class="container-fluid">
    <div class="">
        <input type="hidden" name="subscriberId" value="<%=subscriberId%>" />
<div id="Wrappertable-ServiceViewer">
			<div id="ServiceViewer">
				<div id="service-renderer alptablewrapper">
					<table class="taglib-search-iterator">
						<tr class='header'>
							<th></th>
							<th>Services</th>
							<th>Period Fee</th>
							<th>Setup Fee</th>
							<th>Deposit Fee</th>
						</tr>
						<%if (rowMap != null)
								for (int index = 0; index < rowMap.length; index++) {
									Map<String, String> objMap = rowMap[index];
									boolean isSetupFeeWaiverRequired = true; 
									if(objMap.get("setUpFees") != null && objMap.get("setupFeeInstalmentPeriod") != null)
									{
										setupFeeInstallmentPeriod = GetterUtil.getInteger(objMap.get("setupFeeInstalmentPeriod"));
									}
									if (((objMap.get("serviceName")).trim()).equals(serviceName)
											&& objMap.get("serviceOptionName").equals(serviceOptionName)) {
										String serviceNameString = serviceName;
										int purchaseOption = Integer.parseInt(objMap.get("purchaseOption"));
										if (purchaseOption == 0) {
											serviceNameString += "-Service bundled with Plan";
										}
										String serviceOptionIndex = objMap.get("serviceOptionIndex");
						%>
						<tr class="header">
						<input type="hidden" name="<portlet:namespace/>serviceName" value="<%=serviceName%>">
						<input type="hidden" name="<portlet:namespace/>service_<%=serviceName%>" value="<%=serviceOptionName%>">
						<td width="33%"><%=serviceNameString%></td>
						<td width="20%"></td>
						<td width="27%"></td>
						<td width="20%"></td>
			         </tr>	
			         				
			        <tr>
			        	<td width='33%' style='vertical-align: top;'><%=serviceOptionName%> <br><br><%=objMap.get("optionDescription")%>
						<br><br>
							<table style='border-collapse: collapse; border: none;'>
							<tr>
							<%if(objMap.get("serviceParameters") != ""){%>
							<td colspan="1" style="vertical-align: middle;">
    							<div id="parameters_view"> 
        						<%@ include file="serviceparameters_content_purchase.jsp"%>
        						</div>
							</td>
							<%}%>
							</tr>
						</table>				
						</td>		
						<td width='20%' style='vertical-align: top;'>
						<table style='border-collapse: collapse; border: none;'>
						<%
							
						JSONArray periodFeesArray = JSONFactoryUtil.createJSONArray(objMap.get("periodFees"));				
						if (periodFeesArray != null && periodFeesArray.length() > 0) {
						    for (int i = 0; i < periodFeesArray.length(); i++) {
						        JSONObject fee = periodFeesArray.getJSONObject(i);
						        String feeName = fee.getString("feeName");
						        double feeAmount = fee.getDouble("feeAmount");
						        %>
						        
						        <tr>
        							<td width='25%'>
        								<alepo-core:span id='<%="PeriodFee_"+serviceOptionIndex+"_"+feeName%>' ><%=feeName%></alepo-core:span>
        							</td>
        							<td width='25%'>
        								<%=currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="PeriodFee_"+serviceOptionIndex+"_"+feeName%>' class='<%="PeriodFees_"+serviceOptionIndex%>'><%=feeAmount%></alepo-core:span>
        								<input type="hidden" class="Actual_PeriodFee_<%=serviceOptionIndex%>" id="Actual_PeriodFee_<%=serviceOptionIndex+"_"+feeName%>" value="<%=feeAmount%>">
        							</td>
        						</tr>						        
						        <%
						
							}
						}%>
						 </table>
    					</td>
						
						<td width='27%' style='vertical-align: top;'>
						<table style='border-collapse: collapse; border: none;'>
						<%
							
						JSONArray setUpFeesArray = JSONFactoryUtil.createJSONArray(objMap.get("setUpFees"));				
						if (setUpFeesArray != null && setUpFeesArray.length() > 0) {
						    for (int i = 0; i < setUpFeesArray.length(); i++) {
						        JSONObject fee = setUpFeesArray.getJSONObject(i);
						        String feeName = fee.getString("feeName");
						        double feeAmount = fee.getDouble("feeAmount");
						        double setupFeeInEachInstallment = 0d;
						        
						        
						        if (setupFeeInstallmentPeriod > 1) {
						            if (feeAmount > 0d) {
						                setupFeeInEachInstallment = feeAmount / setupFeeInstallmentPeriod;
						            }
						        }
						        if (feeAmount == 0d) {
						            isSetupFeeWaiverRequired = false;
						        }

						        %>
						        
						        <tr>
        							<td width='25%'>
        								<alepo-core:span id='<%="SetUpFee_"+serviceOptionIndex+"_"+feeName%>' ><%=feeName%></alepo-core:span>
        							</td>
        							<td width='25%'>
        								<%=currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="SetUpFee_"+serviceOptionIndex+"_"+feeName%>' class='<%="SetupFees_"+serviceOptionIndex%>'><%=feeAmount%></alepo-core:span>
        								<input type="hidden" class="Actual_SetupFee_<%=serviceOptionIndex%>" id="Actual_SetupFee_<%=serviceOptionIndex+"_"+feeName%>" value="<%=feeAmount%>">
        							</td>
        						</tr>
        						<tr>
        						<td width='25%'></td>
									<td width='25%'>			
										<%if(isShowable("SetupFeeWaiverAmount") && isSetupFeeWaiverRequired){%>		   
											<input type="text" placeholder="<liferay-ui:message key="SETUPFEE_WAIVER"/>" id="<%=serviceOptionName%>_SetupFeeWaiverAmount_<%=feeName%>" 
											name="<%=serviceName%>_SetupFeeWaiverAmount_<%=feeName%>" class="SetupFeeWaiverAmount number" style="width:85px;" oninput="validateDecimalInput(event)" 
											<% if (getReadonly("SetupFeeWaiverAmount") != "") { %>
												readonly="readonly"
											<% } %>/>									
										<%}%>
										<%if(setupFeeInEachInstallment != 0){%>			
											<font color="#545454">*<%=setupFeeInstallmentPeriod%> installments of $<%=decimalFormat.format(setupFeeInEachInstallment)%> each will be charged.</font>
										<%}%>
									</td>	
								</tr>							        
						        <%
						
							}
						}%>
						 </table>
						 </td>						 
						 
						<td width='20%' style='vertical-align: top;'>
						<table style='border-collapse: collapse; border: none;'>
						<%
						JSONArray depositFeesArray = JSONFactoryUtil.createJSONArray(objMap.get("depositFees"));				
						if (depositFeesArray != null && depositFeesArray.length() > 0) {
						    for (int i = 0; i < depositFeesArray.length(); i++) {
						        JSONObject fee = depositFeesArray.getJSONObject(i);
						        String feeName = fee.getString("feeName");
						        double feeAmount = fee.getDouble("feeAmount");
						        
						        %>
						        
						        <tr>
        							<td width='25%'>
        								<alepo-core:span id='<%="DepositFee_"+serviceOptionIndex+"_"+feeName%>'><%=feeName%></alepo-core:span>
        							</td>
        							<td width='25%'>
        								<%=currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="DepositFee_"+serviceOptionIndex+"_"+feeName%>' class='<%="DepositFees_"+serviceOptionIndex%>'><%=feeAmount%></alepo-core:span>
        								<input type="hidden" class="Actual_DepositFee_<%=serviceOptionIndex%>" id="Actual_DepositFee_<%=serviceOptionIndex+"_"+feeName%>" value="<%=feeAmount%>">
        							</td>
        						</tr>
        						<tr>
        						<td width='25%'></td>
									<td width='25%'>			
										<%if(isShowable("DepositWaiverAmount") && feeAmount > 0){%>		   
											<input type="text" placeholder="<liferay-ui:message key="WAIVER_AMOUNT"/>" id="<%=serviceOptionName%>_DepositWaiverAmount_<%=feeName%>" 
											name="<%=serviceName%>_DepositWaiverAmount_<%=feeName%>" class="DepositWaiverAmount number" style="width:85px;" oninput="validateDecimalInput(event)"
											<% if (getReadonly("DepositWaiverAmount") != "") {%> 
												readonly="readonly" 
											<%}%>
											/>									
										<%}%>
									</td>	
								</tr>				        									        
							<%}
						 }%>
						 </table>
						 </td>
						
			        </tr>	

						<%
							}
								}
						%>
					</table>
				</div>
			</div>
</div>
    </div>
    <div class="row">
        <div class="col-md-12 p-3">
            <div class="row">
                <label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
            </div>
            <div class="row comments">
                <textarea
				name="<portlet:namespace/>operationComment" class="required"
				maxchars="750"></textarea>
            </div>
        </div>
    </div>
</div>
<%
	String pName = "services_WAR_ocsbusinessconfig";
	//long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"services_WAR_ocsbusinessconfig");
	long plidServiceVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true,
			"services_WAR_ocsbusinessconfig");
	PortletURL externalSystemList = PortletURLFactoryUtil.create(request, pName, plidServiceVal,
			PortletRequest.RENDER_PHASE);
	externalSystemList.setWindowState(LiferayWindowState.POP_UP);
	externalSystemList.setParameter("mvcPath", "/serviceparameters/externalSystemList.jsp");
	externalSystemList.setParameter("CMD", "externalSystemList");

	String pCUGName = "cug_WAR_ratingcharging";
	long plidCUGVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true,
			"cug_WAR_ratingcharging");
	PortletURL cugListURL = PortletURLFactoryUtil.create(request, pCUGName, plidCUGVal,
			PortletRequest.RENDER_PHASE);
	cugListURL.setWindowState(LiferayWindowState.POP_UP);
	cugListURL.setParameter("mvcPath", "/cug/cug_list.jsp");
	cugListURL.setParameter("showAddButton", "false");

	String pChannelName = "services_WAR_productcatalog";
	long plidchannelsVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true,
			"services_WAR_productcatalog");
	PortletURL channelListURL = PortletURLFactoryUtil.create(request, pChannelName, plidchannelsVal,
			PortletRequest.RENDER_PHASE);
	channelListURL.setWindowState(LiferayWindowState.POP_UP);
	channelListURL.setParameter("mvcPath", "/serviceparameters/externalSystemList.jsp");
	channelListURL.setParameter("CMD", "selectchannellist");

	String pChannelNames = "services_WAR_productcatalog";
	long plidchannelsVals = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true,
			"services_WAR_productcatalog");
	PortletURL getChannelListURL = PortletURLFactoryUtil.create(request, pChannelNames, plidchannelsVals,
			PortletRequest.RENDER_PHASE);
	getChannelListURL.setWindowState(LiferayWindowState.POP_UP);
	getChannelListURL.setParameter("mvcPath", "/serviceparameters/externalSystemList.jsp");
	getChannelListURL.setParameter("CMD", "channellist");
%>
<script type="text/javascript">
			function openExternalPopup(eleID){
				var externalProcessor='listAccessProfileTemplate';
				if(externalProcessor!=''){
					var url='<%=externalSystemList.toString()%>&operation='+externalProcessor+'&eleID=outputDataId'+eleID;
					var popupWindowTitle='External System List';
					modalPopup(popupWindowTitle,url);	
				}
			}
			
			function openCUGLISTPopup(eleID){
				//var externalProcessor=$('#externalProcessor').val();
				//if(externalProcessor!=''){
					var url='<%=cugListURL.toString()%>&eleID=outputDataId'+eleID;
					console.log('url:',url);
					var popupWindowTitle='CUG List';
					modalPopup(popupWindowTitle,url);	
				//}
			}
			function showChannels(packageName,appendCounterId,serviceOptionIndex,userIndex){
					var channelNames = jQuery('#service-renderer #outputDataId'+appendCounterId).val();
					var url='<%=channelListURL.toString()%>&packageName='+packageName+'&counter=' + appendCounterId+'&previousChannel=' + channelNames+'&serviceOptionIndex='+serviceOptionIndex+'&userIndex='+userIndex;
					var popupWindowTitle='Select Channel';
					modalPopup(popupWindowTitle,url);	
			}

			function viewDetailsChannelList(packageName){
				var popupWindowTitle='Item List';
				url = '<%=getChannelListURL%>
	&packageName=' + packageName;
		modalPopup(popupWindowTitle, url);
	}
</script>

