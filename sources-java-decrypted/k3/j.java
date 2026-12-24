package k3;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.r0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5981s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ k f5982t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(k kVar, int i9) {
        super(0);
        this.f5981s = i9;
        this.f5982t = kVar;
    }

    @Override // i7.a
    public final Object invoke() {
        int i9 = this.f5981s;
        k kVar = this.f5982t;
        switch (i9) {
            case 0:
                Context context = kVar.f5984s;
                Context applicationContext = context != null ? context.getApplicationContext() : null;
                return new r0(applicationContext instanceof Application ? (Application) applicationContext : null, kVar, kVar.f5986u);
            default:
                if (!kVar.B) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
                }
                androidx.lifecycle.x xVar = kVar.z;
                if (xVar.f1608c == androidx.lifecycle.o.f1573s) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.".toString());
                }
                h hVar = new h();
                hVar.f1525s = kVar.A.f8794b;
                hVar.f1526t = xVar;
                hVar.f1527u = null;
                return ((i) new d.e(kVar, hVar).g(i.class)).f5979d;
        }
    }
}
