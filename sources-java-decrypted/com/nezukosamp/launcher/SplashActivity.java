package com.nezukosamp.launcher;

import android.content.Intent;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Messenger;
import android.os.StrictMode;
import android.util.Log;
import android.widget.Toast;
import b4.d;
import com.google.android.material.textview.MaterialTextView;
import com.nezukosamp.game.R;
import d.j;
import d.p;
import h2.g;
import i2.h;
import java.io.File;
import java.io.IOException;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import r6.a;
import u6.b;
import x6.e;

/* JADX INFO: loaded from: classes.dex */
public class SplashActivity extends p implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String[] f3536y = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO"};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j f3537s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Messenger f3538t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Messenger f3539u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public GLSurfaceView f3540v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f3541w = new d(1, this);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f3542x = 0;

    public static void g(SplashActivity splashActivity) {
        if (splashActivity.isFinishing()) {
            return;
        }
        try {
            Intent intent = new Intent(splashActivity, (Class<?>) MainActivity.class);
            intent.putExtra("ahahahahadog", "getrektkid");
            splashActivity.startActivity(intent);
            splashActivity.finish();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void h() {
        getExternalFilesDir("/");
        getObbDir();
        getExternalMediaDirs();
        if (!e.h(this)) {
            Toast.makeText(this, "No internet connection!", 1).show();
            return;
        }
        int i9 = 0;
        if (!getSharedPreferences("samp_settings", 0).getString("files_type", "none").equals("lite")) {
            getSharedPreferences("samp_settings", 0).edit().putString("files_type", "lite").apply();
        }
        new Handler().postDelayed(new b(this, i9), 2500L);
    }

    @Override // androidx.activity.m, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        if (System.currentTimeMillis() - this.f3542x <= 2000) {
            finish();
        } else {
            Toast.makeText(this, "Press again to quit.", 1).show();
            this.f3542x = System.currentTimeMillis();
        }
    }

    @Override // androidx.fragment.app.u, androidx.activity.m, h2.m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        super.onCreate(bundle);
        setContentView(R.layout.activity_splash);
        ((MaterialTextView) findViewById(R.id.ahahaha)).setText(e.f10627d);
        int i9 = 0;
        this.f3537s = new j(this, i9);
        this.f3538t = new Messenger(this.f3537s);
        File file = new File(e.f10624a, "NezukoSA-MP_log.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            Runtime.getRuntime().exec("logcat -f " + file);
        } catch (IOException e9) {
            e9.printStackTrace();
        }
        String string = getSharedPreferences("samp_settings", 0).getString("gpu_type", "");
        if (!string.isEmpty()) {
            try {
                e.f10633j = x6.d.valueOf(string);
            } catch (Exception unused) {
            }
        }
        GLSurfaceView gLSurfaceView = (GLSurfaceView) findViewById(R.id.surface);
        this.f3540v = gLSurfaceView;
        gLSurfaceView.setRenderer(this);
        Toast.makeText(this, "Nezuko SA-MP1.0.3", 0).show();
        String[] strArr = f3536y;
        int length = strArr.length;
        while (i9 < length) {
            if (h.a(this, strArr[i9]) != 0) {
                g.d(this, strArr, 1337);
                return;
            }
            i9++;
        }
        h();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
    }

    @Override // androidx.fragment.app.u, androidx.activity.m, android.app.Activity
    public final void onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        if (i9 == 1337) {
            for (int i10 : iArr) {
                if (i10 != 0) {
                    Toast.makeText(this, "Permissions not granted! (try to give from app settings)", 1).show();
                    break;
                }
            }
            h();
        }
        super.onRequestPermissionsResult(i9, strArr, iArr);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i9, int i10) {
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        x6.d dVar;
        String strGlGetString = gl10.glGetString(7937);
        Log.i("SplashActivity", "Renderer: " + strGlGetString);
        String strGlGetString2 = gl10.glGetString(7939);
        Log.i("SplashActivity", "Extensions: " + strGlGetString2);
        if (strGlGetString2.contains("GL_IMG_texture_compression_pvrtc")) {
            dVar = x6.d.f10621u;
        } else {
            dVar = (strGlGetString2.contains("GL_EXT_texture_compression_dxt1") || strGlGetString2.contains("GL_EXT_texture_compression_s3tc") || strGlGetString2.contains("GL_AMD_compressed_ATC_texture")) ? x6.d.f10620t : x6.d.f10622v;
        }
        e.f10633j = dVar;
        getSharedPreferences("samp_settings", 0).edit().putString("gpu_type", dVar.name()).apply();
        Log.i("SplashActivity", "GPU_TYPE: " + e.f10633j.name());
        int iGlGetError = gl10.glGetError();
        if (iGlGetError != 0) {
            Log.e("SplashActivity", "OpenGL error: " + iGlGetError);
        }
        runOnUiThread(new b(this, 1));
    }
}
