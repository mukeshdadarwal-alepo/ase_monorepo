document.onmousedown = renewSession;
var searchDateFormat;
var serverDateTime;
var displayDateFormat;
var customFieldPid;

var Request = {
	parameter : function(name) {
		return this.parameters()[name];
	},

	parameters : function() {
		var result = {};
		var url = window.location.href;
		var parameters = url.slice(url.indexOf('?') + 1).split('&');

		for (var i = 0; i < parameters.length; i++) {
			var parameter = parameters[i].split('=');
			result[parameter[0]] = parameter[1];
		}
		return result;
	}
}

/*
 * $.ajax({ url: '/wintersky-theme/javascript/ase/dateFormat.jsp', type: 'POST',
 * dataType: 'json', data: {"scopeId" : themeDisplay.getScopeGroupId()}, async:
 * false, beforeSend: function(){ return true; }, success: function(data) {
 * searchDateFormat = new SimpleDateFormat(data.dateFormat + ' ' +
 * data.timeFormat); displayDateFormat = new SimpleDateFormat(data.dateFormat);
 * customFieldPid=data.customFieldPid; serverDateTime = data.serverDateTime;
 * Date.parse = function(s) { return moment(s, data.dateFormat.toUpperCase() + ' ' +
 * data.timeFormat.toLowerCase()).toDate(); }; try{
 * if(Request.parameter('_DashBoardReport_WAR_reports5231_enable-back-button') ==
 * '1' ||
 * Request.parameter('_ReportDashboard_WAR_reportsdashboard5231_enable-back-button') ==
 * '1'){ jQuery(document).ready(function() {
 * $('.portlet-borderless-container').before('<input type="button"
 * class="back-button" align="right" onclick="history.back();" value="Back"/><br/><br/>');
 * //$('.portlet-borderless-container').append('<input type="button"
 * class="back-button" align="right" onclick="history.back();" value="Back"/>');
 * }); } }catch(err){ } }, error: function(error, data){ } });
 */

function renewSession() {

	try {
		var jqryWarn = new jQuery;
		var warnElm = jqryWarn.find('.popup-alert-notice');
		if (warnElm.length > 0) {
			if (Liferay.Language.get('warning-your-session-will-expire')
					.indexOf(warnElm[0].firstChild.nodeValue) == 0) {
				warnElm.find('.popup-alert-close').click();
				return true;
			}
		}
		if (Liferay.Session._stateCheck) {
			window.clearTimeout(Liferay.Session._stateCheck);
			Liferay.Session._stateCheck = null;
		}
		Liferay.Session.extend();
	} catch (err) {
	}

}

function verifyAndSearch(oTable, formId) {
	$.each(Request.parameters(), function(key, value) {
		$('[searchCondition=' + key + ']', '#' + formId).val(unescape(value));
	});

	if ($('#' + formId).valid()) {
		oTable.fnDraw(true);
	}
	return false;
}

function setDefaultSearchDate(searchFordId, fromField, toField, days) {
	if (typeof days == 'undefined') {
		days = 0;
	}
	var dates = new Object();
	var toDate = new Date();
	toDate.setHours(23, 59, 59, 0);
	var toFiledDate = $('[searchCondition=' + toField + ']', '#' + searchFordId)
			.val();
	if (toFiledDate.length < 1) {
		$('[searchCondition=' + toField + ']', '#' + searchFordId).val(
				searchDateFormat.format(toDate));
	}
	var fromDate = new Date();
	fromDate.setDate(fromDate.getDate() - days);
	fromDate.setHours(0, 0, 0, 0);
	var toFiledDate = $('[searchCondition=' + fromField + ']',
			'#' + searchFordId).val();
	if (toFiledDate.length < 1) {
		$('[searchCondition=' + fromField + ']', '#' + searchFordId).val(
				searchDateFormat.format(fromDate));
	}
}

function setRestrictionOnDateSerach(searchFordId, fromField, toField, days) {
	if (typeof days == 'undefined') {
		days = 10;
	}
	var toFiledDate = $('[searchCondition=' + toField + ']', '#' + searchFordId)
			.val();
	var toFiledParseDate = Date.parse(toFiledDate);
	var fromFieldDate = $('[searchCondition=' + fromField + ']',
			'#' + searchFordId).val();
	var formFieldParesDate = Date.parse(fromFieldDate);
	var diffDays = Math
			.floor((toFiledParseDate - formFieldParesDate) / 86400000);
	// skip the year diff
	if (diffDays >= 335) {
		diffDays = diffDays - 335;
	}
	if (diffDays > days) {
		alert('Date range for search should not exceed ' + days + ' days');
		return false;
	} else {
		return true;
	}

}

