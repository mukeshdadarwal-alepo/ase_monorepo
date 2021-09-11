/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 * 
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 * 
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

/*
 * This function gets loaded when all the HTML, not including the portlets, is
 * loaded.
 */
AUI().ready(function() {
});

/*
 * This function gets loaded after each and every portlet on the page.
 * 
 * portletId: the current portlet's id node: the Alloy Node object of the
 * current portlet
 */
Liferay.Portlet.ready(function(_portletId, _node) {
	console.log('_portletId:', _portletId, '_node:', _node);
});

/*
 * This function gets loaded when everything, including the portlets, is on the
 * page.
 */
Liferay.on('allPortletsReady', function() {
	console.log('allPortletsReady in main js');
});

jQuery(document).ready(function() {
		console.log('In main js file ready function');
		jQuery('input[type=text]').addClass('form-control');
		jQuery('input[type=checkbox]').addClass('form-control');
		jQuery('input[type=radio]').addClass('form-control');
		jQuery('select').addClass('form-control');
		jQuery('textarea').addClass('form-control');
		jQuery('textarea').addClass('wintersky');

		var formId = jQuery('form').attr('id');
		console.log('formId:', formId);

	});