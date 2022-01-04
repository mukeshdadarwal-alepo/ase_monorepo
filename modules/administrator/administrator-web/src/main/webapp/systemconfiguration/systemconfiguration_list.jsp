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
	        "pageLength": 5,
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
		         "dom": 'lrtip',
		         "columnDefs": [
		             { "targets": 0, "visible": false },
		             { "targets": 3, "searchable": false,"orderable": false }
		         ],
		        "columns": [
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
				"order": [[ 0, "asc" ],[ 1, "asc" ]],
				rowGroup: {
					startRender: function ( rows, group ) {
		                return group +' ('+rows.count()+')' + '<a href="javascript:;;" style="float:right;" onclick="return updateGroup('+"'"+group+"'"+')"><liferay-ui:message key="UPDATE" /></a>' ;
		            },
		            dataSrc: "configGroup"
		        }
			});
	});
	function updateGroup(group ){
		console.log(" group :",group );
	}
</script>
<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
                <th>ID</th>
                <th>ConfigGroup</th>
                <th>ConfigKey</th>
                <th>ConfigValue</th>
            </tr>
        </thead>
    </table>