
<%@ include file="../init.jsp"%>
       

		<div class="row px-4 taglib-search-iterator">
				<alepo-core:div class="col-md-6 px-4 pb-2">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="inventoryType_inventorySalesConfigName" dependson="inventorySalesConfigName" />
						</label>
					</alepo-core:div>
					<alepo-core:div class="row">
					  <alepo-core:input  name="inventorySalesConfigName" class="required" id="inventorySalesConfigName" value="${inventoryTypeConfig.inventorySalesConfigName}">

						</alepo-core:input>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 px-4 pb-2">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="inventoryType_description" dependson="description" />
						</label>
					</alepo-core:div>
					<alepo-core:div class="row">
					  <alepo-core:textarea name="description" class="required" id="description" >${inventoryTypeConfig.description}</alepo-core:textarea>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 px-4 pb-2" dependson="inventoryTypeIndex">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="inventoryType_inventoryTypename" dependson="inventoryTypeIndex" />
						</label>
					</alepo-core:div>
					<alepo-core:div class="row">
					  <alepo-core:select  name="inventoryTypeIndex" id="inventoryTypeIndex" class="required">
						<option value="">None</option>
						<c:forEach items="${inventoryTypeList}" var="inventoryType">
							<option value="${inventoryType.inventoryTypeIndex}"
								<c:out value="${inventoryType.inventoryTypeIndex  == inventoryTypeIndex ? 'selected' : ' '}" />
							>${inventoryType.inventoryTypeName}</option>
						</c:forEach>
						</alepo-core:select>
					</alepo-core:div>
				</alepo-core:div>

				<alepo-core:div class="col-md-6 px-4 pb-2" dependson="discountPolicyIndex">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="DISCOUNT_POLICY_INDEX" dependson="discountPolicyIndex" />
						</label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:select name="discountPolicyIndex" id="discountPolicyIndex" class="required">
							<option value="0">None</option>
							<c:forEach var="discountPolicy" items="${discountPoliciesList}">
								<option	 value=${discountPolicy.discountPolicyIndex}
									<c:out value="${discountPolicy.discountPolicyIndex  == discountPolicyIndex ? 'selected' : ' '}" />
									>${discountPolicy.discountPolicyName}</option>
							</c:forEach>
						</alepo-core:select>
					</alepo-core:div>
				</alepo-core:div>