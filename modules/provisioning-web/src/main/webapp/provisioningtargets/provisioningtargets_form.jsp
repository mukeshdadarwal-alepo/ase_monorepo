<jsp:directive.include file="../init.jsp"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.impl.ProvisioningTargetParametersLocalServiceImpl"/>
<jsp:directive.page import="com.alepo.product.ase.service.ProvisioningTargetParametersLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.impl.ProvisioningTargetsLocalServiceImpl"/>
<jsp:directive.page import="com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.ProvisioningTargetParameters"/>
<jsp:directive.page import="com.alepo.product.ase.model.impl.ProvisioningTargetsImpl"/>
<jsp:directive.page import="com.alepo.product.ase.model.impl.ParameterMappingImpl"/>
<jsp:directive.page import="com.alepo.product.ase.model.ProvisioningTargets"/>
<jsp:directive.page import="com.alepo.product.ase.model.ParameterMapping"/>

<jsp:directive.page import="org.apache.axis.utils.StringUtils"/>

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
	
	ProvisioningTargets provisioningTargets = new ProvisioningTargetsImpl();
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
								"<td>" +
		    						"<input type='button' onclick='deleteParameterRow("+parameters.getTargetParameterIndex()+");' value='Delete Parameter' class='cancel-button'>" +
								"</td>" +
							"</tr>";
		}
	}
	request.setAttribute("provisioningTargets", provisioningTargets);
	request.setAttribute("actionURL", actionURL);
%>

<script type="text/javascript">
	var $errorLabel = '<label generated="true" class="error" style="display: inline;"><br>Duplicate value</label>';
	var rowNumber = parseInt('<%= (tempParameterIndex + 1) %>');
	
	function addParameterRow()
	{
		var rowId = 'rowNumber' + rowNumber;
		var rowTemplate = "<tr class='new' id='" + rowId + "'> " +
							" <td align='center'> " +
								" <input type='hidden' name='targetparameterindex' value='" + rowNumber + "'/> " +
								" <input type='text' name='targetparametername' class='noRepeatValue'/> " +
							" </td> " +
							" <td align='center'> " +
								" <input type='text' name='parameterdescription'/> " +
							" </td> " +
							" <td> " +
								" <input type='button' onclick='deleteParameterRow("+rowNumber+");' value='Delete Parameter Row' class='cancel-button'/> " +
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
	            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required.</label>');
	            returnVal = false;
	        }
	    });
	    return returnVal;
	}
