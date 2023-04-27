<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.rc.service.MessageAttributesLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>

<%
	Log logger = LogFactoryUtil.getLog(MessageAttributesLocalServiceUtil.class);
	List<Object> vendors = MessageAttributesLocalServiceUtil.getDistinctVendorList();

	String Application_Interface = "";
	String FormId = "";
	String formName = GetterUtil.getString(request.getParameter("formName"));
	
	List<Object> aaaVendorList = MessageAttributesLocalServiceUtil.getDistinctVendorListByFormId(5);
	List<Object> ocsVendorList = MessageAttributesLocalServiceUtil.getDistinctVendorListByFormId(4);
	
	List<Object> vendorList = null;
	
	if(formName.equals("aaaForm"))
	{
	    vendorList = aaaVendorList;
	}
	else if(formName.equals("chargeableEventForm"))
	{
	    vendorList = ocsVendorList;
	}
	else
	{
	    vendorList = vendors;
	}
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"avputil_WAR_ratingcharging");
	PortletURL portletURL = PortletURLFactoryUtil.create(request,"avputil_WAR_ratingcharging", plidVal, PortletRequest.RENDER_PHASE);
	
	Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/avputil1");
	PortletURL portletURL = PortletURLFactoryUtil.create(request, "avputil_WAR_ratingcharging", layout1.getPlid(), PortletRequest.RENDER_PHASE);
	
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"avputil_WAR_ratingcharging");
	/*
	PortletURL portletURL = PortletURLFactoryUtil.create(request,"avputil_WAR_ratingcharging", plidVal, PortletRequest.RENDER_PHASE); */
	portletURL.setWindowState(LiferayWindowState.POP_UP);
	portletURL.setParameter("mvcPath", "/avplistutil/avplist_treeview.jsp");
	
	
%>
<%	if(formName.equals("requestType")) { %>
		<legend>
			<liferay-ui:message key="REQUESTTYPE_CLASSIFICATION_CRITERIA" />
		</legend>
<%	} else if(formName.equals("chargeableEventForm")) { %>
		<legend>
		    <liferay-ui:message key="BUILD_EVENT_AVP_LIST" />
		</legend>
<%	} else  {%>
		<legend>
    		<liferay-ui:message key="BUILD_AVP_LIST" />
   		</legend>
<%	} %>

	<div id="mydiv">
		<table class="taglib-search-iterator">
	<%	if(request.getParameter("mode") == null) { %>
			<tr>
			    <td colspan="3">
					<table width="100%">
						<alepo-core:tr id="VendorRow" dependson="avpvendor">
							<alepo-core:td width="1%"><label><liferay-ui:message key="TARGET_VENDOR" /></label></alepo-core:td>
							<alepo-core:td >
								<select id="avpvendor" onchange="loadVendorAttributes(this.value)" >
								<% 	for(Object vendor : vendorList) {
										String vendorName = (String) vendor;	
								%>
										<option value="<%=vendorName%>"><%=vendorName%></option>
								<% 	} %>
								</select>					
							</alepo-core:td>		
						</alepo-core:tr>		
					</table>	
				</td>								
			</tr>
			<tr>
			    <td width="33%">		   	
					<div id="avptreepane"></div>	
				</td>	
				<td  width="16%">
					<div id="includeFile">
					<%	if(formName.trim().equalsIgnoreCase("requestType") || formName.trim().equalsIgnoreCase("chargeableEventForm")) { %>
							<%@include file="avplist_requesttype_controls.jsp"%>
					<%	} else if(formName.trim().equalsIgnoreCase("aaaForm")) { %>
							<%@include file="avplist_aaaservices.jsp"%>	
					<%	} else { %>
							<%@include file="avplist_defualt_controls.jsp"%>
					<%	} %>
					</div>	
				</td>
	<%	} %>
				<td  width="33%">
					<textarea readonly wrap="off" id="attributeListField" name="<portlet:namespace/>avplist" style="border:#ddd 1px solid;height:300px;width:100%;"></textarea>
					<br/>
					<br/>
					<div style="text-align: right"><a href="#" onclick="return clearAVPField();">Clear Field</a> </div>
				</td>							
			</tr>
		</table>
	</div>

<div id="loadingdivcontent" style="display:none;">
	<div class="loadingdiv" style="text-align:center">
		<img src="/o/alepo-theme/images/ase/loading.gif" />
	</div>
