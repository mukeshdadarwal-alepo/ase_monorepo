<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Role"%>
<%@page import="com.alepo.se.administrator.utils.CommonUtils"%>

<%
	
String mode = request.getParameter("CMD");
PortletURL renderURL2 = renderResponse.createRenderURL();
PortletURL renderURLPreview = renderResponse.createRenderURL();
renderURLPreview.setParameter("struts_action", "/ase/applicationrole_action");
renderURLPreview.setParameter("CMD", "preview");
Role record = null;
RoleMapping recordMapping = null;
String disableStr = "";
System.out.println("mode---" + mode);
	actionURL.setParameter("ENTITY", RoleMapping.class.getName());
	if (mode.equals("form"))
	{
	    actionURL.setParameter("struts_action", "/ase/applicationrole_action");
	    actionURL.setParameter("CMD", "processRole");
	    renderURL.setParameter("mvcPath", "/applicationrole/applicationrole_form.jsp");	 
	    recordMapping = RoleMappingLocalServiceUtil.createRoleMapping(0);
	}
	else if (mode.equals("edit"))
	{
	    String recId = (String) request.getParameter("recId");
	    record = RoleLocalServiceUtil.getRole(Long.parseLong(recId));
	    actionURL.setParameter("struts_action", "/ase/applicationrole_action");
	    actionURL.setParameter("CMD", "editRole");
	    actionURL.setParameter("recId", recId);
	    renderURL.setParameter("mvcPath", "/applicationrole/applicationrole_form.jsp");
	    DynamicQuery  dynamicQuery = RoleMappingLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("childRole").eq(record.getName()));
		List<RoleMapping> roleMapping=  (List)RoleMappingLocalServiceUtil.dynamicQuery(dynamicQuery) ;
		if(roleMapping.size()>=1){
			recordMapping = roleMapping.get(0);
		}else{
			recordMapping = RoleMappingLocalServiceUtil.createRoleMapping(0);
		}
	}
	else
	{
	    disableStr = "disabled=\"disabled\"";
	    String recId = (String) request.getParameter("recId");
	    record = RoleLocalServiceUtil.getRole(Long.parseLong(recId));
	    DynamicQuery  dynamicQuery = RoleMappingLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("childRole").eq(record.getName()));
		List<RoleMapping> roleMapping=  (List)RoleMappingLocalServiceUtil.dynamicQuery(dynamicQuery) ;
		if(roleMapping.size()>=1){
			recordMapping = roleMapping.get(0);
		}else{
			recordMapping = RoleMappingLocalServiceUtil.createRoleMapping(0);
		}
	    actionURL.setParameter("struts_action", "/ase/applicationrole_action");
	    actionURL.setParameter("CMD", "deleteRole");
	    actionURL.setParameter("deleteItem", recId);
	    renderURL.setParameter("mvcPath", "/applicationrole/applicationrole_form.jsp");
	    renderURL.setParameter("CMD", "edit");
	    renderURL.setParameter("recId", recId);
	    renderURL2.setParameter("mvcPath", "/applicationrole/applicationrole_form.jsp");
	}
	
	 Map<String,Long> applicationRoleMap=RoleBasedAccessUtility.getInstance().getSystemRoles();	
	 boolean isParent = false;
%>

