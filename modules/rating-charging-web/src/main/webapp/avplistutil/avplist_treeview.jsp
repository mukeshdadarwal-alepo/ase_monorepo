<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.*"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>


<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.utils.AVPUtil"%>
<%@page import="com.alepo.ase.utils.AseInfoLogger"%>

<%@include file="tree_init.jsp"%>

<%
	String vendorName = GetterUtil.getString(request.getParameter("vendorName"));
	String FormId = GetterUtil.getString(request.getParameter("FormId"));

	List <String> attributeTreeMap = AVPUtil.getInstance().treeMap(vendorName, Integer.parseInt(FormId));
%>

<div style="border: #ddd 1px solid; height: 300px; width: 100%;overflow:auto;">
	<ul id="treeMap" class="avptreemap treeview-red">
		<%this.generateTreeNode(attributeTreeMap, out);%>
	</ul>
</div>

<div id="sidetreecontrol">
	<br/>
	<a href="#">Collapse All</a> | <a href="#">Expand All</a>
</div>

<%!
	Log logger = AseInfoLogger.getLogger();

    public  void generateTreeNode(Object obj, JspWriter out) throws Exception{
		if(obj instanceof List)
		{
			List listObj = (List)obj;
			for(Object innerObj : listObj )
			{
				out.println("<ul>");		
				this.generateTreeNode(innerObj,out);
				out.println("</ul>");
			}
		}
		else if(obj instanceof Map)
		{
			Map mapObj = (Map)obj;
			Iterator iterator = mapObj.keySet().iterator();
			String inputControlKey ="";
			while(iterator.hasNext())
			{
				MessageAttributes attr = (MessageAttributes)iterator.next();				 
				out.println("<li><a class='attributenode' attrType='"+attr.getAttributeType()+"'>");
				out.print(attr.getAttributeName());
				//logger.debug("AttributeName....."+attr.getAttributeName());
				JSONObject object = null;
				//logger.debug("ValueInputControl....."+attr.getValueInputControl());
				if(attr.getValueInputControl() == 0)
				{
					object = JSONFactoryUtil.createJSONObject();
					inputControlKey = attr.getAttributeName();
					
					//logger.debug("AttributeName....."+attr.getAttributeName()+".....ValueInputControl....."+attr.getValueInputControl());
					
					if(inputControlKey.trim().equalsIgnoreCase("Event-Trigger"))
					{
						inputControlKey = "PCRFREQUESTEVENTTRIGGERCODES";
						Map<String,String> dropdownValue = ConfUtil.getInstance().getKeyValues("["+inputControlKey+"]","admin.conf");
						//logger.debug("Attribute Drop Down Value....."+dropdownValue);
						for(Object key : dropdownValue.keySet().toArray())
						{
							object.put(dropdownValue.get(key),key.toString());
						}
					}
					else
					{
						Map<String,String> dropdownValue=ConfUtil.getInstance().getKeyValues("["+inputControlKey+"]","admin.conf");
						for(Object key : dropdownValue.keySet().toArray())
						{
							object.put(key.toString(),dropdownValue.get(key));
						}
					}
				}
				out.println("</a><input type='hidden' id='"+attr.getAttributeName()+"' value='"+object+"' />");			
				this.generateTreeNode(mapObj.get(attr),out);
				out.println("</li>");			
				out.flush();	
			}
		}
    }
 %> 
<script type="text/javascript">
	$(function() {
		
		$(".attributenode").click(function(){
			$(".attributenode").each(function(){
				$(this).removeClass("nodeselected");
				//remove append here					
				if($(this).next().hasClass("duplicatepane")){
					$(this).next().remove();
				}
			});
			
			var parent = $(this);				
			if(parent != null){
				while(!parent.hasClass("avptreemap")){					
					//$(parent).children(".attributenode").after("<span class='duplicatepane'>(<a class='duplicatenode' append='0'>Append</a>)</span>");
					parent = parent.parent();
				}
			}
			
			$(".duplicatenode").click(function(){
				var currentNode = $(this);
				$(".duplicatenode").each(function(){
					if(!$(this).equals(currentNode)){
						$(this).attr("append","0");
						$(this).removeClass("appendclass");
					}
				});
				if($(this).attr("append")=="1"){
					$(this).attr("append","0");
					$(this).removeClass("appendclass");
				}else{
					$(this).attr("append","1");
					$(this).addClass("appendclass");
				}				
			});
			$(this).addClass("nodeselected");
			var entity = $('#'+$.trim($(this).html())).val();
			var jsonObject = jQuery.parseJSON(entity);
			var inputControl = "";
			if(jsonObject != null) {
				inputControl = "<select name='type1' id='requestListSelectValue'>"
				$.each(jsonObject, function(key,value){
				  		inputControl += "<option value="+key+">"+value+"</option>";
				});
				inputControl += "</select>";
				$('#requestListSelect').hide();
			}
			else
			{
				inputControl="<input type='text' id='requestListSelectValue' name='type1'>";
				$('#requestListSelect').show();
			}
			$('#content').html(inputControl);
		});
		
		$("#treeMap").treeview({
			persist: "location",
			collapsed: false,
			unique: true,
			control: "#sidetreecontrol"
		});
	});	
</script>

<style>
	.duplicatenode{
		color:#000;
	}
	.appendclass{
		background:#FD0;
		color:#FFF;
	}
	.nodeselected{
		background:#FF0;
		color:#000;
	}
</style>