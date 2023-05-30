<%@ include file="../init.jsp" %>

<script>
	
function  goToVoiceRatePage(){
	location.href='<%=renderURL.toString()%>';
}	

</script>
<form id="deletevoiceratenames-fm" action="<%=actionURL %>" method="POST">
		<alepo-core:div>
			<jsp:include page="/voiceratenames/voiceratenames_list.jsp"></jsp:include>
			<alepo-core:button id="cancel-button" class="cancel-button float-right" languageKey="CANCEL" onclick="goToVoiceRatePage()"/>
		</alepo-core:div>
</form>	