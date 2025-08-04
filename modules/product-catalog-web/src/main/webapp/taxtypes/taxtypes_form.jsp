<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>
<%@page import="com.liferay.portal.kernel.util.PropsUtil"%>
<%@ include file="../init.jsp" %>

<script src="${pageContext.request.contextPath}/js/taxtypes.js?"></script>


<%
	final String EDIT_MODE = "edit";
    String mode = request.getParameter("CMD");
    TaxTypes resultSet = null;
	TaxTypesExtended extended = null;
	String recId = "";
    if (mode.equals(EDIT_MODE))
    {
        recId = (String) request.getParameter("recId");
        resultSet = TaxTypesLocalServiceUtil.getTaxTypes(Long.parseLong(recId));
		extended = TaxTypesExtendedLocalServiceUtil.findByTaxTypeIndex(Long.parseLong(recId));
    }
    request.setAttribute("taxTypes", resultSet);
	request.setAttribute("extended", extended);
    Map<String, String> regionMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    request.setAttribute("stateName", regionMap);

    // Check if it's legacy or multitenant mode
    boolean legacyEnabled = GetterUtil.getBoolean(PropsUtil.get("legacy.application"), true);
    List<Region> regions = new ArrayList<Region>();

    if (legacyEnabled) {
        // Legacy mode: Get all regions globally (not just US)
        regions = RegionServiceUtil.getRegions();
    } else {
        // Multitenant mode: Get current company ID to avoid cross-tenant data
        long currentCompanyId = CompanyThreadLocal.getCompanyId();

        // Get US country for the current company
        Country country = CountryLocalServiceUtil.getCountryByA2(currentCompanyId, "US");

        // Get regions for the US country - this will be properly filtered by company
        if (country != null) {
            // Use the regions that belong to this specific country instance
            regions = RegionServiceUtil.getRegions(country.getCountryId());
        }
    }

    // Deduplicate regions by name to handle any duplicate entries
    Map<String, Region> uniqueRegions = new TreeMap<String, Region>(String.CASE_INSENSITIVE_ORDER);
    for (Region r : regions) {
        if (!uniqueRegions.containsKey(r.getName())) {
            uniqueRegions.put(r.getName(), r);
        }
    }

    // Convert back to list
    regions = new ArrayList<Region>(uniqueRegions.values());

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

