<%@page import="com.alepo.product.ase.model.ServicesTransactions"%>
<%@page import="com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Services"%>
<%@page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.SubscriptionIdentifierLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.SubscriptionIdentifier"%>
<%@page import="java.util.List"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>

<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>

<%! Log logger=LogFactoryUtil.getLog("addonservicecontent.jsp"); %>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%

ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(Long.parseLong(serviceTransactionIndex));
long subscriberIndex = GetterUtil.getLong(userIndex, 0);
%>
<input type="hidden"  name="<portlet:namespace/>subscriberId" value="<%=userIdd%>"/>
<input type="hidden"  name="<portlet:namespace/>serviceTransactionIndex" value="<%=serviceTransactionIndex%>"> 
	<div id="service-renderer">
		<table class="taglib-search-iterator">
			<tr>
				<td width="50%"><label><liferay-ui:message key="SERVICE_NAME" /></label></td>
				<td width="50%"><b><%=serviceName%></b>
								<input type="hidden" name="<portlet:namespace/>serviceName" value="<%=serviceName%>"> </td>	
			</tr>
			<tr>
				<td width="50%"><label><liferay-ui:message key="Service Option Name" /></label></td>
				<td width="50%"><b><%=serviceOptionName%></b>
								<input type="hidden"  name="<portlet:namespace/>serviceOptionName" value="<%=serviceOptionName%>"> </td>		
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
										<td width="50%"><label> <%=parameterName%>  </label> 									
											<input type="hidden"  name="<portlet:namespace/>serviceParameterName" value="<%=parameterName%>"> 											
											</td>
										<td width="50%" style="white-space: normal;">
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
										
										<select id="outputDataId<%=counter%>" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" style="width: 170px;" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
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
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") +" "+regexClass%>' <%=expression %> id="<%=parameterName%>_<%=serviceOptionIndex%>" maxlength="<%= keyValueMap.get("maxLength") %>"  id="outputDataId<%=counter%>" style="width: 170px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%}else if(valueInputControl.equals("2")){ %>
										<select name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" style="width: 170px"  multiple="multiple" size="5" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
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
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 170px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>							
										<%}else if(valueInputControl.equals("9")){%>
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' id="<%=parameterName%>_<%=serviceOptionIndex%>" maxlength="<%= keyValueMap.get("maxLength") %>"  id="outputDataId<%=counter%>" style="width: 170px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%String autoGeneratedServiceParam="";/*}else if(valueInputControl.equals("10")){
										    String autoGenerateServiceParam = ConfUtil.get("AutoServiceParameter");
											String autoGeneratedServiceParam = VanillaSubscriberDelegate.getInstance().generateRandomServiceParameter(autoGenerateServiceParam, true);
										*/%>
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' id="<%=parameterName%>_<%=serviceOptionIndex%>" maxlength="<%= keyValueMap.get("maxLength") %>"  id="outputDataId<%=counter%>" style="width: 170px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=autoGeneratedServiceParam%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%}else if(valueInputControl.equals("12")){%>
									 		<textarea <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' id="<%=parameterName%>_<%=serviceOptionIndex%>" id="outputDataId<%=counter%>" style="width: 170px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'><%=stiValue%></textarea>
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
													<table><tr><td>
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %>  maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 120px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' >
													</td>
													<td> 
													<input type="button" class="search-button"  onclick="modalPopup('Select Inventory ','<%=url.toString()%>');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													</td></tr></table>
												<%}else{%>								
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 170px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'> 
												<%} %>		
											<%
										    }else if(valueInputControl.equals("11") && keyValueMap.get("externalProcessor").equals("listAccessprofiletemplate")){
												String inventoryName=keyValueMap.get("inventoryItem");
												String parameter="";
												
												counter++;						
												%>	
												<table><tr><td>						
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 120px;"
													 name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													 </td><td> 
													<input type="button" class="search-button"  onclick="openExternalPopup('<%=counter%>');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													</td></tr></table>
											<%
										    
											} else if(valueInputControl.equals("11") && keyValueMap.get("externalProcessor").equals("CUGLIst")){
											    logger.info("addOnService_content.jsp.................................CUGLIst");
												String parameter="";
												counter++;						
												%>	
												<table><tr><td>						
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 120px;"
													 name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													 </td><td> 
													<input type="button" class="search-button"  onclick="openCUGLISTPopup('<%=counter%>');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													</td></tr></table>
											<%
										    } else if(valueInputControl.equals("11") && keyValueMap.get("externalProcessor").equals("PackageList")){
												String packageName = keyValueMap.get("packageName");
												counter++;
												logger.info("addOnService_content.jsp.................................PackageList ");%>
													<table><tr><td>
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %>  maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 120px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' >
													</td>
													<td> 
													<input type="button" class="search-button"  onclick="showChannels('<%=packageName%>','<%=counter%>','<%=serviceOptionIndex%>');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													</td></tr></table>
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
			<td>
			<textarea name="<portlet:namespace/>operationComment" 
				class="required" maxchars="750" ></textarea>
			</td>
		</tr>
		</table>
		</div>
		<br/>
		<hr/>
		<br/>
		<%
			String pName = "services_WAR_ocsbusinessconfig5231";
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
			function showChannels(packageName,appendCounterId,serviceOptionIndex){
					var channelNames = jQuery('#service-renderer #outputDataId'+appendCounterId).val();
					var url='<%=channelListURL.toString()%>&packageName='+packageName+'&counter=' + appendCounterId+'&previousChannel=' + channelNames+'&serviceOptionIndex='+serviceOptionIndex;
					var popupWindowTitle='Select Channel';
					modalPopup(popupWindowTitle,url);	
			}
		</script>