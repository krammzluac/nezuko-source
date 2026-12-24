package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class s2 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8232t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f8233u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s7.y f8234v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.c f8235w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ i7.c f8236x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ j7.s f8237y;
    public final /* synthetic */ x0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(s7.y yVar, i7.c cVar, i7.c cVar2, j7.s sVar, x0 x0Var, c7.e eVar) {
        super(eVar);
        this.f8234v = yVar;
        this.f8235w = cVar;
        this.f8236x = cVar2;
        this.f8237y = sVar;
        this.z = x0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        s2 s2Var = new s2(this.f8234v, this.f8235w, this.f8236x, this.f8237y, this.z, eVar);
        s2Var.f8233u = obj;
        return s2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((s2) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8232t;
        if (i9 == 0) {
            c6.w(obj);
            b1.c0 c0Var = (b1.c0) this.f8233u;
            this.f8232t = 1;
            obj = w2.d(c0Var, b1.j.f2202t, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        b1.q qVar = (b1.q) obj;
        y6.l lVar = y6.l.f10897a;
        s7.y yVar = this.f8234v;
        x0 x0Var = this.z;
        if (qVar != null) {
            qVar.a();
            j7.v.o(yVar, null, 0, new q2(x0Var, null), 3);
            this.f8235w.invoke(new r0.c(qVar.f2216c));
            return lVar;
        }
        j7.v.o(yVar, null, 0, new r2(x0Var, null), 3);
        i7.c cVar = this.f8236x;
        if (cVar == null) {
            return null;
        }
        cVar.invoke(new r0.c(((b1.q) this.f8237y.f5715s).f2216c));
        return lVar;
    }
}
