package t3;

import android.os.Bundle;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.savedstate.Recreator;
import java.util.Map;
import k3.m;
import l.g;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f8793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f8794b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8795c;

    public d(e eVar) {
        this.f8793a = eVar;
    }

    public final void a() {
        e eVar = this.f8793a;
        p lifecycle = eVar.getLifecycle();
        if (((x) lifecycle).f1608c != o.f1574t) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        lifecycle.a(new Recreator(eVar));
        c cVar = this.f8794b;
        cVar.getClass();
        if (!(!cVar.f8788b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        lifecycle.a(new m(2, cVar));
        cVar.f8788b = true;
        this.f8795c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.f8795c) {
            a();
        }
        x xVar = (x) this.f8793a.getLifecycle();
        if (!(!(xVar.f1608c.compareTo(o.f1576v) >= 0))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + xVar.f1608c).toString());
        }
        c cVar = this.f8794b;
        if (!cVar.f8788b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!cVar.f8790d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        cVar.f8789c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        cVar.f8790d = true;
    }

    public final void c(Bundle bundle) {
        v4.d.m(bundle, "outBundle");
        c cVar = this.f8794b;
        cVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = cVar.f8789c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        g gVar = cVar.f8787a;
        gVar.getClass();
        l.d dVar = new l.d(gVar);
        gVar.f6143u.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((b) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
