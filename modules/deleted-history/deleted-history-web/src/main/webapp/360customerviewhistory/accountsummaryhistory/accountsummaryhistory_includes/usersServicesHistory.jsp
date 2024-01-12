
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="java.util.Arrays"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.util.Set"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.alepo.product.customclass.Operations"%>
<%@page import="java.util.HashSet"%>
<%@page import="java.util.Map"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@ page language="Java"%>

<html>


<%
	final Log logger = LogFactoryUtil.getLog("com.alepo.delegate.processor.service.usersservices.jsp");
	String otherServices = "";
	String strutsPath = "/ase/managedaddonservices_action";	                    
	
	logger.info("-----------------------------------------------------------------------------------------------------usersservices.jsp--------------------------------------------");
	Map<String, Object> responseMap = new HashMap<String, Object>();
	Set<String> serviceSet = new HashSet<String>();
	Map<String, String>[] rowMap = null;
	
	//DelegateContext context = new DelegateContext();
	//context.setOperationCode(Operations.GET_DELETED_USERS_SERVICES);
	//context.setValue("userId", userId);
	///DelegateResponse delegateResponse = DelegateHandler.getInstance()
	//		.process(context);
	//if (delegateResponse.getStatusCode() == 0) {
	//	if (delegateResponse.getKeyparamMap().size() != 0) {
	//		responseMap = delegateResponse.getKeyparamMap();
		//	if (responseMap.containsKey("rowMap")) {
		//		rowMap = (Map<String, String>[]) responseMap
			//			.get("rowMap");
		//		logger.debug("rowmap size---"+rowMap.length);
		//	}
	//	}
//	}
%>
<script type="text/javascript">

	
	
</script>