function hideSearch(searchForm, listForm) {
	$(searchForm).parent('fieldset').hide();
	$('.search-button', listForm).show();
}

function showSearch(searchForm, listForm) {
	$(searchForm).parent('fieldset').show();
	$('.search-button', listForm).hide();
}

function toggleSearch(searchForm, listForm) {
	$(searchForm).parent('fieldset').toggle();
	$('.search-button', listForm).toggle();
}

function removeLastZeroOfDate(date) {
	try {
		if (date == 0 || date == "") {
			return "--";
		}
		date = Date.parse(date);
		return toDateTimeFormat(date);
	} catch (err) {
		return "--";
	}

}
function toOnlyDateFormat(date) {
	try {
		if (date == 0 || date == "") {
			return "--";
		}
		var d1 = new Date(date);
		var dateConverted = displayDateFormat.format(d1);
		return '<span style="white-space: nowrap;">' + dateConverted + '<span>';
	} catch (err) {
		return "--";
	}
}

function toDateFormat(date) {
	return toDateTimeFormat(date);
}

function toDateTimeFormat(date) {
	try {
		if (date == 0 || date == "" || date == 'undefined' || date.length == 0) {
			return "--";
		}
		var d1 = new Date(date);
		var dateConverted = searchDateFormat.format(d1);
		return '<span style="white-space: nowrap;">' + dateConverted + '<span>';
	} catch (err) {
		return "--";
	}
}

function call_ajax_search(oTableLocal) {
	var oSettings = oTableLocal.fnSettings();
	for (iColumn = 0; iColumn < oTableLocal.fnSettings().aoColumns.length; iColumn++) {
		var search = jQuery(
				"#" + oTableLocal.fnSettings().aoColumns[iColumn].sName).val();
		var reverse = jQuery(
				"#" + oTableLocal.fnSettings().aoColumns[iColumn].sName
						+ "Check").val();
		if (typeof search == 'undefined') {
			search = "";
		}
		if (reverse == "like") {
			search = "~=" + search;
		} else if (reverse == "equals") {
			search = "==" + search;
		} else if (reverse == "notequals") {
			search = "!=" + search;
		} else if (reverse == "lessthan") {
			search = "<<" + search;
		} else if (reverse == "lessthanequal") {
			search = "<=" + search;
		} else if (reverse == "greaterthan") {
			search = ">>" + search;
		} else if (reverse == "greaterthanequal") {
			search = ">=" + search;
		} else if (reverse == "isnull") {
			search = "<>" + search;
		} else if (reverse == "isnotnull") {
			search = "><" + search;
		} else {
			search = "";
		}
		oSettings.aoPreSearchCols[iColumn].sSearch = search;
		oSettings.aoPreSearchCols[iColumn].bRegex = false;
		oSettings.aoPreSearchCols[iColumn].bSmart = false;
	}
	oTableLocal.fnDraw(true);
}

/* Get the rows which are currently selected */
function fnGetSelected(oTableLocal) {
	var aReturn = new Array();
	var aTrs = oTableLocal.fnGetNodes();

	for (var i = 0; i < aTrs.length; i++) {
		if ($(aTrs[i]).hasClass('row_selected')) {
			aReturn.push(aTrs[i]);
		}
	}
	return aReturn;
}

/* Add a click handler for the delete row */
function deleteSelectedRecords(oTableLocal) {
	var anSelected = fnGetSelected(oTableLocal);
	if (anSelected.length > 0) {
		if (oTableLocal.fnGetNodes().length < 2) {
			alert("cannot be deleted");
		} else if (confirm("Delete Selected record ?")) {
			oTableLocal.fnDeleteRow(anSelected[0]);
		} else {
			$(anSelected[0]).removeClass('row_selected');
		}
	} else {
		alert("No records to be deteleted");
	}
}

function confirmAction(message, url) {
	if (confirm(message)) {
		submitForm(document.hrefFm, url);
		return true;
	}
	return false;
}

function popup(title, url) {
	modalPopup(title, url);
}

function popupWithData(title, url, urlData) {
	var currectDate1 = new Date();
	var currentTime1 = currectDate1.getTime();
	var popup = new Liferay.Popup(
			{
				stack : true,
				draggable : true,
				title : title,
				position : [ 300, 300 ],
				modal : true,
				width : 'auto',
				height : 'auto',
				resizable : false,
				url : url,
				urlData : urlData,
				open : function(event, ui) {
					$(document)
							.ajaxStop(
									function() {
										setTimeout(
												function() {
													$(".ui-dialog-content")
															.append(
																	'<script type="text/javascript" 	src="/wintersky-theme/javascript/ase/onload.js?t='
																			+ currentTime1
																			+ '"></script>');
												}, 100);
										$(document).unbind('ajaxStop');
									});
				}
			});
}

