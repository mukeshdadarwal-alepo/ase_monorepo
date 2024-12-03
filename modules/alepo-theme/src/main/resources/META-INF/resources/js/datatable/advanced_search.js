function doSearch(datatableName, formId){
	var actionHTML;
	actionHTML = $('.actions', '#' + formId).html();
	$('.actions', '#' + formId).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
	getSearchCriteria(formId)
	call_ajax_search(datatableName);
	$('.actions', '#' + formId).html(actionHTML);
}

function getSearchCriteria(formId){
	formId = '#' + formId;
	var columns='';
	var values='';
	var conditions='';
	$(".search", formId).each(function(){
		if($.trim(this.value).length > 0){
            columns = columns + $(this).attr('name') + ",";
			if (($(this).hasClass('sqlDate')) && $.trim(this.value).length > 0)
			{
				values = values + "[d]" + $(this).val() + ",";
			}
			else if (($(this).hasClass('ipAddress')) && $.trim(this.value).length > 0)
			{
				values = values + "[ip]" + $(this).val() + ",";
			}
			else if (($(this).hasClass('aipAddress')) && $.trim(this.value).length > 0)
			{
				values = values + "[aip]" + $(this).val() + ",";
			}
			else 
			{
				try
			  	{
					var src = $(this).val();
					values = values + src.toString().split(',').join('@') + ",";
			  	}
				catch(err)
			  	{
			  		//Handle errors here
			  	}
			
			}
			var conditionId = $(this).attr('searchCondition');
			try
			{
				if ($('#' + conditionId).val() != 'undefined' && $('#' + conditionId).val().length > 0 ){
					conditions = conditions + $('#' + conditionId).val() + ",";
				}
				else{
					conditions = conditions + "eq" + ",";
				}
			}
			catch(Err){
				conditions = conditions + "eq" + ",";
			}
		}
	});
	//columns = encryptDecryptAlgorithm(columns);
	searchColumns= columns;
	searchValues=values;
	searchConditions=conditions;
	var output = new Object(); 
	output['SEARCH_COLUMNS'] = columns;
	output['SEARCH_VALUES'] = values;
	output['SEARCH_CONDITIONS'] = conditions;
	return output;
}

function doReset(datatableName, formId){
	resetForm(formId);
	formId = '#' + formId;
	call_ajax_search(datatableName);
}

function resetForm(formId){
	// multiselect
	
	let checkBoxes = $('.multiSelectOptions input[type="checkbox"]');
	checkBoxes.prop('checked', false);
	$('#hiddenCriteria').remove();
    formId = '#' + formId;
    $(':text, :password, :file, textarea', formId).each(function(){
        if ( !$(this).hasClass('fixed')){
        	$(this).val('');
        }
    });
    $(':input', formId).removeAttr('checked');    
    $("select", formId).each(function() {
        if ( !$(this).hasClass('fixed')){
            $(this).val(jQuery('option:first',$(this)).val());
        }
    });
    try{
    	$('input.multiSelect', formId).each(function(){
    		($(this).next(".multiSelectOptions")).multiSelectUpdateSelected({ oneOrMoreSelected: '*',showTooltip:true, noneSelected :'Select options' });    		
    	});
	}catch(e){
		
	}
	excludeReset();
    /*setTimeout(function(){
			$("select").each(function(){$(this).trigger("liszt:updated");});	
	},100);*/
}
function excludeReset()
{}
function hideSearch(searchForm, listForm){
	$('.search-button', listForm).show();
	$(searchForm).parent().parent().removeClass('show');
	if($('.alepo-list-search').attr('aria-expanded')=='true')
	{
		$('.alepo-list-search').addClass("collapsed");
	}
	else
	{
	  $('.alepo-list-search').removeClass("collapsed");
	}
	$('[name="check"]').show();
}

function syncAccordionIcon() {
    $('.alepo-list-search').each(function() {
        const accordionToggle = $(this).find('.accordion-toggle');
        const collapseElement = $($(this).data('target'));

        // Check if the collapse is actually shown
        if (collapseElement.hasClass('show')) {
            // Accordion is open
            accordionToggle.removeClass('collapsed');
            $(this).attr('aria-expanded', 'true');
        } else {
            // Accordion is closed
            accordionToggle.addClass('collapsed');
            $(this).attr('aria-expanded', 'false');
        }
    });
}

function showSearch(searchForm, listForm) {
    $(searchForm).parent().parent().addClass('show');
    $('.search-button', listForm).hide();
    $('[name="check"]').hide();

    // Sync icon with current state
    syncAccordionIcon();
}

function toggleSearch(searchForm, listForm){
	$(searchForm).parent('fieldset').toggle();
	$('.search-button', listForm).toggle();
}
