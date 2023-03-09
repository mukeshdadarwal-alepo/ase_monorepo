<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.TroubleTicketSubcategory"%>
<%@page import="com.alepo.product.ase.model.TroubleTicketCategory"%>

<%@page import="com.liferay.portal.model.UserGroup"%>
<%@page import="com.liferay.portal.service.UserGroupLocalServiceUtil"%>
<%@ include file="../init.jsp"%>

	<%! 
		String strutsActionPath = "/ase/troubleticketsubcategory_action";
		Map<String,String> subcategoryDeptMap = new HashMap<String,String>();
		Map<String,String> availableForSavedMap = new HashMap<String,String>();
	%>
<style type="text/css">
	input[type="text"] {
		width: 145px;
	}	
	
	select {
	 width: 155px;
	}
	.multiSelectOptions LABEL {
    text-align: left;	
</style>
<%
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", TroubleTicketSubcategory.class.getName());	
	actionURL.setParameter("uniqueCheckColumns", "");
	actionURL.setParameter("primaryCheckColumns", "");
	actionURL.setParameter("CMD", "updateSubcategory");
	
	long recId = GetterUtil.getLong(request.getParameter("recId"));
	TroubleTicketSubcategory subcategoryObj = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(recId);	 
    
	
	DynamicQuery updateDependent = DynamicQueryFactoryUtil.forClass(TTSubcategoryDept.class).add(
            PropertyFactoryUtil.forName("ttSubcategoryIndex").eq(subcategoryObj.getTtSubcategoryIndex()));
    List<Object> ttSubcategoryDeptList = TTSubcategoryDeptLocalServiceUtil.dynamicQuery(updateDependent);
    subcategoryDeptMap.clear();
    if (!ttSubcategoryDeptList.isEmpty())
    {
        for (Object object : ttSubcategoryDeptList)
        {
        	TTSubcategoryDept subcategoryDeptObj = (TTSubcategoryDept) object;
            subcategoryDeptMap.put(GetterUtil.getString(subcategoryDeptObj.getTtUserGroupIndex()+"",""),"selectedIndex");
        }
    }
		availableForSavedMap.clear();
		String[]  saveAvailableFor = subcategoryObj.getAvailableFor().split(",");
    for(String key: saveAvailableFor)
    {
    	availableForSavedMap.put(key,"");
    }

	
	Map<Integer,String> applicableForRoleMap = new HashMap<Integer,String>();
   
    List<String> allowedRoles = Arrays.asList(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "misc", "TroubleTicketCategoryApplicableFor").split(","));
    
    for(int i =0;i<allowedRoles.size();i++){
    	applicableForRoleMap.put(i,allowedRoles.get(i));
	
    }
     List<String> selectedUserRoles = Arrays.asList(subcategoryObj.getTtApplicableFor().split(","));
     Set<String> userRoleSet = new HashSet<String>();
		  for(String userRole:selectedUserRoles){
        userRoleSet.add(userRole);
      }
	
	List<TroubleTicketCategory> queryCategoryList= TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategories(0,TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategoriesCount());
	
	com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("userGroupId");
	DynamicQuery query = DynamicQueryFactoryUtil.forClass(UserGroup.class).addOrder(defaultOrder);
	List<Object> groupList = UserGroupLocalServiceUtil.dynamicQuery(query);
	
%>


