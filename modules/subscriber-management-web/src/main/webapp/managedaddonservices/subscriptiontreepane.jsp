<%@page import="com.liferay.portal.kernel.util.ParamUtil"%>
<%@page import="com.alepo.product.ase.service.SubscriptionIdentifierLocalServiceUtil"%>
<%@page import="java.util.Map"%>
<%@page import="com.alepo.product.ase.model.SubscriptionIdentifier"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map.Entry"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@ include file="../init.jsp"%>
<%
	long subscriberIndex = ParamUtil.getLong(request, "subscriberIndex", 0);
	Map<String, List<SubscriptionIdentifier>> identifierMap = SubscriptionIdentifierLocalServiceUtil.getOrderedSubscriptionTypeIdentifierMap(subscriberIndex);
%>
<div id="sidetreecontrol"></div>
	<ul class="filetree" id="tree">
		<li><span class="cmshome"><a href="#" style="margin-left:14px;" onclick="return loadAllServices();return loadLeftTreePane();">Subscriptions</a></span>
		<ul>
		<%
			for(Entry<String, List<SubscriptionIdentifier>> entry:identifierMap.entrySet()){%>
	               <li>
	               <%if(StringUtils.isNotEmpty(entry.getKey())){ %>
	               	<span class="nodetype"><a href="#" onclick="return loadContentsBySubscriptionType('<%=entry.getKey()%>')"><%=entry.getKey() %></a></span>
	               	<%}%>
	               	<ul>
	               		<%
	              			List<SubscriptionIdentifier> subscriptionList =(List<SubscriptionIdentifier>)entry.getValue();
	              			for(SubscriptionIdentifier subscriptionIdentifier:subscriptionList){
	              			if(StringUtils.isNotEmpty(subscriptionIdentifier.getIdentifierValue())){
		              			%>
		               			<li><span class="node"><a href="#"  onclick="return loadContentsByIndex('<%=subscriptionIdentifier.getSubscriptionIdentifierIndex() %>','<%=entry.getKey() %>')"><%= subscriptionIdentifier.getIdentifierKey()+"-"+subscriptionIdentifier.getIdentifierValue() %></a></span>	    
		               			<%}
	              			}
	               		%>
	               	</ul>
	               </li>
	          	<%}
	          %>
			</ul>
		</li>	
	</ul>
	
	<script>
$(function() {
		
		$("#tree").treeview({			
			animated: "fast",
			control:"#sidetreecontrol",
			prerendered: true,
			collapsed: false,
			//unique: true,
			persist: "cookie"
		});
		jQuery("#tree a").click(function(){
			jQuery("#tree a").removeClass("treeselected");
			jQuery(this).addClass("treeselected");
		});
		//
	});
	</script>