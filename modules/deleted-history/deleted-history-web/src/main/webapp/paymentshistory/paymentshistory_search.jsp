
<%@ include file="../init.jsp" %>

<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/advanced_search.js?t=9"></script>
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
<div class="card">
   <h4 class="alepo-card-header generic-text-color">USER_ID</h4>
   <div class="alepo-card-body">
      <div class="row px-4 taglib-search-iterator">
         <div class="col-md-6 pb-2">
            <div class="row taglib-search-iterator">
               <div class="col-md-6 pb-2">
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
               </div>
               <br/>
               <br/>
               <div class="col-md-6 pb-2">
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
               </div>
            </div>
         </div>
         <div class="col-md-6 pb-2">
            <div class="row taglib-search-iterator">
               <div class="col-md-6 pb-2">
                  <label>
                     <liferay-ui:message key="CUSTOMER_TYPE"  />
                  </label>
                  <br/>
                  <input type="hidden" id="userCategory" value="eq"/>
                  <select class="search" name="table.ud.userCategory">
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
               </div>
               <br/>
               <br/>
               <br/>
               <br/>
            </div>
         </div>
         <div class="col-md-6 pb-2">
            <div class="row taglib-search-iterator">
               <alepo-core:div class="col-md-6 pb-2">
                 <alepo-core:div class="row">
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
                  </alepo-core:div>
               </alepo-core:div>
               <alepo-core:div class="col-md-6 pb-2" dependson="PaymentsDate">
                  <alepo-core:div class="row">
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
                  </alepo-core:div>
               </alepo-core:div>
            </div>
         </div>
      </div>
      <br/>
      <hr>
      <br/>
      <div class="actions alepo-card-footer p-3 mx-2">
         <input id="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTablePaymentsHistory, 'searchpaymentsHistory');"/>
         <input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTablePaymentsHistory, 'searchpaymentsHistory'); doSearch(oTablePaymentsHistory, 'searchpaymentsHistory');"/>				
         <input class="hide-search" type="button" onclick="hideSearch('#searchpaymentsHistory','#alepo-paymentshistory-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
      </div>
   </div>
</div>