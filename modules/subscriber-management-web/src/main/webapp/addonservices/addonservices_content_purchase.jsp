<%@page import="com.alepo.product.ase.model.SubscriptionIdentifier"%>
<%@page import="java.util.List"%>
<%@page import="com.alepo.product.ase.service.SubscriptionIdentifierLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.text.DecimalFormat"%>
<jsp:directive.page import="com.alepo.action.ServiceOptionConf" />
<%
DecimalFormat decimalFormat = new DecimalFormat("0.00");
double setupFeeInEachInstalmet =0d;
double setupFee =0d;
int setupFeeInstalmentPeriod = 1;
Map<String, String> currencyOptionList = ConfUtil.getInstance().getKeyValues("[Supported_Currencies]", "admin.conf"); 
%>
<%!
	public String getServiceOptionCurrency(String serviceOptionIndex ) throws Exception
	{
		ServiceOptions serviceOptionObj = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.parseLong(serviceOptionIndex));
				return	serviceOptionObj.getCurrency();	
	}
%>
	<input type="hidden"  name="subscriberId" value="<%=subscriberId%>"/>
	<br/>
	<br/>
    <table id="Wrappertable-ServiceViewer">
	<tr>
	 <td colspan='5'>
	<div id="ServiceViewer">
	<div id="service-renderer">
		<table class="taglib-search-iterator"> 
			<tr class='header'>
			<th></th>
			<th>Services</th>
			<th>Period Fee</th>
			<th>Setup Fee</th>
			<th>Deposit Fee</th>
			</tr>	
		<%
				    if(rowMap!=null)
					for (int index = 0; index < rowMap.length; index++)
				        {
							Map<String, String> objMap = rowMap[index];
							boolean isSetupFeeWaiverRequired=true; 
							if(objMap.get("setupFees") != null && objMap.get("setupFeeInstalmentPeriod") != null)
							{
								setupFee = GetterUtil.getDouble(objMap.get("setupFees"));
								setupFeeInstalmentPeriod = GetterUtil.getInteger(objMap.get("setupFeeInstalmentPeriod"));
								if(setupFeeInstalmentPeriod > 1 && setupFee > 0d)
								{
								    setupFeeInEachInstalmet = setupFee/setupFeeInstalmentPeriod;
								}
								if(setupFeeInstalmentPeriod > 1 || setupFee == 0d)
								{
										isSetupFeeWaiverRequired=false;
								}								
							}
				            if (((objMap.get("serviceName")).trim()).equals(serviceName) && objMap.get("serviceOptionName").equals(serviceOptionName))
				            {	
								String serviceNameString =serviceName;  
								int purchaseOption = Integer.parseInt(objMap.get("purchaseOption"));
							   	if (purchaseOption == 0) 
								{
									serviceNameString +="-Service bundled with Plan";
								}
								String serviceOptionIndex=objMap.get("serviceOptionIndex");
								%>
					<tr class="header">
							<td width="5%">
							<input type="hidden" name="<portlet:namespace/>serviceName" value="<%=serviceName%>"> </td>	
							<td width="50%"><%=serviceNameString%>
							</td>
							<td width="15%">
							</td>
							<td width="15%"></td>
							<td width="15%"></td>
			         </tr>					
			        <tr>
						<td width="5%"></td>
						<td width='50%'><%=serviceOptionName%> &nbsp;&nbsp;<%=objMap.get("optionDescription")%></td>			
						<td width='15%'>
						<%= currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="PeriodFee_"+serviceOptionIndex%>' ><%=objMap.get("periodFees")%></alepo-core:span>
						<input type="hidden" id="Actual_PeriodFee_<%=serviceOptionIndex%>" value="<%=objMap.get("periodFees")%>">
						</td>
						<td width='15%'>
							<%= currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="SetupFee_"+serviceOptionIndex%>' ><%=setupFee%></alepo-core:span> 						
						<input type="hidden" id="Actual_SetupFee_<%=serviceOptionIndex%>" value="<%=setupFee%>">
						</td>
						<td width='15%'>
							<%= currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="DepositFee_"+serviceOptionIndex%>'><%=objMap.get("serviceOptionDeposit")%></alepo-core:span>
						<input type="hidden" id="Actual_DepositFee_<%=serviceOptionIndex%>" value="<%=objMap.get("serviceOptionDeposit")%>">
						</td>	
						<input type="hidden"  name="<portlet:namespace/>serviceOptionName" value="<%=serviceOptionName%>"> 		
				
			        </tr>	
					<tr>
								<td width="5%" ></td>
								<%if(objMap.get("serviceParameters") != ""){%>
									<td width='50%'>
										<div  id="parameters_view"> 
											<%@ include file="serviceparameters_content_purchase.jsp"%>								
										</div>
									</td>
								<% } %>	
								<td width='15%'></td>
								<td width='15%' valign="top">			
								 <%if(isShowable("SetupFeeWaiverAmount") && isSetupFeeWaiverRequired ){									
											 %>		   
												<input type="text" placeholder="<liferay-ui:message key="SETUPFEE_WAIVER"/>" id="<%=serviceOptionName%>_SetupFeeWaiverAmount" 
												name="<%=serviceOptionName%>_SetupFeeWaiverAmount" class="SetupFeeWaiverAmount number" style="width:80px;" />									
									<% }%>
									<%if(setupFeeInEachInstalmet != 0){%>			
									<font color="#545454">*<%=setupFeeInstalmentPeriod%> installments of $<%=decimalFormat.format(setupFeeInEachInstalmet)%> each will be charged</font>
								 	<%} %>
								</td>
								<td width='15%'></td>
					</tr>
								
								<% 
							}
					}%>		
				</table>
				</div>
			 </div>
			</td>
		 </tr>		 
		<tr>
				<td class="comments">
				<label><liferay-ui:message key="Comments"/><font color="red">*</font></label>
				</td>
				<td class="comments">
				<textarea name="<portlet:namespace/>operationComment" 
					class="required" maxchars="750" ></textarea>
				</td>
		</tr>
	</table>
		<br/>
		<hr/>
		<br/>
		<%
			String pName = "services_WAR_ocsbusinessconfig5231";
			//long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"services_WAR_ocsbusinessconfig5231");
			long plidServiceVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"services_WAR_ocsbusinessconfig5231");
			PortletURL externalSystemList = new PortletURLImpl(request, pName, plidServiceVal, PortletRequest.RENDER_PHASE);
			externalSystemList.setWindowState(LiferayWindowState.EXCLUSIVE);
			externalSystemList.setParameter("struts_action","/ase/servicesparameters_action");
			externalSystemList.setParameter("CMD","externalSystemList");
			
			String pCUGName = "cug_WAR_ratingcharging5231";
			long plidCUGVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"cug_WAR_ratingcharging5231");
			PortletURL cugListURL = new PortletURLImpl(request, pCUGName, plidCUGVal, PortletRequest.RENDER_PHASE);
			cugListURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			cugListURL.setParameter("struts_action","/ase/cug_action");
			cugListURL.setParameter("showAddButton","false");
			
			String pChannelName = "services_WAR_productcatalog5231";
			long plidchannelsVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"services_WAR_productcatalog5231");
			PortletURL channelListURL = new PortletURLImpl(request, pChannelName, plidchannelsVal, PortletRequest.RENDER_PHASE);
			channelListURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			channelListURL.setParameter("struts_action","/ase/servicesparameters_action");
			channelListURL.setParameter("CMD","selectchannellist");

			String pChannelNames = "services_WAR_productcatalog5231";
			long plidchannelsVals=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"services_WAR_productcatalog5231");
			PortletURL getChannelListURL = new PortletURLImpl(request, pChannelNames, plidchannelsVals, PortletRequest.RENDER_PHASE);
			getChannelListURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			getChannelListURL.setParameter("struts_action","/ase/servicesparameters_action");
			getChannelListURL.setParameter("CMD","channellist");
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
				url = '<%=getChannelListURL%>&packageName='+packageName;
				modalPopup(popupWindowTitle,url);
			}
		</script>
		
		<style type="text/css">	
			#Wrappertable-ServiceViewer .comments{
				padding:10px;
				}	
		</style>