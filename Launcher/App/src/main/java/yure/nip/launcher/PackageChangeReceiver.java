package yure.nip.launcher;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import yure.nip.launcher.activity.LauncherActivity;

public class PackageChangeReceiver extends BroadcastReceiver {
    @SuppressLint("UnsafeProtectedBroadcastReceiver")
    @Override
    public void onReceive(Context context, Intent intent) {
        LauncherActivity inst = LauncherActivity.getForegroundInstance();
        if (inst != null)
            inst.forceRefreshPackages();
    }
}
