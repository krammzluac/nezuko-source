// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.launcher;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.widget.ProgressBar;
import android.widget.Toast;
import recovered.b4.ServiceConnectionControllerServiceKoneksi;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import androidx.appcompat.app.AppCompatActivity;
import com.nezukosamp.recovered.StringDecryptor;
import com.nezukosamp.recovered.UpdateActivityHandler;
import com.nezukosamp.recovered.UpdateActivityMode;
import com.nezukosamp.recovered.SettingsHelper;

/* JADX INFO: loaded from: classes.dex */
public class UpdateActivity extends p {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f3543y = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Messenger f3545t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3547v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Messenger f3544s = new Messenger(new f(this));

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public g f3546u = g.f8997s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f3548w = new d(2, this);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f3549x = 0;

    public final void g(boolean z, long j5, long j9) {
        ProgressBar progressBar = (ProgressBar) findViewById(R.iandroidx.appcompat.app.AppCompatActivityrogressBar);
        ((MaterialTextView) findViewById(R.iandroidx.appcompat.app.AppCompatActivityrogress)).setText("");
        ((MaterialTextView) findViewById(R.id.filename)).setText("");
        ((MaterialTextView) findViewById(R.id.size)).setText("");
        progressBaandroidx.compose.foundation.BorderStrokeetIndeterminate(true);
        if (z) {
            progressBaandroidx.compose.foundation.BorderStrokeetMax((int) j5);
            progressBaandroidx.compose.foundation.BorderStrokeetProgress((int) j9);
        }
    }

    @Override // androidx.activity.m, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        if (System.currentTimeMillis() - this.f3549x <= 2000) {
            finish();
        } else {
            Toaskotlinx.coroutines.sync.MutexImplakeText(this, "Press again to quit.", 1).show();
            this.f3549x = System.currentTimeMillis();
        }
    }

    @Override // androidx.fragment.app.u, androidx.activity.m, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_update);
        getWindow().addFlags(128);
        g(false, 0L, 0L);
        ((MaterialTextView) findViewById(R.id.update_state)).setText("Preparing...");
        ((MaterialTextView) findViewById(R.id.ahahaha)).setText(e.f10627d);
        g gVarValueOf = g.valueOf(getIntent().getStringExtra("mode"));
        this.f3546u = gVarValueOf;
        if (this.f3545t == null) {
            bindService(new Intent(this, (Class<?>) UpdateService.class), this.f3548w, 1);
            return;
        }
        if (gVarValueOf == g.f8998t) {
            Message messageObtain = Message.obtain((Handler) null, 7);
            messageObtain.replyTo = this.f3544s;
            try {
                this.f3545t.send(messageObtain);
            } catch (RemoteException e9) {
                e9.printStackTrace();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.u, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unbindService(this.f3548w);
    }
}
