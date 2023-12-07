<jsp:directive.page isELIgnored="false" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="java.util.Map.Entry" />
<jsp:directive.page import="com.alepo.product.ase.model.TaxTypes" />
<jsp:directive.page import="com.alepo.product.ase.service.TaxTypesLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.model.TaxTypesExtended" />
<jsp:directive.page import="com.alepo.product.ase.service.TaxTypesExtendedLocalServiceUtil" />
<jsp:directive.page import="com.liferay.portal.model.Region" />
<jsp:directive.page import="com.liferay.portal.service.RegionServiceUtil" />

<%
    String mode = request.getParameter("CMD");
    TaxTypes resultSet = null;
	TaxTypesExtended extended = null;
    if (mode.equals("edit"))
    {
        String recId = (String) request.getParameter("recId");
        resultSet = TaxTypesLocalServiceUtil.getTaxTypes(Long.parseLong(recId));
		extended = TaxTypesExtendedLocalServiceUtil.findByTaxTypeIndex(Long.parseLong(recId));
    }
    request.setAttribute("taxTypes", resultSet);
	request.setAttribute("extended", extended);
    Map<String, String> regionMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    request.setAttribute("stateName", regionMap);
    List<Region> regions = RegionServiceUtil.getRegions();
    request.setAttribute("regions", regions);
    Map<String, String> GLCodes = ConfUtil.getInstance().getKeyValues("[GLCode]", "Message.properties");
    request.setAttribute("GLCodes", GLCodes);
	request.setAttribute("fromInventorySales", request.getParameter("fromInventorySales"));

	Integer taxSlabNumber = Integer.valueOf(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "TaxSlabs"));
	if(taxSlabNumber < 1) {
		taxSlabNumber = 3;
	}
	else if(taxSlabNumber > 10) {
		taxSlabNumber = 10;
	}
%>

<script src="${pageContext.request.contextPath}/html/js/taxtypes.js?"></script>

<script>

	$(document).ready(function(){
		diplayTaxSlabs();
	});

	function diplayTaxSlabs() {
		var onediv = document.getElementById("taxonediv");
		var twodiv = document.getElementById("taxtwodiv");
		var threediv = document.getElementById("taxthreediv");
		var fourdiv = document.getElementById("taxfourdiv");
		var fivediv = document.getElementById("taxfivediv");
		var sixdiv = document.getElementById("taxsixdiv");
		var sevendiv = document.getElementById("taxsevendiv");
		var eightdiv = document.getElementById("taxeightdiv");
		var ninediv = document.getElementById("taxninediv");
		var tendiv = document.getElementById("taxtendiv");

		const elementArray = [onediv, twodiv, threediv, fourdiv, fivediv, sixdiv, sevendiv, eightdiv, ninediv, tendiv];
		var mode = "<%=mode%>";
		var taxSlabNos = <%=taxSlabNumber%>;
		if(mode == "form") {
			for(let i = taxSlabNos; i < 10; i++) {
				elementArray[i].style.display = "none";
			}
		} else if(mode == "edit") {
			for(let i = taxSlabNos; i < 10; i++) {
				elementArray[i].style.display = "none";
			}
			<%
				if(resultSet != null) {
					if(resultSet.getTaxOneRate() != 0) {
						%>elementArray[0].style.display = "block";<%
					}
					if(resultSet.getTaxTwoRate() != 0) {
						%>elementArray[1].style.display = "block";<%
					}
					if(resultSet.getTaxThreeRate() != 0) {
						%>elementArray[2].style.display = "block";<%
					}
				}
				if(extended != null) {
					if(extended.getTaxFourRate() != 0) {
						%>elementArray[3].style.display = "block";<%
					}
					if(extended.getTaxFiveRate() != 0) {
						%>elementArray[4].style.display = "block";<%
					}
					if(extended.getTaxSixRate() != 0) {
						%>elementArray[5].style.display = "block";<%
					}
					if(extended.getTaxSevenRate() != 0) {
						%>elementArray[6].style.display = "block";<%
					}
					if(extended.getTaxEightRate() != 0) {
						%>elementArray[7].style.display = "block";<%
					}
					if(extended.getTaxNineRate() != 0) {
						%>elementArray[8].style.display = "block";<%
					}
					if(extended.getTaxTenRate() != 0) {
						%>elementArray[9].style.display = "block";<%
					}
				}
			%>
		}
	}

	function validate() {
		var title1 = $('#taxOneDesc').val();
		var title2 = $('#taxTwoDesc').val();
		var title3 = $('#taxThreeDesc').val();

		var result1 = isEquals(title1, title2);
		var result2 = isEquals(title2, title3);
		var result3 = isEquals(title1, title3);
		
		var result = result1 || result2 || result3;
		
		if (result === true) {
			alert("First Tax, Second Tax & Third Tax's title should be different from each other.");
			return false;
		}
		return true;
	}
	
	function isEquals(str1, str2) {
		if (isEmpty(str1) && isEmpty(str2)) {
			return false;
		}
		var result = new String(str1).valueOf() == new String(str2).valueOf();
		return result;		
	}
	
	function isEmpty(str) {
		return (!str || str.length === 0);
	}

