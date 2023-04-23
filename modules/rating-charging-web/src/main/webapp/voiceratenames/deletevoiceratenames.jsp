<%@ include file="../init.jsp" %>

<script>
	
function  goToVoiceRatePage(){
	location.href='<%=renderURL.toString()%>';
}	

</script>
<form id="deletevoiceratenames-fm" action="<%=actionURL %>" method="POST">
	<fieldset>
			<legend></legend>
		<alepo-core:div>
			<jsp:include page="/voiceratenames/voiceratenames_list.jsp"></jsp:include>
			<alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" onclick="goToVoiceRatePage()"/>
		</alepo-core:div>
	</fieldset>
</form>	