<script type="text/javascript">
	 jQuery(document).ready(function() {
		 $.validator.messages.regex = 'Enter comma separated IP Addresses';
		 if('<%=mode%>' == 'edit'){
			 makeAjaxSubmit('alepo-applicationRole-fm', false, true);
		 }else{
			 makeAjaxSubmit('alepo-applicationRole-fm', true, true);
		 }
		 showHideIPRange($("#ipcriteria").val());
			$("#ipcriteria").change(function(){
				showHideIPRange($(this).val());			
			});
			
		 $("#<portlet:namespace/>otpEnabled").each(function(){
			 if($(this).is(":checked")){
					$("[name="+$(this).attr("id")+"]").val("true");
					//
					$("[name=<portlet:namespace/>otpMethod]").removeAttr("disabled");
					$("[name=<portlet:namespace/>otpMethod]").addClass("required");
				}else{
					$("[name="+$(this).attr("id")+"]").val("false");
					$("[name=<portlet:namespace/>otpMethod]").removeClass("required");
					$("[name=<portlet:namespace/>otpMethod]").attr("disabled","disabled");
				}			
			});
		$("#<portlet:namespace/>otpEnabled").click(function(){
			if($(this).is(":checked")){
				$("[name="+$(this).attr("id")+"]").val("true");
				//
				$("[name=<portlet:namespace/>otpMethod]").removeAttr("disabled");
				$("[name=<portlet:namespace/>otpMethod]").addClass("required");
			}else{
				$("[name="+$(this).attr("id")+"]").val("false");
				$("[name=<portlet:namespace/>otpMethod]").removeClass("required");
				$("[name=<portlet:namespace/>otpMethod]").attr("disabled","disabled");
			}		
		});
	 });

	 function onSuccessExecute(data){
		parent.oTableApplicationRole.draw(true);
	 }
	 function showHideIPRange(val){
			if(val == 'STATICIP'){
				$(".ipstaticval").show();
				$(".iptoval").hide();
				$(".ipfromval").hide();
			}else{
				$(".ipstaticval").hide();
				$(".iptoval").show();
				$(".ipfromval").show();
			}
		}
	 function saveMappingForm(){
		 $(".ipAddress").each(function(){
			 if($(this).val()!=""){
				$("[name="+$(this).attr("id")+"]").val("[ip]"+$(this).val());		
			 }
		 });
		 if($("#ipcriteria").val()!='STATICIP'){
			 if($("#<portlet:namespace/>ipBindingFrom").val()!=""){
				 $("[name=<portlet:namespace/>ipBindingTo]").addClass("required");
			 }else{
				 $("[name=<portlet:namespace/>ipBindingTo]").removeClass("required"); 
			 }
		 }else{
			 $("[name=<portlet:namespace/>ipBindingTo]").removeClass("required"); 
		 }
		 if($("#ipcriteria").val()=='STATICIP'){
			 $("[name=<portlet:namespace/>ipBindingTo]").val(""); 
		 }		
		 return true;
	 }
</script>