</script>
<fieldset>
    <legend>
        <alepo-core:message key="TARGET_SYSTEM" />
    </legend>
    <form id="target-system-fm" name="<portlet:namespace/>fm" action="${actionURL}" method="POST">
    <table class="taglib-search-iterator" >
        <alepo-core:tr>
        	<alepo-core:td dependson="provisioningTargetName" width="20%">
                 <input type="hidden" id="provisioningTargetIndex" name="<portlet:namespace/>provisioningTargetIndex" value="${provisioningTargets.provisioningTargetIndex}" />
                 <label>
                     <alepo-core:message key="TARGET_SYSTEM_NAME" />
                     <font color="red">*</font>
                 </label>
            </alepo-core:td>
            <alepo-core:td dependson="provisioningTargetName" width="30%">
                 <alepo-core:input style="width:500px" type="text" id="provisioningTargetName" size="35" name="provisioningTargetName" class="required" value="${provisioningTargets.provisioningTargetName}" />
             </alepo-core:td>
             <alepo-core:td dependson="executionOrder" width="20%">
                    <label>
                        <alepo-core:message key="p_executionOrder" />
                        <font color="red">*</font>
                    </label>
                </alepo-core:td>
				<alepo-core:td dependson="executionOrder" width="30%">
                    <alepo-core:input style="width:250px" type="text" id="executionOrder" size="35" name="executionOrder" class="digits required" min="1" value="${provisioningTargets.executionOrder}" />
                </alepo-core:td>
        </alepo-core:tr>
         <alepo-core:tr>
         	<alepo-core:td dependson="webServiceEndPointUser">
                    <label>
                        <alepo-core:message key="TARGET_SYSTEM_WEB_SERVIC_ENDPOINT_USER" />
                    </label>
            </alepo-core:td>
			<alepo-core:td dependson="webServiceEndPointUser">
                    <alepo-core:input style="width:500px" type="text" id="webServiceEndPointUser" size="35" name="webServiceEndPointUser" value="${provisioningTargets.webServiceEndPointUser}" />
           	</alepo-core:td>
            <alepo-core:td dependson="webServiceEndPointPassword">
                <label>
                    <alepo-core:message key="TARGET_SYSTEM_WEB_SERVIC_ENDPOINT_PASSWORD" />
                </label>
            </alepo-core:td>
			<alepo-core:td dependson="webServiceEndPointPassword">
                <input type="password" style="width:250px" id="webServiceEndPointPassword" size="35" name="webServiceEndPointPassword" value="${provisioningTargets.webServiceEndPointPassword}" />
            </alepo-core:td>
         </alepo-core:tr>
         <alepo-core:tr>
         	<alepo-core:td dependson="active">
                    <label>
                        <alepo-core:message key="p_active" />
                    </label>
            </alepo-core:td>
            <alepo-core:td dependson="active">
                    <alepo-core:check  checked="${provisioningTargets.active eq true}" name="active" />
             </alepo-core:td>
             <alepo-core:td dependson="async">
                    <label>
                        <alepo-core:message key="p_async" />
                    </label>
       	 </alepo-core:td>
            <alepo-core:td dependson="async">       
                    <alepo-core:check  checked="${provisioningTargets.async eq true}" name="async" />
                </alepo-core:td>
         </alepo-core:tr>
		<alepo-core:tr>
				<alepo-core:td dependson="dateFormat">
				       <label>
				           <alepo-core:message key="p_dateFormat" />
				       </label>
				</alepo-core:td>
				<alepo-core:td dependson="dateFormat">
				       <alepo-core:input style="width:500px" type="text" id="dateFormat" size="20" maxlength="20" name="dateFormat" value="${provisioningTargets.dateFormat}" />
				</alepo-core:td>
				<alepo-core:td colspan="2">
				       <liferay-ui:icon-help message="dateFormat-help" />
		   		</alepo-core:td>
		</alepo-core:tr>
         <alepo-core:tr>
         	<alepo-core:td colspan="4"><hr></alepo-core:td>
         </alepo-core:tr>	 
         <alepo-core:tr>
         	<alepo-core:td dependson="webserviceendpoint">
         		<label>
                     <alepo-core:message key="TARGET_SYSTEM_WEB_SERVIC_ENDPOINT" />
                     <font color="red">*</font>
                 </label>
         	</alepo-core:td>
         	<alepo-core:td dependson="webserviceendpoint" colspan="3">
         			<alepo-core:textarea style="width:500px" id="webserviceendpoint" maxchars="512" name="webServiceEndPoint" class="webServiceEndPoint required">${provisioningTargets.webServiceEndPoint}</alepo-core:textarea>
         	</alepo-core:td>
         </alepo-core:tr>	
         <alepo-core:tr>	
         	<alepo-core:td  dependson="targetDescription">
         		<label>
                     <alepo-core:message key="TARGET_SYSTEM_DESCRIPTION" />
                 </label>		
         	</alepo-core:td>
         	<alepo-core:td colspan="3">
         		<alepo-core:textarea style="width:500px" id="targetDescription" class="targetDescription" maxchars="512" name="targetDescription">${provisioningTargets.targetDescription}</alepo-core:textarea>
         	</alepo-core:td>
         </alepo-core:tr>	
         <alepo-core:tr>
         	<alepo-core:td colspan="4"><hr></alepo-core:td>
         </alepo-core:tr>	
          <alepo-core:tr>
          	<alepo-core:td colspan="4">
          		<fieldset style="width:50%">
                    <legend>
                        <alepo-core:message key="TARGET_SYSTEM_PARAMETER" />
                    </legend>
                    <alepo-core:div>
                        <input type="button" onclick="addParameterRow();" value="Add" class="add-button">
                    </alepo-core:div>
                    <br>
                    <table border="1" id="targetParameterTable">
                        <thead>
                            <tr class="portlet-section-header results-header">
                            	<th align="center" width="35%">
                                    <label><alepo-core:message key="TARGET_PARAMETER_NAME" /><font color="red">*</font></label>
                                </th>
                                <th align="center" width="35%">
                                    <label><alepo-core:message key="TARGET_PARAMETER_DESCRIPTION" /></label>
                                </th>
                                <th width="30%">&nbsp;</th>
                            </tr>
                        </thead>
                        <tbody id="targetParameterTableBody">
                        </tbody>
                    </table>
                </fieldset>
          	</alepo-core:td>
          </alepo-core:tr>
         <alepo-core:tr>
          	<alepo-core:td colspan="4">
          			<alepo-core:div class="actions">
                    	<%if(provisioningTargetIndex == 0L){%>
                        	<alepo-core:submit id="save-button" languageKey="SAVE" onclick="return validate();" dependson="save"/>
                        <%}else{ %>
                        	<alepo-core:submit id="save-button" languageKey="UPDATE" onclick="return validate();" dependson="update"/>
                        <%} %>
                        <input class="cancel-button" type="button" value="<alepo-core:message key="CANCEL" />" onClick="location.href='<%=renderURL.toString()%>'">
                    </alepo-core:div>
          	</alepo-core:td>
         </alepo-core:tr> 	
     </table>    
    </form>
</fieldset>