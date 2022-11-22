if(jQuery) (function($){

  $.extend($.fn, {
    multiSelect: function(o, callback) {
      // Default options
      if( !o ) var o = {};
      if( o.selectAll == undefined ) o.selectAll = true;
      if( o.selectAllText == undefined ) o.selectAllText = "Select All";
      if( o.noneSelected == undefined ) o.noneSelected = 'Select options';
      if( o.oneOrMoreSelected == undefined ) o.oneOrMoreSelected = '% selected';
      if( o.focusTimeout == undefined ) o.focusTimeout = 250;
      if( o.showConfirmation == undefined ) o.showConfirmation = false;

      // Initialize each multiSelect
      $(this).each( function() {
        var select = $(this);		
		var className = $(this).attr('class');
		var disabled = "";		
		if($(this).is(":disabled")){
			disabled= "disabled=disabled";
		}
		var searchConditionAttr = "";
		if($(this).attr("searchCondition")!=null){
			searchConditionAttr = $(this).attr("searchCondition");
		}
		$(this).removeAttr("disabled");
        var html = '<input type="text" readonly="readonly" '+disabled+' class="multiSelect" id="'+$(select).attr('name')+'_display" value="" style="cursor: default;" />';
        html += '<div class="multiSelectOptions" style="position: absolute; z-index: 99999; display: none;">';
        html += '<div style="background:#ffffff;padding:2px;margin-bottom: 1px;"><input type="text" class="searchcontainer" style="height:34px;width: 100% !important;" /> </div>';
        if( o.selectAll ) html += '<label class="selectAll"><input type="checkbox" class="selectAll" />' + o.selectAllText + '</label>';
        var selectedValues = "";
        $(select).find('OPTION').each( function() {
        	 if( $(this).val() != '' ) {
           	  if($(this).is(":disabled")){
           		  html += '<label style="color:red">' + $(this).html() + '</label>';
           	  }else{
   		            html += '<label><input type="checkbox" name="' + $(select).attr('name')+"_Check" + '" value="' + $(this).val() + '" optionval="'+$(this).html()+'"';
   		            if( $(this).attr('selected') ) {
   		            	selectedValues += selectedValues==""?$(this).val():","+$(this).val();
   		            	html += ' checked="checked"';
   		            }
   		            html += ' />' + $(this).html() + '</label>';
           	  }
             }
        });
			className = className.replace("searchMultiSelect","");
        html += '<input searchCondition="'+searchConditionAttr+'" class="'+className.replace("required","")+'" '+disabled+' type="hidden" name="'+$(select).attr('name')+'" value="'+selectedValues+'" />';
        html += '</div>';
        

        if( o.showConfirmation != false ) {
          html += '<div class="multiSelectConfirmation" style="position: absolute; z-index: 99999; display: none;">';
          html += '<a href="#">' + o.showConfirmation + '</a>';
          html += '</div>';
        }	
	
		var tooltipOpt = $('<input id="'+$(select).attr("name")+'" class="multiselect_hidden_required '+className.replace("search","")+'" '+disabled+'  type="hidden" name="'+$(select).attr("name")+'_hidden" value="'+selectedValues+'" />');			
		$(select).after(tooltipOpt);
		
		
	    $(select).after(html);		
		/*
	    $(tooltipOpt).click(function(event){
			var values = "";
			$("label",$(this).prev()).each(function(){				
				if($(this).hasClass("checked")&&!$(this).hasClass("selectAll")){
					values += values==""?$(this).text(): ", "+$(this).text();
				}		
			});
			if(values==""){
				values = "Nothing has been selected";
			}
			Liferay.Portal.ToolTip.show(event,this,values);
				return false;
		});	*/
        // Events
        var currentMultiSelect = $(select).next('.multiSelect');
         $(currentMultiSelect).next().find(".searchcontainer").bind('keyup',function(){
			var val = $(this).val();
			$(this).parent().parent().find('label').each(function(){
				var lableText = $(this).text();
				if(lableText.toUpperCase().indexOf(val.toUpperCase())!=-1){
					$(this).show();
				}else{
					$(this).hide();
				}
			});
		});
		currentMultiSelect.mouseover( function(event) {
          $(this).addClass('hover');
           	var values = "";
			$("label",$(this).next(".multiSelectOptions")).each(function(){				
				if($(this).hasClass("checked")&&!$(this).hasClass("selectAll")){
					values += values==""?$(this).text(): ", "+$(this).text();
				}		
			});
			if(values==""){
				values = "Nothing has been selected";
			}
			Liferay.Portal.ToolTip.show(event,this,values);
				
        }).mouseout( function() {
          $(this).removeClass('hover');
        }).click( function() {
          // Show/hide on click
          if( $(this).hasClass('active') ) {
            $(this).multiSelectOptionsHide();
          } else {
			
            $(this).multiSelectOptionsShow( o );
          }
          return false;
        }).focus( function() {
          // So it can be styled with CSS
          $(this).addClass('focus');
        }).blur( function() {
          // So it can be styled with CSS
          $(this).removeClass('focus');
        });

        // add the hover to the multiSelectOptions
        currentMultiSelect.next('.multiSelectOptions').mouseover( function() {
          $(this).addClass('hover');
        }).mouseout( function() {
          $(this).removeClass('hover');
        }).next('.multiSelectConfirmation').mouseover( function() {
          $(this).addClass('hover');
        }).mouseout( function() {
          $(this).removeClass('hover');
        }).find( 'a' ).click( function() {
          currentMultiSelect.trigger('click');
        });

        // Determine if Select All should be checked initially
        if( o.selectAll ) {
          var sa = true;
          currentMultiSelect.next('.multiSelectOptions').find('INPUT:checkbox').not('.selectAll').each( function() {
            if( !$(this).is(':checked') ) sa = false;
          });
          if( sa ) currentMultiSelect.next('.multiSelectOptions').find('INPUT.selectAll').prop('checked', true).parent().addClass('checked');
        }

        // Handle Select All
        currentMultiSelect.next('.multiSelectOptions').find('INPUT.selectAll').click( function() {
        
          if( $(this).is(':checked') ) {
        	  $(this).parent().parent().find('INPUT:checkbox').prop('checked', true).parent().addClass('checked'); 
          	}else{
        	  $(this).parent().parent().find('INPUT:checkbox').prop('checked', false).parent().removeClass('checked');
          	}
          // setvalues
          var allSelectVal = ""; 
          $(this).parent().parent().find('INPUT:checkbox').not("INPUT.selectAll").each(function(){
        	  if( $(this).is(':checked') ) {
        		  allSelectVal += allSelectVal==""?$(this).val():","+$(this).val();
        	  }
          });
          $("input[type=hidden][name='"+$(select).attr("name")+"']").val(allSelectVal);
        });

        // Handle checkboxes
        currentMultiSelect.next('.multiSelectOptions').find('INPUT:checkbox').click( function() {
          $(this).parent().parent().multiSelectUpdateSelected(o);
          $(this).parent().parent().find('LABEL').removeClass('checked').find('INPUT:checked').parent().addClass('checked');
          $(this).parent().parent().prev('.multiSelect').focus();
          if( !$(this).attr('checked') ) $(this).parent().parent().find('INPUT:checkbox.selectAll').attr('checked', false).parent().removeClass('checked');
          if( callback ) callback($(this));
        });

        // Initial display
        currentMultiSelect.next('.multiSelectOptions').each( function() {
          $(this).multiSelectUpdateSelected(o);
          $(this).find('INPUT:checked').parent().addClass('checked');
        });

        // Handle hovers
        currentMultiSelect.next('.multiSelectOptions').find('LABEL').mouseover( function() {
          $(this).parent().find('LABEL').removeClass('hover');
          $(this).addClass('hover');
        }).mouseout( function() {
          $(this).parent().find('LABEL').removeClass('hover');
        });

        // Keyboard
        currentMultiSelect.keydown( function(e) {
          // Is dropdown visible?
          if( $(this).next('.multiSelectOptions').is(':visible') ) {
            // Dropdown is visible
            // Tab
            if( e.keyCode == 9 ) {
              $(this).addClass('focus').trigger('click'); // esc, left, right - hide
              $(this).focus().next(':input').focus();
              return true;
            }

            // ESC, Left, Right
            if( e.keyCode == 27 || e.keyCode == 37 || e.keyCode == 39 ) {
              // Hide dropdown
              $(this).addClass('focus').trigger('click');
            }
            // Down
            if( e.keyCode == 40 ) {
              if( !$(this).next('.multiSelectOptions').find('LABEL').hasClass('hover') ) {
                // Default to first item
                $(this).next('.multiSelectOptions').find('LABEL:first').addClass('hover');
              } else {
                // Move down, cycle to top if on bottom
                $(this).next('.multiSelectOptions').find('LABEL.hover').removeClass('hover').next('LABEL').addClass('hover');
                if( !$(this).next('.multiSelectOptions').find('LABEL').hasClass('hover') ) {
                  $(this).next('.multiSelectOptions').find('LABEL:first').addClass('hover');
                }
              }

              // Adjust the viewport if necessary
              $(this).multiSelectAdjustViewport($(this) );

              return false;
            }
            // Up
            if( e.keyCode == 38 ) {
              if( !$(this).next('.multiSelectOptions').find('LABEL').hasClass('hover') ) {
                // Default to first item
                $(this).next('.multiSelectOptions').find('LABEL:first').addClass('hover');
              } else {
                // Move up, cycle to bottom if on top
                $(this).next('.multiSelectOptions').find('LABEL.hover').removeClass('hover').prev('LABEL').addClass('hover');
                if( !$(this).next('.multiSelectOptions').find('LABEL').hasClass('hover') ) {
                  $(this).next('.multiSelectOptions').find('LABEL:last').addClass('hover');
                }
              }

              // Adjust the viewport if necessary
              $(this).multiSelectAdjustViewport($(this) );

              return false;
            }
            // Enter, Space
            if( e.keyCode == 13 || e.keyCode == 32 ) {
              // Select All
              if( $(this).next('.multiSelectOptions').find('LABEL.hover INPUT:checkbox').hasClass('selectAll') ) {
                if( $(this).next('.multiSelectOptions').find('LABEL.hover INPUT:checkbox').attr('checked') ) {
                  // Uncheck all
                  $(this).next('.multiSelectOptions').find('INPUT:checkbox').attr('checked', false).parent().removeClass('checked');
                } else {
                  // Check all
                  $(this).next('.multiSelectOptions').find('INPUT:checkbox').attr('checked', true).parent().addClass('checked');
                }
                $(this).next('.multiSelectOptions').multiSelectUpdateSelected(o);
                if( callback ) callback($(this));
                return false;
              }
              // Other checkboxes
              if( $(this).next('.multiSelectOptions').find('LABEL.hover INPUT:checkbox').attr('checked') ) {
                // Uncheck
                $(this).next('.multiSelectOptions').find('LABEL.hover INPUT:checkbox').attr('checked', false);
                $(this).next('.multiSelectOptions').multiSelectUpdateSelected(o);
                $(this).next('.multiSelectOptions').find('LABEL').removeClass('checked').find('INPUT:checked').parent().addClass('checked');
                // Select all status can't be checked at this point
                $(this).next('.multiSelectOptions').find('INPUT:checkbox.selectAll').attr('checked', false).parent().removeClass('checked');
                if( callback ) callback($(this));
              } else {
                // Check
                $(this).next('.multiSelectOptions').find('LABEL.hover INPUT:checkbox').attr('checked', true);
                $(this).next('.multiSelectOptions').multiSelectUpdateSelected(o);
                $(this).next('.multiSelectOptions').find('LABEL').removeClass('checked').find('INPUT:checked').parent().addClass('checked');
                if( callback ) callback($(this));
              }
            }
            return false;
          } else {
            // Dropdown is not visible
            if( e.keyCode == 38 || e.keyCode == 40 || e.keyCode == 13 || e.keyCode == 32 ) { // down, enter, space - show
              // Show dropdown
              $(this).removeClass('focus').trigger('click');
              $(this).next('.multiSelectOptions').find('LABEL:first').addClass('hover');
              return false;
            }
            // Tab key
            if( e.keyCode == 9 ) {
              // Shift focus to next INPUT element on page
              $(this).focus().next(':input').focus();
              return true;
            }
          }
          // Prevent enter key from submitting form
          if( e.keyCode == 13 ) return false;
        });

        // Eliminate the original form element
        $(select).remove();
      });

      // do the mousedown thing on the DOM
      $(document).unbind( "mousedown.multiSelect" ).bind( "mousedown.multiSelect", function() {
        if( !$('.multiSelect').hasClass( "hover" )
          && !$('.multiSelect').next( ".multiSelectOptions" ).hasClass( "hover" )
          && !$('.multiSelect').next( ".multiSelectOptions" ).next('.multiSelectConfirmation').hasClass( "hover" ) ) {
          $('.multiSelect').multiSelectOptionsHide();
        }
      });

    },

    // Hide the dropdown
    multiSelectOptionsHide: function() {
      $(this).removeClass('active')
      .next('.multiSelectOptions').hide()
      .next('.multiSelectConfirmation').hide();
    },

    // Show the dropdown
    multiSelectOptionsShow: function( o ) {
      // Hide any open option boxes
      $('.multiSelect').multiSelectOptionsHide();
      $(this).next('.multiSelectOptions').find('LABEL').removeClass('hover');
	  
	  $(this).next('.multiSelectOptions').find(".searchcontainer").val("");
	  
	  $(this).next('.multiSelectOptions').find('LABEL').each(function(){
				$(this).show();				
	   });
		
		
      $(this).addClass('active')
      .next('.multiSelectOptions').show()
      .next('.multiSelectConfirmation').show();
	  $(this).next('.multiSelectOptions').find(".searchcontainer").focus();	
      // Position it
      var offset = $(this).offset();
      /*$(this).next('.multiSelectOptions').css({
        top: offset.top + $(this).outerHeight() + 'px'
      });*/
      $(this).next('.multiSelectOptions').css({
        left: (offset.left - $(this).css('width'))  + 'px'
      });

      if ( o.showConfirmation != false ) {
        var multiSelectOptions = $(this).next('.multiSelectOptions');
        var multiSelectOptionsOffset = multiSelectOptions.offset();
        multiSelectOptions.next('.multiSelectConfirmation').css({
          top: multiSelectOptionsOffset.top + multiSelectOptions.outerHeight() + 'px'
        });
        multiSelectOptions.next('.multiSelectConfirmation').css({
          left: multiSelectOptionsOffset.left + 'px'
        });
      }

      // Disappear on hover out
      multiSelectCurrent = $(this);
      var timer = '';

      var multiSelectHoverCallback = function() {
        if( o.focusTimeout != false ) {
          timer = setTimeout('jQuery(multiSelectCurrent).multiSelectOptionsHide(); $(multiSelectCurrent).unbind("hover");', o.focusTimeout);
        }
      };

      $(this).next('.multiSelectOptions').hover( function() {
        clearTimeout(timer);
      }, multiSelectHoverCallback).next('.multiSelectConfirmation').hover( function() {
        clearTimeout(timer);
      }, multiSelectHoverCallback);

    },

    // Update the textbox with the total number of selected items
    multiSelectUpdateSelected: function(o) {
      var i = 0, s = '';
      $(this).find('INPUT:checkbox:checked').not('.selectAll').each( function() {
        i++;
      })
      if( i == 0 ) {
        $(this).prev('INPUT.multiSelect').val( o.noneSelected );
      } else {
        if( o.oneOrMoreSelected == '*' ) {
          var display = '';
          $(this).find('INPUT:checkbox:checked').each( function() {
            if( $(this).parent().text() != o.selectAllText ) display = display + $(this).parent().text() + ', ';
          });
          display = display.substr(0, display.length - 2);
          $(this).prev('INPUT.multiSelect').val( display );
        } else {
          $(this).prev('INPUT.multiSelect').val( o.oneOrMoreSelected.replace('%', i) );
        }
      }
      var allSelectVal = ""; 
      $(this).parent().find('INPUT:checkbox').not("INPUT.selectAll").each(function(){
    	  if( $(this).is(':checked') ) {
    		  allSelectVal += allSelectVal==""?$(this).val():","+$(this).val();
    	  }
      });
      var selectName = $(this).prev('INPUT.multiSelect').attr("id").replace("_display","");
      $("input[type=hidden][name='"+selectName+"']").val(allSelectVal);
      $("#"+selectName).val(allSelectVal);
    },

    // Ensures that the selected item is always in the visible portion of the dropdown (for keyboard controls)
    multiSelectAdjustViewport: function(el) {
      // Calculate positions of elements
      var i = 0;
      var selectionTop = 0, selectionHeight = 0;
      $(el).next('.multiSelectOptions').find('LABEL').each( function() {
        if( $(this).hasClass('hover') ) {
          selectionTop = i; selectionHeight = $(this).outerHeight(); return;
        }
        i += $(this).outerHeight();
      });
      var divScroll = $(el).next('.multiSelectOptions').scrollTop();
      var divHeight = $(el).next('.multiSelectOptions').height();
      // Adjust the dropdown scroll position
      $(el).next('.multiSelectOptions').scrollTop(selectionTop - ((divHeight / 2) - (selectionHeight / 2)));
    }

  });

})(jQuery);
