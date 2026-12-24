package r;

import c0.n2;
import c0.s2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7601s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7602t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f7603u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s.t0 f7604v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ long f7605w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ t.m f7606x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7607y;
    public final /* synthetic */ s2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(s.t0 t0Var, long j5, t.m mVar, c0.j1 j1Var, s2 s2Var, c7.e eVar) {
        super(2, eVar);
        this.f7604v = t0Var;
        this.f7605w = j5;
        this.f7606x = mVar;
        this.f7607y = j1Var;
        this.z = s2Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        i0 i0Var = new i0(this.f7604v, this.f7605w, this.f7606x, this.f7607y, this.z, eVar);
        i0Var.f7603u = obj;
        return i0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((i0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[RETURN] */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        s7.x0 x0VarO;
        Object objC;
        boolean z;
        t.o oVar;
        t.p pVar;
        t.p pVar2;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7602t;
        y6.l lVar = y6.l.f10897a;
        c0.j1 j1Var = this.f7607y;
        t.m mVar = this.f7606x;
        if (i9 != 0) {
            if (i9 == 1) {
                x0VarO = (s7.x0) this.f7603u;
                c6.w(obj);
                objC = obj;
            } else if (i9 == 2) {
                z = this.f7601s;
                c6.w(obj);
                if (z) {
                    oVar = new t.o(this.f7605w);
                    pVar = new t.p(oVar);
                    this.f7603u = pVar;
                    this.f7602t = 3;
                    if (mVar.a(oVar, this) == aVar) {
                        return aVar;
                    }
                    pVar2 = pVar;
                    this.f7603u = null;
                    this.f7602t = 4;
                    if (mVar.a(pVar2, this) == aVar) {
                        return aVar;
                    }
                }
            } else if (i9 == 3) {
                pVar2 = (t.p) this.f7603u;
                c6.w(obj);
                this.f7603u = null;
                this.f7602t = 4;
                if (mVar.a(pVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i9 != 4 && i9 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            ((n2) j1Var).a(null);
            return lVar;
        }
        c6.w(obj);
        x0VarO = j7.v.o((s7.y) this.f7603u, null, 0, new h0(this.z, this.f7605w, this.f7606x, this.f7607y, null), 3);
        this.f7603u = x0VarO;
        this.f7602t = 1;
        objC = ((s.x0) this.f7604v).c(this);
        if (objC == aVar) {
            return aVar;
        }
        boolean zBooleanValue = ((Boolean) objC).booleanValue();
        if (x0VarO.b()) {
            this.f7603u = null;
            this.f7601s = zBooleanValue;
            this.f7602t = 2;
            x0VarO.a(null);
            Object objS = ((s7.g1) x0VarO).S(this);
            if (objS != aVar) {
                objS = lVar;
            }
            if (objS == aVar) {
                return aVar;
            }
            z = zBooleanValue;
            if (z) {
                oVar = new t.o(this.f7605w);
                pVar = new t.p(oVar);
                this.f7603u = pVar;
                this.f7602t = 3;
                if (mVar.a(oVar, this) == aVar) {
                    return aVar;
                }
                pVar2 = pVar;
                this.f7603u = null;
                this.f7602t = 4;
                if (mVar.a(pVar2, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            t.o oVar2 = (t.o) ((n2) j1Var).getValue();
            if (oVar2 != null) {
                t.k pVar3 = zBooleanValue ? new t.p(oVar2) : new t.n(oVar2);
                this.f7603u = null;
                this.f7602t = 5;
                if (mVar.a(pVar3, this) == aVar) {
                    return aVar;
                }
            }
        }
        ((n2) j1Var).a(null);
        return lVar;
    }
}
