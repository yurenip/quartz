package yure.nip.launcher.utility;

import yure.nip.launcher.R;
import yure.nip.launcher.activity.LauncherActivity;
import yure.nip.launcher.activity.dialog.SettingsDialog;
import yure.nip.launchercore.adapter.UtilityApplicationInfo;

/**
 * An instance of UtilityApplicationInfo which provides an easy way to open launcher settings.
 */
public class LauncherSettingsApplication extends UtilityApplicationInfo {
    private LauncherSettingsApplication() {
        super("builtin://launcher-settings", R.drawable.ic_settings);
    }
    private static LauncherSettingsApplication instance;
    public static LauncherSettingsApplication getInstance() {
        if (instance== null) instance = new LauncherSettingsApplication();
        return instance;
    }

    public void launch() {
        new SettingsDialog(LauncherActivity.getForegroundInstance()).show();
    }
}