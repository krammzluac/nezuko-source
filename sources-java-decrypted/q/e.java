package q;

import c0.s2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7157s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7158t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c f7159u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s2 f7160v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ s2 f7161w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Object obj, c cVar, s2 s2Var, s2 s2Var2, c7.e eVar) {
        super(2, eVar);
        this.f7158t = obj;
        this.f7159u = cVar;
        this.f7160v = s2Var;
        this.f7161w = s2Var2;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new e(this.f7158t, this.f7159u, this.f7160v, this.f7161w, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7157s;
        c cVar = this.f7159u;
        if (i9 == 0) {
            c6.w(obj);
            Object value = cVar.f7129e.getValue();
            Object obj2 = this.f7158t;
            if (!v4.d.c(obj2, value)) {
                m0 m0Var = g.f7179a;
                l lVar = (l) this.f7160v.getValue();
                this.f7157s = 1;
                if (c.b(cVar, obj2, lVar, this) == aVar) {
                    return aVar;
                }
            }
            return y6.l.f10897a;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6.w(obj);
        m0 m0Var2 = g.f7179a;
        i7.c cVar2 = (i7.c) this.f7161w.getValue();
        if (cVar2 != null) {
            cVar2.invoke(cVar.c());
        }
        return y6.l.f10897a;
    }
}
