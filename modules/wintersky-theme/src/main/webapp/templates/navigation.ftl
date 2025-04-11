<#if (has_navigation!false) && (is_setup_complete!false)>
<div class="container-fluid px-0 sticky-nav-wrapper">
    <!-- First div: Navbar -->
    <div class="navbar-wrapper">
        <nav class="navbar navbar-expand-lg flex-nowrap navbar-dark" id="main_navbar">
            <button aria-controls="navigationCollapse" aria-expanded="false" aria-label="Toggle navigation" class="navbar-toggler navbar-toggler-right" data-target="#navigationCollapse" data-toggle="liferay-collapse" type="button">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navigationCollapse">
                <ul class="navbar-nav mr-auto">
                    <#if nav_items??>
                    <#list nav_items as nav_item>
                        <#assign
                            nav_item_attr_has_popup = ""
                            nav_item_css_class = ""
                            nav_item_layout = nav_item.getLayout()!""
                        />

                        <#if nav_item.isSelected()!false>
                            <#assign
                                nav_item_attr_has_popup = "aria-haspopup='true'"
                                nav_item_css_class = "selected"
                            />
                        </#if>

                        <#if nav_item.hasChildren()!false>
                            <#assign
                                nav_URL = "#"
                                item_dropdown_css = "dropdown"
                            />
                        <#else>
                            <#assign
                                nav_URL = nav_item.getURL()!""
                                item_dropdown_css = ""
                            />
                        </#if>
                        <#if nav_URL?? && nav_URL?contains("/home")>
                            <li class="home-logo" id="layout_${nav_item.getLayoutId()!""}">
                        <#else>
                            <li class="nav-item ${item_dropdown_css!""} ${nav_item_css_class!""}" id="layout_${nav_item.getLayoutId()!""}">
                        </#if>
                            <#if nav_URL?? && nav_URL?contains("/home")>
                                <a class="${logo_css_class!""} align-items-center d-md-inline-flex d-sm-none d-none logo-md" href="${themeDisplay.getPortalURL()!""}/group/admin" title="<@liferay.language_format arguments="" key="go-to-x" />">
                                    <img id="adminLogo" alt="${logo_description!""}" class="logo-margin" height="40" src="${initial_logo_path!""}" />

                                    <#if show_site_name!false>
                                        <h2 class="font-weight-bold h2 mb-0 text-dark" role="heading" aria-level="1">${site_name!""}</h2>
                                    </#if>
                                </a>
                            <#else>
                                <a class="nav-link" href="${nav_URL!""}" ${nav_item.getTarget()!""} >
                                    <span><@liferay_theme["layout-icon"] layout=nav_item_layout />
                                        ${nav_item.getName()!""}
                                    </span>
                                </a>
                            </#if>

                            <#if nav_item.hasChildren()!false>
                                <ul class="dropdown-menu" aria-labelledby="layout_${nav_item.getLayoutId()!""}">
                                    <#list nav_item.getChildren()![] as nav_child>
                                        <#assign
                                            nav_child_css_class = "navlevel"
                                        />

                                        <#if nav_child.isSelected()!false>
                                            <#assign
                                                nav_child_css_class = "selected"
                                            />
                                        </#if>

                                        <#if nav_child.hasChildren()!false>
                                            <#assign
                                                nav_child_item_dropdown_css = "dropdown"
                                            />
                                        <#else>
                                            <#assign
                                                nav_child_item_dropdown_css = "navlevelitem"
                                            />
                                        </#if>

                                        <li class="${nav_child_item_dropdown_css!""} ${nav_child_css_class!""}" id="layout_${nav_child.getLayoutId()!""}">
                                            <a class="dropdown-item" href="${nav_child.getURL()!""}" ${nav_child.getTarget()!""}>${nav_child.getName()!""}<span class="float-right">${(nav_child.hasChildren()!false)?string('<i class="fa-solid fa-angle-right fa-xs"></i>', '')}</span></a>

                                            <#if nav_child.hasChildren()!false>
                                                <ul class="dropdown-menu <#if nav_item?? && nav_item?index gte 5>dropdown-menu-left</#if>" aria-labelledby="layout_${nav_child.getLayoutId()!""}">
                                                    <#list nav_child.getChildren()![] as nav_level1_child>
                                                        <#assign
                                                            nav_level1_child_css_class = "navlevel1"
                                                        />

                                                        <#if nav_level1_child.isSelected()!false>
                                                            <#assign
                                                                nav_level1_child_css_class = "selected"
                                                            />
                                                        </#if>

                                                        <#if nav_level1_child.hasChildren()!false>
                                                            <#assign
                                                                nav_level1_child_item_dropdown_css = "dropdown"
                                                            />
                                                        <#else>
                                                            <#assign
                                                                nav_level1_child_item_dropdown_css = "navlevel1item"
                                                            />
                                                        </#if>

                                                        <li class="${nav_level1_child_item_dropdown_css!""} ${nav_level1_child_css_class!""}" id="layout_${nav_level1_child.getLayoutId()!""}">
                                                            <a class="dropdown-item" href="${nav_level1_child.getURL()!""}" ${nav_level1_child.getTarget()!""}>${nav_level1_child.getName()!""} <span class="float-right">${(nav_level1_child.hasChildren()!false)?string('<i class="fa-solid fa-angle-right fa-xs"></i>', '')}</span></a>

                                                            <#if nav_level1_child.hasChildren()!false>
                                                                <ul class="dropdown-menu <#if nav_item?? && nav_item?index gte 5>dropdown-menu-left</#if>" aria-labelledby="layout_${nav_level1_child.getLayoutId()!""}">
                                                                    <#list nav_level1_child.getChildren()![] as nav_level2_child>
                                                                        <#assign
                                                                            nav_level2_child_css_class = "navlevel2"
                                                                        />

                                                                        <#if nav_level2_child.isSelected()!false>
                                                                            <#assign
                                                                                nav_level2_child_css_class = "selected"
                                                                            />
                                                                        </#if>

                                                                        <#if nav_level2_child.hasChildren()!false>
                                                                            <#assign
                                                                                nav_level2_child_item_dropdown_css = "dropdown"
                                                                            />
                                                                        <#else>
                                                                            <#assign
                                                                                nav_level2_child_item_dropdown_css = "navlevel2item"
                                                                            />
                                                                        </#if>

                                                                        <li class="${nav_level2_child_item_dropdown_css!""} ${nav_level2_child_css_class!""}" id="layout_${nav_level2_child.getLayoutId()!""}">
                                                                            <a class="dropdown-item" href="${nav_level2_child.getURL()!""}" ${nav_level2_child.getTarget()!""}>${nav_level2_child.getName()!""}</a>

                                                                            <#if nav_level2_child.hasChildren()!false>
                                                                                <ul class="dropdown-menu <#if nav_item?? && nav_item?index gte 5>dropdown-menu-left</#if>" aria-labelledby="layout_${nav_level2_child.getLayoutId()!""}">
                                                                                    <#list nav_level2_child.getChildren()![] as nav_level3_child>
                                                                                        <#assign
                                                                                            nav_level3_child_css_class = "navlevel3"
                                                                                        />

                                                                                        <#if nav_level3_child.isSelected()!false>
                                                                                            <#assign
                                                                                                nav_level3_child_css_class = "selected"
                                                                                            />
                                                                                        </#if>

                                                                                        <li class="${nav_level3_child_css_class!""}" id="layout_${nav_level3_child.getLayoutId()!""}">
                                                                                            <a class="dropdown-item" href="${nav_level3_child.getURL()!""}" ${nav_level3_child.getTarget()!""}>${nav_level3_child.getName()!""}</a>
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
                    </#if>
                </ul>
            </div>
        </nav>
    </div>

    <div class="user-actions-wrapper position-absolute">
        <div class="navbar-nav user-actions d-flex align-items-center">
            <div class="nav-item theme-toggle">
                <a><svg class="lexicon-icon lexicon-icon-moon" role="presentation" id="toggle-color"><use href="/o/wintersky-theme/images/clay/icons.svg#moon"></use></svg></a>
            </div>
            <div class="nav-item language-selector">
                <@liferay_portlet["runtime"]
                    defaultPreferences=default_preferences!""
                    portletProviderAction=portletProviderAction.VIEW!""
                    portletProviderClassName="com.liferay.portal.kernel.servlet.taglib.ui.LanguageEntry"/>
            </div>
            <div class="pipe-separator"></div>
            <div class="nav-item user-personal-bar">
                <@liferay.user_personal_bar />
            </div>
            <div class="nav-item user-info">
                <a class="nav-link" title="${(user_first_name!"")+ ' ' +(user_last_name!"")}<br><br><h6>${user_roles!""}</h6>" data-toggle="popover" data-html="true" data-trigger="hover" data-placement="bottom" data-content="<b><@liferay.language key="last.login.time" /> : </b><br> ${last_login_time!""}">
                    ${(user_first_name!"")+ ' ' +(user_last_name!"")}
                </a>
            </div>
        </div>
    </div>
</div>

<style>
.user-actions-wrapper {
top: 50%;
right: 15px;
transform: translateY(-50%);
}
</style>
</#if>