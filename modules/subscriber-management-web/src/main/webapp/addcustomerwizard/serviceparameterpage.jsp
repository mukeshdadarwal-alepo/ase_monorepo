<%@include file="../init.jsp"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.alepo.se.crm.pc.model.*"%>
<%@page import="com.alepo.se.crm.pc.service.*"%>
<%@page import="com.alepo.se.crm.inventory.model.InventoryType"%>
<%@page import="com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil"%>

<%! Log logger=LogFactoryUtil.getLog("com.alepo.serviceslist_jsp"); %>
<%
	DecimalFormat decimalFormat = new DecimalFormat("0.00");
	double setupFeeInEachInstalmet =0d;
	double setupFee =0d;
	int setupFeeInstalmentPeriod = 1;
	int serviceIndex=ParamUtil.getInteger(request, "serviceIndex");
	int serviceOptionIndex=ParamUtil.getInteger(request, "serviceOptionIndex");
	String serviceOptionElementName=ParamUtil.getString(request, "serviceOptionElementName","");
	long subscriberIndex=ParamUtil.getLong(request, "subscriberIndex",0);
	//Get Service 
	Services service=ServicesLocalServiceUtil.getServices((long)serviceIndex);
	ServiceOptions serviceOption=ServiceOptionsLocalServiceUtil.getServiceOptions((long)serviceOptionIndex);  
	//
	long plidValInv = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"inventoryrepository_WAR_inventorymanagement");
	String pNameInv = "inventoryrepository_WAR_inventorymanagement";
	PortletURL pUsersURL = PortletURLFactoryUtil.create(request, pNameInv, plidValInv, PortletRequest.RENDER_PHASE);
	pUsersURL.setWindowState(LiferayWindowState.POP_UP);
	pUsersURL.setParameter("mvcPath","/inventoryrepository/inventory_popup.jsp");
	pUsersURL.setParameter("CMD", "popup");
	pUsersURL.setParameter("fromAddSubscriber", "true");
	pUsersURL.setParameter("subscriberIndex", subscriberIndex+"");
	
	//	
	List<ServiceParameters> allParametersList=(List<ServiceParameters>)request.getAttribute("allParametersList");	
	StringBuilder bundledInventory = (StringBuilder)request.getAttribute("bundledInventory");
	Boolean serviceAlreadyPurchased=(Boolean)request.getAttribute("serviceAlreadyPurchased");
	Map<String, String> alreadyPurchasedParameterMap = (Map<String, String>)request.getAttribute("alreadyPurchasedParameters");
	
	String pCUGName = "cug_WAR_ratingcharging";
	long plidCUGVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pCUGName);
	PortletURL cugListURL = PortletURLFactoryUtil.create(request, pCUGName, plidCUGVal, PortletRequest.RENDER_PHASE);
	cugListURL.setWindowState(LiferayWindowState.POP_UP);
	cugListURL.setParameter("mvcPath","/cug/cug_list.jsp");
	cugListURL.setParameter("showAddButton","false");

    String pName = "services_WAR_productcatalog";
    long plidServiceVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"services_WAR_productcatalog");
    PortletURL externalSystemList = PortletURLFactoryUtil.create(request, pName, plidServiceVal, PortletRequest.RENDER_PHASE);
    externalSystemList.setWindowState(LiferayWindowState.POP_UP);
    externalSystemList.setParameter("mvcPath","/serviceparameters/externalSystemList.jsp");
    externalSystemList.setParameter("CMD","externalSystemList");
    externalSystemList.setParameter("eleID","defaultValue");

	String pChannelName = "services_WAR_productcatalog";
	long plidchannelsVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pChannelName);
	PortletURL channelListURL = PortletURLFactoryUtil.create(request, pChannelName, plidchannelsVal, PortletRequest.RENDER_PHASE);
	channelListURL.setWindowState(LiferayWindowState.POP_UP);
	channelListURL.setParameter("mvcPath","/serviceparameters/externalSystemList.jsp");
	channelListURL.setParameter("CMD","selectchannellist");

	String pChannelNames = "services_WAR_productcatalog";
	long plidchannelsVals=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pChannelNames);
	PortletURL getChannelListURL = PortletURLFactoryUtil.create(request, pChannelNames, plidchannelsVals, PortletRequest.RENDER_PHASE);
	getChannelListURL.setWindowState(LiferayWindowState.POP_UP);
	getChannelListURL.setParameter("mvcPath","/serviceparameters/externalSystemList.jsp");
	getChannelListURL.setParameter("CMD","channellist");
