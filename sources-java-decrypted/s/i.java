package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8106s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8107t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ l f8108u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.e f8109v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, i7.e eVar, c7.e eVar2) {
        super(2, eVar2);
        this.f8108u = lVar;
        this.f8109v = eVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        i iVar = new i(this.f8108u, this.f8109v, eVar);
        iVar.f8107t = obj;
        return iVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((d1) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8106s;
        l lVar = this.f8108u;
        try {
            if (i9 == 0) {
                c6.w(obj);
                d1 d1Var = (d1) this.f8107t;
                lVar.f8156d.a(Boolean.TRUE);
                i7.e eVar = this.f8109v;
                this.f8106s = 1;
                if (eVar.invoke(d1Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            lVar.f8156d.a(Boolean.FALSE);
            return y6.l.f10897a;
        } catch (Throwable th) {
            lVar.f8156d.a(Boolean.FALSE);
            throw th;
        }
    }
}
