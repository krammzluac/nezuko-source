package k3;

import android.os.Bundle;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f6017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6018b;

    public abstract w a();

    public final n b() {
        n nVar = this.f6017a;
        if (nVar != null) {
            return nVar;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public w c(w wVar, Bundle bundle, c0 c0Var) {
        return wVar;
    }

    public void d(List list, c0 c0Var) {
        q7.e eVar = new q7.e(new q7.f(new q7.m(new z6.n(0, list), new p.v(this, c0Var, null, 8), 1)));
        while (eVar.hasNext()) {
            b().d((k) eVar.next());
        }
    }

    public void e(n nVar) {
        this.f6017a = nVar;
        this.f6018b = true;
    }

    public void f(Bundle bundle) {
    }

    public Bundle g() {
        return null;
    }

    public void h(k kVar, boolean z) {
        v4.d.m(kVar, "popUpTo");
        List list = (List) b().f6013e.f9393s.getValue();
        if (!list.contains(kVar)) {
            throw new IllegalStateException(("popBackStack was called with " + kVar + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        k kVar2 = null;
        while (i()) {
            kVar2 = (k) listIterator.previous();
            if (v4.d.c(kVar2, kVar)) {
                break;
            }
        }
        if (kVar2 != null) {
            b().b(kVar2, z);
        }
    }

    public boolean i() {
        return true;
    }
}