function validateAndPopup(formId, title, url) {
	if ($('#' + formId).valid()) {
		modalPopup(title, url);
	}
}

function modalPopup(title, url) {
	var currectDate1 = new Date();
	var currentTime1 = currectDate1.getTime();
	var popup = new Liferay.Popup(
			{
				stack : true,
				draggable : true,
				title : title,
				position : [ 300, 0 ],
				modal : true,
				width : 'auto',
				height : 'auto',
				resizable : false,
				url : url,
				open : function(event, ui) {
					$(document)
							.ajaxStop(
									function() {
										setTimeout(
												function() {
													$(".ui-dialog-content")
															.append(
																	'<script type="text/javascript" 	src="/wintersky-theme/javascript/ase/onload.js?t='
																			+ currentTime1
																			+ '"></script>');
												}, 100);
										$(document).unbind('ajaxStop');
									});
				}
			});
}

function checkAll(obj, elementName, buttonIdToHideShow) {

	var x = obj.form.getElementsByTagName('input');
	var len = x.length;
	for (var i = 0; i < len; i++) {
		if (x[i].type == "checkbox") {
			if (x[i].name != "check") {
				elementName = x[i].name;
			}

		}
	}
	var items = document.getElementsByName(elementName);
	for (var i = 0; i < items.length && !items[i].disabled; i++) {
		items[i].checked = obj.checked;
	}
	checkDeleteAll(elementName, buttonIdToHideShow);
}

function confirmDel(param, url, elementName) {
	if (typeof (elementName) == "undefined") {
		elementName = "deleteItem";
	}
	msg = "Are you sure you want to delete record(s)?";
	if (param == "delmultiple") {
		if (getCheckedCount(elementName) == 0) {
			alert("No Items are selected !");
		} else {
			msg = "Are you sure you want to delete record(s)?";
			if (confirm(msg)) {
				document.fm.submit();
			}
		}
	} else if (param == "del") {
		if (confirm(msg)) {
			document.fm.submit();
		}
	} else {
		if (confirm(msg)) {
			document.fm.action = document.fm.action + "&" + elementName + "="
					+ param;
			document.fm.submit();
		}
	}
}

function confirmAndDeleteMultiple(url, oTable) {
	confirmDelRecords("delmultiple", url, oTable, '', '', 'json');
}

