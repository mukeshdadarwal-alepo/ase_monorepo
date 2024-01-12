


<%@page import="javax.portlet.PortletURL"%>

<script type="text/javascript">
	function validateForm(){
		var toVal=jQuery("#contactdetails-fm<%=updatePage%> #email").val();
		//alert(toVal)
		if(toVal!=''){
			var toValArray = new Array();
			toValArray = toVal.split(",");
			var retVal;
			for(var i=0;i<=toValArray.length;i++){
				if (echeck(toValArray[i])==false){
					 alert("Invalid E-mail ID");
					return false
				}
			}
			return retVal;
		}else{
			return true;
		}
	}
	
	function echeck(str) {
		var at="@"
		var dot="."
		var lat=str.indexOf(at)
		var lstr=str.length
		var ldot=str.indexOf(dot)
		if (str.indexOf(at)==-1){
		   return false
		}

		if (str.indexOf(at)==-1 || str.indexOf(at)==0 || str.indexOf(at)==lstr){
		   return false
		}

		if (str.indexOf(dot)==-1 || str.indexOf(dot)==0 || str.indexOf(dot)==lstr){
		    return false
		}

		 if (str.indexOf(at,(lat+1))!=-1){
		    return false
		 }

		 if (str.substring(lat-1,lat)==dot || str.substring(lat+1,lat+2)==dot){
		    return false
		 }

		 if (str.indexOf(dot,(lat+2))==-1){
		    return false
		 }
		
		 if (str.indexOf(" ")!=-1){
		    return false
		 }

 		 return true					
	}
	
</script>

<style type="text/css">
.contactdetails-fm input[type="text"],input[type="password"] {
	width: 185px;
}
.contactdetails-fm textarea 
{
    height: 30px;
	width: 185px;
    min-width: 80px;
}
.contactdetails-fm select {
 min-width: 192px;
 width: 185px;
 max-width: 192px;
}
</style>
<div id="contactdetails<%=updatePage%>">
<fieldset>
	<legend><liferay-ui:message key="CONTACT_DETAILS"/></legend>
	<form id="contactdetails-fm<%=updatePage%>" name="<portlet:namespace/>fm" method="POST" class="contactdetails-fm">
		<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
		<table class="taglib-search-iterator" width="100%">
			<tr>
				<td width="50%" >
					<table>
						<tr>
							<td width="25%"><label><liferay-ui:message key="PHONE_HOME" /></label><%=getRequiredFont("phoneHome")%></td>
							<td width="25%">
								<input type="text" name="<portlet:namespace/>phoneHome"
									id="phonehome" class="<%=getRequiredClass("phoneHome")%> "
									<%=getDisabled("phoneHome")%>
									value="<%=userDetailsHistoryObject.getPhoneHome()%>" />
							</td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="PHONE_WORK" /></label><%=getRequiredFont("phoneWork")%></td>
							<td>
								<input type="text" name="<portlet:namespace/>phoneWork"
									id="phonework" class="<%=getRequiredClass("phoneWork")%>"
									<%=getDisabled("phoneWork")%>
									value="<%=userDetailsHistoryObject.getPhoneWork()%>" />
							</td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="PHONE_FAX" /></label><%=getRequiredFont("phoneFax")%></td>
							<td>
								<input type="text" name="<portlet:namespace/>phoneFax"
									id="phonefax" class="<%=getRequiredClass("phoneFax")%>"
									<%=getDisabled("phoneFax")%>
									value="<%=userDetailsHistoryObject.getPhoneFax()%>" />
							</td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="FAX_HOME" /></label><%=getRequiredFont("faxHome")%></td>
							<td>
								<input type="text" name="<portlet:namespace/>faxHome"
									id="faxHome" class="<%=getRequiredClass("faxHome")%>"
									<%=getDisabled("faxHome")%>
									value="<%=userDetailsHistoryObject.getFaxHome()%>" />
							</td>
						</tr>
					</table>
				</td>
				<td width="50%">
					<table>
						<tr>
							<td width="25%"><label><liferay-ui:message key="EMAIL" /></label><%=getRequiredFont("email")%></td>
							<td width="25%">
								<input type="text" name="<portlet:namespace/>email" maxlength="128" id="email" 
									class="<%=getRequiredClass("email")%>" <%=getDisabled("email")%>
									value="<%=userDetailsHistoryObject.getEmail()%>" />
							</td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="CUSTOM_INFO5" /></label><%=getRequiredFont("customInfo5")%></td>
							<td>
								<input type="text" name="<portlet:namespace/>customInfo5"
									id="customInfo5" class="<%=getRequiredClass("customInfo5")%>"
									<%=getDisabled("customInfo5")%>
									value="<%=userDetailsHistoryObject.getCustomInfo5()%>" />
							</td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="CUSTOM_INFO6" /></label><%=getRequiredFont("customInfo6")%></td>
							<td>
								<input type="text" name="<portlet:namespace/>customInfo6"
									id="customInfo6" class="<%=getRequiredClass("customInfo6")%>"
									<%=getDisabled("customInfo6")%>
									value="<%=userDetailsHistoryObject.getCustomInfo6()%>" />
							</td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="CUSTOMER_DETAILS_MOBILE" /></label><%=getRequiredFont("mobile")%></td>
							<td>
								<input type="text" name="<portlet:namespace/>mobile" id="mobile"
									class="<%=getRequiredClass("mobile")%> digits"
									<%=getDisabled("mobile")%>
									value="<%=userDetailsHistoryObject.getMobile()%>"
									class="mobile" />
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
	</form>
</fieldset>

</div>



<script>
<% if(!updatePage.equals("")){%>
$(document).ready(function() {
	makeAjaxSubmit('contactdetails-fm<%=updatePage%>', false, true);
});	
function onSuccessExecute(data){		
	$("#contactdetails-fm<%=updatePage%> input,#contactdetails-fm<%=updatePage%> textarea").each(function(){
		$("#contactdetails-fm [name="+jQuery(this).attr('name')+"]").val(jQuery(this).val());			
	});	
	$("#contactdetails-fm<%=updatePage%> select").each(function(){
		var val = jQuery(":selected",this).text();
		if(val =='-- Select --')val="";
		$("#contactdetails-fm [name="+jQuery(this).attr('name')+"]").hide().next().html("<input type='text' readonly='readonly' value='"+val+"' />");
	});	
}
<% }else{%>
$(document).ready(function() {
	jQuery(".changeBut2").click(function(){
		popup('<liferay-ui:message key="CONTACT_DETAILS"/>','<%=updateUrl%>');		
	});
$("#contactdetails-fm<%=updatePage%> input,#contactdetails-fm<%=updatePage%> textarea").each(function(){
	jQuery(this).attr('readonly','readonly');			
});	
$("#contactdetails-fm<%=updatePage%> select").each(function(){
	var val = jQuery(":selected",this).text();
	if(val =='-- Select --')val="";
	$("#contactdetails-fm [name="+jQuery(this).attr('name')+"]").hide().next().html("<input type='text' readonly='readonly' value='"+val+"' />");	
});	
});	
<% }%>
</script>


