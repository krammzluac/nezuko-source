package p;

import c0.s2;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6894s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e0 f6895t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f6896u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(e0 e0Var, long j5, int i9) {
        super(1);
        this.f6894s = i9;
        this.f6895t = e0Var;
        this.f6896u = j5;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    @Override // i7.c
    public final Object invoke(Object obj) {
        int iOrdinal;
        long jC;
        int i9 = this.f6894s;
        e0 e0Var = this.f6895t;
        switch (i9) {
            case 0:
                t tVar = (t) obj;
                v4.d.m(tVar, "it");
                e0Var.getClass();
                m mVar = (m) e0Var.f6905u.getValue();
                long j5 = this.f6896u;
                long j9 = mVar != null ? ((w1.h) mVar.f6946b.invoke(new w1.h(j5))).f9612a : j5;
                m mVar2 = (m) e0Var.f6906v.getValue();
                long j10 = mVar2 != null ? ((w1.h) mVar2.f6946b.invoke(new w1.h(j5))).f9612a : j5;
                int iOrdinal2 = tVar.ordinal();
                if (iOrdinal2 == 0) {
                    j5 = j9;
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new androidx.fragment.app.q();
                    }
                    j5 = j10;
                }
                return new w1.h(j5);
            default:
                t tVar2 = (t) obj;
                v4.d.m(tVar2, "it");
                long j11 = this.f6896u;
                e0Var.getClass();
                if (e0Var.f6908x == null) {
                    jC = w1.g.f9609b;
                } else {
                    s2 s2Var = e0Var.f6907w;
                    if (s2Var.getValue() == null || v4.d.c(e0Var.f6908x, s2Var.getValue()) || (iOrdinal = tVar2.ordinal()) == 0 || iOrdinal == 1) {
                        jC = w1.g.f9609b;
                    } else {
                        if (iOrdinal != 2) {
                            throw new androidx.fragment.app.q();
                        }
                        m mVar3 = (m) e0Var.f6906v.getValue();
                        if (mVar3 != null) {
                            long j12 = ((w1.h) mVar3.f6946b.invoke(new w1.h(j11))).f9612a;
                            Object value = s2Var.getValue();
                            v4.d.j(value);
                            w1.i iVar = w1.i.f9613s;
                            long jA = ((n0.g) ((n0.d) value)).a(j11, j12, iVar);
                            n0.d dVar = e0Var.f6908x;
                            v4.d.j(dVar);
                            long jA2 = ((n0.g) dVar).a(j11, j12, iVar);
                            int i10 = w1.g.f9610c;
                            jC = a6.b.c(((int) (jA >> 32)) - ((int) (jA2 >> 32)), ((int) (jA & 4294967295L)) - ((int) (jA2 & 4294967295L)));
                        } else {
                            jC = w1.g.f9609b;
                        }
                    }
                }
                return new w1.g(jC);
        }
    }
}