function confirmDelRecords(param, url, oTable, resultId, message, type,
		elementName, checkBoxName) {
	if (typeof (elementName) == "undefined") {
		elementName = "deleteItem";
	}
	if (typeof (checkBoxName) == "undefined") {
		checkBoxName = "check";
	}
	// alert("elementName: "+elementName+", checkBoxName: "+checkBoxName)
	if (typeof message != "undefined" && message.length > 0) {
		msg = message;
	} else {
		msg = "Are you sure you want to delete records?";
	}
	var responseType = 'html'
	if (typeof type != "undefined" && type.length > 0) {
		responseType = type;
	}
	if (param == "delmultiple") {
		var checkCount = getCheckedCount(elementName);
		if (checkCount == 0) {
			alert("No Items are selected !");
		} else {
			if (typeof message != "undefined" && message.length > 0) {
				msg = message;
			} else {
				msg = checkCount
						+ " Record(s) selected. Are you sure to delete?";
			}
			if (confirm(msg)) {
				document.getElementsByName(checkBoxName)[0].checked = false;
				// alert(elementName);
				var postData = {};
				postData.operationIdentifer = 'processMultiple';
				postData.processParamName = elementName;
				postData[elementName] = [];
				var items = document.getElementsByName(elementName);
				for (i = 0; i < items.length; i++) {
					if (items[i].checked) {
						// url = url + "&deleteItem=" + items[i].value;
						postData[elementName].push(items[i].value);
					}
				}
				if (responseType == 'json') {
					var actionHTML;
					var boundary = $(oTable).parent().parent();
					$
							.ajax({
								url : url,
								type : 'POST',
								dataType : 'json',
								data : postData,
								beforeSend : function() {
									$('.response').remove();
									actionHTML = $(boundary).find('.actions')
											.html();
									$(boundary)
											.find('.actions')
											.html(
													'<span class="processing">&nbsp;</span>');
									return true;
								},
								success : function(data) {
									if (data.statusCode == 0) {
										$(boundary).before(
												'<span class="response portlet-msg-success"> '
														+ data.statusText
														+ ' </span>');
										oTable.fnDraw(true);
										try {
											onSuccessExecute(data);
										} catch (err) {
										}

										try {
											var onsuccess = $(resultId).attr(
													"onsuccess");
											if (onsuccess != null
													&& onsuccess != undefined
													&& onsuccess != "") {
												parent[onsuccess](data);
											}
										} catch (err) {
											// do nothing
										}
										$(boundary).find('.actions').html(
												actionHTML);
										$('#delete-button').css('display',
												'none');
										$('.delete-button').css('display',
												'none');

									} else {
										$(boundary).find('.actions').html(
												actionHTML);
										$(boundary)
												.before(
														'<span class="response portlet-msg-error"> '
																+ getResponseMessageWithCovertedCode(data)
																+ ' </span>');
										if (typeof (onfailureExecute) == "function") {
											onfailureExecute();
										}
									}

								},
								error : function(data) {
									$(boundary)
											.before(
													'<span class="response portlet-msg-error"> Unkown Error </span>');
									$(boundary).find('.actions').html(
											actionHTML);
									if (typeof (onfailureExecute) == "function") {
										onfailureExecute();
									}
								}

							});
				} else {
					$
							.ajax({
								url : url,
								type : 'POST',
								dataType : 'html',
								data : postData,
								beforeSend : function() {
									$('.response').remove();
									$
											.blockUI({
												message : '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Processing...</h3>'
											});
									return true;
								},
								success : function(result) {
									$(resultId).before(result);
									try {
										var onsuccess = $(resultId).attr(
												"onsuccess");
										if (onsuccess != null
												&& onsuccess != undefined
												&& onsuccess != "") {
											parent[onsuccess](result);

										}
									} catch (err) {
										// do nothing
									}
									oTable.fnDraw(false);
									$.unblockUI();
								},
								error : function() {
									if (typeof (onfailureExecute) == "function") {
										onfailureExecute();
									}
								}
							});
				}
			}
		}
	} else if (param == "del") {
		if (confirm(msg)) {
			submitForm(document.hrefFm, url);
		}
	} else {
		if (confirm(msg)) {
			url = url + "&" + elementName + "=" + param;
			submitForm(document.hrefFm, url);
		}
	}
}
function checkAllRev(elementName, checkBoxName, buttonIdToHideShow) {
	if (typeof (elementName) == "undefined" || typeof (elementName) != "string") {
		elementName = "deleteItem";
	}
	if (typeof (checkBoxName) == "undefined") {
		checkBoxName = "check";
	}

	var items = document.getElementsByName(elementName);
	size = items.length;

	if (size == getCheckedCount(elementName)) {
		for (var i = 0; i < document.getElementsByName(checkBoxName).length; i++) {
			document.getElementsByName(checkBoxName)[i].checked = true;
		}
	} else {
		for (var i = 0; i < document.getElementsByName(checkBoxName).length; i++) {
			document.getElementsByName(checkBoxName)[i].checked = false;
		}
	}

	checkDeleteAll(elementName, buttonIdToHideShow);
}
function getCheckedCount(elementName) {
	if (typeof (elementName) == "undefined") {
		elementName = "deleteItem";
	}
	var items = document.getElementsByName(elementName);
	checkedCount = 0;
	for (i = 0; i < items.length; i++) {
		if (items[i].checked) {
			checkedCount += 1;
		}
	}
	return checkedCount;
}

function checkDeleteAll(elementName, buttonIdToHideShow) {
	if (typeof (elementName) == "undefined") {
		elementName = "deleteItem";
	}

	var items = document.getElementsByName(elementName);
	checkedCount = 0;
	for (i = 0; i < items.length; i++) {
		if (items[i].checked) {
			checkedCount += 1;
		}
	}
	if (checkedCount >= 1) {
		if (typeof (buttonIdToHideShow) == "undefined") {
			$('#delete-button').css('display', '');
			$('.delete-button').css('display', '');
			if ($(".import-button").length != 0) {
				$(".export-button").show();
				$(".import-button").hide();
			}

		} else {
			$("#" + buttonIdToHideShow).show();
			if ($(".import-button").length != 0) {
				$(".import-button").show();
				$(".export-button").hide();
			}
		}

	} else {
		if (typeof (buttonIdToHideShow) == "undefined") {
			$('#delete-button').css('display', 'none');
			$('.delete-button').css('display', 'none');

		} else {
			$("#" + buttonIdToHideShow).hide();
		}
		$(".export-button").hide();
		$(".import-button").show();
	}

	return false;
}

