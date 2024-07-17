<%@page import="com.liferay.petra.string.StringPool"%>
<%@ include file="../init.jsp" %>
<%
	String strutsActionPath = "/notify/cronbuilder_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("CMD", "build");
	actionURL.setParameter("ENTITY", EventType.class.getName());	
	
	boolean popupMode = ParamUtil.getBoolean(request, "popupMode", false);
	String assignField = ParamUtil.getString(request, "assignField", StringPool.BLANK);
	String assignCronDescriptionField = ParamUtil.getString(request, "assignCronDescriptionField", StringPool.BLANK);
%>


<div style="min-width:700px;">
		<div id="messageBox"></div>
		<div id="alepo-tabs">
		  <ul>
		    	<li><a href="#alepo-tabs-1">Minutes</a></li>
				<li><a href="#alepo-tabs-2">Hourly</a></li>
				<li><a href="#alepo-tabs-3">Daily</a></li>
				<li><a href="#alepo-tabs-4">Weekly</a></li>
				<li><a href="#alepo-tabs-5">Monthly</a></li>
				<li><a href="#alepo-tabs-6">Yearly</a></li>
		  </ul>
		  <div id="alepo-tabs-1" title="day">
				<div id="alepo-tabs-1" title="day">
					<form method="POST" class="cronform">
					<div class="container-fluid">
					<div class="col-sm-9">
						<div class="row">
							<div class="col-sm-2 mt-2 pt-1">
								Every
							</div>
							<div class="col-sm-8">
								<input value="1" name="perminutes" class="digits required" min="1" max="60" type="text">
							</div>
							<div class="col-sm-2 mt-2 pt-1">
								minute(s)
							</div>
						</div>
					</div>
					</div>	
					</form>
				</div>
			</div>
			<div id="alepo-tabs-2" title="hour" class="cronbuilder_panel">
				<form method="POST" class="cronform">
					<div class="container-fluid">
						<div class="row">
								<div class="col-sm-2 d-flex mt-2">
									<input name="hourradio" value="1" checked="checked" type="radio" class="mr-2">
									<label>Every</label>
								</div>
								<div class="col-sm-8">
									<input value="1" name="everyhours" class="hourradio1 digits" min="1" max="24" type="text"> 
								</div>
								<div class="col-sm-2 mt-2 pt-1">
									<label>hour(s)</label>
								</div>		
						</div>
						<div class="row">
							<div class="col-sm-12 d-flex mt-1">
									<input name="hourradio" value="2" type="radio" class="mr-2">
								<label>	At</label>
							</div>	
							<div class="col-sm-6">
										<select name="everyhourathour">
											<% for(int i=0; i<24; i++){ 
												String selected = "";
												String value = "";
												if(i < 10) value = "0" + i;
												else value = i + "";
												if(i == 12) selected = "selected = selected";
											%>
												<option value="<%= i %>" <%= selected %>><%= value %></option>
											<% } %>
										</select>
							</div>
							<div class="col-sm-6">
										<select name="everyhouratminute">
											<% for(int i=0; i<60; i++){ 
												String selected = "";
												String value = "";
												if(i < 10) value = "0" + i;
												else value = i + "";
												if(i == 0) selected = "selected = selected";
											%>
												<option value="<%= i %>" <%= selected %>><%= value %></option>
											<% } %>
										</select>
							</div>
						</div>
					</div>
				</form>
			</div>
			<div id="alepo-tabs-3" title="daily" class="cronbuilder_panel">
			    <form method="POST" class="cronform">
			        <div class="container-fluid">
			            <div class="row">
			                <div class="col-sm-2 d-flex">
			                    <input id="id6b" name="dailyradio" value="1" checked="checked" class="form-check-input mt-2 pt-1 mr-2" type="radio">
			                    <label class="form-check-label" for="id6b">Every</label>
			                </div>
			                <div class="col-sm-8">
			                    <input value="1" name="perdaily" class="digits form-control dailyradio1" min="1" max="999" type="text">
			                </div>
			                <div class="col-sm-2">
			                    <label class="form-check-label" for="id6b">day(s)</label>
			                </div>
			            </div>
			            <div class="row">
			                <div class="col-sm-6 d-flex">
			                    <input id="id6d" name="dailyradio" value="2" class="form-check-input mt-2 pt-1 mr-2" type="radio">
			                    <label class="form-check-label" for="id6d">Every Week Day</label>
			                    <br>
			                    <br>
			                </div>
			            </div>
			            <div class="row">
			                <div class="col-sm-12">
			                    <div class="form-group">
			                        <label>Start time</label>
			                        <div class="row">
			                            <div class="col-sm-6">
			                                <select name="dailystarttimehour" class="form-control">
			                                    <% for (int i = 0; i < 24; i++) {
			                                        String selected = "";
			                                        String value = "";
			                                        if (i < 10) {
			                                            value = "0" + i;
			                                        } else {
			                                            value = String.valueOf(i);
			                                        }
			                                        if (i == 12) {
			                                            selected = "selected";
			                                        }
			                                    %>
			                                    <option value="<%= i %>" <%= selected %>><%= value %></option>
			                                    <% } %>
			                                </select>
			                            </div>
			                            <div class="col-sm-6">
			                                <select name="dailystarttimeminute" class="form-control">
			                                    <% for (int i = 0; i < 60; i++) {
			                                        String selected = "";
			                                        String value = "";
			                                        if (i < 10) {
			                                            value = "0" + i;
			                                        } else {
			                                            value = String.valueOf(i);
			                                        }
			                                        if (i == 0) {
			                                            selected = "selected";
			                                        }
			                                    %>
			                                    <option value="<%= i %>" <%= selected %>><%= value %></option>
			                                    <% } %>
			                                </select>
			                            </div>
			                        </div>
			                    </div>
			                </div>
			            </div>
			        </div>
			    </form>
			</div>
			<div id="alepo-tabs-4" title="week" class="cronbuilder_panel">
			    <form method="POST" class="cronform">
			        <div class="container-fluid">
			            <div class="row">
			                <div class="col-sm-6">
			                    <div class="row pb-2">
			                        <label>
			                            <input id="id76" name="weekcheckbox" class="required" value="MON" type="checkbox"> Monday
			                        </label>
			                    </div>
			                    <div class="row pb-2">
			                        <label>
			                            <input id="id77" name="weekcheckbox" class="required" value="TUE" type="checkbox"> Tuesday
			                        </label>
			                    </div>
			                    <div class="row pb-2">
			                        <label>
			                            <input id="id78" name="weekcheckbox" class="required" value="WED" type="checkbox"> Wednesday
			                        </label>
			                    </div>
			                    <div class="row pb-2">
			                        <label>
			                            <input id="id79" name="weekcheckbox" value="THU" class="required" type="checkbox"> Thursday
			                        </label>
			                    </div>
			                    <div class="row pb-2">
			                        <label>
			                            <input id="id7a" name="weekcheckbox" value="FRI" class="required" type="checkbox"> Friday
			                        </label>
			                    </div>
			                    <div class="row pb-2">
			                        <label>
			                            <input id="id7b" name="weekcheckbox" value="SAT" class="required" type="checkbox"> Saturday
			                        </label>
			                    </div>
			                    <div class="row pb-2">
			                        <label>
			                            <input id="id7c" name="weekcheckbox" value="SUN" class="required" type="checkbox"> Sunday
			                        </label>
			                    </div>
			                </div>
			                <div class="col-sm-6">
			                    <div class="row pb-2">
			                        <label>Start time</label>
			                    </div>
			                    <div class="row pb-2" id="id7d">
			                        <div class="col-sm-6">
			                            <select name="weeklystarttimehour" class="form-control">
			                                <% for (int i = 0; i < 24; i++) {
			                                    String selected = "";
			                                    String value = (i < 10) ? "0" + i : String.valueOf(i);
			                                    if (i == 12) {
			                                        selected = "selected";
			                                    }
			                                %>
			                                <option value="<%= i %>" <%= selected %>><%= value %></option>
			                                <% } %>
			                            </select>
			                        </div>
			                        <div class="col-sm-6">
			                            <select name="weeklystarttimeminute" class="form-control">
			                                <% for (int i = 0; i < 60; i++) {
			                                    String selected = "";
			                                    String value = (i < 10) ? "0" + i : String.valueOf(i);
			                                    if (i == 0) {
			                                        selected = "selected";
			                                    }
			                                %>
			                                <option value="<%= i %>" <%= selected %>><%= value %></option>
			                                <% } %>
			                            </select>
			                        </div>
			                    </div>
			                </div>
			            </div>
			        </div>
			    </form>
			</div>

			<div id="alepo-tabs-5" title="month" class="cronbuilder_panel">
				<form method="POST" class="cronform">
				  <div class="container-fluid">
				    <div class="row">
				      <div class="col-sm-1">
				        <input id="id85" name="monthradio" value="1" checked="checked" class="wicket-id84" type="radio">
				      </div>
				      <div class="col">
				        Day
				        <input value="" name="monthofday" class="digits monthradio1 form-control" min="1" max="31" type="text">
				        of every
				        <input value="" name="monthofmonth" class="digits monthradio1 form-control" min="1" max="12" type="text">
				        month(s)
				      </div>
				    </div>
				    <div class="row">
				      <div class="col-sm-1">
				        <input id="id88" name="monthradio" value="2" type="radio">
				      </div>
				      <div class="col">
				        The
				        <select name="weekofmonth2" id="id89" class="form-select">
				          <option selected="selected" value="1">First</option>
				          <option value="2">Second</option>
				          <option value="3">Third</option>
				          <option value="4">Fourth</option>
				        </select>
				        <select name="dayofmonth2" id="id8a" class="form-select">
				          <option selected="selected" value="MON">Monday</option>
				          <option value="TUE">Tuesday</option>
				          <option value="WED">Wednesday</option>
				          <option value="THU">Thursday</option>
				          <option value="FRI">Friday</option>
				          <option value="SAT">Saturday</option>
				          <option value="SUN">Sunday</option>
				        </select>
				        of every
				        <input size="3" value="1" name="monthnumberofyear" class="digits monthradio2 form-control" min="1" max="12" type="text"> month(s)
				      </div>
				    </div>
				    <div class="row">
				      <div class="col-sm-1">
				        <label>Start time</label>
				      </div>
				      <div class="col">
				        <div class="row">
				          <div class="col">
				            <select name="monthstarttimehour" class="form-select">
				              <% for(int i=0; i<24; i++) {
				                String selected = "";
				                String value = "";
				                if(i < 10) value = "0" + i;
				                else value = i + "";
				                if(i == 12) selected = "selected = selected";
				              %>
				              <option value="<%= i %>" <%= selected %>><%= value %></option>
				              <% } %>
				            </select>
				          </div>
				          <div class="col">
				            <select name="monthstarttimeminute" class="form-select">
				              <% for(int i=0; i<60; i++) {
				                String selected = "";
				                String value = "";
				                if(i < 10) value = "0" + i;
				                else value = i + "";
				                if(i == 0) selected = "selected = selected";
				              %>
				              <option value="<%= i %>" <%= selected %>><%= value %></option>
				              <% } %>
				            </select>
				          </div>
				        </div>
				      </div>
				    </div>
				  </div>
				</form>

			</div>
			<div id="alepo-tabs-6" title="year" class="cronbuilder_panel">
				<form method="POST" class="cronform">
				    <div class="container">
				        <div class="row">
				            <div class="col-sm-12">
				                <div class="row">
				                    <div class="col-sm-6">
				                        <input id="id94" name="yearradio" value="1" checked="checked" type="radio">
				                        Every
				                        <select name="yeareverymonth" id="id95" class="form-select">
				                            <option selected="selected" value="1">January</option>
				                            <option value="2">February</option>
				                            <option value="3">March</option>
				                            <option value="4">April</option>
				                            <option value="5">May</option>
				                            <option value="6">June</option>
				                            <option value="7">July</option>
				                            <option value="8">August</option>
				                            <option value="9">September</option>
				                            <option value="10">October</option>
				                            <option value="11">November</option>
				                            <option value="12">December</option>
				                        </select>
				                    </div>
				                    <div class="col-sm-6 pt-4">
				                    	<input value="1" name="yeareverymonthday" class="digits yearradio1 form-control" min="1" max="31" type="text">
				                    </div>
				                </div>
				                <div class="row">
				                    <div class="col-sm-6">
				                        <input id="id97" name="yearradio" value="2" type="radio">
				                        The
				                        <select name="yeareveryweeknumber" id="id98" class="form-select">
				                            <option selected="selected" value="1">First</option>
				                            <option value="2">Second</option>
				                            <option value="3">Third</option>
				                            <option value="4">Fourth</option>
				                        </select>
				                      </div>
				                      <div class="col-sm-6 pt-4">
				                        <select name="yeareveryweekname" id="id99" class="form-select">
				                            <option selected="selected" value="MON">Monday</option>
				                            <option value="TUE">Tuesday</option>
				                            <option value="WED">Wednesday</option>
				                            <option value="THU">Thursday</option>
				                            <option value="FRI">Friday</option>
				                            <option value="SAT">Saturday</option>
				                            <option value="SUN">Sunday</option>
				                        </select>
				                      </div>
				                      <div class="col-sm-6">
				                        of
				                        <select name="yeareverymonthname" id="id9a" class="form-select">
				                            <option selected="selected" value="1">January</option>
				                            <option value="2">February</option>
				                            <option value="3">March</option>
				                            <option value="4">April</option>
				                            <option value="5">May</option>
				                            <option value="6">June</option>
				                            <option value="7">July</option>
				                            <option value="8">August</option>
				                            <option value="9">September</option>
				                            <option value="10">October</option>
				                            <option value="11">November</option>
				                            <option value="12">December</option>
				                        </select>
				                       </div>
				                    </div>
				                </div>
				                <div class="col-sm-12">
				                <div class="row">
				                    <div class="col-sm-12">
				                    <br>
				                        Start time
				                    </div>
				                    <div class="col-sm-6">
				                        <select name="yearstarttimehour" class="form-select">
				                            <% for(int i=0;i<24; i++){ 
				                            String selected = "";
				                            String value = "";
				                            if(i <10) value = "0"+i;
				                            else value = i+"";
				                            if(i ==12) selected = "selected = selected";
				                            %>
				                            <option value="<%=i %>" <%=selected %>><%=value %></option>
				                            <% } %>
				                        </select>
				                    </div>
				                    <div class="col-sm-6">
				                        <select name="yearstarttimeminute" class="form-select">
				                            <% for(int i=0;i<60; i++){ 
				                            String selected = "";
				                            String value = "";
				                            if(i <10) value = "0"+i;
				                            else value = i+"";
				                            if(i ==0) selected = "selected = selected";
				                            %>
				                            <option value="<%=i %>" <%=selected %>><%=value %></option>
				                            <% } %>
				                        </select>
				                    </div>
				                </div>
				                </div>
				            </div>
				        </div>
				    </div>
				</form>
			</div>	
		</div>
		<form id="cron-fm" onsuccess="onSuccessExecuteCron" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" name="<portlet:namespace/>cronExpression" value="" />
		<div class="actions px-3 pt-3">
			<button class="edit-button" type="submit" onclick="return triggerGenerateExpression();"><i class="fa-sharp-duotone fa-solid fa-gear btn-icon"></i><liferay-ui:message key="GENERATE_CRON_EXPRESSION" />
			</button>
		</div>
		</form>
