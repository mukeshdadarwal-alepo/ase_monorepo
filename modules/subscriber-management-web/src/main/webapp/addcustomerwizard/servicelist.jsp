<html>

<%@include file="../init.jsp"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.liferay.portal.kernel.json.*"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>



<%! Log logger=LogFactoryUtil.getLog("com.alepo.serviceslist_jsp"); %>

<%!

    public String getServiceOptionCurrency(String serviceOptionIndex )  throws Exception
    {
        ServiceOptions serviceOptionObj = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.parseLong(serviceOptionIndex));
        return	serviceOptionObj.getCurrency();

    }

    public String getSelectedAttribute(boolean check, boolean isServiceOptionSame)
    {
        if(!check) {
            return "";
        }else if(check && isServiceOptionSame) {
            return "checked='checked' ";
        }else if(check) {
            //return "disabled='disabled'";
        }
        return "";
    }


    public String parseTemplate(Map<String,String> valueMap,String serviceOptionIndex,String serviceName,Map<ServicesTransactions,ServiceOptions> compulsoryServiceOptionmap)
    {
        logger.info("    compulsoryServiceOptionmap : "+compulsoryServiceOptionmap);
        //logger.info("valueMap.regex "+valueMap.get("regex"));
        String inputType = "";
        try{
            String paramterName = valueMap.get("parameterName");
            String defaultValue = (valueMap.get("defaultValue") != null) ? valueMap.get("defaultValue") : "" ;
            String servicePatmerterColumn = (valueMap.get("servicePatmerterColumn") != null) ? valueMap.get("servicePatmerterColumn") : "" ;
            boolean serviceParameterPopulationFlag=GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("Misc", "serviceParameterPopulationFlag", ""),false);
            logger.info("value of serviceParameterPopulationFlag : "+serviceParameterPopulationFlag);
            if(compulsoryServiceOptionmap.size()!=0)
            {
                if((serviceParameterPopulationFlag && StringUtils.isEmpty(defaultValue)) && !(StringUtils.isEmpty(servicePatmerterColumn)))
                {
                    for(Map.Entry<ServicesTransactions,ServiceOptions> entry:compulsoryServiceOptionmap.entrySet()){
                        if(serviceName.equals(entry.getValue().getServiceName())){
                            Object val = UIHelper.getValue(entry.getKey(), servicePatmerterColumn);
                            if (val != null)
                                defaultValue = (String) val;
                        }

                    }

                }
            }

            int valueInput = (valueMap.get("valueInputControl") != null) ? Integer.parseInt(valueMap.get("valueInputControl")) : 1;
            String parameterVal = serviceOptionIndex + paramterName;
            int maxLength = Integer.parseInt(valueMap.get("maxLength"));
            String autoGenerateServiceParam = ConfUtil.get("AutoServiceParameter");
            String displayMode = valueMap.get("displayType");
            String validation = valueMap.get("validation").replaceAll(","," ");
            String regex = (valueMap.get("regex")!=null)? valueMap.get("regex") : "";
            //logger.info("externalProcessor ..."+valueMap.get("externalProcessor")+" valueInputControl.." +valueMap.get("valueInputControl"));
            String styleClass = validation;
            String expression = "";

            if(StringUtils.isNotEmpty(regex))
            {
                styleClass = validation+" RegularExpression";
                expression = "expression='"+regex+"'";
            }
            if(valueInput == 1) {
                inputType = "<input size='25' style='display:"+(displayMode.equals("4")?"none":"")+"' id='"+paramterName+"_"+serviceOptionIndex+"' type='"+(validation.contains("mask")?"password":"text")+"' name='parameterValue_"+parameterVal+"' "+(displayMode.equals("3")?"readonly":"") +" value='"+defaultValue+"' maxlength='"+maxLength+"' class='"+styleClass+"' "+expression+" optionval='"+serviceName+"-"+paramterName+"'/>";
            }else if(valueInput == 4) {
                inputType = "<input size='25' style='display:"+(displayMode.equals("4")?"none":"")+"' id='"+paramterName+"_"+serviceOptionIndex+"' type='"+(validation.contains("mask")?"password":"text")+"' name='parameterValue_"+parameterVal+"' "+(displayMode.equals("3")?"readonly":"") +" value='"+defaultValue+"' maxlength='"+maxLength+"' class='"+styleClass+"' "+expression+" optionval='"+serviceName+"-"+paramterName+"'/>";
            }else if(valueInput == 5) {
                inputType = "<input size='25' style='display:"+(displayMode.equals("4")?"none":"")+"' id='"+paramterName+"_"+serviceOptionIndex+"' type='"+(validation.contains("mask")?"password":"text")+"' name='parameterValue_"+parameterVal+"' "+(displayMode.equals("3")?"readonly":"")+" value='"+defaultValue+"' maxlength='"+maxLength+"' class='"+styleClass+"' "+expression+" optionval='"+serviceName+"-"+paramterName+"'/>";
            }else if(valueInput == 6) {
                inputType = "<input size='25' style='display:"+(displayMode.equals("4")?"none":"")+"' id='"+paramterName+"_"+serviceOptionIndex+"' type='"+(validation.contains("mask")?"password":"text")+"' name='parameterValue_"+parameterVal+"' "+(displayMode.equals("3")?"readonly":"")+" value='"+defaultValue+"' maxlength='"+maxLength+"' class='"+styleClass+"' "+expression+" optionval='"+serviceName+"-"+paramterName+"'/>";
            }else if(valueInput == 7) {
                inputType = "<input size='25' style='display:"+(displayMode.equals("4")?"none":"")+"' id='"+paramterName+"_"+serviceOptionIndex+"' type='"+(validation.contains("mask")?"password":"text")+"' name='parameterValue_"+parameterVal+"' "+(displayMode.equals("3")?"readonly":"")+" value='"+defaultValue+"' maxlength='"+maxLength+"' class='"+styleClass+"' "+expression+" optionval='"+serviceName+"-"+paramterName+"'/>";
            }else if(valueInput == 9) {
                inputType = "<input size='25' style='display:"+(displayMode.equals("4")?"none":"")+"' id='"+paramterName+"_"+serviceOptionIndex+"' type='"+(validation.contains("mask")?"password":"text")+"' name='parameterValue_"+parameterVal+"' "+(displayMode.equals("3")?"readonly":"")+" value='"+defaultValue+"' maxlength='"+maxLength+"' class='"+styleClass+"' "+expression+" optionval='"+serviceName+"-"+paramterName+"'/>";
            }else if(valueInput == 10) {
                //String autoGeneratedServiceParam = null;
                String autoGeneratedServiceParam = SubscriberLocalServiceUtil.generateAutoSubscriberId(autoGenerateServiceParam, true);
                inputType = "<input size='25' style='display:"+(displayMode.equals("4")?"none":"")+"' id='"+paramterName+"_"+serviceOptionIndex+"' type='"+(validation.contains("mask")?"password":"text")+"' "+(displayMode.equals("3")?"readonly":"")+" name='parameterValue_"+parameterVal+"' value='"+autoGeneratedServiceParam+"' maxlength='"+maxLength+"' class='"+validation+"' optionval='"+serviceName+"-"+paramterName+"'/>";
            }else if(valueInput == 12) {
                inputType = "<textarea size='25' style='display:"+(displayMode.equals("4")?"none":"")+"' id='"+paramterName+"_"+serviceOptionIndex+"' name='parameterValue_"+parameterVal+"' "+(displayMode.equals("3")?"readonly":"") +" class='"+validation+"' optionval='"+serviceName+"-"+paramterName+"'>"+defaultValue+"</textarea>";
            }else{
                inputType = "<input size='25' style='display:"+(displayMode.equals("4")?"none":"")+"' id='"+paramterName+"_"+serviceOptionIndex+"' type='"+(validation.contains("mask")?"password":"text")+"' name='parameterValue_"+parameterVal+"' value='"+defaultValue+"' "+(displayMode.equals("3")?"readonly":"")+" maxlength='"+maxLength+"' class='"+validation+"' optionval='"+serviceName+"-"+paramterName+"'/>";
            }
        }catch(Exception e){
            logger.error(e.getMessage());
        }
        return inputType;
    }

    public double findWaiverFeeAmount(String jsonArrayString, String feeName) {
        try
        {
            JSONArray jsonArray = JSONFactoryUtil.createJSONArray(jsonArrayString);
            for (int i = 0; i < jsonArray.length(); i++)
            {
                JSONObject fee = jsonArray.getJSONObject(i);
                String currentFeeName = fee.getString("feeName");

                if (feeName.equals(currentFeeName))
                {
                    return fee.getDouble("feeAmount");
                }
            }
        } catch (Exception e)
        {
            e.printStackTrace();
            logger.error(e);
        }
        return 0.0;
    }

