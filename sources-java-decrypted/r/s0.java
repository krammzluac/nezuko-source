package r;

import c0.n2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c0.j1 f7710s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7711t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7712u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ t.m f7713v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t.m mVar, c0.j1 j1Var, c7.e eVar) {
        super(2, eVar);
        this.f7712u = j1Var;
        this.f7713v = mVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new s0(this.f7713v, this.f7712u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((s0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c0.j1 j1Var;
        c0.j1 j1Var2;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7711t;
        if (i9 == 0) {
            c6.w(obj);
            j1Var = this.f7712u;
            t.d dVar = (t.d) ((n2) j1Var).getValue();
            if (dVar != null) {
                t.e eVar = new t.e(dVar);
                t.m mVar = this.f7713v;
                if (mVar != null) {
                    this.f7710s = j1Var;
                    this.f7711t = 1;
                    if (mVar.a(eVar, this) == aVar) {
                        return aVar;
                    }
                    j1Var2 = j1Var;
                }
                ((n2) j1Var).a(null);
            }
            return y6.l.f10897a;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j1Var2 = this.f7710s;
        c6.w(obj);
        j1Var = j1Var2;
        ((n2) j1Var).a(null);
        return y6.l.f10897a;
    }
}
