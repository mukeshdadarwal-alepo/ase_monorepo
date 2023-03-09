<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.TroubleTicketCategory"%>
<%@page import="com.liferay.counter.service.CounterLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>

<%
	String strutsActionPath = "/ase/troubleticketcategory_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", TroubleTicketCategory.class.getName());	
	long categoryIndex =0;	 
	boolean isNew;
	String categoryName = GetterUtil.getString(request.getParameter("ttCategoryName"));
	TroubleTicketCategory ticket=null;
                Map<Integer,String> applicableForRoleMap = new HashMap<Integer,String>();
            	List<String> allowedRoles = Arrays.asList(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "misc", "TroubleTicketCategoryApplicableFor").split(","));
            	for(int i =0;i<allowedRoles.size();i++){
            		applicableForRoleMap.put(i,allowedRoles.get(i));
            	}
	
	if(!categoryName.equals("")){
	    DynamicQuery query = DynamicQueryFactoryUtil.forClass(TroubleTicketCategory.class).add(PropertyFactoryUtil.forName("ttCategoryName").eq(categoryName));
	    List<Object> ttObj = TroubleTicketCategoryLocalServiceUtil.dynamicQuery(query);
	    for(Object ticketObj : ttObj){
	        ticket = (TroubleTicketCategory)ticketObj;
	        categoryIndex = ticket.getTtCategoryIndex();
	    }
	    isNew = false;
	    actionURL.setParameter("CMD", "edit");
	}else{
	    long recId = CounterLocalServiceUtil.increment(TroubleTicketCategory.class.getName());
	    ticket = TroubleTicketCategoryLocalServiceUtil.createTroubleTicketCategory(recId);
	    actionURL.setParameter("generatePrimaryKey", "true");	
	    actionURL.setParameter("CMD", "process");
	    isNew = true;
	}

	PortletURL deleteURL = renderResponse.createActionURL();
	deleteURL.setParameter("struts_action", strutsActionPath);
	deleteURL.setParameter("ENTITY", TroubleTicketCategory.class.getName());	
	deleteURL.setParameter("CMD", "delete");
	deleteURL.setParameter("deleteCategory", categoryIndex+"");
	
 Set<String> userRoleSet = new HashSet<String>();

 
 List<String> roles = Arrays.asList(ticket.getTtApplicableFor().split(","));	
 		for(String role :roles){
			userRoleSet.add(role);
		}
%>


<script>
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-troubleticketcategory-fm', <%=isNew%>, true);
   $('#ttApplicableFor').multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
</script>
<fieldset>
<form id="alepo-troubleticketcategory-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="ttCategoryName" />
	<input type="hidden" id="ttCategoryIndex" name="<portlet:namespace/>ttCategoryIndex" value="<%=ticket.getTtCategoryIndex() %>" />
		<table class="taglib-search-iterator" width="90%">
		    <tr <%=getDisplay("ticketType")%>>
				<td><span class="title"><label><liferay-ui:message key="TROUBLE_TICKET_CATEGORY_TYPE"/><%=getRequiredFont("ticketType")%></label></span></td>
				<td>
				   <select name="<portlet:namespace/>ttType" <%=getDisabled("ticketType")%> class="<%=getRequiredClass("ticketType")%>">
				   		<%
					     Map<String, String> severityMap = ConfUtil.getInstance().getKeyValues("[TTType]", "Message.properties");
						 Set<Map.Entry<String, String>> severityValues = severityMap.entrySet();
						 Iterator<Map.Entry<String, String>> severityIterator = severityValues.iterator();
					     while (severityIterator.hasNext())
					      {
							        Map.Entry<String, String> severityEntry = severityIterator.next();
							%>
							  <option value="<%=severityEntry.getKey()%>" <%=(ticket.getTtType().equals(severityEntry.getKey()))? "selected='selected'" :""%> ><%=severityEntry.getValue()%></option>
							<%
							    }
							%>
				  </select>
				</td>
			</tr>
			<tr <%=getDisplay("ttCategoryName")%>>
				<td><span class="title"><label><liferay-ui:message key="TROUBLETICKETSCATEGORY_CATEGORYNAME"/><%=getRequiredFont("ttCategoryName")%></label></span></td>
				<td><input type="text" name="<portlet:namespace/>ttCategoryName" size="30" maxchars="56" class="<%=getRequiredClass("ttCategoryName")%>"  value="<%=ticket.getTtCategoryName()%>" ></td>
			</tr>
			<tr <%=getDisplay("ttCategoryDescription")%>>
				<td><span class="title"><label><liferay-ui:message key="TROUBLETICKETSCATEGORY_DESCRIPTION"/><%=getRequiredFont("ttCategoryDescription")%></label></span></td>
				<td><input type="text" name="<portlet:namespace/>ttCategoryDescription" size="30" maxchars="56" class="<%=getRequiredClass("ttCategoryDescription")%>"  value="<%=ticket.getTtCategoryDescription()%>" ></td>
			</tr>
			
      
      
      
      <tr <%=getDisplay("ttApplicableFor")%>>
      
					<td><label><liferay-ui:message key="ApplicableFor"/><%=getRequiredFont("ttApplicableFor")%><font color="red">*</font></label></td>
					<td>
						<select name="<portlet:namespace/>ttApplicableFor" id="ttApplicableFor" value="<%=ticket.getTtApplicableFor()%>" multiple="multiple" class=required>
									
						 <%for(Integer role : applicableForRoleMap.keySet()){	
                                 String selected = "";
	                                 	if(userRoleSet.contains(applicableForRoleMap.get(role)))
	                                 	{
	                                 		selected = "selected = selected";
	                                 	} 
						 %>
                                       
							        <option style="text-align: left;" value="<%=applicableForRoleMap.get(role)%>" <%=selected %>><%=applicableForRoleMap.get(role)%></option>
						 <%}%>
							  
							
						</select>
					</td>
				</tr>
        
        
        
        
			                  
		</table>
		</br>
		</br>
		<div class="actions">
			<%if(!isNew){ %>
				<input class="save-button" type="submit" value="<liferay-ui:message key="UPDATE" />">
			<%}else{ %>
				<input class="save-button" type="submit"  value="<liferay-ui:message key='SAVE'/>" />
			<%} %>
			
			<input class="reset-button" type="reset" value="<liferay-ui:message key='RESET'/>">	
			<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL'/>" onclick="Liferay.Popup.close(this);"/>
		</div>
</form>
</fieldset>
<script type="text/javascript" >
	function doTheseBeforeSubmit(){
		$("#alepo-troubleticketcategory-fm").submit();
	}
</script>