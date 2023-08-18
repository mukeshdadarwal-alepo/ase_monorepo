<#if has_navigation && is_setup_complete>
    <button aria-controls="navigationCollapse" aria-expanded="false" aria-label="Toggle navigation" class="navbar-toggler navbar-toggler-right" data-target="#navigationCollapse" data-toggle="liferay-collapse" type="button">
        <span class="navbar-toggler-icon"></span>
    </button>
    <nav class="navbar navbar-expand-lg flex-nowrap navbar-dark" id="main_navbar">
        <div class="collapse navbar-collapse" id="navigationCollapse">
            <ul class="navbar-nav mr-auto">
                <#list nav_items as nav_item>
                    <#assign
                        nav_item_attr_has_popup = ""
                        nav_item_css_class = ""
                        nav_item_layout = nav_item.getLayout()
                    />

                    <#if nav_item.isSelected()>
                        <#assign
                            nav_item_attr_has_popup = "aria-haspopup='true'"
                            nav_item_css_class = "selected"
                        />
                    </#if>

                    <#if nav_item.hasChildren()>
                        <#assign
                            nav_URL = "#"
                            item_dropdown_css = "dropdown"
                        />
                    <#else>
                        <#assign
                            nav_URL = nav_item.getURL()
                            item_dropdown_css = ""
                        />
                    </#if>

                    <li class="nav-item ${item_dropdown_css} ${nav_item_css_class}" id="layout_${nav_item.getLayoutId()}">
                        <a class="nav-link" href="${nav_URL}" ${nav_item.getTarget()} >
                            <span><@liferay_theme["layout-icon"] layout=nav_item_layout /> ${nav_item.getName()} </span>
                        </a>

                        <#if nav_item.hasChildren()>
                        <ul class="dropdown-menu" aria-labelledby="layout_${nav_item.getLayoutId()}">

                            <#list nav_item.getChildren() as nav_child>
                                <#assign
                                    nav_child_css_class = "navlevel"
                                />

                                <#if nav_child.isSelected()>
                                    <#assign
                                        nav_child_css_class = "selected"
                                    />
                                </#if>

                                <#if nav_child.hasChildren()>
                                    <#assign
                                        nav_child_item_dropdown_css = "dropdown"
                                    />
                                <#else>
                                    <#assign
                                        nav_child_item_dropdown_css = "navlevelitem"
                                    />
                                </#if>

                                <li class="${nav_child_item_dropdown_css} ${nav_child_css_class}" id="layout_${nav_child.getLayoutId()}">
                                    <a class="dropdown-item" href="${nav_child.getURL()}" ${nav_child.getTarget()}>${nav_child.getName()}<span class="float-right">${nav_child.hasChildren()?string('<i class="fa-solid fa-caret-right fa-xs"></i>', '')}</span></a>

                                    <#if nav_child.hasChildren()>
                                        <ul class="dropdown-menu" aria-labelledby="layout_${nav_child.getLayoutId()}">
                                            <#list nav_child.getChildren() as nav_level1_child>
                                               <#assign
                                            nav_level1_child_css_class = "navlevel1"
                                        />

                                        <#if nav_level1_child.isSelected()>
                                            <#assign
                                                nav_level1_child_css_class = "selected"
                                            />
                                        </#if>

                                        <#if nav_level1_child.hasChildren()>
                                            <#assign
                                                nav_level1_child_item_dropdown_css = "dropdown"
                                            />
                                        <#else>
                                            <#assign
                                                nav_level1_child_item_dropdown_css = "navlevel1item"
                                            />
                                        </#if>

                                        <li class="${nav_level1_child_item_dropdown_css} ${nav_level1_child_css_class}" id="layout_${nav_level1_child.getLayoutId()}">
                                            <a class="dropdown-item" href="${nav_level1_child.getURL()}" ${nav_level1_child.getTarget()}>${nav_level1_child.getName()} <span class="float-right">${nav_level1_child.hasChildren()?string('<i class="fa-solid fa-caret-right fa-xs"></i>', '')}</span></a>

                                            <#if nav_level1_child.hasChildren()>
                                                <ul class="dropdown-menu" aria-labelledby="layout_${nav_level1_child.getLayoutId()}">
                                                    <#list nav_level1_child.getChildren() as nav_level2_child>
                                                        <#assign
                                                            nav_level2_child_css_class = "navlevel2"
                                                        />

                                                        <#if nav_level2_child.isSelected()>
                                                            <#assign
                                                                nav_level2_child_css_class = "selected"
                                                            />
                                                        </#if>

                                                        <#if nav_level2_child.hasChildren()>
                                                            <#assign
                                                                nav_level2_child_item_dropdown_css = "dropdown"
                                                            />
                                                        <#else>
                                                            <#assign
                                                                nav_level2_child_item_dropdown_css = "navlevel2item"
                                                            />
                                                        </#if>

                                                        <li class="${nav_level2_child_item_dropdown_css} ${nav_level2_child_css_class}" id="layout_${nav_level2_child.getLayoutId()}">
                                                            <a class="dropdown-item" href="${nav_level2_child.getURL()}" ${nav_level2_child.getTarget()}>${nav_level2_child.getName()}</a>

                                                            <#if nav_level2_child.hasChildren()>
                                                                <ul class="dropdown-menu" aria-labelledby="layout_${nav_level2_child.getLayoutId()}">
                                                                    <#list nav_level2_child.getChildren() as nav_level3_child>
                                                                        <#assign
                                                                            nav_level3_child_css_class = "navlevel3"
                                                                        />

                                                                        <#if nav_level3_child.isSelected()>
                                                                            <#assign
                                                                                nav_level3_child_css_class = "selected"
                                                                            />
                                                                        </#if>

                                                                        <li class="${nav_level3_child_css_class}" id="layout_${nav_level3_child.getLayoutId()}">
                                                                            <a class="dropdown-item" href="${nav_level3_child.getURL()}" ${nav_level3_child.getTarget()}>${nav_level3_child.getName()}</a>
                                                                        </li>
                                                                    </#list>
                                                                </ul>
                                                            </#if>
                                                        </li>
                                                    </#list>
                                                </ul>
                                            </#if>
                                        </li>
                                            </#list>
                                        </ul>
                                    </#if>

                                </li>
                                
                            </#list>

                        </ul>
                        </#if>

                    </li>

                </#list>
            </ul>
        </div>
    </nav>
</#if>