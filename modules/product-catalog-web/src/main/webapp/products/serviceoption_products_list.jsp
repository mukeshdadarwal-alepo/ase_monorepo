<%@page import="com.alepo.product.ase.model.Plan"%>
<%@page import="com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.TagsAndTokens"%>
<%@page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.BillingPolicy"%>
<%@page import="com.liferay.portal.tools.sql.DBUtil"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="java.util.List"%>
<%@page import="javax.portlet.PortletURL"%>
<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%
	String strutsPath = "/ase/products_action";
	String checkBox1 = "<input type='checkbox' name='checkProducts' onClick=" + "checkAll(this,'productIndex','assosiateProduct-button');></input>";
	PortletURL assosiatePlanURL = renderResponse.createActionURL();
	assosiatePlanURL.setParameter("struts_action", strutsPath);
	assosiatePlanURL.setParameter("CMD", "assoicateService");
	assosiatePlanURL.setParameter("serviceOptionIndex","SERVICE_OPTION_INDEX");
	assosiatePlanURL.setParameter("ENTITY",PlanServiceOptions.class.getName());
	List<BillingPolicy> accountTypesList=BillingPolicyLocalServiceUtil.getBillingPolicies(0,BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
	
	
	PortletURL actionURLAjax = renderResponse.createActionURL();
	actionURLAjax.setParameter("struts_action","/ase/products_tag");
	actionURLAjax.setParameter("CMD","ajaxcall");
	actionURLAjax.setParameter("planIndex","test");
	
	DynamicQuery query = DynamicQueryFactoryUtil.forClass(TagsAndTokens.class).add(PropertyFactoryUtil.forName("type").eq(0));
    List<TagsAndTokens> tagsandtokensList = (List) TagsAndTokensLocalServiceUtil.dynamicQuery(query); 
	
	boolean isMysql = (DBUtil.getInstance().getType() == DBUtil.TYPE_MYSQL);
	
	String serviceOptionIndex="-1";
	if(request.getParameter("serviceOptionIndex")!=null && !request.getParameter("serviceOptionIndex").equals("")){
		serviceOptionIndex=(String)request.getParameter("serviceOptionIndex");
	}
	
		
%>





<script type="text/javascript">
	

	function getEditUrl(pKey)
	{
		
		var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("NORMAL");
		urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "Products_WAR_productcatalog5231")%>');
		urledit.setPortletId('Products_WAR_productcatalog5231');
		urledit.setParameter("CMD","360edit");
		urledit.setPortletMode("edit");
		urledit.setParameter("struts_action","/ase/products_action");
		urledit.setParameter("ENTITY",'<%=Plan.class.getName()%>');
		urledit.setParameter("planrecId",pKey);
		window.open(urledit, '_blank');
	}
	
	
function getAccountName(accountIndex)
	{
		if(accountIndex == 0)
			return 'All';
		else
		{	
			<%  for(BillingPolicy accountTypes : accountTypesList) { %>
			if('<%=accountTypes.getBillingPolicyIndex() %>' == accountIndex)
			{
				return '<%= accountTypes.getBillingPolicyName() %>';
			}	
			<% }%>
		}
		
	}
	
	 serviceName=$('#serviceNameId').html();
	 serviceOptionName=$('[name=<portlet:namespace/>serviceOptionName]').val();
	var actionUrl = "<%=assosiatePlanURL%>".replace("SERVICE_OPTION_INDEX",$("#serviceOptionIndex").val());
	
	function onSuccessExecute(data){
	     backResultTest(data);
		$('.backOnReload').click();
	}
	
	function pushnew(searchFormId,aoData){
	          var serviceOptionindex=$('#serviceOptionIndex').val();
			  if(serviceOptionindex!=''){
			   aoData.push({ 'name':'replaceValues','value':'serviceOptionIndex='+serviceOptionindex});
			   }
	}
	
