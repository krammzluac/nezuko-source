package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements a1.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f8202t;

    public p1(c0.j1 j1Var, boolean z) {
        this.f8201s = j1Var;
        this.f8202t = z;
    }

    @Override // a1.a
    public final Object d(long j5, c7.e eVar) {
        return new w1.l(w1.l.f9620b);
    }

    @Override // a1.a
    public final long e(long j5, int i9) {
        if (i9 == 2) {
            ((x1) this.f8201s.getValue()).f8316g.a(Boolean.TRUE);
        }
        return r0.c.f7783b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // a1.a
    public final Object f(long j5, long j9, c7.e eVar) {
        o1 o1Var;
        long jD;
        p1 p1Var;
        if (eVar instanceof o1) {
            o1Var = (o1) eVar;
            int i9 = o1Var.f8197w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                o1Var.f8197w = i9 - Integer.MIN_VALUE;
            } else {
                o1Var = new o1(this, eVar);
            }
        } else {
            o1Var = new o1(this, eVar);
        }
        Object objB = o1Var.f8195u;
        d7.a aVar = d7.a.f4017s;
        int i10 = o1Var.f8197w;
        if (i10 == 0) {
            c6.w(objB);
            if (this.f8202t) {
                x1 x1Var = (x1) this.f8201s.getValue();
                o1Var.f8193s = this;
                o1Var.f8194t = j9;
                o1Var.f8197w = 1;
                objB = x1Var.b(j9, o1Var);
                if (objB == aVar) {
                    return aVar;
                }
                p1Var = this;
            } else {
                jD = w1.l.f9620b;
                p1Var = this;
            }
            w1.l lVar = new w1.l(jD);
            ((x1) p1Var.f8201s.getValue()).f8316g.a(Boolean.FALSE);
            return lVar;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j9 = o1Var.f8194t;
        p1Var = o1Var.f8193s;
        c6.w(objB);
        jD = w1.l.d(j9, ((w1.l) objB).f9622a);
        w1.l lVar2 = new w1.l(jD);
        ((x1) p1Var.f8201s.getValue()).f8316g.a(Boolean.FALSE);
        return lVar2;
    }

    @Override // a1.a
    public final long g(int i9, long j5, long j9) {
        if (!this.f8202t) {
            int i10 = r0.c.f7786e;
            return r0.c.f7783b;
        }
        x1 x1Var = (x1) this.f8201s.getValue();
        r1 r1Var = x1Var.f8313d;
        return r1Var.e() ? r0.c.f7783b : x1Var.f(x1Var.d(r1Var.b(x1Var.d(x1Var.e(j9)))));
    }
}
