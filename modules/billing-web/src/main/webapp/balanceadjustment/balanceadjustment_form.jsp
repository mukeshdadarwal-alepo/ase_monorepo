<jsp:directive.include file="../init.jsp" />
<%
    Map<String, String> GLCodes = ConfUtil.getInstance().getKeyValues("GLCode", "Message.properties");
    request.setAttribute("GLCodes", GLCodes);
	actionURL.setParameter("ENTITY", ManualBilling.class.getName());	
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
    	parent.oTableMB.draw(true);
    }
</script>
<alepo-core:div class="container-fluid">    
    <form id="alepo-balanceadjustment-fm"  action="<%=actionURL %>" method="POST">
        <div class="taglib-search-iterator row px-4">
        	<alepo-core:div class="col-md-12 pb-2 px-0">
	            <alepo-core:div class="row">
	                <alepo-core:div class="col-3">
	                    <label>
	                        <alepo-core:message key="USER_ID" />
	                    </label>
	                </alepo-core:div>
	                <alepo-core:div class="col-3">
	                   <c:choose>
	  					<c:when test="${userId !='userId'}"> 
	                        <b>${userId}</b>
	                        <input type="hidden" name="subscriberId" value="<%=userId%>"/>
						</c:when>
						<c:otherwise>
	                        <alepo-core:input name="subscriberId" class="userIndex w-100" />
						</c:otherwise>
					  </c:choose>
	                </alepo-core:div>
	            </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label>
                        <alepo-core:message key="TRANSACTION_TYPE" />
                    </label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:select  class=" w-100 alepo-customtag-element" name="transactionType">
                        <option value="Credit">Credit</option>
                        <option value="Debit">Debit</option>
                    </alepo-core:select>
                </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label>
                        <alepo-core:message key="AMOUNT" /><font color="red">*</font>
                    </label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:input type="text" name="amount" class=" w-100 number required" oninput="validateDecimalInput(event)"/>
                </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label>
                        <alepo-core:message key="GL_CODE" />
                    </label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:select name="glCode" class=" w-100 chargeGlCode	alepo-customtag-element">
                     <c:set var="creditGLCode" scope="request" value="503"/>
                    	 <c:forEach var="glCode" items="${GLCodes}">
                        	 <option value="${glCode.key}"  <c:out value="${glCode.key  == creditGLCode ? 'selected' : ' '}" />>${glCode.value}</option>
                  		 </c:forEach>
                   </alepo-core:select>
                </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2" dependson="description">
                <alepo-core:div class="row"><label><alepo-core:message key="Comments"/><font color="red">*</font></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                <textarea name="description" class=" w-100 required"  maxchars="750"></textarea>
                </alepo-core:div>
            </alepo-core:div>
        </div>
        <alepo-core:div class="actions alepo-card-footer mx-2">
            <alepo-core:submit class="save-button" value="Save" languageKey="Save"  iconClass="fa-solid fa-floppy-disk btn-icon"/>
            <button name="reset-button" id="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
            </button>
            <alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="Liferay.Popup.close(this);" iconClass="fa-solid fa-xmark btn-outline-icon"/>
        </alepo-core:div>
        <alepo-core:div class="row">
        	<label class="text-wrap small mb-3"><alepo-core:message key="BALANCE_ADJUSTMENT_PAGE_DESCRIPTION"/></label>
        </alepo-core:div>
    </form>
</alepo-core:div>