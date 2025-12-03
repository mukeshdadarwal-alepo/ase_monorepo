package com.alepo.se.app.config.application.list;

import com.alepo.se.app.config.constants.ColorPalettePanelCategoryKeys;
import com.alepo.se.app.config.constants.ColorPalettePortletKeys;

import com.liferay.application.list.BasePanelApp;
import com.liferay.application.list.PanelApp;
import com.liferay.portal.kernel.model.Portlet;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author jitendra.jaware
 */
@Component(
	property = {
		"panel.app.order:Integer=100",
		"panel.category.key=" + ColorPalettePanelCategoryKeys.CONTROL_PANEL_CATEGORY
	},
	service = PanelApp.class
)
public class ColorPalettePanelApp extends BasePanelApp {

	@Override
	public String getPortletId() {
		return ColorPalettePortletKeys.COLORPALETTE;
	}

	@Override
	public Portlet getPortlet() {
		return _portlet;
	}

	@Reference(target = "(javax.portlet.name=" + ColorPalettePortletKeys.COLORPALETTE + ")")
	private Portlet _portlet;

}