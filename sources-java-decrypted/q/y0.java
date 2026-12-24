package q;

import c0.s2;
import c0.v2;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements s2 {
    public q A;
    public final m0 B;
    public final /* synthetic */ c1 C;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g1 f7329s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c0.m1 f7330t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c0.m1 f7331u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c0.m1 f7332v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c0.m1 f7333w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c0.m1 f7334x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c0.m1 f7335y;
    public final c0.m1 z;

    public y0(c1 c1Var, Object obj, q qVar, g1 g1Var, String str) {
        v4.d.m(g1Var, "typeConverter");
        v4.d.m(str, "label");
        this.C = c1Var;
        this.f7329s = g1Var;
        v2 v2Var = v2.f2645a;
        c0.m1 m1VarZ = c0.e0.z(obj, v2Var);
        this.f7330t = m1VarZ;
        Object objInvoke = null;
        this.f7331u = c0.e0.z(i8.d.Y(0.0f, null, 7), v2Var);
        this.f7332v = c0.e0.z(new u0(b(), g1Var, obj, m1VarZ.getValue(), qVar), v2Var);
        this.f7333w = c0.e0.z(Boolean.TRUE, v2Var);
        this.f7334x = c0.e0.z(0L, v2Var);
        this.f7335y = c0.e0.z(Boolean.FALSE, v2Var);
        this.z = c0.e0.z(obj, v2Var);
        this.A = qVar;
        Float f9 = (Float) o1.f7267a.get(g1Var);
        if (f9 != null) {
            float fFloatValue = f9.floatValue();
            q qVar2 = (q) g1Var.f7187a.invoke(obj);
            int iB = qVar2.b();
            for (int i9 = 0; i9 < iB; i9++) {
                qVar2.e(i9, fFloatValue);
            }
            objInvoke = this.f7329s.f7188b.invoke(qVar2);
        }
        this.B = i8.d.Y(0.0f, objInvoke, 3);
    }

    public static void c(y0 y0Var, Object obj, boolean z, int i9) {
        if ((i9 & 1) != 0) {
            obj = y0Var.z.getValue();
        }
        Object obj2 = obj;
        z zVarB = ((i9 & 2) == 0 && z && !(y0Var.b() instanceof m0)) ? y0Var.B : y0Var.b();
        y0Var.f7332v.a(new u0(zVarB, y0Var.f7329s, obj2, y0Var.f7330t.getValue(), y0Var.A));
        Boolean bool = Boolean.TRUE;
        c1 c1Var = y0Var.C;
        c1Var.f7143g.a(bool);
        if (!c1Var.d()) {
            return;
        }
        ListIterator listIterator = c1Var.f7144h.listIterator();
        long jMax = 0;
        while (true) {
            l0.a0 a0Var = (l0.a0) listIterator;
            if (!a0Var.hasNext()) {
                c1Var.f7143g.a(Boolean.FALSE);
                return;
            }
            y0 y0Var2 = (y0) a0Var.next();
            jMax = Math.max(jMax, y0Var2.a().f7313h);
            long j5 = c1Var.f7147k;
            y0Var2.z.a(y0Var2.a().b(j5));
            y0Var2.A = y0Var2.a().g(j5);
        }
    }

    public final u0 a() {
        return (u0) this.f7332v.getValue();
    }

    public final z b() {
        return (z) this.f7331u.getValue();
    }

    public final void d(Object obj, Object obj2, z zVar) {
        v4.d.m(zVar, "animationSpec");
        this.f7330t.a(obj2);
        this.f7331u.a(zVar);
        if (v4.d.c(a().f7308c, obj) && v4.d.c(a().f7309d, obj2)) {
            return;
        }
        c(this, obj, false, 2);
    }

    public final void e(Object obj, z zVar) {
        v4.d.m(zVar, "animationSpec");
        c0.m1 m1Var = this.f7330t;
        boolean zC = v4.d.c(m1Var.getValue(), obj);
        c0.m1 m1Var2 = this.f7335y;
        if (!zC || ((Boolean) m1Var2.getValue()).booleanValue()) {
            m1Var.a(obj);
            this.f7331u.a(zVar);
            c0.m1 m1Var3 = this.f7333w;
            c(this, null, !((Boolean) m1Var3.getValue()).booleanValue(), 1);
            Boolean bool = Boolean.FALSE;
            m1Var3.a(bool);
            this.f7334x.a(Long.valueOf(((Number) this.C.f7141e.getValue()).longValue()));
            m1Var2.a(bool);
        }
    }

    @Override // c0.s2
    public final Object getValue() {
        return this.z.getValue();
    }
}