%>
<script type="text/javascript">

		function renderURLInv(parameter, serviceOptionIndex, appendCounterId, inventoryTypeIndex,serviceOptionElementName)
		{
			var affName = $("[name=<portlet:namespace/>affiliateIndex] option:selected" ).text();
			var url = '<%=pUsersURL%>' + 
						'&inventoryTypeIndex=' + inventoryTypeIndex +
						'&parameter=' + parameter + 
						'&serviceOptionIndex=' + serviceOptionIndex + 
						'&counter=' + appendCounterId+ 
						'&serviceOptionElementName='+serviceOptionElementName;
			
			if(affName != "") {
				modalPopup('<liferay-ui:message key="INVENTORY"/>', url+"&fromAddUserAffiliateName="+affName ,'700','600');
			} else {
				modalPopup('<liferay-ui:message key="INVENTORY"/>', url, '700','600');
			}
		}
		
		$(document).ready(function(){
			$('[id=serviceParameters<%=serviceOptionElementName %>]').fadeOut(1000, function() {
		        $('[id=serviceParameters<%=serviceOptionElementName %>]').css("background-color", "#FFF").fadeIn(1000);
		    });
		});
		
		function openCUGLISTPopup(eleID){
			var url='<%=cugListURL.toString()%>&eleID=outputDataId'+eleID;
			var popupWindowTitle='CUG List';
			modalPopup(popupWindowTitle,url, '700','600');
		}
		function showChannels(packageName,appendCounterId,serviceOptionIndex){
			var channelNames = jQuery('#outputDataId'+appendCounterId).val();
			var url='<%=channelListURL.toString()%>&packageName='+packageName+'&counter=' + appendCounterId+'&previousChannel='+ channelNames+'&serviceOptionIndex='+serviceOptionIndex;
			var popupWindowTitle='Select Channel';
			modalPopup(popupWindowTitle,url, '700','600');
		}

        function openExternalPopup(eleID){
        	var externalProcessor='listAccessProfileTemplate';
        	console.log("eleID : ",eleID);
        	if(externalProcessor!=''){
        	    var url='<%=externalSystemList.toString()%>&operation='+externalProcessor+'&eleID=outputDataId'+eleID;
        		var popupWindowTitle='External System List';
        		modalPopup(popupWindowTitle,url ,'700','600');
        	}
        }
		function viewDetailsChannelList(packageName){
			var popupWindowTitle='Item List';
			url = '<%=getChannelListURL%>&packageName='+packageName;
			modalPopup(popupWindowTitle,url, '700','600');
		}