<script>

	$(document).ready(function(){
		diplayTaxSlabs();
	    var taxIndex = "<%= recId %>";
	    if(taxIndex > 0){
			$('.tax').each(function() {
		        if(parseFloat($(this).val()) <= 0.0) {
		            $(this).val('');
		        }
		    });
	    }

		// Handle external tax service checkbox
		function toggleTaxServiceFields() {
			if($('#enableExternalTax').is(':checked')) {
				$('#internalTaxServiceDiv').hide();
				$('#stateFieldContainer').hide(); // Hide state field container using ID
				$('#taxInclusiveDiv').removeClass('pt-2').addClass('pt-4');
				$('#taxInclusiveRow').addClass('pt-1');
				
				// Disable all form elements inside the internal tax service div and state field
				$('#internalTaxServiceDiv input, #internalTaxServiceDiv select, #internalTaxServiceDiv :checkbox').prop('disabled', true);
			} else {
				$('#internalTaxServiceDiv').show();
				$('#stateFieldContainer').show(); // Show state field container using ID
				$('#taxInclusiveDiv').removeClass('pt-4').addClass('pt-2'); // Change padding class
				$('#taxInclusiveRow').removeClass('pt-1');
				
				// Re-enable all form elements inside the internal tax service div and state field
				$('#internalTaxServiceDiv input, #internalTaxServiceDiv select, #internalTaxServiceDiv :checkbox').prop('disabled', false);
			}
		}

		// Initial state on page load
		toggleTaxServiceFields();

		// Handle checkbox change
		$('#enableExternalTax').on('change', function() {
			toggleTaxServiceFields();
		});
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

	function validateTitles() {		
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
<c:choose>

    <c:when test="${param.CMD == 'form'}">

        <portlet:actionURL var="actionURLajx"> 
            <portlet:param name="CMD" value="addTaxTypes" />
            <portlet:param name="ENTITY" value="com.alepo.se.crm.pc.model.TaxTypes" />
            <portlet:param name="generatePrimaryKey" value="true" />
        </portlet:actionURL>

    </c:when>

    <c:when test="${param.CMD == 'edit'}">

        <portlet:actionURL var="actionEditURLajx">
            <portlet:param name="CMD" value="updateTaxTypes" />
            <portlet:param name="ENTITY" value="com.alepo.se.crm.pc.model.TaxTypes" />
            <portlet:param name="recId" value="${taxTypes.taxTypeIndex}" />
        </portlet:actionURL>

    </c:when>

</c:choose>

<portlet:renderURL var="renderURLajx">
	<portlet:param name="mvcPath" value="/taxtypes/taxtypes_form.jsp"/>
	<portlet:param name="CMD" value="mode"/>
	<portlet:param name="AJAX_CMD" value="duplicatecheck"/>
	<portlet:param name="recId" value="recId"/>
</portlet:renderURL>

<script type="text/javascript">
	function goInventoryConfigListPage()
	{
		
		location.href='inventory-sales-config';
	}
function renderStringUrl(){
	var returnurl = location.href='<%=renderURL.toString()%>';
	return returnurl;
}
</script>

<alepo-core:div class="card">
<form id="alepo-taxtypes-fm" name="fm" action="${param.CMD == 'form' ? actionURLajx : actionEditURLajx }" method="POST">
  <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="TAX_TYPES" /></h4><br/>
    <alepo-core:div class="colapse-section">
				<alepo-core:div class="row px-5 taglib-search-iterator">
				        <alepo-core:div class="col-md-6 pb-2" dependson="name">
				            <c:choose>
				                <c:when test="${param.CMD == 'form'}">
				                    <alepo-core:div class="row">
				                        <label>
				                            <alepo-core:message key="TAX_TYPE_NAME" dependson="name" />
				                        </label>
				                    </alepo-core:div>
				                    <alepo-core:div class="row">
				                        <alepo-core:input type="text" maxlength="32" name="name" />
				                        <alepo-core:div id="name"></alepo-core:div>
				                    </alepo-core:div>
				                </c:when>
				                <c:when test="${param.CMD == 'edit'}">
				                    <alepo-core:div class="row">
				                        <input type="hidden" name="taxTypeIndex" value="${param.recId}" />
				                        <label>
				                            <alepo-core:message key="TAX_TYPE_NAME" />
				                        </label>
				                    </alepo-core:div>
				                    <alepo-core:div class="row">
				                        <alepo-core:input type="text" maxlength="32" name="name" value="${taxTypes.name}" />
				                    </alepo-core:div>
				                </c:when>
				            </c:choose>
				        </alepo-core:div>
				        
				        <alepo-core:div class="col-md-6 pb-2" dependson="state" id="stateFieldContainer">
				            <c:choose>
				                <c:when test="${param.CMD == 'form'}">
				                    <alepo-core:div class="row">
				                        <label>
				                            <alepo-core:message key="STATE" />
				                        </label>
				                    </alepo-core:div>
				                    <alepo-core:div class="row">
				                        <alepo-core:select name="state">
				                            <c:forEach var="region" items="${regions}">
				                                <option value="${region.regionId}">${region.name}</option>
				                            </c:forEach>
				                        </alepo-core:select>
				                    </alepo-core:div>
				                </c:when>
				                <c:when test="${param.CMD == 'edit'}">
				                    <alepo-core:div class="row">
				                        <label>
				                            <alepo-core:message key="STATE" />
				                        </label>
				                    </alepo-core:div>
				                    <alepo-core:div class="row">
				                        <alepo-core:select name="state">
				                            <c:set var="state" scope="request" value="${taxTypes.state}" />
				                            <c:forEach var="region" items="${regions}">
				                                <option value="${region.regionId}" <c:if test="${region.regionId == state}">selected</c:if>>${region.name}</option>
				                            </c:forEach>
				                        </alepo-core:select>
				                    </alepo-core:div>
				                </c:when>
				            </c:choose>
				        </alepo-core:div>

						<alepo-core:div class="col-md-6 pt-2" dependson="inclusive" id="taxInclusiveDiv">
								<alepo-core:div class="row px-1" id="taxInclusiveRow">
									<alepo-core:check name="inclusive" dependson="inclusive" checked="${taxTypes.inclusive}" id="inclusive"/>
									<label><alepo-core:message key="TAX_INCLUSIVE" dependson="inclusive" /></label>
								</alepo-core:div>         
						</alepo-core:div>

						<alepo-core:div class="col-md-6 pt-2" dependson="enableExternalTax" id="enableExternalTaxDiv">
								<alepo-core:div class="row px-1">
									<alepo-core:check name="useExternalTaxService" checked="${taxTypes.useExternalTaxService}" id="enableExternalTax"/>
									<label><alepo-core:message key="ENABLE_EXTERNAL_TAX"/></label>
								</alepo-core:div>         
						</alepo-core:div>
						
				</alepo-core:div>
				<br/>
			 <alepo-core:div class="row px-4" id="internalTaxServiceDiv">
				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxonediv">
					<fieldset>
							<legend>
								<h4><alepo-core:message key="TAX_ONE" /></h4>
							</legend>
							<br/>
							<alepo-core:div class="taglib-search-iterator">
							 <alepo-core:div class="row px-4" dependson="taxOneRate">
								      <c:choose>
								        <c:when test="${param.CMD == 'form'}">
								          <alepo-core:div class="col-md-6 pb-2">
								            <label>
								              <alepo-core:message key="TAX_RATE" dependson="taxOneRate" />
								            </label>
								          </alepo-core:div>
								          <div class="input-group col-md-6 pb-2  pr-4">
                                                <div class="input-group-prepend">
                                                  <span class="input-group-text input-group-left">(%)</span>
                                                </div>
                                                 <alepo-core:input type="text" name="taxOneRate" min="0" max="100" class="number mx-0 prepend-left greaterThanZero" />
                                          </div>
								        </c:when>
								        <c:when test="${param.CMD == 'edit'}">
								          <alepo-core:div class="col-md-6 pb-2">
								            <label>
								              <alepo-core:message key="TAX_RATE" dependson="taxOneRate" />
								            </label>
								          </alepo-core:div>
								          <div class="input-group col-md-6 pb-2  pr-4">
                                              <div class="input-group-prepend">
                                                <span class="input-group-text input-group-left">(%)</span>
                                              </div>
                                              <alepo-core:input type="text" name="taxOneRate" min="0" max="100" value="${taxTypes.taxOneRate}" class="number greaterThanZero mx-0 prepend-left tax" />
                                           </div>
								        </c:when>
								      </c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxOneGlCode">
								      <c:choose>
								        <c:when test="${param.CMD == 'form'}">
								          <alepo-core:div class="col-md-6 pb-2">
								            <label>
								              <alepo-core:message key="TAX_GL_CODE" />
								            </label>
								          </alepo-core:div>
								          <alepo-core:div class="col-md-6 pb-2">
								            <alepo-core:select name="taxOneGlCode">
								              <c:forEach var="glCode" items="${GLCodes}">
								                <option value="${glCode.key}" ${glCode.key==522 ? 'selected' : ''}>${glCode.value}</option>
								              </c:forEach>
								            </alepo-core:select>
								          </alepo-core:div>
								        </c:when>
								        <c:when test="${param.CMD == 'edit'}">
								          <alepo-core:div class="col-md-6 pb-2">
								            <label>
								              <alepo-core:message key="TAX_GL_CODE" />
								            </label>
								          </alepo-core:div>
								          <alepo-core:div class="col-md-6 pb-2">
								            <alepo-core:select name="taxOneGlCode">
								              <c:set var="glcode" scope="request" value="${taxTypes.taxOneGlCode}" />
								              <c:forEach var="glCode" items="${GLCodes}">
								                <option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : '' }" /> >${glCode.value}</option>
								              </c:forEach>
								            </alepo-core:select>
								          </alepo-core:div>
								        </c:when>
								      </c:choose>
							</alepo-core:div>
						    <alepo-core:div class="row px-4" dependson="taxOneDesc">
								      <c:choose>
								        <c:when test="${param.CMD == 'form'}">
								          <alepo-core:div class="col-md-6 pb-2">
								            <label>
								              <alepo-core:message key="TAX_TITLE" />
								            </label>
								          </alepo-core:div>
								          <alepo-core:div class="col-md-6 pb-2">
								            <alepo-core:input type="text" id="taxOneDesc" name="taxOneDesc" maxlength="512" />
								          </alepo-core:div>
								        </c:when>
								        <c:when test="${param.CMD == 'edit'}">
								          <alepo-core:div class="col-md-6 pb-2">
								            <label>
								              <alepo-core:message key="TAX_TITLE" />
								            </label>
								          </alepo-core:div>
								          <alepo-core:div class="col-md-6 pb-2">
								            <alepo-core:input type="text" id="taxOneDesc" name="taxOneDesc" maxlength="512" value="${taxTypes.taxOneDesc}"/>
								          </alepo-core:div>
								        </c:when>
								      </c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxOneApplyState">
								      <alepo-core:div class="col-md-6 pb-2">
								        <label>
								          <alepo-core:message key="TAX_APPLY_STATE" />
								        </label>
								      </alepo-core:div>
								      <alepo-core:div class="col-md-6 pb-2 px-3">
								        <alepo-core:check name="taxOneApplyState" class="px-3" dependson="taxOneApplyState" checked="${taxTypes.taxOneApplyState}" id="taxOneApplyState"/>
								      </alepo-core:div>
							</alepo-core:div>
					</alepo-core:div>
					</fieldset>
                </alepo-core:div>
                
				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxtwodiv">
					<fieldset>
							<legend>
								<h4><alepo-core:message key="TAX_TWO" /></h4>
							</legend>
							<br/>
							<alepo-core:div class="taglib-search-iterator">
							<alepo-core:div class="row px-4" dependson="taxTwoRate">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:div class="col-md-6 pb-2" >
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxTwoRate" />
												</label>
											</alepo-core:div>
											<div class="input-group col-md-6 pb-2  pr-4">
                                              <div class="input-group-prepend">
                                                <span class="input-group-text input-group-left">(%)</span>
                                              </div>
                                              <alepo-core:input type="text" name="taxTwoRate" class="number mx-0 prepend-left greaterThanZero" min="0" max="100" />
                                           </div>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:div class="col-md-6 pb-2" >
												<label>
													<alepo-core:message key="TAX_RATE" dependson="taxTwoRate" />
												</label>
											</alepo-core:div>
											<div class="input-group col-md-6 pb-2  pr-4">
                                              <div class="input-group-prepend">
                                                <span class="input-group-text input-group-left">(%)</span>
                                              </div>
                                              <alepo-core:input type="text" name="taxTwoRate" min="0" max="100" value="${taxTypes.taxTwoRate}" class="number  mx-0 prepend-left greaterThanZero tax" />
                                           </div>
										</c:when>
									</c:choose>
								</alepo-core:div>
								<alepo-core:div class="row px-4" dependson="taxTwoGlCode">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:div class="col-md-6 pb-2">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2">
												<alepo-core:select name="taxTwoGlCode">
													<c:forEach var="GLCode" items="${GLCodes}">
														<option value="${GLCode.key}" ${GLCode.key==523 ? 'selected' : ' '}>${GLCode.value}</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:div>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:div class="col-md-6 pb-2">
												<label>
													<alepo-core:message key="TAX_GL_CODE" />
												</label>
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2">
												<alepo-core:select name="taxTwoGlCode">
													<c:set var="glcode" scope="request" value="${taxTypes.taxTwoGlCode}" />
													<c:forEach var="glCode" items="${GLCodes}">
														<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}</option>
													</c:forEach>
												</alepo-core:select>
											</alepo-core:div>
										</c:when>
									</c:choose>
								</alepo-core:div>
								<alepo-core:div class="row px-4" dependson="taxTwoDesc">
									<c:choose>
										<c:when test="${param.CMD == 'form'}">
											<alepo-core:div class="col-md-6 pb-2">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2">
												<alepo-core:input type="text" id="taxTwoDesc" name="taxTwoDesc" maxlength="512" />
											</alepo-core:div>
										</c:when>
										<c:when test="${param.CMD == 'edit'}">
											<alepo-core:div class="col-md-6 pb-2">
												<label>
													<alepo-core:message key="TAX_TITLE" />
												</label>
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2">
												<alepo-core:input type="text" id="taxTwoDesc" name="taxTwoDesc" maxlength="512" value="${taxTypes.taxTwoDesc}"/>
											</alepo-core:div>
										</c:when>
									</c:choose>
								</alepo-core:div>
								<alepo-core:div class="row px-4" dependson="taxTwoApplyState">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_APPLY_STATE" />
										</label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2 px-3">
										<alepo-core:check name="taxTwoApplyState" dependson="taxTwoApplyState" checked="${taxTypes.taxTwoApplyState}" id="taxTwoApplyState"/>
									</alepo-core:div>
								</alepo-core:div>
					</alepo-core:div>
					</fieldset>
               </alepo-core:div>
               
				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxthreediv">
					<fieldset>
							<legend>
								<h4><alepo-core:message key="TAX_THREE" /></h4>
							</legend>
							<br/>
							<alepo-core:div class="taglib-search-iterator">
							<alepo-core:div class="row px-4" dependson="taxThreeRate">
							        <c:choose>
							            <c:when test="${param.CMD == 'form'}">
							                <alepo-core:div class="col-md-6 pb-2">
							                    <label>
							                        <alepo-core:message key="TAX_RATE" dependson="taxThreeRate" />
							                    </label>
							                </alepo-core:div>
							                <div class="input-group col-md-6 pb-2  pr-4">
                                              <div class="input-group-prepend">
                                                <span class="input-group-text input-group-left">(%)</span>
                                              </div>
                                              <alepo-core:input type="text" name="taxThreeRate" min="0" max="100" class="number mx-0 prepend-left greaterThanZero greaterThanZero" />
                                           </div>
							            </c:when>
							            <c:when test="${param.CMD == 'edit'}">
							                <alepo-core:div class="col-md-6 pb-2">
							                    <label>
							                        <alepo-core:message key="TAX_RATE" dependson="taxThreeRate" />
							                    </label>
							                </alepo-core:div>
							                <div class="input-group col-md-6 pb-2  pr-4">
                                              <div class="input-group-prepend">
                                                <span class="input-group-text input-group-left">(%)</span>
                                              </div>
                                              <alepo-core:input name="taxThreeRate" min="0" max="100" value="${taxTypes.taxThreeRate}" class="number mx-0 prepend-left greaterThanZero tax" />
                                           </div>
							            </c:when>
							        </c:choose>
							    </alepo-core:div>
							    <alepo-core:div class="row px-4" dependson="taxThreeGlCode">
							        <c:choose>
							            <c:when test="${param.CMD == 'form'}">
							                <alepo-core:div class="col-md-6 pb-2">
							                    <label>
							                        <alepo-core:message key="TAX_GL_CODE" />
							                    </label>
							                </alepo-core:div>
							                <alepo-core:div class="col-md-6 pb-2">
							                    <alepo-core:select name="taxThreeGlCode">
							                        <c:forEach var="GLCode" items="${GLCodes}">
							                            <option value="${GLCode.key}" ${GLCode.key == 524 ? 'selected' : ' '}>${GLCode.value}</option>
							                        </c:forEach>
							                    </alepo-core:select>
							                </alepo-core:div>
							            </c:when>
							            <c:when test="${param.CMD == 'edit'}">
							                <alepo-core:div class="col-md-6 pb-2">
							                    <label>
							                        <alepo-core:message key="TAX_GL_CODE" />
							                    </label>
							                </alepo-core:div>
							                <alepo-core:div class="col-md-6 pb-2">
							                    <alepo-core:select name="taxThreeGlCode">
							                        <c:set var="glcode" scope="request" value="${taxTypes.taxThreeGlCode}" />
							                        <c:forEach var="glCode" items="${GLCodes}">
							                            <option value="${glCode.key}" ${glCode.key == glcode ? 'selected' : ' '}>${glCode.value}</option>
							                        </c:forEach>
							                    </alepo-core:select>
							                </alepo-core:div>
							            </c:when>
							        </c:choose>
							    </alepo-core:div>
							    <alepo-core:div class="row px-4" dependson="taxThreeDesc">
							        <c:choose>
							            <c:when test="${param.CMD == 'form'}">
							                <alepo-core:div class="col-md-6 pb-2">
							                    <label>
							                        <alepo-core:message key="TAX_TITLE" />
							                    </label>
							                </alepo-core:div>
							                <alepo-core:div class="col-md-6 pb-2">
							                    <alepo-core:input type="text" id="taxThreeDesc" name="taxThreeDesc" maxlength="512" />
							                </alepo-core:div>
							            </c:when>
							            <c:when test="${param.CMD == 'edit'}">
							                <alepo-core:div class="col-md-6 pb-2">
							                    <label>
							                        <alepo-core:message key="TAX_TITLE" />
							                    </label>
							                </alepo-core:div>
							                <alepo-core:div class="col-md-6 pb-2">
							                    <alepo-core:input type="text" id="taxThreeDesc" name="taxThreeDesc" maxlength="512" value="${taxTypes.taxThreeDesc}"/>
							                </alepo-core:div>
							            </c:when>
							        </c:choose>
							    </alepo-core:div>
							    <alepo-core:div class="row px-4" dependson="taxThreeApplyState">
							        <alepo-core:div class="col-md-6 pb-2">
							            <label>
							                <alepo-core:message key="TAX_APPLY_STATE" />
							            </label>
							        </alepo-core:div>
							        <alepo-core:div class="col-md-6 pb-2 px-3">
							            <alepo-core:check name="taxThreeApplyState" dependson="taxThreeApplyState" checked="${taxTypes.taxThreeApplyState}" id="taxThreeApplyState" />
							        </alepo-core:div>
							    </alepo-core:div>
					</alepo-core:div>
					</fieldset>
                </alepo-core:div>

				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxfourdiv">
					<fieldset>
					<legend>
						<h4><alepo-core:message key="TAX_FOUR" /></h4>
					</legend>
					<alepo-core:div class="taglib-search-iterator">
							<alepo-core:div class="row px-4" dependson="taxFourRate">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxFourRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2  pr-4">
                                          <div class="input-group-prepend">
                                            <span class="input-group-text input-group-left">(%)</span>
                                          </div>
                                          <alepo-core:input type="text" name="taxFourRate" min="0" max="100" class="number mx-0 prepend-left greaterThanZero" />
                                       </div>

									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxFourRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2  pr-4">
                                            <div class="input-group-prepend">
                                                <span class="input-group-text input-group-left">(%)</span>
                                            </div>
                                            <alepo-core:input type="text" name="taxFourRate" min="0" max="100" value="${extended.taxFourRate}" class="number mx-0 prepend-left greaterThanZero tax" />
                                        </div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxFourGlCode">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxFourGlCode">
												<c:forEach var="glCode" items="${GLCodes}">
													<option value="${glCode.key}" ${glCode.key==522 ? 'selected' : ' '}>${glCode.value}</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxFourGlCode">
												<c:set var="glcode" scope="request" value="${extended.taxFourGlCode}" />
												<c:forEach var="glCode" items="${GLCodes}">
													<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
													</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxFourDesc">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxFourDesc" name="taxFourDesc" maxlength="512" />
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxFourDesc" name="taxFourDesc" maxlength="512" value="${extended.taxFourDesc}"/>
										</alepo-core:div>
										
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxFourApplyState">
								<alepo-core:div class="col-md-6 pb-2">
									<label>
										<alepo-core:message key="TAX_APPLY_STATE" />
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2 px-3">
									<alepo-core:check name="taxFourApplyState" dependson="taxFourApplyState" checked="${extended.taxFourApplyState}" id="taxFourApplyState"/>
								</alepo-core:div>
							</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxfivediv">
					<fieldset>
						<legend>
							<h4><alepo-core:message key="TAX_FIVE" /></h4>
						</legend>
						<alepo-core:div class="taglib-search-iterator">
							<alepo-core:div class="row px-4" dependson="taxFiveRate">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxFiveRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2  pr-4">
                                           <div class="input-group-prepend">
                                               <span class="input-group-text input-group-left">(%)</span>
                                           </div>
                                           <alepo-core:input type="text" name="taxFiveRate" class="number mx-0 prepend-left greaterThanZero" min="0" max="100" />
                                        </div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxFiveRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2  pr-4">
                                            <div class="input-group-prepend">
                                                <span class="input-group-text input-group-left">(%)</span>
                                            </div>
                                            <alepo-core:input type="text" name="taxFiveRate" min="0" max="100" value="${extended.taxFiveRate}" class="number mx-0 prepend-left greaterThanZero tax" />
                                        </div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxFiveGlCode">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxFiveGlCode">
												<c:forEach var="GLCode" items="${GLCodes}">
													<option value="${GLCode.key}" ${GLCode.key==523 ? 'selected' : ' '}>${GLCode.value}
													</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxFiveGlCode">
												<c:set var="glcode" scope="request" value="${extended.taxFiveGlCode}" />
												<c:forEach var="glCode" items="${GLCodes}">
													<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
													</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxFiveDesc">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxFiveDesc" name="taxFiveDesc" maxlength="512" />
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxFiveDesc" name="taxFiveDesc" maxlength="512" value="${extended.taxFiveDesc}"/>
										</alepo-core:div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxFiveApplyState">
								<alepo-core:div class="col-md-6 pb-2">
									<label style="float: left">
										<alepo-core:message key="TAX_APPLY_STATE" />
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2 px-3">
									<alepo-core:check name="taxFiveApplyState" dependson="taxFiveApplyState" checked="${extended.taxFiveApplyState}" id="taxFiveApplyState"/>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					</fieldset>
				</alepo-core:div>

				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxsixdiv">
					<fieldset>
						<legend>
							<h4><alepo-core:message key="TAX_SIX" /></h4>
						</legend>
						<alepo-core:div class="taglib-search-iterator">
							<alepo-core:div class="row px-4" dependson="taxSixRate">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxSixRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2  pr-4">
                                            <div class="input-group-prepend">
                                                <span class="input-group-text input-group-left">(%)</span>
                                            </div>
                                            <alepo-core:input type="text" name="taxSixRate" min="0" max="100" class="number mx-0 prepend-left greaterThanZero" />
                                        </div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxSixRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2  pr-4">
                                           <div class="input-group-prepend">
                                               <span class="input-group-text input-group-left">(%)</span>
                                           </div>
                                           <alepo-core:input name="taxSixRate" min="0" max="100" value="${extended.taxSixRate}" class="number mx-0 prepend-left greaterThanZero tax" />
                                        </div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxSixGlCode">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxSixGlCode">
												<c:forEach var="GLCode" items="${GLCodes}">
													<option value="${GLCode.key }" ${(524==GLCode.key)? "selected" : " " }>${GLCode.value }</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxSixGlCode">
												<c:set var="glcode" scope="request" value="${extended.taxSixGlCode}" />
												<c:forEach var="glCode" items="${GLCodes}">
													<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
													</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxSixDesc">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxSixDesc" name="taxSixDesc" maxlength="512" />
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxSixDesc" name="taxSixDesc" maxlength="512" value="${extended.taxSixDesc}"/>
										</alepo-core:div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxSixApplyState">
								<alepo-core:div class="col-md-6 pb-2">
									<label>
										<alepo-core:message key="TAX_APPLY_STATE" />
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2 px-3">
									<alepo-core:check name="taxSixApplyState" dependson="taxSixApplyState" checked="${extended.taxSixApplyState}" id="taxSixApplyState"/>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					</fieldset>
					
				</alepo-core:div>

				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxsevendiv">
					
					<fieldset>
						<legend>
							<h4><alepo-core:message key="TAX_SEVEN" /></h4>
						</legend>
						<alepo-core:div class="taglib-search-iterator">
							<alepo-core:div class="row px-4" dependson="taxSevenRate">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxSevenRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2 ">
                                          <div class="input-group-prepend">
                                            <span class="input-group-text input-group-left">(%)</span>
                                          </div>
                                          <alepo-core:input type="text" name="taxSevenRate" min="0" max="100" class="number mx-0 prepend-left greaterThanZero" />
                                        </div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxSevenRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2 ">
                                            <div class="input-group-prepend">
                                              <span class="input-group-text input-group-left">(%)</span>
                                            </div>
                                            <alepo-core:input type="text" name="taxSevenRate" min="0" max="100" value="${extended.taxSevenRate}" class="number mx-0 prepend-left greaterThanZero tax" />
                                        </div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxSevenGlCode">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxSevenGlCode">
												<c:forEach var="glCode" items="${GLCodes}">
													<option value="${glCode.key}" ${glCode.key==522 ? 'selected' : ' '}>${glCode.value}</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxSevenGlCode">
												<c:set var="glcode" scope="request" value="${extended.taxSevenGlCode}" />
												<c:forEach var="glCode" items="${GLCodes}">
													<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
													</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxSevenDesc">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxSevenDesc" name="taxSevenDesc" maxlength="512" />
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxSevenDesc" name="taxSevenDesc" maxlength="512" value="${extended.taxSevenDesc}"/>
										</alepo-core:div>
										
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxSevenApplyState">
								<alepo-core:div class="col-md-6 pb-2">
									<label>
										<alepo-core:message key="TAX_APPLY_STATE" />
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2 px-3">
									<alepo-core:check name="taxSevenApplyState" dependson="taxSevenApplyState" checked="${extended.taxSevenApplyState}" id="taxSevenApplyState"/>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					</fieldset>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxeightdiv">
					<fieldset>
						<legend>
							<h4><alepo-core:message key="TAX_EIGHT" /></h4>
						</legend>
						<alepo-core:div class="taglib-search-iterator">
							<alepo-core:div class="row px-4" dependson="taxEightRate">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxEightRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2  pr-4">
                                          <div class="input-group-prepend">
                                            <span class="input-group-text input-group-left">(%)</span>
                                          </div>
                                          <alepo-core:input type="text" name="taxEightRate" class="number greaterThanZero mx-0 prepend-left" min="0" max="100" />
                                        </div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_RATE" dependson="taxEightRate" />
											</label>
										</alepo-core:div>
										<div class="input-group col-md-6 pb-2  pr-4">
                                          <div class="input-group-prepend">
                                            <span class="input-group-text input-group-left">(%)</span>
                                          </div>
                                          <alepo-core:input type="text" name="taxEightRate" min="0" max="100" value="${extended.taxEightRate}" class="number greaterThanZero tax mx-0 prepend-left" />
                                        </div>
									</c:when>	
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxEightGlCode">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxEightGlCode">
												<c:forEach var="GLCode" items="${GLCodes}">
													<option value="${GLCode.key}" ${GLCode.key==523 ? 'selected' : ' '}>${GLCode.value}
													</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_GL_CODE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:select name="taxEightGlCode">
												<c:set var="glcode" scope="request" value="${extended.taxEightGlCode}" />
												<c:forEach var="glCode" items="${GLCodes}">
													<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
													</option>
												</c:forEach>
											</alepo-core:select>
										</alepo-core:div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxEightDesc">
								<c:choose>
									<c:when test="${param.CMD == 'form'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxEightDesc" name="taxEightDesc" maxlength="512" />
										</alepo-core:div>
									</c:when>
									<c:when test="${param.CMD == 'edit'}">
										<alepo-core:div class="col-md-6 pb-2">
											<label>
												<alepo-core:message key="TAX_TITLE" />
											</label>
										</alepo-core:div>
										<alepo-core:div class="col-md-6 pb-2">
											<alepo-core:input type="text" id="taxEightDesc" name="taxEightDesc" maxlength="512" value="${extended.taxEightDesc}"/>
										</alepo-core:div>
									</c:when>
								</c:choose>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="taxEightApplyState">
								<alepo-core:div class="col-md-6 pb-2">
									<label>
										<alepo-core:message key="TAX_APPLY_STATE" />
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2 px-3">
									<alepo-core:check name="taxEightApplyState" dependson="taxEightApplyState" checked="${extended.taxEightApplyState}" id="taxEightApplyState"/>
								</alepo-core:div>
						</alepo-core:div></alepo-core:div>
					</fieldset>
				</alepo-core:div>	

				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxninediv">
				<fieldset>
					<legend>
						<h4><alepo-core:message key="TAX_NINE" /></h4>
					</legend>
					<alepo-core:div class="taglib-search-iterator">
						<alepo-core:div class="row px-4" dependson="taxNineRate">
							<c:choose>
								<c:when test="${param.CMD == 'form'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_RATE" dependson="taxNineRate" />
										</label>
									</alepo-core:div>
									<div class="input-group col-md-6 pb-2  pr-4">
                                      <div class="input-group-prepend">
                                        <span class="input-group-text input-group-left">(%)</span>
                                      </div>
                                      <alepo-core:input type="text" name="taxNineRate" min="0" max="100" class="number greaterThanZero mx-0 prepend-left" />
                                    </div>
								</c:when>
								<c:when test="${param.CMD == 'edit'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_RATE" dependson="taxNineRate" />
										</label>
									</alepo-core:div>
									<div class="input-group col-md-6 pb-2  pr-4">
                                      <div class="input-group-prepend">
                                        <span class="input-group-text input-group-left">(%)</span>
                                      </div>
                                      <alepo-core:input name="taxNineRate" min="0" max="100" value="${extended.taxNineRate}" class="number greaterThanZero tax mx-0 prepend-left" />
                                    </div>
								</c:when>
							</c:choose>
						</alepo-core:div>
						<alepo-core:div class="row px-4" dependson="taxNineGlCode">
							<c:choose>
								<c:when test="${param.CMD == 'form'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_GL_CODE" />
										</label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<alepo-core:select name="taxNineGlCode">
											<c:forEach var="GLCode" items="${GLCodes}">
												<option value="${GLCode.key }" ${(524==GLCode.key)? "selected" : " " }>${GLCode.value }</option>
											</c:forEach>
										</alepo-core:select>
									</alepo-core:div>
								</c:when>
								<c:when test="${param.CMD == 'edit'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_GL_CODE" />
										</label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<alepo-core:select name="taxNineGlCode">
											<c:set var="glcode" scope="request" value="${extended.taxNineGlCode}" />
											<c:forEach var="glCode" items="${GLCodes}">
												<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
												</option>
											</c:forEach>
										</alepo-core:select>
									</alepo-core:div>
								</c:when>
							</c:choose>
						</alepo-core:div>
						<alepo-core:div class="row px-4" dependson="taxNineDesc">
							<c:choose>
								<c:when test="${param.CMD == 'form'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_TITLE" />
										</label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<alepo-core:input type="text" id="taxNineDesc" name="taxNineDesc" maxlength="512" />
									</alepo-core:div>
								</c:when>
								<c:when test="${param.CMD == 'edit'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_TITLE" />
										</label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<alepo-core:input type="text" id="taxNineDesc" name="taxNineDesc" maxlength="512" value="${extended.taxNineDesc}"/>
									</alepo-core:div>
								</c:when>
							</c:choose>
						</alepo-core:div>
						<alepo-core:div class="row px-4" dependson="taxNineApplyState">
							<alepo-core:div class="col-md-6 pb-2">
								<label>
									<alepo-core:message key="TAX_APPLY_STATE" />
								</label>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2 px-3">
								<alepo-core:check name="taxNineApplyState" dependson="taxNineApplyState" checked="${extended.taxNineApplyState}" id="taxNineApplyState"/>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
				</fieldset>

				</alepo-core:div>

				<alepo-core:div class="col-md-4 pb-2 alepo-block" id="taxtendiv">
				<fieldset>
					<legend>
						<h4><alepo-core:message key="TAX_TEN" /></h4>
					</legend>
					<alepo-core:div class="taglib-search-iterator">
						<alepo-core:div class="row px-4" dependson="taxTenRate">
							<c:choose>
								<c:when test="${param.CMD == 'form'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_RATE" dependson="taxTenRate" />
										</label>
									</alepo-core:div>
									<div class="input-group col-md-6 pb-2  pr-4">
                                      <div class="input-group-prepend">
                                        <span class="input-group-text input-group-left">(%)</span>
                                      </div>
                                      <alepo-core:input type="text" name="taxTenRate" min="0" max="100" class="number greaterThanZero mx-0 prepend-left" />
                                    </div>
								</c:when>
								<c:when test="${param.CMD == 'edit'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_RATE" dependson="taxTenRate" />
										</label>
									</alepo-core:div>
									<div class="input-group col-md-6 pb-2  pr-4">
                                      <div class="input-group-prepend">
                                        <span class="input-group-text input-group-left">(%)</span>
                                      </div>
                                      <alepo-core:input type="text" name="taxTenRate" min="0" max="100" value="${extended.taxTenRate}" class="number greaterThanZero tax mx-0 prepend-left" />
                                    </div>
								</c:when>
							</c:choose>
						</alepo-core:div>
						<alepo-core:div class="row px-4" dependson="taxTenGlCode">
							<c:choose>
								<c:when test="${param.CMD == 'form'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_GL_CODE" />
										</label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<alepo-core:select name="taxTenGlCode">
											<c:forEach var="glCode" items="${GLCodes}">
												<option value="${glCode.key}" ${glCode.key==522 ? 'selected' : ' '}>${glCode.value}</option>
											</c:forEach>
										</alepo-core:select>
									</alepo-core:div>
								</c:when>
								<c:when test="${param.CMD == 'edit'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_GL_CODE" />
										</label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<alepo-core:select name="taxTenGlCode">
											<c:set var="glcode" scope="request" value="${extended.taxTenGlCode}" />
											<c:forEach var="glCode" items="${GLCodes}">
												<option value=${glCode.key} <c:out value="${glCode.key == glcode ? 'selected' : ' ' }" /> >${glCode.value}
												</option>
											</c:forEach>
										</alepo-core:select>
									</alepo-core:div>
								</c:when>
							</c:choose>
						</alepo-core:div>
						<alepo-core:div class="row px-4" dependson="taxTenDesc">
							<c:choose>
								<c:when test="${param.CMD == 'form'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_TITLE" />
										</label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<alepo-core:input type="text" id="taxTenDesc" name="taxTenDesc" maxlength="512" />
									</alepo-core:div>
								</c:when>
								<c:when test="${param.CMD == 'edit'}">
									<alepo-core:div class="col-md-6 pb-2">
										<label>
											<alepo-core:message key="TAX_TITLE" />
										</label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<alepo-core:input type="text" id="taxTenDesc" name="taxTenDesc" maxlength="512" value="${extended.taxTenDesc}"/>
									</alepo-core:div>
									
								</c:when>
							</c:choose>
						</alepo-core:div>
						<alepo-core:div class="row px-4" dependson="taxTenApplyState">
							<alepo-core:div class="col-md-6 pb-2">
								<label style="float: left">
									<alepo-core:message key="TAX_APPLY_STATE" />
								</label>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2 px-3">
								<alepo-core:check name="taxTenApplyState" dependson="taxTenApplyState" checked="${extended.taxTenApplyState}" id="taxTenApplyState"/>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
				</fieldset>
				</alepo-core:div>

			</alepo-core:div>
        <alepo-core:div class="actions alepo-card-footer mx-2">
            <c:choose>
                <c:when test="${param.CMD == 'form'}">
					<alepo-core:submit id="save-button" languageKey="Save" onClick="return validateTitles()" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon" />
                   <button type="reset" name="reset-button" id="reset-button">
                     <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
                   </button>
                   <alepo-core:button id="cancel-button" onclick="renderStringUrl();" languageKey="Cancel" dependson="cancel" iconClass="fa-solid fa-xmark btn-outline-icon" />
                </c:when>
                <c:when test="${param.CMD == 'edit'}">
                    <alepo-core:submit id="update-button" onClick="return validateTitles()" languageKey="UPDATE" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon" />
                    <button type="reset" name="reset-button" id="reset-button">
                      <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
                    </button>
                    <c:choose>
						<c:when test="${fromInventorySales == 'true'}">
							<alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="goInventoryConfigListPage()" iconClass="fa-solid fa-xmark btn-outline-icon" />
						</c:when>
						<c:otherwise>
							<alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="renderStringUrl();" iconClass="fa-solid fa-xmark btn-outline-icon" />
						</c:otherwise>
					 </c:choose>
                </c:when>
            </c:choose>
        </alepo-core:div>
</alepo-core:div>
</form>
</alepo-core:div>


<input type="hidden" name="taxTypeIndex" value="${taxTypes.taxTypeIndex}" />

</form>