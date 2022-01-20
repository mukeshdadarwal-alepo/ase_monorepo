<div id="main-content">
	<fieldset>
		<legend><label><liferay-ui:message key="SCHEDULE_EVENT"/></label> </legend>
			<jsp:include page="scheduler_form.jsp"/>
	</fieldset>
	<fieldset>
		<legend><label><liferay-ui:message key="SCHEDULE_EVENT_LIST"/></label> </legend>
			<jsp:include page="scheduler_list.jsp"/>
	</fieldset>
	
	<div id="dialog" title="Scheduler Help">	
	    <div style="background:#FFF;border:#ddd 1px solid;width:95%;padding:10px;overflow:auto;height:440px;">
			<jsp:include page="scheduler_help.jsp"/>
			
		</div>
	  	
	   <p style="padding-top:10px;"> 
	   <input type="button" onclick="return closeDialog(this)" value="Cancel" id="cancel-button" />
	   </p>
   
	</div>
	
	
</div>
<script>
jQuery(document).ready(function() {	
$( "#dialog" ).dialog({
    autoOpen: false,           
    height:550,
    width:900,
    model:true    
	});
});
function closeDialog(elem){
	$( "#dialog" ).dialog( "close" );
}

</script>
