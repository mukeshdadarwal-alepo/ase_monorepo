<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import= "com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"/>
<jsp:directive.page import= "com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"/>
<jsp:directive.page import= "com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"/>
<jsp:directive.page import= "com.liferay.portal.kernel.dao.orm.DynamicQuery"/>
<jsp:directive.page import= "com.alepo.product.ase.model.Bills"/>
<jsp:directive.page import= "com.alepo.product.ase.service.BillsSectionsLocalServiceUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.model.BillsSections"/>
<jsp:directive.page import= "com.alepo.product.ase.service.BillsLocalServiceUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import= "com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page import="com.alepo.product.ase.service.PlanLocalServiceUtil"/>

<%
    PortletURL renderURL2 = renderResponse.createRenderURL();
    String recId = (String) request.getAttribute("recId");
    renderURL2.setParameter("recId", request.getAttribute("recId").toString());
    Bills record = null;
    float billTotal = 0;
    int userIndex = 0;
    DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(BillsSections.class).add(
            PropertyFactoryUtil.forName("primaryKey.billIndex").eq(new Integer(recId))).add(PropertyFactoryUtil.forName("type").ne(7));
    List<Object> billSectionList = BillsSectionsLocalServiceUtil.dynamicQuery(dynamicQuery);
    Bills billList = BillsLocalServiceUtil.getBills(new Long(recId));
    String startDate = "", endDate = "", userId = "", productName = "";
    startDate = billList.getBillStartDate().toString();
    endDate = billList.getBillEndDate().toString();
    Subscriber userList = null;
    int productIndex = 0;
    DynamicQuery dynamicQuery1 = DynamicQueryFactoryUtil.forClass(BillsSections.class).add(
            PropertyFactoryUtil.forName("primaryKey.billIndex").eq(new Integer(recId))).setProjection(ProjectionFactoryUtil.sum("charge"));
    List<Object> objList = BillsSectionsLocalServiceUtil.dynamicQuery(dynamicQuery1);
    float sumValue = ((Float) objList.get(0));