function makeAjaxSubmit(formId, doFormReset, extendSuccessAction) {
	var actionHTML;
	$('#' + formId).addClass('crudform');
	$('#' + formId)
			.ajaxForm(
					{
						dataType : 'json',
						beforeSubmit : function() {
							$('.response').remove();
							if ($('#' + formId).valid()) {
								actionHTML = $('#' + formId).find('.actions')
										.html();
								$('#' + formId)
										.find('.actions')
										.html(
												'<span class="processing">&nbsp;</span>');
								return true;
							}
							var tabIndex = 0;
							$(".ui-accordion-content")
									.each(
											function() {
												if ($(
														"input.error,select.error,textarea.error",
														$(this)).length > 0) {
													$("#accordion").accordion(
															'activate',
															tabIndex);
												}
												tabIndex = tabIndex + 1;
											});
							return false;
						},
						success : function(data) {
							console.log('data.....:', data);
							if (data.statusCode == 0) {
								$('#' + formId).parent('<fieldset>').before(
										'<span class="response portlet-msg-success"> '
												+ data.statusText + ' </span>');
								$('#' + formId).find('.actions').html(
										actionHTML);
								try {
									var onsuccess = $('#' + formId).attr(
											"onsuccess");
									if (onsuccess != null
											&& onsuccess != undefined
											&& onsuccess != "") {
										parent[onsuccess](data);
									}

								} catch (err) {

									// do nothing
								}
								if (doFormReset) {
									resetForm(formId);
								}
								try {
									if (extendSuccessAction) {
										try {
											if (data.entity != null) {
												data.entity = $
														.parseJSON(data.entity);
											}
										} catch (err) {
										}
										onSuccessExecute(data);
									}
								} catch (err) {

								}
								// $(boundary).find('.actions').html(actionHTML);
							} else {
								$('#' + formId)
										.parent('<fieldset>')
										.before(
												'<span class="response portlet-msg-error"> '
														+ getResponseMessageWithCovertedCode(data)
														+ ' </span>');
								$('#' + formId).find('.actions').html(
										actionHTML);
								if (typeof (onfailureExecute) == "function") {
									onfailureExecute(data);
								}

							}
							if ($('#' + formId).parents('.ui-dialog-container').length == 0) {
								var top = $('.response').position().top;
								$(window).scrollTop(top - 50);
							}

						},
						error : function(data) {
							console.log("testing......", data);
							if (data.status && data.status === 403) {
								$('#' + formId)
										.parent('<fieldset>')
										.before(
												'<span class="response portlet-msg-error"> Forbidden access/Invalid authentication token </span>');
								$('#' + formId).find('.actions').html(
										actionHTML);
								if ($('#' + formId).parents(
										'.ui-dialog-container').length == 0) {
									var top = $('.response').position().top;
									$(window).scrollTop(top - 50);
								}
								if (typeof (onfailureExecute) == "function") {
									onfailureExecute();
								}
							} else {

								$('#' + formId)
										.parent('<fieldset>')
										.before(
												'<span class="response portlet-msg-error"> Unkown Error </span>');
								$('#' + formId).find('.actions').html(
										actionHTML);
								if ($('#' + formId).parents(
										'.ui-dialog-container').length == 0) {
									var top = $('.response').position().top;
									$(window).scrollTop(top - 50);
								}
								if (typeof (onfailureExecute) == "function") {
									onfailureExecute();
								}

							}

						}
					});
	$('#' + formId).validate();
}

function submitAjaxAction(actionURL, formId) {
	var actionHTML;
	$
			.ajax({
				"dataType" : 'json',
				"type" : "POST",
				"url" : actionURL,
				"data" : {},
				beforeSubmit : function() {
					$('.response').remove();
					if ($('#' + formId).valid()) {
						actionHTML = $('#' + formId).find('.actions').html();
						$('#' + formId).find('.actions').html(
								'<span class="processing">&nbsp;</span>');
						return true;
					}
					return false;
				},
				success : function(data) {
					if (data.statusCode == 0) {
						$('#' + formId).parent('<fieldset>').before(
								'<span class="response portlet-msg-success"> '
										+ data.statusText + ' </span>');
						$('#' + formId).find('.actions').html(actionHTML);
					} else {
						$('#' + formId)
								.parent('<fieldset>')
								.before(
										'<span class="response portlet-msg-error"> '
												+ getResponseMessageWithCovertedCode(data)
												+ ' </span>');
						$('#' + formId).find('.actions').html(actionHTML);
					}
					if ($('#' + formId).parents('.ui-dialog-container').length == 0) {
						var top = $('.response').position().top;
						$(window).scrollTop(top - 50);
					}

				},
				error : function(data) {
					$('#' + formId)
							.parent('<fieldset>')
							.before(
									'<span class="response portlet-msg-error"> Unkown Error </span>');
					$('#' + formId).find('.actions').html(actionHTML);
					if ($('#' + formId).parents('.ui-dialog-container').length == 0) {
						var top = $('.response').position().top;
						$(window).scrollTop(top - 50);
					}
				}
			});
}

