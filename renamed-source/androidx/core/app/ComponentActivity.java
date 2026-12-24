// [reconstructed] Original obfuscated name: h2.m
// [reconstructed] Recovered name: androidx.core.app.ComponentActivity (confidence: Tinggi)
// [reconstructed] Evidence: extends Activity, `getExtraData/putExtraData`, dumpable `--list-dumpables`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.k0;
import androidx.lifecycle.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class ComponentActivity extends Activity implements androidx.lifecycle.v, r2.l {
    private o.k mExtraDataMap = new o.k();
    private x mLifecycleRegistry = new x(this);

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.t(decorView, keyEvent)) {
            return recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.u(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.t(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    @Deprecated
    public <T extends l> T getExtraData(Class<T> cls) {
        recovered.a2.StringBuilderConstraintLayoutCompose.v(this.mExtraDataMap.getOrDefault(cls, null));
        return null;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i9 = k0.f1558t;
        v1.u.d(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        x xVar = this.mLifecycleRegistry;
        androidx.lifecycle.o oVar = androidx.lifecycle.o.f1575u;
        xVar.getClass();
        xVar.d("markState");
        xVar.g(oVar);
        super.onSaveInstanceState(bundle);
    }

    @Deprecated
    public void putExtraData(l lVar) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    public final boolean shouldDumpInternalState(String[] strArr) {
        boolean zB0 = false;
        if (strArr != null && strArr.length > 0) {
            String str = strArr[0];
            str.getClass();
            switch (str) {
                case "--translation":
                    if (Build.VERSION.SDK_INT >= 31) {
                        zB0 = true;
                        break;
                    }
                    break;
                case "--dump-dumpable":
                case "--list-dumpables":
                    zB0 = recovered.q4.KBComposeRuntimeAndroidX.b0();
                    break;
                case "--contentcapture":
                    if (Build.VERSION.SDK_INT >= 29) {
                        zB0 = true;
                        break;
                    }
                    break;
                case "--autofill":
                    if (Build.VERSION.SDK_INT >= 26) {
                        zB0 = true;
                        break;
                    }
                    break;
            }
        }
        return !zB0;
    }

    @Override // r2.l
    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }
}