</script>

<style type="text/css">

.alepo-block
{
background-color:#EFEFEF;
padding-bottom:15px;
width:100%
}

</style>

<c:choose>

    <c:when test="${param.CMD == 'form'}">

        <portlet:actionURL var="actionURLajx">
            <portlet:param name="struts_action" value="/ase/taxtypes_action" />
            <portlet:param name="CMD" value="addTaxTypes" />
            <portlet:param name="ENTITY" value="com.alepo.product.ase.model.TaxTypes" />
            <portlet:param name="generatePrimaryKey" value="true" />
        </portlet:actionURL>

    </c:when>

    <c:when test="${param.CMD == 'edit'}">

        <portlet:actionURL var="actionEditURLajx">
            <portlet:param name="struts_action" value="/ase/taxtypes_action" />
            <portlet:param name="CMD" value="updateTaxTypes" />
            <portlet:param name="ENTITY" value="com.alepo.product.ase.model.TaxTypes" />
            <portlet:param name="recId" value="${taxTypes.taxTypeIndex}" />
        </portlet:actionURL>

    </c:when>

</c:choose>

<portlet:renderURL var="renderURLajx">
	<portlet:param name="struts_action" value="/ase/taxtypes_action"/>
	<portlet:param name="CMD" value="mode"/>
	<portlet:param name="AJAX_CMD" value="duplicatecheck"/>
	<portlet:param name="recId" value="recId"/>
</portlet:renderURL>

<script type="text/javascript">
	function goInventoryConfigListPage()
	{
		
		location.href='inventory-sales-config';
	}
</script>

<form id="alepo-taxtypes-fm" name="fm" action="${param.CMD == 'form' ? actionURLajx : actionEditURLajx }" method="POST">
 
