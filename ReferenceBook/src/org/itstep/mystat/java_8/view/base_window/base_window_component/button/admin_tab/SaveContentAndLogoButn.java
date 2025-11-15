package org.itstep.mystat.java_8.view.base_window.base_window_component.button.admin_tab;

import org.itstep.mystat.java_8.controller.all_window_component_controller.base_window_component_controller.button.admin_tab.SaveContentAndLogoButnActionListener;
import org.itstep.mystat.java_8.view.base_window.BaseWindow;
import org.itstep.mystat.java_8.view.base_window.base_window_component.button.BaseWindowButn;

public final class SaveContentAndLogoButn extends BaseWindowButn {

	private static final long serialVersionUID = 9098776493721282329L;

	private BaseWindow baseWindow;

	public SaveContentAndLogoButn(BaseWindow baseWindow) {
		super("<html><p align=\"center\">Сохранить<br>содержимое и<br>логотип справочника</p>");
		this.baseWindow = baseWindow;
		updateStatus();
		addActionListener(new SaveContentAndLogoButnActionListener(baseWindow));
	}

	public BaseWindow getBaseWindow() {
		return baseWindow;
	}

	public void setBaseWindow(BaseWindow baseWindow) {
		this.baseWindow = baseWindow;
	}

	public void updateStatus() {
		if ((baseWindow.getMyTree().getModel() == null) || (baseWindow.getLogoLabel().getIcon() == null)) {
			setEnabled(false);
		} else {
			setEnabled(true);
		}
	}

}
