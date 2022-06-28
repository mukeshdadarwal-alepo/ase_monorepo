<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.util.PropsValues"%>

<%@page import="com.alepo.ase.utils.CommonUtils"%>

<style type="text/css">
	
#alepo-applicationRole-fm input[type="text"]{
		width: 150px;
	}
	
#alepo-applicationRole-fm textarea 
{
    height: 30px;
	width: 150px;
    min-width: 80px;
}

#alepo-applicationRole-fm select {
 min-width: 158px;
 width: 158px;
 max-width: 10px;
}
</style>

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
	    renderURL.setParameter("struts_action", "/ase/applicationrole_action");	 
	    recordMapping = RoleMappingLocalServiceUtil.createRoleMapping(0);
	}
	else if (mode.equals("edit"))
	{
	    String recId = (String) request.getParameter("recId");
	    record = RoleLocalServiceUtil.getRole(Long.parseLong(recId));
	    actionURL.setParameter("struts_action", "/ase/applicationrole_action");
	    actionURL.setParameter("CMD", "editRole");
	    actionURL.setParameter("recId", recId);
	    renderURL.setParameter("struts_action", "/ase/applicationrole_action");
	    DynamicQuery  dynamicQuery = DynamicQueryFactoryUtil.forClass(RoleMapping.class).add(PropertyFactoryUtil.forName("childRole").eq(record.getName()));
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
	    DynamicQuery  dynamicQuery = DynamicQueryFactoryUtil.forClass(RoleMapping.class).add(PropertyFactoryUtil.forName("childRole").eq(record.getName()));
		List<RoleMapping> roleMapping=  (List)RoleMappingLocalServiceUtil.dynamicQuery(dynamicQuery) ;
		if(roleMapping.size()>=1){
			recordMapping = roleMapping.get(0);
		}else{
			recordMapping = RoleMappingLocalServiceUtil.createRoleMapping(0);
		}
	    actionURL.setParameter("struts_action", "/ase/applicationrole_action");
	    actionURL.setParameter("CMD", "deleteRole");
	    actionURL.setParameter("deleteItem", recId);
	    renderURL.setParameter("struts_action", "/ase/applicationrole_action");
	    renderURL.setParameter("CMD", "edit");
	    renderURL.setParameter("recId", recId);
	    renderURL2.setParameter("struts_action", "/ase/applicationrole_action");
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
		 oTableApplicationRole.fnDraw(true);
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
<fieldset>
<form id="alepo-applicationRole-fm"  name="<portlet:namespace/>fm" action="<%=actionURL%>"	method="POST">
	<table class="taglib-search-iterator" >
		<tr>
			<td>
				<label><liferay-ui:message key="NAME" />
				<font color="red">*</font></label>
			</td>
			<%
				if (mode.equals("form")) {
			%>
			
			<td>
				<input type="text" name="<portlet:namespace/>name" size="14"
					maxlength="75" class="required" />
			</td>
			<%
				} else if (mode.equals("edit")) {
			%>
			<td>
				<input type="text" name="<portlet:namespace/>name" readonly="readonly"
					value="<%=record.getName()%>" size="14" maxlength="75"
					class="required" />
			</td>
			<%
				} else {
			%>
			<td>
				<input type="text" name="<portlet:namespace/>name"
					value="<%=record.getName()%>" size="14" maxlength="75"
					class="required" disabled="disabled" />
			</td>
			<%
				}
			%>
			<td><label><liferay-ui:message key="IPBINDINGTYPE"/></label></td>
			<td>
				<select id="ipcriteria" name="<portlet:namespace/>ipBindingType" class="">
					<option value="STATICIP" <%=GetterUtil.getString( recordMapping.getIpBindingType()).equals("STATICIP")?"selected=selected":"" %>><liferay-ui:message key="STATICIP" /></option>
					<option value="IPRANGE" <%=GetterUtil.getString( recordMapping.getIpBindingType()).equals("IPRANGE")?"selected=selected":"" %>><liferay-ui:message key="IPRANGE" /></option>
				</select> 
			</td>
		</tr>

		<tr>
			<td><label> <liferay-ui:message key="PARENT_ROLE" /><font class="parentRoleAlert" color="red">*</font></label></td>
			<td>
				
				<select class="required"  <% if(mode.equals("detail")){%> disabled="disabled"<% }%> name="<portlet:namespace/>parentRole"  id="parentRoleSel">
				<% if(mode.equals("form")){%>
					<option value=""><liferay-ui:message key="SELECT" /></option>
					<%for (String roleName : applicationRoleMap.keySet()) {%>
					 <option value="<%=roleName %>"><%=roleName %></option>
					 <%} %>
				<%} else if(mode.equals("edit") || mode.equals("detail")) {%>
					<%						
					DynamicQuery  dynamicQuery = DynamicQueryFactoryUtil.forClass(RoleMapping.class).add(PropertyFactoryUtil.forName("childRole").eq(record.getName()));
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
			</td>
			<td class="ipstaticval"><label><liferay-ui:message key="IPBINDINGSTATICIPS"/></label></td>
			<td class="ipstaticval">
				<textarea class=" RegularExpression" expression="^((((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\,?)*)-?)*$" name="<portlet:namespace/>staticIps" maxchars="500"><%=recordMapping.getStaticIps() %></textarea><br />		
			</td>
		</tr>
		<tr >
				<td >
				<input type="hidden" name="<portlet:namespace/>otpEnabled" value="" />
				<label><liferay-ui:message key="OTP Enabled"/> </label></td>
				<td ><input type="checkbox" id="<portlet:namespace/>otpEnabled" value="true" <%=recordMapping.getOtpEnabled()?"checked=checked":"" %> class="checkboxField "/></td>
				<td class="ipfromval"><label><liferay-ui:message key="IPBINDINGFROM"/></label></td>
				<td class="ipfromval">
					<input type="text" name="<portlet:namespace/>ipBindingFromField" value="<%=recordMapping.getIpBindingFrom()==0?"":CommonUtils.getInstance().convertIpToString(recordMapping.getIpBindingFrom()) %>" class=" ipAddress"  id="<portlet:namespace/>ipBindingFrom"   />
					<input type="hidden" name="<portlet:namespace/>ipBindingFrom" value="" />							
				</td>
		</tr>				
			<tr >			
			<td><label><liferay-ui:message key="Send OTP Via"/></label></td>
			<td>		
				<select name="<portlet:namespace/>otpMethod"  class=""   >
					<option value=""><liferay-ui:message key="SELECT"/></option>
					<option value="SMS" <%=GetterUtil.getString(recordMapping.getOtpMethod()).equals("SMS")?"selected=selected":"" %>>SMS</option>
					<option value="EMAIL" <%=GetterUtil.getString(recordMapping.getOtpMethod()).equals("EMAIL")?"selected=selected":"" %>>EMAIL</option>
					<option value="BOTH" <%=GetterUtil.getString(recordMapping.getOtpMethod()).equals("BOTH")?"selected=selected":"" %>>BOTH </option>
				</select>
			</td>
			<td class="iptoval"><label><liferay-ui:message key="IPBINDINGTO"/></label></td>
			<td class="iptoval">
				<input type="text" class="ipAddress" name="<portlet:namespace/>ipBindingToIdField" value="<%=recordMapping.getIpBindingTo()==0?"":CommonUtils.getInstance().convertIpToString(recordMapping.getIpBindingTo()) %>" id="<portlet:namespace/>ipBindingTo"    />	 
				<input type="hidden" name="<portlet:namespace/>ipBindingTo" value="" />
			</td>						
		</tr>
			
		
	</table>
	<hr/>
	<div class="actions"> 
		<input type="submit"  id="save-button"  value="<liferay-ui:message key="SAVE"/>" onclick="return saveMappingForm()" />
		<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
	</div>
</form>
</fieldset>		

<script>
$(document).ready(function(){
	<% if(isParent) {%>
		$(".parentRoleAlert").remove();
		$("#parentRoleSel").removeClass('required');
	<% } %>	
});
</script>