</script>
	<alepo-datatable:datatable tableIdentifier="oTablePlanNotAssosiated"
			datatableColumns="
			  table.Plans.planIndex,
			  table.Plans.planName,
		      table.Plans.description,
			  table.Plans.billingPolicyIndex,
			  table.plans.autoApprove,
			  table.BillingPolicies.isPrepaid,
			  [d]table.plans.startDate,
			  [d]table.plans.endDate,
			  checkbox"			  
			
			searchColumns="
	        table.Plans.planName,
			table.BillingPolicies.billingPolicyIndex,
			table.Plans.autoApprove,
			table.BillingPolicies.isPrepaid,
			[d]table.plans.startDate,"
    
			queryId="productsNotAssosiatedWithServiceOptions.list"
			deleteVisible="false"
			languageKeyPrefix="productsNotAssosiated"
			entityClass="<%=Plan.class.getName() %>"
			beforecallbackfunction="pushnew"
			hidddenColumnsIndex="0,2,3"
			addVisible="false">
			<actionHTML>
				<input id="assosiateProduct-button" class="delete-button" type="Button"
						value="<liferay-ui:message key="ASSOSIATE_WITH_SERVICEOPTION"/>"
						onClick="javascript: confirmDelRecords('delmultiple', actionUrl,oTableDisPlanServicesCost,'#oTableDisPlanServicesCost-list','Are you sure to associate this plan to Service name:'+serviceName+ ' and  Service Option Name:'+serviceOptionName+' ?','json','productIndex','check');" style="display: none;" />
			</actionHTML>
			<searchColumnCriterias columnName="table.Plans.planIndex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
			</searchColumnCriterias>
	
			<searchColumnCriterias columnName="table.BillingPolicies.billingPolicyIndex">
				
			</searchColumnCriterias>
			
			<searchColumnValues columnName="table.BillingPolicies.billingPolicyIndex">
				  =All,<% 
				int count=0;
				for (Object obj : accountTypesList) 
				{
				    BillingPolicy accountTypesObj = (BillingPolicy) obj;
					String key=accountTypesObj.getBillingPolicyIndex().toString();
					String value=accountTypesObj.getBillingPolicyName();
				 count++;
				%>
				<%=key%>=<%=value%>
				<%if(count!=accountTypesList.size()) {%>,<%}%>
				<%          
				 }
				%> 

			</searchColumnValues>
	
			
			<searchColumnCriterias columnName="table.BillingPolicies.isPrepaid">
				
			</searchColumnCriterias>
	
			<searchColumnValues columnName="table.BillingPolicies.isPrepaid">
				=All,0=Cyclic,1=Non-cyclic
			</searchColumnValues>
		
			<searchColumnCriterias columnName="table.Plans.autoApprove">
				
			</searchColumnCriterias>
	
			<searchColumnValues columnName="table.Plans.autoApprove">
				=All,0=False,1=True
			</searchColumnValues>
	
	
		
		
			<fnrender columnIndex="1"> 
				return '<a href="javascript:;;" onclick=getEditUrl("'+oObj.aData[0]+'") >'+oObj.aData[1]+'</a>';
			</fnrender>	
	
			<fnrender columnIndex="3"> 
				return getAccountName(oObj.aData[3]);
			</fnrender>	

			
			<fnrender columnIndex="8"> 
				return "<input type='checkbox' name='productIndex'" +  " value='"+ oObj.aData[0] + "'" + " onClick=\"checkAllRev('productIndex', 'check','assosiateProduct-button');\" />";
			</fnrender>	
			
			
			<fnrender columnIndex="5"> 
			 if((oObj.aData[5])=="1"){
				return "Prepaid";
				}else {
				return "Postpaid";
				}
			</fnrender>
			
			<fnrender columnIndex="4"> 
			 if((oObj.aData[4])=="1"){
				return "True";
				}else {
				return "False";
				}
			</fnrender>			
		</alepo-datatable:datatable>		
<div id="actions">
<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" class="backOnReload"/>
</div>
