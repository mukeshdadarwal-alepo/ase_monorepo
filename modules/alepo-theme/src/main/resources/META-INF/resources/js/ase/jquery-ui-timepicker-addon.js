(function ($) {
	$.extend($.ui, { DateTimepicker: {} });


	$.datepicker._base_updateDatepicker = $.datepicker._updateDatepicker;
	$.datepicker._updateDatepicker = function (inst) {
		$.datepicker._base_updateDatepicker(inst);

		var val = inst.input.val();

		if (inst.input.hasClass("datetimepicker") == false) return;

		var bottomLayer = $(".ui-datepicker-header").append("<div class='datetimepicker' />");
		bottomLayer.append(html1);
		bottomLayer.append(" : ");
		bottomLayer.append(html2);
		bottomLayer.append(" : ");
		bottomLayer.append(html3);

		$.datetimepicker.setTime(val, inst.input);
		setTimeout(() => {
			$('[data-handler="today"]').removeClass('ui-priority-secondary').addClass('ui-priority-primary');	
			var buttonPane = $(".ui-datepicker-buttonpane", inst.dpDiv);
			$("<button type='button' class='ui-datepicker-clean ui-state-default ui-priority-primary ui-corner-all'>Clear</button>").appendTo(buttonPane).click(function(ev) {
				$.datepicker._clearDate(inst.input);
			});
			
			$(".ui-datepicker-close").click(function() {
	            // Get the selected date directly from the datepicker instance
	            var selectedDate = $.datepicker._getDate(inst);
	            
	            if(selectedDate)
	            {
	            	var selectedHour = $('.dateimepicker-hour').val();
		            var selectedMinute = $('.dateimepicker-minuts').val();
		            var selectedSecond = $('.dateimepicker-second').val();
		            
		            // Format the date and time as needed
		            var dateTimeStr = $.datepicker.formatDate(inst.settings.dateFormat, selectedDate) + 
	                ' ' + [selectedHour, selectedMinute, selectedSecond].join(':');

		            // Set the formatted date and time to the input
		            inst.input.val(dateTimeStr);

		            // Trigger change event
		            inst.input.trigger('change');
	            }
	            // Close the datepicker
	            $.datepicker._hideDatepicker();
	        });
			
		}, 0);
	};


	function DateTimePicker(options) {

		this.defaultDateTimePicker =
			{
				showTimePicker: false,
				time_format: 'hh:mm:ss'
			};

		hourHTML = $("<select style='min-width: 10px;' class='dateimepicker-hour' onchange='$.datetimepicker.isDirty = true;'></select>");
		minutsHTML = $("<select style='min-width: 10px;' class='dateimepicker-minuts' onchange='$.datetimepicker.isDirty = true;'></select>");
		secondHTML = $("<select style='min-width: 10px;' class='dateimepicker-second' onchange='$.datetimepicker.isDirty = true;'></select>");

		for (i = 0; i <= 23; i++){
			var hour = i;
			if (i < 10){
				hour = '0' + i;
			}
			html1 = hourHTML.append("<option>" + hour + "</option");
		}
		for (i = 0; i <= 60; i++){
			var min = i;
			if (i < 10){
				min = '0' + i;
			}
			html2 = minutsHTML.append("<option>" + min + "</option");
		}
		for (i = 0; i <= 60; i++){
			var sec = i;
			if (i < 10){
				sec = '0' + i;
			}
			html3 = secondHTML.append("<option>" + sec + "</option");
		}
	}

	$.fn.extend({
		datetimepicker: function (options) {

			$.datetimepicker._attach(this, options);
		}
	});

	DateTimePicker.prototype = {
		_initTimePicker: function () {
		},

		isDirty: false,

		innerOption: function ($this) {

			return {
				changeMonth: true,
				changeYear: true,
				autoSize: true,
			};
		},

		_attach: function ($this, options) {
			$this.datepicker($.fn.extend(this.innerOption($this), options))
				.addClass("datetimepicker");
			this.setTime($this.val(), $this);
		},

		reset: function () {
			this.isDirty = false;
		},

		setTime: function (format, $this) {
			var hour = '00';
			var minuts = '00';
			var second = '00';
			if ($this.hasClass('toDate')){
				hour = '23';
				minuts = '59';
				second = '59';
			}
			try
			{
				var arrStr = format.split(' ');
				if (arrStr.length > 1) {
					var strTime = arrStr[1];
					var arr = strTime.split(':');
					if (arr.length > 0) {
						hour = arr[0];
						if (arr.length > 1) minuts = arr[1];
						if (arr.length > 2) second = arr[2];
					}
				}
			}
			catch(err){
				
			}
			$('.ui-datepicker .dateimepicker-hour').val(hour);
			$('.ui-datepicker .dateimepicker-minuts').val(minuts);
			$('.ui-datepicker .dateimepicker-second').val(second);
		}
	};


	$.datetimepicker = new DateTimePicker();
	$.datetimepicker._initTimePicker();

} (jQuery));