function submitAjaxAction(actionURL, formId, extendSuccessAction) {
	var actionHTML;
	$
			.ajax({
				"dataType" : 'json',
				"type" : "POST",
				"url" : actionURL,
				"data" : {},
				beforeSubmit : function() {
					$('.response').remove();
					if ($('#' + formId).valid()) {
						actionHTML = $('#' + formId).find('.actions').html();
						$('#' + formId).find('.actions').html(
								'<span class="processing">&nbsp;</span>');
						return true;
					}
					return false;
				},
				success : function(data) {
					if (data.statusCode == 0) {
						$('#' + formId).parent('<fieldset>').before(
								'<span class="response portlet-msg-success"> '
										+ data.statusText + ' </span>');
						$('#' + formId).find('.actions').html(actionHTML);
						try {
							if (extendSuccessAction) {
								try {
									if (data.entity != null) {
										data.entity = $.parseJSON(data.entity);
									}
								} catch (err) {
								}
								onSuccessExecute(data);
							}
						} catch (err) {

						}
					} else {
						$('#' + formId)
								.parent('<fieldset>')
								.before(
										'<span class="response portlet-msg-error"> '
												+ getResponseMessageWithCovertedCode(data)
												+ ' </span>');
						$('#' + formId).find('.actions').html(actionHTML);
					}
					if ($('#' + formId).parents('.ui-dialog-container').length == 0) {
						var top = $('.response').position().top;
						$(window).scrollTop(top - 50);
					}

				},
				error : function(data) {
					$('#' + formId)
							.parent('<fieldset>')
							.before(
									'<span class="response portlet-msg-error"> Unkown Error </span>');
					$('#' + formId).find('.actions').html(actionHTML);
					if ($('#' + formId).parents('.ui-dialog-container').length == 0) {
						var top = $('.response').position().top;
						$(window).scrollTop(top - 50);
					}
				}
			});
}

// TODO:datepicker
/*
 * jQuery.datepicker._gotoToday = function(id) { try{ var today = new Date();
 * var dateRef = jQuery("<td><a>" + today.getDate() + "</a></td>");
 * $(":selected",$('.ui-datepicker .dateimepicker-hour')).val(today.getHours());
 * $(":selected",$('.ui-datepicker
 * .dateimepicker-minuts')).val(today.getMinutes());
 * $(":selected",$('.ui-datepicker
 * .dateimepicker-second')).val(today.getSeconds()); this._selectDay(id,
 * today.getMonth(), today.getFullYear(), dateRef); } catch(err){
 *  } };
 */

function makeMonthYearPicker(className, fieldId) {
	$("." + className)
			.datepicker(
					{
						changeMonth : true,
						changeYear : true,
						showButtonPanel : true,
						buttonImage : "/wintersky-theme/images/ase/calendar.png",
						showOn : "both",
						dateFormat : 'mm/yy',
						onClose : function() {
							var month = $(
									"#ui-datepicker-div .ui-datepicker-month :selected")
									.val();
							var year = $(
									"#ui-datepicker-div .ui-datepicker-year :selected")
									.val();
							var monthval = (parseInt(month) < 9) ? "0"
									+ (parseInt(month) + 1) : ""
									+ (parseInt(month) + 1);
							if (fieldId != null && fieldId != "") {
								$("#" + fieldId).val(year + "" + monthval);
							}
							$(this).val(
									$.datepicker.formatDate('mm/yy', new Date(
											year, month, 1)));
							$(".ui-datepicker-calendar").show();
							$(".ui-datepicker-current").show();
						},

						beforeShow : function() {
							if ((selDate = $(this).val()).length > 0) {
								iYear = parseInt(selDate.substring(
										selDate.length - 4, selDate.length));
								iMonth = parseInt(selDate.substring(0, 2)) - 1;
								var date = new Date();
								date.setFullYear(parseInt(iYear), iMonth, 1);
								$(this).datepicker('option', 'defaultDate',
										date);
								$(this).datepicker('setDate', date);
							}
						}
					});

	$("." + className).focus(function() {
		$(".ui-datepicker-calendar").hide();
		$(".ui-datepicker-buttonpane").css("clear", "both");
		$(".ui-datepicker-current").hide();
	});
}

