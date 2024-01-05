$(".collapseButton").click(function () {
	console.log('collapseButton clicked');
    $header = $(this);
    var collapseId=$header.attr('data-toggle');
    $content = $('#'+collapseId);
    $content.slideToggle(500, function () {
    	$textElem=$header.find("i");
    	$textInfo=$header.find("span");
    	if($textElem.hasClass('fa-arrow-circle-down')){
    		$textElem.addClass( "fa-arrow-circle-up" ).removeClass( "fa-arrow-circle-down");
    		$textInfo.html('Less..');
    	}else{
    		$textElem.addClass( "fa-arrow-circle-down" ).removeClass( "fa-arrow-circle-up");
    		$textInfo.html('More..');
    	}
    });

});
$('#subscriptionIdentifier').change(function(){
	console.log('subscriptionIdentifier: ',$(this).val());
	
});
jQuery(document).ready(function() {
	$('#accordion').find('.accordion-toggle').click(function(){
      $(this).next().slideToggle('fast');
      $(".accordion-content").not($(this).next()).slideUp('fast');
    });
});
$( "#collapse" ).accordion({
    collapsible: true,
    active: false
});
/*
$(".toggleMenuButton").click(function() {
  $(".toggleMenu").toggle( "fold", 1000 );
});
*/