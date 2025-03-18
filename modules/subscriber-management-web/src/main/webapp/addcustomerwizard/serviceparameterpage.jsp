<%@include file="../init.jsp"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.alepo.se.crm.pc.model.*"%>
<%@page import="com.alepo.se.crm.pc.service.*"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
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
	//
	Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/inventory-repository");
	PortletURL inventoryListURL = PortletURLFactoryUtil.create(request, "inventoryrepository_WAR_inventorymanagement", layout1.getPlid(), PortletRequest.RENDER_PHASE);
	inventoryListURL.setWindowState(LiferayWindowState.POP_UP);
	inventoryListURL.setParameter("mvcPath","/inventoryrepository/inventory_popup.jsp");
	inventoryListURL.setParameter("CMD", "popup");
	inventoryListURL.setParameter("fromAddSubscriber", "true");
	inventoryListURL.setParameter("subscriberIndex", subscriberIndex+"");
	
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
	channelListURL.setParameter("mvcPath","/serviceparameters/selectchannellist_popup.jsp");
	channelListURL.setParameter("CMD","selectchannellist");

	String pChannelNames = "services_WAR_productcatalog";
	long plidchannelsVals=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pChannelNames);
	PortletURL getChannelListURL = PortletURLFactoryUtil.create(request, pChannelNames, plidchannelsVals, PortletRequest.RENDER_PHASE);
	getChannelListURL.setWindowState(LiferayWindowState.POP_UP);
	getChannelListURL.setParameter("mvcPath","/serviceparameters/channelList_popup.jsp");
	getChannelListURL.setParameter("CMD","channellist");
%>

