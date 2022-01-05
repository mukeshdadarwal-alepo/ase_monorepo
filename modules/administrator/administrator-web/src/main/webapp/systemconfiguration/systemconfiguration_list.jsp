<%@ include file="../init.jsp" %>
<%
	String strutsPath="/ase/systemconfiguration_action";
	PortletURL addURL = renderResponse.createRenderURL(); 
	addURL.setParameter("mvcPath", "/systemconfiguration/systemconfiguration_form.jsp");
	addURL.setParameter("CMD", "form"); 
	addURL.setWindowState(LiferayWindowState.POP_UP);
	//
    PortletURL editURL = renderResponse.createRenderURL();
    editURL.setParameter("mvcPath", "/systemconfiguration/systemconfiguration_form.jsp");
    editURL.setParameter("CMD", "edit");
    editURL.setParameter("recId", "recId_value");
    editURL.setWindowState(LiferayWindowState.POP_UP);
    //
    PortletURL cloneURL = renderResponse.createRenderURL();
    cloneURL.setParameter("mvcPath", "/systemconfiguration/systemconfiguration_form.jsp");
    cloneURL.setParameter("CMD", "clone");
    cloneURL.setParameter("recId", "recId_value");
    cloneURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL groupURL = renderResponse.createRenderURL(); 
	groupURL.setParameter("mvcPath", "/groupedconfiguration/groupedconfiguration_update.jsp");
	groupURL.setParameter("CMD", "groupconfiguration");
	groupURL.setWindowState(LiferayWindowState.POP_UP);
	
	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "systemConguration.list");
 %>
