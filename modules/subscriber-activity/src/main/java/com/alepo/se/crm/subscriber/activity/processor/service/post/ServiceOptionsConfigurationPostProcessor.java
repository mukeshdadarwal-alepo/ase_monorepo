/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.service.post;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.pc.constants.FeesTypeGLCodeConstant;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Component(service = RequestProcessorAbstract.class)
public class ServiceOptionsConfigurationPostProcessor extends RequestProcessorAbstract {

	 /**
     * Instantiates a new service options configuration post processor.
     * 
     * @throws Exception the exception
     */
	public ServiceOptionsConfigurationPostProcessor() throws Exception {
		super(null, false);
		// TODO Auto-generated constructor stub
	}

	@SuppressWarnings("unchecked")
	@Override
	protected DelegateResponse processRequest(DelegateContext ctx) {
		DelegateResponse response = getNewResponseObject();
		List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
		try{
			ServiceOptionContractFees contractDepositFee = null, contractSetupfee = null, contractPeriodfee = null;
			long contractIndex = 0;
			if (ctx.containsKey("contractIndex"))
				contractIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("contractIndex")));
			if (ctx.containsKey("rowMap"))
			{
				Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");

				for (int i = 0; i < maps.length; i++)
				{
					Map<String, String> tempMap = maps[i];
					
					List<ServiceParameters> serviceParamter = ServiceParametersLocalServiceUtil.getAllParameters(
							Integer.valueOf(tempMap.get("serviceIndex")),
							Integer.valueOf(tempMap.get("serviceOptionIndex")));
					logger_.debug("service parameters:"+serviceParamter);
					final StringBuilder parameter = new StringBuilder();
					for (ServiceParameters sp : serviceParamter) {

						parameter.append("@@");
						parameter.append("parameterName=").append(sp.getParameterName());
						parameter.append(";defaultValue=").append(sp.getDefaultValue());
						parameter.append(";accessMode=").append(sp.getAccessMode());
						parameter.append(";inventoryType=").append(sp.getInventoryTypeIndex());
						if (sp.getInventoryTypeIndex()!=0){
							InventoryType inventoryItem = InventoryTypeLocalServiceUtil
									.getInventoryType(Long.valueOf(sp.getInventoryTypeIndex()));
							parameter.append(";inventoryItem=").append(inventoryItem.getInventoryTypeName());	
						}
						parameter.append(";valueInputControl=").append(sp.getValueInputControl());
						parameter.append(";maxLength=").append("50");
						parameter.append(";displayType=").append(sp.getDisplayType());
						parameter.append(";validation=").append(sp.getValidation());
						parameter.append(";externalProcessor=").append(sp.getExternalProcessor());
						parameter.append(";isIdentifierForAddon=").append(sp.isIdentifierForAddon());
						parameter.append(";packageName=").append(sp.getPackageName());
						parameter.append(";regex=").append(sp.getRegex());

					}
					logger_.debug("service parameters appended in the output:"+serviceParamter);
					if (serviceParamter.size()!=0){
						tempMap.put("serviceParameters", parameter.substring(2));
					}
					else{
						tempMap.put("serviceParameters","");
					}

					String serviceOptionIndex = GetterUtil.get(tempMap.get("serviceOptionIndex"), "");
					
					DynamicQuery feesQuery = DynamicQueryFactoryUtil.forClass(ServiceOptionsFees.class).add(
							PropertyFactoryUtil.forName("serviceOptionIndex").eq(Long.valueOf(serviceOptionIndex)));
					List<ServiceOptionsFees> allFees = (List) ServiceOptionsFeesLocalServiceUtil
							.dynamicQuery(feesQuery);

					if (allFees.size() > 0) {

						for (ServiceOptionsFees fees : allFees) {

							if (fees != null) {

								List<Integer> existingFees = Arrays.asList(10, 11, 18);
								Integer feeTypeIndex = (int) fees.getFeeTypeIndex();

								if (!existingFees.contains(feeTypeIndex)) {

									FeesType newFeesType = FeesTypeLocalServiceUtil.getFeesType(feeTypeIndex);

									String feeName = newFeesType.getName();
									feeName = feeName.replaceAll("\\s", "");
									char c[] = feeName.toCharArray();
									c[0] = Character.toLowerCase(c[0]);
									String newFeesName = new String(c);

									ServiceOptionContractFees contractNewFee = null;
									if (contractIndex != 0) {
										contractNewFee = ServiceOptionContractFeesLocalServiceUtil
												.findByContractSpecificFee(Long.parseLong(serviceOptionIndex),
														newFeesType.getGlCode(), contractIndex);
									}

									String feeAmount = "";
									if (contractNewFee != null) 
									{
										feeAmount = GetterUtil.get(String.valueOf(contractNewFee.getFeeAmount()), "0");
									} 
									else 
									{
										feeAmount = GetterUtil.get(String.valueOf(fees.getFeeAmount()), "0");
									}
									tempMap.put(newFeesName, String.format("%.2f", Float.parseFloat(feeAmount)));
								}
							}
						}
					}
					
					
					 if (contractIndex != 0)
		             {
		                 contractDepositFee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(Long.parseLong(serviceOptionIndex),
		                         FeesTypeGLCodeConstant.DEPOSIT_FEE, contractIndex);
		                 contractSetupfee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(Long.parseLong(serviceOptionIndex),
		                         FeesTypeGLCodeConstant.SERVICE_SETUP_FEE, contractIndex);
		                 contractPeriodfee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(Long.parseLong(serviceOptionIndex),
		                         FeesTypeGLCodeConstant.SERVICE_PERIOD_FEE, contractIndex);
		             }
					ServiceOptionsFees setupfee = ServiceOptionsFeesLocalServiceUtil
							.findByServiceOptionAndFeeTypeGLCode(Long.parseLong(serviceOptionIndex), FeesTypeGLCodeConstant.SERVICE_SETUP_FEE);
					if (contractSetupfee != null)
                    {
                        String setupfeeStr = GetterUtil.get(String.valueOf(contractSetupfee.getFeeAmount()), "0");
                        tempMap.put("setupFees", String.format("%.2f", Float.parseFloat(setupfeeStr)));
                    }
                    else if (setupfee != null)
					{
						String setupfeeStr = GetterUtil.get(String.valueOf(setupfee.getFeeAmount()), "0");
						tempMap.put("setupFees", String.format("%.2f", Float.parseFloat(setupfeeStr)));
					}
					ServiceOptionsFees periodfee = ServiceOptionsFeesLocalServiceUtil
							.findByServiceOptionAndFeeTypeGLCode(Long.parseLong(serviceOptionIndex), FeesTypeGLCodeConstant.SERVICE_PERIOD_FEE);
					if (contractPeriodfee != null)
                    {
                        String periodfeeStr = GetterUtil.get(String.valueOf(contractPeriodfee.getFeeAmount()), "0");
                        tempMap.put("periodFees", String.format("%.2f", Float.parseFloat(periodfeeStr)));
                    }
                    else if (periodfee != null)
					{
						String periodfeeStr = GetterUtil.get(String.valueOf(periodfee.getFeeAmount()), "0");
						tempMap.put("periodFees", String.format("%.2f", Float.parseFloat(periodfeeStr)));
					}              
					ServiceOptionsFees depositFee = ServiceOptionsFeesLocalServiceUtil
							.findByServiceOptionAndFeeTypeGLCode(Long.parseLong(serviceOptionIndex), FeesTypeGLCodeConstant.DEPOSIT_FEE);
					 if (contractDepositFee != null)
                     {
						 String depositfeeStr = GetterUtil.get(String.valueOf(contractDepositFee.getFeeAmount()), "0");
						 tempMap.put("depositFees", String.format("%.2f", Float.parseFloat(depositfeeStr)));
                     }else if (depositFee != null)
					{
						String depositfeeStr = GetterUtil.get(String.valueOf(depositFee.getFeeAmount()), "0");
						tempMap.put("depositFees", String.format("%.2f", Float.parseFloat(depositfeeStr)));
					}

					if (contractIndex != 0) {
						
						String query = SqlQueriesUtil.getInstance().getQuery("ServiceOptionContractAssociation.list");
						query = query.replace("[SELECT_CLAUSE]", "SERVICEOPTIONCONTRACTFEEINDEX");
						query = query.replace("[WHERE_CLAUSE]", "contractIndex = " + contractIndex + " AND "
								+ "serviceOptionIndex = " + serviceOptionIndex);
						
						logger_.info("Executing query to check the association of contract with Service Option"+query);
						
						List<Object[]> checkContractAssociated = (List) CustomQueryLocalServiceUtil.queryResultSet(
								query, 0,
								ServiceOptionContractFeesLocalServiceUtil.getServiceOptionContractFeesesCount());
						
						if (checkContractAssociated.size() > 0) {
							mapObj.add(tempMap);
						}
					} else {
						mapObj.add(tempMap);
					}
				}
			}
		
		}catch(Exception e){
			logger_.error(e);
		}
		response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
		response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
		return response;
	}

}
