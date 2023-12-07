<%@page import="java.util.Map.Entry"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.util.Map"%>
<%
Map<String, String> serviceParameterTemplateMap = ConfUtil.getInstance().getKeyValues( "[ServiceParameterAvailableON]","admin.conf");
Map<String, String> serviceParameterAccessModeMap = ConfUtil.getInstance().getKeyValues( "[ServiceParameterAccessMode]","admin.conf");
Map<String, String> serviceParameterInputControlMap = ConfUtil.getInstance().getKeyValues( "[ServiceParameterInputControl]","admin.conf");
 %>
<script>
 	var serviceParameterTemplateArray = [];
 	var serviceParameterAccessModeArray = [];
 	var serviceParameterInputControlArray = [];
 	
	
	<%for(Entry template: serviceParameterTemplateMap.entrySet()){%>		
		serviceParameterTemplateArray['<%=template.getKey()%>']="<%=template.getValue()%>";
	<%}%>	
	<%for(Entry accessMode: serviceParameterAccessModeMap.entrySet()){%>
		serviceParameterAccessModeArray['<%=accessMode.getKey()%>']="<%=accessMode.getValue()%>";
	<%}%>
	<%for(Entry inputControl: serviceParameterInputControlMap.entrySet()){%>
		serviceParameterInputControlArray['<%=inputControl.getKey()%>']="<%=inputControl.getValue()%>";
	<%}%>
	
</script>