<script>
    var additionalDetails = []
    
	jQuery(document).ready(function() {
		additionalDetails = '<%=subcategoryObj.getAdditionalDetails()%>';
		if(additionalDetails!=''){
			additionalDetails = JSON.parse(additionalDetails);
		}
		$.validator.messages.noRepeatValue="<br />Label has to be unique";
		makeAjaxSubmit('alepo-troubletickettype-fm', true, true);
		$('#ttUserGroupIndex').multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		$('#availableFor').multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		console.log(additionalDetails)
		for(var i=0;i<additionalDetails.length;i++){
			var obj = additionalDetails[i];
			if(i===0){
				$('#label').val(obj.label);
				$('#Type').val(obj.type);
				$('#isMandatory').attr('checked', (obj.isMandatory==true)?'checked':'');
			}else{
				
				insRow();
				$('#label'+i).val(obj.label);
				$('#Type'+i).val(obj.type);
				$('#isMandatory'+i).attr('checked',(obj.isMandatory==true)?'checked':'');
			}
		}		
        
        fetchApplicableFor(document.getElementById("CategoryIndexId").value);
         $('#ttApplicableFor1').multiSelect({ oneOrMoreSelected: '*',showTooltip:true });	
	});
    
    function showContent() {
 		var additionalDetailTable = document.getElementById('additionalDetails');  
 		var rCount = additionalDetailTable.rows.length;
        var additionalDetails = [] 
       for(var i=1;i<rCount;i++){
            var jsonObj = {};
            var label = additionalDetailTable.rows[i].cells[0].getElementsByTagName('input')[0].value
            if(label && label!=''){
            	jsonObj.label= label.trim();
            	jsonObj.type= additionalDetailTable.rows[i].cells[1].getElementsByTagName('select')[0].value;
            	jsonObj.isMandatory= additionalDetailTable.rows[i].cells[2].getElementsByTagName('input')[0].checked;
            	additionalDetails.push(jsonObj);
            }
          }
        if(additionalDetails.length>0){
        	$('[name="<portlet:namespace/>additionalDetails"]').val(JSON.stringify(additionalDetails));
        }
            
  }


   function deleteRow(row) {
	 var i = row.parentNode.parentNode.rowIndex;
	 document.getElementById('additionalDetails').deleteRow(i);
  }
function insRow() {
	 var tables = document.getElementById('additionalDetails');
	 var new_row = tables.rows[1].cloneNode(true);
	 var len = tables.rows.length;
	 len=len-1;
 	 var inp1 = new_row.cells[0].getElementsByTagName('input')[0];
	 inp1.id += len;
	 inp1.value = '';
	 var inp2 = new_row.cells[1].getElementsByTagName('select')[0];
	 inp2.id += len;
	 inp2.value = 'text';
 	 var inp3 = new_row.cells[2].getElementsByTagName('input')[0];
	 inp3.id += len;
	 inp3.checked =false;  
	 tables.appendChild(new_row);
}




function fetchApplicableFor(categoryIndex){

        var url = window.location.href;
        url = url.split('/')[0] + "//" + url.split('/')[1] + url.split('/')[2] +"/rest-services/generic/getApplicableForInTicketCategory";
				$.ajax({
				type: "POST",
				url: url,
				dataType: 'json',
				data: {'CATEGORYINDEX':categoryIndex},
				beforeSend: function (xhr) {
				xhr.setRequestHeader ("Authorization", "Basic " + btoa("external:password"));
				},
				success: function(data)
				{
				var value = data.response[0].APPLICABLEFOR;
        console.log("value:",value.toLowerCase());
				if(value.toLowerCase() == 'affiliate,customer' || value.toLowerCase() == 'customer,affiliate' ){
					
		$('#ttApplicableFor').show();
		
          $(".ApplicableForClass").attr('required',true);
          
				}else if(value.toLowerCase() == 'affiliate' || value.toLowerCase() == 'customer'){
          
         console.log(value);
        
         $('#ttApplicableFor').hide();
         $(".ApplicableForClass").val(value);
        
				}
				},
				error: function(data)
				{
					console.log('error:',data);
				}
			});	
		}

</script>

