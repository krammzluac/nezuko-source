package q;

import c0.p2;
import c0.u1;
import c0.v2;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f7137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0.m1 f7139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0.m1 f7140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0.m1 f7141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c0.m1 f7142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0.m1 f7143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l0.s f7144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l0.s f7145i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c0.m1 f7146j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f7147k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c0.t0 f7148l;

    public c1(e0 e0Var, String str) {
        v4.d.m(e0Var, "transitionState");
        this.f7137a = e0Var;
        this.f7138b = str;
        Object objB = b();
        v2 v2Var = v2.f2645a;
        this.f7139c = c0.e0.z(objB, v2Var);
        this.f7140d = c0.e0.z(new x0(b(), b()), v2Var);
        this.f7141e = c0.e0.z(0L, v2Var);
        this.f7142f = c0.e0.z(Long.MIN_VALUE, v2Var);
        this.f7143g = c0.e0.z(Boolean.TRUE, v2Var);
        this.f7144h = c0.e0.y();
        this.f7145i = c0.e0.y();
        this.f7146j = c0.e0.z(Boolean.FALSE, v2Var);
        p.e eVar = new p.e(this, 1);
        g4.b bVar = p2.f2583a;
        this.f7148l = new c0.t0(eVar);
    }

    public final void a(Object obj, c0.m mVar, int i9) {
        int i10;
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(-1493585151);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(obj) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.e(this) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && d0Var.x()) {
            d0Var.P();
        } else if (!d()) {
            h(obj, d0Var, (i10 & 112) | (i10 & 14));
            if (!v4.d.c(obj, b()) || ((Number) this.f7142f.getValue()).longValue() != Long.MIN_VALUE || ((Boolean) this.f7143g.getValue()).booleanValue()) {
                d0Var.U(1157296644);
                boolean zE = d0Var.e(this);
                Object objA = d0Var.A();
                if (zE || objA == c0.l.f2533s) {
                    objA = new a1(this, null);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c0.e0.c(this, (i7.e) objA, d0Var);
            }
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new b1(this, obj, i9, 0);
    }

    public final Object b() {
        return this.f7137a.f7162a.getValue();
    }

    public final x0 c() {
        return (x0) this.f7140d.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.f7146j.getValue()).booleanValue();
    }

    public final void e(float f9, long j5) {
        long j9;
        c0.m1 m1Var = this.f7142f;
        if (((Number) m1Var.getValue()).longValue() == Long.MIN_VALUE) {
            m1Var.a(Long.valueOf(j5));
            this.f7137a.f7164c.a(Boolean.TRUE);
        }
        this.f7143g.a(Boolean.FALSE);
        Long lValueOf = Long.valueOf(j5 - ((Number) m1Var.getValue()).longValue());
        c0.m1 m1Var2 = this.f7141e;
        m1Var2.a(lValueOf);
        ListIterator listIterator = this.f7144h.listIterator();
        boolean z = true;
        while (true) {
            l0.a0 a0Var = (l0.a0) listIterator;
            if (!a0Var.hasNext()) {
                ListIterator listIterator2 = this.f7145i.listIterator();
                while (true) {
                    l0.a0 a0Var2 = (l0.a0) listIterator2;
                    if (!a0Var2.hasNext()) {
                        break;
                    }
                    c1 c1Var = (c1) a0Var2.next();
                    if (!v4.d.c(c1Var.f7139c.getValue(), c1Var.b())) {
                        c1Var.e(f9, ((Number) m1Var2.getValue()).longValue());
                    }
                    if (!v4.d.c(c1Var.f7139c.getValue(), c1Var.b())) {
                        z = false;
                    }
                }
                if (z) {
                    f();
                    return;
                }
                return;
            }
            y0 y0Var = (y0) a0Var.next();
            boolean zBooleanValue = ((Boolean) y0Var.f7333w.getValue()).booleanValue();
            c0.m1 m1Var3 = y0Var.f7333w;
            if (!zBooleanValue) {
                long jLongValue = ((Number) m1Var2.getValue()).longValue();
                c0.m1 m1Var4 = y0Var.f7334x;
                if (f9 > 0.0f) {
                    float fLongValue = (jLongValue - ((Number) m1Var4.getValue()).longValue()) / f9;
                    if (!(!Float.isNaN(fLongValue))) {
                        throw new IllegalStateException(("Duration scale adjusted time is NaN. Duration scale: " + f9 + ",playTimeNanos: " + jLongValue + ", offsetTimeNanos: " + ((Number) m1Var4.getValue()).longValue()).toString());
                    }
                    j9 = (long) fLongValue;
                } else {
                    j9 = y0Var.a().f7313h;
                }
                y0Var.z.a(y0Var.a().b(j9));
                y0Var.A = y0Var.a().g(j9);
                u0 u0VarA = y0Var.a();
                u0VarA.getClass();
                if (i.a(u0VarA, j9)) {
                    m1Var3.a(Boolean.TRUE);
                    m1Var4.a(0L);
                }
            }
            if (!((Boolean) m1Var3.getValue()).booleanValue()) {
                z = false;
            }
        }
    }

    public final void f() {
        this.f7142f.a(Long.MIN_VALUE);
        Object value = this.f7139c.getValue();
        e0 e0Var = this.f7137a;
        e0Var.f7162a.a(value);
        this.f7141e.a(0L);
        e0Var.f7164c.a(Boolean.FALSE);
    }

    public final void g(long j5, Object obj, Object obj2) {
        this.f7142f.a(Long.MIN_VALUE);
        e0 e0Var = this.f7137a;
        e0Var.f7164c.a(Boolean.FALSE);
        boolean zD = d();
        c0.m1 m1Var = this.f7139c;
        if (!zD || !v4.d.c(b(), obj) || !v4.d.c(m1Var.getValue(), obj2)) {
            e0Var.f7162a.a(obj);
            m1Var.a(obj2);
            this.f7146j.a(Boolean.TRUE);
            this.f7140d.a(new x0(obj, obj2));
        }
        ListIterator listIterator = this.f7145i.listIterator();
        while (true) {
            l0.a0 a0Var = (l0.a0) listIterator;
            if (!a0Var.hasNext()) {
                break;
            }
            c1 c1Var = (c1) a0Var.next();
            v4.d.k(c1Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (c1Var.d()) {
                c1Var.g(j5, c1Var.b(), c1Var.f7139c.getValue());
            }
        }
        ListIterator listIterator2 = this.f7144h.listIterator();
        while (true) {
            l0.a0 a0Var2 = (l0.a0) listIterator2;
            if (!a0Var2.hasNext()) {
                this.f7147k = j5;
                return;
            }
            y0 y0Var = (y0) a0Var2.next();
            y0Var.z.a(y0Var.a().b(j5));
            y0Var.A = y0Var.a().g(j5);
        }
    }

    public final void h(Object obj, c0.m mVar, int i9) {
        int i10;
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(-583974681);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(obj) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.e(this) ? 32 : 16;
        }
        if ((i10 & 91) != 18 || !d0Var.x()) {
            if (!d()) {
                c0.m1 m1Var = this.f7139c;
                if (!v4.d.c(m1Var.getValue(), obj)) {
                    this.f7140d.a(new x0(m1Var.getValue(), obj));
                    this.f7137a.f7162a.a(m1Var.getValue());
                    m1Var.a(obj);
                    if (((Number) this.f7142f.getValue()).longValue() == Long.MIN_VALUE) {
                        this.f7143g.a(Boolean.TRUE);
                    }
                    ListIterator listIterator = this.f7144h.listIterator();
                    while (true) {
                        l0.a0 a0Var = (l0.a0) listIterator;
                        if (!a0Var.hasNext()) {
                            break;
                        }
                        ((y0) a0Var.next()).f7335y.a(Boolean.TRUE);
                    }
                }
            }
        } else {
            d0Var.P();
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new b1(this, obj, i9, 1);
    }
}