<%
for (int index = 0; index < rowMap.length; index++) 
{
	Map<String, String> objMap = rowMap[index];
	if (!serviceSet.contains(objMap.get("serviceName"))) 
	{
		int serviceType = Integer.parseInt(objMap.get("serviceType"));
		String serviceName = objMap.get("serviceName");
		String serviceIndex = objMap.get("serviceIndex");
		String serviceoptName = objMap.get("serviceOptionName");
		serviceSet.add(serviceName);
		//only show parameters if the service type is equla to BASE SERVICE(1) AND SPECIAL SERVICE(2)
		if(serviceType == 1 || serviceType == 2)
		{ 		
%>
<table width='100%' class='taglib-search-iterator' > 
	<tr class='header' >
		<td width="31%" style="white-space: normal; padding: 0px;"><label> 
			<%	if(serviceType == 1){
			    	if(serviceName != null) {
			%>
						<%=serviceName%>
			<% 		} else { %>
						Primary Service 
			<%		}
				}
				if(serviceType == 2){
				    if(serviceName != null) { 
			%>
						<%=serviceName%>
			<%		} else { %>
						Service Device(s) 
			<%		}
				}
			%> 
			</label>
		</td>
		<td width="39%" style="white-space: normal;"><label style="white-space: normal;"> <%=serviceoptName %>	</label>  </td>
	 	<td width="30%" style="white-space: normal;">
	 	</td>
	 
	</tr>
	<tr>
		<td colspan="3">
	
			<table width='100%' > 
						<%
						for (int paramIndex = 0; paramIndex < rowMap.length; paramIndex++) 
						{
							Map<String, String> paramMap = rowMap[paramIndex];
							if (paramMap.containsValue(serviceName)) 
							{
								String serviceOptionIndex = paramMap
										.get("serviceOptionIndex");
									String serviceParameters = paramMap.get("serviceParameters");
									String[] parameters = serviceParameters.split("@@");
									int counterIndex=0;
									for (int pIndex = 0; pIndex < parameters.length; pIndex++) 
									{
										String[] keyValueParam = parameters[pIndex].split(";");
										Map<String, String> keyValueMap = new HashMap<String, String>();
										for (int keyParamIndex = 0; keyParamIndex < keyValueParam.length; keyParamIndex++) 
										{
											String[] keyValue = keyValueParam[keyParamIndex].split("=");
											if (keyValue.length == 2)
												keyValueMap.put(keyValue[0],keyValue[1]);
											else
												keyValueMap.put(keyValue[0], "");
										}
						%>
									<tr>
											<%
												int sti = Integer.parseInt(keyValueMap.get("serviceTransactionIndex"));
												String serviceTransactionColumnName = "";
												if(keyValueMap.get("serviceTransactionColumn")!= null && !keyValueMap.get("serviceTransactionColumn").equals("null")){
													serviceTransactionColumnName = keyValueMap.get("serviceTransactionColumn");
												}
												String parameterName = keyValueMap.get("parameterName");
												String valueInputControl = keyValueMap.get("valueInputControl");
												String serviceParamIndex = keyValueMap.get("serviceParameterIndex");
												if(valueInputControl.equals("0") || valueInputControl.equals("2")){
													Map<String, String> objMap2 = ConfUtil.getInstance().getKeyValues("["+parameterName+"]", "admin.conf");
													Set<String> objValues = objMap2.keySet();
													logger.info("objMap2===="+ objMap2);
													//logger.info("serviceTransactionColumnName===="+ serviceTransactionColumnName);
													String convertedStValue = "";
												    Iterator<String> objIterator = objValues.iterator();
												    while (objIterator.hasNext())
												    {
														String objEntry = objIterator.next();					
														List<String> optionIds11=null;
															if(serviceTransactionColumnName!=null){ 
																optionIds11 = Arrays.asList(serviceTransactionColumnName.split(","));    
															}	
														logger.info("optionIds11===="+ optionIds11);
									                    if(optionIds11 != null && optionIds11.contains(objEntry)){
									                    	if(StringUtils.isEmpty(convertedStValue)){
																logger.info("adding value in string ======"+objEntry);
									                    		convertedStValue = objMap2.get(objEntry);
									                    	}else{
																logger.info("adding value in string ======"+objMap2.get(objEntry));
									                    		convertedStValue = convertedStValue + "," + objMap2.get(objEntry);
									                    	}
									                    }						
													%>
														<%}%>	
													<%serviceTransactionColumnName = convertedStValue;
													 }%>												
											<td width="5%"> </td> 
											<td width="26%" style="white-space: normal;">  <%=keyValueMap.get("parameterName")%>  </td>
											<%if(valueInputControl.equals("4")){ %>
												<td width="39%" style="white-space: normal;"><label>  ******  </label>  </td> 
											<%}else{ %>
												<td width="39%" style="white-space: normal;"> <%=serviceTransactionColumnName%>  </td> 
											<%} %>
											<td width="32%" style="white-space: normal;"> 
											<%try{												
												  String testString =keyValueMap.get("actionLink");
												  String operation1="",operation2="",actionLink1="",actionLink2="";
												  if(!StringUtils.isEmpty(testString)){
													  String[] text = testString.split("/");
													  if(text.length > 1){			
														  String actionString1 [] = text[0].split(":");
														  String actionString2 [] = text[1].split(":");
														  if(actionString1.length > 1){
															actionLink1 = actionString1[0];
															operation1 =actionString1[1];
														  }
														  if(actionString2.length > 1){
															actionLink2 = "/ " + actionString2[0];
															operation2 = actionString2[1];
														  }
													  }else{
													  	String actionString1 [] = text[0].split(":");
														if(actionString1.length > 1){
															actionLink1 = actionString1[0];
															operation1 =actionString1[1];
														}
													  }		
												  }										  
												 %>												 
											<%} catch(Throwable th) {  logger.info(th); }%>
											</td>							
										</tr>
										
										<%
									}
							%>

				<%
							}
						}
				%>
			</table>
		</td>
	</tr>
	</table>
	<%	}else{ 
			if(StringUtils.isEmpty(otherServices)){
				otherServices = serviceName;
			}else{
				otherServices = otherServices + "," + serviceName;
			}
			}%>
<%
	}
}		
%>
<table width='100%' class='taglib-search-iterator' >
		<tr>
			<td width="30%" style="padding: 0px;"> <label>Other Services</label></td>
			<td width="70%" colspan="2"> <%=otherServices %></td>
		</tr>
</table>
</html>
