
(function($) {


function fnInvertKeyValues( aIn )
{
	var aRet=[];
	for ( var i=0, iLen=aIn.length ; i<iLen ; i++ )
	{
		aRet[ aIn[i] ] = i;
	}
	return aRet;
}

Preference = function( oDTSettings )
{
	/* Santiy check that we are a new instance */
	if ( !this.CLASS || this.CLASS != "Preference" )
	{
		alert(this.CLASS);
		alert( "Warning: Preference must be initialised with the keyword 'new'" );
	}
	
	
	/* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *
	 * Public class variables
	 * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * */
	
	/**
	 * @namespace Settings object which contains customisable information for ColVis instance
	 */
	this.s = {
		/**
		 * DataTables settings object
		 *  @property dt
		 *  @type     Object
		 *  @default  null
		 */
		"dt": null,
		
		"plid": null,
		
		/**
		 * Mode of activation. Can be 'click' or 'mouseover'
		 *  @property activate
		 *  @type     String
		 *  @default  click
		 */
		"activate": "click",
		
		/**
		 * Text used for the button
		 *  @property buttonText
		 *  @type     String
		 *  @default  Show / hide columns
		 */
		"buttonText": Liferay.Language.get('SEARCHPREFERENCES'),
		
		/**
		 * Flag to say if the collection is hidden
		 *  @property hidden
		 *  @type     boolean
		 *  @default  true
		 */
		"hidden": true,
		
		/**
		 * List of columns (integers) which should be excluded from the list
		 *  @property aiExclude
		 *  @type     Array
		 *  @default  []
		 */
		"aiExclude": []
	};
	
	
	/**
	 * @namespace Common and useful DOM elements for the class instance
	 */
	this.dom = {
		/**
		 * Wrapper for the button - given back to DataTables as the node to insert
		 *  @property wrapper
		 *  @type     Node
		 *  @default  null
		 */
			/**
			 * Wrapper for the button - given back to DataTables as the node to insert
			 *  @property wrapper
			 *  @type     Node
			 *  @default  null
			 */
			"wrapper": null,
			
			/**
			 * Activation button
			 *  @property button
			 *  @type     Node
			 *  @default  null
			 */
			"button": null,
			
			/**
			 * Collection list node
			 *  @property collection
			 *  @type     Node
			 *  @default  null
			 */
			"collection": null,
			
			/**
			 * Background node used for shading the display and event capturing
			 *  @property background
			 *  @type     Node
			 *  @default  null
			 */
			"background": null,
			
			/**
			 * Element to position over the activation button to catch mouse events when using mouseover
			 *  @property catcher
			 *  @type     Node
			 *  @default  null
			 */
			"catcher": null,
			
			/**
			 * List of button elements
			 *  @property buttons
			 *  @type     Array
			 *  @default  []
			 */
			"buttons": []
		
			
		};	
	/* Constructor logic */
	this.s.dt = oDTSettings;
	this._fnConstruct();
	return this;
};

Preference.prototype = {
		
		/**
		 * Constructor logic
		 *  @method  _fnConstruct
		 *  @returns void
		 *  @private 
		 */
		"_fnConstruct": function ()
		{
			
			var that = this;
			this._fnApplyCustomisation();
			var customFieldsURL = Liferay.PortletURL.createRenderURL();
			this.s.plid = (customFieldsURL.options.p_l_id);
			
			this.dom.wrapper = document.createElement('div');
			this.dom.wrapper.className = "ColVis TableTools";
			this.dom.button = this._fnDomBaseButton( this.s.buttonText );
			this.dom.wrapper.appendChild( this.dom.button );
			
			
			this.s.dt.aoBeforeDrawCallback.push( {
				"fn": function () {
					that._fnBeforeDrawCallback.call( that );
				},
				"sName": "ColVis"
			} );
			this.s.dt.aoDrawCallback.push( {
				"fn": function () {
					that._fnDrawCallback.call( that );
				},
				"sName": "ColVis"
			} );
		},
		
		/**
		 * On each table draw, check the visiblity checkboxes as needed. This allows any process to
		 * update the table's column visiblity and ColVis will still be accurate.
		 *  @method  _fnDrawCallback
		 *  @returns void
		 *  @private 
		 */
		"_fnBeforeDrawCallback": function ()
		{
			
			// preferences can be loaded herere
			var that  = this;
			
			var hiddenColumnPref = new Array();
			var colOrderPref = new Array();
			var isPresent = false;
			var dataObj = new Array();
			var userid = themeDisplay.getUserId();
			
			dataObj.push({"name":"plid","value":that.s.plid});
			dataObj.push({"name":"CMD","value":"get"});
			dataObj.push({"name":"userid","value":userid});
			var tableId = that.s.dt.sTableId;
			dataObj.push({"name":"tableId","value":tableId});
			$.ajax( {
				"dataType": 'json',
				"type": "POST",
				"url": '/wintersky-theme/html/datatable_preference.jsp',
				"data": dataObj,
				"async":false,
			    success:    function(data) {
			    	if(data.statusCode == 0)
			    	{
			    		var hiddenColumns = data.entity.hiddenColumns;
			    		hiddenColumnPref = hiddenColumns.split(",");
			    		var colOrder = data.entity.columnOrder;	
			    		if(colOrder!=null && colOrder!="" ){
			    			colOrderPref = $.parseJSON(colOrder);
			    		}
			    		isPresent =true;
					}									    	
				},
				error: function(data){
					
				}
			});
			if(isPresent){
				
				var hiddenColumnPrefP = new Array();				
				for(var k = 0;k < hiddenColumnPref.length;k++){
					hiddenColumnPrefP[k] = escape(hiddenColumnPref[k]);
				}	
				
			var aoColumns = this.s.dt.aoColumns;	
			
				for ( var i=0, iLen=aoColumns.length ; i<iLen ; i=i+1 )
				{	
					if($.inArray(i,that.s.aiExclude) != -1){
						
						aoColumns[i].bVisible=false;
					}else{
						if($.inArray(escape(aoColumns[i].sName), hiddenColumnPrefP) != -1){
							aoColumns[i].bVisible=false;
						}						
						else{					
							aoColumns[i].bVisible=true;
						}
					}
				}
				if(colOrderPref.length > 0){					
				
					if ( !that.s.dt._bInitComplete )
					{
						var bDone = false;
						this.s.dt.aoDrawCallback.push( {
							"fn": function () {
								if ( !that.s.dt._bInitComplete && !bDone )
								{
									bDone = true;
									var resort = fnInvertKeyValues( colOrderPref );
									that.s.dt.oInstance._oPluginColReorder._fnOrderColumns.call( that, resort );
								}
							},
							"sName": "ColReorder_Pre"
						} );
					}
					else
					{
						var resort = fnInvertKeyValues( colOrderPref );
						that.s.dt.oInstance._oPluginColReorder._fnOrderColumns.call( that, resort );
					}
				}
			}
		},
		"_fnDrawCallback": function ()
		{
			var aoColumns = this.s.dt.aoColumns;
			var j=0;
			for ( var i=0, iLen=aoColumns.length ; i<iLen ; i++ )
			{
				var title = $("<div></div>").html(this.s.dt.aoColumns[i].sTitle).text();
				if($.trim(title) !="" && $.trim(title) !=" "){
					if ( this.dom.buttons[j] !== null )
					{
						if ( aoColumns[i].bVisible )
						{
							$('input.showhide', this.dom.buttons[j]).attr('checked','checked');
						}
						else
						{
							$('input.showhide', this.dom.buttons[j]).removeAttr('checked');
						}
						j=j+1;
					}
				}
			}
		},
		
		/**
		 * Create the DOM for a show / hide button
		 *  @method  _fnDomColumnButton
		 *  @param {int} i Column in question
		 *  @returns {Node} Created button
		 *  @private 
		 */
		"_fnDomColumnButton": function ( i )
		{
			var
				that = this,
				oColumn = this.s.dt.aoColumns[i];
			  
			var isTablibTable = this.s.dt.sTaglibTable;
			var defaultSearchColumns = new Array();
			var defaultSearchColumnsTemp = this.s.dt.sTaglibSearchColumns.split(",");
			for(var k = 0;k < defaultSearchColumnsTemp.length;k++){
				defaultSearchColumns[k] = escape(defaultSearchColumnsTemp[k].split("=")[0]);
			}	
			
			var title = $("<div></div>").html(oColumn.sTitle).text();
			var name = escape(oColumn.sName);
			var buttonHtml = "";	
			var disabledother = "";			
			if(name.indexOf("table.") == -1){
				disabledother = " disabled=disabled ";			
			}	
			buttonHtml += '<td width="1" style="text-align:center;padding:4px 10px"><span class="ColVis_radio"><input class="showhide" name="'+name+'" '+disabledother+' type="checkbox"></span></td>';	
			if(isTablibTable){
				var disabled = "";
				
				var checkedClass = "";
				var checked = "";
				var name = name.split("@")[0];				
				if(name.indexOf("table.") == -1 || $.inArray(name, defaultSearchColumns) != -1){
					disabled = " disabled=disabled ";					
					if($.inArray(name, defaultSearchColumns) != -1){
						checkedClass = "defaultchecked"
						checked = " checked=checked"
					}
				}					
				buttonHtml += '<td width="1" style="text-align:center;padding:4px 10px"><span class="ColVis_radio"><input class="searchColumns '+checkedClass+'" '+checked+' '+disabled+' name="'+name+'" type="checkbox"></span></td>';
			}
			buttonHtml += '<td style="padding:4px 10px"><span class="ColVis_title">'+title+'</span></td>';
			var nButton = $(
				buttonHtml );
			
			
			$(".showhide",$(nButton)).click( function (e) {
				var showHide = $(this).is(":checked") ? true : false;
				
				
				/* Need to consider the case where the initialiser created more than one table - change the
				 * API index that DataTables is using
				 */
				var oldIndex = $.fn.dataTableExt.iApiIndex;
				$.fn.dataTableExt.iApiIndex = that._fnDataTablesApiIndex.call(that);
				that.s.dt.oInstance.fnSetColumnVis( i, showHide );
				$.fn.dataTableExt.iApiIndex = oldIndex; /* Restore */
			} );
			return nButton;
		},
		
		"_fnAddButtons": function ()
		{
			
			var isTablibTable = this.s.dt.sTaglibTable;
			
			var
				nButton,
				sExclude = ","+this.s.aiExclude.join(',')+",";
			var table = document.createElement("table");
			table.className="taglib-search-iterator";
			var tr = document.createElement("tr");
			var j =0;
			var k = 3;
			if(isTablibTable){
				k = 1;
				var headText = "";
				for(var p =0;p<k;p++){				
					headText+="<th  style='width:100px;text-align:center;padding:5px 10px'>"+Liferay.Language.get("SHOW_HIDE_COLUMN")+"</th>" +
						"<th style='width:100px;text-align:center;padding:5px 10px'>"+Liferay.Language.get("SEARCH_ENABLE")+"</th>" +
						"<th  style='padding:5px 10px'>"+Liferay.Language.get("COLUMN_TITLE")+"</th>" +
						"";
				}
				$(table).append($("<thead><tr class='portlet-section-header results-header'>"+headText+"</tr></thead>"));
				$(table).append($("<tr><td colspan='3'> <hr>"+"</td></tr>"));
			}
			for ( var i=0, iLen=this.s.dt.aoColumns.length ; i<iLen ; i++ )
			{
				if ( sExclude.indexOf( ","+i+"," ) == -1 )
				{
					var title = $("<div></div>").html(this.s.dt.aoColumns[i].sTitle).text();
					if($.trim(title) !="" && $.trim(title) !=" "){
						nButton = this._fnDomColumnButton( i );
						this.dom.buttons.push( nButton );
						if(j % k == 0){
							table.appendChild( tr );
							tr = document.createElement("tr")
						}		
						
						$(tr).append(nButton);	
						j++;
					}
				}
				else
				{
					this.dom.buttons.push( null );
				}
			}			
			table.appendChild( tr );
			$(".button_container",$(this.dom.collection)).append(table);
			
		},
		/**
		 * Get the position in the DataTables instance array of the table for this instance of ColVis
		 *  @method  _fnDataTablesApiIndex
		 *  @returns {int} Index
		 *  @private 
		 */
		"_fnDataTablesApiIndex": function ()
		{
			for ( var i=0, iLen=this.s.dt.oInstance.length ; i<iLen ; i++ )
			{
				if ( this.s.dt.oInstance[i] == this.s.dt.nTable )
				{
					return i;
				}
			}
			return 0;
		},
		"_fnApplyCustomisation": function ()
		{
			if ( typeof this.s.dt.oInit.oColVis != 'undefined' )
			{
				var oConfig = this.s.dt.oInit.oColVis;
				
				if ( typeof oConfig.activate != 'undefined' )
				{
					this.s.activate = oConfig.activate;
				}
				
				if ( typeof oConfig.buttonText != 'undefined' )
				{
					this.s.buttonText = oConfig.buttonText;
				}
				
				if ( typeof oConfig.aiExclude != 'undefined' )
				{
					this.s.aiExclude = oConfig.aiExclude;
				}
			}
		},		
		/**
		 * Create the DOM needed for the button and apply some base properties. All buttons start here
		 *  @method  _fnDomBaseButton
		 *  @param   {String} text Button text
		 *  @returns {Node} DIV element for the button
		 *  @private 
		 */
		"_fnDomBaseButton": function ( text )
		{
			var	that = this,
			  nButton = document.createElement('input'),
			  nSpan = document.createElement('span'),
				sEvent = this.s.activate=="mouseover" ? "mouseover" : "click";
			nButton.value=text;
			nButton.type="button";
			nButton.className="view-button"
			//nButton.className = !this.s.dt.bJUI ? "ColVis_Button TableTools_Button" :
			//	"ColVis_Button TableTools_Button ui-button ui-state-default";
			//nButton.appendChild( nSpan );
			//nSpan.innerHTML = text;
			this.dom.collection = this._fnDomCollection();
			this._fnAddButtons();
			
			$(nButton).bind( sEvent, function (e) {
				that._fnCollectionShow();
				e.preventDefault();
			} );
			
			return nButton;
		},
		
		"_fnDomCollection": function ()
		{
			var that = this;
			var userid = themeDisplay.getUserId();
			
			var dialogObj = $("<div class='preference_container'></div>");
			
			var form = "<fieldset><form><table class=\"taglib-search-iterator\" width=\"90%\"><tr><td class=\"button_container\"><\/td><\/tr><\/table><br/><hr/><br/><div class='actions'><input type='hidden' class='actionCMD' /><input type=\"submit\" onclick='$(\".actionCMD\",$(\".preference_container\")).val(\"save\")' class=\"save-button preferenesavebtn\"  value=\""+Liferay.Language.get('SAVE_PREFERENCES')+"\"\/> <input type=\"submit\" class=\"remove-button preferenesavebtn\" onclick='$(\".actionCMD\",$(\".preference_container\")).val(\"clear\")'  value=\""+Liferay.Language.get('CLEAR_PREFERENCES')+"\"\/> <input type=\"button\" class=\"cancel-button preferenesavebtn\" onclick='Liferay.Popup.close(this)'  value=\""+Liferay.Language.get('CLOSE')+"\"\/></div></form></fieldset>";
			
			$(dialogObj).append($("<div class='formcontainer'></div>").append($(form)));
			var actionHTML;
			$(".formcontainer form",$(dialogObj)).bind( 'submit', function (e) {
				var actionCMD = $(".actionCMD",$(dialogObj).find('.formcontainer')).val();
				var dataObj = new Array();
				$('.response').remove();			
				actionHTML = $(dialogObj).find('.actions').html();
				$(dialogObj).find('.formcontainer').find('.actions').html('<span class="processing">&nbsp;</span>');
				
				var hiddenColumns = "";
				$("[type=checkbox].showhide",$(dialogObj).find('.formcontainer')).each(function(){
					if(!$(this).is(":checked")){
						hiddenColumns +=hiddenColumns==""?$(this).attr("name"):","+$(this).attr("name");
					}					
				});
				var searchColumns = "";
				$("[type=checkbox].searchColumns",$(dialogObj).find('.formcontainer')).each(function(){
					if($(this).is(":checked") && !$(this).is(":disabled")){
						searchColumns +=searchColumns==""?$(this).attr("name"):","+$(this).attr("name");
					}					
				});
				
				dataObj.push({"name":"searchColumns","value":searchColumns});
				dataObj.push({"name":"hiddenColumns","value":hiddenColumns});
				dataObj.push({"name":"plid","value":that.s.plid});
				dataObj.push({"name":"CMD","value":actionCMD});
				dataObj.push({"name":"userid","value":userid});
				var tableId = that.s.dt.sTableId;
				dataObj.push({"name":"tableId","value":tableId});
			
				/* Column reordering */
				var origIndex = [];
				var a = [];
				for ( i=0, iLen=that.s.dt.aoColumns.length ; i<iLen ; i++ ) {
					origIndex.push(i);
					a.push( that.s.dt.aoColumns[i]._ColReorder_iOrigCol );
				}
				var sequenceChanged = false;
				for(var k =0; k < a.length;k++){
					if(a[k] != origIndex[k]){
						sequenceChanged =true;
					}
				}			
				if(sequenceChanged){
					dataObj.push({"name":"columnOrder","value":JSON.stringify(a)});
				}
				$.ajax( {
					"dataType": 'json',
					"type": "POST",
					"url": '/wintersky-theme/html/datatable_preference.jsp',
					"data": dataObj,					
				    success:    function(data) {
				    	if(data.statusCode == 0)
				    	{
				    		$(dialogObj).find('.formcontainer').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
				    		$(dialogObj).find('.formcontainer').find('.actions').html(actionHTML);
				    	}
						else
						{
							$(dialogObj).find('.formcontainer').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
							$(dialogObj).find('.formcontainer').find('.actions').html(actionHTML);
						}				    	
					},
					error: function(data)
					{
						$(dialogObj).find('.formcontainer').before('<span class="response portlet-msg-error"> Unkown Error </span>');
						$(dialogObj).find('.formcontainer').find('.actions').html(actionHTML);			
					}
				});				
				return false;
			} );
			return dialogObj;
		},

		
		
		/**
		 * Show the show / hide list and the background
		 *  @method  _fnCollectionShow
		 *  @returns void
		 *  @private 
		 */
		"_fnCollectionShow": function ()
		{
			var that = this;
			
			$('.response').remove();		
			
			
			
			var searchColumnPref = new Array();
			var dataObj = new Array();
			var userid = themeDisplay.getUserId();
			
			dataObj.push({"name":"plid","value":that.s.plid});
			dataObj.push({"name":"CMD","value":"get"});
			dataObj.push({"name":"userid","value":userid});
			var tableId = that.s.dt.sTableId;
			dataObj.push({"name":"tableId","value":tableId});
			$.ajax( {
				"dataType": 'json',
				"type": "POST",
				"url": '/wintersky-theme/html/datatable_preference.jsp',
				"data": dataObj,
				"async":false,
			    success:    function(data) {
			    	if(data.statusCode == 0)
			    	{
			    		 var searchColumns = data.entity.searchColumns;
			    		 searchColumnPref1 = searchColumns.split(",");
			    		 var searchColumnPref = new Array();
			    		 for(var j =0;j<searchColumnPref1.length;j++){
			    			 searchColumnPref[j] =escape(searchColumnPref1[j]); 
			    		 }
			    		 var aoColumns = that.s.dt.aoColumns;			
						for ( var i=0, iLen=aoColumns.length ; i<iLen ; i++ )
						{			
							var name = aoColumns[i].sName.split("@")[0];
							
							if(!$("[name="+escape(name)+"].searchColumns",$(that.dom.collection)).is(":disabled")){
								if($.inArray(escape(name), searchColumnPref) != -1){
									$("[name="+escape(name)+"].searchColumns",$(that.dom.collection)).attr("checked","checked");
								}else{
									$("[name="+escape(name)+"].searchColumns",$(that.dom.collection)).removeAttr("checked");
								}
							}
						}
					}									    	
				},
				error: function(data){
					
				}
			});
			
			$(this.dom.collection).dialog({
				draggable: true,
				title: "Set Search & Column Preferences", 				
				modal: true, 
				position:[300,0],
				width: 'auto',
				height: 'auto',
				resizable: false,
				open: function(event, ui) {		
					$(".preference_container").css("height", null);
				}
			});	
			
		}
	};


Preference.aInstances = [];

/**
 * Name of this class
 *  @constant CLASS
 *  @type     String
 *  @default  ColVis
 */
Preference.prototype.CLASS = "Preference";


/**
 * ColVis version
 *  @constant  VERSION
 *  @type      String
 *  @default   1.0.3
 */
Preference.VERSION = "1.0.3";
Preference.prototype.VERSION = Preference.VERSION;



/* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *
 * Initialisation
 * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * */

/*
 * Register a new feature with DataTables
 */
if ( typeof $.fn.dataTable == "function" &&
     typeof $.fn.dataTableExt.fnVersionCheck == "function" &&
     $.fn.dataTableExt.fnVersionCheck('1.7.0') )
{
	$.fn.dataTableExt.aoFeatures.push( {
		"fnInit": function( oDTSettings ) {			
			var oPreference = new Preference( oDTSettings );
			Preference.aInstances.push( oPreference );
			return oPreference.dom.wrapper;
		},
		"cFeature": "C",
		"sFeature": "Preference"
	} );
}
else
{
	alert( "Warning: Preference requires DataTables 1.7 or greater");
}

})(jQuery);
