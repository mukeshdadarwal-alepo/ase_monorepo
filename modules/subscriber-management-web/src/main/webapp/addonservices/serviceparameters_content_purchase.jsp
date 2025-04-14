
<table id="serviceParameters_<%=serviceOptionName%>" > 
					<%if(objMap.get("serviceParameters")!=null) 
								{
									String bundleInventory=null;
									if(objMap.get("bundledInventory")!=null)
										bundleInventory=objMap.get("bundledInventory");
									String serviceParameters = objMap.get("serviceParameters");
									boolean isContainsAlacarteTag=false;
									if(objMap.get("isContainsAlacarteTag")!=null){
										isContainsAlacarteTag = Boolean.valueOf(objMap.get("isContainsAlacarteTag"));
									}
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
										else if(StringUtils.isNotEmpty(keyValueMap.get("defaultValue"))){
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
										String expression="";
										String regexClass="";
										if(StringUtils.isNotEmpty(regex)){
										    regexClass=" RegularExpression";
										    expression="expression='"+regex+"'";										    
										}
										%>
									<tr style="display:<%=displayType.equals("4")?"none":"" %>">
										<td width="25%">
										<label style="vertical-align:middle; text-align:center;"> <%=parameterName%>  </label>
										 <input type="hidden"  name="<portlet:namespace/>serviceParameterName" value="<%=parameterName%>"> </td>
										<td width="50%" style="white-space: normal;">
										<%
											if(displayType.equals("4")) {
										%>
											<input type="hidden"
												   name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>"
												   value="<%=stiValue%>"
												   optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
											<%
											}
										//logger.info("valueInputControl is======="+valueInputControl);
										if(valueInputControl.equals("1") && keyValueMap.get("isIdentifierForAddon").equalsIgnoreCase("true")){										
											%>
												<select id="outputDataId<%=counter%>" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" style="width: 240px;" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>		
													<%
														if(subscriberIndex > 0){
														    
														    List<SubscriptionIdentifier> subscriptionIdentifierList = SubscriptionIdentifierLocalServiceUtil.getBySubscriberTypeAndIdentifier(subscriberIndex, keyValueMap.get("parameterName"), service.getSubscriptionType());
															for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifierList) {
															%>
																	<option value="<%=subscriptionIdentifier.getIdentifierValue()%>" <%=subscriptionIdentifier.getIdentifierValue().equalsIgnoreCase(stiValue)?"selected":""%> ><%=subscriptionIdentifier.getIdentifierValue()%></option>											
															<%
															}
														}
													%>
												</select> 
										<%}else	if(valueInputControl.equals("0")){										
										%>
										<select id="outputDataId<%=counter%>" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" style="width: 240px;" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
													<option value="">None</option>
													

													<%
													if( keyValueMap.get("dropdownValuesOfControl") !=null){ 
														String[] paramValues = keyValueMap.get("dropdownValuesOfControl").split(",");
														for (String key : paramValues) {
													%>
														<option value="<%=key%>"><%=key%></option>
													<%} 
													}else{
													    Map<String, String> parameterValueList = ConfUtil.getInstance()
																.getKeyValues("["+parameterName+"]", "admin.conf");
														for (Object key : parameterValueList.keySet().toArray()) {
													%>
															<option <%=stiValue.equals(key.toString())?"selected":""%> value="<%=key.toString()%>"><%=parameterValueList.get((String) key)%></option>											
													<%
														}
													}
													%>
										</select> 
										<%}else if(valueInputControl.equals("1")){
									 		if(displayType.equals("4")){%>
												<select id="outputDataId<%=counter%>" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" style="width: 240px;" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>		
													<%
														if(subscriberIndex > 0){
															List<SubscriptionIdentifier> subscriptionIdentifierList = SubscriptionIdentifierLocalServiceUtil.getBySubscriberTypeAndIdentifier(subscriberIndex, keyValueMap.get("parameterName"), service.getSubscriptionType());
															for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifierList) {
															%>
																	<option value="<%=subscriptionIdentifier.getIdentifierValue()%>" <%=subscriptionIdentifier.getIdentifierValue().equalsIgnoreCase(stiValue)?"selected":""%> ><%=subscriptionIdentifier.getIdentifierValue()%></option>											
															<%
															}
														}
													%>
												</select>
										<%}else{%>
											<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") +" "+regexClass %>' <%=expression %> id="<%=parameterName%>_<%=serviceOptionIndex%>" maxlength="<%= keyValueMap.get("maxLength") %>"  id="outputDataId<%=counter%>" style="width: 240px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%}%>
										<%}else if(valueInputControl.equals("2")){ %>
										<select name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" style="width: 240px"  multiple="multiple" size="5" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%	//values from database
											String serviceTransactionColumnValue=stiValue;
											//logger.info("serviceTransactionColumnValue  is:----"+serviceTransactionColumnValue);
											//values from service configuration
											Map<String, String> objMap1 = ConfUtil.getInstance().getKeyValues("["+parameterName+"]", "admin.conf");
											Set<String> objValues = objMap1.keySet();
											//logger.info("objMap1===="+ objMap1);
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
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 240px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>							
										<%}else if(valueInputControl.equals("9")){%>
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' id="<%=parameterName%>_<%=serviceOptionIndex%>" maxlength="<%= keyValueMap.get("maxLength") %>"  id="outputDataId<%=counter%>" style="width: 240px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%}else if(valueInputControl.equals("10")){
										    String autoGenerateServiceParam = ConfUtil.get("AutoServiceParameter");
											String autoGeneratedServiceParam = "";//VanillaSubscriberDelegate.getInstance().generateRandomServiceParameter(autoGenerateServiceParam, true);%>
									 		<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' id="<%=parameterName%>_<%=serviceOptionIndex%>" maxlength="<%= keyValueMap.get("maxLength") %>"  id="outputDataId<%=counter%>" style="width: 240px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=autoGeneratedServiceParam%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
										<%}else if(valueInputControl.equals("12")){%>
									 		<textarea <%=displayType.equals("3")?"readonly":"" %> class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' id="<%=parameterName%>_<%=serviceOptionIndex%>" id="outputDataId<%=counter%>" style="width: 240px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'><%=stiValue%></textarea>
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
													            <div class="search-input-container">
													            <input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %>  maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>">
													            <button type="button" class="search-icon-button"  onclick="modalPopup('<liferay-ui:message key="SELECT_INVENTORY_"/>', '<%=url.toString()%>',800,600,'listsPopup');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
													            </div>
												<%}else{%>								
													<input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="width: 240px;" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'> 
												<%} %>		
											<%
										    }else if(valueInputControl.equals("11") &&  keyValueMap.get("externalProcessor").equals("listAccessprofiletemplate")){
												String inventoryName=keyValueMap.get("inventoryItem");
												String parameter="";
												
												counter++;						
												%>
													<div class="search-input-container">
                                                      <input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>">
                                                      <button type="button" class="search-icon-button" onclick="ServiceFunctions.openExternalPopup('<%=counter%>');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
                                                    </div>
											<%
										    
										} else if(valueInputControl.equals("11") && keyValueMap.get("externalProcessor").equals("CUGLIst")){
												String parameter="";
												counter++;						
												%>
                                                        <div class="search-input-container">
                                                          <input type="<%=keyValueMap.get("validation").contains("mask")?"password":"text" %>" <%=displayType.equals("3")?"readonly":"" %> maxlength="<%= keyValueMap.get("maxLength") %>" id="outputDataId<%=counter%>" style="" name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>" value="<%=stiValue%>" class='<%=keyValueMap.get("validation").replaceAll(","," ") %>' optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
                                                          <button type="button" class="search-icon-button" onclick="ServiceFunctions.openCUGLISTPopup('<%=counter%>');" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
                                                        </div>
											<%
										    } else if(valueInputControl.equals("11") && keyValueMap.get("externalProcessor").equals("PackageList")){
												String packageName = keyValueMap.get("packageName");
												counter++;
												String userIndex = keyValueMap.get("userIndex");
												logger.info("addOnService_content.jsp.................................PackageList ");%>
													<div class="search-input-container">
                                                        <input type="<%=keyValueMap.get("validation").contains("mask") ? "password" : "text"%>"
                                                               <%=displayType.equals("3") ? "readonly" : ""%>
                                                               id="outputDataId<%=counter%>"
                                                               name="<portlet:namespace/>serviceTransactionColumn<%=parameterName%>"
                                                               value="<%=stiValue%>"
                                                               class="form-control <%=keyValueMap.get("validation").replaceAll(","," ")%>">

                                                        <%if(StringUtils.isNotEmpty(keyValueMap.get("defaultValue")) && !isContainsAlacarteTag) {%>
                                                            <button type="button"
                                                                    class="search-icon-button"
                                                                    onclick="ServiceFunctions.viewDetailsChannelList('<%=packageName%>');">
                                                                <i class="fa-solid fa-list-ul gray-icon"></i>
                                                            </button>
                                                        <%} else {%>
                                                            <button type="button"
                                                                    class="search-icon-button"
                                                                    onclick="ServiceFunctions.showChannels('<%=packageName%>','<%=counter%>','<%=serviceOptionIndex%>','<%=userIndex%>');"
                                                                    optionval='<%=serviceName+"-"+keyValueMap.get("parameterName")%>'>
                                                                <i class="fa-solid fa-magnifying-glass gray-icon"></i>
                                                            </button>
                                                        <%}%>
                                                    </div>
											<%
										    }%>									
										</td>
								</tr>
									<%}
								}%>
</table>
<style>
.custom-icon
{
 margin-right:38rem !important;
}
.search-input-container input {
 padding-right: 40px !important; /* Create space for the icon */
 width: 100% !important;
}
.search-input-container .search-icon-button {
 position: absolute !important;
 top: 50% !important;
 transform: translateY(-50%) !important;
 background: none !important;
 border: none !important;
 padding: 8px !important;
 cursor: pointer !important;
 min-width: 36px !important; /* Ensure minimum clickable area */
}
</style>



