<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.web.ServiceOptionConf"%>
<%@page import="com.liferay.portal.kernel.model.Role"%>
<%@page import="com.alepo.se.extension.constants.RoleBasedAccessConstants"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.alepo.se.utils.user.UserObjectThreadLocal"%>
<%@page import="com.liferay.portal.kernel.json.*"%>	

<%
    Log logger = LogFactoryUtil.getLog("com.alepo.serviceoptionslist_jsp");
    long timeStamp=new Date().getTime();
    String subscriberIndex=ParamUtil.getString(request, "subscriberIndex","0");
    PortletURL serviceParamURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    serviceParamURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    serviceParamURL.setParameter("mvcPath", "/addcustomerwizard/serviceparameterpage.jsp");
    serviceParamURL.setParameter("subscriberIndex",subscriberIndex);
    serviceParamURL.setParameter("CMD", "serviceparameterpage");
    //
    boolean isSupervisorRoleAssigned=false;
    List<Role> loggedInUserRoles=UserObjectThreadLocal.getObject().getUser().getRoles();
    for (Role uRole : loggedInUserRoles)
    {
        if ("Supervisor".equals(uRole.getName()))
        {
            isSupervisorRoleAssigned = true;
            break;
        } ;
    }  
%>
<html>
<head>

</head>
<script>
    function enabledServiceOption(isMandatory,serviceIndex){
        if(isMandatory=='true'){
            //User cant uncheck it as it mandatory service option
            $('.tab-content').removeAttr('style');
            $('.tab-content').attr('style', 'height: auto');
            return false;
        }else{
            if(!$(this).is(":checked")){
                $('[optionval='+serviceIndex+']').prop('checked',false);
                hideUncheckedParameterView();
            }
            return true;
        }
    }
    
function checkIfServiceIsChecked(serviceIndex, serviceOptionIndex, serviceOptionElementName, ele) {
        serviceOptionElementName = $(ele).prop('name');

        if ($('[serviceid=services' + serviceIndex + ']').prop('checked')) {
            $('[type=button][name=' + serviceOptionElementName + ']').css('display', '');

            // Uncheck other addon services
            $('[optionval=' + serviceIndex + ']').not(ele).prop('checked', false);

            displayServiceParametersPage(serviceOptionElementName, serviceIndex, serviceOptionIndex);
            $('.tab-content').removeAttr('style');
            $('.tab-content').attr('style', 'height: auto');
            return true;
        } else {
            console.log('Selection will not be changed');
            hideUncheckedParameterView();
            return false;
        }
    }
    
    function addOptionInstance(serviceOptionElementName,optionIndex,serviceIndex,availableCount){
        $('.serviceMessage').html('');
        var counter = $('[counterval='+optionIndex+']').length;
        if(counter+1>availableCount){
            $('[id=serviceMessage'+serviceIndex+']').html('<label> More instance can not be added!</label>');
            return false;
        }
        var serviceOptionRadioName=serviceOptionElementName;
        if(!$('[name='+serviceOptionRadioName+']').prop('checked')){
            return false;
        }
        var $rowElement=$('[id='+serviceOptionElementName+']').clone();
        //console.log('$rowElement.html : ',$rowElement.html());
        //Removing the add button from cloned element
        var $buttonElement=$rowElement.find('input[type=button]');
        $buttonElement.after('<input type="button" class="cancel-button" value="Remove" onclick="return removeInstance(this)"/>');
        $($rowElement).find("[type=button][value='Add']").remove();
        var $radioElement=$rowElement.find('input[type=radio]');
        var radioElementName=$radioElement.prop('name');
        var serviceOptionRealName = radioElementName.split('_')[0]+'_'+radioElementName.split('_')[1];
        
        counter=counter+1;
        var serviceOptionNewName=serviceOptionRealName+'_'+counter;
        $radioElement.prop('name',serviceOptionNewName);
        
        //Hide parametersview blank for newly added element 
        var $parametersviewNewName='optionview'+serviceIndex+'_'+optionIndex+'_'+counter;
        //console.log('contetElementName:',$parametersviewNewName);
        var $parametersview=$rowElement.find('.parametersview');
        //console.log('$parametersview : ',$parametersview);
        $parametersview.html('');
        $parametersview.prop('id',$parametersviewNewName);
        
        var $rowHTML='<tbody id='+serviceOptionNewName+' style="background:#eee">'+$rowElement.html()+'</tbody>';
        $('[id='+serviceOptionElementName+']').after($rowHTML);
        $('[id='+serviceOptionNewName+']').fadeOut(1000, function() {
            $('[id='+serviceOptionNewName+']').css("background-color", "#FFF").fadeIn(1000);
        });
        return true;
    }
    
    function removeInstance(element){
        $('.serviceMessage').html('');
        $(element).parent().parent().parent().remove();
        return false;
    }
    
    function displayServiceParametersPage(serviceOptionElementName,serviceIndex,serviceOptionIndex){
        //remove parameters view where radio is not selected  parametersview
        hideUncheckedParameterView();
        console.log('displayServiceParametersPage',serviceOptionElementName,serviceIndex,serviceOptionIndex);
        //console.log('Element ID : ','[id=optionview'+serviceOptionElementName+serviecOptionIndex+']');
        $.get('<%=serviceParamURL%>&serviceIndex='+encodeURIComponent(serviceIndex)+'&serviceOptionIndex='+encodeURIComponent(serviceOptionIndex)+'&serviceOptionElementName='+encodeURIComponent(serviceOptionElementName)+'',function(data){
            $('[id=optionview'+serviceOptionElementName+']').css('display','');
            $('[id=optionview'+serviceOptionElementName+']').html(data);
        });
    }
    
    function hideUncheckedParameterView(){
        $('.serviceMessage').html('');
        $("input[type='radio']:not(:checked)").each(function(){
            var bodyid=$(this).prop('name');
            //console.log('Not selected radio buttons ',bodyid);
            $('[id=optionview'+bodyid+']').html('');
        });

    function setDefaultValue(value,eleID){
    		jQuery('#'+eleID).val(value);
    	}
    }