function Map() {
	this.keys = [], this.values = [], this.set = function(k, v) {
		var l = this.keys.length;
		this.keys[l] = k;
		this.values[l] = v;
		l = l + 1;
	}, this.get = function(k) {
		var returnValue = null;
		for (var i = 0; i < this.keys.length; i++) {
			if (this.keys[i] == k) {
				returnValue = this.values[i];
			}
		}
		return returnValue;
	}, this.contains = function(k) {
		var returnValue = false;
		for (var i = 0; i < this.keys.length; i++) {
			if (this.keys[i] == k) {
				returnValue = true;
			}
		}
		return returnValue;
	}
	this.size = function() {
		var returnValue = 0;
		for (var i = 0; i < this.keys.length; i++) {
			returnValue++;
		}
		return returnValue;
	}, this.remove = function(k) {
		var l = this.keys.length;
		for (var i = 0; i < this.keys.length; i++) {
			if (this.keys[i] == k) {
				this.keys.splice(i, 1);
				this.values.splice(i, 1);
			}
		}
	}
}

function MapIterator(map) {
	this.index = 0;
	this.length = map.keys.length;
	this.next = function() {
		var iN = this.index;
		this.index = this.index + 1;
		return {
			key : map.keys[iN],
			value : map.values[iN]
		};

	}
	this.hasNext = function() {
		var flag = false;
		if (this.index < this.length) {
			flag = true;
		}
		return flag;
	}
	this.keys = map.keys;
	this.values = map.values;
}

jQuery.fn.sort = function() {
	return this.pushStack([].sort.apply(this, arguments), []);
};
jQuery.fn.sortOptions = function(sortCallback) {
	jQuery('option', this).sort(sortCallback).appendTo(this);
	return this;
};
jQuery.fn.sortOptionsBy = function(getValueCallback) {
	var sortCallback = function(x, y) {
		var xValue = getValueCallback(x);
		var yValue = getValueCallback(y);
		return (xValue < yValue) ? -1 : (xValue > yValue) ? 1 : 0;
	};
};
jQuery.fn.sortOptionsByText = function() {
	return this.sortOptionsBy(function(opt) {
		return jQuery(opt).text().toUpperCase();
	});
};
jQuery.fn.sortOptionsByValue = function() {
	return this.sortOptionsBy(function(opt) {
		return jQuery(opt).val();
	});
};
jQuery.fn.sortOptionsByParsedValue = function() {
	return this.sortOptionsBy(function(opt) {
		return parseFloat(jQuery(opt).val());
	});
};

function loadCustomFileds(entityName, recordId, divIdToPopulate) {
	var customFieldsURL = Liferay.PortletURL.createRenderURL();
	customFieldsURL.setParameter("struts_action", "/ase/customfields_action");
	customFieldsURL.setParameter("CMD", "helper");
	customFieldsURL.setParameter("entity", entityName);
	customFieldsURL.setParameter("recId", recordId);
	customFieldsURL.setWindowState("exclusive");
	customFieldsURL.setPlid(customFieldPid);
	customFieldsURL.setPortletId("customfields_WAR_alepoutils5231");
	$.ajaxq('ajaxQueue', {
		mode : 'queue',
		type : "get",
		url : customFieldsURL,
		success : function(data) {
			$('#' + divIdToPopulate).html(data);
		}
	});
}

function displayPage(url, divToReplace, extendSuccessAction, actionDiv) {
	if (typeof (divToReplace) != "undefined") {
		divToReplace = "#" + divToReplace;
	} else {
		divToReplace = '#content-panel';
	}
	if (typeof (actionDiv) != "undefined") {
		actionDiv = "#" + actionDiv;
	} else {
		actionDiv = divToReplace;
	}
	var actionHTML;
	$
			.ajax({
				type : "get",
				url : url,
				beforeSend : function() {
					actionHTML = $(actionDiv).find('.actions').html();
					$(actionDiv).find('.actions').html(
							'<span class="processing">&nbsp;</span>');
					$('.response').remove();
					return true;
				},
				success : function(data) {
					$(actionDiv).find('.actions').html(actionHTML);
					var currectDate1 = new Date();
					var currentTime1 = currectDate1.getTime();
					$(divToReplace).html(data);
					$(document)
							.ajaxStop(
									function() {
										setTimeout(
												function() {
													$(divToReplace)
															.append(
																	'<script type="text/javascript" 	src="/wintersky-theme/javascript/ase/onload.js?t='
																			+ currentTime1
																			+ '"></script>');
												}, 100);
										$(document).unbind('ajaxStop');
									});
					if (typeof (extendSuccessAction) != "undefined") {
						parent[extendSuccessAction](data);
					}
				},
				error : function(data) {
					$(actionDiv).find('.actions').html(actionHTML);
					$(actionDiv)
							.before(
									'<span class="response portlet-msg-error"> Error while loading page. Please contact System Admistrator </span>');
				}
			});
}
jQuery.ajaxq = function(queue, options) {
	// Initialize storage for request queues if it's not initialized yet
	if (typeof document.ajaxq == "undefined")
		document.ajaxq = {
			q : {},
			r : null
		};

	// Initialize current queue if it's not initialized yet
	if (typeof document.ajaxq.q[queue] == "undefined")
		document.ajaxq.q[queue] = [];

	if (typeof options != "undefined") // Request settings are given, enqueue
										// the new request
	{
		// Copy the original options, because options.complete is going to be
		// overridden

		var optionsCopy = {};
		for ( var o in options)
			optionsCopy[o] = options[o];
		options = optionsCopy;

		// Override the original callback

		var originalCompleteCallback = options.complete;

		options.complete = function(request, status) {
			// Dequeue the current request
			document.ajaxq.q[queue].shift();
			document.ajaxq.r = null;

			// Run the original callback
			if (originalCompleteCallback)
				originalCompleteCallback(request, status);

			// Run the next request from the queue
			if (document.ajaxq.q[queue].length > 0)
				document.ajaxq.r = jQuery.ajax(document.ajaxq.q[queue][0]);
		};

		// Enqueue the request
		document.ajaxq.q[queue].push(options);

		// Also, if no request is currently running, start it
		if (document.ajaxq.q[queue].length == 1)
			document.ajaxq.r = jQuery.ajax(options);
	} else // No request settings are given, stop current request and clear the
			// queue
	{
		if (document.ajaxq.r) {
			document.ajaxq.r.abort();
			document.ajaxq.r = null;
		}

		document.ajaxq.q[queue] = [];
	}
}

