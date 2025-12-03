 <script type="text/javascript">
$(document).ready(function() {
    $('.btn-add').click(function(){
		var to = $(this).attr('to');
		if($('[name=' + to + ']').val() == null)
		{
			$('[name=' + to + ']').html('');
		}
		var from = $(this).attr('from');
        $('[name=' + from + '] option:selected').each( function() {
            if($('#defaultValue').val()=="")
            {
	        	$('[name=' + to + ']').append("<option value='"+ $('#dataTypes').val() + $(this).val()+"' selected='selected'>"+$('#dataTypes').val() + $(this).text()+"</option>");
	        }
	        else
	        {
	        	$('[name=' + to + ']').append("<option value='"+$(this).val()+"="+$('#defaultValue').val()+"' selected='selected'>"+$(this).text()+"="+$('#defaultValue').val()+"</option>");
	        }
            $(this).remove();
        });
        $('[name=' + from + '] option:first').attr('selected', 'selected');
        $('#defaultValue').val('');
        $('#dataTypes option:first').attr('selected', 'selected');
        selectOption(to);
    });
    $('.btn-remove').click(function(){
    	var to = $(this).attr('to');
        var from = $(this).attr('from');
        $('[name=' + to + '] option:selected').each( function() {
        	var values = $(this).val().split("=");
	  		var text = $(this).val().split("=");
	  		//alert(pattern.test($(this).val())+" "+$(this).val().lastIndexOf("]")+" "+$(this).val().length+" " + $(this).val().substr($(this).val().lastIndexOf("]")+1, $(this).val().length));
	  		if(values.length==1 && text.length==1)
	  		{
	   			$('[name=' + from + ']').append("<option value='"+$(this).val().substr($(this).val().lastIndexOf("]")+1, $(this).val().length)+"' selected='selected'>"+$(this).text().substr($(this).text().lastIndexOf("]")+1, $(this).text().length)+"</option>");				
	   		}
	   		else
	   		{
	   			$('[name=' + from + ']').append("<option value='"+values[0]+"' selected='selected'>"+text[0]+"</option>");				
	   		}
            $(this).remove();
        });
        selectOption(to);
    });
    $('.btn-up').bind('click', function() {
    	var to = $(this).attr('to');
        var from = $(this).attr('from');
        $('[name=' + to + '] option:selected').each( function() {
            var newPos = $('[name=' + to + '] option').index(this) - 1;
            if (newPos > -1) {
                $('[name=' + to + '] option').eq(newPos).before("<option value='"+$(this).val()+"' selected='selected'>"+$(this).text()+"</option>");
                $(this).remove();
            }
        });
    });
    $('.btn-down').bind('click', function() {
    	var to = $(this).attr('to');
        var from = $(this).attr('from');
        var countOptions = document.getElementById("banksToDeduct").options.length;
        $('[name=' + to + '] option:selected').each( function() {
            var newPos = $('[name=' + to + '] option').index(this) + 1;
            if (newPos < countOptions) {
                $('[name=' + to + '] option').eq(newPos).after("<option value='"+$(this).val()+"' selected='selected'>"+$(this).text()+"</option>");
                $(this).remove();
            }
        });
    });
});

function selectOption(theSel)
{
$("#"+theSel+" option").each( function(i) {
$(this).attr("selected","selected");
});
}
</script>