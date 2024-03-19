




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
	<div class="card">
	<form id="contactdetails-fm<%=updatePage%>" name="<portlet:namespace/>fm" method="POST" class="contactdetails-fm">
		<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
		<div class="row px-4 taglib-search-iterator">
			<div class="col-md-6 pb-2">
				<div class="row">
					<div class="row">
						<div class="row"><label><liferay-ui:message key="PHONE_HOME" /></label><%=getRequiredFont("phoneHome")%></div>
						<div class="row">
							<input type="text" name="<portlet:namespace/>phoneHome"
								id="phonehome" class="<%=getRequiredClass("phoneHome")%> "
								<%=getDisabled("phoneHome")%>
								value="<%=userDetailsHistoryObject.getPhoneHome()%>" />
						</div>
					</div>
					<div class="row">
						<div class="row"><label><liferay-ui:message key="PHONE_WORK" /></label><%=getRequiredFont("phoneWork")%></div>
						<div class="row">
							<input type="text" name="<portlet:namespace/>phoneWork"
								id="phonework" class="<%=getRequiredClass("phoneWork")%>"
								<%=getDisabled("phoneWork")%>
								value="<%=userDetailsHistoryObject.getPhoneWork()%>" />
						</div>
					</div>
					<div class="row">
						<div class="row"><label><liferay-ui:message key="PHONE_FAX" /></label><%=getRequiredFont("phoneFax")%></div>
						<div class="row">
							<input type="text" name="<portlet:namespace/>phoneFax"
								id="phonefax" class="<%=getRequiredClass("phoneFax")%>"
								<%=getDisabled("phoneFax")%>
								value="<%=userDetailsHistoryObject.getPhoneFax()%>" />
						</div>
					</div>
					<div class="row">
						<div class="row"><label><liferay-ui:message key="FAX_HOME" /></label><%=getRequiredFont("faxHome")%></div>
						<div class="row">
							<input type="text" name="<portlet:namespace/>faxHome"
								id="faxHome" class="<%=getRequiredClass("faxHome")%>"
								<%=getDisabled("faxHome")%>
								value="<%=userDetailsHistoryObject.getFaxHome()%>" />
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<div class="row">
						<div class="row"><label><liferay-ui:message key="EMAIL" /></label><%=getRequiredFont("email")%></div>
						<div class="row">
							<input type="text" name="<portlet:namespace/>email" maxlength="128" id="email" 
								class="<%=getRequiredClass("email")%>" <%=getDisabled("email")%>
								value="<%=userDetailsHistoryObject.getEmail()%>" />
						</div>
					</div>
					<div class="row">
						<div class="row"><label><liferay-ui:message key="CUSTOM_INFO5" /></label><%=getRequiredFont("customInfo5")%></div>
						<div class="row">
							<input type="text" name="<portlet:namespace/>customInfo5"
								id="customInfo5" class="<%=getRequiredClass("customInfo5")%>"
								<%=getDisabled("customInfo5")%>
								value="<%=userDetailsHistoryObject.getCustomInfo5()%>" />
						</div>
					</div>
					<div class="row">
						<div class="row"><label><liferay-ui:message key="CUSTOM_INFO6" /></label><%=getRequiredFont("customInfo6")%></div>
						<div class="row">
							<input type="text" name="<portlet:namespace/>customInfo6"
								id="customInfo6" class="<%=getRequiredClass("customInfo6")%>"
								<%=getDisabled("customInfo6")%>
								value="<%=userDetailsHistoryObject.getCustomInfo6()%>" />
						</div>
					</div>
					<div class="row">
						<div class="row"><label><liferay-ui:message key="CUSTOMER_DETAILS_MOBILE" /></label><%=getRequiredFont("mobile")%></div>
						<div class="row">
							<input type="text" name="<portlet:namespace/>mobile" id="mobile"
								class="<%=getRequiredClass("mobile")%> digits"
								<%=getDisabled("mobile")%>
								value="<%=userDetailsHistoryObject.getMobile()%>"
								class="mobile" />
						</div>
					</div>
				</div>
			</div>
		</div>
	</form>
</div>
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
		modalPopup('<liferay-ui:message key="CONTACT_DETAILS"/>','<%=updateUrl%>');		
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

