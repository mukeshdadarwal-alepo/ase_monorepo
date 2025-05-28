	<%@ include file="../init.jsp"%>
	<%
	PortletURL postRequestUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    postRequestUrl.setWindowState(LiferayWindowState.NORMAL);
	%>
<script type="text/javascript">
    var postRequest = "<%=postRequestUrl%>";
	jQuery(document).ready(function() {
		callPromotionRuleAPI(10);
	});


function callPromotionRuleAPI(record) {
    var productName = parent.$("select[name=<portlet:namespace/>productName]").val();
    var city = parent.document.getElementById("city").value;
    var state = parent.$("select[name=state] option:selected").html();
    var contract = parent.$("select[name=contractIndex] option:selected").html();
    if(city == "")
	  city = "";
	if(state == "")
	  state = "";
	if(contract == "None")
	  contract = "";
    getPromoCodeDetails(productName,city,state,contract,record);
}
    function checkEligibility() {
        var city = parent.document.getElementById("city").value;
        var state = parent.$("select[name=state] option:selected").html();
        var contract = parent.$("select[name=contractIndex] option:selected").html();
    if(city == "")
	  city = "";
	if(state == "")
	  state = "";
	if(contract == "None")
	  contract = "";
    var productName = parent.$("select[name=<portlet:namespace/>productName]").val();
    checkPromoCodeEligibility(productName,city,state,contract);	
    }

function checkPromoCodeEligibility(planName,city,state,contract){
        $("#offerDesc").remove();
        var promoCode = document.getElementById("promoCode").value;
        var postData = {
            "CMD": "getPromoCodeDetailsList",
            "type": "promotionRegistration",
            "promoCode": promoCode,
            "planName": planName,
            "city": city,
            "state": state,
            "contract": contract
        };
        processAjaxPostRequest(postRequest, postData, function(err, data) {
            if (err) {
                alert('Failed to check eligibility, please try again');
                return;
            }
            if(data.statusCode == 0 && data.additional && data.additional.res) {
                var response = JSON.parse(data.additional.res);
                showSuccessAlert('alepo-promotionalcouponcode-fm',data.statusText);
                parent.document.getElementById("promotionalCode").value = promoCode;
                if(typeof response.offerName == "undefined") {
                    $('#offerDet').after('<tr id="offerDesc" style="color: green;"><td></td><td>Coupon code applied.</td></tr>');
                    $("input[name=promotionalOfferName]").val(response.discountName);
                    $("input[name=promotionalDiscountIndex]").val(response.discountPolicyIndex);
                } else {
                    $('#offerDet').after('<tr id="offerDesc" style="color: green;"><td></td><td>Coupon code applied.</td></tr>');
                    $("input[name=offerId]").val(response.offerId);
                }
                $("input[name=searchCouponCodes]").hide();
                $("#remove").show();
                $("#cancel-button").click();
            } else {
                showErrorAlert('#alepo-promotionalcouponcode-fm',data.statusText);
            }
        });
    }

    function checkpromoCode(code) {
        document.getElementById("promoCode").value = code;
        var city = parent.document.getElementById("city").value;
        var state = parent.$("select[name=state] option:selected").html();
        var contract = parent.$("select[name=contractIndex] option:selected").html();
		if(city == "")
		  city = "";
		if(state == "")
		  state = "";
		if(contract == "None")
		  contract = "";
        var productName = parent.$("select[name=<portlet:namespace/>productName]").val();
		checkPromoCodeEligibility(productName,city,state,contract);	

    }

    function populatetabledate(res,recordCount) {
        var data = jQuery.parseJSON(res);
        var table = document.getElementById('gable');
        var currentRow = $("#gable tr").length;
        var tr = document.createElement('tr');
        tr.innerHTML = "<th style='color: red;'>Promo Code</th>"+
                       "<th style='color: red;'>Title</th>"+
                       "<th style='color: red;'>Description</th>"+
                       "<th style='color: red;'>Action</th>";
        table.appendChild(tr);
        if(data.length <= recordCount) {
            for(var i = 0; i < data.length; i++) {
                var tr = document.createElement('tr');
                var code = data[i].formFields.promotionalCode;
                tr.innerHTML = "<td>" + data[i].formFields.promotionalCode + "</td>" +
                               "<td>" + data[i].formFields.title + "</td>" +
                               "<td>" + data[i].formFields.description + "</td>" +
                               "<td><a href='javascript: void(0);' id='apply' style='color:#0080C0' onClick=checkpromoCode('"+code+"');>&nbsp;Apply&nbsp;</a></td>";
                table.appendChild(tr);
            }
        } else {
            for(var i = 0; i < recordCount; i++) {
                var tr = document.createElement('tr');
                var code = data[i].formFields.promotionalCode;
                tr.innerHTML = "<td>" + data[i].formFields.promotionalCode + "</td>" +
                               "<td>" + data[i].formFields.title + "</td>" +
                               "<td>" + data[i].formFields.description + "</td>" +
                               "<td><a href='javascript: void(0);' id='apply' style='color:#0080C0' onClick=checkpromoCode('"+code+"');>&nbsp;Apply&nbsp;</a></td>";
                table.appendChild(tr);
            }
        }
    }

    function getPromoCodeDetails(planName, city, state, contract, recordCount) {
        var postData = {
            "CMD": "getPromoCodeDetailsList",
            "type": "promotionRegistration",
            "planName": planName,
            "city": city,
            "state": state,
            "contract": contract,
            "operation": "getList"
        };
        console.log("postData:", JSON.stringify(postData));

        processAjaxPostRequest(postRequest, postData, function(err, data) {
            if (err) {
                alert('Failed to get contract list, please try again');
                return;
            }
            if(data.statusCode == 0 && data.additional && data.additional.res) {
                var resp = data.additional.res;
                populatetabledate(resp, recordCount);
            }
        });
    }
    function GetSelectedTextValue(ddlFruits) {
        $("#gable tr").remove();
        callPromotionRuleAPI(ddlFruits.value);
    }
