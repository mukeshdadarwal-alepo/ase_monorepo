<jsp:directive.include file="../init.jsp"/>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%
	String strutsPath = "/ase/provisioningtargets_action";
	portlet:actionURL.setParameter("struts_action", strutsPath);
	portlet:actionURL.setParameter("ENTITY", ProvisioningTargets.class.getName());
	portlet:actionURL2.setParameter("struts_action", strutsPath);
	portlet:actionURL2.setParameter("ENTITY", ProvisioningTargetParameters.class.getName());
	portlet:actionURL2.setParameter("CMD", "deleteProvisioningParameter");
	String rowTemplateStr = "";
	long tempParameterIndex = ProvisioningTargetParametersLocalServiceUtil.getMaxTargetParameterIndex();
	Long provisioningTargetIndex = GetterUtil.getLong(request.getParameter("recId"), 0);
	ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.createProvisioningTargets(0L);
	String parameterDelete=LanguageUtil.get(locale, "DELETE_PARAMETER");
	if(provisioningTargetIndex == 0L)
	{
	    portlet:actionURL.setParameter("CMD", "addProvisioningTarget");
	}
	else
	{
		portlet:actionURL.setParameter("CMD", "updateProvisioningTarget");
		portlet:actionURL.setParameter("OPERATION", "edit");
		provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(provisioningTargetIndex);
		List<ProvisioningTargetParameters> parametersList = ProvisioningTargetParametersLocalServiceUtil.findByProvisioningTargetIndex(provisioningTargets.getProvisioningTargetIndex());
		for(ProvisioningTargetParameters parameters : parametersList)
		{
		    rowTemplateStr += "<tr id='rowNumber"+parameters.getTargetParameterIndex()+"'>" +
						        "<td align='center'>" +
									"<input type='hidden' name='targetparameterindex' value='"+parameters.getTargetParameterIndex()+"'/>" +
		    						"<input type='text' name='targetparametername' class='noRepeatValue' value='"+parameters.getTargetParameterName()+"'/>" +
								"</td> " +
		    					"<td align='center'> " +
									"<input type='text' name='parameterdescription' value='"+parameters.getParameterDescription()+"'/>" +
		    					"</td>" +
								"<td align='center'>" +
									"<button type='button' onclick='deleteParameterRow(" + parameters.getTargetParameterIndex() + ");' class='cancel-button'>" +
										"<i class='fa-regular fa-trash-can btn-outline-icon'></i>"+parameterDelete+
									  "</button>" +
								"</td>" +
							"</tr>";
		}
	}
	request.setAttribute("provisioningTargets", provisioningTargets);
	request.setAttribute("actionURL", actionURL);
	request.setAttribute("provisioningTargetIndex", provisioningTargetIndex);
