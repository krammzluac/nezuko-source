package com.wardrumstudios.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.PowerManager;
import android.os.Process;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import com.nvidia.devtech.NvEventQueueActivity;
import com.nvidia.devtech.NvUtil;
import h2.c;
import h2.g;
import i2.h;
import java.io.File;
import java.io.PrintStream;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import u6.e;

/* JADX INFO: loaded from: classes.dex */
public class WarMedia extends WarGamepad {
    private static final String TAG = "WarMedia";
    protected DisplayMetrics metrics;
    private PowerManager.WakeLock myWakeLock;
    private boolean IsScreenPaused = false;
    protected String apkFileName = "";
    protected String expansionFileName = "";
    private boolean isUserPresent = true;
    protected String patchFileName = "";
    public XAPKFile[] xAPKS = null;
    boolean DoLog = !this.FinalRelease;
    boolean skipSound = false;
    boolean isCompleting = false;
    boolean soundLog = false;
    protected int SpecialBuildType = 0;
    Activity activity = null;
    protected int appStatusIcon = 0;
    protected boolean UseExpansionFiles = false;
    protected boolean AllowLongPressForExit = false;
    protected boolean hasTouchScreen = true;
    boolean isPhone = false;
    int currentTempID = 100000;
    public String baseDirectory = Environment.getExternalStorageDirectory().getAbsolutePath().concat("/Android/data/com.nezukosamp.game/files/");
    public String baseDirectoryRoot = Environment.getExternalStorageDirectory().getAbsolutePath().concat("/Android/data/com.nezukosamp.game/files/");
    int IsShowingBackMessage = 0;
    AlertDialog exitDialog = null;
    protected int cachedSizeRead = 0;
    boolean UsingSounds = false;
    int memoryThreshold = 0;
    int availableMemory = 0;
    int totalMemory = 0;
    float screenWidthInches = 0.0f;
    protected int baseDisplayWidth = 1920;
    protected int baseDisplayHeight = 1080;
    protected int lastNetworkAvailable = -1;
    protected boolean checkForMaxDisplaySize = false;
    private WifiManager mWifiManager = null;
    boolean downloadViewCreated = false;
    boolean GameIsFocused = false;
    private final BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.wardrumstudios.utils.WarMedia.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!WarMedia.this.FinalRelease) {
                Log.d(WarMedia.TAG, "BroadcastReceiver WarMedia " + action);
            }
            if (action.equals("android.intent.action.SCREEN_OFF")) {
                if (!WarMedia.this.FinalRelease) {
                    Log.d(WarMedia.TAG, "BroadcastReceiver ACTION_SCREEN_OFF");
                }
                WarMedia.this.isUserPresent = false;
                return;
            }
            if (!action.equals("android.intent.action.USER_PRESENT") && !action.equals("android.intent.action.SCREEN_ON")) {
                if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    WarMedia.this.NetworkChange();
                    return;
                } else {
                    if (WarMedia.this.DoLog) {
                        Log.d(WarMedia.TAG, "Received ".concat(action));
                        return;
                    }
                    return;
                }
            }
            if (!WarMedia.this.FinalRelease) {
                Log.d(WarMedia.TAG, "BroadcastReceiver ".concat(action));
            }
            KeyguardManager keyguardManager = (KeyguardManager) WarMedia.this.getSystemService("keyguard");
            if (!WarMedia.this.FinalRelease) {
                Log.d(WarMedia.TAG, "inKeyguardRestrictedInputMode " + keyguardManager.inKeyguardRestrictedInputMode());
            }
            if (keyguardManager.inKeyguardRestrictedInputMode()) {
                return;
            }
            WarMedia.this.isUserPresent = true;
            if (WarMedia.this.IsScreenPaused) {
                WarMedia.this.IsScreenPaused = false;
                if (((NvEventQueueActivity) WarMedia.this).viewIsActive) {
                    WarMedia.this.resumeEvent();
                    if (((NvEventQueueActivity) WarMedia.this).cachedSurfaceHolder != null) {
                        ((NvEventQueueActivity) WarMedia.this).cachedSurfaceHolder.setKeepScreenOn(true);
                    }
                }
            }
        }
    };
    private Vibrator myVib = null;
    long[][] vibrateEffects = {new long[]{0, 100, 100, 100, 100}, new long[]{0, 100, 50, 75, 100, 50, 100}, new long[]{0, 25, 50, 100, 50, 25, 100}, new long[]{0, 25, 50, 25, 100, 100, 100}, new long[]{0, 50, 50, 50, 50, 25, 100}};
    ActivityManager mgr = null;
    ActivityManager.MemoryInfo memInfo = null;
    int[] myPid = null;
    public String DeviceLocale = "";
    String DeviceCountry = "";
    private Locale locale = null;
    boolean IsInValidation = false;
    public LinearLayout llSplashView = null;

    public static class XAPKFile {
        public final long mFileSize;
        public final int mFileVersion;
        public final boolean mIsMain;

        public XAPKFile(boolean z, int i9, long j5) {
            this.mIsMain = z;
            this.mFileVersion = i9;
            this.mFileSize = j5;
        }
    }

    private int getNumberOfProcessors() {
        try {
            return Runtime.getRuntime().availableProcessors();
        } catch (Exception e9) {
            e9.printStackTrace();
            return 1;
        }
    }

    private native void initTouchSense(Context context);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ClearSystemNotification$4() {
        ((NotificationManager) getSystemService("notification")).cancelAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$ShowExitDialog$2(DialogInterface dialogInterface, int i9, KeyEvent keyEvent) {
        if (this.DoLog) {
            Log.d(TAG, "ShowExitDialog onKey action " + keyEvent.getAction() + " IsShowingBackMessage " + this.IsShowingBackMessage + " KeyCode " + i9);
        }
        if (this.IsShowingBackMessage == 2) {
            this.IsShowingBackMessage = 0;
            if (i9 == 4) {
                finish();
            } else {
                dialogInterface.dismiss();
            }
        } else if (keyEvent.getAction() == 1) {
            this.IsShowingBackMessage = 2;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ShowExitDialog$3(Context context) {
        AlertDialog alertDialogShow = new AlertDialog.Builder(context).setTitle("Press back again to exit").setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.wardrumstudios.utils.a
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i9, KeyEvent keyEvent) {
                return this.f3588s.lambda$ShowExitDialog$2(dialogInterface, i9, keyEvent);
            }
        }).setCancelable(false).show();
        this.exitDialog = alertDialogShow;
        alertDialogShow.setCanceledOnTouchOutside(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ShowSDErrorDialog$0(DialogInterface dialogInterface, int i9) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ShowSDErrorDialog$1(Context context) {
        AlertDialog alertDialogShow = new AlertDialog.Builder(context).setTitle("Cannot find storage. Is SDCard mounted?").setPositiveButton("Exit Game", new e(1, this)).setCancelable(false).show();
        this.exitDialog = alertDialogShow;
        alertDialogShow.setCanceledOnTouchOutside(true);
    }

    public void AfterDownloadFunction() {
        DoResumeEvent();
    }

    public boolean CheckIfNeedsBluetoothPermission(Activity activity) {
        this.delaySetContentView = true;
        if (h.a(activity, "android.permission.BLUETOOTH_CONNECT") == 0 || Build.VERSION.SDK_INT < 31) {
            return false;
        }
        g.d(activity, new String[]{"android.permission.BLUETOOTH_CONNECT"}, 8002);
        return true;
    }

    public boolean CheckIfNeedsReadPermission(Activity activity) {
        int i9 = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i9 >= 30) {
            return false;
        }
        if (h.a(activity, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            z = true;
            this.delaySetContentView = true;
            String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE"};
            int i10 = g.f4794b;
            if ((q4.a.b0() || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.READ_EXTERNAL_STORAGE")) && i9 >= 23 && c.c(activity, "android.permission.READ_EXTERNAL_STORAGE")) {
                g.d(activity, strArr, 8001);
                return true;
            }
            g.d(activity, strArr, 8001);
        }
        return z;
    }

    public void ClearSystemNotification() {
        runOnUiThread(new androidx.activity.b(21, this));
    }

    public boolean ConvertToBitmap(byte[] bArr, int i9) {
        return false;
    }

    public void CreateTextBox(int i9, int i10, int i11, int i12, int i13) {
    }

    public boolean CustomLoadFunction() {
        return false;
    }

    public boolean DeleteFile(String str) {
        return false;
    }

    public String FileGetArchiveName(int i9) {
        if (i9 == 0) {
            return this.apkFileName;
        }
        if (i9 != 1) {
            return i9 != 2 ? "" : this.patchFileName;
        }
        return this.expansionFileName;
    }

    public boolean FileRename(String str, String str2, int i9) {
        return false;
    }

    public String GetAndroidBuildinfo(int i9) {
        if (i9 == 0) {
            return Build.MANUFACTURER;
        }
        if (i9 == 1) {
            return Build.PRODUCT;
        }
        if (i9 != 2) {
            return i9 != 3 ? "UNKNOWN" : Build.HARDWARE;
        }
        return Build.MODEL;
    }

    public String GetAppId() {
        return getPackageName();
    }

    public int GetAvailableMemory() {
        GetMemoryInfo(false);
        return this.availableMemory;
    }

    public String GetConfigSetting(String str) {
        String string = getPreferences(0).getString(str, "");
        if (this.DoLog) {
            Log.d(TAG, "GetConfigSetting " + str + " value " + string);
        }
        return string;
    }

    public int GetDeviceInfo(int i9) {
        if (i9 == 0) {
            return getNumberOfProcessors();
        }
        if (i9 != 1) {
            return -1;
        }
        return this.hasTouchScreen ? 1 : 0;
    }

    public int GetDeviceLocale() {
        String str = this.DeviceLocale;
        if (str.equals("en")) {
            return 0;
        }
        if (str.equals("fr")) {
            return 1;
        }
        if (str.equals("de")) {
            return 2;
        }
        if (str.equals("it")) {
            return 3;
        }
        if (str.equals("es")) {
            return 4;
        }
        if (str.equals("ja")) {
            return 5;
        }
        if (str.equals("ko")) {
            return 6;
        }
        if (str.equals("sv")) {
            return 7;
        }
        if (str.equals("no") || str.equals("nb") || str.equals("nn")) {
            return 8;
        }
        return str.equals("ru") ? 9 : 0;
    }

    public int GetDeviceType() {
        Log.d(TAG, "Build info version device  " + Build.DEVICE);
        Log.d(TAG, "Build MANUFACTURER  " + Build.MANUFACTURER);
        Log.d(TAG, "Build BOARD  " + Build.BOARD);
        Log.d(TAG, "Build DISPLAY  " + Build.DISPLAY);
        Log.d(TAG, "Build CPU_ABI  " + Build.CPU_ABI);
        Log.d(TAG, "Build CPU_ABI2  " + Build.CPU_ABI2);
        Log.d(TAG, "Build HARDWARE  " + Build.HARDWARE);
        Log.d(TAG, "Build MODEL  " + Build.MODEL);
        Log.d(TAG, "Build PRODUCT  " + Build.PRODUCT);
        int numberOfProcessors = (this.isPhone ? 1 : 0) + (this.glVendor.contains("NVIDIA") ? 2 : 0) + (getNumberOfProcessors() * 4) + (this.availableMemory * 64);
        if (!this.FinalRelease) {
            Log.d(TAG, "renderer '" + this.glVendor + "' ret=" + numberOfProcessors);
        }
        return numberOfProcessors;
    }

    public String GetGameBaseDirectory() {
        return Environment.getExternalStorageDirectory().getAbsolutePath().concat("/Android/data/com.nezukosamp.game/files/");
    }

    public int GetLocale() {
        String strGetConfigSetting = GetConfigSetting("currentLanguage");
        if (strGetConfigSetting.equals("en")) {
            return 0;
        }
        if (strGetConfigSetting.equals("fr")) {
            return 1;
        }
        if (strGetConfigSetting.equals("de")) {
            return 2;
        }
        if (strGetConfigSetting.equals("it")) {
            return 3;
        }
        if (strGetConfigSetting.equals("es")) {
            return 4;
        }
        if (strGetConfigSetting.equals("ja")) {
            return 5;
        }
        if (strGetConfigSetting.equals("ko")) {
            return 6;
        }
        if (strGetConfigSetting.equals("sv")) {
            return 7;
        }
        return (strGetConfigSetting.equals("no") || strGetConfigSetting.equals("nb") || strGetConfigSetting.equals("nn")) ? 8 : 0;
    }

    public int GetLowThreshhold() {
        return this.memoryThreshold;
    }

    public void GetMaxDisplaySize() {
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        Log.d(TAG, "width=" + point.x + " height=" + point.y);
        int i9 = this.maxDisplayWidth;
        int i10 = point.x;
        if (i9 < i10) {
            this.maxDisplayWidth = i10;
            this.maxDisplayHeight = point.y;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
            for (int i11 = 0; i11 < supportedModes.length; i11++) {
                Display.Mode mode = supportedModes[i11];
                if (this.maxDisplayWidth < mode.getPhysicalWidth()) {
                    this.maxDisplayWidth = mode.getPhysicalWidth();
                    this.maxDisplayHeight = mode.getPhysicalHeight();
                }
                Log.d(TAG, "mode " + i11 + " width=" + mode.getPhysicalWidth() + " height=" + mode.getPhysicalHeight());
            }
        }
    }

    public int GetMemoryInfo(boolean z) {
        if (this.mgr == null) {
            this.mgr = (ActivityManager) super.getSystemService("activity");
            this.memInfo = new ActivityManager.MemoryInfo();
        }
        ActivityManager activityManager = this.mgr;
        if (activityManager == null) {
            Log.d(TAG, "GetMemoryInfo mgr NULL");
            return 0;
        }
        activityManager.getMemoryInfo(this.memInfo);
        ActivityManager.MemoryInfo memoryInfo = this.memInfo;
        this.memoryThreshold = (int) (memoryInfo.threshold / 1024);
        this.availableMemory = (int) ((memoryInfo.availMem / 1024) / 1024);
        this.totalMemory = (int) ((memoryInfo.totalMem / 1024) / 1024);
        if (z) {
            try {
                this.mgr.getRunningAppProcesses();
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = this.mgr.getRunningAppProcesses();
                int[] iArr = new int[runningAppProcesses.size()];
                for (int i9 = 0; i9 < runningAppProcesses.size(); i9++) {
                    iArr[i9] = runningAppProcesses.get(i9).pid;
                }
            } catch (Exception e9) {
                Log.d(TAG, "getRunningAppProcesses null " + e9.getMessage());
            }
        } else {
            int[] iArr2 = this.myPid;
            if (iArr2 != null) {
                this.mgr.getProcessMemoryInfo(iArr2);
            }
        }
        return (int) ((this.memInfo.availMem / 1024) / 1024);
    }

    public String GetPackageName(String str) {
        try {
            return getPackageManager().getPackageInfo(str, 0).packageName;
        } catch (PackageManager.NameNotFoundException e9) {
            e9.printStackTrace();
            return "";
        }
    }

    public void GetRealLocale() {
        Locale locale = Locale.getDefault();
        String language = Locale.getDefault().getLanguage();
        String displayLanguage = Locale.getDefault().getDisplayLanguage();
        this.DeviceCountry = Locale.getDefault().getCountry();
        if (this.DoLog) {
            Log.d(TAG, "SetLocale getDefault " + language + " langLocal " + locale + " locale " + displayLanguage + " DeviceCountry " + this.DeviceCountry);
        }
        this.DeviceLocale = language;
    }

    public float GetScreenWidthInches() {
        return this.screenWidthInches;
    }

    public int GetSpecialBuildType() {
        return this.SpecialBuildType;
    }

    public int GetTotalMemory() {
        return this.totalMemory;
    }

    public boolean IsAppInstalled(String str) {
        try {
            getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e9) {
            e9.printStackTrace();
            return false;
        }
    }

    public boolean IsCloudAvailable() {
        return false;
    }

    public boolean IsKeyboardShown() {
        return this.IsShowingKeyboard;
    }

    public int IsMoviePlaying() {
        return 0;
    }

    public boolean IsPhone() {
        return (getResources().getConfiguration().screenLayout & 15) < 3;
    }

    public boolean IsTV() {
        return this.IsAndroidTV;
    }

    public void LoadAllGamesFromCloud() {
    }

    public String LoadGameFromCloud(int i9, byte[] bArr) {
        return null;
    }

    public void MovieClearText(boolean z) {
    }

    public void MovieDisplayText(boolean z) {
    }

    public void MovieKeepAspectRatio(boolean z) {
    }

    public void MovieSetSkippable(boolean z) {
    }

    public void MovieSetText(String str, boolean z, boolean z8) {
    }

    public void MovieSetTextScale(int i9) {
    }

    public native void NativeNotifyNetworkChange(int i9);

    public void NetworkChange() {
        int i9;
        if (isWiFiAvailable()) {
            i9 = 2;
        } else {
            i9 = isNetworkAvailable() ? 1 : 0;
        }
        if (i9 != this.lastNetworkAvailable) {
            NativeNotifyNetworkChange(i9);
            this.lastNetworkAvailable = i9;
        }
    }

    public boolean NewCloudSaveAvailable(int i9) {
        return false;
    }

    public String OBFU_GetDeviceID() {
        return UUID.randomUUID().toString();
    }

    public void OpenLink(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    public void PlayMovie(String str, float f9) {
    }

    public void PlayMovieInFile(String str, float f9, int i9, int i10) {
    }

    public void PlayMovieInWindow(String str, int i9, int i10, int i11, int i12, float f9, int i13, int i14, int i15, boolean z) {
    }

    public void RestoreCurrentLanguage() {
        String strGetConfigSetting = GetConfigSetting("currentLanguage");
        String str = "";
        if (strGetConfigSetting.equals("")) {
            return;
        }
        if (strGetConfigSetting.equals("en")) {
            str = this.DeviceCountry.equals("GB") ? "GB" : "US";
        }
        Locale locale = new Locale(strGetConfigSetting, str);
        this.locale = locale;
        Locale.setDefault(locale);
    }

    public void SaveGameToCloud(int i9, byte[] bArr, int i10) {
    }

    public void ScreenSetWakeLock(boolean z) {
        if (z) {
            this.myWakeLock.acquire(600000L);
        } else {
            this.myWakeLock.release();
        }
    }

    public void SendStatEvent(String str, String str2, String str3, boolean z) {
    }

    public void SendTimedStatEventEnd(String str) {
    }

    public boolean ServiceAppCommand(String str, String str2) {
        return false;
    }

    public boolean ServiceAppCommandInt(String str, int i9) {
        return false;
    }

    public int ServiceAppCommandValue(String str, String str2) {
        return 0;
    }

    public void SetConfigSetting(String str, String str2) {
        SharedPreferences.Editor editorEdit = getPreferences(0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
        if (this.DoLog) {
            Log.d(TAG, "SetConfigSetting " + str + " value " + str2);
        }
    }

    public void SetLocale(int i9) {
        String str;
        switch (i9) {
            case 1:
                str = "fr";
                break;
            case 2:
                str = "de";
                break;
            case 3:
                str = "it";
                break;
            case 4:
                str = "es";
                break;
            case 5:
                str = "ja";
                break;
            case 6:
                str = "ko";
                break;
            case 7:
                str = "sv";
                break;
            case NezukoMenu.$stable /* 8 */:
                str = "no";
                break;
            default:
                str = "en";
                break;
        }
        if (this.DoLog) {
            Log.d(TAG, "SetLocale " + i9 + " lStr " + str);
        }
        String strGetConfigSetting = GetConfigSetting("currentLanguage");
        if (this.DoLog) {
            Log.d(TAG, "SetLocale oldlang " + strGetConfigSetting);
        }
        Locale locale = new Locale(str);
        this.locale = locale;
        Locale.setDefault(locale);
        SetConfigSetting("currentLanguage", str);
    }

    public void ShowExitDialog() {
        this.handler.post(new b(this, this, 0));
    }

    public void ShowKeyboard(int i9) {
        if (getResources().getConfiguration().hardKeyboardHidden != 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (i9 != 0) {
                inputMethodManager.toggleSoftInput(2, 0);
                this.IsShowingKeyboard = true;
                return;
            }
            View currentFocus = getCurrentFocus();
            if (currentFocus != null) {
                ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
            inputMethodManager.toggleSoftInput(0, 0);
            this.IsShowingKeyboard = false;
            Log.d(TAG, "hideSystemUI");
            hideSystemUI();
        }
    }

    public void ShowSDErrorDialog() {
        runOnUiThread(new b(this, this, 1));
    }

    public void StopMovie() {
    }

    public void VibratePhone(int i9) {
        if (!this.FinalRelease) {
            Log.d(TAG, "VibratePhone " + i9);
        }
        if (this.myVib == null) {
            this.myVib = (Vibrator) getSystemService("vibrator");
        }
        Vibrator vibrator = this.myVib;
        if (vibrator != null) {
            vibrator.vibrate(i9);
        }
    }

    public void VibratePhoneEffect(int i9) {
        if (!this.FinalRelease) {
            Log.d(TAG, "VibratePhoneEffect " + i9);
        }
        if (this.myVib == null) {
            this.myVib = (Vibrator) getSystemService("vibrator");
        }
        Vibrator vibrator = this.myVib;
        if (vibrator != null) {
            vibrator.vibrate(this.vibrateEffects[i9], -1);
        }
    }

    public boolean expansionFilesDelivered() {
        String str = Environment.getExternalStorageDirectory().toString() + "/Android/obb/" + getPackageName();
        this.expansionFileName = str + "/main." + this.xAPKS[0].mFileVersion + "." + getPackageName() + ".obb";
        this.patchFileName = str + "/patch." + this.xAPKS[1].mFileVersion + "." + getPackageName() + ".obb";
        return new File(this.expansionFileName).exists() && new File(this.patchFileName).exists();
    }

    @Override // android.app.Activity
    public void finish() {
        onDestroy();
        super.finish();
    }

    public boolean isNetworkAvailable() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    public boolean isTV() {
        return ((UiModeManager) getSystemService("uimode")).getCurrentModeType() == 4;
    }

    public boolean isWiFiAvailable() {
        if (this.mWifiManager == null) {
            this.mWifiManager = (WifiManager) getApplicationContext().getSystemService("wifi");
        }
        WifiManager wifiManager = this.mWifiManager;
        return wifiManager != null && wifiManager.isWifiEnabled();
    }

    public void localHasGameData() {
        if (!this.FinalRelease) {
            Log.d(TAG, "localHasGameData");
        }
        if (this.xAPKS == null || expansionFilesDelivered()) {
            AfterDownloadFunction();
        } else {
            Toast.makeText(this, "Game files not found!", 0).show();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        if (this.DoLog) {
            Log.d(TAG, "registerReceiver");
        }
        registerReceiver(this.mReceiver, intentFilter);
    }

    @Override // com.wardrumstudios.utils.WarGamepad, d.p, androidx.activity.m, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (this.DoLog) {
            Log.d(TAG, "Listener - onConfigurationChanged orient " + configuration.orientation + " " + configuration);
        }
        if (this.IsShowingKeyboard && configuration.keyboard == 2 && 1 == configuration.hardKeyboardHidden) {
            this.IsShowingKeyboard = false;
            imeClosed();
        }
        super.onConfigurationChanged(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0186 A[PHI: r2
      0x0186: PHI (r2v31 float) = (r2v29 float), (r2v28 float) binds: [B:45:0x0195, B:39:0x0184] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.wardrumstudios.utils.WarGamepad, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, androidx.activity.m, h2.m, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onCreate(Bundle bundle) {
        DisplayMetrics displayMetrics;
        int i9;
        int i10;
        if (this.isNativeApp) {
            super.onCreate(bundle);
        }
        if (this.DoLog) {
            Log.d(TAG, "**** onCreate");
        }
        ClearSystemNotification();
        GetGameBaseDirectory();
        this.GetGLExtensions = false;
        setRequestedOrientation(IsPortrait() ? 7 : 6);
        this.metrics = getResources().getDisplayMetrics();
        Log.d(TAG, "Display Metrics Info:\n\tdensity:\t\t" + this.metrics.density + "\n\tdensityDPI:\t\t" + this.metrics.densityDpi + "\n\tscaledDensity:\t\t" + this.metrics.scaledDensity + "\n\twidthDPI:\t\t" + this.metrics.xdpi + "\n\theightDPI:\t\t" + this.metrics.ydpi + "\n\twidthPixels:\t\t" + this.metrics.widthPixels + "\n\theightPixels:\t\t" + this.metrics.heightPixels + "\n\tscreenlayout=" + getResources().getConfiguration().screenLayout);
        DisplayMetrics displayMetrics2 = this.metrics;
        int i11 = displayMetrics2.widthPixels;
        this.maxDisplayWidth = i11;
        int i12 = displayMetrics2.heightPixels;
        this.maxDisplayHeight = i12;
        this.baseDisplayWidth = i11;
        this.baseDisplayHeight = i12;
        if (!IsPortrait() && (i9 = (displayMetrics = this.metrics).widthPixels) < (i10 = displayMetrics.heightPixels)) {
            this.maxDisplayWidth = i10;
            this.maxDisplayHeight = i9;
            this.baseDisplayWidth = i10;
            this.baseDisplayHeight = i9;
        }
        String str = Build.MODEL;
        if (str.startsWith("ADT")) {
            this.IsAndroidTV = true;
        }
        if (Build.MANUFACTURER.startsWith("NVIDIA") && str.startsWith("SHIELD Android TV")) {
            if (this.checkForMaxDisplaySize) {
                GetMaxDisplaySize();
            }
            this.isShieldTV = true;
        }
        NvUtil.getInstance().setActivity(this);
        NvUtil.getInstance().setAppLocalValue("STORAGE_ROOT", this.baseDirectory);
        NvUtil.getInstance().setAppLocalValue("STORAGE_ROOT_BASE", this.baseDirectoryRoot);
        this.hasTouchScreen = getResources().getConfiguration().touchscreen != 1;
        Log.d(TAG, "hastouchscreen " + this.hasTouchScreen + " touchscreen " + getResources().getConfiguration().touchscreen);
        this.activity = this;
        GetRealLocale();
        getWindow().addFlags(128);
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(268435457, "War:WarEngine");
        this.myWakeLock = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        boolean zIsPhone = IsPhone();
        this.isPhone = zIsPhone;
        DisplayMetrics displayMetrics3 = this.metrics;
        float f9 = displayMetrics3.widthPixels / displayMetrics3.xdpi;
        this.screenWidthInches = f9;
        float f10 = 6.0f;
        if (zIsPhone) {
            if (f9 < 3.5f) {
                this.screenWidthInches = 3.5f;
            }
            if (this.screenWidthInches > 6.0f) {
                this.screenWidthInches = f10;
            }
        } else {
            if (f9 < 6.0f) {
                this.screenWidthInches = 6.0f;
            }
            f10 = 10.0f;
            if (this.screenWidthInches > 10.0f) {
                this.screenWidthInches = f10;
            }
        }
        Log.d(TAG, "availableProcessors " + Runtime.getRuntime().availableProcessors() + " cpu " + getNumberOfProcessors());
        GetMemoryInfo(true);
        if (!this.isNativeApp) {
            super.onCreate(bundle);
        }
        if (!CustomLoadFunction()) {
            localHasGameData();
        }
        NetworkChange();
        try {
            initTouchSense(this);
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    @Override // com.wardrumstudios.utils.WarGamepad, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, d.p, androidx.fragment.app.u, android.app.Activity
    public void onDestroy() {
        if (this.DoLog) {
            Log.d(TAG, "Listener - onDestroy isFinishing " + isFinishing());
        }
        Process.killProcess(Process.myPid());
        super.onDestroy();
        Process.killProcess(Process.myPid());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.DoLog) {
            Log.d(TAG, "unregisterReceiver");
        }
        unregisterReceiver(this.mReceiver);
    }

    @Override // com.wardrumstudios.utils.WarGamepad, com.nvidia.devtech.NvEventQueueActivity, d.p, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, KeyEvent keyEvent) {
        if (!this.AllowLongPressForExit || i9 != 4 || keyEvent.isAltPressed() || !keyEvent.isLongPress()) {
            return super.onKeyDown(i9, keyEvent);
        }
        this.IsShowingBackMessage = 1;
        if (this.DoLog) {
            Log.d(TAG, "ShowExitDialog KeyDown");
        }
        ShowExitDialog();
        return true;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        lowMemoryEvent();
    }

    @Override // com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onPause() {
        b4.e eVar;
        if (this.DoLog) {
            Log.d(TAG, "Listener -  onPause");
        }
        SurfaceHolder surfaceHolder = this.cachedSurfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.setKeepScreenOn(false);
        }
        for (int i9 = 0; i9 < WarGamepad.MAX_GAME_PADS; i9++) {
            WarGamepad.GamePad gamePad = this.GamePads[i9];
            if (gamePad.active && (eVar = gamePad.mogaController) != null) {
                eVar.f2326g = 6;
                eVar.d(6);
                eVar.c();
            }
        }
        super.onPause();
        GetMemoryInfo(true);
        this.IsScreenPaused = true;
        this.paused = true;
    }

    @Override // androidx.fragment.app.u, androidx.activity.m, android.app.Activity
    public void onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i9, strArr, iArr);
        PrintStream printStream = System.out;
        printStream.println("onRequestPermissionsResult");
        if (i9 == 8001) {
            if (iArr.length > 0 && iArr[0] == 0) {
                localHasGameData();
            } else {
                printStream.println("Exiting App");
                finish();
            }
        }
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity, android.app.Activity
    public void onRestart() {
        if (this.DoLog) {
            Log.d(TAG, "Listener - onRestart");
        }
        super.onRestart();
    }

    @Override // com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onResume() {
        b4.e eVar;
        if (this.DoLog) {
            Log.d(TAG, "**** onResume viewIsActive " + this.viewIsActive + " isUserPresent " + this.isUserPresent);
        }
        super.onResume();
        for (int i9 = 0; i9 < WarGamepad.MAX_GAME_PADS; i9++) {
            WarGamepad.GamePad gamePad = this.GamePads[i9];
            if (gamePad.active && (eVar = gamePad.mogaController) != null) {
                eVar.f2326g = 5;
                eVar.d(5);
                eVar.c();
            }
        }
        if (this.isUserPresent) {
            if (this.viewIsActive && this.ResumeEventDone) {
                resumeEvent();
                SurfaceHolder surfaceHolder = this.cachedSurfaceHolder;
                if (surfaceHolder != null) {
                    surfaceHolder.setKeepScreenOn(true);
                }
            }
            this.IsScreenPaused = false;
        }
        this.paused = false;
    }

    @Override // com.wardrumstudios.utils.WarBase, d.p, androidx.fragment.app.u, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, d.p, androidx.fragment.app.u, android.app.Activity
    public void onStop() {
        if (this.DoLog) {
            Log.d(TAG, "Listener - onStop");
        }
        super.onStop();
    }

    @Override // com.wardrumstudios.utils.WarGamepad, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.IsShowingBackMessage != 2) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.DoLog) {
            Log.d(TAG, "onTouchEvent exitDialog " + this.exitDialog);
        }
        AlertDialog alertDialog = this.exitDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.IsShowingBackMessage = 0;
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (this.ResumeEventDone && this.isUserPresent && this.viewIsActive && !this.IsScreenPaused && !this.paused) {
            boolean z8 = this.GameIsFocused;
            if (z8 && !z) {
                pauseEvent();
            } else if (!z8 && z) {
                resumeEvent();
            }
            this.GameIsFocused = z;
        }
        super.onWindowFocusChanged(z);
        if (z) {
            hideSystemUI();
        }
    }

    public native void setTouchSenseFilepath(String str);

    public void SendStatEvent(String str, boolean z) {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    public void SetLocale(String str) {
        String str2;
        GetRealLocale();
        if (this.DoLog) {
            Log.d(TAG, "SetLocale " + str);
        }
        String strGetConfigSetting = GetConfigSetting("currentLanguage");
        if (this.DoLog) {
            Log.d(TAG, "SetLocale oldlang " + strGetConfigSetting);
        }
        if (str.equals("en")) {
            str2 = "GB";
            if (!this.DeviceCountry.equals("GB")) {
                str2 = "";
            } else if (!this.DeviceCountry.equals("GB")) {
                str2 = "US";
            }
        } else {
            str2 = "";
        }
        Locale locale = new Locale(str, str2);
        this.locale = locale;
        Locale.setDefault(locale);
        SetConfigSetting("currentLanguage", str);
    }
}