</div>
<script>
	$(document).ready(function()
	{
		loadVendorAttributes($("#avpvendor :selected").text());
		
		//$("#avpvendor option[value='Default']").remove();

		if($('#applicationInterfacelist').val() == "1")
		{
			loadVendorAttributes($("#avpvendor :selected").text());
			$("#avptreepane").removeAttr("style"); 
			$("#requestListSelectValue").removeAttr("style"); 
		}
		
		$("#applicationInterfacelist option:selected").each(function () 
		{
			if($('#applicationInterfacelist').val() == "2") 
			{	
				$("#requestListSelect").attr("style","display:none");
				$('#requestListSelectValue').val("");
				$('#attributeListField').val("");
				$("#avptreepane").attr("style","display:none"); 
				$("#requestListSelectValue").attr("style","display:none"); 
				$('#avpvendor').empty(); 	
			}
			if($('#applicationInterfacelist').val() == "4")  
			{	
				$("#avpvendor option[value='Gx_3GPP']").remove();
				$("#avpvendor option[value='Gx_Cisco']").remove();
			}
		});
		
		if($('#applicationInterfacelist').val() == "3") 
		{	
			var val = 'Default';
			var txt = 'Default';

			$("#avpvendor option[value='Gx_3GPP']").remove();
			$("#avpvendor option[value='Gx_Cisco']").remove();
			$('#avpvendor').append('<option value="' + val + '">' + txt + '</option>');
			$("#requestListSelect").removeAttr("style");
			$("#avptreepane").removeAttr("style");
			$("#requestListSelectValue").removeAttr("style");
			loadVendorAttributes($("#avpvendor :selected").text());
		}

		if($('#applicationInterfacelist').val() == "4")  
		{	
			$("#avpvendor option[value='Gx_3GPP']").remove();
			$("#avpvendor option[value='Gx_Cisco']").remove();
			loadVendorAttributes($("#avpvendor :selected").text());
		}
		
		$("#applicationInterfacelist").change(function () 
		{		
			// Clear value of textbox/textarea
			$('#attributeListField').val("");
			$('#requestListSelectValue').val("");
			$('#generatedScript').val("");
			$('#EventTrigger option[value="14"]').attr("selected", "selected");
			$("#applicationInterfacelist option:selected").each(function () 
			{  
				if ($('#applicationInterfacelist').val() =="2") 
				{
					$("#requestListSelect").attr("style","display:none");
					$('#requestListSelectValue').val("");
					$('#attributeListField').val("");
					$("#avptreepane").attr("style","display:none"); 
					$("#requestListSelectValue").attr("style","display:none"); 
					$('#avpvendor').empty(); 	
				}
				else
				{
					$('#mydiv').find('input, button, select').removeAttr("disabled");
					$("#attributeListField").removeAttr("readonly");
					$("#requestListSelect option[value='']").remove();
					$("#EventTrigger option[value='']").remove();
				}
				
				if($('#applicationInterfacelist').val() == "3") 
				{
					var val = 'Default';
					var txt = 'Default';
					
					$("#avpvendor option[value='Gx_3GPP']").remove();
					$("#avpvendor option[value='Gx_Cisco']").remove();
					$('#avpvendor').append('<option value="' + val + '">' + txt + '</option>');
					$("#requestListSelect").removeAttr("style");
					$("#requestListSelect").removeAttr("style");
					$('#EventTrigger').attr('disabled',true);
					$('#avptreepane').removeAttr('style');
					$('#requestListSelectValue').removeAttr('style');
					loadVendorAttributes($("#avpvendor").val());
				}
				else 
				{
					$('#EventTrigger').attr('disabled',true);
				}
						
				if ($('#applicationInterfacelist').val() == "1") 
				{
					$('#avpvendor').empty(); 
					var opt = document.createElement("option");
					opt.text = "Gx_3GPP";
					opt.value = "Gx_3GPP";
					document.getElementById("avpvendor").options.add(opt);
					
					opt = document.createElement("option");
					opt.text = "Gx_Cisco";
					opt.value = "Gx_Cisco";
					document.getElementById("avpvendor").options.add(opt);
					$("#requestListSelect").removeAttr("style");
					$("#avptreepane").removeAttr("style");
					$("#requestListSelectValue").removeAttr("style");
					loadVendorAttributes($("#avpvendor").val());		
				}
				if ($('#applicationInterfacelist').val() == "4" ) 
				{
					$('#avpvendor').empty(); 
					var opt = document.createElement("option");
					opt.text = "Gy_3GPP";
					opt.value = "Gy_3GPP";
					document.getElementById("avpvendor").options.add(opt);
					$("#requestListSelect").removeAttr("style");
					$("#avptreepane").removeAttr("style");
					$("#requestListSelectValue").removeAttr("style");
					loadVendorAttributes($("#avpvendor").val());		
				}
			});
		});
		<%if(!formName.trim().equalsIgnoreCase("aaaForm")){%>
		$("#avpvendor").change(function () {	
				// Clear value of textbox/textarea
				$('#attributeListField').val("");
				$('#requestListSelectValue').val("");
				$('#fixedValueField').val("");				
				$('#expressionFieldField').val("");		
				$("#generatedScript").val("");
		});			
		<%}%>
		enableFirstField();
	});
	
	function clearAVPField()
	{
		$("#avpvendor").removeAttr("disabled");	
		$("#attributeListField").val("");
		$("#generatedScript").val("");
		return false;
	}
	var previousrequest;
	function loadVendorAttributes(vendorName)
	{
		if(vendorName != "")
		{
			//$.blockUI({ message: "<h2><img src='/o/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>" });
			var parentFormName = document.getElementById('formName').value;
			$("#avptreepane").html($("#loadingdivcontent").html());
			
			var FormId1 ='';
			if(previousrequest != null)
			{
				previousrequest.abort();
			}
			if(parentFormName == 'requestType')
			{
				FormId1 = "1";
			}
			else if(parentFormName == 'nestedavplist')
			{
				FormId1 = "3";
			}
			else if(parentFormName == 'chargeableEventForm')
			{
				FormId1 = "4";
			}
			else if(parentFormName == 'aaaForm')
			{
				FormId1 = "5";
			}
			else 
			{
				FormId1 = "2";
			}
			
			var portletURL = '<%=portletURL.toString()%>';
			portletURL = portletURL + '&vendorName='+vendorName;
			portletURL = portletURL + '&FormId='+FormId1;
			//call ajax to populate tree...
			var previousrequest=$.get(portletURL,function(data){
				$("#avptreepane").html(data);			
				//$.unblockUI();	
			});
		}
		
		if($('#applicationInterfacelist').val() == "2") 
		{
			//$("#avptreepane").html('');
		}
	}
	
	function enableFirstField()
	{
		$(".valueFrom:first").attr("checked",true);
		//enableField($(".valueFrom:first").attr("id"));
	}	

	function enableField(id)
	{
		var str= id.split(" ");
		$(".valuefields").each(function()
		{
			$(this).attr('disabled',true);		
			$(this).val("");
		});
		for(var i = 0; i < str.length; i++)
		{
			$("#"+str[i]+"Field").removeAttr("disabled");
		}
	}
	
	function setOptions()
	{
		$("#commandlist").get(0).options.length = 0;
		$("#commandlist").get(0).disabled = false; 
		var fieldValList = $('#applicationInterfacelist').val();
		if (fieldValList == "1") 
		{
			var optn = document.createElement("OPTION");
			optn.text = "CCR-Initial"; 
			optn.value = "1";	
			commandlist.options.add(optn);
			var optn1 = document.createElement("OPTION");
			optn1.text = "CCR-Update"; 
			optn1.value = "2";
			commandlist.options.add(optn1);	
			var optn2 = document.createElement("OPTION");
			optn2.text = "CCR-Terminate"; 
			optn2.value = "3";	
			commandlist.options.add(optn2);
			if($('#formName').val()!=null && $('#formName').val()=='requestType')
			{
				$('#addToList').removeAttr('style');
				$('#addToList').val('Add to List');
			}
		}
		else if (fieldValList == "2") 
		{
			var optn = document.createElement("OPTION");
			optn.text = "ChangeActiveSessionPolicy"; 
			optn.value = "4";	
			commandlist.options.add(optn);
			if($('#formName').val()!=null && $('#formName').val()=='requestType')
			{
				$('#addToList').removeAttr('disabled');
			}
		}
		else if (fieldValList == "3") 
		{
			var optn = document.createElement("OPTION");
			optn.text = "Accounting-Start"; 
			optn.value = "5";	
			commandlist.options.add(optn);
			
			var optn = document.createElement("OPTION");
			optn.text = "Accounting-Stop"; 
			optn.value = "6";	
			commandlist.options.add(optn);
			if($('#formName').val()!=null && $('#formName').val()=='requestType')
			{
				$('#addToList').removeAttr('style');
				$('#addToList').val('Add to List');
			}
		}	
			
	}	
	
	function OnLoadFunction() 
	{
		setOptions();
		if ($("#commandlistval").val() > 0) 
		{
			var optionval=$("#commandlistval").val();
			$("#commandlist").val(optionval);
		}
		if($('#applicationInterfacelist').val() == "2") 
		{	
			 $('#avpvendor').empty(); 
		}
	}
</script>