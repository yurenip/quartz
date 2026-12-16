package yure.nip.launcher.utility;

import yure.nip.launcher.R;
import yure.nip.launcher.activity.LauncherActivity;
import yure.nip.launcher.helper.PlatformExt;
import yure.nip.launchercore.Core;
import yure.nip.launchercore.adapter.UtilityApplicationInfo;
import yure.nip.launchercore.util.LcDialog;
import yure.nip.launchercore.util.Platform;

/**
 * An instance of UtilityApplicationInfo which provides an easy way to install APKs on v74+
 */
public class ApkInstallerUtilityApplication extends UtilityApplicationInfo {
    private ApkInstallerUtilityApplication() {
        super("builtin://apk-install", R.drawable.ic_installer);
    }
    private static ApkInstallerUtilityApplication instance;
    public static ApkInstallerUtilityApplication getInstance() {
        if (instance== null) instance = new ApkInstallerUtilityApplication();
        return instance;
    }

    public static boolean shouldShow() {
        return Platform.getVrOsVersion() >= 74 && !PlatformExt.censorUtilities();
    }

    public void launch() {
        LcDialog.toast(Core.context().getString(R.string.apk_installer_tip));

        if (!PlatformExt.validateVariantWithNotify()) return;

        if (LauncherActivity.getForegroundInstance() != null)
            LauncherActivity.getForegroundInstance()
                    .showFilePicker(LauncherActivity.FilePickerTarget.APK);
    }
}