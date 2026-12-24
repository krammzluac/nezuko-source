package q;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k1 implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f7227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f7228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f7229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f7230d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k1(a0 a0Var) {
        this(new i1(a0Var));
        v4.d.m(a0Var, "anim");
    }

    @Override // q.j1
    public final /* synthetic */ void a() {
    }

    @Override // q.j1
    public final q b(long j5, q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        v4.d.m(qVar3, "initialVelocity");
        if (this.f7228b == null) {
            this.f7228b = i8.d.O(qVar);
        }
        q qVar4 = this.f7228b;
        if (qVar4 == null) {
            v4.d.q0("valueVector");
            throw null;
        }
        int iB = qVar4.b();
        for (int i9 = 0; i9 < iB; i9++) {
            q qVar5 = this.f7228b;
            if (qVar5 == null) {
                v4.d.q0("valueVector");
                throw null;
            }
            qVar5.e(i9, ((i1) this.f7227a).a(i9).a(j5, qVar.a(i9), qVar2.a(i9), qVar3.a(i9)));
        }
        q qVar6 = this.f7228b;
        if (qVar6 != null) {
            return qVar6;
        }
        v4.d.q0("valueVector");
        throw null;
    }

    @Override // q.j1
    public final q c(long j5, q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        v4.d.m(qVar3, "initialVelocity");
        if (this.f7229c == null) {
            this.f7229c = i8.d.O(qVar3);
        }
        q qVar4 = this.f7229c;
        if (qVar4 == null) {
            v4.d.q0("velocityVector");
            throw null;
        }
        int iB = qVar4.b();
        for (int i9 = 0; i9 < iB; i9++) {
            q qVar5 = this.f7229c;
            if (qVar5 == null) {
                v4.d.q0("velocityVector");
                throw null;
            }
            qVar5.e(i9, ((i1) this.f7227a).a(i9).b(j5, qVar.a(i9), qVar2.a(i9), qVar3.a(i9)));
        }
        q qVar6 = this.f7229c;
        if (qVar6 != null) {
            return qVar6;
        }
        v4.d.q0("velocityVector");
        throw null;
    }

    @Override // q.j1
    public final long d(q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        v4.d.m(qVar3, "initialVelocity");
        Iterator it = v4.d.v0(0, qVar.b()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iB = ((o7.d) it).b();
            jMax = Math.max(jMax, ((i1) this.f7227a).a(iB).c(qVar.a(iB), qVar2.a(iB), qVar3.a(iB)));
        }
        return jMax;
    }

    @Override // q.j1
    public final q e(q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        if (this.f7230d == null) {
            this.f7230d = i8.d.O(qVar3);
        }
        q qVar4 = this.f7230d;
        if (qVar4 == null) {
            v4.d.q0("endVelocityVector");
            throw null;
        }
        int iB = qVar4.b();
        for (int i9 = 0; i9 < iB; i9++) {
            q qVar5 = this.f7230d;
            if (qVar5 == null) {
                v4.d.q0("endVelocityVector");
                throw null;
            }
            qVar5.e(i9, ((i1) this.f7227a).a(i9).e(qVar.a(i9), qVar2.a(i9), qVar3.a(i9)));
        }
        q qVar6 = this.f7230d;
        if (qVar6 != null) {
            return qVar6;
        }
        v4.d.q0("endVelocityVector");
        throw null;
    }

    public k1(i1 i1Var) {
        this.f7227a = i1Var;
    }
}
