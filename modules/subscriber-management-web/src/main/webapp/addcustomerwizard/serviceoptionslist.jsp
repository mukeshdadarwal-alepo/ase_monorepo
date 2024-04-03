<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.web.ServiceOptionConf"%>
<%@page import="com.liferay.portal.kernel.model.Role"%>
<%@page import="com.alepo.se.extension.constants.RoleBasedAccessConstants"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.alepo.se.utils.user.UserObjectThreadLocal"%>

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
    background:#bcd1f4;
    border:#999 1px solid; 
}
.serviceTable{
    margin: -5px 0px 0px 0px;
}
</style>
<div class="portal-add-content alptablewrapper" id="service-renderer">
<liferay-ui:panel-container id="panel-manage-container">
<table class="table table-bordered">
        <thead class="">
            <tr>
                <th scope="col" width="5%"></th>
                <th scope="col" width="47%"><liferay-ui:message key="SERVICES"/></th>
                <th scope="col" width="15%"><liferay-ui:message key="PERIOD_FEES"/></th>
                <th scope="col" width="15%"><liferay-ui:message key="SETUP_FEES"/></th>
                <th scope="col" width="15%"><liferay-ui:message key="DEPOSIT_FEES"/></th>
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
                title=StringUtils.isEmpty(title)?"ACCOUNT LEVEL":title;
                %>
                  <liferay-ui:panel id='<%=title %>' title='<%=title %>'>
                    <table width='100%' class='table table-bordered serviceTable'>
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
                                <td width="5%">
                                    <input name='services' type='checkbox' <%=isMandatoryServiceOption?"checked":"" %> optionval='<%=serviceOptionConf.getServiceName()%>'
                                        onclick="return enabledServiceOption('<%=isMandatoryServiceOption%>','<%=serviceOptionConf.getServiceIndex()%>');" 
                                        value="<%=serviceOptionConf.getServiceIndex()%>" serviceid='services<%=serviceOptionConf.getServiceIndex()%>'/>
                                </td>
                                <td width="50%"><%=serviceOptionConf.getServiceDisplayName()%>
                                </td>
                                <td width="15%">
                                    
                                </td>
                                <td width="30%" colspan="3" class="serviceMessage" id="serviceMessage<%=serviceOptionConf.getServiceIndex()%>"></td>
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
                                <td width="5%">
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
                                <td width='50%'><%=serviceOptionConf.getServiceOptionDisplayName()%>&nbsp;&nbsp;<%=serviceOptionConf.getDescription()%></td>
                                <td width='15%'><%=serviceOptionConf.getServiceOptionCurrency() %>  <alepo-core:span currencyFormat="true" id='<%="PeriodFee_"+serviceOptionConf.getServiceOptionIndex()%>'><%=serviceOptionConf.getPeriodFees()%></alepo-core:span> </td>
								<input type="hidden" id="Actual_PeriodFee_<%=serviceOptionConf.getServiceOptionIndex()%>" value="<%=serviceOptionConf.getPeriodFees()%>">
								<input type="hidden" id="currency" value="<%=serviceOptionConf.getServiceOptionCurrency() %>">
								<input type="hidden" id="decimalPlaces" value="<%=SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat") %>">
                                <td width='15%'><%=serviceOptionConf.getServiceOptionCurrency() %>  <alepo-core:span currencyFormat="true" id='<%="SetupFee_"+serviceOptionConf.getServiceOptionIndex()%>'><%=serviceOptionConf.getSetupFees()%></alepo-core:span> </td>
					 			<input type="hidden" id="Actual_SetupFee_<%=serviceOptionConf.getServiceOptionIndex()%>" value="<%=serviceOptionConf.getSetupFees()%>">
                                <td width='10%'><%=serviceOptionConf.getServiceOptionCurrency()%>   <alepo-core:span currencyFormat="true" id='<%="DepositFee_"+serviceOptionConf.getServiceOptionIndex()%>' ><%=serviceOptionConf.getServiceOptionDeposit()%></alepo-core:span></td>
								<input type="hidden" id="Actual_DepositFee_<%=serviceOptionConf.getServiceOptionIndex()%>" value="<%=serviceOptionConf.getServiceOptionDeposit()%>">
                                <td width="5%">
                                    <%if(serviceOptionConf.getAvailableCount() >1){%>
                                        <!-- 
                                        <input  type='button' name='<%=serviceOptionElementName%>' value="Add"  class="add-button"
                                                onclick="return addOptionInstance('<%=serviceOptionElementName%>','<%=serviceOptionConf.getServiceOptionIndex()%>','<%=serviceOptionConf.getServiceIndex()%>','<%=serviceOptionConf.getAvailableCount() %>');"  style='display:none'/>
                                                 -->
                                    <%} %>
                                </td>
                            </tr>
                            <tr >
                                <td width="5%">&nbsp;</td>
                                <td width='50%'>
                                    <div style="display:none;table-layout: fixed" class='parametersview' id="optionview<%=serviceOptionElementName%>"></div>
                                </td>
                                <td width="15%">
                                </td>
                                <td width="15%">
                                <%if((sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)+"").equals("admin") || isSupervisorRoleAssigned) { 
                                    if(serviceOptionConf.getSetupFees()>0 && "1".equals(serviceOptionConf.getSetupFeeInstalmentPeriod())){ %>
                                        <input type="text" placeholder="<liferay-ui:message key="SETUPFEE_WAIVER"/>" id="<%=serviceOptionConf.getServiceOptionName()%>_SetupFeeWaiverAmount" 
                                            name="<%=serviceOptionConf.getServiceOptionName()%>_SetupFeeWaiverAmount" class="SetupFeeWaiverAmount number form-control" style="width: 80px;" />
                                    <%}
                                }%>
                                </td>
                                <td width="10%">
                                    <%if((sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)+"").equals("admin") || isSupervisorRoleAssigned) { 
                                    if(serviceOptionConf.getServiceOptionDeposit()>0){ %>
                                    <input type="text" placeholder="<liferay-ui:message key="WAIVER_AMOUNT"/>" 
                                            id="<%=serviceOptionConf.getServiceName()%>_DepositWaiverAmount" style="width: 80px"
                                            name="<%=serviceOptionConf.getServiceName()%>_DepositWaiverAmount" class="waiverDepositAmount number form-control" size="12px" />
                                    <input type="hidden" class="actualDepositAmount" value="<%=serviceOptionConf.getServiceOptionDeposit()%>">
                                        <%}
                                    }%>
                                </td>   
                                <td width="5%">&nbsp;</td>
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