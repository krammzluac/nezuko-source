package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class u extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j7.p f8248t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8249u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ Object f8250v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.c f8251w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ i7.e f8252x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ i7.a f8253y;
    public final /* synthetic */ i7.a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(c7.e eVar, i7.a aVar, i7.a aVar2, i7.c cVar, i7.e eVar2) {
        super(eVar);
        this.f8251w = cVar;
        this.f8252x = eVar2;
        this.f8253y = aVar;
        this.z = aVar2;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        u uVar = new u(eVar, this.f8253y, this.z, this.f8251w, this.f8252x);
        uVar.f8250v = obj;
        return uVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        b1.c0 c0Var;
        b1.c0 c0Var2;
        j7.p pVar;
        b1.q qVar;
        i7.a aVar;
        d7.a aVar2 = d7.a.f4017s;
        int i9 = this.f8249u;
        if (i9 != 0) {
            if (i9 == 1) {
                c0Var = (b1.c0) this.f8250v;
                c6.w(obj);
            } else {
                if (i9 == 2) {
                    pVar = this.f8248t;
                    c0Var2 = (b1.c0) this.f8250v;
                    c6.w(obj);
                    qVar = (b1.q) obj;
                    if (qVar != null) {
                        this.f8251w.invoke(new r0.c(qVar.f2216c));
                        Float f9 = new Float(pVar.f5712s);
                        i7.e eVar = this.f8252x;
                        eVar.invoke(qVar, f9);
                        s sVar = new s(eVar, 1);
                        this.f8250v = null;
                        this.f8248t = null;
                        this.f8249u = 3;
                        obj = w.b(c0Var2, qVar.f2214a, sVar, this);
                        if (obj == aVar2) {
                            return aVar2;
                        }
                    }
                    return y6.l.f10897a;
                }
                if (i9 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                aVar = this.f8253y;
            } else {
                aVar = this.z;
            }
            aVar.invoke();
            return y6.l.f10897a;
        }
        c6.w(obj);
        b1.c0 c0Var3 = (b1.c0) this.f8250v;
        this.f8250v = c0Var3;
        this.f8249u = 1;
        Object objB = w2.b(c0Var3, (2 & 1) != 0, (2 & 2) != 0 ? b1.j.f2202t : null, this);
        if (objB == aVar2) {
            return aVar2;
        }
        c0Var = c0Var3;
        obj = objB;
        b1.q qVar2 = (b1.q) obj;
        j7.p pVar2 = new j7.p();
        long j5 = qVar2.f2214a;
        int i10 = qVar2.f2221h;
        t tVar = new t(0, pVar2);
        this.f8250v = c0Var;
        this.f8248t = pVar2;
        this.f8249u = 2;
        obj = w.a(c0Var, j5, i10, tVar, this);
        if (obj == aVar2) {
            return aVar2;
        }
        c0Var2 = c0Var;
        pVar = pVar2;
        qVar = (b1.q) obj;
        if (qVar != null) {
            this.f8251w.invoke(new r0.c(qVar.f2216c));
            Float f10 = new Float(pVar.f5712s);
            i7.e eVar2 = this.f8252x;
            eVar2.invoke(qVar, f10);
            s sVar2 = new s(eVar2, 1);
            this.f8250v = null;
            this.f8248t = null;
            this.f8249u = 3;
            obj = w.b(c0Var2, qVar.f2214a, sVar2, this);
            if (obj == aVar2) {
                return aVar2;
            }
            if (((Boolean) obj).booleanValue()) {
                aVar = this.f8253y;
            } else {
                aVar = this.z;
            }
            aVar.invoke();
        }
        return y6.l.f10897a;
    }
}
