function doHighlight(bodyText, searchTerm, highlightStartTag, highlightEndTag) 
{
  
  if ((!highlightStartTag) || (!highlightEndTag)) {
    highlightStartTag = "<font style='color:blue; background-color:yellow;'>";
    highlightEndTag = "</font>";
  }  
 
  var newText = "";
  var i = -1;
  var lcSearchTerm = searchTerm.toLowerCase();
  var lcBodyText = bodyText.toLowerCase();
    
  while (bodyText.length > 0) {
    i = lcBodyText.indexOf(lcSearchTerm, i+1);
    if (i < 0) {
      newText += bodyText;
      bodyText = "";
    } else {
      // skip anything inside an HTML tag
      if (bodyText.lastIndexOf(">", i) >= bodyText.lastIndexOf("<", i)) {
        // skip anything inside a <script> block
        if (lcBodyText.lastIndexOf("/script>", i) >= lcBodyText.lastIndexOf("<script", i)) {
          newText += bodyText.substring(0, i) + highlightStartTag + bodyText.substr(i, searchTerm.length) + highlightEndTag;
          bodyText = bodyText.substr(i + searchTerm.length);
          lcBodyText = bodyText.toLowerCase();
          i = -1;
        }
      }
    }
  }  
  return newText;
}
function resetHighlight(bodyText, highlightStartTag, highlightEndTag) {
	 if ((!highlightStartTag) || (!highlightEndTag)) {
		    highlightStartTag = "<font style='color:blue; background-color:yellow;'>";
		    highlightEndTag = "</font>";
		  } 
	  bodyText = bodyText.replace(/(<font([^>]+)>)/ig,"");
	 
	 //bodyText = bodyText.replace(highlightEndTag,"");
	return bodyText;
}
function createAccordian(){
	jQuery(".accordion").accordion( {
		header : 'h5',
		autoHeight : false
	});
	$('.portlet-msg-accordian .head').click(function() {
		$(this).next().toggle('slow');
		return false;
	}).next().hide();
}

function addselect(select1,select2){	
	$('#'+select1+' option:selected').clone().appendTo('#'+select2);
}
function removeselect(select1,select2){
	$('#'+select2+' option:selected').each(function(){		
		if($(this).val().substring(0,1)!='-')
			$(this).remove();
	});
}
function upselect(obj){
	 $('#'+obj+' option:selected').each( function() {
         var newPos = $('#'+obj+' option').index(this) - 1;
         if (newPos > -1) {
        
             $('#'+obj+' option').eq(newPos).before("<option value='"+$(this).val()+"' style='"+$(this).attr('style')+"' selected='selected'>"+$(this).text()+"</option>");
             $(this).remove();
         }
     });
};
function downselect(obj){
	 var countOptions = document.getElementById(obj).options.length;
     $('#'+obj+' option:selected').each( function() {
         var newPos = $('#'+obj+' option').index(this) + 1;
         if (newPos < countOptions) {
             $('#'+obj+' option').eq(newPos).after("<option value='"+$(this).val()+"' style='"+$(this).attr('style')+"' selected='selected'>"+$(this).text()+"</option>");
             $(this).remove();
         }
     });

};


function onSuccessExecute(data){		
	oTableevent.draw(true);	
	loadTreeView();
}
