<%@ include file="../init.jsp"%>

<%
	actionURL.setParameter("ENTITY", TroubleTicketSubcategory.class.getName());	
	actionURL.setParameter("generatePrimaryKey", "true");
	actionURL.setParameter("CMD", "createSubcategory");
	
    Map<Integer,String> applicableForRoleMap = new HashMap<Integer,String>();
    Set<String> userRoleSet = new HashSet<String>();
    List<String> allowedRoles = Arrays.asList(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "misc", "TroubleTicketCategoryApplicableFor").split(","));
    for(int i =0;i<allowedRoles.size();i++){
    	applicableForRoleMap.put(i,allowedRoles.get(i));
     userRoleSet.add(allowedRoles.get(i));
    }
	List<TroubleTicketCategory> queryCategoryList= TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategories(0,TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategoriesCount());
	com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("userGroupId");
	DynamicQuery query = UserGroupLocalServiceUtil.dynamicQuery().addOrder(defaultOrder);
	List<Object> groupList = UserGroupLocalServiceUtil.dynamicQuery(query);
	
	PortletURL getApplicableForURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	getApplicableForURL.setParameter("CMD", "getApplicableForInTicketCategory");
	getApplicableForURL.setParameter("ENTITY", TroubleTicketSubcategory.class.getName());
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
	   makeAjaxSubmit('alepo-troubletickettype-fm', true, true);
	   $.validator.messages.noRepeatValue="<br />Label has to be unique";
	   // Common function to clear errors for an element
	   function clearErrors(element, errorElement) {
	      $(element).removeClass("error");
	      $(errorElement).hide();
	   }
	   // Configure multiSelect for ttUserGroupIndex
	   $('#ttUserGroupIndex').multiSelect({ 
	      oneOrMoreSelected: '*',
	      showTooltip: true,
	      onCheck: function() {
	         clearErrors("#_troubleticketsubcategory_WAR_troubleticket_ttUserGroupIndex", 
	                    "#_troubleticketsubcategory_WAR_troubleticket_ttUserGroupIndex-error");
	      }
	   });
	   // Configure multiSelects for availableFor
	   $('#availableFor').multiSelect({ oneOrMoreSelected: '*', showTooltip: true });
	   fetchApplicableFor(document.getElementById("categoryName").value);
	   
	   $('#ttApplicableFor1').multiSelect({ 
	      oneOrMoreSelected: '*', 
	      showTooltip: true,
	      onCheck: function() {
	    	  clearErrors("#_troubleticketsubcategory_WAR_troubleticket_ttApplicableFor", 
			   			 "#_troubleticketsubcategory_WAR_troubleticket_ttApplicableFor-error");
	      }
	   });
	   updateMinusButtons();
	   // Single event handler for any multiselect checkbox
	   $('body').on('change', '.multiSelectOptions input[name="_troubleticketsubcategory_WAR_troubleticket_ttUserGroupIndex_Check"]', function() {
		   clearErrors("#_troubleticketsubcategory_WAR_troubleticket_ttUserGroupIndex", 
           "#_troubleticketsubcategory_WAR_troubleticket_ttUserGroupIndex-error");
	   });
	   $('body').on('change', '.multiSelectOptions input[name="_troubleticketsubcategory_WAR_troubleticket_ttApplicableFor_Check"]', function() {
		    clearErrors("#_troubleticketsubcategory_WAR_troubleticket_ttApplicableFor", 
		    "#_troubleticketsubcategory_WAR_troubleticket_ttApplicableFor-error");
		});
	});
	// Function to check if we need to show/hide minus buttons
	function updateMinusButtons() {
	    var table = document.getElementById('additionalDetails');
	    var dataRowCount = table.rows.length - 1; // Subtract header row
	    
	    // If there's only one data row, hide its minus button
	    if (dataRowCount === 1) {
	        var minusIcon = table.rows[1].cells[4].getElementsByTagName('i')[0];
	        minusIcon.style.display = 'none';
	    } else {
	        // If there are multiple rows, show ALL minus buttons
	        for (var i = 1; i < table.rows.length; i++) {
	            var minusIcon = table.rows[i].cells[4].getElementsByTagName('i')[0];
	            minusIcon.style.display = '';
	        }
	    }
	}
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
    	   var table = document.getElementById('additionalDetails');
    	    var rowIndex = row.parentNode.parentNode.rowIndex;
    	    
    	    // Don't delete if it's the last row (2 total with header)
    	    if (table.rows.length <= 2) {
    	        return; // Do nothing if trying to delete the only row
    	    }
    	    
    	    // Delete the row
    	    table.deleteRow(rowIndex);
    	    
    	    // Update minus buttons visibility
    	    updateMinusButtons();
      }
	function insRow() {
		var tables = document.getElementById('additionalDetails');
	    var new_row = tables.rows[1].cloneNode(true);
	    var len = tables.rows.length;
	    len = len - 1;
	    
	    var inp1 = new_row.cells[0].getElementsByTagName('input')[0];
	    inp1.id += len;
	    inp1.value = '';
	    
	    var inp2 = new_row.cells[1].getElementsByTagName('select')[0];
	    inp2.id += len;
	    inp2.value = 'text';
	    
	    var inp3 = new_row.cells[2].getElementsByTagName('input')[0];
	    inp3.id += len;
	    inp3.checked = false;
	    
	    // Add the new row
	    tables.appendChild(new_row);
	    
	    // Update minus buttons visibility
	    updateMinusButtons();

	}
		
	
	function fetchApplicableFor(categoryIndex){
		var url = "<%=getApplicableForURL%>";
		$.ajax({
			type: "POST",
			url: url,
			dataType: 'json',
			data: {'CATEGORYINDEX':categoryIndex},
			success: function(data)
			{
				var applicableFor = '';
				$.each(data.additional.rowMap, function(key,value){
					applicableFor = value.APPLICABLEFOR;
				});
				if(applicableFor.toLowerCase() == 'affiliate,customer' || applicableFor.toLowerCase() == 'customer,affiliate' ){
        					$('#ttApplicableFor').show();
				}
				else if(applicableFor.toLowerCase() == 'affiliate' || applicableFor.toLowerCase() == 'customer'){
       					$('#ttApplicableFor').hide();
       					$(".ApplicableForClass").val(applicableFor);
				}
			},
			error: function(data)
			{
				console.log('error:',data);
			}
		});	
	}	
