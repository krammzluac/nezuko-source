package g1;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4466a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f4473h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4467b = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f4474i = new HashMap();

    public a(b bVar) {
        this.f4466a = bVar;
    }

    public static final void a(a aVar, e1.a aVar2, int i9, c1 c1Var) {
        aVar.getClass();
        float f9 = i9;
        long jF = s7.z.f(f9, f9);
        while (true) {
            switch (((j0) aVar).f4527j) {
                case 0:
                    v4.d.m(c1Var, "$this$calculatePositionInParent");
                    jF = c1Var.B0(jF);
                    break;
                default:
                    v4.d.m(c1Var, "$this$calculatePositionInParent");
                    r0 r0Var = c1Var.I;
                    v4.d.j(r0Var);
                    long j5 = r0Var.A;
                    int i10 = w1.g.f9610c;
                    jF = r0.c.f(s7.z.f((int) (j5 >> 32), (int) (j5 & 4294967295L)), jF);
                    break;
            }
            c1Var = c1Var.A;
            v4.d.j(c1Var);
            if (v4.d.c(c1Var, aVar.f4466a.B())) {
                int iX = i8.d.X(aVar2 instanceof e1.k ? r0.c.d(jF) : r0.c.c(jF));
                HashMap map = aVar.f4474i;
                if (map.containsKey(aVar2)) {
                    v4.d.m(map, "<this>");
                    Object obj = map.get(aVar2);
                    if (obj == null && !map.containsKey(aVar2)) {
                        throw new NoSuchElementException("Key " + aVar2 + " is missing in the map.");
                    }
                    int iIntValue = ((Number) obj).intValue();
                    e1.k kVar = e1.d.f4093a;
                    v4.d.m(aVar2, "<this>");
                    iX = ((Number) aVar2.f4091a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iX))).intValue();
                }
                map.put(aVar2, Integer.valueOf(iX));
                return;
            }
            if (aVar.b(c1Var).containsKey(aVar2)) {
                float fC = aVar.c(c1Var, aVar2);
                jF = s7.z.f(fC, fC);
            }
        }
    }

    public abstract Map b(c1 c1Var);

    public abstract int c(c1 c1Var, e1.a aVar);

    public final boolean d() {
        return this.f4468c || this.f4470e || this.f4471f || this.f4472g;
    }

    public final boolean e() {
        h();
        return this.f4473h != null;
    }

    public final void f() {
        this.f4467b = true;
        b bVar = this.f4466a;
        b bVarB = bVar.b();
        if (bVarB == null) {
            return;
        }
        if (this.f4468c) {
            bVarB.C();
        } else if (this.f4470e || this.f4469d) {
            bVarB.requestLayout();
        }
        if (this.f4471f) {
            bVar.C();
        }
        if (this.f4472g) {
            bVarB.requestLayout();
        }
        bVarB.c().f();
    }

    public final void g() {
        HashMap map = this.f4474i;
        map.clear();
        p.d0 d0Var = new p.d0(14, this);
        b bVar = this.f4466a;
        bVar.F(d0Var);
        map.putAll(b(bVar.B()));
        this.f4467b = false;
    }

    public final void h() {
        j0 j0VarC;
        j0 j0VarC2;
        boolean zD = d();
        b bVar = this.f4466a;
        if (!zD) {
            b bVarB = bVar.b();
            if (bVarB == null) {
                return;
            }
            bVar = bVarB.c().f4473h;
            if (bVar == null || !bVar.c().d()) {
                b bVar2 = this.f4473h;
                if (bVar2 == null || bVar2.c().d()) {
                    return;
                }
                b bVarB2 = bVar2.b();
                if (bVarB2 != null && (j0VarC2 = bVarB2.c()) != null) {
                    j0VarC2.h();
                }
                b bVarB3 = bVar2.b();
                bVar = (bVarB3 == null || (j0VarC = bVarB3.c()) == null) ? null : j0VarC.f4473h;
            }
        }
        this.f4473h = bVar;
    }
}
