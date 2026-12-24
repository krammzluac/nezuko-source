package com.arizona.game;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import com.nezukosamp.game.SAMP;
import com.nezukosamp.game.ui.UI;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class GTASA extends SAMP implements UI.Listener {
    private static final String TAG = "GTASAMainClass";
    private boolean isAutocompleteEnabled = true;
    private boolean isInit = false;
    private boolean isNewInterface = false;
    private boolean isNewKeyboard = true;
    private boolean show_fps = false;

    private void CloseAll() {
        OnKeyboardClosedWrapper();
    }

    private native void InitSetting(boolean z, int i9, boolean z8);

    private void InitSettingWrapper(boolean z, int i9, boolean z8) {
        try {
            InitSetting(z, i9, z8);
        } catch (UnsatisfiedLinkError e9) {
            Log.w(TAG, "Unable to call native method", e9);
        }
    }

    private native void OnInputEnd(String str);

    private void OnInputEndWrapper(String str) {
        try {
            OnInputEnd(str);
        } catch (UnsatisfiedLinkError e9) {
            Log.w(TAG, "Unable to call native method", e9);
        }
    }

    private native void OnKeyboardClosed();

    private void OnKeyboardClosedWrapper() {
        try {
            OnKeyboardClosed();
        } catch (UnsatisfiedLinkError e9) {
            Log.w(TAG, "Unable to call native method", e9);
        }
    }

    private native void clicked(int i9, int i10, int i11, byte[] bArr);

    private SharedPreferences getSettingsPreferences() {
        return getSharedPreferences("samp_settings", 0);
    }

    private native void onDialogResponse(int i9, int i10, int i11, byte[] bArr);

    private native void sliderValueChanged(int i9, int i10, int i11);

    private native void switchStatusChanged(int i9, int i10, boolean z);

    private native void viewShownStatusChanged(int i9, boolean z);

    public void InitGui() {
        boolean z = this.isNewInterface;
        boolean z8 = this.show_fps;
        InitSettingWrapper(z, z8 ? 1 : 0, this.isNewKeyboard);
        this.isInit = true;
    }

    public native void InitModloaderConfig(int i9);

    public void InitModloaderConfigWrapper(int i9) {
        try {
            InitModloaderConfig(i9);
        } catch (UnsatisfiedLinkError e9) {
            Log.w(TAG, "Unable to call native method", e9);
        }
    }

    public void SetInputLayout(int i9) {
        this.ui.showKeyboard(i9 == 1);
    }

    @Override // com.nezukosamp.game.ui.UI.Listener
    public void _keyboardSend(String str) {
        OnInputEndWrapper(str);
        CloseAll();
    }

    public void addKeyboardHistory(byte[] bArr) {
    }

    public void addSliderToAzVoicePlayersSettings(int i9, int i10, int i11, byte[] bArr, int i12) {
    }

    public int addSliderToAzVoiceSettings(int i9, int i10, int i11, byte[] bArr) {
        return 0;
    }

    public void clickedWrapper(int i9, int i10, int i11) {
        try {
            clicked(i9, i10, i11, "".getBytes(StandardCharsets.UTF_8));
        } catch (Exception e9) {
            Log.w(TAG, "Exception during call clicked, uiID:" + i9 + ", buttonID: " + i10 + ", subID" + i11, e9);
        }
    }

    public void destroyDialog() {
    }

    public void exitGame() {
        finish();
    }

    public boolean getAutocompleteState() {
        return this.isAutocompleteEnabled;
    }

    public int getModloaderState() {
        return getSettingsPreferences().getInt("modloader", 0);
    }

    public String getPlayerNickname() {
        return getSharedPreferences("samp_settings", 0).getString("nick_name", "samp_player");
    }

    public native void initSAMP();

    public void initSAMPWrapper() {
        try {
            initSAMP();
        } catch (UnsatisfiedLinkError e9) {
            Log.w(TAG, "Unable to call native method", e9);
        }
    }

    public void inputFinished(String str, int i9) {
    }

    public native void main();

    public void mainWrapper() {
        try {
            main();
        } catch (Exception e9) {
            Log.w(TAG, "Unable to call native method", e9);
        }
    }

    @Override // com.wardrumstudios.utils.WarBase, androidx.fragment.app.u, androidx.activity.m, android.app.Activity
    public void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
    }

    @Override // com.nezukosamp.game.SAMP, com.rockstargames.gtasa.GTASA, com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarGamepad, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, androidx.activity.m, h2.m, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.isNewInterface = false;
        this.isNewKeyboard = getSharedPreferences("samp_settings", 0).getBoolean("system_keyboard", true);
        this.show_fps = getSharedPreferences("samp_settings", 0).getBoolean("display_fps", false);
        InitModloaderConfigWrapper(getSharedPreferences("samp_settings", 0).getBoolean("modloader", false) ? 2 : 0);
        initSAMPWrapper();
    }

    @Override // com.nezukosamp.game.SAMP, com.rockstargames.gtasa.GTASA, com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarGamepad, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, d.p, androidx.fragment.app.u, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    public void onDialogResponseWrapper(int i9, int i10, int i11, byte[] bArr) {
        try {
            onDialogResponse(i9, i10, i11, bArr);
        } catch (Exception e9) {
            Log.w(TAG, "onDialogResponseWrapper: failed to call native method", e9);
        }
    }

    @Override // com.nezukosamp.game.SAMP, com.rockstargames.gtasa.GTASA, com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.nezukosamp.game.SAMP, com.rockstargames.gtasa.GTASA, com.wardrumstudios.utils.WarMedia, com.nvidia.devtech.NvEventQueueActivity, android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    @Override // com.nezukosamp.game.SAMP, com.rockstargames.gtasa.GTASA, com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isInit) {
            CloseAll();
        }
    }

    @Override // com.nezukosamp.game.SAMP, com.rockstargames.gtasa.GTASA, com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarBase, d.p, androidx.fragment.app.u, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.nezukosamp.game.SAMP, com.rockstargames.gtasa.GTASA, com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, d.p, androidx.fragment.app.u, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.wardrumstudios.utils.WarMedia, com.wardrumstudios.utils.WarGamepad, com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int x8 = 0;
        int y8 = 0;
        int x9 = 0;
        int y9 = 0;
        int x10 = 0;
        int y10 = 0;
        int x11 = 0;
        int y11 = 0;
        for (int i9 = 0; i9 < pointerCount; i9++) {
            int pointerId = motionEvent.getPointerId(i9);
            if (pointerId == 0) {
                x8 = (int) motionEvent.getX(i9);
                y8 = (int) motionEvent.getY(i9);
            } else if (pointerId == 1) {
                x9 = (int) motionEvent.getX(i9);
                y9 = (int) motionEvent.getY(i9);
            } else if (pointerId == 2) {
                x10 = (int) motionEvent.getX(i9);
                y10 = (int) motionEvent.getY(i9);
            } else if (pointerId == 3) {
                x11 = (int) motionEvent.getX(i9);
                y11 = (int) motionEvent.getY(i9);
            }
        }
        multiTouchEvent4(motionEvent.getActionMasked(), motionEvent.getPointerId(motionEvent.getActionIndex()), x8, y8, x9, y9, x10, y10, x11, y11, motionEvent);
        return true;
    }

    public void removeAllSlidersFormPlayersVoiceSettings() {
    }

    public void removeMainScreen() {
    }

    public void removeSliderFromAzVoicePlayerSettingsByPlayerId(int i9) {
    }

    public void removeSliderFromAzVoiceSettingsBySliderId(int i9) {
    }

    public void requestInput(int i9, boolean z, String str) {
    }

    public void sendFrontendMessage(int i9, int i10, String str) {
    }

    public void setAutocompleteState(boolean z) {
    }

    public void setAzVoiceUserSliders(byte[][] bArr, int[] iArr, int[] iArr2, int i9, int i10) {
    }

    public void setBinderName(int i9, byte[] bArr) {
    }

    public void setBinderState(int i9, boolean z) {
    }

    public void setChatFontSize(float f9) {
        getSettingsPreferences().edit().putFloat("CHAT_FONT_SIZE", f9).apply();
    }

    public void setChatPageSize(int i9) {
        getSettingsPreferences().edit().putInt("CHAT_PAGE_SIZE", i9).apply();
    }

    public void setChatPrintTimestamp(boolean z) {
        getSettingsPreferences().edit().putBoolean("CHAT_PRINT_TIMESTAMP", z).apply();
    }

    public void setIsHeadMoving(boolean z) {
        getSettingsPreferences().edit().putBoolean("IS_HEAD_MOVING", z).apply();
    }

    public void setUIElementVisible(int i9, boolean z, boolean z8) {
    }

    public void showPlayerDialog(int i9, int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
    }

    public void sliderValueChangedWrapper(int i9, int i10, int i11) {
        try {
            sliderValueChanged(i9, i10, i11);
        } catch (Exception e9) {
            Log.w(TAG, "sliderValueChangedWrapper: failed to call native method", e9);
        }
    }

    public void switchStatusChangedWrapper(int i9, int i10, boolean z) {
        try {
            switchStatusChanged(i9, i10, z);
        } catch (Exception e9) {
            Log.w(TAG, "switchStatusChangedWrapper: failed to call native method", e9);
        }
    }

    public void viewShownStatusChangedWrapper(int i9, boolean z) {
        try {
            viewShownStatusChanged(i9, z);
        } catch (Exception e9) {
            Log.w(TAG, "viewShownStatusChangedWrapper: failed to call native method", e9);
        }
    }

    public void clickedWrapper(int i9, int i10, int i11, byte[] bArr) {
        try {
            clicked(i9, i10, i11, bArr);
        } catch (Exception e9) {
            Log.w(TAG, "Exception during call clicked, uiID:" + i9 + ", buttonID: " + i10 + ", subID" + i11 + ", payload:" + new String(bArr), e9);
        }
    }
}