</script>
<input type="hidden" name="serviceOptions" value="<%=serviceOptionElementName %>"/>
<table id="serviceParameters<%=serviceOptionElementName %>" style="background:#eee;"> 
		<%	
			for(ServiceParameters serviceParameter:allParametersList){
			    int valueInputControl = serviceParameter.getValueInputControl();
				int displayType = serviceParameter.getDisplayType();
				String parameterName = serviceParameter.getParameterName();
				String validation=serviceParameter.getValidation();
				long inventorytypeIndex = serviceParameter.getInventoryTypeIndex();
				String externalProcessor = serviceParameter.getExternalProcessor();
				String defaultValue=serviceParameter.getDefaultValue();
				String stiValue = "";
				String packageName=serviceParameter.getPackageName();
				if(StringUtils.isNotEmpty(serviceParameter.getDefaultValue())){
					stiValue = serviceParameter.getDefaultValue();
				}
				if(StringUtils.isNotEmpty(serviceParameter.getDefaultValue())  && defaultValue.startsWith("<INV")){
					stiValue = "";
				}
				/*if(serviceAlreadyPurchased){
			    	stiValue = alreadyPurchasedParameterMap.get(serviceParameter.getParameterName()); 
				}*/
				String regex=serviceParameter.getRegex();
				String expression="";
				String regexClass="";
				String inventoryItem = "";
				if(StringUtils.isNotEmpty(regex)){
				    regexClass=" RegularExpression";
				    expression="expression='"+regex+"'";										    
				}
		%>
			  	
			  <tr style="display:<%=displayType==4?"none":"" %>">
			  	<td width="25%">
			  		<label><%=parameterName%></label>
			  		<input type="hidden" name="parameterName_<%=serviceOptionElementName %>" value="<%=parameterName%>" displayType="<%=displayType %>">
			  	</td>
			  	<td width="5%"></td>
			  	<td width="25%" style="padding-left: 0px">
			  		<%if(valueInputControl==1 && serviceParameter.isIdentifierForAddon(serviceOptionIndex)){%>
						<select name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" style="width: 208px"
								id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
								class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control' >
							<option value="">New Subscription</option>
							<%
								if(subscriberIndex > 0){
								    
								    List<SubscriptionIdentifier> subscriptionIdentifierList = SubscriptionIdentifierLocalServiceUtil.getBySubscriberTypeAndIdentifier(subscriberIndex, serviceParameter.getParameterName(), service.getSubscriptionType());
									for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifierList) {
									%>
											<option value="<%=subscriptionIdentifier.getIdentifierValue()%>"><%=subscriptionIdentifier.getIdentifierValue()%></option>											
									<%
									}
								}
							%>
						</select> 
					<%}else if(valueInputControl==0){										
					%>
					<select name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" style="width: 208px"
							id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
							class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control' >
						<option value="">None</option>
						<%
						    Map<String, String> parameterValueMap = ConfUtil.getInstance().getKeyValues("["+parameterName+"]", "admin.conf");
							for (Object key : parameterValueMap.keySet().toArray()) {
						%>
								<option <%=stiValue.equals(key.toString())?"selected":""%> value="<%=key.toString()%>"><%=parameterValueMap.get((String) key)%></option>											
						<%
						}
						%>
					</select> 
					<%}else if(valueInputControl==1){%>
						<input 	type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %> 
								class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control' <%=expression %> value="<%=stiValue%>"
								name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" maxlength="50"
								id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"/>
				 	<%}else if(valueInputControl==2){ %>
						<select name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
								style="width: 170px"  multiple="multiple" size="5"
								id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
								class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'>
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
					<%}else if(valueInputControl==3){%>
				 		<input 	type="<%=validation.contains("mask")?"password":"text" %>" style="width: 170px;" maxlength="50"
				 				name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" value="<%=stiValue%>"
				 				id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
				 				class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'>
					<%}else if(valueInputControl==9){%>
				 		<input 	type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %> 
				 				class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control' maxlength="50" style="width: 200px;"
				 				name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" value="<%=stiValue%>"
				 				id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>">
					<%}else if(valueInputControl==10){
					    String autoGenerateServiceParam = ConfUtil.get("AutoServiceParameter");
						String autoGeneratedServiceParam = "";%>
				 		<input 	type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %> 
				 				class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control' maxlength="50"
				 				name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" 
				 				style="width: 200px;" value="<%=autoGeneratedServiceParam%>"
				 				id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"/>
					<%}else if(valueInputControl==12){%>
				 		<textarea <%=displayType==3?"readonly":"" %> class='<%=validation.replaceAll(","," ") %>' style="width: 200px;" 
				 				name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
				 				class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'
				 				id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"><%=stiValue%></textarea>
					<%}else if(valueInputControl==11 && "inventorylist".equalsIgnoreCase(externalProcessor) && serviceParameter.getInventoryTypeIndex() >0 )
					{
					    
						if(inventorytypeIndex!=0){
						    inventoryItem = InventoryTypeLocalServiceUtil.getInventoryType(Long.valueOf(serviceParameter.getInventoryTypeIndex())).getInventoryTypeName();
						    String bundledInventoryParameter = "";
							if(StringUtils.isNotEmpty(bundledInventory.toString()))
							{
								String[] bundledInventoryArray=bundledInventory.toString().split("=");
								if(inventoryItem.equals(bundledInventoryArray[0]))
								{
								    bundledInventoryParameter=bundledInventoryArray[1];
								}
								//logger.info("19 bundleInventory is=========================="+bundledInventoryParameter);
							}
							
						%>
						
							<table style="border:none"> 
								<tr>
									<td style="padding-left: 0px">
										<input 	type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %>  
												maxlength="50" style="width: 200px;" value="<%=""%>"
												name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" 
												id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
												class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'/>
										<button id="search-button_<%=serviceOptionIndex %>_<%=serviceParameter.getParameterName()%>" name="search" type="button" 
										onClick="renderURLInv('<%=bundledInventoryParameter %>', '<%=serviceOptionIndex %>', '<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>', '<%=serviceParameter.getInventoryTypeIndex() %>','<%=serviceOptionElementName%>')" 
										class="btn btn-outline-primary input-search-icon"><i class="fa-solid fa-magnifying-glass pt-4"></i></button>
									</td>
								</tr>
							</table>
						<%}else{%>								
							<input 	type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %> 
									maxlength="50" style="width: 170px;" value="<%=stiValue%>"
									name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
									id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
									class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'/>
						<%} %>		
					<%
				    }else if(valueInputControl==11 && "listAccessprofiletemplate".equalsIgnoreCase(externalProcessor) ){
						%>	
							<table style="border:none"><tr>
								<td>						
									<input	type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %> 
											maxlength="50" style="width: 120px;" value="<%=stiValue%>"
								 			name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
								 			id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
								 			class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'>
									<button id="search-button_<%=serviceOptionIndex %>_<%=serviceParameter.getParameterName()%>" name="search" type="button"
                                    onclick="openExternalPopup('<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>');"
                                    class="search-button btn btn-outline-primary input-search-icon"><i class="fa-solid fa-magnifying-glass pt-4"></i></button>
								</td>
							</tr></table>
					<%
				    
					}else if(valueInputControl==11 && "CUGLIst".equalsIgnoreCase(externalProcessor) ){
						%>	
						<table style="border:none">
							<tr>
								<td>						
									<input 	type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %> 
											maxlength="50" style="width: 120px;" value="<%=stiValue%>" 
							 				name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
							 				class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'
							 				id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"/>
									<button id="search-button_<%=serviceOptionIndex %>_<%=serviceParameter.getParameterName()%>" name="search" type="button"
                                    onClick="openCUGLISTPopup('<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>');"
                                    class="btn btn-outline-primary input-search-icon"><i class="fa-solid fa-magnifying-glass pt-4"></i></button>
								</td>
							</tr>
						</table>
					<%
				    }else if(valueInputControl==11 && "PackageList".equalsIgnoreCase(externalProcessor) ){ 
						String[] optionElementName = serviceOptionElementName.split("_");
						//optionElementName[0] -- serviceIndex
						//optionElementName[1] -- serviceOptionIndex
						String result = optionElementName[1];
						%>
						<table style="border:none">
							<tr>
								<td>
								<input 	type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %>  
												maxlength="50" style="width: 200px;" value="<%=stiValue%>"
												name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" 
												id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
												class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'/>
								</td>
								<% if(StringUtils.isEmpty(stiValue)) { %>
								<td>
									<button id="search-button_<%=serviceOptionIndex %>_<%=serviceParameter.getParameterName()%>" name="search" type="button"
                                    onClick="showChannels('<%=packageName%>','<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>','<%=result%>');"
                                    class="btn btn-outline-primary input-search-icon mt-4"><i class="fa-solid fa-magnifying-glass "></i></button>
								</td>
								<% } %>
							</tr>
						</table>
					<%
					}%>
			  	</td>
			  	
				<td width="25%" id="viewDetails">
					<%if(StringUtils.isNotEmpty(serviceParameter.getDefaultValue()) && "PackageList".equalsIgnoreCase(externalProcessor)){%>
						<input type="button" class="button" value="Show" id="show-button" onclick="viewDetailsChannelList('<%=packageName%>');">
					<%}%>
				</td>
			  </tr>	  
		<%}
		%>		
</table>