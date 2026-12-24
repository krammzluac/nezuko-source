package androidx.lifecycle;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends h {
    final /* synthetic */ h0 this$0;

    public e0(h0 h0Var) {
        this.this$0 = h0Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        v4.d.m(activity, "activity");
        this.this$0.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        v4.d.m(activity, "activity");
        h0 h0Var = this.this$0;
        int i9 = h0Var.f1551s + 1;
        h0Var.f1551s = i9;
        if (i9 == 1 && h0Var.f1554v) {
            h0Var.f1556x.e(n.ON_START);
            h0Var.f1554v = false;
        }
    }
}