</script>
<style>
.mandatory{
    font-weight:bold;
}
.serviceTable{
    margin: -5px 0px 0px 0px;
}
</style>
<div class="portal-add-content alpservicetablewrapper" id="service-renderer">
<liferay-ui:panel-container id="panel-manage-container">
<table class="table table-bordered">
        <thead class="">
            <tr>
                <th scope="col" width="5%"></th>
                <th width="47%" ><liferay-ui:message key="SERVICES"/></th>
            	<th width="15%"><span style="margin-left:30px;"><liferay-ui:message key="PERIOD_FEES"/></span></th>
            	<th width="15%"><span style="margin-left:30px;"><liferay-ui:message key="SETUP_FEES"/></span></th>
            	<th width="15%"><span style="margin-left:30px;"><liferay-ui:message key="DEPOSIT_FEES"/></span></th>
            </tr>
        </thead>
    </table>
    <div class="service-renderer-div">
    <%
        if (request.getAttribute("serviceOptionListMap") != null)
        {
            Map<String, List<ServiceOptionConf>> serviceOptionListMap = (Map<String, List<ServiceOptionConf>>) request.getAttribute("serviceOptionListMap");
            for(Map.Entry entry:serviceOptionListMap.entrySet()){
                String title=String.valueOf(entry.getKey());
                title=StringUtils.isEmpty(title)?"":title;
                %>
                  <liferay-ui:panel id='<%=title %>' title='<%=title %>'>
                    <table width='100%' class='table serviceTable'>
                    <%
                    String oldServiceName="";
                    List<ServiceOptionConf> serviceOptionList = (List<ServiceOptionConf>)  entry.getValue();
                    int counter=0;
                    Set<String> checkedmandatoryServicesSet=new HashSet<String>();
                    for(ServiceOptionConf serviceOptionConf:serviceOptionList){
                        String newServiceName=serviceOptionConf.getServiceName();
                        boolean isMandatoryServiceOption=false;
                        //logger.info("serviceOptionConf.getPurchaseOption()"+serviceOptionConf.getPurchaseOption());
                        if (0==serviceOptionConf.getPurchaseOption()){
                            if (checkedmandatoryServicesSet.contains(serviceOptionConf.getServiceName())) {
                                isMandatoryServiceOption=false;
                            } 
                            else {
                                checkedmandatoryServicesSet.add(serviceOptionConf.getServiceName());
                                isMandatoryServiceOption=true;
                            }
                        }
                        if (!oldServiceName.equalsIgnoreCase(newServiceName))
                        {%>
                            <tr class='<%=isMandatoryServiceOption?"mandatory":"header" %>'>
                                <td class="bdr-none" width="5%">
                                    <input name='services' type='checkbox' <%=isMandatoryServiceOption?"checked":"" %> optionval='<%=serviceOptionConf.getServiceName()%>'
                                        onclick="return enabledServiceOption('<%=isMandatoryServiceOption%>','<%=serviceOptionConf.getServiceIndex()%>');" 
                                        value="<%=serviceOptionConf.getServiceIndex()%>" serviceid='services<%=serviceOptionConf.getServiceIndex()%>'/>
                                </td>
                                <td class="bdr-none" width="50%"><%=serviceOptionConf.getServiceDisplayName()%>
                                </td>
                                <td class="bdr-none" width="15%">
                                    
                                </td>
                                <td class="bdr-none" width="30%" colspan="3" class="serviceMessage" id="serviceMessage<%=serviceOptionConf.getServiceIndex()%>"></td>
                            </tr>
                        <%}
                        //Change Http parameter name if purchase count > 1 
                        String serviceOptionElementName=String.valueOf(serviceOptionConf.getServiceIndex())+"_"+String.valueOf(serviceOptionConf.getServiceOptionIndex());
                        if(serviceOptionConf.getPurchaseCount()>1){
                            serviceOptionElementName=serviceOptionElementName+"_"+1;
                        }else{
                            serviceOptionElementName=serviceOptionElementName+"_"+0;
                        }
                        %>
                        <tbody id="<%=serviceOptionElementName%>">
                            <tr>
                                <td class="bdr-none" width="5%">
                                    <input  name='<%=serviceOptionElementName%>' type="radio" <%=isMandatoryServiceOption?"checked":"" %>  id="<%=serviceOptionConf.getServiceName() +"@"+ serviceOptionConf.getServiceOptionName() %>" optionname="<%=serviceOptionConf.getServiceDisplayName() +"@"+ serviceOptionConf.getServiceOptionDisplayName() %>"
                                            optionval='<%=serviceOptionConf.getServiceIndex()%>' counterval='<%=serviceOptionConf.getServiceOptionIndex()%>'
                                            onclick="return checkIfServiceIsChecked('<%=serviceOptionConf.getServiceIndex()%>','<%=serviceOptionConf.getServiceOptionIndex()%>','<%=serviceOptionElementName%>',this);"
                                            value="<%=serviceOptionConf.getServiceOptionIndex()%>-<%=serviceOptionConf.getServiceIndex()%>"/>
                                            <%if(isMandatoryServiceOption){%>
                                               <script>
                                                displayServiceParametersPage('<%=serviceOptionElementName%>','<%=serviceOptionConf.getServiceIndex()%>','<%=serviceOptionConf.getServiceOptionIndex()%>');
                                               </script>
                                            <%}%>
                                </td>
                                <td class="bdr-none" width='50%'><%=serviceOptionConf.getServiceOptionDisplayName()%>&nbsp;&nbsp;<%=serviceOptionConf.getDescription()%></td>
                                <td class="bdr-none" width='15%'>
                                </td>
                                <td class="bdr-none" width='15%'>
                                </td>
                                <td class="bdr-none" width='15%'>
                                </td>
                                <td class="bdr-none" width="5%">
                                    <%if(serviceOptionConf.getAvailableCount() >1){%>
                                        <!-- 
                                        <input  type='button' name='<%=serviceOptionElementName%>' value="Add"  class="add-button"
                                                onclick="return addOptionInstance('<%=serviceOptionElementName%>','<%=serviceOptionConf.getServiceOptionIndex()%>','<%=serviceOptionConf.getServiceIndex()%>','<%=serviceOptionConf.getAvailableCount() %>');"  style='display:none'/>
                                                 -->
                                    <%} %>
                                </td>
                            </tr>
                            <tr >
                                <td class="bdr-none" width="5%">&nbsp;</td>
                                <td class="bdr-none" width='50%'>
                                    <div style="display:none;table-layout: fixed" class='parametersview' id="optionview<%=serviceOptionElementName%>"></div>
                                </td>
                                <td class="bdr-none" width="15%" style="vertical-align:top;">
                                    <table id="periodfeesData" style="width:100%;table-layout: fixed;" class="tbl-bdr">
                                        <%
                                            JSONArray periodFeesArray = JSONFactoryUtil.createJSONArray(serviceOptionConf.getPeriodFees());
                                            for(int i = 0; i < periodFeesArray.length(); i++){
                                            JSONObject fee = periodFeesArray.getJSONObject(i);
                                            String feeName = fee.getString("feeName");
                                            double feeAmount = fee.getDouble("feeAmount");
                                        %>
                                        <tr>
                                            <td style="padding:3px;" class="bdr-none text-center">
                                                <alepo-core:div id='<%= "PeriodFee_" + serviceOptionConf.getServiceOptionIndex()+"_"+feeName%>'><%= feeName %> </alepo-core:div>
                                                <input type="hidden" class='<%= "PeriodFee_" + serviceOptionConf.getServiceOptionIndex()%>' id= '<%= "PeriodFee_" + serviceOptionConf.getServiceOptionIndex() + "_"+feeName%>' value="<%= feeName %>">
                                            </td>
                                        </tr>
                                        <tr>
                                            <td style="padding:2px;vertical-align: top" class="bdr-none text-center">
                                                <%=serviceOptionConf.getServiceOptionCurrency() %><alepo-core:span currencyFormat="true" id='<%= "PeriodFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+feeName%>' class='<%="PeriodFees_"+serviceOptionConf.getServiceOptionIndex()%>'><%= feeAmount %> </alepo-core:span>
                                                <input type="hidden" class='<%="Actual_PeriodFee_"+serviceOptionConf.getServiceOptionIndex()%>' id='<%="Actual_PeriodFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+feeName%>' value="<%=feeAmount%>">
                                            </td>
                                        </tr>
                                        <%}%>
                                    </table>
                                </td>
                                <input type="hidden" id="currency" value="<%=serviceOptionConf.getServiceOptionCurrency() %>">
								<input type="hidden" id="decimalPlaces" value="<%=SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat") %>">
                                <td class="bdr-none" width="15%" style="vertical-align:top;">
                                    <table id="setupfeesData" style="width:100%;table-layout: fixed;" class="tbl-bdr">
                                        <%
                                            JSONArray setupFeesArray = JSONFactoryUtil.createJSONArray(serviceOptionConf.getSetupFees());
                                            for(int i = 0; i < setupFeesArray.length(); i++){
                                            JSONObject fee = setupFeesArray.getJSONObject(i);
                                            String setupfeeName = fee.getString("feeName");
                                            double setupfeeAmount = fee.getDouble("feeAmount");
                                        %>
                                        <tr>
                                            <td style="padding:3px" class="text-center bdr-none">
                                                <alepo-core:div id='<%="SetupFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+setupfeeName%>' style="margin-left: 10px;"> <%=setupfeeName%> </alepo-core:div>
                                                <input type="hidden" class='<%= "SetupFee_"+serviceOptionConf.getServiceOptionIndex()%>' id= '<%= "SetupFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+setupfeeName%>' value="<%= setupfeeName %>">
                                            </td>
                                        </tr>
                                        <tr>
                                            <td style="padding:3px;vertical-align: top" class="text-center bdr-none">
                                                <%=serviceOptionConf.getServiceOptionCurrency() %><alepo-core:span currencyFormat="true" id='<%= "SetupFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+setupfeeName%>' class='<%="SetupFees_"+serviceOptionConf.getServiceOptionIndex()%>'><%= setupfeeAmount %> </alepo-core:span>
                                                <input type="hidden" class='<%="Actual_SetupFee_"+serviceOptionConf.getServiceOptionIndex()%>' id='<%="Actual_SetupFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+setupfeeName%>' value="<%=setupfeeAmount%>">
                                            </td>
                                        </tr>
                                        <tr>
                                            <td style="padding:3px" class="d-flex bdr-none justify-content-center">
                                                <%if(isShowable("SetupFeeWaiverAmount") || isSupervisorRoleAssigned) { 
                                                    if(serviceOptionConf.getSetupFees() != "" && "1".equals(serviceOptionConf.getSetupFeeInstalmentPeriod())){ %>
                                                        <input type="text" placeholder="<liferay-ui:message key="SETUPFEE_WAIVER"/>" id="<%=serviceOptionConf.getServiceName()%>_SetupFeeWaiverAmount_<%=setupfeeName%>" 
                                                            name="<%=serviceOptionConf.getServiceName()%>_SetupFeeWaiverAmount_<%=setupfeeName%>" class="SetupFeeWaiverAmount form-control number" style="width: 110px;" oninput="validateDecimalInput(event)"
                                                            <% if (getReadonly("SetupFeeWaiverAmount") != "") { %>
                                                                readonly="readonly"
                                                            <% } %> />               
                                                    <%}
                                                }%>
                                            </td>
                                        </tr>
                                        <%}%>
                                    </table>
                                </td>
                                <td class="bdr-none" width="15%" style="vertical-align:top;">
                                    <table id="depositfeesData" style="width:100%;table-layout: fixed;" class="tbl-bdr">
                                        <%
                                            JSONArray depositFeesArray = JSONFactoryUtil.createJSONArray(serviceOptionConf.getServiceOptionDeposit());
                                            for(int i = 0; i < depositFeesArray.length(); i++){
                                            JSONObject fee = depositFeesArray.getJSONObject(i);
                                            String depositfeeName = fee.getString("feeName");
                                            double depositfeeAmount = fee.getDouble("feeAmount");
                                        %>
                                        <tr>
                                            <td style="padding:3px" class="text-center bdr-none">
                                                <alepo-core:div id='<%="DepositFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+depositfeeName%>' > <%=depositfeeName%> </alepo-core:div>
                                                <input type="hidden" class='<%= "DepositFee_"+serviceOptionConf.getServiceOptionIndex()%>' id= '<%= "DepositFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+depositfeeName%>' value="<%= depositfeeName %>">
                                            </td>
                                        </tr>
                                        <tr>
                                            <td style="padding:3px;vertical-align: top" class="text-center bdr-none">
                                                <%=serviceOptionConf.getServiceOptionCurrency() %><alepo-core:span currencyFormat="true" id='<%= "DepositFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+depositfeeName%>' class='<%="DepositFees_"+serviceOptionConf.getServiceOptionIndex()%>'><%= depositfeeAmount %> </alepo-core:span>
                                                <input type="hidden" class='<%="Actual_DepositFee_"+serviceOptionConf.getServiceOptionIndex()%>' id='<%="Actual_DepositFee_"+serviceOptionConf.getServiceOptionIndex()+"_"+depositfeeName%>' value="<%=depositfeeAmount%>">
                                            </td>
                                        </tr>
                                        <tr>
                                            
                                            <td style="padding:3px" class="d-flex bdr-none justify-content-center">
                                                <%if(isShowable("DepositWaiverAmount") || isSupervisorRoleAssigned) { 
                                                    if(serviceOptionConf.getServiceOptionDeposit() != ""){ %>
                                                    <input type="text" placeholder="<liferay-ui:message key="WAIVER_AMOUNT"/>" 
                                                            id="<%=serviceOptionConf.getServiceName()%>_DepositWaiverAmount_<%=depositfeeName%>" style="width: 110px"
                                                            name="<%=serviceOptionConf.getServiceName()%>_DepositWaiverAmount_<%=depositfeeName%>" class="waiverDepositAmount form-control number" size="12px" oninput="validateDecimalInput(event)"
                                                            <% if (getReadonly("DepositWaiverAmount") != "") { %>
                                                                readonly="readonly"
                                                            <% } %> />
                                                        <%}
                                                }%>
                                            </td>
                                        </tr>
                                        <%}%>
                                    </table>
                                </td> 
                                <td style="width:5%">
                                </td>     
                            </tr>
                        </tbody>    
                        <%
                    oldServiceName=newServiceName;
                    counter++;
                    }%>
                    </table>
                </liferay-ui:panel>
                <%
            }
        }else{%>
            </div>
            <table class='taglib-search-iterator'>
            <tr><td>
            <div class="response portlet-msg-error"><liferay-ui:message key="SERVICE_OPTION_NOT_AVAILABLE"/></div>
            </td></tr>
            </table>
        <%}
    %>
</liferay-ui:panel-container>
</div>
</html>	