function validateAndGetSearchData(searchFordId, fromField, toField,
		daysToRestrict) {
	setDefaultSearchDate(searchFordId, fromField, toField, 0);
	var restrictionResult = setRestrictionOnDateSerach(searchFordId, fromField,
			toField, daysToRestrict);
	var columns = '';
	var values = '';
	var conditions = '';
	if ($('#' + searchFordId).valid() && restrictionResult) {
		var ssearch = getSearchCriteria(searchFordId);
		columns = ssearch['SEARCH_COLUMNS'];
		values = ssearch['SEARCH_VALUES'];
		conditions = ssearch['SEARCH_CONDITIONS'];
	}
	var output = new Object();
	var updated_values = '';
	var formatter = new SimpleDateFormat('dd-MMM-yyyy HH:mm:ss');
	values.split(',').forEach(
			function(element) {
				if (element.indexOf('[d]') === 0) {
					element = '[d]'
							+ formatter
									.format(Date.parse(element.substring(3)));
				}
				updated_values = updated_values + element + ',';
			});
	console.log('updated_values: ' + updated_values);
	output['SEARCH_COLUMNS'] = columns;
	output['SEARCH_VALUES'] = updated_values;
	output['SEARCH_CONDITIONS'] = conditions;
	return output;
}

function getResponseMessageWithCovertedCode(response) {
	var statusCode = padZeros(response.statusCode);
	var _statusCode = ("" + statusCode).replace(/(\d)(?=(\d\d\d)+(?!\d))/g,
			"$1-");
	return response.statusText + " [Error code " + _statusCode + "]";
}
function padZeros(num) {
	var s = "000000000" + num;
	return s.substr(s.length - 9);
}

function processAjaxPostRequest(restAPIURL, postData, callBackFunction) {

	$.ajax({
		"dataType" : 'json',
		"type" : 'post',
		"url" : restAPIURL,
		'data' : postData,
		success : function(data) {
			callBackFunction(null, data);
		},
		error : function(erordata) {
			callBackFunction(erordata);
		}
	});

}

/*
 * Functions to import
 */

function openPopUpForImport(tplFileName, url, tableIdentifier) {
	modalPopup('Import', url);
}

function confirmExport(deleteMultiple, url, tableIdentifier, formId) {
	var isInitial = true;
	var indices = "";
	$("[name='deleteItem']:checked").each(function() {
		if (isInitial) {
			indices = this.value;
			isInitial = false;
		} else {
			indices = indices + "," + this.value;
		}
	});
	url = url.replace("INDEX_HOLDER", indices);
	window.location = url;

}

function currencyFormater(amount, decimalPlaces) {
	var decimals = decimalPlaces.split(".")[1].length;
	return parseFloat(amount).toFixed(decimals);
}

function modalPopup(title, url) {

	console.log('modalPopup:', title, url);
	
	Liferay.Util.openWindow(
			{
				dialog: {
					//cssClass: 'aui-popup-example',
					destroyOnHide: true,
					height: 500,
					width: 500
				},
				dialogIframe: {
					//bodyCssClass: 'custom-css-class'
				},
				title: title,
				uri: url
			}
		);

}