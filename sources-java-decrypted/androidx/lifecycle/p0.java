package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements t3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t3.c f1582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f1584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y6.i f1585d;

    public p0(t3.c cVar, z0 z0Var) {
        v4.d.m(cVar, "savedStateRegistry");
        v4.d.m(z0Var, "viewModelStoreOwner");
        this.f1582a = cVar;
        this.f1585d = v4.d.S(new r.j0(23, z0Var));
    }

    @Override // t3.b
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1584c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((q0) this.f1585d.getValue()).f1587d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((m0) entry.getValue()).f1568e.a();
            if (!v4.d.c(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.f1583b = false;
        return bundle;
    }
}
