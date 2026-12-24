package a0;

import c0.e0;
import c0.m1;
import c0.v2;
import s7.c1;
import s7.j0;
import s7.u0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r0.c f74a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f75b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f77d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Float f78e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r0.c f79f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q.c f80g = i8.d.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q.c f81h = i8.d.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q.c f82i = i8.d.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s7.n f83j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m1 f84k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m1 f85l;

    public p(r0.c cVar, float f9, boolean z) {
        this.f74a = cVar;
        this.f75b = f9;
        this.f76c = z;
        s7.n nVar = new s7.n(true);
        nVar.P(null);
        this.f83j = nVar;
        Boolean bool = Boolean.FALSE;
        v2 v2Var = v2.f2645a;
        this.f84k = e0.z(bool, v2Var);
        this.f85l = e0.z(bool, v2Var);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(c7.e eVar) throws Throwable {
        i iVar;
        p pVar;
        Object objM;
        Object objH;
        if (eVar instanceof i) {
            iVar = (i) eVar;
            int i9 = iVar.f61v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                iVar.f61v = i9 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, eVar);
            }
        } else {
            iVar = new i(this, eVar);
        }
        Object obj = iVar.f59t;
        d7.a aVar = d7.a.f4017s;
        int i10 = iVar.f61v;
        y6.l lVar = y6.l.f10897a;
        if (i10 != 0) {
            if (i10 == 1) {
                pVar = iVar.f58s;
                c6.w(obj);
            } else if (i10 == 2) {
                pVar = iVar.f58s;
                c6.w(obj);
                iVar.f58s = null;
                iVar.f61v = 3;
                pVar.getClass();
                objH = j7.v.h(new o(pVar, null), iVar);
                if (objH != aVar) {
                    objH = lVar;
                }
                if (objH == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            return lVar;
        }
        c6.w(obj);
        iVar.f58s = this;
        iVar.f61v = 1;
        Object objH2 = j7.v.h(new m(this, null), iVar);
        if (objH2 != aVar) {
            objH2 = lVar;
        }
        if (objH2 == aVar) {
            return aVar;
        }
        pVar = this;
        pVar.f84k.a(Boolean.TRUE);
        iVar.f58s = pVar;
        iVar.f61v = 2;
        while (true) {
            s7.n nVar = pVar.f83j;
            Object objM2 = nVar.M();
            if (!(objM2 instanceof u0)) {
                if (!(objM2 instanceof s7.p)) {
                    objM = s7.z.M(objM2);
                    break;
                }
                throw ((s7.p) objM2).f8648a;
            }
            if (nVar.a0(objM2) >= 0) {
                c1 c1Var = new c1(v4.d.N(iVar), nVar);
                c1Var.q();
                c1Var.n(new s7.e(1, nVar.Q(false, true, new j0(2, c1Var))));
                objM = c1Var.p();
                break;
            }
        }
        if (objM == aVar) {
            return aVar;
        }
        iVar.f58s = null;
        iVar.f61v = 3;
        pVar.getClass();
        objH = j7.v.h(new o(pVar, null), iVar);
        if (objH != aVar) {
            objH = lVar;
        }
        if (objH == aVar) {
            return aVar;
        }
        return lVar;
    }
}
