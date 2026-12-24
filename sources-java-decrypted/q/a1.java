package q;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f7112t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c1 f7113u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var, c7.e eVar) {
        super(2, eVar);
        this.f7113u = c1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        a1 a1Var = new a1(this.f7113u, eVar);
        a1Var.f7112t = obj;
        return a1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a1) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        s7.y yVar;
        z0 z0Var;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7111s;
        if (i9 == 0) {
            c6.w(obj);
            yVar = (s7.y) this.f7112t;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            yVar = (s7.y) this.f7112t;
            c6.w(obj);
        }
        do {
            z0Var = new z0(this.f7113u, i8.d.C(yVar.l()));
            this.f7112t = yVar;
            this.f7111s = 1;
        } while (c0.e0.v(getContext()).G(z0Var, this) != aVar);
        return aVar;
    }
}
