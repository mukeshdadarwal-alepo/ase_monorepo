<%@ include file="../init.jsp"%>
<%@page import="com.liferay.counter.kernel.service.CounterLocalServiceUtil" %>
<%
	String strutsActionPath = "/ase/troubleticketcategory_action";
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
	    DynamicQuery query = TroubleTicketCategoryLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("ttCategoryName").eq(categoryName));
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
	PortletURL deleteURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	deleteURL.setParameter("ENTITY", TroubleTicketCategory.class.getName());	
	deleteURL.setParameter("CMD", "delete");
	deleteURL.setParameter("deleteCategory", categoryIndex+"");
 	Set<String> userRoleSet = new HashSet<String>();
 	List<String> roles = Arrays.asList(ticket.getTtApplicableFor().split(","));	
 		for(String role :roles){
			userRoleSet.add(role);
		}
%>
<script type="text/javascript" >
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-troubleticketcategory-fm', <%=isNew%>, true);
	$('#ttApplicableFor').multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
</script>

<div class="container-fluid">
	<form id="alepo-troubleticketcategory-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
   		<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="ttCategoryName" />
		<input type="hidden" id="ttCategoryIndex" name="<portlet:namespace/>ttCategoryIndex" value="<%=ticket.getTtCategoryIndex() %>" />
      	<div class="row px-4">
         	<div <%=getDisplay("ticketType")%> class="col-md-6 pb-2" >
            	<div class="row">
               		<label><liferay-ui:message key="TROUBLE_TICKET_CATEGORY_TYPE"/><%=getRequiredFont("ticketType")%></label>
            	</div>
            	<div class="row">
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
            	</div>
         	</div>
         	<div <%=getDisplay("ttCategoryName")%> class="col-md-6 pb-2" >
            	<div class="row">
               		<label><liferay-ui:message key="TROUBLETICKETSCATEGORY_CATEGORYNAME"/><%=getRequiredFont("ttCategoryName")%></label>
            	</div>
            	<div class="row">
               		<input type="text" name="<portlet:namespace/>ttCategoryName" size="30" maxchars="56" class="<%=getRequiredClass("ttCategoryName")%>"  value="<%=ticket.getTtCategoryName()%>" >
            	</div>
         	</div>
         	<div <%=getDisplay("ttCategoryDescription")%> class="col-md-6 pb-2" >
            	<div class="row">
            		<label><liferay-ui:message key="TROUBLETICKETSCATEGORY_DESCRIPTION"/><%=getRequiredFont("ttCategoryDescription")%></label>
            	</div>
            	<div class="row">
               		<input type="text" name="<portlet:namespace/>ttCategoryDescription" size="30" maxchars="56" class="<%=getRequiredClass("ttCategoryDescription")%>"  value="<%=ticket.getTtCategoryDescription()%>" >
            	</div>
         	</div>
         	<div <%=getDisplay("ttApplicableFor")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="ApplicableFor"/><font color="red">*</font></label>
            </div>
            <div class="row">
               <select name="<portlet:namespace/>ttApplicableFor" id="ttApplicableFor" value="<%=ticket.getTtApplicableFor()%>" multiple="multiple" class="required">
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
            </div>
         </div>
      </div>
		<div class="actions alepo-card-footer p-3 mx-2"> 
	         <%if(!isNew){ %>
				<button class="save-button" type="submit"><i class="fas fa-floppy-disk btn-icon"></i><liferay-ui:message key="UPDATE" />
				</button>
			<%}else{ %>
				<button class="save-button" type="submit"><i class="fas fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
				</button>
			<%} %>
			<button class="reset-button" type="reset"><i class="fas fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
			</button>
			<button class="cancel-button" type="button" onclick="Liferay.Popup.close(this);"><i class="fas fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
			</button>
		</div>
   </form>
</div>