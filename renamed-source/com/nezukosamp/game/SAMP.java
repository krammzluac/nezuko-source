// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game;

import android.content.res.AssetManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import com.nezukosamp.game.ui.UI;
import com.rockstargames.gtasa.GTASA;
import java.util.Objects;
import com.nezukosamp.recovered.StringDecryptor;

/* JADX INFO: loaded from: classes.dex */
public class SAMP extends GTASA {
    private static final String TAG = "SAMP";
    public UI ui;

    static {
        try {
            System.loadLibrary("NezukoSA-MP");
            System.loadLibrary("samp");
        } catch (ExceptionInInitializerError | UnsatisfiedLinkError e9) {
            String strA = "SAMP";
            String message = e9.getMessage();
            Objects.requireNonNull(message);
            Log.e(strA, message);
        }
    }

    private native void initializeSAMP(UI ui, AssetManager assetManager);

    private native boolean multiTouchEvent4Ex(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18);

    @Override // com.rockstargames.gtasa.GTASA, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarMedia, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarGamepad, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, androidx.activity.m, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Toaskotlinx.coroutines.sync.MutexImplakeText(this, "SA-MP Mobile Started", 1).show();
        if (getSharedPreferences("samp_settings", 0).getBoolean("cleo_scripts", false)) {
            try {
                System.loadLibrary("CLEO");
            } catch (ExceptionInInitializerError | UnsatisfiedLinkError e9) {
                String strA = "SAMP";
                String message = e9.getMessage();
                Objects.requireNonNull(message);
                Log.e(strA, message);
            }
        }
        if (getSharedPreferences("samp_settings", 0).getBoolean("aml_scripts", false)) {
            try {
                System.loadLibrary("AML");
            } catch (ExceptionInInitializerError | UnsatisfiedLinkError e10) {
                String strA2 = "SAMP";
                String message2 = e10.getMessage();
                Objects.requireNonNull(message2);
                Log.e(strA2, message2);
            }
        }
        if (getSharedPreferences("samp_settings", 0).getBoolean("monet_scripts", false)) {
            try {
                System.loadLibrary("monetloader");
            } catch (ExceptionInInitializerError | UnsatisfiedLinkError e11) {
                String strA3 = "SAMP";
                String message3 = e11.getMessage();
                Objects.requireNonNull(message3);
                Log.e(strA3, message3);
            }
        }
        UI ui = new UI(this);
        thirecovered.s.CoroutineGestureSlider2i = ui;
        ui.initializeUI();
        try {
            initializeSAMP(thirecovered.s.CoroutineGestureSlider2i, getAssets());
        } catch (UnsatisfiedLinkError e12) {
            String strA4 = "SAMP";
            String message4 = e12.getMessage();
            Objects.requireNonNull(message4);
            Log.e(strA4, message4);
        }
        if (getSharedPreferences("samp_settings", 0).getBoolean("fullscreen", false)) {
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 30) {
                getWindow().getAttributes().layoutInDisplayCutoutMode = 3;
            } else if (i9 >= 28) {
                getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
            }
            hideSystemUI();
        }
    }

    @Override // com.rockstargames.gtasa.GTASA, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarMedia, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarGamepad, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.u, android.app.Activity
    public void onDestroy() {
        Log.i("SAMP", "**** onDestroy");
        super.onDestroy();
    }

    @Override // com.rockstargames.gtasa.GTASA, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarMedia, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onPause() {
        Log.i("SAMP", "**** onPause");
        super.onPause();
    }

    @Override // com.rockstargames.gtasa.GTASA, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarMedia, com.nvidia.devtech.NvEventQueueActivity, android.app.Activity
    public void onRestart() {
        Log.i("SAMP", "**** onRestart");
        super.onRestart();
    }

    @Override // com.rockstargames.gtasa.GTASA, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarMedia, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onResume() {
        Log.i("SAMP", "**** onResume");
        super.onResume();
        thirecovered.s.CoroutineGestureSlider2i.onResume();
    }

    @Override // com.rockstargames.gtasa.GTASA, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarMedia, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarBase, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.u, android.app.Activity
    public void onStart() {
        Log.i("SAMP", "**** onStart");
        super.onStart();
    }

    @Override // com.rockstargames.gtasa.GTASA, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarMedia, com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.u, android.app.Activity
    public void onStop() {
        Log.i("SAMP", "**** onStop");
        super.onStop();
    }
}
