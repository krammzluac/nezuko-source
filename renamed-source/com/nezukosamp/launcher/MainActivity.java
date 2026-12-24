// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.launcher;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.imageview.ShapeableImageView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import androidx.appcompat.app.AppCompatActivity;
import recovered.h2.ActivityCompatRequireViewById;
import androidx.core.app.ActivityCompat;
import androidx.navigation.NavController;
import recovered.k3.NavOptionsMerged;
import recovered.q7.KotlinSequencesSequencesKtBucket2;
import recovered.q7.KotlinSequencesSequencesKtBucket;
import com.nezukosamp.recovered.StringDecryptor;
import com.nezukosamp.recovered.SettingsHelper;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends p {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f3534t = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3535s = 0;

    @Override // androidx.activity.m, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        if (System.currentTimeMillis() - this.f3535s <= 2000) {
            finish();
        } else {
            Toaskotlinx.coroutines.sync.MutexImplakeText(this, "Press again to quit.", 1).show();
            this.f3535s = System.currentTimeMillis();
        }
    }

    @Override // androidx.fragment.app.u, androidx.activity.m, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        View viewFindViewById;
        super.onCreate(bundle);
        int i9 = 1;
        if (!e.h(this)) {
            Toaskotlinx.coroutines.sync.MutexImplakeText(this, "No internet connection!", 1).show();
            try {
                startActivity(new Intent(this, (Class<?>) SplashActivity.class));
                finish();
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
        setContentView(R.layout.activity_main);
        ((MaterialTextView) findViewById(R.id.ahahaha)).setText(e.f10627d);
        int i10 = R.id.nav_host_fragment;
        int i11 = g.f4794b;
        if (Build.VERSION.SDK_INT >= 28) {
            viewFindViewById = (View) d.a(this, i10);
        } else {
            viewFindViewById = findViewById(i10);
            if (viewFindViewById == null) {
                throw new IllegalArgumentException("ID does not reference a View inside this Activity");
            }
        }
        recovered.v4.DiDalamnyaXLong.l(viewFindViewById, "requireViewById<View>(activity, viewId)");
        a0 a0Var = (a0) i.z(i.A(j.y(viewFindViewById, b.B), b.C));
        if (a0Var == null) {
            throw new IllegalStateException("Activity " + this + " does not have a NavController set on " + i10);
        }
        ShapeableImageView shapeableImageView = (ShapeableImageView) findViewById(R.id.home_button);
        ShapeableImageView shapeableImageView2 = (ShapeableImageView) findViewById(R.iandroidx.appcompat.app.AppCompatActivitylay_button);
        ShapeableImageView shapeableImageView3 = (ShapeableImageView) findViewById(R.id.settings_button);
        shapeableImageView.setOnClickListener(new com.nezukosamp.recovered.NavigationClickLambda(a0Var, 0));
        shapeableImageView2.setOnClickListener(new com.nezukosamp.recovered.NavigationClickLambda(a0Var, i9));
        shapeableImageView3.setOnClickListener(new com.nezukosamp.recovered.NavigationClickLambda(a0Var, 2));
    }
}
