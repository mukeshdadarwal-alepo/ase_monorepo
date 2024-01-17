<jsp:directive.include file="../init.jsp" />

	<customfields:customfields entity="SubscriberDetail" recordId="0" />
	<hr/><br/>
	<customfields:customfields entity="Subscriber" recordId="0" />

	<script>
$(document).ready(function() {
  $('#showMoreDivSubscriberDetail').on('click', function() {
	  $('.tab-content').removeAttr('style');
	  $('.tab-content').attr('style', 'height: auto');
  });

  $('#showLessLink').on('click', function() {
	  $('.tab-content').removeAttr('style');
	  $('.tab-content').attr('style', 'height: auto');
  });
   $('#showMoreLink').on('click', function() {
	   $('.tab-content').removeAttr('style');
	   $('.tab-content').attr('style', 'height: auto');
  });
   $('#showLessDivSubscriber').on('click', function() {
	   $('.tab-content').removeAttr('style');
	   $('.tab-content').attr('style', 'height: auto');
  });
});
</script>