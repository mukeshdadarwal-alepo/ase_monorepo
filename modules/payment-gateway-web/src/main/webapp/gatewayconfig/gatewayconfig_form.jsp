<%@ include file="../init.jsp" %>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/codemirror.js"></script>
<link href="<%=ctxPath%>/css/codemirror.css?12212111211112" rel="stylesheet">

<%
    String portletId = "CronBuilder_WAR_notification";
    String systemconfiPortletId = "systemconfiguration_WAR_administrator";
    long plidVal = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);
    String mode=request.getParameter("CMD");
    PortletURL renderURL2 = renderResponse.createRenderURL();
    actionURL.setParameter("ENTITY", PaymentGatewayConfig.class.getName());
    boolean createMode = true;
    String recId = request.getParameter("recId");  
    if(StringUtils.isEmpty(recId))
    {
    	actionURL.setParameter("CMD", "createGateway");
    	actionURL.setParameter("generatePrimaryKey", "true");
    } 
    else 
    {
    	createMode = false;
    	actionURL.setParameter("CMD", "updateGateway"); 
    	actionURL.setParameter("OPERATION", "edit");
    }
    Map<String,String> operationsSupported = ConfUtil.getInstance().getKeyValues("PaymentGatewayOperations","");
    PaymentGatewayConfig pgconfig = null;
    List<PaymentGatewayParameters> pgParams = null;
    if(createMode)
    {
    	pgconfig = PaymentGatewayConfigLocalServiceUtil.createPaymentGatewayConfig(0L);
    	pgParams = new ArrayList<PaymentGatewayParameters>();
    }
    else
    {
    	pgconfig = PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfig(GetterUtil.getLong(recId));
    	pgParams = PaymentGatewayParametersLocalServiceUtil.findByGatewayIndex(GetterUtil.getLong(recId));
    }
    int parameterCounter = 1;
    long plidVal1 = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), systemconfiPortletId);
    PortletURL sysconfigURL = PortletURLFactoryUtil.create(request ,systemconfiPortletId, plidVal1 ,PortletRequest.RESOURCE_PHASE);
    sysconfigURL.setParameter("queryId", "systemConguration.list");
    sysconfigURL.setParameter("BLOCK_MODE", "true");
    sysconfigURL.setParameter("sColumns", "table.b.configKey");
    sysconfigURL.setParameter("searchColumns", "table.b.configGroup,table.b.configKey,");
    sysconfigURL.setParameter("searchConditions", "eq,sw,");
    sysconfigURL.setParameter("iDisplayStart", "0");
    sysconfigURL.setParameter("iDisplayLength", "100");
    sysconfigURL.setParameter("iSortingCols", "0");
    List eventNames = null;
    DynamicQuery query1 = EventTypeLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.or(RestrictionsFactoryUtil.eq("typename","EMAIL"),RestrictionsFactoryUtil.eq("typename","SMS")));
    List eventypes = EventTypeLocalServiceUtil.dynamicQuery(query1);
    if(eventypes != null && eventypes.size() > 0)
    {
    	int eventId = ((EventType)eventypes.get(0)).getEventtypeid();
    	DynamicQuery query2 = EventLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("eventtype").eq(eventId));
    	eventNames = EventLocalServiceUtil.dynamicQuery(query2.addOrder(OrderFactoryUtil.asc("eventname")));
    }
    Set<String> gatewayFailedNotifications = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
    Set<String> gatewaySuccessNotifications = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
    Collections.addAll(gatewayFailedNotifications, StringUtils.split(pgconfig.getPaymentFailedNotifications(), ","));
    Collections.addAll(gatewaySuccessNotifications, StringUtils.split(pgconfig.getPaymentSuccessNotifications(), ","));
    renderURL.setParameter("CMD", "popupInfo");
    renderURL.setParameter("mvcPath", "/gatewayconfig/gatewayconfig_help.jsp");
    renderURL.setWindowState(LiferayWindowState.POP_UP);
    
    long plidCronBuilder=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"CronBuilder_WAR_notification");
    PortletURL cronBuildRenderURL = PortletURLFactoryUtil.create(request, portletId, plidCronBuilder, PortletRequest.RENDER_PHASE);
    cronBuildRenderURL.setWindowState(LiferayWindowState.POP_UP);
    cronBuildRenderURL.setParameter("mvcPath","/cronbuilder/cronbuilder_view.jsp");
    cronBuildRenderURL.setParameter("popupMode","true");
    cronBuildRenderURL.setParameter("assignField","[name=_paymentgateways_WAR_paymentgateway_cronText]");
    cronBuildRenderURL.setParameter("assignCronDescriptionField","[name=_paymentgateways_WAR_paymentgateway_cronTextDescription]");	
    PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath", "/gatewayconfig/gatewayconfig_view.jsp");
	backURL.setWindowState(LiferayWindowState.NORMAL);
    %>

