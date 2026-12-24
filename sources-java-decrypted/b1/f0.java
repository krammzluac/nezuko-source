package b1;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2181s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f2182t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ d0 f2183u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.e f2184v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(d0 d0Var, i7.e eVar, c7.e eVar2) {
        super(2, eVar2);
        this.f2183u = d0Var;
        this.f2184v = eVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        f0 f0Var = new f0(this.f2183u, this.f2184v, eVar);
        f0Var.f2182t = obj;
        return f0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f2181s;
        if (i9 == 0) {
            c6.w(obj);
            s7.y yVar = (s7.y) this.f2182t;
            d0 d0Var = this.f2183u;
            d0Var.getClass();
            v4.d.m(yVar, "<set-?>");
            d0Var.A = yVar;
            this.f2181s = 1;
            if (this.f2184v.invoke(d0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return y6.l.f10897a;
    }
}