<div class="container-fluid">
<form id="alepo-applicationRole-fm"  name="<portlet:namespace/>fm" action="<%=actionURL%>"	method="POST">
	<div class="row px-4 taglib-search-iterator">
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label><liferay-ui:message key="NAME" /><font color="red">*</font></label>
			</div>
			<%
				if (mode.equals("form")) {
			%>
			<div class="row">
				<input type="text" name="<portlet:namespace/>name" size="14" maxlength="75" class="required" />
			</div>
			<%
				} else if (mode.equals("edit")) {
			%>
			<div class="row">
				<input type="text" name="<portlet:namespace/>name" readonly="readonly" value="<%=record.getName()%>" size="14" maxlength="75" class="required" />
			</div>
			<%
				} else {
			%>
			<div class="row">
				<input type="text" name="<portlet:namespace/>name" value="<%=record.getName()%>" size="14" maxlength="75" class="required" disabled="disabled" />
			</div>
			<%
				}
			%>
		</div>
		<div class="col-sm-6 pb-2" style="display: none">
			<div class="row">
				<label><liferay-ui:message key="IPBINDINGTYPE"/></label>
			</div>
			<div class="row">
				<select id="ipcriteria" name="<portlet:namespace/>ipBindingType" class="">
					<option value="STATICIP" <%=GetterUtil.getString( recordMapping.getIpBindingType()).equals("STATICIP")?"selected=selected":"" %>><liferay-ui:message key="STATICIP" /></option>
					<option value="IPRANGE" <%=GetterUtil.getString( recordMapping.getIpBindingType()).equals("IPRANGE")?"selected=selected":"" %>><liferay-ui:message key="IPRANGE" /></option>
				</select> 
			</div>
		</div>
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label> <liferay-ui:message key="PARENT_ROLE" /><font class="parentRoleAlert" color="red">*</font></label>
			</div>
			<div class="row">
				<select class="required"  <% if(mode.equals("detail")){%> disabled="disabled"<% }%> name="<portlet:namespace/>parentRole"  id="parentRoleSel">
				<% if(mode.equals("form")){%>
					<option value=""><liferay-ui:message key="SELECT" /></option>
					<%for (String roleName : applicationRoleMap.keySet()) {%>
					 <option value="<%=roleName %>"><%=roleName %></option>
					 <%} %>
				<%} else if(mode.equals("edit") || mode.equals("detail")) {%>
					<%						
					DynamicQuery  dynamicQuery = RoleMappingLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("childRole").eq(record.getName()));
					List<RoleMapping> roleMapping=  (List)RoleMappingLocalServiceUtil.dynamicQuery(dynamicQuery) ;
					
						RoleMapping role = null;
						String parentRoleName="";
				        if (roleMapping != null && roleMapping.size() > 0)
				        {
				            role = roleMapping.get(0);
				            parentRoleName=role.getParentRole();
				            System.out.println("Parent Role:"+role.getParentRole());
				        }
			        	// Check if the Parent Role is selected OR not.
				        if(parentRoleName==null || parentRoleName.equalsIgnoreCase("") || parentRoleName.equalsIgnoreCase("0")){
				            isParent = true;
				        %>
				        	<option value=""><liferay-ui:message key="SELECT" /></option>
				        <%    
				        }

			        	for (String roleName : applicationRoleMap.keySet()) {
						    if(roleName.equalsIgnoreCase(parentRoleName)){
						     
						    %>    
							 	<option selected="selected" value="<%=roleName %>"><%=roleName %></option>
							<%
						    }
						    else if(!roleName.equalsIgnoreCase(record.getName())){
							%>    
							 	<option value="<%=roleName %>"><%=roleName %></option>
							<%}
						}
				 }%>
				</select>
			</div>
			</div>
			<div class="col-sm-6 pb-2" style="display: none">
				<div class="col-sm-6 pb-2" >
					<div class="row">
						<label><liferay-ui:message key="Send OTP Via"/></label>
					</div>
					<div class="row">
						<select name="<portlet:namespace/>otpMethod"  class=""   >
						<option value=""><liferay-ui:message key="SELECT"/></option>
						<option value="SMS" <%=GetterUtil.getString(recordMapping.getOtpMethod()).equals("SMS")?"selected=selected":"" %>>SMS</option>
						<option value="EMAIL" <%=GetterUtil.getString(recordMapping.getOtpMethod()).equals("EMAIL")?"selected=selected":"" %>>EMAIL</option>
						<option value="BOTH" <%=GetterUtil.getString(recordMapping.getOtpMethod()).equals("BOTH")?"selected=selected":"" %>>BOTH </option>
					</select>
					</div>
				</div>
				<div class="col-sm-6 pb-2 ipstaticval" >
					<div class="row">
						<label><liferay-ui:message key="IPBINDINGSTATICIPS"/></label>
					</div>
					<div class="row ">
						<textarea class=" RegularExpression" expression="^((((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\,?)*)-?)*$" name="<portlet:namespace/>staticIps" maxchars="500"><%=recordMapping.getStaticIps() %></textarea>
					</div>
				</div>
				<div class="col-sm-6 pb-2 ipfromval" >
					<div class="row">
						<label><liferay-ui:message key="IPBINDINGFROM"/></label>
					</div>
					<div class="row">
						<input type="text" name="<portlet:namespace/>ipBindingFromField" value="<%=recordMapping.getIpBindingFrom()==0?"":CommonUtils.getInstance().convertIpToString(recordMapping.getIpBindingFrom()) %>" class=" ipAddress"  id="<portlet:namespace/>ipBindingFrom"   />
						<input type="hidden" name="<portlet:namespace/>ipBindingFrom" value="" />
					</div>
				</div>
				<div class="col-sm-6 pb-2 iptoval" >
					<div class="row">
						<label><liferay-ui:message key="IPBINDINGTO"/></label>
					</div>
					<div class="row">
						<input type="text" class="ipAddress" name="<portlet:namespace/>ipBindingToIdField" value="<%=recordMapping.getIpBindingTo()==0?"":CommonUtils.getInstance().convertIpToString(recordMapping.getIpBindingTo()) %>" id="<portlet:namespace/>ipBindingTo"    />	 
					<input type="hidden" name="<portlet:namespace/>ipBindingTo" value="" />
					</div>
				</div>
				<div class="col-sm-6 pb-2 pt-4" >
					<div class="row">
						<input type="hidden" name="<portlet:namespace/>otpEnabled" value="" />
						<input type="checkbox" id="<portlet:namespace/>otpEnabled" value="true" <%=recordMapping.getOtpEnabled()?"checked=checked":"" %> class="checkboxField "/>
						<label><liferay-ui:message key="OTP Enabled"/> </label>
					</div>
				</div>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer pt-3 mr-0 pr-4">
		<button type="submit" id="save-button" onclick="return saveMappingForm();"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="SAVE"/></button>
		<button type="button" class="cancel-button" onclick="closePopup();"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL"/>
		</button>
	</div>
</form>
</div>

<script>
$(document).ready(function(){
	<% if(isParent) {%>
		$(".parentRoleAlert").remove();
		$("#parentRoleSel").removeClass('required');
	<% } %>	
});
</script>