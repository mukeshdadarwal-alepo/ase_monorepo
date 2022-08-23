<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.model.impl.ListTypeImpl"%>
<%@page import="com.liferay.portal.kernel.util.LocaleUtil"%>
<%@page import="com.liferay.portal.util.PropsValues"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portlet.enterpriseadmin.search.GroupSearchTerms"%>
<%@page import="com.liferay.portlet.enterpriseadmin.search.GroupSearch"%>
<%@page import="com.liferay.portal.kernel.dao.search.SearchContainer"%>
<%@page import="com.alepo.product.ase.common.utils.RoleBasedAccessUtility"%>
<%@page import="com.liferay.portal.service.*"%>
<%@page import="com.liferay.portal.model.*"%>
<%@ include file="../init.jsp" %>
<%@page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Affiliates"%>

<%@page import="org.apache.commons.lang.StringUtils"%><style>
select{
	width: 190px;
}

input[type="text"],input[type="password"] {
	width: 185px;
}
</style>

<%	
	actionURL.setParameter("struts_action", "/ase/agentdetails_action");
	
	actionURL.setParameter("ENTITY", SystemUserExtended.class.getName());	
	
	Map<String,Integer> phoneTypeMap = new HashMap<String,Integer>();
	List<ListType> phoneTypes = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ListTypeImpl.PHONE);
	for(ListType phType : phoneTypes){
		phoneTypeMap.put(phType.getName(),phType.getListTypeId());
	}
	
	User selectedUser = user;
	SystemUserExtended extendedUser = null;
	Address selecteUserAddress = null;
	Phone selecteUserMobile = null;
	Phone selecteUserHome = null;
	Phone selecteUserBusiness = null;
	
	try{
		extendedUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(selectedUser.getUserId());
	}catch(Exception ex){
		extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(selectedUser.getUserId());
	}
	
	try{
		List<Address>  addresses = AddressLocalServiceUtil.getAddresses(selectedUser.getCompanyId(),Contact.class.getName(), selectedUser.getContactId());	
		if(addresses.size()>0){
			for(Address address : addresses){
				if(selecteUserAddress !=null)break;
				ListType addListType = ListTypeServiceUtil.getListType(address.getTypeId());
				if(addListType.getName().equalsIgnoreCase("Business")){
					selecteUserAddress = address;
				}
			}
		}
		
	}catch(Exception ex){
		selecteUserAddress = AddressLocalServiceUtil.createAddress(0);
	}
	if(selecteUserAddress == null){
		selecteUserAddress = AddressLocalServiceUtil.createAddress(0);
	}
		
		
		try{
			List<Phone> phones = PhoneLocalServiceUtil.getPhones(selectedUser.getCompanyId(),Contact.class.getName(), selectedUser.getContactId());
			if(phones.size()>0){
				for(Phone phone : phones){					
					ListType phoneListType = ListTypeServiceUtil.getListType(phone.getTypeId());
					if(phoneListType.getName().equalsIgnoreCase("Mobile")){
						selecteUserMobile = phone;
					}
					if(phoneListType.getName().equalsIgnoreCase("Business")){
						selecteUserBusiness = phone;					
					}
					if(phoneListType.getName().equalsIgnoreCase("Personal")){
						selecteUserHome = phone;
					}
				}
			}
			
		}catch(Exception ex){
			selecteUserMobile =selecteUserHome =selecteUserBusiness= PhoneLocalServiceUtil.createPhone(0);	
		}
		if(selecteUserMobile == null){
			selecteUserMobile = PhoneLocalServiceUtil.createPhone(0);
		}
		if(selecteUserHome == null){
			selecteUserHome = PhoneLocalServiceUtil.createPhone(0);
		}
		if(selecteUserBusiness == null){
			selecteUserBusiness = PhoneLocalServiceUtil.createPhone(0);
		}
		
		
	actionURL.setParameter("CMD", "processAccountUpdate");	
	
	renderURL.setParameter("CMD","changepassword");
	renderURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	renderURL.setParameter("p_u_i_d",selectedUser.getUserId()+"");
	renderURL.setParameter("myaccount","true");
	long affiliateIndex=0;
    double affUPB =0;
	String currencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencySymbol");
	
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0)
	{
		Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex());
		String partnerType =  SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","PartnerType",String.valueOf(affiliates.getPartnerType()));
		
		if("External Affiliate".equalsIgnoreCase(partnerType))
		{
			affiliateIndex = affiliates.getAffiliateIndex();
			affUPB = SubscriberLocalServiceUtil.getSubscriber(affiliates.getUserIndex()).getUserPaymentBalance();
		}
	}