%>
<%
    String fromAddSubscriber = ParamUtil.getString(request, "fromAddSubscriber","false");
    PortletURL renderServices = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    renderServices.setParameter("CMD","servicelist");
    renderServices.setParameter("mvcPath", "/addcustomerwizard/addcustomerwizard_list.jsp");
    renderServices.setWindowState(LiferayWindowState.POP_UP);
    Map<String, String> currencyOptionList = ConfUtil.getInstance().getKeyValues("[Supported_Currencies]", "admin.conf");
    DecimalFormat decimalFormat = new DecimalFormat("0.00");
    
    boolean fromChangeProduct = Boolean.parseBoolean(request.getParameter("fromChangeProduct"));

    int showOtherServicesCount=0;
    Map<String, Object> responseMap = new HashMap<String, Object>();
    Map<String, String>[] rowMap = null;
    Set<String> serviceSet = new HashSet<String>();
    int tempCount = 1;

    String productName = request.getParameter("productName");
    String contractIndex = request.getParameter("contractIndex");
    String subscriberId = ParamUtil.getString(request, "subscriberId", null);
    long subscriberIndex = ParamUtil.getLong(request, "subscriberIndex", 0);
    String subscriptionType = ParamUtil.getString(request, "subscriptionType", "");
    Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = constantsMap.get("CurrencySymbol");

    DelegateContext context = new DelegateContext();
    context.setOperationCode("getServiceConfiguration");
    context.setValue("product", productName);
    context.setValue("subscriptionType", subscriptionType);
    context.setValue("subscriberId", subscriberId);
    if(fromChangeProduct)
    {
        context.setValue("filterSimTypeServices", "true");
    }
    if(StringUtils.isNotEmpty(contractIndex))
    {
        context.setValue("contractIndex", contractIndex);
    }
    List<Contract> listPlanContract = null;
    DelegateResponse delegateResponse = DelegateHandler.getInstance().process(context);
    if (delegateResponse.getStatusCode() == 0)
    {
        if (delegateResponse.getKeyparamMap().size() != 0)
        {
            responseMap = delegateResponse.getKeyparamMap();
            if (responseMap.containsKey("rowMap")) {
                rowMap = (Map<String, String>[]) responseMap.get("rowMap");
            }
        }

    }

    String pName = "services_WAR_productcatalogweb";
    long plidServiceVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"services_WAR_productcatalogweb");
    PortletURL externalSystemList = PortletURLFactoryUtil.create(request, pName, plidServiceVal, PortletRequest.RENDER_PHASE);
    externalSystemList.setWindowState(LiferayWindowState.POP_UP);
    externalSystemList.setParameter("mvcPath", "/serviceparameters/externalSystemList.jsp");
    externalSystemList.setParameter("CMD","externalSystemList");

    String pCUGName = "cug_WAR_ratingchargingweb";
    long plidCUGVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"cug_WAR_ratingchargingweb");
    PortletURL cugListURL = PortletURLFactoryUtil.create(request, pCUGName, plidCUGVal, PortletRequest.RENDER_PHASE);
    cugListURL.setWindowState(LiferayWindowState.POP_UP);
    cugListURL.setParameter("mvcPath","/cug/cug_form.jsp");
    cugListURL.setParameter("showAddButton","false");
   
    String pChannelName = "services_WAR_productcatalog";
	long plidchannelsVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pChannelName);
	PortletURL channelListURL = PortletURLFactoryUtil.create(request, pChannelName, plidchannelsVal, PortletRequest.RENDER_PHASE);
	channelListURL.setWindowState(LiferayWindowState.POP_UP);
	channelListURL.setParameter("mvcPath","/serviceparameters/selectchannellist_popup.jsp");
	channelListURL.setParameter("CMD","selectchannellist");

    PortletURL packageListURL = PortletURLFactoryUtil.create(request, pChannelName, plidchannelsVal, PortletRequest.RENDER_PHASE);
    packageListURL.setWindowState(LiferayWindowState.POP_UP);
    packageListURL.setParameter("mvcPath", "/serviceparameters/channelList_popup.jsp");
    packageListURL.setParameter("CMD","channellist");

%>

<style type="text/css">
	@import "<%=ctxPath%>/css/css_wizard/smart_wizard.css";
	@import "<%=ctxPath%>/css/css_wizard/wizard_custom.css";
</style>

<script type="text/javascript">
    function renderURLInv(parameter, serviceOptionIndex, appendCounterId, inventoryTypeIndex)
    {
        <%
            Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/inventory-repository");
            PortletURL inventoryListURL = PortletURLFactoryUtil.create(request, "inventoryrepository_WAR_inventorymanagement", layout1.getPlid(), PortletRequest.RENDER_PHASE);
            inventoryListURL.setWindowState(LiferayWindowState.POP_UP);
            inventoryListURL.setParameter("mvcPath", "/inventoryrepository/inventory_popup.jsp");
            inventoryListURL.setParameter("CMD", "popup");
            inventoryListURL.setParameter("fromAddSubscriber", fromAddSubscriber);
            inventoryListURL.setParameter("subscriberIndex", ""+subscriberIndex);
        %>
        var affName = $("[name=<portlet:namespace/>affiliateIndex] option:selected" ).text();

        var url = '<%=inventoryListURL%>' +
            '&inventoryTypeIndex=' + inventoryTypeIndex +
            '&parameter=' + parameter +
            '&serviceOptionIndex=' + serviceOptionIndex +
            '&counter=' + appendCounterId ;
        if(affName != "") {
            modalPopup('<liferay-ui:message key="INVENTORY"/>', url+"&fromAddUserAffiliateName="+affName, '900', '600');
        } else {
            modalPopup('<liferay-ui:message key="INVENTORY"/>', url, '800', '600');
        }
    }


    $(document).ready(function()
    {
        $(".contentest1").hide();
        $("#service-renderer [name=services]").each(function(){
            if($(this).is(":checked")){
                var serviceIndex = $(this).val();
                $("#service-renderer [name=serviceOptionIndex"+serviceIndex+"]").each(function(){
                    if($(this).is(":checked")){
                        displayTemplate(serviceIndex,$(this).val().substr(0,$(this).val().indexOf("-")));
                    }
                });
            }
        });
        $("#contractIndex").change(function()
        {
            var productName=$("#productName").val();
            var contractIndex=$(this).val();
            if(productName != "")
            {
                $('.productDescription').html(planMap[productName]);
                $.blockUI({ message: "<h2><i class='fa fa-spinner fa-spin'></i> Loading data, Please wait...</h2>" });
                $("#avptreepane").html($("#loadingdivcontent").html());
                //call ajax to populate services...
                if(previousrequest!=null)
                    previousrequest.abort();
                var previousrequest = $.get('<%=renderServices%>&contractIndex='+encodeURIComponent(contractIndex)+'&productName='+encodeURIComponent(productName)+'&subscriptionType='+encodeURIComponent("<%=subscriptionType%>")+'',function(data){
                    console.log(data);
                    $("#ServiceViewer").html(data);
                    $.unblockUI();


                });
            }
            else
            {
                $("#ServiceViewer").html("");

            }
        });
    });


    function displayTemplate(serviceIndex,serviceOptionIndex)
    {
        if(!$('input[type="checkbox"][name="services"][value='+serviceIndex+']').prop('checked'))
        {
            $("#service-renderer .serviceOptionIndex"+serviceIndex+"").prop('checked',false);
            $("#service-renderer .serviceOptionIndex"+serviceIndex+"").prop('readonly', true);
            $("#service-renderer .template"+serviceIndex+"").css("display","none");
            //$("#service-renderer #table"+serviceOptionIndex+"").css("display","block");
            return;
        }

        $("#service-renderer .template"+serviceIndex+"").css("display","none");
        $("#service-renderer .template"+serviceIndex+" .emailtextbox").each(function(){
            $(this).removeClass("email");
        });

        $("#service-renderer .template"+serviceIndex+" .required").each(function(){
            $(this).removeClass("required");
            $(this).addClass("mandatory");
        });

        $("#service-renderer #table"+serviceOptionIndex+"").css("display","block");

        $("#service-renderer #table"+serviceOptionIndex+" .emailtextbox").each(function(){
            $(this).addClass("email");
        });
        $("#service-renderer #table"+serviceOptionIndex+" .mandatory").each(function(){
            $(this).removeClass("mandatory");
            $(this).addClass("required");
        });
    }


    function EnabledServiceOption(serviceIndex)
    {
        if($('input[type=checkbox][value='+serviceIndex+']').prop('checked'))
        {
            $("#service-renderer .serviceOptionIndex"+serviceIndex+"").prop('readonly',false);
            $("#service-renderer .serviceOptionIndex"+serviceIndex+"").prop('checked',true);
            $("#service-renderer [name=serviceOptionIndex"+serviceIndex+"]").each(function()
            {
                if($(this).is(":checked")){
                    displayTemplate(serviceIndex,$(this).val().substr(0,$(this).val().indexOf("-")));
                }
            });
        }
        else
        {
            $("#service-renderer .serviceOptionIndex"+serviceIndex+"").prop('checked',false);
            $("#service-renderer .serviceOptionIndex"+serviceIndex+"").prop('readonly', true);
            $("#service-renderer .template"+serviceIndex+"").css("display","none");
        }
    }


    function openExternalPopup(eleID)
    {
        var externalProcessor=$('#externalProcessor').val();
        if(externalProcessor != '')
        {
            var url='<%=externalSystemList.toString()%>&operation='+externalProcessor+'&eleID=outputDataId'+eleID;
            var popupWindowTitle='External System List';
            modalPopup(popupWindowTitle,url);
        }
    }


    function openCUGLISTPopup(eleID)
    {
        var url='<%=cugListURL.toString()%>&eleID=outputDataId'+eleID;
        var popupWindowTitle='CUG List';
        modalPopup(popupWindowTitle,url);
    }

    function openPackageLISTPopup(packageName, eleID, serviceOptionIndex) {
        var channelNames = jQuery('#outputDataId' + eleID).val() || "";
        var encodedPackageName = encodeURIComponent(packageName);
        var encodedChannelNames = encodeURIComponent(channelNames);
        var encodedCounter = encodeURIComponent(eleID);
        var encodedServiceOptionIndex = encodeURIComponent(serviceOptionIndex);
        
        // Store the current channel value as a data attribute on the element
        jQuery('#outputDataId' + eleID).attr('data-previous-selection', channelNames);
        
        var url = '<%=channelListURL.toString()%>' + 
                  '&packageName=' + encodedPackageName + 
                  '&counter=' + encodedCounter + 
                  '&previousChannel=' + encodedChannelNames + 
                  '&serviceOptionIndex=' + encodedServiceOptionIndex;
                  
        console.log("Opening package selector with previously selected: " + channelNames);
        modalPopup('Package List', url, '790', '600');
    }

    function viewDetailsChannelListPopUp(packageName)
    {
        var url='<%=packageListURL.toString()%>&packageName='+packageName;
        var popupWindowTitle='Item List';
        modalPopup(popupWindowTitle,url,'790','600');
    }

    function setService(serviceIndex)
    {
        $("#service-renderer [name=services]").each(function(){
            if($(this).val()==serviceIndex)
            {
                $("#service-renderer #services"+serviceIndex+"").prop('checked',true);
                $("#service-renderer .serviceOptionIndex"+serviceIndex+"").prop('readonly',false);
            }
        });
    }


    function callInventoryRepository()
    {
        $("[name=<portlet:namespace/>affiliateIndex]").change(function(){
            var affliateIndex = $(this).val();
            var affiliateName = $(this).text();
        });
    }

