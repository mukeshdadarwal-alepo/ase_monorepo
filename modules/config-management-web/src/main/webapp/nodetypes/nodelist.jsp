<%@page import="org.hibernate.criterion.Projections"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@ include file="../init.jsp" %>
<%@ page language="java" import="java.util.*" pageEncoding="ISO-8859-1"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>

<%
DynamicQuery query = DynamicQueryFactoryUtil.forClass(ConfNodeType.class);
List<Object> items =new ArrayList<Object>();
items = ConfNodeTypeLocalServiceUtil.dynamicQuery(query);
%>

<script type="text/javascript">	
	jQuery(document).ready(function() {	
			$("#entityName").hide();
		makeAjaxSubmit('searchconfnodetypes',false,true);		
	});
</script>

<div class="accordion">
	<h2 style="font-size:16px;margin:10px 0;float:left;">
		<liferay-ui:message key="MANAGE_CLUSTER_LICENSE" />
	</h2>
	<form id="searchconfnodetypes" class="searchForm">
		<table class="taglib-search-iterator">
			<tr>
				<td>
					<label><liferay-ui:message key="SELECT_CLUSTERS"/></label>
				</td>
				<td>
					<select id="entityName" style="display:none">
						<option value="in">eq</option>							
					</select>	
					<select class="search"  style="width: 335px;height:110px;" name="table.confnodes.NODETYPE" searchCondition="entityName" multiple>
						<option value="" selected="selected">All</option>
						<%
							for (Object obj : items) {
								ConfNodeType obj1=(ConfNodeType)obj;
								List<Long> excludeTypeList = new ArrayList<Long>();
								if(obj1.getRecId() == 3 || obj1.getRecId() == 5)
								    excludeTypeList.add(obj1.getRecId());
								if(!excludeTypeList.contains(obj1.getRecId())) 
								{
						%>
						<option value="<%=obj1.getRecId()%>"><%=obj1.getTypeName()%></option>
						<%
								}}
						%>
					</select>
				</td>
			</tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<input id="search-button"  TYPE="submit" value="Search" onclick="oTableConfnodes.fnDraw(true); return false;"/>
		<input id="reset-button" TYPE="Reset"	value="Reset" onclick="resetForm('searchconfnodetypes'); oTableConfnodes.fnDraw(true);"/>
	</form>
</div>