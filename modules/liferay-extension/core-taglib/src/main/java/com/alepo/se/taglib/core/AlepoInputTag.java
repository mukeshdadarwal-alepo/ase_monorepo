/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.core;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class AlepoInputTag extends support to create the custom Alepo input tags.
 */
public class AlepoInputTag extends AlepoTagSupport
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The name. */
    private String name;


    /**
     * Returns the name.
     *
     * @return the name
     */
    public String getName()
    {
        return name;
    }


    /**
     * Sets the name.
     *
     * @param name the new name
     */
    public void setName(String name)
    {
        this.name = name;
    }


    /**
     * Returns the element identifier.
     *
     * @return the element identifier
     */
    public String getElementIdentifier()
    {
        if (StringUtils.isNotBlank(getId()))
        {
            return getId();
        }
        return getName();
    }
}