%>
<script type="text/javascript">
	var $errorLabel = '<label generated="true" class="error ml-3" style="display: inline;"><br>Duplicate value</label>';
	var rowNumber = parseInt('<%= (tempParameterIndex + 1) %>');
	function addParameterRow()
	{
		var rowId = 'rowNumber' + rowNumber;
		var rowTemplate = "<tr class='new' id='" + rowId + "'> " +
							" <td align='center'> " +
								" <input type='hidden' name='targetparameterindex' value='" + rowNumber + "'/> " +
								" <input type='text' name='targetparametername' class='noRepeatValue form-control'/> " +
							" </td> " +
							" <td align='center'> " +
								" <input type='text' name='parameterdescription' class='form-control'/> " +
							" </td> " +
							" <td align='center'> " +
								" <button type='button' onclick='deleteParameterRow(" + rowNumber + ");' class='cancel-button btn btn-outline-secondary btn-outline-danger valid'>" + "<i class='fa-regular fa-trash-can btn-outline-icon'></i><liferay-ui:message key='DELETE_PARAMETER_ROW'/>" +
                               "</button> " +
							" </td> " +
						"</tr>";
		$("#targetParameterTableBody").append(rowTemplate);
		rowNumber = rowNumber + 1;
	}
	function deleteParameterRow(rowNumber)
	{
		if($("#rowNumber"+rowNumber).hasClass('new'))
		{
			$("#rowNumber"+rowNumber).remove();
			rowNumber = rowNumber - 1;
		}
		else
		{
			$.ajax({
				type: "POST",
				url: '<%=actionURL2%>',
				dataType: 'json',
				data: {'targetParameterIndex':rowNumber},
				beforeSend: function()
				{},
				success: function(data)
				{
					if(data.statusCode==0)
					{
						$("#rowNumber"+rowNumber).remove();	
						$("#targetParameterTable").before('<span class="response portlet-msg-success">'+ data.statusText +'</span>');
						$('.response').fadeOut(3000);
					}
					else
					{
						$("#targetParameterTable").before('<span class="response portlet-msg-error"> Cant delete target parameter as it associated with service parameter </span>');
						$('.response').fadeOut(3000);
					}
				},
				error: function(data)
				{}
			});
		}
	}
	jQuery(document).ready(function()
	{
	<%	if(provisioningTargetIndex == 0L) { %>
			addParameterRow();
			makeAjaxSubmit('target-system-fm', false, true);
	<%	} else {
			if(StringUtils.isEmpty(rowTemplateStr)) 
			{ %>
				addParameterRow();
	<%		} else { %>
				$("#targetParameterTableBody").append("<%=rowTemplateStr%>");
	<%		} %>
	    	makeAjaxSubmit('target-system-fm', false, true);
	<%	} %>
	    $('[name=targetparametername]').blur(function()
	    {
	    	$('.manualCheck').remove();
	    });
	    jQuery('#targetParameterTable').dataTable(
	    {
	    	"sPaginationType": "full_numbers",
			"iDisplayLength": 1000000,
			"sDom": '',
			"bSort": false
		});
	});
	function onSuccessExecute(data)
	{
		$('#save-button').hide();
	}
	function validate() 
	{
	    var returnVal = true;
	    $('.manualCheck').remove();
	    $('[name=targetparametername]').each(function() {
	        if ($(this).val() == "") {
	            $(this).after('<label generated="true" class="error ml-3 pt-4 manualCheck"><br>This field is required.</label>');
	            returnVal = false;
	        }
	    });
	    return returnVal;
	}
</script>
<style>
 #targetParameterTable{
 border-bottom: 1px solid #111 !important;
 }
 #add-button{
	 border-radius: 15px !important;
 }
 #targetParameterTable td {
	 position: relative;
	 height: 65px;
 }

 #targetParameterTable label.error,
 #targetParameterTable label.manualCheck {
	 position: absolute;
	 bottom: 0;
	 left: 10px;
	 margin: 0;
 }

 #targetParameterTable input {
	 margin-bottom: 10px;
 }
