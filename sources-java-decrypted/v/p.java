package v;

import j7.v;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class p extends b implements f1.g, e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j f9088v;

    public static final r0.d f(p pVar, e1.l lVar, i7.a aVar) {
        r0.d dVar;
        e1.l lVarE = pVar.e();
        if (lVarE == null) {
            return null;
        }
        if (!lVar.m()) {
            lVar = null;
        }
        if (lVar == null || (dVar = (r0.d) aVar.invoke()) == null) {
            return null;
        }
        r0.d dVarW = lVarE.w(lVar, false);
        return dVar.f(z.f(dVarW.f7789a, dVarW.f7790b));
    }

    @Override // v.e
    public final Object d(e1.l lVar, i7.a aVar, c7.e eVar) {
        Object objH = v.h(new n(this, lVar, aVar, new o(this, lVar, aVar, 0), null), eVar);
        return objH == d7.a.f4017s ? objH : y6.l.f10897a;
    }

    @Override // f1.g
    public final f1.i getKey() {
        return d.f9063a;
    }

    @Override // f1.g
    public final Object getValue() {
        return this;
    }
}
