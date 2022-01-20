<%@page import="com.alepo.product.ase.model.EventType"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@include file="../init.jsp"%>

<% 
    String strutsPath = "/notify/eventtype_action"; 
    actionURL.setParameter("struts_action", strutsPath); 
    actionURL.setParameter("CMD", "deleteNotificationEventType"); 
    actionURL.setParameter("ENTITY", EventType.class.getName()); 
    String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
      
   
    StringBuilder templatePath = new StringBuilder(); 
    templatePath.append(renderResponse.createResourceURL()+"&");
    templatePath.append("iDisplayLength=1&");
    templatePath.append("modelClass="+EventType.class.getName()+"&");    
    templatePath.append("sColumns=eventtypeid%2Ctypename%2Cclassname%2Chtmlcontents%2Cfieldconfig&");    
    templatePath.append("appFilter=eventtypeid:");    
    
            
%>


<script type="text/javascript">
var searchColumns='';
var searchValues='';
var searchConditions='';
	var oTableevent	;
	jQuery(document).ready(function() {	
		
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableevent = jQuery('#alepo-event-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				jQuery("#delete-button").css('display', 'none');
				aoData.push( 
						{ "name": "modelClass", "value": '<%=EventType.class.getName()%>' }
						);
			
				jQuery.getJSON( sSource, aoData, function (json) { 				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'flCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "eventtypeid"  , "aTargets": [0],"bVisible": false},
								{"sName" : "typename"  , "aTargets": [1],
									"fnRender": function ( oObj ) {
										var link ='<a href=\'#\' onclick=\'return editVariable("'+oObj.aData[0]+'")\' >'+oObj.aData[1]+'</a>';
										return link;
									}},
								{"sName" : "classname"  , "aTargets": [2],"bVisible": true,
										"fnRender": function ( oObj ) {
											var link =oObj.aData[2].substring(oObj.aData[2].lastIndexOf(".")+1);
											return splitCamelCase(link);
										}		
								},
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [3],
									"fnRender": function ( oObj ) {
										var checkboxHtml ='<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
                  						return checkboxHtml;
									}
								}
				     		]
		});
	});
	
	function editVariable(id){		
		var path = '<%=templatePath%>'+id;
		jQuery.getJSON( path, null, function (json) {
			jQuery("input[name=<portlet:namespace/>eventtypeid]").val(json.aaData[0][0]);
			jQuery("input[name=<portlet:namespace/>typename]").val(json.aaData[0][1]);
		
			jQuery("[name=<portlet:namespace/>classname]").val(json.aaData[0][2]);			
			if(json.aaData[0][3]==1){
				jQuery("input[name=<portlet:namespace/>htmlcontents]:eq(0)").attr('checked','checked');
			}else{
				jQuery("input[name=<portlet:namespace/>htmlcontents]:eq(1)").attr('checked','checked');
			}
			jQuery("textarea[name=<portlet:namespace/>fieldconfig]").val(json.aaData[0][4]);
			jQuery("input[name=<portlet:namespace/>CMD]").val("updateNotificationEventType");
			jQuery("input[type=submit]").val("Update");
		});
		
		return false;
	}
	function resetTemplateForm(){
		jQuery("input[type=submit]").val("Save");
		jQuery("input[name=<portlet:namespace/>eventtypeid]").val("0");
		jQuery("input[name=<portlet:namespace/>CMD]").val("addNotificationEventType");
		$('#variables-fm').resetForm();	    	
		
	}
	function splitCamelCase(str) {
        return str.split(/(?=[A-Z])/)
                  .reduce(function(p, c, i) {
                    if (c.length === 1) {
                        if (i === 0) {
                            p.push(c);
                        } else {
                            var last = p.pop(), ending = last.slice(-1);
                            if (ending === ending.toLowerCase()) {
                                p.push(last);
                                p.push(c);
                            } else {
                                p.push(last + c);
                            }
                        }
                    } else {
                        p.push(c.charAt(0).toUpperCase() + c.slice(1));
                    }
                    return p;
                  }, [])
                  .join(' ');
}

if (!Array.prototype.reduce)
{
  Array.prototype.reduce = function(fun /*, initial*/)
  {
    var len = this.length;
    if (typeof fun != "function")
      throw new TypeError();

    // no value to return if no initial value and an empty array
    if (len == 0 && arguments.length == 1)
      throw new TypeError();

    var i = 0;
    if (arguments.length >= 2)
    {
      var rv = arguments[1];
    }
    else
    {
      do
      {
        if (i in this)
        {
          rv = this[i++];
          break;
        }

        // if array contains no values, no initial value to return
        if (++i >= len)
          throw new TypeError();
      }
      while (true);
    }

    for (; i < len; i++)
    {
      if (i in this)
        rv = fun.call(null, rv, this[i], i, this);
    }

    return rv;
  };
}
</script>
<form id="alepo-event-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
	method="post">
	<div class="actions">
		<input type="button" style="display: none" class="delete-button" value='<liferay-ui:message key="DELETE" />' onclick="javascript: confirmAndDeleteMultiple('<%=actionURL.toString()%>',oTableevent);">
	</div>
	<br/>	
	<table id="alepo-event-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="RECORDID"/></th>
				<th><liferay-ui:message key="TYPENAME"/></th>
				<th><liferay-ui:message key="CLASS"/></th>				
				<th><%=checkBox1%></th>				
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="2" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
</form>
