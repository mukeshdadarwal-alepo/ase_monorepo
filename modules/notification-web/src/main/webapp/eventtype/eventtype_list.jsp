<%@include file="../init.jsp"%>

<% 
     
   
    StringBuilder templatePath = new StringBuilder(); 
    templatePath.append(renderResponse.createResourceURL()+"&");
    templatePath.append("iDisplayLength=1&");
    templatePath.append("modelClass="+EventType.class.getName()+"&");    
    templatePath.append("sColumns=eventtypeid%2Ctypename%2Cclassname%2Chtmlcontents%2Cfieldconfig&");    
    templatePath.append("appFilter=eventtypeid:");    
    
            
%>
<script type="text/javascript">
function editVariable(id){		
		var path = '<%=templatePath%>'+id;
		jQuery.getJSON( path, null, function (json) {
			jQuery("input[name=<portlet:namespace/>eventtypeid]").val(json.aaData[0][0]);
			jQuery("input[name=<portlet:namespace/>typename]").val(json.aaData[0][1]);
			//jQuery("[name=<portlet:namespace/>classname]").val(json.aaData[0][2]);
			jQuery("[name=_eventType_WAR_notification_classname]").val(""+json.aaData[0][2]);
			if(json.aaData[0][3]==1){
				jQuery("input[name=<portlet:namespace/>htmlcontents]:eq(0)").prop('checked','checked');
			}else{
				jQuery("input[name=<portlet:namespace/>htmlcontents]:eq(1)").prop('checked','checked');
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
	

<alepo-datatable:datatable tableIdentifier="oTableEventType"	
	datatableColumns="
  checkbox,
  table.eventtype.EVENTTYPEID,
	table.eventtype.TYPENAME,
	table.eventtype.CLASSNAME"
	searchColumns="
		table.eventtype.EVENTTYPEID,
	table.eventtype.TYPENAME"
	queryId="EventType.list"
	languageKeyPrefix="EVENTTYPE"
	sortedColumnIndex="2"
	aaSorting="[[ 2, 'asc']]"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	deleteCMD="deleteNotificationEventType"
	deleteVisible="true"
  deleteKeyColumnIndex="1"
	addVisible="false"
	sortedColumnIndex="1,2,3"
	aaSorting="[[ 2, 'asc' ]]"
	entityClass="<%=EventType.class.getName()%>"
	hidddenColumnsIndex="1">
	
	<fnrender columnIndex="2">
		var link ='<a href=\'#\' onclick=\'return editVariable("'+row['EVENTTYPEID']+'")\' ><i class="fa-solid fa-pen pr-1"></i>'+row['TYPENAME']+'</a>';
		return link;
	</fnrender>
	<fnrender columnIndex="3">
		var link =row['CLASSNAME'].substring(row['CLASSNAME'].lastIndexOf(".")+1);
		return splitCamelCase(link);
	</fnrender>
</alepo-datatable:datatable>