%>


<script type="text/javascript">
	 jQuery(document).ready(function() {		
			 makeAjaxSubmit('alepo-agentdetails-fm', false, true);	
			 $("select[multiple]").each(function(){
					$("[name="+$(this).attr("name")+"_hidden]").attr("class",$(this).attr("class")+" multiselect");
				});
				// Options displayed in comma-separated list	
			$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });	
			updatePhoneNumbers();
	 });	
	function onSuccessExecute(data)
	{
		$("[type=password]").each(function(){
			$(this).val("");				
		});
	}
	function updatePhoneNumbers()
	{
		if('<%=selecteUserHome.getNumber() %>' == "0")
			{
				$("#homePhoneNumber").val("");
			}
		else{
				$("#homePhoneNumber").val('<%=selecteUserHome.getNumber() %>');
			}
		if('<%=selecteUserBusiness.getNumber() %>' == "0")
			{
				$("#businessPhoneNumber").val("");
			}
		else{
				$("#businessPhoneNumber").val('<%=selecteUserBusiness.getNumber() %>');
			}
	}
</script>



<form id="alepo-agentdetails-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
   <fieldset>
      <legend>
         <liferay-ui:message key="SYSTEM_USER_INFORMATION"/>
      </legend>
      <table class="taglib-search-iterator">
         <alepo-core:tr width="100%">
            <alepo-core:td style="vertical-align: top" width="50%">
               <table class="taglib-search-iterator">
			   <%if(affiliateIndex > 0 ){%>
					  <alepo-core:tr dependson="AFFILIATEBANCE">
						 <alepo-core:td width="11%">
							<label>
							   <label><alepo-core:message key="TOTAL" /> <alepo-core:message key="BALANCE" /></label>
							</label>
						 </alepo-core:td>
						 <alepo-core:td><b> <%=currencySymbol%> <%=affUPB%> </b></alepo-core:td>
					  </alepo-core:tr>
				  <%}%>
                  <alepo-core:tr dependson="screenName">
                     <alepo-core:td width="11%">
                        <label>
                           	<alepo-core:message key="SYSUSERUSERID" dependson="screenName"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <alepo-core:input type="text" name="screenName" readonly="readonly" value="<%=selectedUser.getScreenName() %>" />
                        <div id="UserViewer"></div>
                     </alepo-core:td>
                  </alepo-core:tr>
				  <alepo-core:tr>
                     <alepo-core:td width="1%">
                        <label>
                           <alepo-core:message key="SYSTEMUSERROLE"/>                           
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <%
                           Long userId=extendedUser.getUserId();
                           ArrayList<String>  userSpecifyRoleId=new ArrayList<String>();
                           List<Role> userSpecifyRole=RoleServiceUtil.getUserRoles(userId);
                           	for(Role roleObj:userSpecifyRole)
                                {
                           		if(!roleObj.getSubtype().equals("")){
                           			userSpecifyRoleId.add(roleObj.getName());
                           	   		
                           		}
                           	} 
                           	if(userSpecifyRoleId.size()!=0){
                           	%>
                      
                        <span><%=StringUtils.join(userSpecifyRoleId,",")%></span>
                        <%} else{%>
                         <span>Admin</span>
                        <%}%>
                     </alepo-core:td>
                </alepo-core:tr>
				<alepo-core:tr dependson="email">
                     <alepo-core:td >
                        <label>
                           	<alepo-core:message key="SYSUSEREMAIL" dependson="email"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  >
                     <alepo-core:input type="text" name="email" size="30" value="<%=selectedUser.getEmailAddress() %>"  class="email"    /></alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                          	<alepo-core:message key="SYSUSERPASSWORD"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <a href="#" style="font-weight:bold;" onclick="popup('<liferay-ui:message key="SYSUSERCHANGEPASSWORD"/>','<%=renderURL %>');return false;">
                          	<alepo-core:message key="SYSUSERCHANGEPASSWORD_LINK"/>
                        </a>
                     </alepo-core:td>
                  </alepo-core:tr>
				<alepo-core:tr dependson="firstName">
                     <alepo-core:td  width="1%">
                        <label>
                            <alepo-core:message key="FIRSTNAME" dependson="firstName"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  > <alepo-core:input  type="text" name="firstName" value="<%=selectedUser.getFirstName() %>" /></alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="middleName">
                     <alepo-core:td  >
                        <label>
                           <alepo-core:message key="SYSUSERMIDDLENAME" dependson="middleName"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  > <alepo-core:input  type="text" name="middleName" value="<%=selectedUser.getMiddleName() %>" /></alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="lastName">
                     <alepo-core:td  >
                        <label>
                            <alepo-core:message key="SYSUSERLASTNAME" dependson="lastName"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  > <alepo-core:input  type="text" name="lastName" value="<%=selectedUser.getLastName() %>" /></alepo-core:td>
                  </alepo-core:tr>
                  <%
                     String[] locales = PropsValues.LOCALES;
                     %>
                  <alepo-core:tr>
                     <alepo-core:td  width="1%">
                        <label>
                           <liferay-ui:message key="SYSUSERLANGUAGE"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <select name="<portlet:namespace/>language" >
                           <%for(String loc:locales){ 
                              String selected = "";
                              if(loc.equals(selectedUser.getLanguageId())){
                              	selected = "selected=selected";
                              }
                              %>
                           <option <%=selected %> value="<%=LocaleUtil.fromLanguageId(loc) %>"><%=LocaleUtil.fromLanguageId(loc).getDisplayLanguage() %></option>
                           <%} %>
                        </select>
                     </alepo-core:td>
                  </alepo-core:tr>
               </table>
            </alepo-core:td>
            <alepo-core:td style="vertical-align: top;width:50px">
               <table class="taglib-search-iterator">
               		<alepo-core:tr dependson="phoneNumber1">
                     <alepo-core:td  >
                        <label>
                            <alepo-core:message dependson="phoneNumber1" key="SYSUSERPHONEHOME"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  >
                     	<alepo-core:input  type="text" id="homePhoneNumber" name="homePhoneNumber" value=""  maxlength="16" class="" />
                        <input  type="hidden" name="phoneNumber1" value="<%=selecteUserHome.getNumber() %>"  maxlength="16" class="phoneNumbers" />
                        <input type="hidden" name="<portlet:namespace/>phoneTypeId1"  value="<%=phoneTypeMap.get("Personal") %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneId1"  value="<%=selecteUserHome.getPhoneId() %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneExtension1"  value="0" />
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="phoneNumber2">
                     <alepo-core:td  >
                        <label>
                            <alepo-core:message dependson="phoneNumber2" key="SYSUSERPHONEWORK"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  >
                     	<alepo-core:input  type="text" id="businessPhoneNumber" name="businessPhoneNumber" value="" maxlength="16" class="" />
                        <input  type="hidden" name="phoneNumber2"  value="<%=selecteUserBusiness.getNumber() %>" maxlength="16" id="phonework" class="phoneNumbers"/>
                        <input type="hidden" name="<portlet:namespace/>phoneTypeId2"  value="<%=phoneTypeMap.get("Business") %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneId2"  value="<%=selecteUserBusiness.getPhoneId() %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneExtension2"  value="0" />
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="phoneNumber3" >
                     <alepo-core:td  >
                        <label>
                             <alepo-core:message dependson="phoneNumber3" key="SYSUSERMOBILE"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  >
                         <alepo-core:input  type="text" name="phoneNumber3" value="<%=selecteUserMobile.getNumber() %>"  maxlength="16" id="mobile" class="phoneNumbers" />
                        <input type="hidden" name="<portlet:namespace/>phoneTypeId3"  value="<%=phoneTypeMap.get("Mobile") %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneId3"  value="<%=selecteUserMobile.getPhoneId() %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneExtension3"  value="0" />
                     </alepo-core:td>
                  </alepo-core:tr>
				<alepo-core:tr dependson="addressStreet11">
                     <alepo-core:td  width="11%">
                        <label>
                           <alepo-core:message dependson="addressStreet11" key="SYSUSERADDRESS1"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  > <alepo-core:input  type="text" value="<%=selecteUserAddress.getStreet1() %>" name="addressStreet11" /></alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="addressStreet21">
                     <alepo-core:td width="11%">
                        <label>
                           <alepo-core:message dependson="addressStreet21" key="SYSUSERADDRESS2"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  > <alepo-core:input  type="text" value="<%=selecteUserAddress.getStreet2() %>" name="addressStreet21"/></alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="addressCountryId1">
                     <alepo-core:td width="11%" >
                        <label>
                           <alepo-core:message dependson="addressCountryId1" key="SYSUSERCOUNTRY" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  >
                        <select name="<portlet:namespace/>addressCountryId1" id="<portlet:namespace/>addressCountryId1">
                           <option value="">-- Select --</option>
                        </select>
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="addressRegionId1">
                     <alepo-core:td width="11%">
                        <label>
                           <alepo-core:message dependson="addressRegionId1"  key="SYSUSERSTATE" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <select id="<portlet:namespace/>addressRegionId1" name="addressRegionId1"></select>
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="addressCity1">
                     <alepo-core:td width="11%">
                        <label>
                            <alepo-core:message dependson="addressCity1" key="SYSUSERCITY"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  > <alepo-core:input  type="text" value="<%=selecteUserAddress.getCity() %>" name="addressCity1"    /></alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="addressZip1">
                     <alepo-core:td width="11%">
                        <label>
                           <alepo-core:message dependson="addressZip1" key="SYSUSERZIP"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td  > <alepo-core:input  type="text" value="<%=selecteUserAddress.getZip() %>" name="addressZip1"   /></alepo-core:td>
                  </alepo-core:tr>
               </table>
            </alepo-core:td>
         </alepo-core:tr>
              <input type="hidden" value="1" name="<portlet:namespace/>addressesIndexes">			 
               <input type="hidden" value="<%=selecteUserAddress.getAddressId() %>" name="<portlet:namespace/>addressId1">
               <input type="hidden" value="1,2,3" name="<portlet:namespace/>phonesIndexes">          
               <%
                  List<ListType> addressTypes = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ListTypeImpl.ADDRESS);
                  	for (ListType suffix : addressTypes) {
                  	if(suffix.getName().equalsIgnoreCase("Business")){	
                  %>
               <input id="addressTypeId1" type="hidden" value="<%=suffix.getListTypeId() %>" name="<portlet:namespace/>addressTypeId1">
               <% }} %>
               
      </table>
   </fieldset>
   <hr/>
   <br/>
   <div class="actions">
      <input class="save-button" type="submit" value="<liferay-ui:message key="UPDATE" />" onclick="return saveCustomerForm();">
      <input class="reset-button" type="reset" value="<liferay-ui:message key="RESET" />">
      <input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="history.back()">
   </div>
   <input  type="hidden" value="<%=selectedUser.getUserId() %>" name="<portlet:namespace/>p_u_i_d">