</script>
<div id="service-renderer" class="portal-add-content alpservicetablewrapper">
    <liferay-ui:panel-container id="panel-manage-container">
        <% 	if (delegateResponse.getStatusCode() == 0 && rowMap.length > 0) { %>
        <table width='100%' class='taglib-search-iterator'>
            <tr class='header'>
                <th width="5%"></th>
                <th width="50%"><liferay-ui:message key="SERVICES"/></th>
                <th width="15%"><liferay-ui:message key="PERIOD_FEES"/></th>
                <th width="15%"><liferay-ui:message key="SETUP_FEES"/></th>
                <th width="15%"><liferay-ui:message key="DEPOSIT_FEES"/></th>
            </tr>
            <%	//logger.info("###################### delegateResponse.getStatusCode :"+delegateResponse.getStatusCode());
                StringBuilder parameterBuilder = new StringBuilder();
                Map<String, String> serviceMap = new HashMap<>();
                for (int index = 0; index < rowMap.length; index++)
                {
                    Map<String, String> objMap = rowMap[index];
                    //logger.info("1 objMap===================================================="+objMap.toString());
                    if (!serviceSet.contains(objMap.get("serviceName")))
                    {
                        String serviceName = objMap.get("serviceName");
                        String serviceDisplayName = objMap.get("serviceDisplayName");
                        String serviceIndex = objMap.get("serviceIndex");
                        String serviceName_AlreadyPurchased_ = "";
                        String alreadyPurchasedDepositWaiver= "";
                        String alreadyPurchasedSetupWaiver= "";
                        serviceSet.add(serviceName);
                        int purchaseOption = Integer.parseInt(objMap.get("purchaseOption"));
                        //logger.info("2 purchaseOption===================================================="+purchaseOption);
                        String userServiceOption = objMap.get("serviceOptionIndex");
                        boolean check = false;
                        boolean isServicePurchased = false;

                        if (purchaseOption == 0 || purchaseOption == 3)
                        {
                            //logger.info("3 ############################################## In IF loop ");
            %>
            <tr class="header">
            <tr class="header">
                <td width="5%">
                    <input id='<%=serviceName%>' type='hidden' />
                </td>
                <td width="50%"><%=serviceDisplayName%>- Service bundled with Plan
                </td>
                <td width="15%">
                    <input type='checkbox' checked='checked' style='display: none' name='services'
                           value="<%=serviceIndex%>" id="services<%=serviceIndex%>" optionval='<%=serviceName %>>'/>
                </td>
                <td width="15%"></td>
                <td width="15%" style="text-align: right;"><%=GetterUtil.get(objMap.get("serviceToken"), "") %> </td>
            </tr>
            <%  boolean aServiceOptionIsAlreadySelected = false;
                for (int paramIndex = 0; paramIndex < rowMap.length; paramIndex++)
                {

                    Map<String, String> paramMap = rowMap[paramIndex];

                    boolean isServiceOptionAlreadyPurchased = false;
                    if(paramMap.containsKey("serviceAlreadyPurchased") && Boolean.valueOf(paramMap.get("serviceAlreadyPurchased")))
                    {
                        isServiceOptionAlreadyPurchased = true;
                        aServiceOptionIsAlreadySelected = true;
                        //
                        isServicePurchased = true;
                        serviceName_AlreadyPurchased_ = serviceName + "_" + "AlreadyPurchased_";
                        if(paramMap.containsKey(serviceName_AlreadyPurchased_+"DepositWaiver"))
                            alreadyPurchasedDepositWaiver = paramMap.get(serviceName_AlreadyPurchased_+"DepositWaiver");
                        if(paramMap.containsKey(serviceName_AlreadyPurchased_+"SetupWaiver"))
                            alreadyPurchasedSetupWaiver = paramMap.get(serviceName_AlreadyPurchased_+"SetupWaiver");
                        check = true;
                    }

                    int paramMapPurchaseOption = Integer.parseInt(paramMap.get("purchaseOption"));
                    if (paramMap.containsValue(serviceName))
                    {
                        String serviceOptionIndex = paramMap.get("serviceOptionIndex");
                        double setupFee = 0d;
                        int setupFeeInstalmentPeriod = 1;
                        double setupFeeInEachInstalmet =0d;
                        if(paramMap.get("setUpFees") != null && paramMap.get("setupFeeInstalmentPeriod") != null)
                        {
                            setupFeeInstalmentPeriod = GetterUtil.getInteger(paramMap.get("setupFeeInstalmentPeriod"));
                        }

                        float serviceOptionDepositParent = GetterUtil.getFloat(paramMap.get("serviceOptionDeposit"), 0f);
            %>
            <tr>
                <td width="5%">
                    <%
                        //logger.info("6 serviceOptionName: "+paramMap.get("serviceOptionName"));
                        //logger.info("7 bChangeProduct: "+bChangeProduct);
                        //logger.info("8 (paramIndex==(rowMap.length-1)): "+(paramIndex==(rowMap.length-1)));
                        //logger.info("9 aServiceOptionIsAlreadySelected: "+aServiceOptionIsAlreadySelected);
                        //logger.info("10 ====================================================aServiceOptionIsAlreadySelected: "+aServiceOptionIsAlreadySelected);
                        if(fromChangeProduct && (paramIndex==(rowMap.length-1)) && !aServiceOptionIsAlreadySelected)
                        {
                            //logger.info("11  making it explicitly selected as service is compulsary and no serviceOption was purchased");
                            check = true;
                            isServiceOptionAlreadyPurchased = true;

                        }	%>
                    <%	if (paramMapPurchaseOption == 0) { %>
                    <input type="radio"  checked="checked"  name="serviceOptionIndex<%=serviceIndex%>"
                           onclick="javascript:displayTemplate('<%=serviceIndex%>','<%=serviceOptionIndex%>');setService('<%=serviceIndex%>');"
                           value="<%=serviceOptionIndex%>-<%=serviceIndex%>" optionval='<%=serviceName+"-"+paramMap.get("serviceOptionName") %>'/>
                    <%	} else { %>
                    <input type="radio"  <%=fromChangeProduct?getSelectedAttribute(check,isServiceOptionAlreadyPurchased):""  %>
                           name="serviceOptionIndex<%=serviceIndex%>"
                           onclick="javascript:displayTemplate('<%=serviceIndex%>','<%=serviceOptionIndex%>');setService('<%=serviceIndex%>');"
                           value="<%=serviceOptionIndex%>-<%=serviceIndex%>" optionval='<%=serviceName+"-"+paramMap.get("serviceOptionName") %>'/>
                    &nbsp;&nbsp;&nbsp;&nbsp;
                    <%	}	%>
                </td>
                <td width='50%'><div><%=paramMap.get("serviceOptionDisplayName")%> </div><div><%=paramMap.get("optionDescription")%></div>
                </td>
                <td width='15%'>
                </td>
                <td width='15%'>
                </td>
                <td width='15%'>
                </td>
            </tr>
            <% 	if(paramMap.get("serviceParameters") != null)
            {
                if(paramMap.containsKey("alreadyPurchasedParameters")) {	%>
            <tr>
                <td></td>
                <td colspan="3">
                    <table style="border-width:1px;border-style:solid" width="70%">
                        <%	String alreadyPurchasedParameters =  (String)paramMap.get("alreadyPurchasedParameters");
                            String []array = alreadyPurchasedParameters.split(";");
                            boolean isContainsAlacarteTag=false;
                            if(objMap.get("isContainsAlacarteTag")!=null){
                                isContainsAlacarteTag = Boolean.valueOf(objMap.get("isContainsAlacarteTag"));
                            }
                            String serviceParameters = paramMap.get("serviceParameters");
                            String[] parameters = serviceParameters.split("@@");
                            int ppIndex = 0;
                            Map<String, String> serviceParametersMap = new HashMap<String, String>();
                            if(!serviceParameters.contains("@@") && parameters.length != 1){
                                ppIndex=1;
                            }
                            for (; ppIndex < parameters.length; ppIndex++)
                            {
                        %>	<%
                            Map<ServicesTransactions,ServiceOptions> compulsoryServiceOptionmap=(Map)session.getAttribute("compulsoryServiceOptionmap");
                            String[] keyValueParam = parameters[ppIndex].split(";");
                            Map<String, String> keyValueMap = new HashMap<String, String>();
                            for (int keyParamIndex = 0; keyParamIndex < keyValueParam.length; keyParamIndex++)
                            {
                                String[] keyValue = keyValueParam[keyParamIndex].split("=");
                                if (keyValue.length == 2)
                                    keyValueMap.put(keyValue[0],keyValue[1]);
                                else
                                    keyValueMap.put(keyValue[0],"");
                            }
                            if(keyValueMap.size()<=1){
                                continue;
                            }
                            if(keyValueMap.get("externalProcessor") != null && keyValueMap.get("externalProcessor").equalsIgnoreCase("PackageList")
                                    && keyValueMap.get("valueInputControl") != null && keyValueMap.get("valueInputControl").equals("11")){

                                if(keyValueMap.get("parameterName") != null && keyValueMap.get("packageName") != null){
                                    serviceParametersMap.put(keyValueMap.get("parameterName"), keyValueMap.get("packageName"));
                                }
                            }
                        }
                        for(String str: array)
                        {
                            String temp[] = str.split("=");
                            if(temp[0]!=null && temp[0].endsWith("_identifier"))
                            {
                                continue;
                            }
                    %>
                        <tr>
                            <td><%=temp[0] %></td>
                            <td><%=temp[1] %>
                                <%if(!isContainsAlacarteTag && serviceParametersMap.containsKey(temp[0]) && StringUtils.isNotBlank(serviceParametersMap.get(temp[0]))){ %>
									<button type="button" class="search-icon-button" onclick="viewDetailsChannelListPopUp('<%=serviceParametersMap.get(temp[0])%>');">
		                                <i class="fa-solid fa-list-ul gray-icon"></i>
		                            </button>
                                <%}%>
                            </td>
                        </tr>
                        <%	}  %>
                    </table>
                </td>
            </tr>
            <%	}	%>
            <tr <%=(fromChangeProduct && paramMap.containsKey("alreadyPurchasedParameters"))? "style='display:none'" : "" %>>
                <td></td>
                <td>
                    <table width='100%' colspan='3' style="display: none;" class="template<%=serviceIndex%>" id="table<%=serviceOptionIndex%>">
                        <tr style="display:none">
                            <td width="40%">
                                <label>Select Subscription</label>
                            </td>
                            <td width="10%">
                                :
                            </td>
                            <td width="50%">
                                <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="serviceIdentifier">
                                <select id="serviceIdentifier" name="parameterValue_<%=serviceOptionIndex%>serviceIdentifier">
                                    <option value="">New Subscription</option>
                                </select>
                            </td>
                            <td>
                                &nbsp;
                            </td>
                        </tr>
                        <%	//logger.info("13 bundledInventory: "+paramMap.get("bundledInventory"));
                            String bundleInventory = null;
                            if(paramMap.get("bundledInventory") != null)
                                bundleInventory=paramMap.get("bundledInventory");
                            String serviceParameters = paramMap.get("serviceParameters");
                            String[] parameters = serviceParameters.split("@@");
                            int counterIndex=0;
                            int pIndex = 0;
                            if(!serviceParameters.contains("@@") && parameters.length != 1){
                                pIndex=1;
                            }

                        %>
                        
                        <%
                            for (; pIndex < parameters.length; pIndex++)
                            {
                                //logger.info("In For loop");
                                Map<ServicesTransactions,ServiceOptions> compulsoryServiceOptionmap=(Map)session.getAttribute("compulsoryServiceOptionmap");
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
                                logger.info("keyValueMap : "+keyValueMap.size()+ " keyValueMap Check"+ keyValueMap.isEmpty());
                                if(keyValueMap.size()<=1){
                                    continue;
                                }
                                String valueInputControl = "";
                                if(keyValueMap.get("valueInputControl") != null)
                                {
                                    valueInputControl = keyValueMap.get("valueInputControl");
                                    //logger.info("14 valueInputControl is===================================================="+valueInputControl);
                                }
                                String externalProcessor = "";
                                if(keyValueMap.get("externalProcessor") != null)
                                {
                                    externalProcessor = keyValueMap.get("externalProcessor");
                                    //logger.info("15 externalProcessor is===================================================="+externalProcessor);
                                }
                                String serviceParatmeterName = keyValueMap.get("parameterName");
                                String defaultValueForParameter = keyValueMap.get("defaultValue"); // Get the parameter name

                                // Append to the StringBuilder
                                parameterBuilder.append(serviceParatmeterName)
                                        .append("=")
                                        .append(defaultValueForParameter)
                                        .append(";");

                                logger.info("16 parameterBuilder is===================================================="+parameterBuilder.toString());

                                //logger.info("16 valueInputControl valueInputControlvalueInputControl valueInputControl===================================================="+valueInputControl);
                                if(externalProcessor != null && externalProcessor.equalsIgnoreCase("inventorylist") && Integer.parseInt(keyValueMap.get("inventoryType")) != 0 && valueInputControl != null && valueInputControl.equals("11"))
                                {
                                    //logger.info("17 coming in inventory type inventoryName is==========================");
                                    counterIndex++;
                                    String appendCounterId = serviceOptionIndex + "_" + counterIndex;
                                    String inventoryName = keyValueMap.get("inventoryItem");
                                    //logger.info("18 inventoryName is=========================="+inventoryName);
                                    String parameter = "";
                                    if(bundleInventory != null)
                                    {
                                        //logger.info("19 bundleInventory is=========================="+bundleInventory);
                                        String[] array=bundleInventory.split("=");
                                        if(inventoryName.equals(array[0]))
                                        {
                                            parameter=array[1];
                                        }
                                    }
                                    String defaultValue=keyValueMap.get("defaultValue");
                                    //logger.info("20 defaultValue compulsory========================="+defaultValue);
                        %>
                        <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                            <td width="40%">
                                <input  type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                <%=keyValueMap.get("parameterName")%>
                            </td>
                            <td width="10%">
                                :
                            </td>
                            <td width="50%">
                                <div class="search-input-container">
                                    <input size="25" maxlength="<%= Integer.parseInt(keyValueMap.get("maxLength"))%>" id='outputDataId<%=appendCounterId%>' type='text'
                                           name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" value="<%=keyValueMap.get("defaultValue")%>" <%=keyValueMap.get("displayType").equals("3")?"readonly":"" %> class="<%=keyValueMap.get("validation")%>" />
                                    <button <%=(!StringUtils.isBlank(defaultValue)?"style='display:none'":"" ) %> id="inventoryid<%=serviceOptionIndex%>" name="search" type="button"
                                                                                                                  onClick="renderURLInv('<%=parameter %>', '<%=serviceOptionIndex %>', '<%=appendCounterId%>', '<%=keyValueMap.get("inventoryType")%>')" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'
                                                                                                                  class="search-icon-button"><i class="fa-solid fa-magnifying-glass"></i></button>
                                </div>
                            </td>
                        </tr>
                        <%	}
                        else if(externalProcessor != null && externalProcessor.equalsIgnoreCase("listAccessprofiletemplate") && valueInputControl !=null && valueInputControl.equals("11"))
                        {
                            counterIndex++;
                            String appendCounterId = serviceOptionIndex + "_" + counterIndex;
                            String inventoryName = keyValueMap.get("inventoryItem");
                        %>
                        <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                            <td width="40%">
                                <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>" <%=keyValueMap.get("displayType").equals("3")?"readonly":"" %>>
                                <%=keyValueMap.get("parameterName")%>
                            </td>
                            <td width="10%">
                                :
                            </td>
                            <td width="50%">
                                <input size="25" maxlength="<%= Integer.parseInt(keyValueMap.get("maxLength"))%>" id='outputDataId<%=appendCounterId%>' readonly='readonly' type='text' name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" value="<%=keyValueMap.get("defaultValue")%>" class="<%=keyValueMap.get("validation")%>" />
                            </td>
                            <td>
                                <input type="hidden" id="externalProcessor" value="<%=externalProcessor%>"/>
                                <input class="search-button" type="button" id="inventoryid<%=serviceOptionIndex%>" onclick="openExternalPopup('<%=appendCounterId %>')" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'/>
                            </td>
                        </tr>
                        <%	}
                        else if(externalProcessor != null && externalProcessor.equalsIgnoreCase("CUGLIst") && valueInputControl != null && valueInputControl.equals("11"))
                        {
                            counterIndex++;
                            String appendCounterId = serviceOptionIndex + "_" + counterIndex;
                        %>
                        <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                            <td width="40%">
                                <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>" <%=keyValueMap.get("displayType").equals("3")?"readonly":"" %>>
                                <%=keyValueMap.get("parameterName")%>
                            </td>
                            <td width="10%">
                                :
                            </td>
                            <td width="50%">
                                <input size="25" maxlength="<%= Integer.parseInt(keyValueMap.get("maxLength"))%>" id='outputDataId<%=appendCounterId%>' readonly='readonly' type='text' name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" value="<%=keyValueMap.get("defaultValue")%>" class="<%=keyValueMap.get("validation")%>" />
                            </td>
                            <td>
                                <input type="hidden" id="externalProcessor" value="<%=externalProcessor%>"/>
                                <input class="search-button" type="button" id="inventoryid<%=serviceOptionIndex%>" onclick="openCUGLISTPopup('<%=appendCounterId %>')" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'/>
                            </td>
                        </tr>
                        <%			}
                        else if(externalProcessor != null && externalProcessor.equalsIgnoreCase("PackageList") && valueInputControl != null && valueInputControl.equals("11"))
                        {
                            counterIndex++;
                            String appendCounterId = serviceOptionIndex + "_" + counterIndex;
                            String packageName = keyValueMap.get("packageName");
                            boolean isContainsAlacarteTag=false;
                            if(objMap.get("isContainsAlacarteTag")!=null){
                                isContainsAlacarteTag = Boolean.valueOf(objMap.get("isContainsAlacarteTag"));
                            }
                        %>
                        <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                            <td width="40%">
                                <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>" <%=keyValueMap.get("displayType").equals("3")?"readonly":"" %>>
                                <%=keyValueMap.get("parameterName")%>
                            </td>
                            <td width="10%">
                                :
                            </td>
                            <td width="50%">
                                <input size="25" id='outputDataId<%=appendCounterId%>' readonly='readonly' type='text' name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" value="<%=keyValueMap.get("defaultValue")%>" class="<%=keyValueMap.get("validation")%>" />
                            </td>
                            <td>
                            <div class="search-input-container">
                                <input type="hidden" id="externalProcessor" value="<%=externalProcessor%>"/>
                                <% if(isContainsAlacarteTag){%>
                                <button type="button" class="search-icon-button" id="inventoryid<%=serviceOptionIndex%>" onclick="openPackageLISTPopup('<%=packageName%>','<%=appendCounterId %>','<%=serviceOptionIndex%>')" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
                                	<i class="fa-solid fa-magnifying-glass gray-icon"></i>
                                </button>
                                <% }
                                else
                                {%>
                                	<button type="button" class="search-icon-button" onclick="viewDetailsChannelListPopUp('<%=packageName%>');">
		                                <i class="fa-solid fa-list-ul gray-icon"></i>
		                        	</button>
                                <%}%>
                             </div>   
                            </td>
                        </tr>
                        <%	}
                        else if(valueInputControl !=null && valueInputControl.equals("3"))
                        {
                            //logger.info("20 valueInputControl  "+valueInputControl );
                            String defaultValue = keyValueMap.get("defaultValue")!=null ? keyValueMap.get("defaultValue"):"" ;
                            //logger.info("21 default parameter value is--" + defaultValue);
                            if(session.getAttribute(keyValueMap.get("parameterName")) != null)
                            {
                                defaultValue = (String)session.getAttribute(keyValueMap.get("parameterName"));
                                //logger.info("22 session parameter value is--" + defaultValue);
                            }
                        %>
                        <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                            <td width="40%">
                                <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                <%=keyValueMap.get("parameterName")%>
                            </td>
                            <td width="10%">
                                :
                            </td>
                            <td width="50%">
                                <input <%=(isServiceOptionAlreadyPurchased?"readonly='readonly'":"" ) %> type="text" maxlength="<%= Integer.parseInt(keyValueMap.get("maxLength"))%>" name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>"  style="width: 150px;" value="<%=defaultValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'/>
                            </td>
                        </tr>
                        <% 	}
                        else if(valueInputControl != null && valueInputControl.equals("0"))
                        {
                            ////logger.info("23 valueInputControl  "+valueInputControl );%>
                        <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                            <td width="40%">
                                <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                <%=keyValueMap.get("parameterName")%>
                            </td>
                            <td width="10%">
                                :
                            </td>
                            <td width="50%">
                                <select id='outputDataId<%=serviceOptionIndex%>' name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>"  style="width: 150px;" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
                                    <option value="">None</option>
                                    <%	Map<String, String> parameterValueList = ConfUtil.getInstance().getKeyValues("["+serviceParatmeterName+"]", "admin.conf");

                                        String defaultValueSP = (keyValueMap.get("defaultValue") != null) ? keyValueMap.get("defaultValue") : "" ;
                                        String servicePatmerterColumn = (keyValueMap.get("servicePatmerterColumn") != null) ? keyValueMap.get("servicePatmerterColumn") : "" ;
                                        boolean serviceParameterPopulationFlag=GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("Misc", "serviceParameterPopulationFlag", ""),false);
                                        if(compulsoryServiceOptionmap.size()!=0)
                                        {
                                            if((serviceParameterPopulationFlag && StringUtils.isEmpty(defaultValueSP)) && !(StringUtils.isEmpty(servicePatmerterColumn)))
                                            {
                                                for(Map.Entry<ServicesTransactions,ServiceOptions> entry:compulsoryServiceOptionmap.entrySet()){
                                                    if(serviceName.equals(entry.getValue().getServiceName())){
                                                        Object val = UIHelper.getValue(entry.getKey(), servicePatmerterColumn);
                                                        if (val != null)
                                                            defaultValueSP = (String) val;
                                                    }
                                                }
                                            }
                                        }
                                        for (Object key : parameterValueList.keySet().toArray())
                                        {
                                    %>
                                    <option value="<%=key.toString()%>" <%=defaultValueSP.equalsIgnoreCase(key.toString())?"selected":""%> ><%=parameterValueList.get((String) key)%></option>
                                    <%	}	%>
                                </select>
                            </td>
                        </tr>
                        <%	}
                        else if(valueInputControl != null && valueInputControl.equals("2"))
                        {
                            //logger.info("24 valueInputControl  "+valueInputControl );%>
                        <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                            <td width="40%">
                                <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                <%=keyValueMap.get("parameterName")%>
                            </td>
                            <td width="10%">
                                :
                            </td>
                            <td width="50%">
                                <select name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" style="width: 200px" id="multipleValue"   multiple="multiple" size="5" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
                                    <%	//values from database
                                        //values from service configuration
                                        Map<String, String> parameterValueList = ConfUtil.getInstance().getKeyValues("["+serviceParatmeterName+"]", "admin.conf");
                                        Set<String> objValues = parameterValueList.keySet();
                                        //logger.info("25 parameterValueList===="+ parameterValueList);
                                        Iterator<String> objIterator = objValues.iterator();
                                        while (objIterator.hasNext())
                                        {
                                            String objEntry = objIterator.next();
                                            List<String> optionIds11 = null;
                                    %>
                                    <option value="<%=objEntry%>"><%=parameterValueList.get(objEntry)%></option>
                                    <%	}	%>
                                </select>
                            </td>
                        </tr>
                        <%	}
                        else
                        {
                            //logger.info("valueInputControl  "+valueInputControl );%>
                        <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                            <td width="40%">
                                <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                <%=keyValueMap.get("parameterName")%>
                            </td>
                            <td width="10%">
                                :
                            </td>
                            <td width="50%">
                                <%= parseTemplate(keyValueMap,serviceOptionIndex,serviceName,compulsoryServiceOptionmap) %>
                            </td>
                        </tr>
                        <%	}
                        }
                            serviceMap.put(serviceName, parameterBuilder.toString());
                        %>
                    </table>
                </td>

                <td style="vertical-align:top;">
                    <table id="periodfeesData" style="border:none;width:100%">
                        <%
                            JSONArray periodFeesArray = JSONFactoryUtil.createJSONArray(paramMap.get("periodFees"));
                            if (periodFeesArray != null && periodFeesArray.length() > 0) {
                                for (int i = 0; i < periodFeesArray.length(); i++) {
                                    JSONObject fee = periodFeesArray.getJSONObject(i);
                                    String feeName = fee.getString("feeName");
                                    double feeAmount = fee.getDouble("feeAmount");
                        %>
                        <tr>
                            <td>
                                <alepo-core:span id='<%="PeriodFee_"+serviceOptionIndex+"_"+feeName%>'><%=feeName%></alepo-core:span>
                                <input type="hidden" class='<%= "PeriodFee_" + serviceOptionIndex%>' id= '<%= "PeriodFee_" + serviceOptionIndex + "_"+feeName %>' value="<%= feeName %>">
                            </td>
                            <td class="textWrap"  style="width:50%;vertical-align: top">
                                <%=currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="PeriodFee_"+serviceOptionIndex+"_"+feeName%>' class='<%="PeriodFees_"+serviceOptionIndex%>'><%=feeAmount%></alepo-core:span>
                                <input type="hidden" class='<%="Actual_PeriodFee_"+serviceOptionIndex %>' id='<%="Actual_PeriodFee_"+serviceOptionIndex+"_"+feeName%>' value="<%=feeAmount%>">
                            </td>
                        </tr>
                        <tr>
                            <% 	if(feeAmount>0) { %>
                            <td></td>
                            <td></td>
                            <%}%>
                        </tr>
                        <%}}%>
                    </table>

                </td>
                <td style="vertical-align:top;">
                    <table id="setupfeesData" style="border:none;width:100%">
                        <%
                            JSONArray setupFeesArray = JSONFactoryUtil.createJSONArray(paramMap.get("setUpFees"));
                            if (setupFeesArray != null && setupFeesArray.length() > 0) {
                                for (int i = 0; i < setupFeesArray.length(); i++) {
                                    JSONObject fee = setupFeesArray.getJSONObject(i);
                                    String feeName = fee.getString("feeName");
                                    double feeAmount = fee.getDouble("feeAmount");

                                    if(setupFeeInstalmentPeriod >1){
                                        if(feeAmount > 0d){
                                            setupFeeInEachInstalmet = feeAmount/setupFeeInstalmentPeriod;
                                        }
                                    }
                        %>
                        <tr>
                            <td>
                                <alepo-core:span id='<%="SetupFee_"+serviceOptionIndex+"_"+feeName%>'><%=feeName%></alepo-core:span>
                                <input type="hidden" class='<%= "SetupFee_"+serviceOptionIndex%>' id= '<%= "SetupFee_"+serviceOptionIndex+"_"+feeName%>' value="<%= feeName %>">
                            </td>
                            <td class="textWrap" style="width:50%;vertical-align: top">
                                <%=currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="SetupFee_"+serviceOptionIndex+"_"+feeName%>'class='<%="SetupFees_"+serviceOptionIndex%>'><%=feeAmount%></alepo-core:span>
                                <input type="hidden" class='<%="Actual_SetupFee_"+serviceOptionIndex%>' id='<%="Actual_SetupFee_"+serviceOptionIndex+"_"+feeName%>' value="<%=feeAmount%>">
                            </td>
                        </tr>

                        <%	if(setupFeeInEachInstalmet != 0) { %>
                        <br>
                        <font color="#545454">*<%=setupFeeInstalmentPeriod%> installments of <%= currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><%=decimalFormat.format(setupFeeInEachInstalmet)%> each will be charged</font>
                        <% 	}	%>
                        <tr>
                         <td colspan="2">
                            <% 	if(isShowable("SetupFeeWaiverAmount") && feeAmount > 0) { %>


                            <% 	if(isServicePurchased) {
                                if(StringUtils.isNotEmpty(alreadyPurchasedSetupWaiver) &&  alreadyPurchasedSetupWaiver!=null) {
                            %>
                            <td valign="top">
                                <label><%=currencySymbol %><%= findWaiverFeeAmount(alreadyPurchasedSetupWaiver,feeName)%>&nbsp;<liferay-ui:message key="WAIVER_IS_ALREADY_OFFERED"/></label>
                            </td>
                            <%		}
                            } else { %>
                                <input placeholder="<liferay-ui:message key="WAIVER_AMOUNT"/>" id="<%=paramMap.get("serviceOptionName")%>_SetupFeeWaiverAmount_<%=feeName%>"
                                       name="<%=serviceName%>_SetupFeeWaiverAmount_<%=feeName%>" class="width105 form-control SetupFeeWaiverAmount number" size="12px" oninput="validateDecimalInput(event)"
                                        <% if (getReadonly("SetupFeeWaiverAmount") != "") { %>
                                       readonly="readonly"
                                        <% } %>/>
                                <input type="hidden" class="actualSetupAmount" value="<%=feeAmount%>">
                                <input type="hidden" name="setupFeeWaiverAmount" value="<%=feeAmount%>">
                            <%		}%>
							</td>
                           <% }%>
                        </tr>
                        <%}}%>
                    </table>
                </td>
                <td style="vertical-align:top;">
                    <table id="depositfeesData" style="border:none;width:100%">
                        <%
                            JSONArray depositFeesArray = JSONFactoryUtil.createJSONArray(paramMap.get("depositFees"));
                            if (depositFeesArray != null && depositFeesArray.length() > 0) {
                                for (int i = 0; i < depositFeesArray.length(); i++) {
                                    JSONObject fee = depositFeesArray.getJSONObject(i);
                                    String feeName = fee.getString("feeName");
                                    double feeAmount = fee.getDouble("feeAmount");
                        %>
                        <tr>
                            <td>
                                <alepo-core:span id='<%="DepositFee_"+serviceOptionIndex+feeName%>'><%=feeName%></alepo-core:span>
                                <input type="hidden" class='<%= "DepositFee_"+serviceOptionIndex%>' id= '<%= "DepositFee_"+serviceOptionIndex+"_"+feeName%>' value="<%= feeName %>">

                            </td>
                            <td class="textWrap" style="width:50%;vertical-align: top">
                                <%=currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="DepositFee_"+serviceOptionIndex+"_"+feeName%>' class='<%="DepositFees_"+serviceOptionIndex%>'><%=feeAmount%></alepo-core:span>
                                <input type="hidden" class='<%="Actual_DepositFee_"+serviceOptionIndex%>' id='<%="Actual_DepositFee_"+serviceOptionIndex+"_"+feeName%>' value="<%=feeAmount%>">
                                <input type="hidden" name="deposit" value="<%=feeAmount%>">
                            </td>
                        </tr>
                        <tr>
                         <td colspan="2">
                            <% 	if(isShowable("DepositWaiverAmount") && feeAmount > 0) { %>
                            <% 	if(isServicePurchased) {
                                if(StringUtils.isNotEmpty(alreadyPurchasedDepositWaiver) && alreadyPurchasedDepositWaiver!=null) {
                            %>
                            <td valign="top">
                                <label><%=currencySymbol %><%= findWaiverFeeAmount(alreadyPurchasedDepositWaiver,feeName)%>&nbsp;<liferay-ui:message key="WAIVER_IS_ALREADY_OFFERED"/></label>
                            </td>
                            <%		}
                            } else { %>
                                <input placeholder="<liferay-ui:message key="WAIVER_AMOUNT"/>" id="<%=serviceName%>_DepositWaiverAmount_<%=feeName%>"
                                       name="<%=serviceName%>_DepositWaiverAmount_<%=feeName%>" class="width105 form-control waiverDepositAmount number" size="12px" oninput="validateDecimalInput(event)"
                                        <% if (getReadonly("DepositWaiverAmount") != "") { %>
                                       readonly="readonly"
                                        <% } %>/>
                                <input type="hidden" class="actualDepositAmount" value="<%=feeAmount%>">
                                <input type="hidden" name="depositWaiverAmount" value="<%=feeAmount%>">
                            <%		}%>
                            </td>
                           <% } %>
                        </tr>
                        <%}}%>
                    </table>
                </td>
            </tr>
            <%		}


           %> <input type="hidden" name="<%=serviceName%>_serviceOptionIndex" value="<%=serviceOptionIndex%>"> <%
            }

            }
            }
            else
            {
            %>
            <%	if(showOtherServicesCount == 0) { %>
        </table>
        <table width='100%'  class='taglib-search-iterator' >
            <tr id="advancedSearchOptionsLink" class="header">
                <td colspan="4">
                    <a href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', 'none');jQuery('#advancedSearchOptions').css('display', '');jQuery('.contentest1').show(); return false;"><liferay-ui:message key="SHOW_OTHER_SERVICES" /></a>
                </td>
            </tr>
            <tr id="advancedSearchOptions" style="display: none;" class="header">
                <td colspan="4">
                    <a href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', '');jQuery('#advancedSearchOptions').css('display', 'none');jQuery('.contentest1').hide();;return false;"><liferay-ui:message key="HIDE_OTHER_SERVICES" /></a>
                </td>
            </tr>
        </table>
        <%	}
            //logger.info("21#### showOtherServicesCount  : "+showOtherServicesCount + " isServicePurchased "+isServicePurchased);
            showOtherServicesCount++;	%>
        <div class="contentest1">
            <table width='100%'  class='taglib-search-iterator' name="optionalServicesTable" name='<%=serviceName%>'>
                <tr class="header">
                    <td width="5%">
                        <input id='<%=serviceName%>' type='hidden' />
                        <input type='checkbox' name='services' <%=isServicePurchased?"checked=\"checked\" style='':":"" %> value="<%=serviceIndex%>"
                               onclick="javascript:EnabledServiceOption('<%=serviceIndex%>');" optionval="<%=serviceName %>"/>
                    </td>
                    <td width='50%'><%=serviceName%></td>
                    <td width='15%'></td>
                    <td width='15%'></td>
                    <td width='15%' style="text-align: right;"><span ><%=GetterUtil.get(objMap.get("serviceToken"), "") %></span> </td>
                </tr>
                <%	for (int paramIndex = 0; paramIndex < rowMap.length; paramIndex++)
                {
                    Map<String, String> paramMap = rowMap[paramIndex];

                    boolean isServiceOptionAlreadyPurchased = false;

                    if(paramMap.containsKey("serviceAlreadyPurchased") && Boolean.valueOf(paramMap.get("serviceAlreadyPurchased")))
                    {
                        isServicePurchased = true;
                        isServiceOptionAlreadyPurchased = true;
                        serviceName_AlreadyPurchased_ = serviceName + "_" + "AlreadyPurchased_";
                        if(paramMap.containsKey(serviceName_AlreadyPurchased_+"DepositWaiver"))
                            alreadyPurchasedDepositWaiver = paramMap.get(serviceName_AlreadyPurchased_+"DepositWaiver");
                        if(paramMap.containsKey(serviceName_AlreadyPurchased_+"SetupWaiver"))
                            alreadyPurchasedSetupWaiver = paramMap.get(serviceName_AlreadyPurchased_+"SetupWaiver");
                        check = true;
                    }

                    if (paramMap.containsValue(serviceName))
                    {
                        String serviceOptionIndex = paramMap.get("serviceOptionIndex");
                        double setupFee = 0d;
                        int setupFeeInstalmentPeriod = 1;
                        double setupFeeInEachInstalmet =0d;
                        if(paramMap.get("setUpFees") != null && paramMap.get("setupFeeInstalmentPeriod") != null)
                        {
                            setupFeeInstalmentPeriod = GetterUtil.getInteger(paramMap.get("setupFeeInstalmentPeriod"));
                        }

                        float serviceOptionDeposit = GetterUtil.getFloat(paramMap.get("serviceOptionDeposit"), 0f);
                %>
                <tr >
                    <td width="5%">
                        <input type='radio' name="serviceOptionIndex<%=serviceIndex%>" <%= fromChangeProduct ? getSelectedAttribute(check,isServiceOptionAlreadyPurchased):"" %>
                               value="<%=serviceOptionIndex%>-<%=serviceIndex%>"
                               onclick="javascript:displayTemplate('<%=serviceIndex%>','<%=serviceOptionIndex%>');setService('<%=serviceIndex%>');"
                               class="serviceOptionIndex<%=serviceIndex%>" id="ser" readonly="readonly" optionval='<%=serviceName+"-"+paramMap.get("serviceOptionName") %>'/>
                        &nbsp;&nbsp;&nbsp;&nbsp;
                        </script>
                    </td>
                    <td width='50%'><div><%=paramMap.get("serviceOptionName")%></div>
                        <div><%=paramMap.get("optionDescription")%></div></td>
                    <td width='15%'>
                    </td>
                    <td width='15%'>
                    </td>
                    <td width='15%'>
                    </td>
                </tr>
                <%	if(paramMap.get("serviceParameters") != null)
                {
                    if(paramMap.containsKey("alreadyPurchasedParameters"))
                    {
                %>
                <tr >
                    <td></td>
                    <td colspan="3">
                        <table style="border-width:1px;border-style:solid" width="70%">
                            <%	String alreadyPurchasedParameters = (String)paramMap.get("alreadyPurchasedParameters");
                                String []array = alreadyPurchasedParameters.split(";");
                                boolean isContainsAlacarteTag=false;
                                if(objMap.get("isContainsAlacarteTag")!=null){
                                    isContainsAlacarteTag = Boolean.valueOf(objMap.get("isContainsAlacarteTag"));
                                }
                                String serviceParameters = paramMap.get("serviceParameters");
                                String[] parameters = serviceParameters.split("@@");
                                int ppIndex = 0;
                                Map<String, String> serviceParametersMap = new HashMap<String, String>();
                                if(!serviceParameters.contains("@@") && parameters.length != 1){
                                    ppIndex=1;
                                }
                                for (; ppIndex < parameters.length; ppIndex++)
                                {

                                    Map<ServicesTransactions,ServiceOptions> compulsoryServiceOptionmap=(Map)session.getAttribute("compulsoryServiceOptionmap");
                                    String[] keyValueParam = parameters[ppIndex].split(";");
                                    Map<String, String> keyValueMap = new HashMap<String, String>();
                                    for (int keyParamIndex = 0; keyParamIndex < keyValueParam.length; keyParamIndex++)
                                    {

                                        String[] keyValue = keyValueParam[keyParamIndex].split("=");
                                        if (keyValue.length == 2)
                                            keyValueMap.put(keyValue[0],keyValue[1]);
                                        else
                                            keyValueMap.put(keyValue[0],"");
                                    }
                                    if(keyValueMap.size()<=1){
                                        continue;
                                    }
                                    if(keyValueMap.get("externalProcessor") != null && keyValueMap.get("externalProcessor").equalsIgnoreCase("PackageList")
                                            && keyValueMap.get("valueInputControl") != null && keyValueMap.get("valueInputControl").equals("11")){

                                        if(keyValueMap.get("parameterName") != null && keyValueMap.get("packageName") != null){
                                            serviceParametersMap.put(keyValueMap.get("parameterName"), keyValueMap.get("packageName"));
                                        }
                                    }
                                }
                                for(String str: array)
                                {
                                    String temp[] = str.split("=");
                                    if(temp[0]!=null && temp[0].endsWith("_identifier"))
                                    {
                                        continue;
                                    }
                            %>
                            <tr>
                                <td><%=temp[0] %></td>
                                <td><%=temp[1] %>
                                    <%if(!isContainsAlacarteTag && serviceParametersMap.containsKey(temp[0]) && StringUtils.isNotBlank(serviceParametersMap.get(temp[0]))){ %>
                                   		<button type="button" class="search-icon-button" onclick="viewDetailsChannelListPopUp('<%=serviceParametersMap.get(temp[0])%>');">
		                                	<i class="fa-solid fa-list-ul gray-icon"></i>
		                            	</button>
                                    <%}%>
                                </td>
                            </tr>
                            <% 	} %>
                        </table>
                    </td>
                </tr>
                <% 	} %>
                <tr <%=(fromChangeProduct && paramMap.containsKey("alreadyPurchasedParameters"))? "style='display:none'" : "" %>>
                    <td></td>
                    <td>
                        <table width='100%' style="display: none;" colspan='3' class="template<%=serviceIndex%>" id="table<%=serviceOptionIndex%>">
                            <tr>
                                <td width="40%">
                                    <label>Select Subscription</label>
                                </td>
                                <td width="10%">
                                    :
                                </td>
                                <td width="50%">
                                    <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="serviceIdentifier">
                                    <select id="serviceIdentifier" name="parameterValue_<%=serviceOptionIndex%>serviceIdentifier">
                                        <option value="">New Subscription</option>
                                    </select>
                                </td>
                                <td>
                                    &nbsp;
                                </td>
                            </tr>
                            <%	String bundleInventory=null;
                                if(paramMap.get("bundledInventory") != null)
                                    bundleInventory=paramMap.get("bundledInventory");
                                String serviceParameters = paramMap.get("serviceParameters");
                                //logger.info("serviceParameters "+serviceParameters);
                                String[] parameters = serviceParameters.split("@@");
                                int counterIndex = 0;
                                int pIndex = 0;
                                if(!serviceParameters.contains("@@") && parameters.length != 1){
                                    pIndex=1;
                                }
                            %>
                            
                            <%
                                Map<ServicesTransactions,ServiceOptions> compulsoryServiceOptionmap=(Map)session.getAttribute("compulsoryServiceOptionmap");
                                for (; pIndex < parameters.length; pIndex++)
                                {
                            %>	<%
                            //logger.info("parameters[pIndex] is========"+parameters[pIndex].toString());
                            String[] keyValueParam = parameters[pIndex].split(";");
                            Map<String, String> keyValueMap = new HashMap<String, String>();
                            for (int keyParamIndex = 0; keyParamIndex < keyValueParam.length; keyParamIndex++)
                            {
                                //logger.info("keyValueParam is========"+keyValueParam[keyParamIndex].toString());
                                String[] keyValue = keyValueParam[keyParamIndex].split("=");
                                if (keyValue.length == 2)
                                    keyValueMap.put(keyValue[0],keyValue[1]);
                                else
                                    keyValueMap.put(keyValue[0], "");
                            }
                            if(keyValueMap.size()<=1){
                                continue;
                            }
                            String valueInputControl = "";
                            if(keyValueMap.get("valueInputControl") != null){
                                valueInputControl = keyValueMap.get("valueInputControl");
                                //logger.info("111 valueInputControl is===================================================="+valueInputControl);
                            }
                            String externalProcessor = "";
                            if(keyValueMap.get("externalProcessor") != null){
                                externalProcessor = keyValueMap.get("externalProcessor");
                                //logger.info("112 externalProcessor is===================================================="+externalProcessor);
                            }
                            String serviceParatmeterName = keyValueMap.get("parameterName");
                            //logger.info("113 validation is===================================================="+keyValueMap.get("validation")+" displayType"+keyValueMap.get("displayType"));
                            if(externalProcessor!=null && externalProcessor.equalsIgnoreCase("inventorylist") && Integer.parseInt(keyValueMap.get("inventoryType"))!=0 && valueInputControl !=null && valueInputControl.equals("11"))
                            {
                                counterIndex++;
                                String appendCounterId=serviceOptionIndex+"_"+counterIndex;
                                String inventoryName=keyValueMap.get("inventoryItem");
                                String defaultValue=keyValueMap.get("defaultValue");
                                //logger.info("114 inventoryName is=========================="+inventoryName);
                                String parameter="";
                                if(bundleInventory!=null)
                                {
                                    //logger.info("115 bundleInventory is=========================="+bundleInventory);
                                    String[] array=bundleInventory.split("=");
                                    if(inventoryName.equals(array[0]))
                                    {
                                        parameter=array[1];
                                    }
                                }
                        %>
                            <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                                <td width="40%">
                                    <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                            <%=keyValueMap.get("parameterName")%>
                                <td width="10%">
                                    :
                                </td>
                                <td width="50%">
                                    <div class="search-input-container">
                                        <input size="25" maxlength="<%= Integer.parseInt(keyValueMap.get("maxLength"))%>" id='outputDataId<%=appendCounterId%>' <%=keyValueMap.get("displayType").equals("3")?"readonly":"" %> type='text' name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" value="<%=keyValueMap.get("defaultValue")%>" class="<%=keyValueMap.get("validation")%>" />
                                        <button <%=(!StringUtils.isBlank(defaultValue)?"style='display:none'":"" ) %> id="inventoryid<%=serviceOptionIndex%>" name="search" type="button"
                                                                                                                      onClick="renderURLInv('<%=parameter %>', '<%=serviceOptionIndex %>', '<%=appendCounterId%>', '<%=keyValueMap.get("inventoryType")%>')" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'
                                                                                                                      class="search-icon-button"><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
                                    </div>
                                </td>
                            </tr>
                            <%		}
                            else if(externalProcessor!=null && externalProcessor.equalsIgnoreCase("listAccessprofiletemplate") && valueInputControl !=null && valueInputControl.equals("11"))
                            {
                                counterIndex++;
                                String appendCounterId=serviceOptionIndex+"_"+counterIndex;
                                String inventoryName=keyValueMap.get("inventoryItem");
                            %>
                            <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                                <td width="40%">
                                    <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                            <%=keyValueMap.get("parameterName")%>
                                <td width="10%">
                                    :
                                </td>
                                <td width="50%">
                                    <input size="25" maxlength="<%= Integer.parseInt(keyValueMap.get("maxLength"))%>" id='outputDataId<%=appendCounterId%>' <%=keyValueMap.get("displayType").equals("3")?"readonly":"" %> type='text' name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" value="<%=keyValueMap.get("defaultValue")%>" class="<%=keyValueMap.get("validation")%>" />
                                </td>
                                <td>
                                    <input type="hidden" id="externalProcessor" value="<%=externalProcessor%>"/>
                                    <input class="search-button" type="button" id="inventoryid<%=serviceOptionIndex%>" onclick="openExternalPopup('<%=appendCounterId %>')" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'/>
                                </td>
                            </tr>
                            <%		}
                            else if(externalProcessor!=null && externalProcessor.equalsIgnoreCase("CUGLIst") && valueInputControl !=null && valueInputControl.equals("11"))
                            {
                                counterIndex++;
                                String appendCounterId = serviceOptionIndex + "_" + counterIndex;
                            %>
                            <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                                <td width="40%">
                                    <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>" <%=keyValueMap.get("displayType").equals("3")?"readonly":"" %>>
                                            <%=keyValueMap.get("parameterName")%>
                                <td width="10%">
                                    :
                                </td>
                                <td width="50%">
                                    <input size="25" id='outputDataId<%=appendCounterId%>' readonly='readonly' type='text' name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" value="<%=keyValueMap.get("defaultValue")%>" class="<%=keyValueMap.get("validation")%>" />
                                </td>
                                <td>
                                    <input type="hidden" id="externalProcessor" value="<%=externalProcessor%>"/>
                                    <input class="search-button" type="button" id="inventoryid<%=serviceOptionIndex%>" onclick="openCUGLISTPopup('<%=appendCounterId %>')" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'/>
                                </td>
                            </tr>
                            <%		}
                            else if(externalProcessor!=null && externalProcessor.equalsIgnoreCase("PackageList") && valueInputControl !=null && valueInputControl.equals("11"))
                            {
                                counterIndex++;
                                String appendCounterId = serviceOptionIndex + "_" + counterIndex;
                                String packageName = keyValueMap.get("packageName");
                                boolean isContainsAlacarteTag=false;
                                if(objMap.get("isContainsAlacarteTag")!=null){
                                    isContainsAlacarteTag = Boolean.valueOf(objMap.get("isContainsAlacarteTag"));
                                }
                            %>
                            <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                                <td width="40%">
                                    <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>" <%=keyValueMap.get("displayType").equals("3")?"readonly":"" %>>
                                            <%=keyValueMap.get("parameterName")%>
                                    <input type="hidden" name="set_13" value="downExternalPackageList">


                                <td width="10%">
                                    :
                                </td>
                                <td width="50%">
                                    <input size="25"  id='outputDataId<%=appendCounterId%>' readonly='readonly' type='text' name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" value="<%=keyValueMap.get("defaultValue")%>" class="<%=keyValueMap.get("validation")%>" />
                                </td>
                                <td>
                                <div class="search-input-container">
                                    <input type="hidden" id="externalProcessor" value="<%=externalProcessor%>"/>
                                    <%	if(isContainsAlacarteTag){ %>
                                    <button type="button" class="search-icon-button" id="inventoryid<%=serviceOptionIndex%>" onclick="openPackageLISTPopup('<%=packageName%>','<%=appendCounterId %>','<%=serviceOptionIndex%>')" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
		                                <i class="fa-solid fa-magnifying-glass gray-icon"></i>
		                            </button>
                                    <%}else { %>
									<button type="button" class="search-icon-button" onclick="viewDetailsChannelListPopUp('<%=packageName%>');">
		                                <i class="fa-solid fa-list-ul gray-icon"></i>
		                       		 </button>
                                    <%} %>
								</div>
                                </td>
                            </tr>
                            <%		}
                            else if(valueInputControl !=null && valueInputControl.equals("3"))
                            {
                                String defaultValue = keyValueMap.get("defaultValue")!=null ? keyValueMap.get("defaultValue"):"" ;
                                if(session.getAttribute(keyValueMap.get("parameterName")) != null)
                                {
                                    defaultValue = (String)session.getAttribute(keyValueMap.get("parameterName"));
                                }
                            %>
                            <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>" >
                                <td width="40%">
                                    <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>"><%=keyValueMap.get("parameterName")%>
                                </td>
                                <td width="10%">:</td>
                                <td width="50%">
                                    <input type="text" maxlength="<%= Integer.parseInt(keyValueMap.get("maxLength"))%>" name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>"  style="width: 150px;" value="<%=defaultValue%>" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'/>
                                </td>
                            </tr>
                            <% 		}
                            else if(valueInputControl !=null && valueInputControl.equals("0"))
                            { %>
                            <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                                <td width="40%">
                                    <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                    <%=keyValueMap.get("parameterName")%>
                                </td>
                                <td width="10%">
                                    :
                                </td>
                                <td width="50%">
                                    <select id='outputDataId<%=serviceOptionIndex%>' name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" style="width: 150px;" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
                                        <% 	if( keyValueMap.get("dropdownValuesOfControl") !=null)
                                        {
                                            String[] paramValues = keyValueMap.get("dropdownValuesOfControl").split(",");
                                            for (String key : paramValues)
                                            {
                                        %>
                                        <option value="<%=key%>"><%=key%></option>
                                        <%		}
                                        } else { %>
                                        <option value="">None</option>
                                        <%	Map<String, String> parameterValueList = ConfUtil.getInstance().getKeyValues("["+serviceParatmeterName+"]", "admin.conf");
                                            for (Object key : parameterValueList.keySet().toArray())
                                            {	%>
                                        <option value="<%=key.toString()%>"><%=parameterValueList.get((String) key)%></option>
                                        <%		}
                                        }	%>
                                    </select>
                                </td>
                            </tr>
                            <%		}
                            else if(valueInputControl !=null && valueInputControl.equals("2"))
                            {	%>
                            <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                                <td width="40%">
                                    <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                    <%=keyValueMap.get("parameterName")%>
                                </td>
                                <td width="10%">
                                    :
                                </td>
                                <td width="50%">
                                    <select name="parameterValue_<%=serviceOptionIndex%><%=keyValueMap.get("parameterName")%>" style="width: 200px" id="multipleValue" multiple="multiple" size="5" optionval='<%=serviceName+"-"+keyValueMap.get("parameterName") %>'>
                                        <%	//values from database
                                            //values from service configuration
                                            Map<String, String> parameterValueList = ConfUtil.getInstance().getKeyValues("["+serviceParatmeterName+"]", "admin.conf");
                                            Set<String> objValues = parameterValueList.keySet();
                                            //logger.info("parameterValueList===="+ parameterValueList);
                                            Iterator<String> objIterator = objValues.iterator();
                                            while (objIterator.hasNext())
                                            {
                                                String objEntry = objIterator.next();
                                                List<String> optionIds11 = null;
                                        %>
                                        <option value="<%=objEntry%>"><%=parameterValueList.get(objEntry)%></option>
                                        <%	}	%>
                                    </select>
                                </td>
                            </tr>
                            <%			}
                            else
                            { %>
                            <tr style="display:<%=keyValueMap.get("displayType").equals("4")?"none":"" %>">
                                <td width="40%">
                                    <input type="hidden" name="parameterName_<%=serviceOptionIndex%>" value="<%= keyValueMap.get("parameterName") %>">
                                    <%=keyValueMap.get("parameterName")%>
                                </td>
                                <td width="10%">
                                    :
                                </td>
                                <td width="50%">
                                    <%= parseTemplate(keyValueMap,serviceOptionIndex,serviceName,compulsoryServiceOptionmap) %>
                                </td>
                            </tr>
                            <%			}
                            }	%>
                        </table>
                    </td>

                    <td style="vertical-align:top;">
                        <table id="periodfeesData" style="border:none;width:100%">
                            <%
                                JSONArray periodFeesArray = JSONFactoryUtil.createJSONArray(paramMap.get("periodFees"));
                                if (periodFeesArray != null && periodFeesArray.length() > 0) {
                                    for (int i = 0; i < periodFeesArray.length(); i++) {
                                        JSONObject fee = periodFeesArray.getJSONObject(i);
                                        String feeName = fee.getString("feeName");
                                        double feeAmount = fee.getDouble("feeAmount");
                            %>
                            <tr>
                                <td>
                                    <alepo-core:span id='<%="PeriodFee_"+serviceOptionIndex+"_"+feeName%>'><%=feeName%></alepo-core:span>
                                    <input type="hidden" class='<%= "PeriodFee_" + serviceOptionIndex%>' id= '<%= "PeriodFee_"+serviceOptionIndex+"_"+feeName%>' value="<%= feeName %>">
                                </td>
                                <td class="textWrap" style="width:50%;vertical-align: top">
                                    <%=currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="PeriodFee_"+serviceOptionIndex+"_"+feeName%>' class='<%="PeriodFee_"+serviceOptionIndex%>'><%=feeAmount%></alepo-core:span>
                                    <input type="hidden" class='<%="Actual_PeriodFee_"+serviceOptionIndex %>' id='<%="Actual_PeriodFee_"+serviceOptionIndex+"_"+feeName%>' value="<%=feeAmount%>">
                                </td>
                            </tr>
                            <tr>
                                <%      if(feeAmount>0) { %>
                                <td></td>
                                <td></td>
                                <%}%>
                            </tr>
                            <%}}%>
                        </table>
                    </td>
                    <td style="vertical-align:top;">
                        <table id="setupfeesData" style="border:none;width:100%">
                            <%
                                JSONArray setupFeesArray = JSONFactoryUtil.createJSONArray(paramMap.get("setUpFees"));
                                if (setupFeesArray != null && setupFeesArray.length() > 0) {
                                    for (int i = 0; i < setupFeesArray.length(); i++) {
                                        JSONObject fee = setupFeesArray.getJSONObject(i);
                                        String feeName = fee.getString("feeName");
                                        double feeAmount = fee.getDouble("feeAmount");

                                        if(setupFeeInstalmentPeriod >1){
                                            if(feeAmount > 0d){
                                                setupFeeInEachInstalmet = feeAmount/setupFeeInstalmentPeriod;
                                            }
                                        }
                            %>
                            <tr>
                                <td>
                                    <alepo-core:span id='<%="SetupFee_"+serviceOptionIndex+feeName%>'><%=feeName%></alepo-core:span>
                                </td>
                                <td class="textWrap" style="width:50%;vertical-align: top">
                                    <%=currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="SetupFee_"+serviceOptionIndex+"_"+feeName%>' class='<%="SetupFee_"+serviceOptionIndex%>'><%=feeAmount%></alepo-core:span>
                                    <input type="hidden" class='<%="Actual_SetupFee_"+serviceOptionIndex%>' id='<%="Actual_SetupFee_"+serviceOptionIndex+"_"+feeName%>' value="<%=feeAmount%>">
                                </td>
                            </tr>
                            <%	if(setupFeeInEachInstalmet != 0) { %>
                            <font color="#545454">*<%=setupFeeInstalmentPeriod%> installments of <%= currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><%=decimalFormat.format(setupFeeInEachInstalmet)%> each will be charged</font>
                            <% 	}	%>
                            <tr>
                             <td colspan="2">
                                <% 	if(isShowable("SetupFeeWaiverAmount") && feeAmount > 0) { %>


                                <% 	if(isServicePurchased) {
                                    if(StringUtils.isNotEmpty(alreadyPurchasedSetupWaiver) &&  alreadyPurchasedSetupWaiver!=null) {
                                %>
                                <td valign="top">
                                    <label><%=currencySymbol %><%= findWaiverFeeAmount(alreadyPurchasedSetupWaiver,feeName)%>&nbsp;<liferay-ui:message key="WAIVER_IS_ALREADY_OFFERED"/></label>
                                </td>
                                <%		}
                                } else { %>
                                    <input placeholder="<liferay-ui:message key="WAIVER_AMOUNT"/>" id="<%=paramMap.get("serviceOptionName")%>_SetupFeeWaiverAmount_<%=feeName%>"
                                           name="<%=serviceName%>_SetupFeeWaiverAmount_<%=feeName%>" class="width105 form-control SetupFeeWaiverAmount number" size="12px" oninput="validateDecimalInput(event)"
                                            <% if (getReadonly("SetupFeeWaiverAmount") != "") { %>
                                           readonly="readonly"
                                            <% } %>/>
                                    <input type="hidden" class="actualSetupAmount" value="<%=feeAmount%>">
                                    <input type="hidden" name="setupFeeWaiverAmount" value="<%=feeAmount%>">
                                <%		} %>
								</td>
                                <%}%>
                            </tr>
                            <%}}%>
                        </table>
                    </td>
                    <td style="vertical-align:top;">
                        <table id="depositfeesData" style="border:none;width:100%">
                            <%
                                JSONArray depositFeesArray = JSONFactoryUtil.createJSONArray(paramMap.get("depositFees"));
                                if (depositFeesArray != null && depositFeesArray.length() > 0) {
                                    for (int i = 0; i < depositFeesArray.length(); i++) {
                                        JSONObject fee = depositFeesArray.getJSONObject(i);
                                        String feeName = fee.getString("feeName");
                                        double feeAmount = fee.getDouble("feeAmount");
                            %>
                            <tr>
                                <td>
                                    <alepo-core:span id='<%="DepositFee_"+serviceOptionIndex+"_"+feeName%>'><%=feeName%></alepo-core:span>
                                </td>
                                <td class="textWrap" style="width:50%;vertical-align: top">
                                    <%=currencyOptionList.get(getServiceOptionCurrency(serviceOptionIndex))%><alepo-core:span currencyFormat="true" id='<%="DepositFee_"+serviceOptionIndex+"_"+feeName%>' class='<%="DepositFee_"+serviceOptionIndex%>'><%=feeAmount%></alepo-core:span>
                                    <input type="hidden" class='<%="Actual_DepositFee_"+serviceOptionIndex%>' id='<%="Actual_DepositFee_"+serviceOptionIndex+"_"+feeName%>' value="<%=feeAmount%>">
                                    <input type="hidden" name="deposit" value="<%=feeAmount%>">

                                </td>
                            </tr>
                            <tr>
                             <td colspan="2">
                                <% 	if(isShowable("DepositWaiverAmount") && feeAmount > 0) { %>
                                <% 	if(isServicePurchased) {
                                    if(StringUtils.isNotEmpty(alreadyPurchasedDepositWaiver) && alreadyPurchasedDepositWaiver!=null) {
                                %>
                                <td valign="top">
                                    <label><%=currencySymbol %><%= findWaiverFeeAmount(alreadyPurchasedDepositWaiver,feeName)%>&nbsp;<liferay-ui:message key="WAIVER_IS_ALREADY_OFFERED"/></label>
                                </td>
                                <%		}
                                } else { %>
                                    <input placeholder="<liferay-ui:message key="WAIVER_AMOUNT"/>" id="<%=serviceName%>_DepositWaiverAmount_<%=feeName%>"
                                           name="<%=serviceName%>_DepositWaiverAmount_<%=feeName%>" class="width105 form-control waiverDepositAmount number" size="12px" oninput="validateDecimalInput(event)"
                                            <% if (getReadonly("DepositWaiverAmount") != "") { %>
                                           readonly="readonly"
                                            <% } %>/>
                                    <input type="hidden" class="actualDepositAmount" value="<%=feeAmount%>">
                                    <input type="hidden" name="depositWaiverAmount" value="<%=feeAmount%>">
                                <%		}%>
                                </td>
                                <%} %>
                            </tr>
                            <%}}%>
                        </table>
                    </td>

                </tr>
                <input type="hidden" name="<%=serviceName%>_serviceOptionIndex" value="<%=serviceOptionIndex%>">
                <%							}
                }
                }	%>
            </table>
        </div>
        <%		}
            tempCount++;
            if(parameterBuilder.length() > 0)
            {
        %>
        
        <%
                    parameterBuilder.setLength(0);
                }

            }}	%>


        <% 	}
	else
            { %>
        <div class="note-message">
			No Services available for this product
		</div>
        <% 	} %>
    </liferay-ui:panel-container>
