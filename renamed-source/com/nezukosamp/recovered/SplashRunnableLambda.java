// [reconstructed] Original obfuscated name: u6.b
// [reconstructed] Recovered name: com.nezukosamp.recovered.SplashRunnableLambda (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: `postDelayed(new b(this,i9),2500L)`, `runOnUiThread(new b(this,1))`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

import android.content.Intent;
import com.nezukosamp.launcher.SplashActivity;
import com.nezukosamp.launcher.UpdateService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SplashRunnableLambda implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8985s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ SplashActivity f8986t;

    public /* synthetic */ SplashRunnableLambda(SplashActivity splashActivity, int i9) {
        this.f8985s = i9;
        this.f8986t = splashActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f8985s;
        SplashActivity splashActivity = this.f8986t;
        switch (i9) {
            case 0:
                String[] strArr = SplashActivity.f3536y;
                splashActivity.getClass();
                splashActivity.bindService(new Intent(splashActivity, (Class<?>) UpdateService.class), splashActivity.f3541w, 1);
                break;
            default:
                splashActivity.f3540v.setVisibility(8);
                break;
        }
    }
}