</form>




<script>
	$(document).ready(function() {	
		new Liferay.DynamicSelect(
				[
					{
						select: "<portlet:namespace/>addressCountryId1",
						selectId: "countryId",
						selectDesc: "name",
						selectVal: "<%=selecteUserAddress.getCountryId() %>",
						selectData: Liferay.Address.getCountries
					},
					{
						select: "<portlet:namespace/>addressRegionId1",
						selectId: "regionId",
						selectDesc: "name",
						selectVal: "<%=selecteUserAddress.getRegionId() %>",
						selectData: Liferay.Address.getRegions
					}
				]
			);
		jQuery.validator.addMethod("phoneNumbers", function(value, element,regex) {			
			var filter = /^[0-9-+]+$/;  
			return this.optional(element) || filter.test(value); 
		}, "Invalid Phone Number");		
		jQuery.validator.addClassRules("phoneNumbers", {
			phoneNumbers: true
		});	
		
		showHideIPRange($("#ipcriteria").val());
		$("#ipcriteria").change(function(){
			showHideIPRange($(this).val());			
		});
		
		
		$("#<portlet:namespace/>otpEnabled").each(function(){
			 if($(this).is(":checked")){
					$("[name="+$(this).attr("id")+"]").val("true");
					//
					$("[name=<portlet:namespace/>otpMethod]").removeAttr("disabled");
					$("[name=<portlet:namespace/>otpMethod]").addClass("required");
				}else{
					$("[name="+$(this).attr("id")+"]").val("false");
					$("[name=<portlet:namespace/>otpMethod]").removeClass("required");
					$("[name=<portlet:namespace/>otpMethod]").attr("disabled","disabled");
				}			
			});
		$("#<portlet:namespace/>otpEnabled").click(function(){
			if($(this).is(":checked")){
				$("[name="+$(this).attr("id")+"]").val("true");
				//
				$("[name=<portlet:namespace/>otpMethod]").removeAttr("disabled");
				$("[name=<portlet:namespace/>otpMethod]").addClass("required");
			}else{
				$("[name="+$(this).attr("id")+"]").val("false");
				$("[name=<portlet:namespace/>otpMethod]").removeClass("required");
				$("[name=<portlet:namespace/>otpMethod]").attr("disabled","disabled");
			}		
		});
		
	});
	function showHideIPRange(val){
		if(val == 'STATICIP'){
			$("#iptoval").hide();
		}else{
			$("#iptoval").show();
		}
	}
	
	 function saveCustomerForm(){
		//update values of multiselect
			 
		 $(".ipAddress").each(function(){
			 if($(this).val()!=""){
				$("[name="+$(this).attr("id")+"]").val("[ip]"+$(this).val());		
			 }
		 });
		 if($("#ipcriteria").val()!='STATICIP'){
			 if($("#<portlet:namespace/>ipBindingFrom").val()!=""){
				 $("[name=<portlet:namespace/>ipBindingTo]").addClass("required");
			 }else{
				 $("[name=<portlet:namespace/>ipBindingTo]").removeClass("required"); 
			 }
		 }else{
			 $("[name=<portlet:namespace/>ipBindingTo]").removeClass("required"); 
		 }
		 if($("#ipcriteria").val()=='STATICIP'){
			 $("[name=<portlet:namespace/>ipBindingTo]").val(""); 
		 }	
		 
		 $(".checkboxField").each(function(){
			if($(this).is(":checked")){
				$("[name="+$(this).attr("id")+"]").val("true");	
			}else{
				$("[name="+$(this).attr("id")+"]").val("false");
			}			 
		 });
		 
		 //set phoneindexes
		var phoneIndexes = [];

		if ($.trim($("#homePhoneNumber").val()) == "") {
			$("[name=phoneNumber1]").val("0");

		} else {
			$("[name=phoneNumber1]").val($("#homePhoneNumber").val());
		}
		phoneIndexes.push("1");
		
		if ($.trim($("#businessPhoneNumber").val()) == "") {
			$("[name=phoneNumber2]").val("0");
	 	} else {
			$("[name=phoneNumber2]").val($("#businessPhoneNumber").val());
		}
		phoneIndexes.push("2");
		
		if ($.trim($("[name=<portlet:namespace/>phoneNumber3]").val()) != "") {
			phoneIndexes.push("3");
		}
		$("[name=<portlet:namespace/>phonesIndexes]").val(phoneIndexes);
		return true;
	}
</script>