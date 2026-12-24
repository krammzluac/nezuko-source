package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends h {
    final /* synthetic */ h0 this$0;

    public f0(h0 h0Var) {
        this.this$0 = h0Var;
    }

    @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        v4.d.m(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i9 = k0.f1558t;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            v4.d.k(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((k0) fragmentFindFragmentByTag).f1559s = this.this$0.z;
        }
    }

    @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        v4.d.m(activity, "activity");
        h0 h0Var = this.this$0;
        int i9 = h0Var.f1552t - 1;
        h0Var.f1552t = i9;
        if (i9 == 0) {
            Handler handler = h0Var.f1555w;
            v4.d.j(handler);
            handler.postDelayed(h0Var.f1557y, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        v4.d.m(activity, "activity");
        d0.a(activity, new e0(this.this$0));
    }

    @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        v4.d.m(activity, "activity");
        h0 h0Var = this.this$0;
        int i9 = h0Var.f1551s - 1;
        h0Var.f1551s = i9;
        if (i9 == 0 && h0Var.f1553u) {
            h0Var.f1556x.e(n.ON_STOP);
            h0Var.f1554v = true;
        }
    }
}
