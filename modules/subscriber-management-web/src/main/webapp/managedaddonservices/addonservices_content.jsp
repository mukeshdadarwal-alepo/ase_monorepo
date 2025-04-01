<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.portlet.PortletURLFactoryUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"%>
<%@page import="java.util.Arrays"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Set"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="java.util.Map"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%! Log logger=LogFactoryUtil.getLog("addonservicecontent.jsp"); %>

<%
logger.info("addOnService_content.jsp.................................");
ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(Long.parseLong(serviceTransactionIndex));
long subscriberIndex = GetterUtil.getLong(userIndex, 0);
%>
<input type="hidden"  name="<portlet:namespace/>subscriberId" value="<%=userIdd%>"/>
<input type="hidden"  name="<portlet:namespace/>serviceTransactionIndex" value="<%=serviceTransactionIndex%>"> 
	<div id="service-renderer" class="alptablewrapper">
		<table class="taglib-search-iterator">
			<tr>
				<td width="40%"><label><liferay-ui:message key="SERVICE_NAME" /></label></td>
				<td width="60%"><b class="ml-2"><%=serviceName%></b>
								<input type="hidden" name="<portlet:namespace/>serviceName" value="<%=serviceName%>"> </td>	
			</tr>
			<tr>
				<td width="40%"><label><liferay-ui:message key="Service Option Name" /></label></td>
				<td width="60%"><b class="ml-2 service-option"><%=serviceOptionName%></b>
								<input type="hidden"  name="<portlet:namespace/>serviceOptionName" value="<%=serviceOptionName%>"> </td>
								<input type="hidden" name="service_<%=serviceName%>" value="<%=serviceOptionName%>">
                                <input type="hidden" name="<%=serviceName%>_identifier" value="<%=serviceTransactionIndex%>">
			</tr>
		<%
					if(rowMap!=null)
				    for (int index = 0; index < rowMap.length; index++)
				        {
							Map<String, String> objMap = rowMap[index];
				            if (objMap.get("ServiceTransactionIndex").equals(serviceTransactionIndex) )
				            {
								String serviceOptionIndex=objMap.get("serviceOptionIndex");
								if(objMap.get("serviceParameters")!=null) 
								{
									String bundleInventory=null;
									if(objMap.get("bundledInventory")!=null)
										bundleInventory=objMap.get("bundledInventory");
									String serviceParameters = objMap.get("serviceParameters");
									String[] parameters = serviceParameters.split("@@");
									int counterIndex=0;
									for (int pIndex = 0; pIndex < parameters.length; pIndex++) 
									{
										String[] keyValueParam = parameters[pIndex].split(";");
										Map<String, String> keyValueMap = new HashMap<String, String>();
										
										
										for (int keyParamIndex = 0; keyParamIndex < keyValueParam.length; keyParamIndex++) 
										{
											String[] keyValue = keyValueParam[keyParamIndex].split("=");
											if (keyValue.length == 2)
												keyValueMap.put(keyValue[0],keyValue[1]);
											else
												keyValueMap.put(keyValue[0],"");
										}
										String valueInputControl = "";
										String displayType="";
										String parameterName = "";
										String inventorytypeIndex = keyValueMap.get("inventoryType");
										String stiValue = "";
										if(keyValueMap.get("serviceTransactionColumn") != null && !keyValueMap.get("serviceTransactionColumn").equals("null")){
											stiValue = keyValueMap.get("serviceTransactionColumn");
										}
										if(keyValueMap.containsKey("defaultValue") && callingJSPFlag){
										    stiValue = keyValueMap.get("defaultValue");
										}
										parameterName = keyValueMap.get("parameterName");	
										if(keyValueMap.get("valueInputControl") != null){
											valueInputControl = keyValueMap.get("valueInputControl");	
										}	
										if(keyValueMap.get("displayType") != null){
										    displayType = keyValueMap.get("displayType");	
										}
										String regex=GetterUtil.getString(keyValueMap.get("regex"),"");
										//logger.info("regex .............."+regex);
										String expression="";
										String regexClass="";
										if(StringUtils.isNotEmpty(regex)){
										    regexClass=" RegularExpression";
										    expression="expression='"+regex+"'";										    
										}
										%>								
									<tr style="display:<%=displayType.equals("4")?"none":"" %>">
										<td width="40%"><label> <%=parameterName%>  </label> 									
											<input type="hidden"  name="<portlet:namespace/>serviceParameterName" value="<%=parameterName%>"> 											
											</td>
										<td width="60%" style="white-space: normal;">							
											<%
										
											if(valueInputControl.equals("1") && keyValueMap.get("isIdentifierForAddon").equalsIgnoreCase("true")){										
												%>
													<select id="outputDataId<%=counter%>" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" style="width: 170px;" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>		
														<%
															if(subscriberIndex > 0){
																
																List<SubscriptionIdentifier> subscriptionIdentifierList = SubscriptionIdentifierLocalServiceUtil.getBySubscriberTypeAndIdentifier(subscriberIndex, parameterName, service.getSubscriptionType());
																for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifierList) {
																%>
																		<option value="<%=subscriptionIdentifier.getIdentifierValue()%>" <%=subscriptionIdentifier.getIdentifierValue().equalsIgnoreCase(stiValue)?"selected":""%> ><%=subscriptionIdentifier.getIdentifierValue()%></option>											
																<%
																}
															}
														%>
													</select> 
												<%}else if(valueInputControl.equals("0")){										
											%>

										<select id="outputDataId<%=counter%>" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>"  optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													<option value="">None</option>
													<%
														Map<String, String> parameterValueList = ConfUtil.getInstance()
																.getKeyValues("["+parameterName+"]", "admin.conf");
														for (Object key : parameterValueList.keySet().toArray()) {
													%>
															<option <%=stiValue.equals(key.toString())?"selected":""%> value="<%=key.toString()%>"><%=parameterValueList.get((String) key)%></option>											
													<%
														}
													%>
										</select> 
										<%}else if(valueInputControl.equals("1")){%>
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") +" "+regexClass%> my-2' <%=expression %> id="<%=parameterName%>_<%=serviceOptionIndex%>" maxlength="<%= keyValueMap.get("maxLength") %>"  id="outputDataId<%=counter%>" style="width: 230px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%}else if(valueInputControl.equals("2")){ %>
										<select name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" style="width: 230px"  multiple="multiple" size="5" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%	//values from database
											String serviceTransactionColumnValue=stiValue;
											//values from service configuration
											Map<String, String> objMap1 = ConfUtil.getInstance().getKeyValues("["+parameterName+"]", "admin.conf");
											Set<String> objValues = objMap1.keySet();
											Iterator<String> objIterator = objValues.iterator();
											while (objIterator.hasNext())
											{
												String objEntry = objIterator.next();					
												List<String> optionIds11=null;
													if(serviceTransactionColumnValue!=null){  
														optionIds11 = Arrays.asList(serviceTransactionColumnValue.split(","));    
													}						
												if(optionIds11 != null && optionIds11.contains(objEntry)){							
											%>
													<option value="<%=objEntry%>" selected="selected"><%=objMap1.get(objEntry)%></option>
												<%}else{%>
													<option value="<%=objEntry%>"><%=objMap1.get(objEntry)%></option>
												<%} %>
											<%}%>
										</select>
										<%}else if(valueInputControl.equals("3")){%>
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 230px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %> my-2' optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>							
										<%}else if(valueInputControl.equals("9")){%>
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") %> my-2' id="<%=parameterName%>_<%=serviceOptionIndex%>" maxlength="<%= keyValueMap.get("maxLength") %>"  id="outputDataId<%=counter%>" style="width: 230px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%String autoGeneratedServiceParam="";/*}else if(valueInputControl.equals("10")){
										    String autoGenerateServiceParam = ConfUtil.get("AutoServiceParameter");
											String autoGeneratedServiceParam = VanillaSubscriberDelegate.getInstance().generateRandomServiceParameter(autoGenerateServiceParam, true);
										*/%>
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") %> my-2' id="<%=parameterName%>_<%=serviceOptionIndex%>" maxlength="<%= keyValueMap.get("maxLength") %>"  id="outputDataId<%=counter%>" style="width: 230px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=autoGeneratedServiceParam%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%}else if(valueInputControl.equals("12")){%>
									 		<textarea <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' id="<%=parameterName%>_<%=serviceOptionIndex%>" id="outputDataId<%=counter%>" style="width: 230px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'><%=stiValue%></textarea>
										<%}else if(valueInputControl.equals("11") && keyValueMap.get("externalProcessor").equals("inventorylist"))
										{
												String inventoryName=keyValueMap.get("inventoryItem");
												String parameter="";
												if(bundleInventory!=null)
												{
													String[] array=bundleInventory.split("=");
													try{
													if(inventoryName.equals(array[0]))
													{
														parameter=array[1];
													}
													}catch(Exception e){
													}
												}
												url.setParameter("inventoryTypeIndex",inventorytypeIndex+"");
												url.setParameter("parameter", parameter);
												url.setParameter("serviceOptionIndex",serviceOptionIndex);							
												counter++;						
												url.setParameter("counter", counter+"");%>							
												<%if(!inventorytypeIndex.equals("0")){%>
													<table class="w-100"><tr><td class="pr-0">
												    <div class="search-input-container">
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %>  maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' >
													<button type="button" class="search-icon-button"  onclick="modalPopup('<liferay-ui:message key="SELECT_INVENTORY_"/>', '<%=url.toString()%>',800,600,'listsPopup');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
													</div>
													</td></tr></table>
												<%}else{%>								
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 230px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %> my-2' optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'> 
												<%} %>		
											<%
										    }else if(valueInputControl.equals("11") && keyValueMap.get("externalProcessor").equals("listAccessprofiletemplate")){
												String inventoryName=keyValueMap.get("inventoryItem");
												String parameter="";
												
												counter++;						
												%>	
												<table><tr><td>
												     <div class="search-input-container">
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style=""
													 name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													<button type="button" class="search-icon-button"  onclick="openExternalPopup('<%=counter%>');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
													</div>
													</td></tr></table>
											<%
								 		    
											} else if(valueInputControl.equals("11") && keyValueMap.get("externalProcessor").equals("CUGLIst")){
											    logger.info("addOnService_content.jsp.................................CUGLIst");
												String parameter="";
												counter++;						
												%>	
												<table><tr><td>
												    <div class="search-input-container">
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 120px;"
													 name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													 </td><td>
													<button type="button" class="search-icon-button search-button"  onclick="openCUGLISTPopup('<%=counter%>');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
													</div>
													</td></tr></table>
											<%
										    } else if(valueInputControl.equals("11") && keyValueMap.get("externalProcessor").equals("PackageList")){
												String packageName = keyValueMap.get("packageName");
												stiValue = keyValueMap.get("defaultValue");
												counter++;
												logger.info("addOnService_content.jsp.................................PackageList ");%>
													<table>
													<tr>
														<td>
															<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %>  maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 120px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' >
														</td>
														<td> 
														<%if(StringUtils.isNotEmpty(keyValueMap.get("defaultValue"))){%>
															<input type="button" class="button" value="Show" onclick="viewDetailsChannelList('<%=packageName%>');">
														<%}else{%>
															<input type="button" class="search-button"  onclick="showChannels('<%=packageName%>','<%=counter%>','<%=serviceOptionIndex%>');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
														<%}%>
														</td>
													</tr>
												</table>

											<%
										    }%>									
										</td>
									</tr>
									<%}
								}
							} 
		}%>		
		<tr>
			<td><label><liferay-ui:message key="Comments"/><font color="red">*</font></label>
			</td>
			<td class="pl-2 mr-2">
			<textarea name="<portlet:namespace/>operationComment" 
				class="w-85 required" maxchars="750"></textarea>
			</td>
		</tr>
		</table>
		</div>
		<%
			String pName = "services_WAR_ocsbusinessconfig";
			long plidServiceVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,pName);
			PortletURL externalSystemList = PortletURLFactoryUtil.create(request, pName, plidServiceVal, PortletRequest.RENDER_PHASE);
			externalSystemList.setWindowState(LiferayWindowState.POP_UP);
			externalSystemList.setParameter("mvcPath", "/serviceparameters/externalSystemList.jsp");
			externalSystemList.setParameter("CMD","externalSystemList");
			
			String pCUGName = "cug_WAR_ratingcharging";			
			long plidCUGVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,pCUGName);
			PortletURL cugListURL = PortletURLFactoryUtil.create(request, pCUGName, plidCUGVal , PortletRequest.RENDER_PHASE);
			cugListURL.setWindowState(LiferayWindowState.POP_UP);
			cugListURL.setParameter("mvcPath", "/cug/cug_list.jsp");
			cugListURL.setParameter("showAddButton","false");

			String pChannelName = "cug_WAR_ratingcharging";			
			long plidchannelsVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,pChannelName);
			PortletURL channelListURL = PortletURLFactoryUtil.create(request, pChannelName, plidchannelsVal, PortletRequest.RENDER_PHASE);
			channelListURL.setWindowState(LiferayWindowState.POP_UP);
			channelListURL.setParameter("mvcPath", "/serviceparameters/externalSystemList.jsp");
			channelListURL.setParameter("CMD","selectchannellist");
			
			String pChannelNames = "services_WAR_productcatalog";
			long plidchannelsVals=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pChannelNames);
			PortletURL getChannelListURL = PortletURLFactoryUtil.create(request, pChannelNames, plidchannelsVals, PortletRequest.RENDER_PHASE);
			getChannelListURL.setWindowState(LiferayWindowState.POP_UP);
			getChannelListURL.setParameter("mvcPath","/serviceparameters/channelList_popup.jsp");
			getChannelListURL.setParameter("CMD","channellist");

		%>
		<script type="text/javascript">
			function openExternalPopup(eleID){
				var externalProcessor='listAccessProfileTemplate';
				if(externalProcessor!=''){
					var url='<%=externalSystemList.toString()%>&operation='+externalProcessor+'&eleID=outputDataId'+eleID;
					var popupWindowTitle='External System List';
					modalPopup(popupWindowTitle,url,700, 500,'listsPopup');	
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
			function showChannels(packageName,appendCounterId,serviceOptionIndex){
					var channelNames = jQuery('#service-renderer #outputDataId'+appendCounterId).val();
					var url='<%=channelListURL.toString()%>&packageName='+packageName+'&counter=' + appendCounterId+'&previousChannel=' + channelNames+'&serviceOptionIndex='+serviceOptionIndex;
					var popupWindowTitle='Select Channel';
					modalPopup(popupWindowTitle,url);	
			}
			
			function viewDetailsChannelList(packageName){
				var popupWindowTitle='Item List';
				url = '<%=getChannelListURL%>&packageName='+packageName;
				modalPopup(popupWindowTitle,url);
			}

		</script>
		<style>
		.service-option {
            display: inline-block;
            word-break: break-word;
        }
		</style>