<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import= "com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page isELIgnored="false"/>


<%
    Map<String, String> GLCodes = ConfUtil.getInstance().getKeyValues("GLCode", "Message.properties");
    request.setAttribute("GLCodes", GLCodes);
    actionURL.setParameter("struts_action", "/ase/balanceadjustment_action");
    actionURL.setParameter("CMD", "adjustBalance");
    String userId = "userId";
    if (null != request.getParameter("userId"))
    {
        userId = request.getParameter("userId");
    }
    request.setAttribute("userId", userId);
%>

<script type="text/javascript">
    jQuery(document).ready(function() {
         makeAjaxSubmit('alepo-balanceadjustment-fm', true, true);
       
    });
    
    function close(){
    	 Liferay.Popup.close(this);	
    }
    
    function onSuccessExecute(data)	{	
    	oTableMB.fnDraw(true);
    }
</script>
<fieldset>
    <form id="alepo-balanceadjustment-fm"  action="<%=actionURL %>" method="POST">
        <table class="taglib-search-iterator" width="90%">
            <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <alepo-core:message key="USER_ID" />
                    </label>
                </alepo-core:td>
                <alepo-core:td>
                   <c:choose>
  					<c:when test="${userId !='userId'}"> 
                        <b>${userId}</b>
                        <input type="hidden" name="subscriberId" value="<%=userId%>"/>
					</c:when>
					<c:otherwise>
                        <alepo-core:input name="subscriberId" class="userIndex" />
					</c:otherwise>
				  </c:choose>
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <alepo-core:message key="TRANSACTION_TYPE" />
                    </label>
                </alepo-core:td>
                <alepo-core:td>
                    <alepo-core:select  class="alepo-customtag-element" name="transactionType">
                        <option value="Credit">Credit</option>
                        <option value="Debit">Debit</option>
                    </alepo-core:select>
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <alepo-core:message key="AMOUNT" /><font color="red">*</font>
                    </label>
                </alepo-core:td>
                <alepo-core:td>
                    <alepo-core:input type="text" name="amount" class="digits required"/>
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <alepo-core:message key="GL_CODE" />
                    </label>
                </alepo-core:td>
                <alepo-core:td>
                    <alepo-core:select name="glCode" class="chargeGlCode	alepo-customtag-element">
                     <c:set var="creditGLCode" scope="request" value="503"/>
                    	 <c:forEach var="glCode" items="${GLCodes}">
                        	 <option value="${glCode.key}"  <c:out value="${glCode.key  == creditGLCode ? 'selected' : ' '}" />>${glCode.value}</option>
                  		 </c:forEach>
                   </alepo-core:select>
                </alepo-core:td>
            </alepo-core:tr>
            <!--
			this value is inserted it into both remark column of manual billing table and also in operation history table operation  comment column 
			-->
            <alepo-core:tr dependson="description">
                <alepo-core:td><label><alepo-core:message key="Comments"/><font color="red">*</font></label>
                </alepo-core:td>
                <alepo-core:td>
                <textarea name="description" class="required"  maxchars="750"></textarea>
                </alepo-core:td>
            </alepo-core:tr>
        </table>
        <br/>
        <hr/>
        <br/>
        <alepo-core:div class="actions">
            <alepo-core:submit class="save-button" value="Save" languageKey="Save" />
            <input name="reset-button" id="reset-button" type="reset" value='Reset' />
            <alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="Liferay.Popup.close(this);" />
        </alepo-core:div>
    </form>
</fieldset>