<script type="text/javascript">

		function renderURLInv(parameter, serviceOptionIndex, appendCounterId, inventoryTypeIndex,serviceOptionElementName)
		{
			var affName = $("[name=<portlet:namespace/>affiliateIndex] option:selected" ).text();
			var url = '<%=inventoryListURL%>' +
						'&inventoryTypeIndex=' + inventoryTypeIndex +
						'&parameter=' + parameter +
						'&serviceOptionIndex=' + serviceOptionIndex +
						'&counter=' + appendCounterId+
						'&serviceOptionElementName='+serviceOptionElementName;

			if(affName != "") {
				modalPopup('<liferay-ui:message key="INVENTORY"/>', url+"&fromAddUserAffiliateName="+affName ,'900','540');
			} else {
				modalPopup('<liferay-ui:message key="INVENTORY"/>', url, '900','540');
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
		
		function showChannels(packageName, appendCounterId, serviceOptionIndex) {
		    var channelNames = jQuery('#outputDataId' + appendCounterId).val() || "";
		    var encodedPackageName = encodeURIComponent(packageName);
		    var encodedChannelNames = encodeURIComponent(channelNames);
		    var encodedCounter = encodeURIComponent(appendCounterId);
		    var encodedServiceOptionIndex = encodeURIComponent(serviceOptionIndex);
		    
		    // Store the current channel value as a data attribute on the element
		    jQuery('#outputDataId' + appendCounterId).attr('data-previous-selection', channelNames);
		    
		    var url = '<%=channelListURL.toString()%>' + 
		              '&packageName=' + encodedPackageName + 
		              '&counter=' + encodedCounter + 
		              '&previousChannel=' + encodedChannelNames + 
		              '&serviceOptionIndex=' + encodedServiceOptionIndex;
		              
		    console.log("Opening channel selector with previously selected: " + channelNames);
		    modalPopup('Select Channel', url, '790', '600');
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
			modalPopup(popupWindowTitle,url, '790','600');
		}

</script>
<div class="service-divider">
  <span><alepo-core:message key="Parameters"/></span>
</div>
<input type="hidden" name="serviceOptions" value="<%=serviceOptionElementName %>"/>

<div id="serviceParameters<%=serviceOptionElementName %>" class="p-3 mb-3 bg-sop">
    <div class="row">
        <%
        for(ServiceParameters serviceParameter : allParametersList){
            String parameterName = serviceParameter.getParameterName();
            int valueInputControl = serviceParameter.getValueInputControl();
            int displayType = serviceParameter.getDisplayType();
            String validation = serviceParameter.getValidation();
            long inventorytypeIndex = serviceParameter.getInventoryTypeIndex();
            String externalProcessor = serviceParameter.getExternalProcessor();
            String defaultValue = serviceParameter.getDefaultValue();
            String stiValue = "";
            String packageName = serviceParameter.getPackageName();
            if(StringUtils.isNotEmpty(serviceParameter.getDefaultValue())){
                stiValue = serviceParameter.getDefaultValue();
            }
            if(StringUtils.isNotEmpty(serviceParameter.getDefaultValue()) && defaultValue.startsWith("<INV")){
                stiValue = "";
            }
            String regex = serviceParameter.getRegex();
            String expression = "";
            String regexClass = "";
            String inventoryItem = "";
            if(StringUtils.isNotEmpty(regex)){
                regexClass = " RegularExpression";
                expression = "expression='" + regex + "'";
            }
        %>
            <div class="col-3 mb-3" style="display:<%=displayType==4?"none":"" %>">
                <label><%=parameterName%></label>
                <input type="hidden" name="parameterName_<%=serviceOptionElementName %>" value="<%=parameterName%>" displayType="<%=displayType %>">

                <% if(valueInputControl==1 && serviceParameter.isIdentifierForAddon(serviceOptionIndex)){ %>
                    <select name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                            id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                            class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control width80'>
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
                <% } else if(valueInputControl==0){ %>
                    <select name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                            id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                            class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control width80'>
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
                <% } else if(valueInputControl==1){ %>
                    <input  type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %>
                            class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control width80' <%=expression %> value="<%=stiValue%>"
                            name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" maxlength="50"
                            id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"/>
                <% } else if(valueInputControl==2){ %>
                    <select name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                            multiple="multiple" size="5"
                            id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                            class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control width80'>
                        <%
                        String serviceTransactionColumnValue=stiValue;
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
                <% } else if(valueInputControl==3 || valueInputControl==9 || valueInputControl==10){ %>
                    <input  type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %>
                            class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control width80' maxlength="50"
                            name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>" value="<%=stiValue%>"
                            id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>">
                <% } else if(valueInputControl==12){ %>
                    <textarea <%=displayType==3?"readonly":"" %> class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control width80'
                            name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                            id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"><%=stiValue%></textarea>
                <% } else if(valueInputControl==11 && "inventorylist".equalsIgnoreCase(externalProcessor) && serviceParameter.getInventoryTypeIndex() >0 ){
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
                        }
                %>
                    <div class="search-input-container width80">
                        <input  type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %>
                                maxlength="50" value="<%=""%>"
                                name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                                id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                                class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'/>
                        <button id="search-button_<%=serviceOptionIndex %>_<%=serviceParameter.getParameterName()%>" name="search" type="button"
                                onClick="renderURLInv('<%=bundledInventoryParameter %>', '<%=serviceOptionIndex %>', '<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>', '<%=serviceParameter.getInventoryTypeIndex() %>','<%=serviceOptionElementName%>')"
                                class="search-icon-button" <%=displayType==3?"disabled":"" %>><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
                    </div>
                <% } else { %>
                    <input  type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %>
                            maxlength="50" value="<%=stiValue%>"
                            name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                            id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                            class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control width80'/>
                <% } %>
                <% } else if(valueInputControl==11 && "listAccessprofiletemplate".equalsIgnoreCase(externalProcessor) ){ %>
                    <div class="search-input-container width80">
                        <input  type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %>
                                maxlength="50" value="<%=stiValue%>"
                                name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                                id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                                class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'>
                        <button id="search-button_<%=serviceOptionIndex %>_<%=serviceParameter.getParameterName()%>" name="search" type="button"
                                onclick="openExternalPopup('<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>');"
                                class="search-icon-button"><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
                    </div>
                <% } else if(valueInputControl==11 && "CUGLIst".equalsIgnoreCase(externalProcessor) ){ %>
                    <div class="search-input-container width80">
                        <input  type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %>
                                maxlength="50" value="<%=stiValue%>"
                                name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                                class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'
                                id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"/>
                        <button id="search-button_<%=serviceOptionIndex %>_<%=serviceParameter.getParameterName()%>" name="search" type="button"
                                onClick="openCUGLISTPopup('<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>');"
                                class="search-icon-button"><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
                    </div>
                <% } else if(valueInputControl==11 && "PackageList".equalsIgnoreCase(externalProcessor) ){
                    String[] optionElementName = serviceOptionElementName.split("_");
                    String result = optionElementName[1];
                %>
                    <div class="search-input-container width80">
                        <input  type="<%=validation.contains("mask")?"password":"text" %>" <%=displayType==3?"readonly":"" %>
                                value="<%=stiValue%>"
                                name="parameterValue_<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                                id="outputDataId<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>"
                                class='<%=validation.replaceAll(","," ") +" "+regexClass %> form-control'/>
                        <% if(StringUtils.isEmpty(stiValue)) { %>
                            <button id="search-button_<%=serviceOptionIndex %>_<%=serviceParameter.getParameterName()%>" name="search" type="button"
                                    onClick="showChannels('<%=packageName%>','<%=serviceOptionElementName+"_"+serviceParameter.getParameterName()%>','<%=result%>');"
                                    class="search-icon-button"><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
                        <% } %>
                         <% if(StringUtils.isNotEmpty(serviceParameter.getDefaultValue()) && "PackageList".equalsIgnoreCase(externalProcessor)){ %>
                            <button type="button" class="search-icon-button" onclick="viewDetailsChannelList('<%=packageName%>');"><i class="fa-solid fa-list-ul gray-icon"></i></button>
                         <% } %>
                    </div>
                <% } %>


            </div>
        <% } %>
    </div>
</div>
<style>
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