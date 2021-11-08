/**
 * 
 */
package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.model.OperationLimits;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


/**
 * @author kailas.chougule
 *
 */
public final class OperationLimitHelper
{

    /**
     * This method create the Operation limit VO object based on limit configuration.
     * 
     * @param operationLimitObj
     * @return
     */
    public static OperationLimitVO getOperationLimitConfiguration(OperationLimits operationLimitObj)
    {
        OperationLimitVO limitVO = new OperationLimitVO();
        List<String> limitList = Stream.of(operationLimitObj.getLimitConfiguration().split(",")).collect(Collectors.toList());
        for (String obj : limitList)
        {
            List<String> nonZeroList = limitVO.getNonZeroList();
            String[] conf = obj.split("-");
            switch (conf[0])
            {
                case "DAY" :
                    limitVO.setLimitPerDay(GetterUtil.getInteger(conf[1], 0));
                    if (limitVO.getLimitPerDay() > 0)
                        nonZeroList.add("DAY");
                    break;
                case "WEEK" :
                    limitVO.setLimitPerWeek(GetterUtil.getInteger(conf[1], 0));
                    if (limitVO.getLimitPerWeek() > 0)
                        nonZeroList.add("WEEK");
                    break;
                case "MONTH" :
                    limitVO.setLimitPerMonth(GetterUtil.getInteger(conf[1], 0));
                    if (limitVO.getLimitPerMonth() > 0)
                        nonZeroList.add("MONTH");
                    break;
                case "YEAR" :
                    limitVO.setLimitPerYear(GetterUtil.getInteger(conf[1], 0));
                    if (limitVO.getLimitPerYear() > 0)
                        nonZeroList.add("YEAR");
                    break;
            }
        }
        return limitVO;
    }
}
