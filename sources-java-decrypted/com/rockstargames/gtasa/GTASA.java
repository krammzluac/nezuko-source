package com.rockstargames.gtasa;

import a2.a;
import android.os.Bundle;
import android.util.Log;
import com.wardrumstudios.utils.WarMedia;
import java.io.File;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class GTASA extends WarMedia {
    private static final String TAG = "GTASA";
    public static GTASA gtasaSelf;
    public static String vmVersion;
    boolean UseExpansionPack = false;

    static {
        Log.i(TAG, "**** Loading SO's");
        try {
            vmVersion = System.getProperty("java.vm.version");
            Log.i(TAG, "vmVersion " + vmVersion);
            System.loadLibrary("ImmEmulatorJ");
            System.loadLibrary("SCAnd");
            System.loadLibrary(TAG);
        } catch (ExceptionInInitializerError | UnsatisfiedLinkError e9) {
            String message = e9.getMessage();
            Objects.requireNonNull(message);
            Log.e(TAG, message);
        }
    }

    private boolean hasLiteData() {
        return new File(a.q(new StringBuilder(), this.baseDirectory, "anim")).exists() && new File(a.q(new StringBuilder(), this.baseDirectory, "audio")).exists() && new File(a.q(new StringBuilder(), this.baseDirectory, "data")).exists() && new File(a.q(new StringBuilder(), this.baseDirectory, "models")).exists() && new File(a.q(new StringBuilder(), this.baseDirectory, "texdb")).exists() && new File(a.q(new StringBuilder(), this.baseDirectory, "stream.ini")).exists();
    }

    @Override // com.wardrumstudios.utils.WarMedia
    public boolean CustomLoadFunction() {
        return CheckIfNeedsReadPermission(gtasaSelf);
    }

    @Override // com.wardrumstudios.utils.WarMedia
    public boolean ServiceAppCommand(String str, String str2) {
        if (str.equalsIgnoreCase("SetLocale")) {
            SetLocale(str2);
        }
        return false;
    }

    @Override // com.wardrumstudios.utils.WarMedia
    public int ServiceAppCommandValue(String str, String str2) {
        if (str.equalsIgnoreCase("GetDownloadBytes")) {
            return 0;
        }
        if (str.equalsIgnoreCase("GetDownloadState")) {
            return 4;
        }
        return (str.equalsIgnoreCase("GetNetworkState") && isNetworkAvailable()) ? 1 : 0;
    }

    @Override // com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarGamepad, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, androidx.activity.m, h2.m, android.app.Activity
    public void onCreate(Bundle bundle) {
        Log.i(TAG, "**** onCreate");
        gtasaSelf = this;
        this.expansionFileName = "main.8." + getPackageName() + ".obb";
        this.patchFileName = "patch.8." + getPackageName() + ".obb";
        this.apkFileName = GetPackageName(getPackageName());
        Log.i(TAG, "apkFileName " + this.apkFileName);
        this.baseDirectory = GetGameBaseDirectory();
        this.AllowLongPressForExit = true;
        if (hasLiteData()) {
            Log.i(TAG, "Using lite data.");
            this.UseExpansionPack = false;
        } else {
            Log.i(TAG, "Using obb.");
            this.UseExpansionPack = true;
        }
        if (this.UseExpansionPack) {
            WarMedia.XAPKFile[] xAPKFileArr = new WarMedia.XAPKFile[2];
            this.xAPKS = xAPKFileArr;
            xAPKFileArr[0] = new WarMedia.XAPKFile(true, 8, 1967561852L);
            this.xAPKS[1] = new WarMedia.XAPKFile(false, 8, 625313014L);
        }
        this.wantsMultitouch = true;
        this.wantsAccelerometer = true;
        RestoreCurrentLanguage();
        super.onCreate(bundle);
        SetReportPS3As360(false);
    }

    @Override // com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarGamepad, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, d.p, androidx.fragment.app.u, android.app.Activity
    public void onDestroy() {
        Log.i(TAG, "**** onDestroy");
        super.onDestroy();
    }

    @Override // com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onPause() {
        Log.i(TAG, "**** onPause");
        super.onPause();
    }

    @Override // com.wardrumstudios.utils.WarMedia, com.nvidia.devtech.NvEventQueueActivity, android.app.Activity
    public void onRestart() {
        Log.i(TAG, "**** onRestart");
        super.onRestart();
    }

    @Override // com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onResume() {
        Log.i(TAG, "**** onResume");
        super.onResume();
    }

    @Override // com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarBase, d.p, androidx.fragment.app.u, android.app.Activity
    public void onStart() {
        Log.i(TAG, "**** onStart");
        super.onStart();
    }

    @Override // com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, d.p, androidx.fragment.app.u, android.app.Activity
    public void onStop() {
        Log.i(TAG, "**** onStop");
        super.onStop();
    }
}
