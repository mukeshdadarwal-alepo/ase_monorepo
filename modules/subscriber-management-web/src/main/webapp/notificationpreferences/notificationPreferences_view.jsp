<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@ include file="../init.jsp"%>
<%
    long timeStamp=new Date().getTime();
    String subscriberIndex=ParamUtil.getString(request, "userIndex");
    String[] eventTypesSupported = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","eventTypesSupported").split(",");
    String eventTypesString = String.join(",", eventTypesSupported)+ ",CAMPAIGN_PREFERENCES";
%>              
<link href="<%=ctxPath %>/360customerview/css/toggle-switch.css?t=<%=timeStamp %>" rel="stylesheet">
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/notificationpreferences/custom.js?<%=timeStamp %>"></script>
<alepo-core:div id="alepo-liferay-tabs">
    <liferay-ui:tabs names="<%=eventTypesString%>" refresh="false">
        <% for(String eventType:eventTypesSupported) { %>
            <liferay-ui:section>
               <%
					String queryToProcess = "select SELECT_CLAUSE from  event join eventtype on event.EVENTTYPE= eventtype.EVENTTYPEID left join UserNotificationPreferences on event.EVENTNAME = UserNotificationPreferences.EVENTNAME and  UserNotificationPreferences.USERINDEX="+subscriberIndex+" where isUpdatableByCustomer =1  and WHERE_CLAUSE";
					String tableIdentifier = "oTableUserNotificationPreferences_"+eventType;
					Map<String, String> map = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "NotificationCategories");
				    map.remove("");
					map.remove("All");
					
					PortletURL updatePreferencesURL =  PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE); 
				    updatePreferencesURL.setParameter("CMD","updateNotificationPreferences");   	
				    String pushVariables="appFilter=table.eventtype.TYPENAME:" +eventType;	
				%>
				<script type="text/javascript">
				
					var updatePreferencesURL = '';
					var subscriberIndex = '<%=subscriberIndex%>';
					jQuery(document).ready(function(){        
						 updatePreferencesURL = '<%=updatePreferencesURL%>';
						 subscriberIndex = '<%=subscriberIndex%>';		 		 
						 var parentEle = $("#oTableUserNotificationPreferences_<%=eventType%>-table .results-header input[name=check]").parent();
						 var checkALLSlider = '<label class="switch mb-3">';
						 checkALLSlider += '<input type="checkbox" name="check" onclick="toggleAll(this,\'<%=eventType%>\');">';
						 checkALLSlider += '<div class="slider round"></div></label>';
						 parentEle.html(checkALLSlider);         
				         validateSelectAll('<%=eventType%>');
				         
				         setTimeout(function() {
				             $('.chkbx-width').removeClass('sorting_asc');
				         }, 500);
					});	
					function validateSelectAll(eventType)
					{
						setTimeout(function(){ 
						var tableId = '#oTableUserNotificationPreferences_'+eventType+'-table';				
				       checkAllRev($(tableId),eventType+'');
						}, 	1000);		
					}
						
						function UpdateNotificationPreferences(eventType)
						{
							var subscriberIndex1 = '<%=subscriberIndex%>';			
							$('#processing_'+eventType).addClass('processing');				
							var eventsTodelete = '';
							var eventsToAdd= '';
							var  name = 'input[name='+eventType+'_deleteItem]';
							var formId = '#oTableUserNotificationPreferences_'+eventType+'-list';		  
							$(formId+' '+name).each(function (index) {
								console.log('aaa:',$(this).attr('isNotificationEnabled'));
								var eventName = $(this).val();
								if($(this).attr('isNotificationEnabled')=== 'false' && $(this).attr('checked'))
								{
								  eventsTodelete += eventName+",";
								}
								else if($(this).attr('isNotificationEnabled')=== 'true' && !$(this).attr('checked'))
								{
									eventsToAdd += eventName+",";
								}			  
							});
							if(eventsTodelete === '' && eventsToAdd === '')
							{
								alert('No change in notification preferences to update');
								$('#processing_'+eventType).removeClass('processing');					
								return;
							}	
						    var updateNotPreferencesURL =updatePreferencesURL+'&subscriberIndex='+subscriberIndex1+'&eventsTodelete='+eventsTodelete+'&eventsToAdd='+eventsToAdd;
						    executeUpdateRequest(updateNotPreferencesURL,formId,eventType);
						}
				
					function executeUpdateRequest(updatePreferencesURL,formId,eventType)
					{
						var searchIdentifier = '#oTableUserNotificationPreferences_'+eventType+'-search';	
						$.ajax({
								type: "POST",
								dataType: "json",
								url: updatePreferencesURL,				
								beforeSend: function(){						
								},
								success: function(json)
								{
									console.log(json);
									var msgString='<span class="response ';
									$('#processing_'+eventType).removeClass('processing');					
									if(json.statusCode == "0")
									{	
								         msgString +='portlet-msg-success"> ';
								         showSuccessAlert(formId, json.statusText);
									}
									else
									{			
										showErrorAlert(formId,json.statusText);				  	                
									} 
													
																	
									$(searchIdentifier+" .reset-button").click();
																							
								},
								error: function(data)
								{
									$('#processing_'+eventType).removeClass('processing');		
									showErrorAlert(formId,data.statusText);
													
								},				
							}); 
					}
					function toggleNotification(checkbox) {
				        var isChecked = checkbox.checked;
				        var isNotificationEnabled = isChecked ? 'true' : 'false';
				        checkbox.setAttribute('isNotificationEnabled', isNotificationEnabled);
				    }
					function toggleAll(obj,elementName) {
					    var isChecked = $('input[name=check]').prop('checked');
						$('input[type=checkbox][name="' + elementName + '_deleteItem"]').prop('checked', isChecked).each(function() {
							console.log('Name attribute value:', $(this).attr('name'));
							toggleNotification(this);
						});
					}
					
				</script>
				
				    <alepo-datatable:datatable tableIdentifier="<%=tableIdentifier%>"
					datatableColumns="
					checkbox,
					table.event.eventName,
					table.event.displayName,
					table.event.eventCategory,
					table.UserNotificationPreferences.USERINDEX"
					searchColumns="table.event.displayName,
					table.event.eventCategory"
					entityClass="<%=SubscriberNotificationPreferences.class.getName()%>"
					processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
					sAjaxSource="<%=cleanResourceURL.toString() %>"
					queryId="<%=queryToProcess%>"
					pushVariables="<%=pushVariables%>"
					languageKeyPrefix="UserNotificationPreferences"
					hiddenColumnsIndex="1,3,4" addVisible="false"  deleteVisible="false">
					<searchColumnCriterias columnName="table.event.displayName">
					 eq=Is,like=Contains
					</searchColumnCriterias>
					<searchColumnCriterias columnName="table.event.eventCategory">
					</searchColumnCriterias>
					<searchColumnValues columnName="table.event.eventCategory">
							   <%=SearchCriteriasHelper.getCriteriaByMap(map, true) %>			
					</searchColumnValues>
					<fnrender columnIndex="0">        
						if (row['eventCategory'] === '') {
					        return '<label class="switch mb-3">		
					            <input type="checkbox" name="<%=eventType%>_deleteItem" onclick="checkAllRev(this,\'<%=eventType%>\');toggleNotification(this);" isNotificationEnabled="true" checked value=' + row['eventName'] + '>
					            <div class="slider round"></div>
					        </label>';
					    } else {
					        return '<label class="switch mb-3">		
					            <input type="checkbox" name="<%=eventType%>_deleteItem" onclick="checkAllRev(this,\'<%=eventType%>\');toggleNotification(this);" isNotificationEnabled="false" value=' + row['eventName'] + '>
					            <div class="slider round"></div>
					        </label>';
					    }		
					</fnrender>	

				</alepo-datatable:datatable>
				<div class="actions_<%=eventType%>" >
				<span id="processing_<%=eventType%>">&nbsp;</span>
				<hr>
				<br>
				<button class="update-button" type="submit" style="float:right;" onClick="UpdateNotificationPreferences('<%=eventType%>');"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE"/>
				</button>
				<button type="button" class="cancel-button" style="float:right;" onclick="Liferay.Popup.close(this);" name="popup-close"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
				</button>
				</div>
            </liferay-ui:section>
        <% } %>    
        <liferay-ui:section>
            <alepo-core:div>
                <jsp:include page="/notificationpreferences/campaignPreferences_list.jsp" />
            </alepo-core:div>    
        </liferay-ui:section>
    </liferay-ui:tabs>
</alepo-core:div>