%>
<form id="fm" name="<portlet:namespace/>fm" action="<%=actionURL%>"  method="POST">
	<center>
	<table class="taglib-search-iterator" style="width: 50%" border="1">

					<alepo-core:tr>
						<alepo-core:td>
							<liferay-ui:message key="INVOICE_NUMBER" />
						</alepo-core:td>
						<alepo-core:td>
							<label for="<portlet:namespace/>invoiceNumber"><%=billList.getBillIndex()%></label>
						</alepo-core:td>
					</alepo-core:tr>
					<%
					    userIndex = billList.getUserIndex();
					    userList = SubscriberLocalServiceUtil.getSubscriber(new Long(userIndex));
					    userId = userList.getSubscriberId();
					    productIndex = userList.getProductIndex();
					%>
					<alepo-core:tr>
						<alepo-core:td>
							<liferay-ui:message key="NAME" />
						</alepo-core:td>
						<alepo-core:td>
							<label for="<portlet:namespace/>userId"><%=userId%></label>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td>
							<liferay-ui:message key="START_DATE_VIEWINVOICE" />
						</alepo-core:td>
						<alepo-core:td>
							<label for="<portlet:namespace/>startDate"><%=startDate.split(" ")[0]%></label>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td>
							<liferay-ui:message key="END_DATE" />
						</alepo-core:td>
						<alepo-core:td>
							<label for="<portlet:namespace/>endDate"><%=endDate.split(" ")[0]%></label>
						</alepo-core:td>
					</alepo-core:tr>
					<%
					    Plan objAutoRegAccounts = PlanLocalServiceUtil.getPlan(new Long(productIndex));
					    productName = objAutoRegAccounts.getpl();
					%>
					<alepo-core:tr>
						<alepo-core:td>
							<liferay-ui:message key="PRODUCT_NAME" />
						</alepo-core:td>
						<alepo-core:td>
							<label for="<portlet:namespace/>productName"><%=productName%></label>
						</alepo-core:td>
					</alepo-core:tr>
				</table>
			</center>	
			<br>
				<%
				    List<BillsSections> items = new ArrayList<BillsSections>();
				    Iterator iterator = billSectionList.iterator();
				    while (iterator.hasNext())
				        items.add((BillsSections) iterator.next());
				%>

				<liferay-ui:search-container iteratorURL="<%= renderURL2 %>"
					emptyResultsMessage="Sorry. There are no items to display.">
					<liferay-ui:search-container-results total="<%= items.size() %>"
						results="<%= ListUtil.subList(items, searchContainer.getStart(), searchContainer.getEnd()) %>" />
					<liferay-ui:search-container-row modelVar="item"
						className="com.alepo.product.ase.model.BillsSections">
						<%
						    int glcode = item.getGlCode();
						            Map<String, String> objMap = ConfUtil.getInstance().getKeyValues("[GLCode]", "Message.properties");
						            String glCodeValue = objMap.get(String.valueOf(glcode));
						%>
						<liferay-ui:search-container-column-text name="NUMBER"
							value="<%= String.valueOf(item.getBillSectionIndex())%>" />
						<liferay-ui:search-container-column-text name="ITEM"
							value="<%= glCodeValue%>" />
						<liferay-ui:search-container-column-text name="CHARGE_VIEWINVOICE"
							property="charge" />
						<liferay-ui:search-container-column-text name="REMARK"
							property="remark" />

					</liferay-ui:search-container-row>
					<liferay-ui:search-iterator searchContainer="<%= searchContainer %>" />
				</liferay-ui:search-container>
                <%
                    Map<String, String> objMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
                    String symbol = objMap.get("CurrencySymbol");
                %> 
				<table class="taglib-search-iterator">
					<alepo-core:tr>
						<alepo-core:td width="20%" nowrap="nowrap">
						<b>	<liferay-ui:message key="SUB_TOTAL" /> </b>
						</alepo-core:td>
						<alepo-core:td width="20%"></alepo-core:td>
						<alepo-core:td width="20%">
							<label for="<portlet:namespace/>item">
								$<alepo-core:span currencyFormat="true" ><%=String.valueOf(sumValue)%></alepo-core:span></label>
						</alepo-core:td>
						<alepo-core:td width="20%"></alepo-core:td>
						<alepo-core:td width="20%"></alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td width="20%" nowrap="nowrap">
						<h4><liferay-ui:message key="TOTAL" /></h4>
						</alepo-core:td>
						<alepo-core:td width="20%"></alepo-core:td>
						<alepo-core:td width="20%">
							$<alepo-core:span currencyFormat="true" ><%=String.valueOf(sumValue)%></alepo-core:span>
						</alepo-core:td>
						<alepo-core:td width="20%"></alepo-core:td>
						<alepo-core:td width="20%"></alepo-core:td>
					</alepo-core:tr>

				</table>


		<table class="form-table-nostyle">
		   <alepo-core:tr>
			<alepo-core:td class="form-table-alepo-core:td-nostyle" style="width: 5%;">   <input type="button" value="Print" onClick="var packageheaderWindow = window.open('<portlet:renderURL 
				windowState="<%= LiferayWindowState.POP_UP.toString() %>">
				<portlet:param name="struts_action" value="/ase/viewinvoice_action" />
				<portlet:param name="recId" value="<%=recId%>" />
				<portlet:param name="printCond" value="1" />
				<portlet:param name="CMD" value="preview" />
		 		</portlet:renderURL>','Payment Slip',
			'directories=no, height=640, location=no, menubar=no, resizable=no, scrollbars=no, status=no, toolbar=no, width=680');	 
			packageheaderWindow.focus();"></alepo-core:td>
		 </alepo-core:tr>
		</table>
	</form>
	