</script>
	
	<style>
/*table {
  font-family: arial, sans-serif;
  border-collapse: collapse;
  width: 100%;
}*/

td, th {
  border: 0px solid #dddddd;
  text-align: left;
  padding: 8px;
}
tr:nth-child(even) {
  background-color: #dddddd;
}
.card-header-padding {
  padding: 12px 25px 12px 20px !important;
}
</style>
	
<form id="alepo-promotionalcouponcode-fm">
        		<div class="col-sm-12 pb-2">
        			<div class="row px-0 ml-3">
        			    <label for="couponCode"><alepo-core:message key="couponCode" dependson="couponCode" /></label>
        			</div>
        			<div class="row px-0 ml-3 pb-2">
        				<alepo-core:input name="promoCode" maxlength="253" id="promoCode" class="width80"/>
                        <a href="javascript: void(0);" id="apply" style="color:#0080C0" onClick="checkEligibility()" class="p-2">Apply</a>
        			</div>
    <div>
              <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="COUPONCODES_LIST"/></h4>
               
				<div class="dataTables_length pt-2 px-3" id="recordcontrol_length">
				<label>Show <select name="recordcontrol" class="form-control" id="recordcontrol" onchange="GetSelectedTextValue(this)">
					<option value="10">10</option>
					<option value="50">50</option>
					<option value="100">100</option>
					<option value="1000">1000</option>
					<option value="5000">5000</option>
				</select> entries</label>
				</div>
				<table id="gable"style="border: 2px solid #ddd;" class="w-100">
					</tr>
				</table>
            <alepo-core:div class="actions alepo-card-footer mx-2 d-flex flex-row-reverse row border-top pt-2">
                        <alepo-core:button id="cancel-button" languageKey="CANCEL"  iconClass="fa-solid fa-xmark btn-outline-icon" onclick="Liferay.Popup.close(this);"/>
            </alepo-core:div>
	</div>
</form>