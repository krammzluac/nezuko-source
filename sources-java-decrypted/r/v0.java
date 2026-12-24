package r;

import c0.n2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f7739s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7740t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7741u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ t.m f7742v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ v.f f7743w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(c0.j1 j1Var, t.m mVar, v.f fVar, c7.e eVar) {
        super(2, eVar);
        this.f7741u = j1Var;
        this.f7742v = mVar;
        this.f7743w = fVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new v0(this.f7741u, this.f7742v, this.f7743w, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((v0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x007b A[RETURN] */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c0.j1 j1Var;
        t.d dVar;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7740t;
        t.m mVar = this.f7742v;
        c0.j1 j1Var2 = this.f7741u;
        if (i9 != 0) {
            if (i9 == 1) {
                j1Var = (c0.j1) this.f7739s;
                c6.w(obj);
            } else if (i9 == 2) {
                dVar = (t.d) this.f7739s;
                c6.w(obj);
                ((n2) j1Var2).a(dVar);
                this.f7739s = null;
                this.f7740t = 3;
                if (((v.h) this.f7743w).a(null, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i9 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            return y6.l.f10897a;
        }
        c6.w(obj);
        t.d dVar2 = (t.d) ((n2) j1Var2).getValue();
        if (dVar2 != null) {
            t.e eVar = new t.e(dVar2);
            if (mVar != null) {
                this.f7739s = j1Var2;
                this.f7740t = 1;
                if (mVar.a(eVar, this) == aVar) {
                    return aVar;
                }
            }
            j1Var = j1Var2;
        } else {
            dVar = new t.d();
            if (mVar != null) {
                this.f7739s = dVar;
                this.f7740t = 2;
                if (mVar.a(dVar, this) == aVar) {
                    return aVar;
                }
            }
        }
        ((n2) j1Var2).a(dVar);
        this.f7739s = null;
        this.f7740t = 3;
        if (((v.h) this.f7743w).a(null, this) == aVar) {
            return aVar;
        }
        return y6.l.f10897a;
        ((n2) j1Var).a(null);
        dVar = new t.d();
        if (mVar != null) {
            this.f7739s = dVar;
            this.f7740t = 2;
            if (mVar.a(dVar, this) == aVar) {
                return aVar;
            }
        }
        ((n2) j1Var2).a(dVar);
        this.f7739s = null;
        this.f7740t = 3;
        if (((v.h) this.f7743w).a(null, this) == aVar) {
            return aVar;
        }
        return y6.l.f10897a;
    }
}