</script>

<div class="container-fluid">
   <form id="alepo-troubletickettype-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
      <input type="hidden" id="ttSubcategoryIndex" name="<portlet:namespace/>ttSubcategoryIndex"/>
      <div class="row px-4">
         <div <%=getDisplay("ttSubcategoryName")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_NAME"/><%=getRequiredFont("ttSubcategoryName")%></label>
            </div>
            <div class="row">
               <input type="text" name="<portlet:namespace/>ttSubcategoryName" size="30" maxchars="56" class="<%=getRequiredClass("ttSubcategoryName")%>">
            </div>
         </div>
         <div <%=getDisplay("ttSubcategoryDescription")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_DESCRIPTION"/><%=getRequiredFont("ttSubcategoryDescription")%></label>
            </div>
            <div class="row">
               <textarea  name="<portlet:namespace/>ttSubcategoryDescription" maxchars="256" class="<%=getRequiredClass("ttSubcategoryDescription")%>"></textarea>
            </div>
         </div>
         <div <%=getDisplay("ttCategoryIndex")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="CATEGORY"/><%=getRequiredFont("ttCategoryIndex")%></label>
            </div>
            <div class="row">
               <select id="categoryName" name="<portlet:namespace/>ttCategoryIndex" class="<%=getRequiredClass("ttCategoryIndex")%>" onchange="fetchApplicableFor(this.value)" >
				<%
				for(TroubleTicketCategory queryCategory : queryCategoryList){
				%>
				<option value="<%=queryCategory.getTtCategoryIndex()%>"  ><%=queryCategory.getTtCategoryName() %></option>
				<% } %>
				</select>
            </div>
         </div>
         <div <%=getDisplay("ttSubcategoryPriority")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_PRIORITY"/><%=getRequiredFont("ttSubcategoryPriority")%></label>
            </div>
            <div class="row">
               <select id="subcategoryPriority" name="<portlet:namespace/>ttSubcategoryPriority" class="<%=getRequiredClass("ttSubcategoryPriority")%>" <%=getDisabled("ttSubcategoryPriority")%>>
				<%
				Map<String, String> priorityMap = ConfUtil.getInstance().getKeyValues("[TTpriority]", "Message.properties");
				Set<Map.Entry<String, String>> priorityValues = priorityMap.entrySet();
				Iterator<Map.Entry<String, String>> priorityIterator = priorityValues.iterator();
				while (priorityIterator.hasNext())
				{
				Map.Entry<String, String> priorityEntry = priorityIterator.next();
				%>
				<option value="<%=priorityEntry.getKey()%>"><%=priorityEntry.getValue()%></option>
				<%
				}
				%>
				</select>
            </div>
         </div>
         <div <%=getDisplay("ttSubcategorySeverity")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_SEVERITY"/><%=getRequiredFont("subcategorySeverity")%></label>
            </div>
            <div class="row">
               <select id="ttSubcategorySeverity" name="<portlet:namespace/>ttSubcategorySeverity" class="<%=getRequiredClass("ttSubcategorySeverity")%>" <%=getDisabled("ttSubcategorySeverity")%>>
				<%
				Map<String, String> severityMap = ConfUtil.getInstance().getKeyValues("[TTSeverity]", "Message.properties");
				Set<Map.Entry<String, String>> severityValues = severityMap.entrySet();
				Iterator<Map.Entry<String, String>> severityIterator = severityValues.iterator();
				while (severityIterator.hasNext())
				{
				Map.Entry<String, String> severityEntry = severityIterator.next();
				%>
				<option value="<%=severityEntry.getKey()%>"><%=severityEntry.getValue()%></option>
				<%
				}
				%>
				</select>
            </div>
         </div>
         <div <%=getDisplay("ttUserGroupIndex")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="DEPARTMENT"/><%=getRequiredFont("ttUserGroupIndex")%></label>
            </div>
            <div class="row">
               <select name="<portlet:namespace/>ttUserGroupIndex" id="ttUserGroupIndex" multiple="multiple" size="5" class="<%=getRequiredClass("ttUserGroupIndex")%>" <%=getDisabled("ttUserGroupIndex")%>>
			   <% if(!groupList.isEmpty())
				{
				String selectedValue = "";
				for(int i = 0; i < groupList.size(); i++)
					{
					UserGroup group = (UserGroup)groupList.get(i);
					%>
					<option value="<%=group.getUserGroupId()%>"><%=group.getName()%></option>
					<%
					}
				}
				%>
				</select>
            </div>
         </div>
         <div class="col-md-6 pb-2 pt-4" >
            <div class="row">
               <input type="checkbox" name="<portlet:namespace/>assignToAffiliate" >
               <liferay-ui:message key="ASSIGN_TO_AFFILIATE"/>
            </div>
         </div>
         <div id="ttApplicableFor"  <%=getDisplay("ttApplicableFor")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="ApplicableFor"/><%=getRequiredFont("TTAPPLICABLEFOR")%><font color="red">*</font></label>
            </div>
            <div class="row">
               <select name="<portlet:namespace/>ttApplicableFor" id="ttApplicableFor1" multiple="multiple" class="ApplicableForClass required">
				<%for(Integer role : applicableForRoleMap.keySet()){	
                	String selected = "";
					%>
					<option value="<%=applicableForRoleMap.get(role)%>" <%=selected %>><%=applicableForRoleMap.get(role)%></option>
					<%}%>
				</select>
            </div>
         </div>
         <div <%=getDisplay("estimatedHoursToClose")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="ESTIMATE_HOURS_TOCLOSE"/><%=getRequiredFont("estimatedHoursToClose")%>&nbsp;(Hours)</label>
            </div>
            <div class="row">
               <input type="text" name="<portlet:namespace/>estimatedHoursToClose" size="20" maxchars="6" class="<%=getRequiredClass("estimatedHoursToClose")%> digits">
            </div>
         </div>
         <div <%=getDisplay("availableFor")%> style="display:none" class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="AVAILABLE_FOR"/><font color="red">*</font></label>
            </div>
            <div class="row">
               <select name="<portlet:namespace/>availableFor" id="availableFor" size="5" multiple="multiple" class="requried" <%=getDisabled("availableFor")%>>
				<%
				Map<String, String> availableForMap = ConfUtil.getInstance().getKeyValues("[TTCategoryAvailableFor]", "Message.properties");
				Set<Map.Entry<String, String>> availableForValues = availableForMap.entrySet();
			    Iterator<Map.Entry<String, String>> availableForIterator = availableForValues.iterator();
				while (availableForIterator.hasNext())
				{
				Map.Entry<String, String> availableForEntry = availableForIterator.next();
				%>
				<option value="<%=availableForEntry.getKey()%>" selected='selected'><%=availableForEntry.getValue()%></option>
				<%
				}
				%>
				</select>
            </div>
         </div>
         <div class="col-md-12 pt-2">
         	<div class="row">
             	<hr class="line-seperator"><a class="seperator"  href="javascript: return false;"  ><label><liferay-ui:message key="ADDITIONAL_DETAILS" /></label></a>
             	<input type="hidden" name="<portlet:namespace/>additionalDetails">
            </div>
         </div>
         <div class="col-md-12 pb-4">
         	<table class="taglib-search-iterator" id="additionalDetails">
				<tr>
            		<td style="width:40%"><label><liferay-ui:message key="Label"/></label></td>
            		<td style="width:40%"><label><liferay-ui:message key="Type"/></label></td>
            		<td style="width:12%"><label><liferay-ui:message key="Is Mandatory"/></label></td>
            		<td></td>
            		<td></td>
        		</tr>
        		<tr>
            		<td><input type="text" id="label" name="label" class="noRepeatValue" value=""></td>
            		<td><select id="Type" name="type"><option value="text">Text</option><option value="number">Numeric</option><option value="dropDown">DropDown</option></select></td>
					<td><input type="checkbox" name="isMandaory" id="isMandaory" /></td>
					<td><i class="fa-solid fa-circle-plus" id="addmorePOIbutton" onclick="insRow()"></i></td>
					<td><i class="fa-solid fa-circle-minus" id="delPOIbutton" name="removeFeesOptionRow" onclick="deleteRow(this)"></i></td>
       		    </tr>			  
			</table>
         </div>
      </div>
      <div class="actions alepo-card-footer mx-2">
		 <button class="save-button"  id="submitButton" type="submit" onclick="showContent()"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="SAVE" />
		 </button>
		 <button class="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key='RESET'/>
		 </button>
		 <button class="cancel-button" type="button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
		 </button>
      </div>
   </form>
</div>