<fieldset>
    <legend>
        <alepo-core:message key="TAX_TYPES" />
    </legend>
    <alepo-core:div class="colapse-section">
		<table class="taglib-search-iterator" width="width90px">
			<alepo-core:tr>	
				<alepo-core:td>
                    <table class="taglib-search-iterator" width="width10px">
                        <alepo-core:tr dependson="name" >
                            <c:choose>
                                <c:when test="${param.CMD == 'form'}">
                                    <alepo-core:td width="23%">
                                        <label>
                                            <alepo-core:message key="TAX_TYPE_NAME" dependson="name" />
                                        </label>             
									</alepo-core:td>
									<alepo-core:td>
                                        <alepo-core:input type="text" maxlength="32" name="name" />
                                        <alepo-core:div id="name">
										</alepo-core:div>
                                    </alepo-core:td>
                                </c:when>
                                <c:when test="${param.CMD == 'edit'}">
                                    <alepo-core:td width="23%">
                                        <input type="hidden" name="taxTypeIndex" value="${param.recId}" />
                                        <label>
                                            <alepo-core:message key="TAX_TYPE_NAME" />
                                        </label>       
									</alepo-core:td>
									<alepo-core:td>
                                        <alepo-core:input type="text" maxlength="32" name="name" value="${taxTypes.name}" />
                                    </alepo-core:td>
                                </c:when>
                            </c:choose>
                        </alepo-core:tr>
                    </table>
                </alepo-core:td>
                <alepo-core:td>
                    <table class="taglib-search-iterator" width="width10px">
                         <alepo-core:tr dependson="state">
                            <c:choose>
                                <c:when test="${param.CMD == 'form'}">
                                    <alepo-core:td width="23%">
                                        <label>
                                            <alepo-core:message key="STATE" />
                                        </label>
									</alepo-core:td>
									<alepo-core:td>
                                        <alepo-core:select name="state" >
                                            <c:forEach var="region" items="${regions}">
                                                <option value="${region.regionId}">${region.name}</option>
                                            </c:forEach>
                                        </alepo-core:select>
                                    </alepo-core:td>
                                </c:when>
                                <c:when test="${param.CMD == 'edit'}">
                                    <alepo-core:td width="23%">
                                        <label>
                                            <alepo-core:message key="STATE" />
                                        </label>  
									</alepo-core:td>
									<alepo-core:td>
                                        <alepo-core:select name="state" >
                                            <c:set var="state" scope="request" value="${taxTypes.state}" />
                                            <c:forEach var="region" items="${regions}">
                                                <option value=${region.regionId} <c:out value="${region.regionId  == state ? 'selected' : ' '}" /> >${region.name}
                                                </option>
                                            </c:forEach>
                                        </alepo-core:select>
                                    </alepo-core:td>
                                </c:when>
                            </c:choose>
                        </alepo-core:tr>
                    </table>
                </alepo-core:td>
				<alepo-core:td>
                    <table class="taglib-search-iterator" width="width10px">
                    <alepo-core:tr dependson="inclusive" >
						 <alepo-core:td width="23%">
							<label>
								<alepo-core:message key="TAX_INCLUSIVE" dependson="inclusive" />
							</label>             
						</alepo-core:td>  
						<alepo-core:td>
							<alepo-core:check name="inclusive" dependson="inclusive" checked="${taxTypes.inclusive}" id="inclusive"/>
						</alepo-core:td> 
                    </alepo-core:tr>
                    </table>
                </alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxonediv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_ONE" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxOneRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxOneRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxOneRate" min="0" max="100" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxOneRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<br/>
												<alepo-core:input type="text" name="taxOneRate" min="0" max="100" value="${taxTypes.taxOneRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxOneGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxOneGlCode">
													<c:forEach var="glCode" items="${GLCodes}">
														<option value="${glCode.key}" ${glCode.key==522 ? 'selected' : ' '}>${glCode.value}</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxOneGlCode">
													<c:set var="glcode" scope="request" value="${taxTypes.taxOneGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxOneDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxOneDesc" name="taxOneDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxOneDesc" name="taxOneDesc" maxlength="512" value="${taxTypes.taxOneDesc}"/>
											</alepo-core:td>
											
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxOneApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxOneApplyState" dependson="taxOneApplyState" checked="${taxTypes.taxOneApplyState}" id="taxOneApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>
                </alepo-core:td>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxtwodiv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_TWO" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxTwoRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxTwoRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxTwoRate" class="number" min="0" max="100" /><b>(%)	
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxTwoRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxTwoRate" min="0" max="100" value="${taxTypes.taxTwoRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxTwoGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxTwoGlCode">
													<c:forEach var="GLCode" items="${GLCodes}">
														<option value="${GLCode.key}" ${GLCode.key==523 ? 'selected' : ' '}>${GLCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxTwoGlCode">
													<c:set var="glcode" scope="request" value="${taxTypes.taxTwoGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxTwoDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxTwoDesc" name="taxTwoDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxTwoDesc" name="taxTwoDesc" maxlength="512" value="${taxTypes.taxTwoDesc}"/>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxTwoApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxTwoApplyState" dependson="taxTwoApplyState" checked="${taxTypes.taxTwoApplyState}" id="taxTwoApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>	
                </alepo-core:td>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxthreediv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_THREE" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxThreeRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxThreeRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxThreeRate" min="0" max="100" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxThreeRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input name="taxThreeRate" min="0" max="100" value="${taxTypes.taxThreeRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxThreeGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxThreeGlCode">
													<c:forEach var="GLCode" items="${GLCodes}">
														<option value="${GLCode.key }" ${(524==GLCode.key)? "selected" : " " }>${GLCode.value }</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxThreeGlCode">
													<c:set var="glcode" scope="request" value="${taxTypes.taxThreeGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxThreeDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxThreeDesc" name="taxThreeDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxThreeDesc" name="taxThreeDesc" maxlength="512" value="${taxTypes.taxThreeDesc}"/>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxThreeApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxThreeApplyState" dependson="taxThreeApplyState" checked="${taxTypes.taxThreeApplyState}" id="taxThreeApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>	
                </alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxfourdiv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_FOUR" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxFourRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxFourRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxFourRate" min="0" max="100" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxFourRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<br/>
												<alepo-core:input type="text" name="taxFourRate" min="0" max="100" value="${extended.taxFourRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxFourGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxFourGlCode">
													<c:forEach var="glCode" items="${GLCodes}">
														<option value="${glCode.key}" ${glCode.key==522 ? 'selected' : ' '}>${glCode.value}</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxFourGlCode">
													<c:set var="glcode" scope="request" value="${extended.taxFourGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxFourDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxFourDesc" name="taxFourDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxFourDesc" name="taxFourDesc" maxlength="512" value="${extended.taxFourDesc}"/>
											</alepo-core:td>
											
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxFourApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxFourApplyState" dependson="taxFourApplyState" checked="${extended.taxFourApplyState}" id="taxFourApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>
                </alepo-core:td>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxfivediv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_FIVE" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxFiveRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxFiveRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxFiveRate" class="number" min="0" max="100" /><b>(%)	
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxFiveRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxFiveRate" min="0" max="100" value="${extended.taxFiveRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxFiveGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxFiveGlCode">
													<c:forEach var="GLCode" items="${GLCodes}">
														<option value="${GLCode.key}" ${GLCode.key==523 ? 'selected' : ' '}>${GLCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxFiveGlCode">
													<c:set var="glcode" scope="request" value="${extended.taxFiveGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxFiveDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxFiveDesc" name="taxFiveDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxFiveDesc" name="taxFiveDesc" maxlength="512" value="${extended.taxFiveDesc}"/>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxFiveApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxFiveApplyState" dependson="taxFiveApplyState" checked="${extended.taxFiveApplyState}" id="taxFiveApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>	
                </alepo-core:td>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxsixdiv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_SIX" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxSixRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxSixRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxSixRate" min="0" max="100" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxSixRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input name="taxSixRate" min="0" max="100" value="${extended.taxSixRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxSixGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxSixGlCode">
													<c:forEach var="GLCode" items="${GLCodes}">
														<option value="${GLCode.key }" ${(524==GLCode.key)? "selected" : " " }>${GLCode.value }</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxSixGlCode">
													<c:set var="glcode" scope="request" value="${extended.taxSixGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxSixDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxSixDesc" name="taxSixDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxSixDesc" name="taxSixDesc" maxlength="512" value="${extended.taxSixDesc}"/>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxSixApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxSixApplyState" dependson="taxSixApplyState" checked="${extended.taxSixApplyState}" id="taxSixApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>	
                </alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxsevendiv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_SEVEN" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxSevenRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxSevenRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxSevenRate" min="0" max="100" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxSevenRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<br/>
												<alepo-core:input type="text" name="taxSevenRate" min="0" max="100" value="${extended.taxSevenRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxSevenGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxSevenGlCode">
													<c:forEach var="glCode" items="${GLCodes}">
														<option value="${glCode.key}" ${glCode.key==522 ? 'selected' : ' '}>${glCode.value}</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxSevenGlCode">
													<c:set var="glcode" scope="request" value="${extended.taxSevenGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxSevenDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxSevenDesc" name="taxSevenDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxSevenDesc" name="taxSevenDesc" maxlength="512" value="${extended.taxSevenDesc}"/>
											</alepo-core:td>
											
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxSevenApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxSevenApplyState" dependson="taxSevenApplyState" checked="${extended.taxSevenApplyState}" id="taxSevenApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>
                </alepo-core:td>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxeightdiv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_EIGHT" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxEightRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxEightRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxEightRate" class="number" min="0" max="100" /><b>(%)	
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxEightRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxEightRate" min="0" max="100" value="${extended.taxEightRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxEightGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxEightGlCode">
													<c:forEach var="GLCode" items="${GLCodes}">
														<option value="${GLCode.key}" ${GLCode.key==523 ? 'selected' : ' '}>${GLCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxEightGlCode">
													<c:set var="glcode" scope="request" value="${extended.taxEightGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxEightDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxEightDesc" name="taxEightDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxEightDesc" name="taxEightDesc" maxlength="512" value="${extended.taxEightDesc}"/>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxEightApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxEightApplyState" dependson="taxEightApplyState" checked="${extended.taxEightApplyState}" id="taxEightApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>	
                </alepo-core:td>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxninediv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_NINE" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxNineRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxNineRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxNineRate" min="0" max="100" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxNineRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input name="taxNineRate" min="0" max="100" value="${extended.taxNineRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxNineGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxNineGlCode">
													<c:forEach var="GLCode" items="${GLCodes}">
														<option value="${GLCode.key }" ${(524==GLCode.key)? "selected" : " " }>${GLCode.value }</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxNineGlCode">
													<c:set var="glcode" scope="request" value="${extended.taxNineGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxNineDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxNineDesc" name="taxNineDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxNineDesc" name="taxNineDesc" maxlength="512" value="${extended.taxNineDesc}"/>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxNineApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxNineApplyState" dependson="taxNineApplyState" checked="${extended.taxNineApplyState}" id="taxNineApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>	
                </alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
					<alepo-core:div class=" alepo-block" id="taxtendiv">
						<fieldset>
							<legend>
								<alepo-core:message key="TAX_TEN" />
							</legend>
							<table class="taglib-search-iterator" width="width30px">
								<alepo-core:tr dependson="taxTenRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxTenRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" name="taxTenRate" min="0" max="100" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxTenRate" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<br/>
												<alepo-core:input type="text" name="taxTenRate" min="0" max="100" value="${extended.taxTenRate}" class="number" /><b>(%)
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxTenGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxTenGlCode">
													<c:forEach var="glCode" items="${GLCodes}">
														<option value="${glCode.key}" ${glCode.key==522 ? 'selected' : ' '}>${glCode.value}</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:select name="taxTenGlCode">
													<c:set var="glcode" scope="request" value="${extended.taxTenGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
														</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:td>
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxTenDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxTenDesc" name="taxTenDesc" maxlength="512" />
											</alepo-core:td>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:td width="20%">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:td>
											<alepo-core:td width="80%">
												<alepo-core:input type="text" id="taxTenDesc" name="taxTenDesc" maxlength="512" value="${extended.taxTenDesc}"/>
											</alepo-core:td>
											
										</c:when>
									</c:choose>
								</alepo-core:tr>
								<alepo-core:tr dependson="taxTenApplyState">
									<alepo-core:td width="20%">
										<label style="float: left">
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="80%">
										<alepo-core:check name="taxTenApplyState" dependson="taxTenApplyState" checked="${extended.taxTenApplyState}" id="taxTenApplyState"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</alepo-core:div>
                </alepo-core:td>
			</alepo-core:tr>
		</table>
        <br/>
        <hr/>
        <br/>
        <alepo-core:div class="actions">
            <c:choose>
                <c:when test="${param.CMD == 'form'}">
                    <alepo-core:submit id="save-button" languageKey="Save" onClick="return validate()" dependson="save" />
                    <input name="reset-button" id="reset-button" type="reset" />
					<alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="oTableTaxPolicy_cancelPage()" />
                </c:when>
                <c:when test="${param.CMD == 'edit'}">
                    <alepo-core:submit id="update-button" onClick="return validate()" languageKey="UPDATE" dependson="update" />
                    <input name="reset-button" id="reset-button" type="reset" />
                    <c:choose>
						<c:when test="${fromInventorySales == 'true'}">
							<alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="goInventoryConfigListPage()" />
						</c:when>
						<c:otherwise>
							<alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="oTableTaxPolicy_cancelPage()" />
						</c:otherwise>
					 </c:choose>
                </c:when>
            </c:choose>
        </alepo-core:div>
    </alepo-core:div>
</fieldset>

</form>

</table>
</fieldset>
<input type="hidden" name="taxTypeIndex" value="${taxTypes.taxTypeIndex}" />

</form>