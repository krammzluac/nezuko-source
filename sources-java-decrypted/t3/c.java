package t3;

import android.os.Bundle;
import androidx.lifecycle.k;
import d.n;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import l.g;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f8789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f8791e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f8787a = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8792f = true;

    public final Bundle a(String str) {
        v4.d.m(str, "key");
        if (!this.f8790d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f8789c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f8789c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f8789c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f8789c = null;
        }
        return bundle2;
    }

    public final b b() {
        String str;
        b bVar;
        Iterator it = this.f8787a.iterator();
        do {
            l.e eVar = (l.e) it;
            if (!eVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            v4.d.l(entry, "components");
            str = (String) entry.getKey();
            bVar = (b) entry.getValue();
        } while (!v4.d.c(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return bVar;
    }

    public final void c(String str, b bVar) {
        Object obj;
        v4.d.m(str, "key");
        v4.d.m(bVar, "provider");
        g gVar = this.f8787a;
        l.c cVarB = gVar.b(str);
        if (cVarB != null) {
            obj = cVarB.f6133t;
        } else {
            l.c cVar = new l.c(str, bVar);
            gVar.f6144v++;
            l.c cVar2 = gVar.f6142t;
            if (cVar2 == null) {
                gVar.f6141s = cVar;
            } else {
                cVar2.f6134u = cVar;
                cVar.f6135v = cVar2;
            }
            gVar.f6142t = cVar;
            obj = null;
        }
        if (((b) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void d() {
        if (!this.f8792f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        n nVar = this.f8791e;
        if (nVar == null) {
            nVar = new n(this);
        }
        this.f8791e = nVar;
        try {
            k.class.getDeclaredConstructor(new Class[0]);
            n nVar2 = this.f8791e;
            if (nVar2 != null) {
                ((Set) nVar2.f3732b).add(k.class.getName());
            }
        } catch (NoSuchMethodException e9) {
            throw new IllegalArgumentException("Class " + k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e9);
        }
    }
}
