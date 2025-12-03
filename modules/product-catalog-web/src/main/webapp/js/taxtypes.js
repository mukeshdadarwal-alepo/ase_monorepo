
 

var mode = "${param.CMD}";
	jQuery(document).ready(function() {

		if (mode == "form") {
			makeAjaxSubmit('alepo-taxtypes-fm', true, true);

		} else {
			makeAjaxSubmit('alepo-taxtypes-fm', false, true);
		}

	});
	function onSuccessExecute(data) {
		oTableTaxPolicy.fnDraw(true);
		if (mode == "form") {
			document.getElementById('alepo-taxtypes-fm').reset();
		}
	}

	function chk() {
		var errmsg = "<font color=\"red\">Tax Name is not available.</font>";
		if (msg == errmsg)
			rtrval = false;
		else
			rtrval = true;
		return rtrval;
	}

	$(function() {
		$('#applytostate1').click(function() {
			if ($('#applytostate1').attr('checked')) {
				$('.taxstatevalue1').val("1");
			} else
				$('.taxstatevalue1').val("0");
		});

		$('#applytostate2').click(function() {
			if ($('#applytostate2').attr('checked')) {
				$('.taxstatevalue2').val("1");
			} else
				$('.taxstatevalue2').val("0");
		});

		$('#applytostate3').click(function() {
			if ($('#applytostate3').attr('checked')) {
				$('.taxstatevalue3').val("1");
			} else
				$('.taxstatevalue3').val("0");
		});
		$('#applytostateOne').click(function() {
			if ($('#applytostateOne').attr('checked')) {
				$('.taxstatevalueOne').val("1");
			} else
				$('.taxstatevalueOne').val("0");
		});

		$('#applytostateTwo').click(function() {
			if ($('#applytostateTwo').attr('checked')) {
				$('.taxstatevalueTwo').val("1");
			} else
				$('.taxstatevalueTwo').val("0");
		});

		$('#applytostateThree').click(function() {
			if ($('#applytostateThree').attr('checked')) {
				$('.taxstatevalueThree').val("1");
			} else
				$('.taxstatevalueThree').val("0");
		});
	});