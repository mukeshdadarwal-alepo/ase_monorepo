<div id="main-content">
		<jsp:include page="scheduler_form.jsp"/>
		<jsp:include page="scheduler_list.jsp"/>
	<div id="dialog" title="Scheduler Help">	
	    <div style="background:#FFF;border:#ddd 1px solid;width:95%;padding:10px;overflow:auto;height:440px;">
			<jsp:include page="scheduler_help.jsp"/>
			
		</div>
	  	
	   <p style="padding-top:10px;"> 
	   <button type="button" onclick="return closeDialog(this)" id="cancel-button"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/></button>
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
