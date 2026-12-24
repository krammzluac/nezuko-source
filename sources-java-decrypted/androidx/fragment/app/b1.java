package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements androidx.lifecycle.j, t3.e, androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r f1311s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.lifecycle.y0 f1312t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.lifecycle.x f1313u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public t3.d f1314v = null;

    public b1(r rVar, androidx.lifecycle.y0 y0Var) {
        this.f1311s = rVar;
        this.f1312t = y0Var;
    }

    public final void a(androidx.lifecycle.n nVar) {
        this.f1313u.e(nVar);
    }

    public final void b() {
        if (this.f1313u == null) {
            this.f1313u = new androidx.lifecycle.x(this);
            t3.d dVar = new t3.d(this);
            this.f1314v = dVar;
            dVar.a();
            androidx.lifecycle.o0.d(this);
        }
    }

    @Override // androidx.lifecycle.j
    public final h3.b getDefaultViewModelCreationExtras() {
        Application application;
        r rVar = this.f1311s;
        Context applicationContext = rVar.C().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        h3.d dVar = new h3.d(0);
        LinkedHashMap linkedHashMap = dVar.f4814a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.u0.f1599s, application);
        }
        linkedHashMap.put(androidx.lifecycle.o0.f1579a, this);
        linkedHashMap.put(androidx.lifecycle.o0.f1580b, this);
        Bundle bundle = rVar.f1464x;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.o0.f1581c, bundle);
        }
        return dVar;
    }

    @Override // androidx.lifecycle.v
    public final androidx.lifecycle.p getLifecycle() {
        b();
        return this.f1313u;
    }

    @Override // t3.e
    public final t3.c getSavedStateRegistry() {
        b();
        return this.f1314v.f8794b;
    }

    @Override // androidx.lifecycle.z0
    public final androidx.lifecycle.y0 getViewModelStore() {
        b();
        return this.f1312t;
    }
}
