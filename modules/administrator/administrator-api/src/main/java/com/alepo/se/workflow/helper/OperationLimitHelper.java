package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.model.OperationLimits;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


/**
 * Provides utility methods for handling operation limit configurations.
 *
 * The OperationLimitHelper class is designed to assist in the processing and management
 * of operation limit settings. It contains static methods that help in converting between
 * different object types and in performing common tasks related to operation limits
 * within the system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class OperationLimitHelper
{

    /**
     * Retrieves the configuration settings for operation limits as a value object.
     *
     * This method takes an OperationLimits object and converts it into an
     * OperationLimitVO, which is a value object representation containing the
     * configuration settings. This is typically used to transfer data between different
     * layers of an application.
     *
     * @param operationLimitObj The OperationLimits object to be converted.
     * @return The OperationLimitVO containing the configuration
     *         settings. 
 *
 * @AIGeneratedComment.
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