<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/payment_form.js?111></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/jquery.dynotable.js"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/codemirror.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/formatting.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/clike.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/xml.js?2122s11222"></script>
<link rel="stylesheet" href="<%=ctxPath%>/css/jquery.autocomplete.css" type="text/css" />
<script src="<%=ctxPath%>/js/jquery.autocomplete.js" type="text/javascript" charset="utf-8"></script>

    
<div class="uploadContentsDiv">
	<alepo-core:div class="card">
    	<form id="alepo-paymentgateway-form"  name="<portlet:namespace/>fm" action="<%=actionURL %>" method="POST">
            <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="PaymentGatewayConfig_Configure"/></h4>
       		<div class="flipbox px-2 pt-4">
            <alepo-core:div class="row px-4">
            	<alepo-core:div class="card mr-4">
                	<alepo-core:div class="taglib-search-iterator row px-4">
                                <alepo-core:div class="col-md-6 pb-2">
                                    <alepo-core:div class="row">
                                        <label>
                                            <liferay-ui:message key="PaymentGatewayConfig_gatewayName"/>
                                            <font color="red">*</font>
                                        </label>
                                   	</alepo-core:div>
                                   	<alepo-core:div class="row">
                                        <input type="text" size="30" maxlength="255" name="<portlet:namespace/>gatewayName" value="<%=GetterUtil.getString(pgconfig.getGatewayName()) %>" class="required RegularExpression" expression="^[A-Za-z\d\s_]*$"/>
                                    </alepo-core:div>
                                </alepo-core:div>
                                
                                <alepo-core:div class="col-md-6 pb-2">
                                    <alepo-core:div class="row pt-4">
                                    	<input type="checkbox" id="<portlet:namespace/>isEnabled" class="checkbox" <%=createMode || pgconfig.getIsEnabled()?"checked=checked":"" %> />
                                        <input type="hidden" name="<portlet:namespace/>isEnabled" value="<%=pgconfig.getIsEnabled() %>" />
                                        <label><liferay-ui:message key="PaymentGatewayConfig_isEnabled"/></label>
                                    </alepo-core:div>
                                </alepo-core:div>
                                
                                <alepo-core:div class="col-md-6 pb-2">
                                    <alepo-core:div class="row">
                                        <label>
                                            <liferay-ui:message key="PaymentGatewayConfig_gatewayURL"/>
                                            <font color="red">*</font>
                                        </label>
                                    </alepo-core:div>
                                    <alepo-core:div class="row">
                                        <input type="text" size="30" maxlength="255" class="required" name="<portlet:namespace/>gatewayURL" value="<%=GetterUtil.getString(pgconfig.getGatewayURL()) %>" />
                                    </alepo-core:div>
                                </alepo-core:div>
                                
                                <alepo-core:div class="col-md-6 pb-2">
                                   <alepo-core:div class="row pt-4">
                                   		<input type="checkbox" id="<portlet:namespace/>showCreditCardPanel" class="checkbox" <%=pgconfig.getShowCreditCardPanel()?"checked=checked":"" %> />
                                        <input type="hidden" name="<portlet:namespace/>showCreditCardPanel" value="<%=pgconfig.getShowCreditCardPanel() %>" />
                                        <label>
                                            <liferay-ui:message key="PaymentGatewayConfig_showCreditCardPanel"/>
                                        </label>
                                   </alepo-core:div>
                                </alepo-core:div>
                                
                                <alepo-core:div class="col-md-6 pb-2">
                                    <alepo-core:div class="row">
                                        <label>
                                            <liferay-ui:message key="PaymentGatewayConfig_gatewayType"/>
                                            <font color="red">*</font>
                                        </label>
                                    </alepo-core:div>
                                    <alepo-core:div class="row">
                                        <select name="<portlet:namespace/>gatewayType" <%=createMode?"":"disabled=disabled" %>>
                                            <option value="1" <%=pgconfig.getGatewayType()== 1?"selected=selected":"" %>>
                                                <liferay-ui:message key="PaymentGatewayConfig_Hosted"/>
                                            </option>
                                            <option value="2" <%=pgconfig.getGatewayType()== 2?"selected=selected":"" %>>
                                                <liferay-ui:message key="PaymentGatewayConfig_ServerToServer"/>
                                            </option>
                                        </select>
                                    </alepo-core:div>
                                </alepo-core:div>
                                
                                 <alepo-core:div class="col-md-6 pb-2 pt-3">
                                    <alepo-core:div class="row">
                                        <label>
                                            <liferay-ui:message key="PaymentGatewayConfig_gatewayIdentifier"/>
                                        </label>
                                    </alepo-core:div>
                                    <alepo-core:div class="row">
                                        <input type="hidden" name="<portlet:namespace/>gatewayIdentifier" value="<%=GetterUtil.getString(pgconfig.getGatewayIdentifier()) %>" />
                                        <span class="<portlet:namespace/>gatewayIdentifier"><%=GetterUtil.getString(pgconfig.getGatewayIdentifier()) %></span>
                                    </alepo-core:div>
                               </alepo-core:div>
                               
								<alepo-core:div class="col-md-6 pb-2">
									<alepo-core:div class="row">
										<label>
											<liferay-ui:message key="PaymentGatewayConfig_ClientId"/>
										</label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<input type="text" size="30" maxlength="255" name="<portlet:namespace/>clientId" value="<%=GetterUtil.getString(pgconfig.getClientId())%>"/>
									</alepo-core:div>
								</alepo-core:div>
								
								<alepo-core:div class="col-md-6 pb-4">
									<alepo-core:div class="row">
										<label>
											<liferay-ui:message key="PaymentGatewayConfig_SecretKey"/>
										</label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<input type="text" size="30" maxlength="255" name="<portlet:namespace/>secretkey" value="<%=GetterUtil.getString(pgconfig.getSecretkey()) %>"/>
									</alepo-core:div>
								</alepo-core:div>
               		</alepo-core:div>
               </alepo-core:div> 
           </alepo-core:div>    
           <br/>
           <div id="hostedPanel">
                    <alepo-core:div class="taglib-search-iterator row px-3">
                             <alepo-core:div class="col-md-6 pb-2">
                                <div class="content-tab">
                                <alepo-core:div class="accordion" id="alepo-search-accordion">
	                                <alepo-core:div class="card">
	                                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse"  aria-expanded="true">	
	                                  	<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne" >
											<liferay-ui:message key="PaymentGatewayConfig_PaymentParameters"/>
										</a>
										<a href="#"onclick="return showHelp('paymentParam','parameters');">
                                        	<img src="/o/wintersky-theme/images/portlet/help.png" />
                                        </a>
									  </alepo-core:div>
	                                    <div style="padding: 10px 10px 0px;">
	                                        <table id="dynamicRuleTable" style="width:100%;" >
	                                            <thead>
	                                                <tr>
	                                                    <th>
	                                                        <liferay-ui:message key="PaymentGatewayConfig_ParametersName"/>
	                                                        <font color="red">*</font>
	                                                    </th>
	                                                    <th>
	                                                        <liferay-ui:message key="PaymentGatewayConfig_ParametersValue"/>
	                                                    </th>
	                                                    <th>
	                                                        <liferay-ui:message key="PaymentGatewayConfig_IsRequestParam"/>
	                                                    </th>
	                                                </tr>
	                                            </thead>
											<% 	if(pgParams.size() > 0) 
												{ 
													for(int i = 1; i <= pgParams.size(); i++) {
											%>
														<tr class='dynamicRuleRow'>
															<td valign="top">
																<input type="text" maxlength="255" class="required" value="<%=GetterUtil.getString(pgParams.get(i-1).getParameterName()) %>" name="<portlet:namespace/>parameterName_<%=i %>" />
															</td>
															<td valign="top">
																<input type="text" maxlength="255" class="parameterValues" name="<portlet:namespace/>parameterValue_<%=i %>" value="<%=GetterUtil.getString(pgParams.get(i-1).getParameterValue()) %>"  />
															</td>
															<td align="center" valign="top">
																<input type="checkbox" class="parameterValues" name="<portlet:namespace/>requestParam_<%=i %>" value="true" <%=pgParams.get(i-1).isRequestParam()?"checked=checked":"" %> />
															</td>
															<td valign='top'>
																<i class="fa-solid fa-circle-plus" onclick="addNewRow()"></i>
															</td>
															<td valign='top'>
																<i class="fa-solid fa-circle-minus" onclick="can_not_deleteNewRow(this);"></i>
															</td>
														</tr>
											<% 		}
	                                                parameterCounter = pgParams.size();
												} else {
											%>
													<tr class='dynamicRuleRow'>
														<td valign="top">
															<input type="text" maxlength="255" class="required" name="<portlet:namespace/>parameterName_<%=parameterCounter %>" />
														</td>
														<td valign="top">
															<input type="text" maxlength="255" class="parameterValues"  name="<portlet:namespace/>parameterValue_<%=parameterCounter %>" />
														</td>
														<td align="center" valign="top">
															<input type="checkbox" maxlength="255" class="parameterValues" value="true" <%=createMode?"checked=checked":"" %> name="<portlet:namespace/>requestParam_<%=parameterCounter %>" />
														</td>
														<td valign='top'>
															<i class="fa-solid fa-circle-plus" onclick="addNewRow()"></i>
														</td> 
														<td valign='top'>
															<i class="fa-solid fa-circle-minus" onclick="can_not_deleteNewRow(this);"></i>
														</td>
													</tr>	
											<% 	} %>
	                                        </table>
	                                        <input type="hidden" name="<portlet:namespace/>parameterCounter" value="<%=parameterCounter %>" />
	                                    </div>
                                    </alepo-core:div>
                                  </alepo-core:div>  
                                </div>
                                
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6 pb-2">
                                <div class="content-tab">
                                <alepo-core:div class="accordion" id="alepo-search-accordion">
	                                <alepo-core:div class="card">
	                                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse"  aria-expanded="true">	
	                                  	<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne">
											<liferay-ui:message key="PaymentGatewayConfig_HashCalculation"/>
										</a>
									  </alepo-core:div>
                                      <div style="padding: 10px 10px 0px;">
                                        <alepo-core:div class="taglib-search-iterator row px-4">
                                            <alepo-core:div class="col-md-12 pb-2">
                                                <alepo-core:div class="row">
													<label style="text-align:left;display:inline;vertical-align: top;">
														<input type="checkbox" id="<portlet:namespace/>hashEnabled" <%=pgconfig.getHashEnabled()?"checked=checked":"" %>  class="checkbox" />
														<input type="hidden" name="<portlet:namespace/>hashEnabled" value="<%=pgconfig.getHashEnabled() %>" />
														<liferay-ui:message key="PaymentGatewayConfig_EnableHash"/>
													</label>
												</alepo-core:div>
                                            </alepo-core:div>
                                        </alepo-core:div>
                                        <alepo-core:div class="taglib-search-iterator row px-4" style="margin-left: 20px;width: 90%;" id="hashCalculationPanel">
                                            <alepo-core:div class="col-md-12 pb-2">
                                                <alepo-core:div class="row">
                                                    <label style="text-align:left;">
                                                        <liferay-ui:message key="PaymentGatewayConfig_HashRequestKey"/>
                                                        <font color="red">*</font> 
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <input type="text" maxlength="150" class="required" name="<portlet:namespace/>hashRequestKey" value="<%=GetterUtil.getString(pgconfig.getHashRequestKey()) %>" size="30"/>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-2">
                                                <alepo-core:div class="row">
                                                    <input type="radio" name="<portlet:namespace/>hashCalculationType" class="hashMethod" id="hashParameterMethod" value="1" <%=createMode || pgconfig.getHashCalculationType()==1 ?"checked=checked":"" %> />
                                                    <label style="display:inline;vertical-align: top;">
														<liferay-ui:message key="PaymentGatewayConfig_UsingParameters"/>
													</label>
                                                    <a href="#" onclick="return showHelp('hashCalculation','parameters');">
														<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align: top;" />
													</a>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="hashMethodPanel col-md-12 pb-2" id="hashParameterMethodPanel">
                                                <alepo-core:div class="row">
                                                        <liferay-ui:message key="PaymentGatewayConfig_RequestHashParameters"/>
                                                        <font color="red">*</font><br/>
                                                 </alepo-core:div>
                                                 <alepo-core:div class="row">
															<textarea name="<portlet:namespace/>hashParamData" class="required"><%=GetterUtil.getString(pgconfig.getHashParamData()) %></textarea>
												</alepo-core:div>
                                            </alepo-core:div>
											
                                            <alepo-core:div class="col-md-12 pb-2">
                                                <alepo-core:div class="row">
                                                    <input type="radio" name="<portlet:namespace/>hashCalculationType" id="hashBeanshellMethod" class="hashMethod" <%= pgconfig.getHashCalculationType()==2 ?"checked=checked":"" %>  value="2" />
                                                    <label style="display:inline;vertical-align: top;">
														<liferay-ui:message key="PaymentGatewayConfig_UsingBeanShell"/>
													</label>
                                                    <a href="#" onclick="return showHelp('hashCalculation','beanshell');">
														<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align:top;" />
													</a>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-2">
                                                <alepo-core:div class="row">
                                                    <div id="hashBeanshellMethodPanel" style="display:none" class="hashMethodPanel">
                                                        <div>
                                                            <div>String hashValue = "";</div>
                                                            <div style="border:#ddd 1px solid; width:434px">
                                                                <textarea id="hashBeanshellField" name="<portlet:namespace/>hashBeanShell"><%=GetterUtil.getString(pgconfig.getHashBeanShell()) %></textarea>
                                                            </div>
                                                            <div>return hashValue;</div>
                                                        </div>
                                                    </div>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-2">
                                                <alepo-core:div class="row">
                                                    <label style="text-align:left;">
                                                        <liferay-ui:message key="PaymentGatewayConfig_HashEncryptAlgo"/>
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <select name="<portlet:namespace/>hashMethod">
                                                        <option value="">NONE</option>
                                                        <option value="MD5" <%=GetterUtil.getString(pgconfig.getHashMethod()).equalsIgnoreCase("MD5")?"selected=selected":"" %>>MD5</option>
                                                        <option value="SHA-1" <%=GetterUtil.getString(pgconfig.getHashMethod()).equalsIgnoreCase("SHA-1")?"selected=selected":"" %>>SHA-1</option>
                                                        <option value="SHA-256" <%=GetterUtil.getString(pgconfig.getHashMethod()).equalsIgnoreCase("SHA-256")?"selected=selected":"" %>>SHA-256</option>
                                                        <option value="SHA-384" <%=GetterUtil.getString(pgconfig.getHashMethod()).equalsIgnoreCase("SHA-384")?"selected=selected":"" %>>SHA-384</option>
                                                        <option value="SHA-512" <%=GetterUtil.getString(pgconfig.getHashMethod()).equalsIgnoreCase("SHA-512")?"selected=selected":"" %>>SHA-512</option>
                                                    </select>
                                               	</alepo-core:div>
                                            </alepo-core:div>
                                        </alepo-core:div>
                                    </div>
                                    </alepo-core:div>
                                   </alepo-core:div> 
                                </div>
                            </alepo-core:div>
                   </alepo-core:div>
                   
                   <alepo-core:div class="taglib-search-iterator col-md-12 px-4">
                   		<div class="content-tab">
                   			<alepo-core:div class="accordion" id="alepo-search-accordion">
	                                <alepo-core:div class="card mr-2">
	                                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse"  aria-expanded="true">	
	                                  	<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne" onclick="toggleParamBeanshell();return false;">
											<liferay-ui:message key="PaymentGatewayConfig_ParameterProcessingBeanshell"/>
										</a>
										<a href="#" onclick="return showHelp('additionParams','beanshell');">
                                        	<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align: top;" />
                                        </a>
									  </alepo-core:div>
                                    <div id="additionParamBeanshell" style="<%=StringUtils.isEmpty(pgconfig.getParametersBeanshell())?"display:none":"" %>">
                                        <div style="padding: 10px 10px 10px;">
                                            <div style="border:#ddd 1px solid">
                                                <textarea id="parametersBeanshell" name="<portlet:namespace/>parametersBeanshell"><%=GetterUtil.getString(pgconfig.getParametersBeanshell()) %></textarea>
                                            </div>
                                        </div>
                                    </div>
                             </alepo-core:div>   
                    	</alepo-core:div>
                    	</div>
                    </alepo-core:div>
                    
                   <alepo-core:div class="taglib-search-iterator row px-4">
                          <alepo-core:div class="col-md-6 pb-2">
                          	<div class="content-tab">
                          	<alepo-core:div class="accordion" id="alepo-search-accordion">
	                                <alepo-core:div class="card mr-2">
	                                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse"  aria-expanded="true">	
	                                  	<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne" >
											<liferay-ui:message key="PaymentGatewayConfig_ResponseValidation"/>
										</a>
									 </alepo-core:div>
		                                  <div style="padding: 10px 10px 0px;">
		                                        <table class="taglib-search-iterator" style="width:95%;">
		                                            <tr>
		                                                <td align="left" colspan="2">
															<label style="text-align:left;display:inline;vertical-align: top;">
																<input type="checkbox" id="<portlet:namespace/>responseValidationEnabled" <%=pgconfig.getResponseValidationEnabled()?"checked=checked":"" %>  class="checkbox" />
																<input type="hidden" name="<portlet:namespace/>responseValidationEnabled"  value="<%=pgconfig.getResponseValidationEnabled() %>" />
																<liferay-ui:message key="PaymentGatewayConfig_EnableResponseValidation"/>
															</label>
														</td>
		                                            </tr>
		                                        </table>
		                                        <div class="responseValidationPanel">
		                                            <table class="taglib-search-iterator" style="margin-left: 20px; width: 95%">
														<tr>
															<td colspan='2'>
																<input type="radio" name="<portlet:namespace/>responseValidationType" class="respValidateMethod" id="respValParameterMethod"  value="1" <%=createMode || pgconfig.getResponseValidationType()==1 ?"checked=checked":"" %> />
																<label style="display:inline;vertical-align: top;">
																	<liferay-ui:message key="PaymentGatewayConfig_ResponseValidationParameters"/>
																</label>
															</td>
														</tr>
		                                                <tr>
		                                                    <td colspan='2'>
		                                                        <table class="taglib-search-iterator responseValidationDataPanel" id="respValParameterMethodPanel" style="padding:5px 0 0 20px; width: 90%">
																	<tr>
																		<th width="30%"></th>
																		<th width="70%"></th>
																	</tr>
																	<tr>
																		<td>
																			<label>
																				<liferay-ui:message key="PaymentGatewayConfig_ResponseHashKey"/>
																				<font color="red">*</font>
																			</label>
																		</td>
																		<td>
																			<input type="text" maxlength="150" class="required" name="<portlet:namespace/>responseHashKey" value="<%=GetterUtil.getString(pgconfig.getResponseHashKey()) %>" size="30"/>
																		</td>
																	</tr>
																	<tr>
																		<td>
																			<label>
																				<liferay-ui:message key="PaymentGatewayConfig_ResponseHashCalcuation"/>
																				<font color="red">*</font>
																				<a href="#" onclick="return showHelp('hashCalculation','parameters');">
																					<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align: top;" />
																				</a>
																			</label>
																		</td>
																		<td>
																			<div>
																				<textarea class="required" style="width: 90%;" name="<portlet:namespace/>responseHashParameters"><%=GetterUtil.getString(pgconfig.getResponseHashParameters()) %></textarea>
																			</div>
																		</td>
																	</tr>
																	<tr>
																		<td>
																			<label>
																				<liferay-ui:message key="PaymentGatewayConfig_HashEncryptAlgo"/>
																			</label>
																		</td>
																		<td>
																			<select name="<portlet:namespace/>responseHashMethod">
																				<option value="">NONE</option>
																				<option value="MD5" <%=GetterUtil.getString(pgconfig.getResponseHashMethod()).equalsIgnoreCase("MD5")?"selected=selected":"" %>>MD5</option>
																				<option value="SHA-1" <%=GetterUtil.getString(pgconfig.getResponseHashMethod()).equalsIgnoreCase("SHA-1")?"selected=selected":"" %>>SHA-1</option>
																				<option value="SHA-256" <%=GetterUtil.getString(pgconfig.getResponseHashMethod()).equalsIgnoreCase("SHA-256")?"selected=selected":"" %>>SHA-256</option>
																				<option value="SHA-384" <%=GetterUtil.getString(pgconfig.getResponseHashMethod()).equalsIgnoreCase("SHA-384")?"selected=selected":"" %>>SHA-384</option>
																				<option value="SHA-512" <%=GetterUtil.getString(pgconfig.getResponseHashMethod()).equalsIgnoreCase("SHA-512")?"selected=selected":"" %>>SHA-512</option>
																			</select>
																		</td>
																	</tr>
																</table>
		                                                    </td>
		                                                </tr>
														<tr>
															<td colspan='2'>
																<input type="radio" name="<portlet:namespace/>responseValidationType" class="respValidateMethod" id="respValBeanshellMethod"  <%= pgconfig.getResponseValidationType()==2 ?"checked=checked":"" %>  value="2" />
																<label style="display:inline;vertical-align: top;">
																	<liferay-ui:message key="PaymentGatewayConfig_UsingBeanShell"/>
																</label>
																<a href="#" onclick="return showHelp('hashCalculation','beanshell');">
																	<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align: top;" />
																</a>
															</td>
														</tr>
														<tr>
															<td colspan='2'>
																<div id="respValBeanshellMethodPanel" class="responseValidationDataPanel">
																	<div>boolean isValidResponse = true;</div>
																	<div style="border:#ddd 1px solid; width:90%">
																		<textarea id="validationBeanshellField" name="<portlet:namespace/>responseBeanShell"><%=GetterUtil.getString(pgconfig.getResponseBeanShell()) %></textarea>
																	</div>
																	<div>return isValidResponse;</div>
																</div>
															</td>
														</tr>
														<tr>
															<td colspan="2">
																<label style="text-align:left;">
																	<input type="radio" name="<portlet:namespace/>responseValidationType" class="respValidateMethod" id="respValGetURLMethod" value="3" <%=createMode || pgconfig.getResponseValidationType() == 3 ?"checked=checked":"" %> />
																	<liferay-ui:message key="PaymentGatewayConfig_USING_Transaction_URL"/>
																</label>
															</td>
														</tr>
														<tr>
															<td align="left" colspan="2">
																<div id="respValGetURLMethodPanel" class="responseValidationDataPanel" style="padding:5px 0 0 20px;">
																	<table class="taglib-search-iterator" style="width:90%;">
																		<tr>
																			<td align="left">
																				<label>
																					<liferay-ui:message key="PaymentGatewayConfig_Get_Transaction_Data_URL"/>
																					<font color="red">*</font>  
																				</label>
																			</td>
																			<td align="left">
																				<input type="text" class="required" name="<portlet:namespace/>responseValidationURL" value="<%=GetterUtil.getString(pgconfig.getResponseValidationURL())%>" size="40"/>
																			</td>
																		</tr>
																		<tr>
																			<td align="left">
																				<label>
																					<liferay-ui:message key="PaymentGatewayConfig_Get_Request_URL_Parameter"/><font color="red">*</font>
																				</label>
																			</td>
																			<td align="left">
																				<textarea class="required" name="<portlet:namespace/>responseValidURLParameters"><%=GetterUtil.getString(pgconfig.getResponseValidURLParameters())%></textarea>
																			</td>
																		</tr>
																		<tr>
																			<td align="left">
																				<label>
																					<liferay-ui:message key="PaymentGatewayConfig_ResponseHashKey"/><font color="red">*</font>
																				</label>
																			</td>
																			<td align="left">
																				<input type="text" maxlength="150" class="required" name="<portlet:namespace/>responseValidHashKey" value="<%=GetterUtil.getString(pgconfig.getResponseValidHashKey())%>" size="30"/>
																			</td>
																		</tr>
																		<tr>
																			<td align="left">
																				<label>
																					<liferay-ui:message key="PaymentGatewayConfig_ResponseHashCalcuation"/><font color="red">*</font>
																					<a href="#" onclick="return showHelp('hashCalculation','parameters');">
																						<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align: top;" />
																					</a>
																				</label>	
																			</td>
																			<td>
																				<div><textarea class="required" name="<portlet:namespace/>responseValidHashParameters"><%=GetterUtil.getString(pgconfig.getResponseValidHashParameters())%></textarea></div>
																			</td>
																		</tr>
																		<tr>
																			<td align="left">
																				<label>
																					<liferay-ui:message key="PaymentGatewayConfig_Encrypt_Hash_Value"/>
																				</label>
																			</td>
																			<td align="left">    
																				<select name="<portlet:namespace/>responseValidHashMethod">
																					<option value="">NONE</option>
																					<option value="MD5" <%=GetterUtil.getString(pgconfig.getResponseValidHashMethod()).equalsIgnoreCase("MD5")?"selected=selected":"" %>>MD5</option>
																					<option value="SHA-1" <%=GetterUtil.getString(pgconfig.getResponseValidHashMethod()).equalsIgnoreCase("SHA-1")?"selected=selected":"" %>>SHA-1</option>
																					<option value="SHA-256" <%=GetterUtil.getString(pgconfig.getResponseValidHashMethod()).equalsIgnoreCase("SHA-256")?"selected=selected":"" %>>SHA-256</option>
																					<option value="SHA-384" <%=GetterUtil.getString(pgconfig.getResponseValidHashMethod()).equalsIgnoreCase("SHA-384")?"selected=selected":"" %>>SHA-384</option>
																					<option value="SHA-512" <%=GetterUtil.getString(pgconfig.getResponseValidHashMethod()).equalsIgnoreCase("SHA-512")?"selected=selected":"" %>>SHA-512</option>
																				</select>
																			</td>
																		</tr>
																		<tr>
																			<td align="left" colspan="2">
																				<label style="text-align:left;">
																					<liferay-ui:message key="PaymentGatewayConfig_Get_URL_Other_Parameters"/>
																				</label>
																			</td>
																		</tr>
																		<tr>
																			<td align="left">
																				<label>
																					<liferay-ui:message key="PaymentGatewayConfig_Other_Parameters"/>
																					<a href="#" onclick="return showHelp('hashCalculation','parameters');">
																						<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align: top;" />
																					</a>
																				</label>	
																			</td>
																			<td>
																				<div>
																					<textarea name="<portlet:namespace/>responseValidOtherParameters"><%=GetterUtil.getString(pgconfig.getResponseValidOtherParameters())%></textarea>
																				</div>
																			</td>
																		</tr>
																	</table>
																</div>
															</td>
														</tr>
		                                            </table>
		                                        </div>
		                               		</div> 
		                         </alepo-core:div>      	
		                   </alepo-core:div>
		                  </div> 
		              </alepo-core:div>
      

                      <alepo-core:div class="col-md-6 pb-2">
                      	 <div class="content-tab">
                               	<alepo-core:div class="accordion" id="alepo-search-accordion">
	                                <alepo-core:div class="card">
	                                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse"  aria-expanded="true">	
	                                  	<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne" >
											<liferay-ui:message key="PaymentGatewayConfig_ResponseProcessing"/>
										</a>
									 </alepo-core:div>
                                     <div style="padding: 10px 10px 0px;">
                                        <alepo-core:div class="taglib-search-iterator row px-4">
                                            <alepo-core:div class="col-md-12 pb-4">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <liferay-ui:message key="PaymentGatewayConfig_StatusCodeKey"/>
                                                        <font color="red">*</font> 
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <input type="text" maxlength="150" name="<portlet:namespace/>responseStatusKey" class="required"  value="<%=GetterUtil.getString(pgconfig.getResponseStatusKey()) %>" size="30"/>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-4">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <liferay-ui:message key="PaymentGatewayConfig_SuccessCodes"/>
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <input type="text" maxlength="150" name="<portlet:namespace/>responseSuccessCodes"  value="<%=GetterUtil.getString(pgconfig.getResponseSuccessCodes()) %>" size="30"/>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-4">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <liferay-ui:message key="PaymentGatewayConfig_CancelledCodes"/>
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <input type="text" maxlength="150"   name="<portlet:namespace/>responseCancelCodes" value="<%=GetterUtil.getString(pgconfig.getResponseCancelCodes()) %>" size="30"/>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-4">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <liferay-ui:message key="PaymentGatewayConfig_PendingCodes"/>
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <input type="text" maxlength="150" name="<portlet:namespace/>responsePendingCodes" value="<%=GetterUtil.getString(pgconfig.getResponsePendingCodes()) %>" size="30"/>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-4">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <liferay-ui:message key="PaymentGatewayConfig_PostAmountOperations"/>
                                                        <font color="red">*</font> 
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <select name="<portlet:namespace/>hostedPostPaymentOperation" class="required">
                                                        <option value=""><liferay-ui:message key="SELECT"/></option>
                                                    <% 	for(Map.Entry<String,String> operation :operationsSupported.entrySet()){ %>
															<option value="<%=operation.getKey() %>" <%=GetterUtil.getString(pgconfig.getHostedPostPaymentOperation()).equalsIgnoreCase(operation.getKey())?"selected=selected":"" %>><%=operation.getValue() %></option>
                                                    <% 	} %>
                                                    </select>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-4">
                                                <alepo-core:div class="row">
                                                	<input type="checkbox" id="<portlet:namespace/>skipReturedURLValidation" class="checkbox" <%=pgconfig.isSkipReturedURLValidation()?"checked=checked":"" %> />
                                                    <input type="hidden" name="<portlet:namespace/>skipReturedURLValidation" value="<%=pgconfig.isSkipReturedURLValidation() %>" />
                                                    <label>
                                                        <liferay-ui:message key="PaymentGatewayConfig_skipReturedURLValidation"/>
                                                    </label>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-4">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <liferay-ui:message key="PaymentGatewayConfig_PaymentSuccessNotifications"/>
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <select name="<portlet:namespace/>paymentSuccessNotifications" multiple="multiple" class="mulsel-ht">
                                                        <option value=""><liferay-ui:message key="SELECT"/></option>
                                                    <%	if(eventNames != null) 
														{
															for(Object eventObj :eventNames)
															{
																Event event = (Event)eventObj;
                                                    %>
																<option value="<%=event.getEventname()%>" <%=gatewaySuccessNotifications.contains(event.getEventname())? "selected=selected":"" %>><%=event.getEventname()%></option>
                                                    <%		}
														} 	%>
                                                    </select>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-4">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <liferay-ui:message key="PaymentGatewayConfig_PaymentFailedNotifications"/>
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <select name="<portlet:namespace/>paymentFailedNotifications" multiple="multiple" class="mulsel-ht">
                                                        <option value=""><liferay-ui:message key="SELECT"/></option>
                                                    <%	if(eventNames != null) 
														{
															for(Object eventObj : eventNames)
															{
																Event event = (Event)eventObj;
                                                    %>
																<option value="<%=event.getEventname()%>" <%=gatewayFailedNotifications.contains(event.getEventname())?"selected=selected":"" %>><%=event.getEventname()%></option>
                                                    <%		}
														} 	%>
                                                    </select>
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-4">
                                            	<alepo-core:div class="row">
                                            	</alepo-core:div>
                                            </alepo-core:div>
                                            <alepo-core:div class="col-md-12 pb-4">
                                            	<alepo-core:div class="row">
                                            	</alepo-core:div>
                                            </alepo-core:div>
                                        </alepo-core:div>
                                    </div>
                                </alepo-core:div>
                             </alepo-core:div>
                            </div> 
                          </alepo-core:div>      
                        </alepo-core:div>

						<div class="content-tab px-4">
                          	<alepo-core:div class="accordion" id="alepo-search-accordion">
	                                <alepo-core:div class="card mr-2">
	                                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse"  aria-expanded="true">	
	                                  	<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne" >
											<liferay-ui:message key="PaymentGatewayConfig_RetryProcessing"/>
										</a>
									 </alepo-core:div>						
                                    <div style="padding: 10px 10px 0px;">
                                        <alepo-core:div class="taglib-search-iterator row px-4">
                                           <alepo-core:div class="col-md-12 pb-2">
                                                <alepo-core:div class="row">
													<label style="text-align:left;display:inline;vertical-align: top;">
														<input type="checkbox" id="<portlet:namespace/>retryProcessingEnabled" <%=pgconfig.getRetryProcessingEnabled()?"checked=checked":"" %>  class="checkbox" />
														<input type="hidden" name="<portlet:namespace/>retryProcessingEnabled" value="<%=pgconfig.getRetryProcessingEnabled() %>" />
														<liferay-ui:message key="PaymentGatewayConfig_EnableRetryProcessing"/>
													</label>
												</alepo-core:div>
                                            </alepo-core:div>
                                        </alepo-core:div>
                                        <alepo-core:div id="pendingTransactionPanel" class="taglib-search-iterator row px-4">
                                            	<alepo-core:div class="col-md-6 pb-2" style="border-right:1px solid #b3c6c4">
                                                    <table class="taglib-search-iterator row px-4">
                                                        <alepo-core:div class="col-md-12 pb-2">
                                                            <alepo-core:div class="row">
                                                                <label>
                                                                    <liferay-ui:message key="PaymentGatewayConfig_QueryURL"/>
                                                                    <font color="red">*</font>
                                                                </label>
                                                            </alepo-core:div>
                                                            <alepo-core:div class="row">
                                                                <input type="text" maxlength="150" class="required" name="<portlet:namespace/>retryQueryURL" value="<%=GetterUtil.getString(pgconfig.getRetryQueryURL()) %>" size="30"/>
                                                            </alepo-core:div>
                                                        </alepo-core:div>
                                                        <alepo-core:div class="col-md-12 pb-2">
                                                            <alepo-core:div class="row">
                                                                <label>
                                                                    <liferay-ui:message key="PaymentGatewayConfig_RequestType"/>
                                                                </label>
                                                            </alepo-core:div>
                                                            <alepo-core:div class="row">
                                                                <select name="<portlet:namespace/>retryRequestType">
                                                                    <option value="get" <%=GetterUtil.getString(pgconfig.getRetryRequestType()).equalsIgnoreCase("GET")?"selected=selected":"" %>>GET</option>
                                                                    <option value="post" <%=GetterUtil.getString(pgconfig.getRetryRequestType()).equalsIgnoreCase("POST")?"selected=selected":"" %>>POST</option>
                                                                </select>
                                                            </alepo-core:div>
                                                        </alepo-core:div>
                                                        <alepo-core:div class="col-md-12 pb-2">
                                                            <alepo-core:div class="row">
                                                                <label>
                                                                    <liferay-ui:message key="PaymentGatewayConfig_ResponseType"/>
                                                                </label>
                                                            </alepo-core:div>
                                                            <alepo-core:div class="row">
                                                                <select name="<portlet:namespace/>retryResponseType">
                                                                    <option value="json" <%=GetterUtil.getString(pgconfig.getRetryResponseType()).equalsIgnoreCase("JSON")?"selected=selected":"" %>>JSON</option>
                                                                    <option value="xml" <%=GetterUtil.getString(pgconfig.getRetryResponseType()).equalsIgnoreCase("XML")?"selected=selected":"" %>>XML</option>
                                                                </select>
                                                            </alepo-core:div>
                                                        </alepo-core:div>
                                                        <alepo-core:div class="col-md-12 pb-2">
                                                            <alepo-core:div class="row">
                                                                <label>
                                                                    <liferay-ui:message key="PaymentGatewayConfig_ResponseCodeParsing"/>
                                                                    <font color="red">*</font>
                                                                </label>
                                                            </alepo-core:div>
                                                            <alepo-core:div class="row">
                                                                <input type="text" maxlength="150" class="required"  name="<portlet:namespace/>responseCodeStructure" value="<%=GetterUtil.getString(pgconfig.getResponseCodeStructure()) %>" size="30"/>
                                                            </alepo-core:div>
                                                        </alepo-core:div>
                                                        <alepo-core:div class="col-md-12 pb-2">
                                                            <alepo-core:div class="row">
                                                                <label>
                                                                    <liferay-ui:message key="PaymentGatewayConfig_ResponseMessageParsing"/>
                                                                    <font color="red">*</font> 
                                                                </label>
                                                            </alepo-core:div>
                                                            <alepo-core:div class="row">
                                                                <input type="text" maxlength="150" class="required"  name="<portlet:namespace/>responseMessageStructure" value="<%=GetterUtil.getString(pgconfig.getResponseMessageStructure()) %>" size="30"/>
                                                            </alepo-core:div>
                                                        </alepo-core:div>
                                                        <alepo-core:div class="col-md-12 pb-2">
                                                            <alepo-core:div class="row">
                                                                <label>
                                                                    <liferay-ui:message key="PaymentGatewayConfig_RetryInterval"/>
                                                                    <font color="red">*</font>
                                                                </label>
                                                            </alepo-core:div>
                                                            <alepo-core:div class="row">
                                                                <input type="text" readonly="readonly" name="<portlet:namespace/>cronTextDescription" value="<%=GetterUtil.getString(pgconfig.getCronTextDescription()) %>" size="20"/>
                                                                <input type="button" class="btn btn-primary" value="Build" onclick="return viewBuildPopup('<%=cronBuildRenderURL%>')" />
                                                                <input type="hidden" class="required" name="<portlet:namespace/>cronText" value="<%=GetterUtil.getString(pgconfig.getCronText()) %>"/>
                                                            </alepo-core:div>
                                                        </alepo-core:div>
                                                        <alepo-core:div class="col-md-12 pb-2">
                                                            <alepo-core:div class="row">
                                                                <label>
                                                                    <liferay-ui:message key="PaymentGatewayConfig_NumberOfRetries"/>
                                                                    <font color="red">*</font> 
                                                                </label>
                                                            </alepo-core:div>
                                                            <alepo-core:div class="row">
                                                                <input type="text" maxlength="10" class="required digits"  name="<portlet:namespace/>numberOfRetries"  value="<%=pgconfig.getNumberOfRetries()==0?"":pgconfig.getNumberOfRetries()+"" %>" size="10"/>
                                                            </alepo-core:div>
                                                        </alepo-core:div>
                                                    </table>
                                                </alepo-core:div>
                                                <alepo-core:div class="col-md-6 pb-2">
                                                    <alepo-core:div class="taglib-search-iterator row px-4">
                                                        <alepo-core:div class="col-md-12 pb-2">
															<alepo-core:div class="row">
																<label style="text-align:left;display:inline;vertical-align: top;">
																	<input type="checkbox" id="<portlet:namespace/>queryHashEnabled" <%=pgconfig.getQueryHashEnabled()?"checked=checked":"" %>  class="checkbox" />
																	<input type="hidden" name="<portlet:namespace/>queryHashEnabled" value="<%=pgconfig.getQueryHashEnabled() %>" />
																	<liferay-ui:message key="PaymentGatewayConfig_EnableHashRequery"/>
																</label>
															</alepo-core:div>
														</alepo-core:div>
                                                    </alepo-core:div>
                                                    <alepo-core:div class="taglib-search-iterator row px-4" id="queryHashPanel">
														
                                                        <alepo-core:div class="col-md-12 pb-2">
															<alepo-core:div class="row">
																<label>
																	<liferay-ui:message key="PaymentGatewayConfig_HashRequestKey"/>
																	<font color="red">*</font> 
																</label>
															</alepo-core:div>
															<alepo-core:div class="row">
																<input type="text" maxlength="150" class="required" name="<portlet:namespace/>queryHashRequestKey" value="<%=GetterUtil.getString(pgconfig.getQueryHashRequestKey()) %>" size="30"/>
															</alepo-core:div>
														</alepo-core:div>
														
                                                        <alepo-core:div class="col-md-12 pb-2">
															<alepo-core:div class="row">
																<input type="radio" name="<portlet:namespace/>queryHashCalculationType" class="queryHashCalculationType" id="queryHashCalculationTypeParam" value="1" <%=createMode || pgconfig.getQueryHashCalculationType()==1 ?"checked=checked":"" %> />
															</alepo-core:div>
															<alepo-core:div class="row">
																<label style="display:inline;vertical-align: top;">
																	<liferay-ui:message key="PaymentGatewayConfig_UsingParameters"/>
																</label>
																<a href="#" onclick="return showHelp('hashCalculation','parameters');">
																	<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align: top;" />
																</a>
															</alepo-core:div>
														</alepo-core:div>
														
														<alepo-core:div id="queryHashCalculationTypeParamPanel" class="queryHashCalculationPanel col-md-12 pb-2">
															<alepo-core:div class="row">
																	<liferay-ui:message key="PaymentGatewayConfig_queryHashCalcuationParameters"/>
																	<font color="red">*</font>
															</alepo-core:div>
															<alepo-core:div class="row">		
																	<textarea class="required" name="<portlet:namespace/>queryHashParamData"><%=GetterUtil.getString(pgconfig.getQueryHashParamData())%></textarea>
															</alepo-core:div>
														</alepo-core:div>
														
                                                        <alepo-core:div class="col-md-12 pb-2">
															<alepo-core:div class="row">
																<input type="radio" name="<portlet:namespace/>queryHashCalculationType" class="queryHashCalculationType" id="queryHashCalculationTypeBeanShell" <%=pgconfig.getQueryHashCalculationType()== 2 ? "checked=checked" : ""%>  value="2" />
																<label style="display:inline;vertical-align: top;">
																	<liferay-ui:message key="PaymentGatewayConfig_UsingBeanShell"/>
																</label>
																<a href="#" onclick="return showHelp('hashCalculation','beanshell');">
																	<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align: top;"/>
																</a>
															</alepo-core:div>
														</alepo-core:div>
														
														<alepo-core:div class="col-md-12 pb-2 px-0">
																<div id="queryHashCalculationTypeBeanShellPanel"  class="queryHashCalculationPanel">
																	<div>
																		<div>String hashValue = "";</div>
																		<div style="border:#ddd 1px solid; width:90%">
																			<textarea id="queryHashBeanshellField" name="<portlet:namespace/>queryHashBeanShell"><%=GetterUtil.getString(pgconfig.getQueryHashBeanShell()) %></textarea>
																		</div>
																		<div>return hashValue;</div>
																	</div>
																</div>
														</alepo-core:div>
                                                        <alepo-core:div class="col-md-12 pb-2">
                                                            <alepo-core:div class="row">
                                                                <label>
                                                                    <liferay-ui:message key="PaymentGatewayConfig_HashEncryptAlgo"/>
                                                                </label>
                                                           	</alepo-core:div>
                                                            <alepo-core:div class="row">
                                                                <select name="<portlet:namespace/>queryHashMethod">
                                                                    <option value="">NONE</option>
                                                                    <option value="MD5" <%=GetterUtil.getString(pgconfig.getQueryHashMethod()).equalsIgnoreCase("MD5")?"selected=selected":"" %>>MD5</option>
                                                                    <option value="SHA-1" <%=GetterUtil.getString(pgconfig.getQueryHashMethod()).equalsIgnoreCase("SHA-1")?"selected=selected":"" %>>SHA-1</option>
                                                                    <option value="SHA-256" <%=GetterUtil.getString(pgconfig.getQueryHashMethod()).equalsIgnoreCase("SHA-256")?"selected=selected":"" %>>SHA-256</option>
                                                                    <option value="SHA-384" <%=GetterUtil.getString(pgconfig.getQueryHashMethod()).equalsIgnoreCase("SHA-384")?"selected=selected":"" %>>SHA-384</option>
                                                                    <option value="SHA-512" <%=GetterUtil.getString(pgconfig.getQueryHashMethod()).equalsIgnoreCase("SHA-512")?"selected=selected":"" %>>SHA-512</option>
                                                                </select>
                                                            </alepo-core:div>
                                                        </alepo-core:div>
                                                        
                                                        <alepo-core:div class="col-md-12 pb-2">
                                                           <alepo-core:div class="row">
                                                           		<input type="checkbox" id="<portlet:namespace/>queryHashInHeader" <%=pgconfig.getQueryHashInHeader()?"checked=checked":"" %>  class="checkbox" />
                                                                <input type="hidden" name="<portlet:namespace/>queryHashInHeader"  value="<%=pgconfig.getQueryHashInHeader() %>" />
                                                                <label>
                                                                    <liferay-ui:message key="PAYMENTGATEWAYCONFIG_SEND_HASH_KEY_IN_HEADERS"/>
                                                                </label>
                                                            </alepo-core:div>    
                                                        </alepo-core:div>
                                                </alepo-core:div>
                                        </alepo-core:div>
                                       </alepo-core:div>
                                    </div>
                            </alepo-core:div>    
                    </alepo-core:div>
                  </div> 
                </div>   
                <div id="server2serverPanel">
                	 <div class="content-tab px-4">
                          	<alepo-core:div class="accordion" id="alepo-search-accordion">
	                                <alepo-core:div class="card mr-2">
	                                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse"  aria-expanded="true">	
	                                  	<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne" >
											<liferay-ui:message key="PaymentGatewayConfig_S2SProcessing"/>
										</a>
									 </alepo-core:div>
                                    <div style="padding: 10px 10px 0px;">
										<alepo-core:div class="taglib-search-iterator row px-4">
											<alepo-core:div class="col-md-6 pb-2">
												<alepo-core:div class="row">
													<label style="display:inline;vertical-align: top;">
														<liferay-ui:message key="PaymentGatewayConfig_S2SBeanshell"/>
													</label>
													<a href="#" onclick="return showHelp('s2sbeanshell','beanshell');">
														<img src="/o/wintersky-theme/images/portlet/help.png" align="top" style="vertical-align: top;"/>
													</a>
												</alepo-core:div>
											</alepo-core:div>
											<alepo-core:div class="col-md-12 pb-2">
												<alepo-core:div>
														<div>S2STransactionResponse response = new S2STransactionResponse(FAILED,"-1","Payment Failed");</div>
														<div style="border:#ddd 1px solid">
															<textarea id="s2sBeanshell" name="<portlet:namespace/>s2sBeanShell"><%=GetterUtil.getString(pgconfig.getS2sBeanShell()) %></textarea>
														</div>
														<div>return response;</div>
												</alepo-core:div>
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2">
												<alepo-core:div class="row">
													<label>
														<liferay-ui:message key="PaymentGatewayConfig_PostAmountOperations"/>
														<font color="red">*</font>
													</label>
												</alepo-core:div>
												<alepo-core:div class="row">
													<select name="<portlet:namespace/>s2sPostAmountOperation" class="required">
														<option value=""><liferay-ui:message key="SELECT"/></option>
													<% 	for(Map.Entry<String, String> operation : operationsSupported.entrySet()) { %>
															<option value="<%=operation.getKey() %>" <%=GetterUtil.getString(pgconfig.getS2sPostAmountOperation()).equalsIgnoreCase(operation.getKey())?"selected=selected":"" %>><%=operation.getValue() %></option>
													<% 	} %>
													</select>
												</alepo-core:div>
											</alepo-core:div>	
											<alepo-core:div class="col-md-6 pb-2">	
												<alepo-core:div class="row">
													<label>
														<liferay-ui:message key="PaymentGatewayConfig_PaymentSuccessNotifications"/>
													</label>
												</alepo-core:div>
												<alepo-core:div class="row">
													<select name="<portlet:namespace/>paymentSuccessNotifications" multiple="multiple" class="mulsel-ht">
														<option value=""><liferay-ui:message key="SELECT"/></option>
													<%	if(eventNames != null)
														{
															for(Object eventObj : eventNames)
															{
																Event event = (Event)eventObj;
													%>
																<option value="<%=event.getEventname()%>" <%=gatewaySuccessNotifications.contains(event.getEventname())? "selected=selected":"" %>><%=event.getEventname()%></option>
													<%		}
														} %>
													</select>
												</alepo-core:div>
											</alepo-core:div>	
											<alepo-core:div class="col-md-6 pb-2">
												<alepo-core:div class="row">
													<label>
														<liferay-ui:message key="PaymentGatewayConfig_PaymentFailedNotifications"/>
													</label>
												</alepo-core:div>
												<alepo-core:div class="row">
													<select name="<portlet:namespace/>paymentFailedNotifications" multiple="multiple" class="mulsel-ht">
														<option value=""><liferay-ui:message key="SELECT"/></option>
													<%	if(eventNames != null)
														{
															for(Object eventObj : eventNames)
															{
																Event event = (Event)eventObj;
													%>
																<option value="<%=event.getEventname()%>" <%=gatewayFailedNotifications.contains(event.getEventname())?"selected=selected":"" %>><%=event.getEventname()%></option>
													<%		}
														}	%>
													</select>
												</alepo-core:div>
											</alepo-core:div>
										</alepo-core:div>
									</div>
							</alepo-core:div>	
						</alepo-core:div>
					</div>	
                </div>

                <input type="hidden" name="<portlet:namespace/>gatewayIndex" value="<%=pgconfig.getGatewayIndex() %>" />
                <input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="gatewayName" /> 
                <div class="actions alepo-card-footer p-3 mx-2">
                    <button type="submit" class="save-button" onclick="commitData()"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE"/>
					</button>    
                    <button id="cancel-button" type="button" class="cancel" onclick="back()"><i class="fa-solid fa-arrow-left btn-outline-icon"></i><liferay-ui:message key="BACK"/>
					</button> 
                </div>
            </div>
    </form>