<script type="text/javascript">
	var aoData = {};
	function returnRenderURL(dataValue, displayValue)
	{
		var renderURL = '<%=editURL.toString()%>';
		renderURL.replace("recId_value", dataValue);
		var popup_url=renderURL.replace("recId_value", dataValue);
		var return_url = 'onclick="modalPopup(\'Update\',\'' + popup_url + '\' )"';
		return "<a href='javascript:;;' "+return_url +">"+ displayValue + "</a>";
	}
	function returnCloneURL(dataValue, displayValue)
	{
		var renderURL = '<%=cloneURL.toString()%>';
		renderURL.replace("recId_value", dataValue);
		var popup_url=renderURL.replace("recId_value", dataValue);
		var return_url = 'onclick="modalPopup(\'Update\',\'' + popup_url + '\' )"';
		return "<a href='javascript:;;' "+return_url +">"+ displayValue + "</a>";
	}
	$(document).ready(function() {
	    oTableSystemConfiguration = $('#example').DataTable( {
	    	"processing": true,
	        "serverSide": true,
	        "pageLength": 10,
	        "lengthMenu": [[10, 25, 50, 100, 1000, 5000], [10, 25, 50, 100, 1000, 5000]],
	        "ajax": {
	            "url": '<%=resourceURL%>',
	            "data": function ( data, callback ) {
	            	console.log( 'data, callback, settings:',data, callback);
	            	var search = getSearchCriteria('searchSystemConfiguration');
	            	data["searchColumns"]  = searchColumns;
	            	data["searchValues"]  =  searchValues;
	            	data["searchConditions"]  =  searchConditions;
					console.log('sending data to server',data);
		 			return data;
		    	}
	        },
	        "drawCallback": function( settings ) {
	            var api = this.api();
	            if(api.rows().data().length == 0){
	            	showSearch('#searchSystemConfiguration','#alepo-systemconfiguration-list');
				}
				else{
					hideSearch('#searchSystemConfiguration','#alepo-systemconfiguration-list');
				}
	        },
	        "dom": '<"alptabletop"lB>rtip<"alptablebottom">',
	        "buttons": [
	            'copy', 'excel', 'pdf', 'colvis'
	        ],
	        "colReorder": true,
	        "columnDefs": [
	            { "targets": 2, "visible": false },
	            { "targets": 5, "searchable": false,"orderable": false }
	        ],
	        "columns": [
	        	{
	                "className":      'dt-control',
	                "orderable":      false,
	                "data":           null,
	                "defaultContent": ''
	            },
				{
					"data" : "subSystemIndex",
					"name" : "table.b.subSystemIndex",
					"title" : "SubSystemIndex",
					render: function(data, type, row) {
						if(data==1){   
							return returnRenderURL(data + ','+ row['configGroup'] + ','+ row['configKey'],'admin');
						}else if (data==2){
							return returnRenderURL(data + ','+ row['configGroup'] + ','+ row['configKey'],'wsrc');
						}else if(data==3){
							return returnRenderURL(data + ','+ row['configGroup'] + ','+ row['configKey'],'dunning');
						}else if(data==4){
							return returnRenderURL(data + ','+ row['configGroup'] + ','+ row['configKey'],'billing');
						}
						return data;
	                }
				}, {
					"data" : "configGroup",
					"name" : "table.b.configGroup",
					"title" : "ConfigGroup"
				}, {
					"data" : "configKey",
					"name" : "table.b.configKey",
					"title" : "ConfigKey"
				}, {
					"data" : "configValue",
					"name" : "table.b.configValue",
					"title" : "ConfigValue"
				}, {
	                "orderable":      false,
	                "data":           null,
	                "defaultContent": '',
					render: function(data, type, row) {
						console.log('row:',row, ', data:',data, ", type:",type);
						//console.log('Cloning ..... subSystemIndex:',row['subSystemIndex'] + ',configGroup:'+ row['configGroup'] + ', configKey: '+ row['configKey']);
						return returnCloneURL(row['subSystemIndex'] + ','+ row['configGroup'] + ','+ row['configKey'],'Clone');
	                }
	            }
			],
			"order": [[ 1, "asc" ],[ 2, "asc" ]],
			"rowGroup": {
				startRender: function ( rows, group ) {
	                return group +' ('+rows.count()+')' + '<a href="javascript:;;" style="float:right;" onclick="return updateGroup('+"'"+group+"'"+')"><liferay-ui:message key="UPDATE" /></a>' ;
	            },
	            dataSrc: "configGroup"
	        }
		});
	    
	    
		 // Add event listener for opening and closing details
		    $('#example tbody').on('click', 'td.dt-control', function () {
		        var tr = $(this).closest('tr');
		        var row = oTableSystemConfiguration.row( tr );
		 
		        if ( row.child.isShown() ) {
		            // This row is already open - close it
		            row.child.hide();
		            tr.removeClass('shown');
		        }
		        else {
		            // Open this row
		            row.child( format(row.data()) ).show();
		            tr.addClass('shown');
		        }
		    } );
	});
	
	function updateGroup(group ){
		console.log(" group :",group );
	}
	
	function format ( d ) {
		//console.log('child data',d)
	    // `d` is the original data object for the row
	    return '<table cellpadding="5" cellspacing="0" border="0" style="padding-left:50px;">'+
	        '<tr>'+
	            '<td>Full name:</td>'+
	            '<td> </td>'+
	        '</tr>'+
	        '<tr>'+
	            '<td>Extension number:</td>'+
	            '<td> </td>'+
	        '</tr>'+
	        '<tr>'+
	            '<td>Extra info:</td>'+
	            '<td>And any further details here (images etc)...</td>'+
	        '</tr>'+
	    '</table>';
	}
</script>
<style>
.alptop .btn-group, .btn-group-vertical {
    float: right;
    vertical-align: middle;
}
</style>
<form id="alepo-systemconfiguration-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<fieldset>
		<legend>
			<liferay-ui:message key="SYSTEM_CONFIGURATION" />
		</legend>
		<div class="actions">
		<input id="add-button" TYPE="button" value="<liferay-ui:message key="ADD_SYSTEM_CONFIGURATION"/>" onClick="modalPopup('<liferay-ui:message key="ADD_SYSTEM_CONFIGURATION"/>','<%=addURL%>');"/>
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchSystemConfiguration','#alepo-systemconfiguration-list');" />
		</div>
		<table id="example" class="display" style="width:100%">
	        <thead>
	            <tr>
	            	<th></th>
	                <th>ID</th>
	                <th><liferay-ui:message key="CONGURATION_GROUP" /></th>
	                <th>ConfigKey</th>
	                <th>ConfigValue</th>
	                <th><liferay-ui:message key="CLONE" /></th>
	            </tr>
	        </thead>
	    </table>
	</fieldset>
</form>

    