</style>
<alepo-core:div class="card">
	<alepo-core:div class="card-body">
	    <form id="target-system-fm" name="<portlet:namespace/>fm" action="${actionURL}" method="POST">
	    <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="TARGET_SYSTEM" /></h4>
	    <alepo-core:div class="row px-4 pt-3 taglib-search-iterator">
		   
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row" dependson="provisioningTargetName">
			            <input type="hidden" id="provisioningTargetIndex" name="<portlet:namespace/>provisioningTargetIndex" value="${provisioningTargets.provisioningTargetIndex}" />
			            <label>
			                <alepo-core:message key="TARGET_SYSTEM_NAME" />
			                <font color="red">*</font>
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row" dependson="provisioningTargetName">
			            <alepo-core:input type="text" id="provisioningTargetName" size="35" name="provisioningTargetName" class="required" value="${provisioningTargets.provisioningTargetName}" />
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row" dependson="executionOrder">
			            <label>
			                <alepo-core:message key="p_executionOrder" />
			                <font color="red">*</font>
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row" dependson="executionOrder">
			            <alepo-core:input type="text" id="executionOrder" size="35" name="executionOrder" class="digits required" min="1" value="${provisioningTargets.executionOrder}" />
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row" dependson="webServiceEndPointUser">
			            <label>
			                <alepo-core:message key="TARGET_SYSTEM_WEB_SERVIC_ENDPOINT_USER" />
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row" dependson="webServiceEndPointUser">
			            <alepo-core:input type="text" id="webServiceEndPointUser" size="35" name="webServiceEndPointUser" value="${provisioningTargets.webServiceEndPointUser}" />
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row" dependson="webServiceEndPointPassword">
			            <label>
			                <alepo-core:message key="TARGET_SYSTEM_WEB_SERVIC_ENDPOINT_PASSWORD" />
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row" dependson="webServiceEndPointPassword">
			            <input type="password" id="webServiceEndPointPassword" size="35" name="webServiceEndPointPassword" value="${provisioningTargets.webServiceEndPointPassword}" />
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2" dependson="active">
			        <alepo-core:div class="row px-1" dependson="active">
			        	<alepo-core:check checked="${provisioningTargets.active eq true}" name="active" />
			            <label>
			                <alepo-core:message key="p_active" />
			            </label>
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2" dependson="async">
			        <alepo-core:div class="row px-1" dependson="async">
			        	<alepo-core:check checked="${provisioningTargets.async eq true}" name="async" />
			            <label>
			                <alepo-core:message key="p_async" />
			            </label>
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row" dependson="dateFormat">
			            <label>
			            	<liferay-ui:icon-help message="dateFormat-help" />
			                <alepo-core:message key="p_dateFormat" />
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row" dependson="dateFormat">
			            <alepo-core:input type="text" id="dateFormat" size="20" maxlength="20" name="dateFormat" value="${provisioningTargets.dateFormat}" />
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2" dependson="basicauth">
			        <alepo-core:div class="row px-1" dependson="basicauth">
			        	<alepo-core:check checked="${provisioningTargets.basicAuth eq true}" name="basicauth" />
			            <label>
			                <alepo-core:message key="p_basicauth" />
			            </label>
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row" dependson="webserviceendpoint">
			            <label>
			                <alepo-core:message key="TARGET_SYSTEM_WEB_SERVIC_ENDPOINT" />
			                <font color="red">*</font>
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row" dependson="webserviceendpoint" colspan="3">
			            <alepo-core:textarea id="webserviceendpoint" maxchars="512" name="webServiceEndPoint" class="webServiceEndPoint required">${provisioningTargets.webServiceEndPoint}</alepo-core:textarea>
			        </alepo-core:div>
			    </alepo-core:div>
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row" dependson="targetDescription">
			            <label>
			                <alepo-core:message key="TARGET_SYSTEM_DESCRIPTION" />
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row">
			            <alepo-core:textarea id="targetDescription" class="targetDescription" maxchars="512" name="targetDescription">${provisioningTargets.targetDescription}</alepo-core:textarea>
			        </alepo-core:div>
			    </alepo-core:div>

				<%if(provisioningTargetIndex > 0){ %>
					<alepo-core:div class="col-md-12 pb-2">
					    <alepo-core:div class="row">
					        <fieldset style="width:100%">
					            <legend><label>
					                <alepo-core:message key="PROVISIONING_SCRIPTS" /></label>
					            </legend>
					            <jsp:include page="/provisioningscript/provisioningscript_list.jsp"/>
					        </fieldset>
					    </alepo-core:div>
					</alepo-core:div>
				<%} %>
				
				<alepo-core:div class="col-md-12 pb-2">
			    	<alepo-core:div class="row">
			            <fieldset  style="width:100%">
			                <legend><label>
			                    <alepo-core:message key="TARGET_SYSTEM_PARAMETER" /></label>
			                </legend>
			                <alepo-core:div>
								<button type="button" id="add-button" onclick="addParameterRow();" class="add-button float-right btn btn-primary"><i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key='ADD' /></button>
			                </alepo-core:div>
			                <br>
			                <table border="1" id="targetParameterTable">
			                    <thead>
			                        <tr class="portlet-section-header results-header">
			                            <th align="center" width="35%">
			                                <label>
			                                    <alepo-core:message key="TARGET_PARAMETER_NAME" />
			                                    <font color="red">*</font>
			                                </label>
			                            </th>
			                            <th align="center" width="35%">
			                                <label>
			                                    <alepo-core:message key="TARGET_PARAMETER_DESCRIPTION" />
			                                </label>
			                            </th>
			                            <th width="30%">&nbsp;</th>
			                        </tr>
			                    </thead>
			                    <tbody id="targetParameterTableBody">
			                    </tbody>
			                </table>
			            </fieldset>
			   		</alepo-core:div>
			    </alepo-core:div>
			   </alepo-core:div> 
			   
		    	
				   		 <alepo-core:div class="actions alepo-card-footer mx-2">
				                <% if (provisioningTargetIndex == 0L) { %>
				                    <alepo-core:submit id="save-button" languageKey="SAVE" onclick="return validate();" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon" />
				                <% } else { %>
				                    <alepo-core:submit id="save-button" languageKey="UPDATE" onclick="return validate();" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon" />
				                <% } %>
				                <button class="cancel-button" type="button" onClick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL"/>
								</button>
				   		</alepo-core:div>
		   		
			
	
	        
	    </form>
	 </alepo-core:div>
</alepo-core:div>   