<fieldset>
	<form id="alepo-troubletickettype-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="ttSubcategoryName" />
		<input type="hidden" id="ttSubcategoryIndex" name="<portlet:namespace/>ttSubcategoryIndex" value="<%=subcategoryObj.getTtSubcategoryIndex() %>" />
			<table class="taglib-search-iterator" width="90%">
				<tr <%=getDisplay("ttSubcategoryName")%>>
					<td><span class="title"><label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_NAME"/><%=getRequiredFont("ttSubcategoryName")%></label></span></td>
					<td><input type="text" name="<portlet:namespace/>ttSubcategoryName" size="30" maxchars="56" class="<%=getRequiredClass("ttSubcategoryName")%>"  value="<%=subcategoryObj.getTtSubcategoryName()%>" ></td>
				</tr>
				<tr <%=getDisplay("ttSubcategoryDescription")%>>
					<td><span class="title"><label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_DESCRIPTION"/><%=getRequiredFont("ttSubcategoryDescription")%></label></span></td>
					<td>
					<textarea  name="<portlet:namespace/>ttSubcategoryDescription" maxchars="256" class="<%=getRequiredClass("ttSubcategoryDescription")%>"  style="height:30px"><%=subcategoryObj.getTtSubcategoryDescription()%></textarea>
				   </td>
				</tr>
				<tr <%=getDisplay("ttCategoryIndex")%>>
					<td><span class="title"><label><liferay-ui:message key="CATEGORY"/><%=getRequiredFont("ttCategoryIndex")%></label></span></td>
					<td>
						<select id="CategoryIndexId" name="<portlet:namespace/>ttCategoryIndex" class="<%=getRequiredClass("ttCategoryIndex")%>" onchange="fetchApplicableFor(this.value)" >
							<%
								for(TroubleTicketCategory queryCategory : queryCategoryList){
							%>
								<option value="<%=queryCategory.getTtCategoryIndex()%>"  <%=(queryCategory.getTtCategoryIndex()==subcategoryObj.getTtCategoryIndex())?"selected":"" %>><%=queryCategory.getTtCategoryName() %></option>
							<% } %>
						</select>
					</td>
				</tr>
				<tr <%=getDisplay("ttSubcategoryPriority")%>>
					<td><span class="title"><label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_PRIORITY"/><%=getRequiredFont("ttSubcategoryPriority")%></label></span></td>
					<td >
						<select id="subcategoryPriority" name="<portlet:namespace/>ttSubcategoryPriority" class="<%=getRequiredClass("ttSubcategoryPriority")%>" <%=getDisabled("ttSubcategoryPriority")%>>
							<%
							    Map<String, String> priorityMap = ConfUtil.getInstance().getKeyValues("[TTpriority]", "Message.properties");
							    Set<Map.Entry<String, String>> priorityValues = priorityMap.entrySet();
							    Iterator<Map.Entry<String, String>> priorityIterator = priorityValues.iterator();
							    while (priorityIterator.hasNext())
							    {
							        Map.Entry<String, String> priorityEntry = priorityIterator.next();
							%>
							<option value="<%=priorityEntry.getKey()%>"
								<%=priorityEntry.getKey().equalsIgnoreCase(subcategoryObj.getTtSubcategoryPriority()) ? "selected" : ""%>>
							<%=priorityEntry.getValue()%></option>
							<%
							    }
							%>
						</select>
					</td>
					
				</tr >
				<tr <%=getDisplay("ttSubcategorySeverity")%>>
					<td><span class="title"><label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_SEVERITY"/><%=getRequiredFont("subcategorySeverity")%></label></span></td>
					<td>
						<select id="ttSubcategorySeverity" name="<portlet:namespace/>ttSubcategorySeverity"
							class="<%=getRequiredClass("ttSubcategorySeverity")%>"
							<%=getDisabled("ttSubcategorySeverity")%>>
							<%
							    Map<String, String> severityMap = ConfUtil.getInstance().getKeyValues("[TTSeverity]", "Message.properties");
							    Set<Map.Entry<String, String>> severityValues = severityMap.entrySet();
							    Iterator<Map.Entry<String, String>> severityIterator = severityValues.iterator();
							    while (severityIterator.hasNext())
							    {
							        Map.Entry<String, String> severityEntry = severityIterator.next();
							%>
							<option value="<%=severityEntry.getKey()%>" 
								<%=subcategoryObj.getTtSubcategorySeverity().equalsIgnoreCase(severityEntry.getKey()) ? "selected" : ""%>>
								<%=severityEntry.getValue()%>
							</option>
							<%
							    }
							%>
						</select>
					</td>
							
				</tr>
				<tr <%=getDisplay("ttUserGroupIndices")%>>
					<td><span class="ttUserGroupIndex"><label><liferay-ui:message key="DEPARTMENT"/><%=getRequiredFont("ttUserGroupIndex")%></label></span></td>
					<td>
						<select name="<portlet:namespace/>ttUserGroupIndex" id="ttUserGroupIndex" multiple="multiple" size="5" class="<%=getRequiredClass("ttUserGroupIndex")%>" <%=getDisabled("ttUserGroupIndex")%>>
							<% if(!groupList.isEmpty()){
							    for(int i=0;i<groupList.size();i++){
							        UserGroup group = (UserGroup)groupList.get(i);
							        %>
							        <option value="<%=group.getUserGroupId()%>" <%if(subcategoryDeptMap.get(group.getUserGroupId()+"")!=null){%> selected="selected" <%} %>><%=group.getName()%></option>
							        <%
							    }
							}
							%>
							
						</select>
					</td>
				</tr>
				<tr>
					<td>
						<span class="title">							
						</span>
					</td>
					<td>
						<alepo-core:check  id="assignToAffiliate" dependson="assignToAffiliate"  checked="<%=subcategoryObj.getAssignToAffiliate() == true?\"true\":\"false\"%>" name="assignToAffiliate" />																
						<span style="vertical-align: top;">&nbsp;<liferay-ui:message key="ASSIGN_TO_AFFILIATE"/></span>
												
					</td>
				</tr>
				
				
				<tr id="ttApplicableFor"  <%=getDisplay("ttApplicableFor")%>>
      
					<td><label><liferay-ui:message key="ApplicableFor"/><%=getRequiredFont("TTAPPLICABLEFOR")%><font color="red">*</font></label></td>
					<td>
						<select name="<portlet:namespace/>ttApplicableFor" id="ttApplicableFor1" multiple="multiple" class="ApplicableForClass">
									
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
				
				
				
				<tr <%=getDisplay("estimatedHoursToClose")%>>
					<td>
						<span class="title">
							<label><liferay-ui:message key="ESTIMATE_HOURS_TOCLOSE"/><%=getRequiredFont("estimatedHoursToClose")%>&nbsp;(Hours)</label>
						</span>
					</td>
					<td>
						<input type="text" name="<portlet:namespace/>estimatedHoursToClose" size="20" maxchars="6" class="<%=getRequiredClass("estimatedHoursToClose")%> digits" value="<%=subcategoryObj.getEstimatedHoursToClose()%>">
					</td>
				</tr>
				
				<tr <%=getDisplay("availableFor")%> style="display:none">
					<td><span class="availableFor"><label><liferay-ui:message key="AVAILABLE_FOR"/><font color="red">*</font></label></span></td>
					<td>
						<select name="<portlet:namespace/>availableFor" id="availableFor" size="5" multiple="multiple" class="requried" <%=getDisabled("availableFor")%> style="text-align: left;">
						   	<%
							    Map<String, String> availableForMap = ConfUtil.getInstance().getKeyValues("[TTCategoryAvailableFor]", "Message.properties");
							    Set<Map.Entry<String, String>> availableForValues = availableForMap.entrySet();
							    Iterator<Map.Entry<String, String>> availableForIterator = availableForValues.iterator();
							    while (availableForIterator.hasNext())
							    {
							        Map.Entry<String, String> availableForEntry = availableForIterator.next();
							%>
							
							<option value="<%=availableForEntry.getKey()%>" <%=(availableForSavedMap.containsKey(availableForEntry.getKey())==true)?"selected='selected'":"" %> ><%=availableForEntry.getValue()%></option>
							<%
							    }
							%>
						</select>
					</td>
				</tr>  
				
			</table>
			<span class="additionalDetails"><label style="text-align: inherit !important;"><liferay-ui:message key="ADDITIONAL_DETAILS"/><%=getRequiredFont("additionalDetails")%></label></span></td>
                   <input type="hidden" name="<portlet:namespace/>additionalDetails">    
			  <hr>
			  <table class="taglib-search-iterator" width="90%" id="additionalDetails">
			    <tr>
            			 <td><liferay-ui:message key="Label"/></td>
            			 <td><liferay-ui:message key="Type"/></td>
            			 <td><liferay-ui:message key="Is Mandatory"/></td>
            			 <td></td>
            			 <td></td>
        		   </tr>
        		    <tr>
            			<td><input type="text" id="label" name="label" class="noRepeatValue" value=""></td>
            			<td><select id="Type" name="type"><option value="text">Text</option><option value="number">Numeric</option></select></td>
						<td><input type="checkbox" name="isMandatory" id="isMandatory" /></td>
            			<td><img src="/wintersky-theme/images/ase/plus.png" id="addmorePOIbutton" onclick="insRow()" style="cursor: pointer;"></td>
						<td><img src="/wintersky-theme/images/ase/minus.png" id="delPOIbutton" name="removeFeesOptionRow" onclick="deleteRow(this)" style="cursor: pointer;"></td>
       		   </tr>			  
			 </table>
			</br>
			</br>
			<hr>
			</br>
			</br>
			<div class="actions">
				<input class="save-button" type="submit" onclick="showContent()" value="<liferay-ui:message key="UPDATE" />">
				<input class="reset-button" type="reset" value="<liferay-ui:message key='RESET'/>">	
				<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL'/>" onclick="Liferay.Popup.close(this);"/>
			<div class="actions">
	</form>
</fieldset>
