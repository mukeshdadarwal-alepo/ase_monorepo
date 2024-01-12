<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/advanced_search.js?t=9"></script>
<script type="text/javascript" language="javascript" >
   jQuery(document).ready(function() {
   	$('[name=queryType]').change(function(){
   		if ($(this).val() =="group"){
   			$('#userIdValue').attr('name', 'table.b.groupname');
   		}
   		else if ($(this).val() =="proxy"){
   			$('#userIdValue').attr('name', 'table.b.domainname');
   		}
   		else if ($(this).val() == "user"){
   			$('#userIdValue').attr('name', 'table.b.userId');
   		}
   	});
   });
   
   
   
</script>
<form id="searchpaymentsHistory">
   <table class="taglib-search-iterator">
      <tr width="90%">
         <td width="36%">
            <table class="taglib-search-iterator">
               <tr>
                  <label>
                     <liferay-ui:message key="USER_ID" />
                  </label>
                  <br/>
                  <select id="userIdCheck" >
                     <option value="eq">Is</option>
                     <option value="sw">StartsWith</option>
                     <option value="ew">EndsWith</option>
                     <option value="like">Contains</option>
                  </select>
                  <input id="userIdValue" class="search" type="text" size="20" name="table.b.UserId" searchCondition="userIdCheck">
               </tr>
               <br/>
               <br/>
               <tr>
                  <label>
                     <liferay-ui:message key="PAYMENT_NUMBER" />
                  </label>
                  <br/>
                  <select id="paymentNumber">
                     <option value="eq">Is</option>
                     <option value="sw">StartsWith</option>
                     <option value="ew">EndsWith</option>
                     <option value="like">Contains</option>
                  </select>
                  <input type="text" class="search" name="table.a.paymentNumber" searchCondition="paymentNumber" size="20">
               </tr>
            </table>
         </td>
         <td width="30%">
            <table class="taglib-search-iterator">
               <tr>
                  <label>
                     <liferay-ui:message key="CUSTOMER_TYPE"  />
                  </label>
                  <br/>
                  <input type="hidden" id="userCategory" style="width: 200px;" value="eq"/>
                  <select class="search" name="table.ud.userCategory" style="width: 200px;" searchCondition="userCategory">
                     <option value="" selected="selected">All</option>
                     <%
                        Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin","", "UserCategory");
                        Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
                        while (itr.hasNext())
                        {
                        	Map.Entry<String, String> e = itr.next();
                        	%>
                     <option value="<%=e.getKey()%>"><%=e.getValue()%></option>
                     <%
                        }
                        %>
                  </select>
               </tr>
               <br/>
               <br/>
               <br/>
               <br/>
            </table>
         </td>
         <td width="36%" valign="top" align="left">
            <table class="taglib-search-iterator">
               <alepo-core:tr>
                 <alepo-core:td>
                     <label>
                        <alepo-core:message key="PAYMENTS_HISTORY" />
                     </label>
                     <br/>
                    <alepo-core:select name="toDateCheck"  style="display: none;">
                        <option value="ge" selected="selected">Greater Than Equals</option>
                     </alepo-core:select>
                     <input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.a.historydate" searchCondition="toDateCheck">
                     <label>
                        <alepo-core:message key="TO_DATE" />
                     </label>
                     <alepo-core:select name="fromDateCheck"  style="display: none;">
                        <option value="le" selected="selected">Less Than Equals</option>
                     </alepo-core:select>
                     <input type="text" class="toDate search sqlDate" readonly="readonly" name="table.a.historydate" searchCondition="fromDateCheck">	
                  </alepo-core:td>
               </alepo-core:tr>
               <alepo-core:tr dependson="PaymentsDate">
                  <alepo-core:td>
                     <label>
                        <alepo-core:message key="PAYMENTS_DATE" />
                     </label>
                     <br/>
                     <alepo-core:select name="toDateCheck"  style="display: none;">
                        <option value="ge" selected="selected">Greater Than Equals</option>
                     </alepo-core:select>
                     <input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.a.createDate" searchCondition="toDateCheck">
                     <label>
                        <alepo-core:message key="TO_DATE" />
                     </label>
                     <alepo-core:select name="fromDateCheck"  style="display: none;">
                        <option value="le" selected="selected">Less Than Equals</option>
                     </alepo-core:select>
                     <input type="text" class="toDate search sqlDate" readonly="readonly" name="table.a.createDate" searchCondition="fromDateCheck">	
                  </alepo-core:td>
               </alepo-core:tr>
            </table>
         </td>
      </tr>
   </table>
   <br/>
   <hr>
   <br/>
   <input id="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTablePaymentsHistory, 'searchpaymentsHistory');"/>
   <input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTablePaymentsHistory, 'searchpaymentsHistory'); doSearch(oTablePaymentsHistory, 'searchpaymentsHistory');"/>				
   <input class="hide-search" type="button" onclick="hideSearch('#searchpaymentsHistory','#alepo-paymentshistory-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
</form>