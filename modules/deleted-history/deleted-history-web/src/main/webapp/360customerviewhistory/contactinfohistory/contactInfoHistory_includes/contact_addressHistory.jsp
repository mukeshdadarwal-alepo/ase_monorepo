<script type="text/javascript">
                  jQuery(
                        function () {
                              new Liferay.DynamicSelect(
                                    [
                                          {
                                                select: "<portlet:namespace/>country",
                                                selectId: "countryId",
                                                selectDesc: "nameCurrentValue",
                                                selectVal: "<%=userDetailsHistoryObject.getCountry() %>",
                                                selectData: Liferay.Address.getCountries
                                          },
                                          {
                                                select: "<portlet:namespace/>state",
                                                selectId: "regionId",
                                                selectDesc: "name",
                                                selectVal: "<%=userDetailsHistoryObject.getState()%>",
                                                selectData: Liferay.Address.getRegions
                                          }
                                    ]
                              );
                        }
                  );
</script>
<div id="addressdetails<%=updatePage%>">

<fieldset>
	<legend><liferay-ui:message key="ADDRESS_DETAILS"/></legend>
	<form id="addressdetails-fm<%=updatePage%>" name="<portlet:namespace/>fm" method="POST" class="addressdetails-fm">
		<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
		<div class="container-fluid">
				<div class="row px-4" >
                    <div class="col-md-6 pb-2" <%=getDisplay("address1")%>>
                        <div class="row">
                            <label><liferay-ui:message key="ADDRESS1" /></label><%=getRequiredFont("address1")%>
                        </div>
                        <div class="row">
                            <input type="text" name="<portlet:namespace/>address1" class="<%=getRequiredClass("address1")%>" <%=getDisabled("address1")%> value="<%=userDetailsHistoryObject.getEncryptedAddress1()%>" />
                        </div>
                    </div>
                    
                    <div class="col-md-6 pb-2" <%=getDisplay("country")%> >
                        <div class="row">
                            <label for="country"><liferay-ui:message key="COUNTRY" /><%=getRequiredFont("country")%></label>
                        </div>
                        <div class="row">
                            <select name="<portlet:namespace/>country" id="<portlet:namespace/>country"  class="<%=getRequiredClass("country")%>" <%=getDisabled("country")%>></select>
                        </div>
                    </div>
                    
                    <div class="col-md-6 pb-2" <%=getDisplay("address2")%>>
                        <div class="row">
                            <label><liferay-ui:message key="ADDRESS2" /></label><%=getRequiredFont("address2")%>
                        </div>
                        <div class="row">
                                <input type="text" name="<portlet:namespace/>address2" class="<%=getRequiredClass("address2")%>" <%=getDisabled("address2")%> value="<%=userDetailsHistoryObject.getEncryptedAddress2()%>" />
                        </div>
                    </div>
                    
                    <div class="col-md-6 pb-2" <%=getDisplay("state")%>>
                        <div class="row">
                            <label for="state"><liferay-ui:message key="STATE" /><%=getRequiredFont("state")%></label>
                        </div>
                        <div class="row">
                            <select id="<portlet:namespace/>state"  class="<%=getRequiredClass("state")%>" name="<portlet:namespace/>state" <%=getDisabled("state")%>></select>
                        </div>
                    </div>

                    <div class="col-md-6 pb-2" <%=getDisplay("city")%>>
                        <div class="row">
                            <label><liferay-ui:message key="CITY" /></label><%=getRequiredFont("city")%>
                        </div>
                        <div class="row">
                            <input type="text" name="<portlet:namespace/>city" class="<%=getRequiredClass("city")%>" <%=getDisabled("city")%> value="<%=userDetailsHistoryObject.getEncryptedCity()%>" />
                        </div>
                    </div>

                    <div class="col-md-6 pb-2" <%=getDisplay("zip")%>>
                        <div class="row">
                            <label><liferay-ui:message key="ZIP" /></label><%=getRequiredFont("zip")%>
                        </div>
                        <div class="row">
                            <input type="text" name="<portlet:namespace/>zip" class="<%=getRequiredClass("zip")%> digits" <%=getDisabled("")%> value="<%=userDetailsHistoryObject.getEncryptedZip()%>" />
                        </div>
                    </div>
				</div>
		</div>
	</form>
</fieldset>
</div>

<script>
<% if(!updatePage.equals("")){%>
$(document).ready(function() {
	makeAjaxSubmit('addressdetails-fm<%=updatePage%>', false, true);
	$('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>country]').val('<%=userDetailsHistoryObject.getCountry()%>');
	loadState('<%=userDetailsHistoryObject.getCountry()%>', $('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>country]').attr('stateElementName'));
	$('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>state]').val('<%=userDetailsHistoryObject.getState()%>');
});	
function onSuccessExecute(data){		
	$("#addressdetails-fm<%=updatePage%> input,#addressdetails-fm<%=updatePage%> textarea").each(function(){
		$("#addressdetails-fm [name="+jQuery(this).attr('name')+"]").val(jQuery(this).val());			
	});	
	$("#addressdetails-fm<%=updatePage%> select").each(function(){
		var val = jQuery(":selected",this).text();
		if(val =='-- Select --')val="";
		$("#addressdetails-fm [name="+jQuery(this).attr('name')+"]").hide().next().html("<input type='text' readonly='readonly' value='"+val+"' />");
	});
	
	
}
<% }else{%>
$(document).ready(function() {
	$('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>country]').val('<%=userDetailsHistoryObject.getCountry()%>');
	loadState('<%=userDetailsHistoryObject.getCountry()%>', $('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>country]').attr('stateElementName'));
	$('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>state]').val('<%=userDetailsHistoryObject.getState()%>');
	jQuery(".changeBut1").click(function(){
		popup('<liferay-ui:message key="ADDRESS_DETAILS"/>','<%=updateUrl%>');			
});
$("#addressdetails-fm<%=updatePage%> input,#addressdetails-fm<%=updatePage%> textarea").each(function(){
	jQuery(this).attr('readonly','readonly');			
});	
$("#addressdetails-fm<%=updatePage%> select").each(function(){
	var val = jQuery(":selected",this).text();
	if(val =='-- Select --')val="";
	$("#addressdetails-fm [name="+jQuery(this).attr('name')+"]").hide().next().html("<input type='text' readonly='readonly' value='"+val+"' />");	
});	
});	
<% }%>
</script>