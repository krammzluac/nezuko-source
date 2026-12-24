package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class f2 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8070t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f8071u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s7.y f8072v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.f f8073w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ i7.c f8074x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ x0 f8075y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(s7.y yVar, i7.f fVar, i7.c cVar, x0 x0Var, c7.e eVar) {
        super(eVar);
        this.f8072v = yVar;
        this.f8073w = fVar;
        this.f8074x = cVar;
        this.f8075y = x0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        f2 f2Var = new f2(this.f8072v, this.f8073w, this.f8074x, this.f8075y, eVar);
        f2Var.f8071u = obj;
        return f2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f2) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        b1.c0 c0Var;
        b1.q qVar;
        i7.c cVar;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8070t;
        s7.y yVar = this.f8072v;
        x0 x0Var = this.f8075y;
        if (i9 != 0) {
            if (i9 == 1) {
                c0Var = (b1.c0) this.f8071u;
                c6.w(obj);
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            qVar = (b1.q) obj;
            if (qVar == null) {
                j7.v.o(yVar, null, 0, new d2(x0Var, null), 3);
            } else {
                qVar.a();
                j7.v.o(yVar, null, 0, new e2(x0Var, null), 3);
                cVar = this.f8074x;
                if (cVar != null) {
                    cVar.invoke(new r0.c(qVar.f2216c));
                }
            }
            return y6.l.f10897a;
        }
        c6.w(obj);
        c0Var = (b1.c0) this.f8071u;
        j7.v.o(yVar, null, 0, new b2(x0Var, null), 3);
        this.f8071u = c0Var;
        this.f8070t = 1;
        obj = w2.b(c0Var, (2 & 1) != 0, (2 & 2) != 0 ? b1.j.f2202t : null, this);
        if (obj == aVar) {
            return aVar;
        }
        b1.q qVar2 = (b1.q) obj;
        qVar2.a();
        e0 e0Var = w2.f8300a;
        i7.f fVar = this.f8073w;
        if (fVar != e0Var) {
            j7.v.o(yVar, null, 0, new c2(fVar, x0Var, qVar2, null), 3);
        }
        this.f8071u = null;
        this.f8070t = 2;
        obj = w2.d(c0Var, b1.j.f2202t, this);
        if (obj == aVar) {
            return aVar;
        }
        qVar = (b1.q) obj;
        if (qVar == null) {
            j7.v.o(yVar, null, 0, new d2(x0Var, null), 3);
        } else {
            qVar.a();
            j7.v.o(yVar, null, 0, new e2(x0Var, null), 3);
            cVar = this.f8074x;
            if (cVar != null) {
                cVar.invoke(new r0.c(qVar.f2216c));
            }
        }
        return y6.l.f10897a;
    }
}
