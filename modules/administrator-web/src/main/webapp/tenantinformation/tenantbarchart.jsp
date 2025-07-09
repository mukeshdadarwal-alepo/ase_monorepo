<%@ include file="../init.jsp"%>
<%@page import="java.util.*"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.alepo.se.workflow.utils.SqlQueriesUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.json.JSONArray"%>

<%
	String tenantUserCountQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.TENANT.USER_COUNT_BY_TENANT");
	tenantUserCountQuery = tenantUserCountQuery.replace("${DEFAULT_TENANT_WEB_ID}", "'" + PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID) + "'");
	List<Object> perTenantUserCountList = CustomQueryLocalServiceUtil.queryResultSet(tenantUserCountQuery, null, null, null);
	JSONArray dataArray = JSONFactoryUtil.createJSONArray();
	for (Object obj : perTenantUserCountList) {
	    Object[] row = (Object[]) obj;
	    JSONObject dataPoint = JSONFactoryUtil.createJSONObject();
        dataPoint.put("tenant", row[0]);
        dataPoint.put("users",row[1]);
        dataArray.put(dataPoint);
	}
    String chartData = dataArray.toString();
%>

<div class="container-fluid">
    <div class="row">
        <div class="col-12">
            <div class="data-card" style="background: white;">
                <div class="card-title" style="color: #000000; font-weight: bold;">
                    <liferay-ui:message key="TENANT_DISTRIBUTION_CHART" />
                </div>
                <div class="card-body p-3">
                    <div class="chart-container" style="position: relative; height:400px; width:100%;">
                        <canvas id="tenantSubscribersChart"></canvas>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/chart.js@3.9.1/dist/chart.min.js"></script>

<script type="text/javascript">
    jQuery(document).ready(function() {
        var allChartData = <%= chartData %>;
        var tenantSubscribersChart;
        
        rendertenantSubscribersChart();
    
        function rendertenantSubscribersChart() {
            if (tenantSubscribersChart) {
                tenantSubscribersChart.destroy();
            }
            
            var labels = allChartData.map(function(item) {
                return item.tenant;
            });
            
            var userData = allChartData.map(function(item) {
                return item.users;
            });
            
            var ctx = document.getElementById('tenantSubscribersChart').getContext('2d');
            
            var barWidth;
            if (labels.length <= 15) {
                barWidth = 25;
            } else {
                barWidth = Math.max(8, Math.floor(ctx.canvas.width / (labels.length * 2) / 2));
            }
            
            tenantSubscribersChart = new Chart(ctx, {
                type: 'bar',
                data: {
                    labels: labels,
                    datasets: [
                        {
                            label: 'Subscribers',
                            data: userData,
                            backgroundColor: 'rgba(255, 112, 67, 0.6)',
                            borderColor: 'rgba(244, 81, 30, 1)',
                            borderWidth: 1,
                            borderRadius: 6,
                            hoverBackgroundColor: 'rgba(244, 81, 30, 0.8)',
                            barThickness: barWidth
                        }
                    ]
                },
                options: {
                    responsive: true,
                    maintainAspectRatio: false,
                    plugins: {
                        legend: {
                            position: 'bottom',
                            labels: {
                                usePointStyle: true,
                                boxWidth: 10
                            }
                        },
                        title: {
                            display: false
                        },
                        tooltip: {
                            padding: 12,
                            cornerRadius: 8,
                            callbacks: {
                                label: function(context) {
                                    var label = context.dataset.label || '';
                                    if (label) {
                                        label += ': ';
                                    }
                                    label += formatNumberWithCommas(context.raw);
                                    return label;
                                },
                                title: function(context) {
                                    return context[0].label;
                                }
                            }
                        }
                    },
                    scales: {
                        y: {
                            beginAtZero: true,
                            grid: {
                                display: true
                            },
                            ticks: {
                                stepSize: 1,
                                precision: 0,
                                padding: 10,
                                callback: function(value) {
                                    return Math.round(value);
                                }
                            },
                            title: {
                                display: true,
                                text: 'Count',
                                padding: {
                                    bottom: 10
                                }
                            }
                        },
                        x: {
                            grid: {
                                display: false
                            },
                            ticks: {
                                padding: 5,
                                maxRotation: 45,
                                minRotation: 45
                            }
                        }
                    },
                    animation: {
                        duration: 800,
                        easing: 'easeOutQuart'
                    },
                    hover: {
                        mode: 'index',
                        intersect: false
                    },
                    layout: {
                        padding: {
                            left: 10,
                            right: 10,
                            top: 20,
                            bottom: 10
                        }
                    }
                }
            });
            
            addDataValueLabels(tenantSubscribersChart);
        }
        
        function addDataValueLabels(chart) {
            const originalDraw = chart.draw;
            
            chart.draw = function() {
                originalDraw.apply(this, arguments);
                
                const ctx = chart.ctx;
                const datasets = chart.data.datasets;
                const metasets = chart._metasets;
                
                ctx.save();
                ctx.textAlign = 'center';
                ctx.fillStyle = '#000000';
                
                datasets.forEach((dataset, i) => {
                    const meta = metasets[i];
                    
                    meta.data.forEach((bar, index) => {
                        const data = dataset.data[index];
                        const formattedData = formatNumberWithCommas(data);
                        
                        ctx.fillText(formattedData, bar.x, bar.y - 10);
                    });
                });
                
                ctx.restore();
            };
            
            chart.update();
        }
        
        function formatNumberWithCommas(number) {
            if (isNaN(number) || number === undefined || number === null) {
                return ''; 
            }
            if (number === 0) {
                return '0'; 
            }
            return number.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
        }
    });
</script>