</alepo-core:div>
</div>
<style type="text/css">
	
    #dynamicRuleTable th{
    	padding:0 4px;
    }
    #dynamicRuleTable label.error br{
    	display:none;
    }
</style>
<script type="text/javascript">
	$(document).ready(function() 
    {
    	makeAjaxSubmit('alepo-paymentgateway-form', <%=createMode?"true":"false"%>, <%=createMode?"true":"false"%>);  
    	$("select[multiple]").multiSelect({oneOrMoreSelected: '*', showTooltip:true});
    	makeGatewayForm('<portlet:namespace/>','<%=sysconfigURL%>'); 
    	$(document).ajaxComplete(function(e, jqXHR, options) {
			editor1.refresh();
			editor2.refresh();
			editor3.refresh();
			editor4.refresh();
			editor5.refresh();
			$(e.currentTarget).unbind('ajaxComplete'); 
		});  	
    });
    function showHelp(category, type)
    {
    	var data = {"category":category, "helptype":type};
    	popupWithData('<liferay-ui:message key="PaymentGatewayConfig_HelpHeading"/>', '<%=renderURL.toString()%>','500','500','',data);
    	return false;
    }    
	function addNewRow(){
		if(<%=pgParams.size()%> > 0) {
			<%for(int i = 1; i <= pgParams.size(); i++) {%>
				var checkedVariable="<%=pgParams.get(i-1).isRequestParam()?"checked=checked":"" %>";
			<%}%>	
				var currentRow=$("#dynamicRuleTable tr.dynamicRuleRow").length;
				currentRow=currentRow+1;	
				var nameSpaceVariable = "<portlet:namespace/>parameterName_"+ currentRow;
				var nameSpaceVariableValue = "<portlet:namespace/>parameterValue_"+ currentRow;
				var nameSpaceVariableReqParam = "<portlet:namespace/>requestParam_"+ currentRow;
				var rowTemplate = "<tr class='dynamicRuleRow'>"
									+"<td valign='top'><input type='text' maxlength='255' class='required form-control' name="+nameSpaceVariable+" /></td>"
									+"<td valign='top'><input type='text' maxlength='255' class='parameterValues form-control' name="+nameSpaceVariableValue+" /></td>"
									+"<td align='center' valign='top'><input type='checkbox' class='parameterValues' name="+nameSpaceVariableReqParam+" value='true' "+checkedVariable+" /></td>"
									+"<td valign='top'><i class='fa-solid fa-circle-plus' onclick='addNewRow()'></i></td>"
									+"<td valign='top'><i class='fa-solid fa-circle-minus' onclick='deleteNewRow(this);'></i></td>";
									+"</tr>";
									
				$('#dynamicRuleTable').append(rowTemplate);		
				currentRow++;	
				var hiddenField = $("input[name='<portlet:namespace/>parameterCounter']");
		        var currentValue = parseInt(hiddenField.val());
		        hiddenField.val(currentValue + 1);
				
		}else{
			var currentRow=$("#dynamicRuleTable tr.dynamicRuleRow").length;
			var createModeVar="<%=createMode?"checked=checked":"" %>";
			currentRow=currentRow+1;	
			var nameSpaceVariable = "<portlet:namespace/>parameterName_"+ currentRow;
			var nameSpaceVariableValue = "<portlet:namespace/>parameterValue_"+ currentRow;
			var nameSpaceVariableReqParam = "<portlet:namespace/>requestParam_"+ currentRow;
			var rowTemplate = "<tr class='dynamicRuleRow'>"
								+"<td valign='top'><input type='text' maxlength='255' class='required form-control' name="+nameSpaceVariable+" /></td>"
								+"<td valign='top'><input type='text' maxlength='255' class='parameterValues form-control'  name="+nameSpaceVariableValue+" /></td>"
								+"<td align='center' valign='top'><input type='checkbox' class='parameterValues' name="+nameSpaceVariableReqParam+" value='true' "+createModeVar+" /></td>"
								+"<td valign='top'><i class='fa-solid fa-circle-plus' onclick='addNewRow()'></i></td>"
								+"<td valign='top'><i class='fa-solid fa-circle-minus' onclick='deleteNewRow(this);'></i></td>";
								+"</tr>";

			$('#dynamicRuleTable').append(rowTemplate);		
			currentRow++;
			var hiddenField = $("input[name='<portlet:namespace/>parameterCounter']");
	        var currentValue = parseInt(hiddenField.val());
	        hiddenField.val(currentValue + 1);
		}
	}	
	function deleteNewRow(row){
			var currentRows=$("#dynamicRuleTable tr.dynamicRuleRow").length;			
			var d = row.parentNode.parentNode.rowIndex;
			document.getElementById('dynamicRuleTable').deleteRow(d);
			var hiddenField = $("input[name='<portlet:namespace/>parameterCounter']");
	        var currentValue = parseInt(hiddenField.val());
	        if (currentValue > 0) {
	            hiddenField.val(currentValue - 1);
	        }

	}
		
	function can_not_deleteNewRow(){
		alert("You cannot remove this, because this is default setting");
				
	}
	function back(){
		location.href='<%=backURL.toString()%>';
	}
</script>