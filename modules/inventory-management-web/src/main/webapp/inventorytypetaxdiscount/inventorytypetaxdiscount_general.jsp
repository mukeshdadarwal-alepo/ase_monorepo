<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp"/>
       

<table  width="100%" class="taglib-search-iterator">
	<alepo-core:tr valign="top">
		<alepo-core:td width="40%">
			<table class="taglib-search-iterator">
				   <alepo-core:tr >
					<alepo-core:td width="40%">
						<label>
							<alepo-core:message key="inventoryType_inventorySalesConfigName" dependson="inventorySalesConfigName" />
						</label>
					</alepo-core:td>
					<alepo-core:td width="40%">
					  <alepo-core:input  name="inventorySalesConfigName" id="inventorySalesConfigName" value="${inventoryTypeConfig.inventorySalesConfigName}">
						
						</alepo-core:input>
					  </alepo-core:td>
				   </alepo-core:tr>
				   <alepo-core:tr >
					<alepo-core:td width="40%">
						<label>
							<alepo-core:message key="inventoryType_description" dependson="description" />
						</label>
					</alepo-core:td>
					<alepo-core:td width="40%">
					  <alepo-core:textarea name="description" id="description" >${inventoryTypeConfig.description}</alepo-core:textarea>
					</alepo-core:td>
				   </alepo-core:tr>
				  <alepo-core:tr dependson="inventoryTypeIndex">
					<alepo-core:td width="40%">
						<label>
							<alepo-core:message key="inventoryType_inventoryTypename" dependson="inventoryTypeIndex" />
						</label>
					</alepo-core:td>
					<alepo-core:td width="40%">
					  <alepo-core:select  name="inventoryTypeIndex" id="inventoryTypeIndex" >
						<option value="">None</option>
						<c:forEach items="${inventoryTypeList}" var="inventoryType">
							<option value="${inventoryType.inventoryTypeIndex}"  
								<c:out value="${inventoryType.inventoryTypeIndex  == inventoryTypeIndex ? 'selected' : ' '}" />
							>${inventoryType.inventoryTypeName}</option>
						</c:forEach>
						</alepo-core:select>
						</alepo-core:td>
				   </alepo-core:tr>
			
				
				<alepo-core:tr dependson="discountPolicyIndex">
					<alepo-core:td width="40%">
						<label>
							<alepo-core:message key="DISCOUNT_POLICY_INDEX" dependson="discountPolicyIndex" />
						</label>
					</alepo-core:td>
					<alepo-core:td width="40%">
						<!-- Discount Policy -->
						
						 <alepo-core:select name="discountPolicyIndex" id="discountPolicyIndex" >
							<option value="0">None</option>
						  <c:forEach var="discountPolicy" items="${discountPoliciesList}">
								<option	 value=${discountPolicy.discountPolicyIndex}
								 <c:out value="${discountPolicy.discountPolicyIndex  == discountPolicyIndex ? 'selected' : ' '}" />
								 >${discountPolicy.discountPolicyName}</option>
							</c:forEach>
						</alepo-core:select>
						
					</alepo-core:td>	
				</alepo-core:tr>
			
                
                        
    	
			</table>
		</alepo-core:td>
        <alepo-core:td width="40%">
                    &nbsp;
        </alepo-core:td>
        <alepo-core:td width="20%"></alepo-core:td>
    </alepo-core:tr>
</table>