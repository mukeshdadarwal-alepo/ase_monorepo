package com.alepo.se.taglib.core;

import org.apache.commons.lang.StringUtils;


/**
 * The AlepoInputTag class extends the functionality of AlepoTagSupport to provide
 * additional features specific to input elements.
 *
 * This class represents input elements within the Alepo system's user interface and
 * handles their behaviors, such as data validation and processing user input. It is a
 * critical component in the system's tag-based configuration approach, allowing for
 * dynamic and flexible UI designs.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AlepoInputTag extends AlepoTagSupport
{

    private static final long serialVersionUID = 1L;
    private String name;


    /**
     * Retrieves the name of the AlepoInputTag element. The name is a unique identifier
     * used within the Alepo system to reference this element.
     *
     * @return The name of the AlepoInputTag element.
     *
     * @AIGeneratedComment.
     */
    public String getName()
    {
        return name;
    }


    /**
     * Sets the name of the AlepoInputTag element. The name is used to reference the
     * element in the Alepo system's configuration and should be unique.
     *
     * @param name The name to assign to the AlepoInputTag element.
     *
     * @AIGeneratedComment.
     */
    public void setName(String name)
    {
        this.name = name;
    }


    /**
     * Retrieves the unique identifier for the current element in the Alepo tag structure.
     * This identifier is used to differentiate between various elements within the Alepo
     * system's tag-based configuration.
     *
     * @return The unique identifier string for the element.
     *
     * @AIGeneratedComment.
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
