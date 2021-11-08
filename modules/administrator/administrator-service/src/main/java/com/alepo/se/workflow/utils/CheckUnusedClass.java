/**
 * 
 */
package com.alepo.se.workflow.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * @author alepo
 * 
 */
public class CheckUnusedClass
{

    private Log logger = LogFactoryUtil.getLog(CheckUnusedClass.class);


    /**
     * 
     */
    public CheckUnusedClass()
    {
        logger.info("Call CheckUnusedClass");
    }
    
    public void checkUnusedMethod()
    {
        logger.info("Check unused methd CheckUnusedClass");
    }
    
    public int checkIntUnusedMethod()
    {
        logger.info("Check unused methd CheckUnusedClass");
        return 0;
    }
}
