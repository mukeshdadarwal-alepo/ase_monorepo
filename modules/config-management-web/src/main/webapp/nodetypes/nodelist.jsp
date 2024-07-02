<%@ include file="../init.jsp" %>
<%
DynamicQuery query = ConfNodeTypeLocalServiceUtil.dynamicQuery();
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
		<button id="search-button" type="submit" onclick="oTableConfnodes.fnDraw(true); return false;"><i class="fa-solid fa-search btn-icon"></i> 
	    <liferay-ui:message key="SEARCH"/>
		</button>
		<button id="reset-button" type="reset" onclick="resetForm('searchconfnodetypes'); oTableConfnodes.fnDraw(true);"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> 
			<liferay-ui:message key="RESET"/>
		</button>
	</form>
</div>