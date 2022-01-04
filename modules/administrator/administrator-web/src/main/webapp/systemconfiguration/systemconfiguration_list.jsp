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
	
	$(document).ready(function() {
	    oTableSystemConfiguration = $('#example').DataTable( {
	    	"processing": true,
	        "serverSide": true,
	        "pageLength": 10,
	        "lengthMenu": [[10, 25, 50, 100, 1000, 5000], [10, 25, 50, 100, 1000, 5000]],
	        "ajax": {
	            "url": '<%=resourceURL%>',
	            "data": function ( aoData ) {
	            	var search = getSearchCriteria('searchSystemConfiguration');
					aoData["searchColumns"]  = searchColumns;
					aoData["searchValues"]  =  searchValues;
					aoData["searchConditions"]  =  searchConditions;
					console.log('aoData',aoData);
		 			return aoData;
		         }},
		         "dom": '<"alptop"lB>rtip<"clear">',
		         buttons: [
		             'copy', 'excel', 'pdf'
		         ],
		         "columnDefs": [
		             { "targets": 1, "visible": false },
		             { "targets": 4, "searchable": false,"orderable": false }
		         ],
		        "columns": [
		        	{
		                "className":      'dt-control',
		                "orderable":      false,
		                "data":           '',
		                "defaultContent": ''
		            },
					{
						"data" : "subSystemIndex",
						"name" : "table.b.subSystemIndex",
						"title" : "SubSystemIndex",
						render: function(data, type) {
							let link = "http://datatables.net";
		                    return '<a href="' + link + '">' + data + '</a>';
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
					}
				],
				"order": [[ 1, "asc" ],[ 2, "asc" ]],
				rowGroup: {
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
		console.log('child data',d)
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
<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
            	<th></th>
                <th>ID</th>
                <th>ConfigGroup</th>
                <th>ConfigKey</th>
                <th>ConfigValue</th>
            </tr>
        </thead>
    </table>
    
    