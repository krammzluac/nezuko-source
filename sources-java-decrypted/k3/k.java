package k3;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.u0;
import androidx.lifecycle.y0;
import androidx.lifecycle.z0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class k implements androidx.lifecycle.v, z0, androidx.lifecycle.j, t3.e {
    public boolean B;
    public androidx.lifecycle.o C;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Context f5984s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public w f5985t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Bundle f5986u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.lifecycle.o f5987v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final l0 f5988w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f5989x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Bundle f5990y;
    public final androidx.lifecycle.x z = new androidx.lifecycle.x(this);
    public final t3.d A = new t3.d(this);

    public k(Context context, w wVar, Bundle bundle, androidx.lifecycle.o oVar, l0 l0Var, String str, Bundle bundle2) {
        this.f5984s = context;
        this.f5985t = wVar;
        this.f5986u = bundle;
        this.f5987v = oVar;
        this.f5988w = l0Var;
        this.f5989x = str;
        this.f5990y = bundle2;
        v4.d.S(new j(this, 0));
        v4.d.S(new j(this, 1));
        this.C = androidx.lifecycle.o.f1574t;
    }

    public final void a(androidx.lifecycle.o oVar) {
        v4.d.m(oVar, "maxState");
        this.C = oVar;
        b();
    }

    public final void b() {
        if (!this.B) {
            t3.d dVar = this.A;
            dVar.a();
            this.B = true;
            if (this.f5988w != null) {
                androidx.lifecycle.o0.d(this);
            }
            dVar.b(this.f5990y);
        }
        this.z.g(this.f5987v.ordinal() < this.C.ordinal() ? this.f5987v : this.C);
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj == null || !(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!v4.d.c(this.f5989x, kVar.f5989x) || !v4.d.c(this.f5985t, kVar.f5985t) || !v4.d.c(this.z, kVar.z) || !v4.d.c(this.A.f8794b, kVar.A.f8794b)) {
            return false;
        }
        Bundle bundle = this.f5986u;
        Bundle bundle2 = kVar.f5986u;
        if (!v4.d.c(bundle, bundle2)) {
            if (bundle == null || (setKeySet = bundle.keySet()) == null) {
                return false;
            }
            if (!setKeySet.isEmpty()) {
                for (String str : setKeySet) {
                    if (!v4.d.c(bundle.get(str), bundle2 != null ? bundle2.get(str) : null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // androidx.lifecycle.j
    public final h3.b getDefaultViewModelCreationExtras() {
        h3.d dVar = new h3.d(0);
        Context context = this.f5984s;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        LinkedHashMap linkedHashMap = dVar.f4814a;
        if (application != null) {
            linkedHashMap.put(u0.f1599s, application);
        }
        linkedHashMap.put(androidx.lifecycle.o0.f1579a, this);
        linkedHashMap.put(androidx.lifecycle.o0.f1580b, this);
        Bundle bundle = this.f5986u;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.o0.f1581c, bundle);
        }
        return dVar;
    }

    @Override // androidx.lifecycle.v
    public final androidx.lifecycle.p getLifecycle() {
        return this.z;
    }

    @Override // t3.e
    public final t3.c getSavedStateRegistry() {
        return this.A.f8794b;
    }

    @Override // androidx.lifecycle.z0
    public final y0 getViewModelStore() {
        if (!this.B) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        }
        if (this.z.f1608c == androidx.lifecycle.o.f1573s) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
        l0 l0Var = this.f5988w;
        if (l0Var == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
        }
        String str = this.f5989x;
        v4.d.m(str, "backStackEntryId");
        LinkedHashMap linkedHashMap = ((r) l0Var).f6038d;
        y0 y0Var = (y0) linkedHashMap.get(str);
        if (y0Var != null) {
            return y0Var;
        }
        y0 y0Var2 = new y0();
        linkedHashMap.put(str, y0Var2);
        return y0Var2;
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.f5985t.hashCode() + (this.f5989x.hashCode() * 31);
        Bundle bundle = this.f5986u;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i9 = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i9 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return this.A.f8794b.hashCode() + ((this.z.hashCode() + (iHashCode * 31)) * 31);
    }
}