</div>
</html>
<script type="text/javascript">
    jQuery(document).ready(function(){
        $(".required",$("#service-renderer")).each(function(){
            $(this).removeClass('required');
            $(this).addClass('mandatory');
        });

        $("input[type=radio]",$("#service-renderer")).each(function(){
            var tableID='table'+$(this).val().split('-')[0];

            if($(this).prop('checked')){
                var serviceIndex=$(this).val().split('-')[1];
                $("input[type=checkbox][name=services][value="+serviceIndex+"]").prop('checked', true);
                $('.mandatory',$('#'+tableID)).each(function(){
                    $(this).removeClass('mandatory');
                    $(this).addClass('required');
                });
            }else{
                $('.required',$('#'+tableID)).each(function(){
                    $(this).removeClass('required');
                    $(this).addClass('mandatory');
                });
            }
        });



        // $(".stepContainer").height($(".stepContainer").find("div:not(:hidden)").height());
    });
</script>
<style>
.width105{
	width : 105 !important;
}
.search-input-container input {
    padding-right: 40px !important; /* Create space for the icon */
    width: 100% !important;
}
.search-input-container .search-icon-button {
    position: absolute !important;
    top: 50% !important;
    transform: translateY(-50%) !important;
    border: none !important;
    background-color: white !important;
    padding: 6px !important;
    cursor: pointer !important;
    min-width: 36px !important; /* Ensure minimum clickable area */
}
.moon .search-input-container .search-icon-button {
	background-color: var(--alepo-dark700) !important;
}
</style>