package l;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final HashMap f6130w = new HashMap();

    @Override // l.g
    public final c b(Object obj) {
        return (c) this.f6130w.get(obj);
    }

    @Override // l.g
    public final Object d(Object obj) {
        Object objD = super.d(obj);
        this.f6130w.remove(obj);
        return objD;
    }

    public final Object f(Object obj, Object obj2) {
        c cVarB = b(obj);
        if (cVarB != null) {
            return cVarB.f6133t;
        }
        HashMap map = this.f6130w;
        c cVar = new c(obj, obj2);
        this.f6144v++;
        c cVar2 = this.f6142t;
        if (cVar2 == null) {
            this.f6141s = cVar;
        } else {
            cVar2.f6134u = cVar;
            cVar.f6135v = cVar2;
        }
        this.f6142t = cVar;
        map.put(obj, cVar);
        return null;
    }
}