<div class="resultDiv px-3" style="display:none">
    <fieldset>
        <legend>Result</legend>
        <div class="row">
            <div class="col-md-6">
                <label>Cron format</label>
            </div>
            <div class="col-md-6">
                <b><span id="expression"></span></b>
            </div>
        </div>
        <div class="row">
            <div class="col-md-6">
                <label>Cron description</label>
            </div>
            <div class="col-md-6">
                <span id="crondescription"></span>
            </div>
        </div>
        <div class="row">
            <div class="col-md-6">
                <label>Start time</label>
            </div>
            <div class="col-md-6">
                <span id="startdate"></span>
            </div>
        </div>
        <div class="row">
            <div class="col-md-6">
                <label>Next scheduled dates</label>
            </div>
            <div class="col-md-6">
                <span id="nextfiredates"></span>
            </div>
        </div>
        <input type="hidden" id="finalExpression" value="" />
        <input type="hidden" id="finalExpressionDescription" value="" />
    </fieldset>
</div>

<% 	if(popupMode) { %>
	<% 	if(!StringUtils.isEmpty(assignField)){ %>
<!-- 			<input type="button" value="Select and Close" class="add-button float-right" id="select_and_savebut" style="display:none;" onClick="assingValueToParentField();closePopup('cronDialog');"> -->
			<button class="add-button float-right" type="submit" id="select_and_savebut" style="display:none;" onclick="assingValueToParentField();closePopup('cronDialog');"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SELECT_AND_CLOSE" />
		</button>
	<% 	} %>
<!-- 	<input type="button" value="Close" class="float-right" id="cancel-button" onClick="closePopup('cronDialog');"> -->
	<button class="cancel-button float-right" type="button" id="cancel-button"  onclick="closePopup('cronDialog');"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE" />
		</button>
<%	} %>
<script type="text/javascript">
	$(document).ready(function(){
		makeAjaxSubmit('cron-fm',true,true,false, false, true);
		var $tabs = $( "#alepo-tabs" ).tabs(
				{
					select: function( index ) {
						$(".cronform").each(function(){
							this.reset();
						});
						$("#messageBox .error,.response").remove();
						$(".cronbuilder_panel input.error,.cronbuilder_panel select.error").removeClass("error");
						$(".cronbuilder_panel input[type=text].required").each(function(){
							$(this).removeClass("required");
						});
						$("[name=perminutes]").addClass("required");
						$(".resultDiv").hide();
						<% if(popupMode && !StringUtils.isEmpty(assignField)){ %>
								$("#select_and_savebut").hide();
						<% }%>
					}
				}
		);		
		var $current_tab = $('#'+$('a',$("#alepo-tabs ul li.ui-tabs-active")).attr('href').replace('#',''));
		var checkedRadio  = $("[type=radio]:checked",$current_tab);
		if(checkedRadio.length> 0 ){
			var classtomarkReq = $(checkedRadio).attr("name")+$(checkedRadio).val();
			$("input."+classtomarkReq).each(function(){
				$(this).addClass("required");
			});
		}

		$("[type=radio]").click(function(){
			var $current_tab = $('#'+$('a',$("#alepo-tabs ul li.ui-tabs-active")).attr('href').replace('#',''));
			$("#messageBox .error,.response").remove();
			$(".cronbuilder_panel input.error,.cronbuilder_panel select.error").removeClass("error");
			$(".cronbuilder_panel input[type=text].required").each(function(){
				$(this).removeClass("required");
			});
			$("[name=perminutes]").addClass("required");
			var checkedRadio  = $("[type=radio]:checked",$current_tab);
			if(checkedRadio.length> 0 ){
				var classtomarkReq = $(checkedRadio).attr("name")+$(checkedRadio).val();
				$("input."+classtomarkReq).each(function(){
					$(this).addClass("required");
				});
			}
		});
		$(".cronform").each(function(){
			$(this).validate(
					{
						errorLabelContainer: "#messageBox"
					}
				);
		});
	});
	
	function assingValueToParentField()
	{
		$(window.parent.document).find('<%=assignField%>').val($("#finalExpression").val())
		$(window.parent.document).find('<%=assignCronDescriptionField%>').val($("#finalExpressionDescription").val());
	}
	
	function triggerGenerateExpression()
	{		
		var $current_tab = $('#'+$('a',$("#alepo-tabs ul li.ui-tabs-active")).attr('href').replace('#',''));
		//var currentTabId = '#'+$('a',$("#tabs ul li.current")).attr('href').replace('#','');
		//var $current_tab = $(currentTabId);
		$("#messageBox .error,.response").remove();
		$(".cronbuilder_panel input.error,.cronbuilder_panel select.error").removeClass("error");
		$(".cronbuilder_panel input[type=text].required").each(function(){
			$(this).removeClass("required");
		});	
		$("[name=perminutes]").addClass("required");
		var checkedRadio  = $("[type=radio]:checked",$current_tab);
		if(checkedRadio.length> 0 ){
			var classtomarkReq = $(checkedRadio).attr("name")+$(checkedRadio).val();
			$("input."+classtomarkReq).each(function(){
				$(this).addClass("required");
			});
		}
		if($("form",$current_tab).valid()){
				var cronExpression = generateCronExpression($current_tab);
				$("#crondescription").html(cronDes);
				$("#finalExpressionDescription").val($("#crondescription").html());
				if(cronExpression!=''){
					$("[name=<portlet:namespace/>cronExpression]").val(cronExpression);
					return true;
				}
		}
		return false;
	}
	
	function generateCronExpression($currentTab)
	{
		cronDes = "";
		$(".resultDiv").hide();
		<% if(popupMode && !StringUtils.isEmpty(assignField)){ %>
				$("#select_and_savebut").hide();
		<% }%>
		var type = $currentTab.attr('title');
		switch(type){
			case 'day' :
				cronDes = "Starting from 0th minute of every hour, Every "+$("[name=perminutes]").val() +" minute(s)";
				return "0 0/"+$("[name=perminutes]").val()+" * 1/1 * ? *";
				
			break; 
			case 'hour' :
				if($("[name=hourradio]:checked").val()==1){
					cronDes = "Starting from 00:00, Every "+$("[name=everyhours]").val() +" hour(s) ";
					return "0 0 0/"+$("[name=everyhours]").val()+" 1/1 * ? *";
				}else{
					cronDes = "Every Day at "+$("[name=everyhourathour] option:selected").text()+":"+$("[name=everyhouratminute] option:selected").text()+"";
					return "0 "+$("[name=everyhouratminute]").val()+" "+$("[name=everyhourathour]").val()+" 1/1 * ? *";
				}
			break; 
			case 'daily' :
				if($("[name=dailyradio]:checked").val()==1){
					cronDes = "Every "+ $("[name=perdaily]").val() +" day(s) at "+$("[name=dailystarttimehour] option:selected").text()+":"+$("[name=dailystarttimeminute] option:selected").text();
					return "0 "+$("[name=dailystarttimeminute]").val()+" "+$("[name=dailystarttimehour]").val()+" 1/"+$("[name=perdaily]").val()+" * ? *";
				}else{
					cronDes = "Every day at "+$("[name=dailystarttimehour] option:selected").text()+":"+$("[name=dailystarttimeminute] option:selected").text();
					return "0 "+$("[name=dailystarttimeminute]").val()+" "+$("[name=dailystarttimehour]").val()+" ? * MON-FRI *";
				}
			break; 
			case 'week' :
				var selectedWeeks = "";
				var selectedWeeksVal = "";
				$("[name=weekcheckbox]:checked").each(function(){
					selectedWeeks += selectedWeeks==""?$(this).val():","+$(this).val();
					selectedWeeksVal += selectedWeeksVal==""?$.trim($(this).parent().next().text()):","+$.trim($(this).parent().next().text());
				});
				cronDes = "Every "+ selectedWeeksVal+" at "+$("[name=weeklystarttimehour] option:selected").text()+":"+$("[name=weeklystarttimeminute] option:selected").text();
				return "0 "+$("[name=weeklystarttimeminute]").val()+" "+$("[name=weeklystarttimehour]").val()+" ? * "+selectedWeeks+" *";
			break;
			case 'month' :
				if($("[name=monthradio]:checked").val()==1){
					cronDes = "Day "+ $("[name=monthofday]").val()+" of every "+$("[name=monthofmonth]").val()+" month(s) at "+ $("[name=monthstarttimehour] option:selected").text()+":"+$("[name=monthstarttimeminute] option:selected").text();
					return "0 "+$("[name=monthstarttimeminute]").val()+" "+$("[name=monthstarttimehour]").val()+" "+$("[name=monthofday]").val()+" 1/"+$("[name=monthofmonth]").val()+" ? *";
				}else{
					cronDes = "The "+ $("[name=weekofmonth2] option:selected").text()+" "+$("[name=dayofmonth2] option:selected").text()+" of every "+$("[name=monthnumberofyear]").val()+" month(s) at "+ $("[name=monthstarttimehour] option:selected").text()+":"+$("[name=monthstarttimeminute] option:selected").text();
					return "0 "+$("[name=monthstarttimeminute]").val()+" "+$("[name=monthstarttimehour]").val()+" ? 1/"+$("[name=monthnumberofyear]").val()+" "+$("[name=dayofmonth2]").val()+"#"+$("[name=weekofmonth2]").val()+" *";
				}
			break;
			case 'year' :
				if($("[name=yearradio]:checked").val()==1){
					cronDes = "Every "+$("[name=yeareverymonthday]").val()+"-"+$("[name=yeareverymonth] option:selected").text()+" at "+ $("[name=yearstarttimehour] option:selected").text()+":"+$("[name=yearstarttimeminute] option:selected").text();
					return "0 "+$("[name=yearstarttimeminute]").val()+" "+$("[name=yearstarttimehour]").val()+" "+$("[name=yeareverymonthday]").val()+" "+$("[name=yeareverymonth]").val()+" ? *";
				}else{
					cronDes = "The "+$("[name=yeareveryweeknumber] option:selected").text()+" "+$("[name=yeareveryweekname] option:selected").text()+" of "+$("[name=yeareverymonthname] option:selected").text()+" at "+ $("[name=yearstarttimehour] option:selected").text()+":"+$("[name=yearstarttimeminute] option:selected").text();
					return "0 "+$("[name=yearstarttimeminute]").val()+" "+$("[name=yearstarttimehour]").val()+" ? "+$("[name=yeareverymonthname]").val()+" "+$("[name=yeareveryweekname]").val()+"#"+$("[name=yeareveryweeknumber]").val()+" *";
				}
			break; 
		}
		return '';
	}
	
	function onSuccessExecute(data)
	{
		$("#startdate").html(data.additional.startDate);
		$("#nextfiredates").html(data.additional.nextFireDates);
		$("#expression").html(data.additional.cronExpression);
		$("#finalExpression").val(data.additional.cronExpression);
		$(".resultDiv").show();
		$(".response").remove();
		<% if(popupMode && !StringUtils.isEmpty(assignField)){ %>
				$("#select_and_savebut").show();
		<% }%>
	}
	
	var cronDes;
</script>
<style>

#messageBox .error {
    background: url("/wintersky-theme/images/messages/error.png") no-repeat scroll 6px 50% #fdd;
    border: 1px solid #f00;
    display: block;
    font-weight: bold;
    margin: 2px auto 14px;
    padding: 6px 6px 6px 30px;
    text-align: left;
}
#messageBox .error br{
	line-height:0px;
}
.ui-tabs {
    margin: 5px 0 0;
    padding: 0 15px;
}

.cronbuilder_panel input.error,  .cronbuilder_panel select.error{
    background-color: #ffffd5;
    border: 2px solid red;
    outline:2px solid red;
    color: red;
    margin: 0;
}


.resultTable td{
	padding:4px 35px 4px 0;	
}
tr{
	display: flex
}
td{
	display: flex
}
</style>