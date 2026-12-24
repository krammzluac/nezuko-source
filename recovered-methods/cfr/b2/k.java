/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.d
 *  a2.j
 *  b2.d
 *  b2.f
 *  b2.g
 *  b2.m
 *  b2.p
 *  q.i
 */
package b2;

import a2.e;
import a2.j;
import b2.d;
import b2.f;
import b2.g;
import b2.m;
import b2.p;
import java.util.ArrayList;
import q.i;

public final class k
extends p {
    public static final int[] k = new int[2];

    public static void m(int[] nArray, int n, int n2, int n3, int n4, float f, int n5) {
        n = n2 - n;
        n2 = n4 - n3;
        if (n5 != -1) {
            if (n5 != 0) {
                if (n5 == 1) {
                    n2 = (int)((float)n * f + 0.5f);
                    nArray[0] = n;
                    nArray[1] = n2;
                }
            } else {
                nArray[0] = (int)((float)n2 * f + 0.5f);
                nArray[1] = n2;
            }
        } else {
            n4 = (int)((float)n2 * f + 0.5f);
            n3 = (int)((float)n / f + 0.5f);
            if (n4 <= n) {
                nArray[0] = n4;
                nArray[1] = n2;
            } else if (n3 <= n2) {
                nArray[0] = n;
                nArray[1] = n3;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(d object) {
        int n;
        int n2;
        int n3;
        e e2;
        float f2;
        int n4;
        Object object2;
        f f3;
        f f4;
        g g2;
        block27: {
            block28: {
                block43: {
                    block44: {
                        block41: {
                            block42: {
                                int n5;
                                m m2;
                                block37: {
                                    block39: {
                                        block40: {
                                            block38: {
                                                block36: {
                                                    boolean bl;
                                                    block29: {
                                                        block33: {
                                                            block35: {
                                                                block34: {
                                                                    block30: {
                                                                        block31: {
                                                                            block32: {
                                                                                if (i.e((int)this.j) == 3) {
                                                                                    e e3 = this.b;
                                                                                    this.l(e3.H, e3.J, 0);
                                                                                    return;
                                                                                }
                                                                                g2 = this.e;
                                                                                bl = g2.j;
                                                                                f4 = this.h;
                                                                                f3 = this.i;
                                                                                if (bl || this.d != 3) break block27;
                                                                                object2 = this.b;
                                                                                n4 = ((e)object2).q;
                                                                                if (n4 == 2) break block28;
                                                                                if (n4 != 3) break block27;
                                                                                n4 = ((e)object2).r;
                                                                                if (n4 == 0 || n4 == 3) break block29;
                                                                                n4 = ((e)object2).W;
                                                                                if (n4 == -1) break block30;
                                                                                if (n4 == 0) break block31;
                                                                                if (n4 == 1) break block32;
                                                                                n4 = 0;
                                                                                break block33;
                                                                            }
                                                                            f2 = ((e)object2).e.e.g;
                                                                            break block34;
                                                                        }
                                                                        f2 = (float)((e)object2).e.e.g / ((e)object2).V;
                                                                        break block35;
                                                                    }
                                                                    f2 = ((e)object2).e.e.g;
                                                                }
                                                                f2 *= ((e)object2).V;
                                                            }
                                                            n4 = (int)(f2 + 0.5f);
                                                        }
                                                        g2.d(n4);
                                                        break block27;
                                                    }
                                                    m2 = ((e)object2).e;
                                                    e2 = m2.h;
                                                    m2 = m2.i;
                                                    n4 = ((e)object2).H.f != null ? 1 : 0;
                                                    n3 = ((e)object2).I.f != null ? 1 : 0;
                                                    n2 = ((e)object2).J.f != null ? 1 : 0;
                                                    n = ((e)object2).K.f != null ? 1 : 0;
                                                    n5 = ((e)object2).W;
                                                    if (n4 == 0 || n3 == 0 || n2 == 0 || n == 0) break block36;
                                                    f2 = ((e)object2).V;
                                                    bl = ((f)e2).j;
                                                    int[] nArray = k;
                                                    if (bl && m2.j) {
                                                        if (!f4.c) return;
                                                        if (!f3.c) {
                                                            return;
                                                        }
                                                        b2.k.m(nArray, ((f)f4.l.get((int)0)).g + f4.f, ((f)f3.l.get((int)0)).g - f3.f, ((f)e2).g + ((f)e2).f, m2.g - m2.f, f2, n5);
                                                        g2.d(nArray[0]);
                                                        this.b.e.e.d(nArray[1]);
                                                        return;
                                                    }
                                                    bl = f4.j;
                                                    object2 = ((f)e2).l;
                                                    if (bl && f3.j) {
                                                        if (!((f)e2).c) return;
                                                        if (!m2.c) {
                                                            return;
                                                        }
                                                        b2.k.m(nArray, f4.g + f4.f, f3.g - f3.f, ((f)((ArrayList)object2).get((int)0)).g + ((f)e2).f, ((f)m2.l.get((int)0)).g - m2.f, f2, n5);
                                                        g2.d(nArray[0]);
                                                        this.b.e.e.d(nArray[1]);
                                                    }
                                                    if (!f4.c) return;
                                                    if (!f3.c) return;
                                                    if (!((f)e2).c) return;
                                                    if (!m2.c) {
                                                        return;
                                                    }
                                                    b2.k.m(nArray, ((f)f4.l.get((int)0)).g + f4.f, ((f)f3.l.get((int)0)).g - f3.f, ((f)((ArrayList)object2).get((int)0)).g + ((f)e2).f, ((f)m2.l.get((int)0)).g - m2.f, f2, n5);
                                                    g2.d(nArray[0]);
                                                    this.b.e.e.d(nArray[1]);
                                                    break block27;
                                                }
                                                if (n4 == 0 || n2 == 0) break block37;
                                                if (!f4.c) return;
                                                if (!f3.c) {
                                                    return;
                                                }
                                                f2 = ((e)object2).V;
                                                n3 = ((f)f4.l.get((int)0)).g + f4.f;
                                                n4 = ((f)f3.l.get((int)0)).g - f3.f;
                                                if (n5 == -1 || n5 == 0) break block38;
                                                if (n5 != 1) break block27;
                                                n3 = this.g(n4 - n3, 0);
                                                n = (int)((float)n3 / f2 + 0.5f);
                                                n4 = n2 = this.g(n, 1);
                                                if (n == n2) break block39;
                                                f2 = (float)n2 * f2;
                                                n4 = n2;
                                                break block40;
                                            }
                                            n3 = this.g(n4 - n3, 0);
                                            n = (int)((float)n3 * f2 + 0.5f);
                                            n4 = n2 = this.g(n, 1);
                                            if (n == n2) break block39;
                                            f2 = (float)n2 / f2;
                                            n4 = n2;
                                        }
                                        n3 = (int)(f2 + 0.5f);
                                    }
                                    g2.d(n3);
                                    this.b.e.e.d(n4);
                                    break block27;
                                }
                                if (n3 == 0 || n == 0) break block27;
                                if (!((f)e2).c) return;
                                if (!m2.c) {
                                    return;
                                }
                                f2 = ((e)object2).V;
                                n3 = ((f)((f)e2).l.get((int)0)).g + ((f)e2).f;
                                n4 = ((f)m2.l.get((int)0)).g - m2.f;
                                if (n5 == -1) break block41;
                                if (n5 == 0) break block42;
                                if (n5 == 1) break block41;
                                break block27;
                            }
                            n3 = this.g(n4 - n3, 1);
                            n = (int)((float)n3 * f2 + 0.5f);
                            n4 = n2 = this.g(n, 0);
                            if (n == n2) break block43;
                            f2 = (float)n2 / f2;
                            n4 = n2;
                            break block44;
                        }
                        n3 = this.g(n4 - n3, 1);
                        n = (int)((float)n3 / f2 + 0.5f);
                        n4 = n2 = this.g(n, 0);
                        if (n == n2) break block43;
                        f2 = (float)n2 * f2;
                        n4 = n2;
                    }
                    n3 = (int)(f2 + 0.5f);
                }
                g2.d(n4);
                this.b.e.e.d(n3);
                break block27;
            }
            e2 = ((e)object2).S;
            if (e2 != null) {
                e2 = e2.d.e;
                if (((f)e2).j) {
                    f2 = ((e)object2).v;
                    g2.d((int)((float)((f)e2).g * f2 + 0.5f));
                }
            }
        }
        if (!f4.c) return;
        if (!f3.c) {
            return;
        }
        if (f4.j && f3.j && g2.j) {
            return;
        }
        if (!g2.j && this.d == 3) {
            e2 = this.b;
            if (e2.q == 0 && !e2.v()) {
                e2 = (f)f4.l.get(0);
                object2 = (f)f3.l.get(0);
                n3 = ((f)e2).g + f4.f;
                n4 = ((f)object2).g + f3.f;
                f4.d(n3);
                f3.d(n4);
                g2.d(n4 - n3);
                return;
            }
        }
        if (!g2.j && this.d == 3 && this.a == 1 && f4.l.size() > 0 && f3.l.size() > 0) {
            e2 = (f)f4.l.get(0);
            object2 = (f)f3.l.get(0);
            n4 = ((f)e2).g;
            n3 = f4.f;
            n4 = Math.min(((f)object2).g + f3.f - (n4 + n3), g2.m);
            e2 = this.b;
            n2 = e2.u;
            n4 = n3 = Math.max(e2.t, n4);
            if (n2 > 0) {
                n4 = Math.min(n2, n3);
            }
            g2.d(n4);
        }
        if (!g2.j) {
            return;
        }
        object2 = (f)f4.l.get(0);
        e2 = (f)f3.l.get(0);
        n3 = ((f)object2).g;
        n = f4.f;
        n4 = ((f)e2).g;
        n2 = f3.f;
        f2 = this.b.c0;
        if (object2 == e2) {
            f2 = 0.5f;
        } else {
            n3 = n + n3;
            n4 = n2 + n4;
        }
        n2 = g2.g;
        float f5 = n3;
        f4.d((int)((float)(n4 - n3 - n2) * f2 + (f5 + 0.5f)));
        f3.d(f4.g + g2.g);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void d() {
        a2.d d2;
        a2.d d3;
        a2.d[] dArray;
        f f2;
        f f3;
        g g2;
        Object object;
        block37: {
            block38: {
                block28: {
                    block31: {
                        block32: {
                            block35: {
                                block33: {
                                    block36: {
                                        block34: {
                                            int n;
                                            block30: {
                                                block29: {
                                                    object = this.b;
                                                    boolean bl = ((e)object).a;
                                                    g2 = this.e;
                                                    if (bl) {
                                                        g2.d(((e)object).o());
                                                    }
                                                    bl = g2.j;
                                                    f3 = this.i;
                                                    f2 = this.h;
                                                    if (bl) break block29;
                                                    e e2 = this.b;
                                                    this.d = n = e2.o0[0];
                                                    if (n != 3) {
                                                        int n2;
                                                        if (n == 4 && (object = e2.S) != null && ((n2 = ((e)object).o0[0]) == 1 || n2 == 4)) {
                                                            n2 = ((e)object).o();
                                                            int n3 = this.b.H.e();
                                                            n = this.b.J.e();
                                                            p.b((f)f2, (f)((e)object).d.h, (int)this.b.H.e());
                                                            p.b((f)f3, (f)((e)object).d.i, (int)(-this.b.J.e()));
                                                            g2.d(n2 - n3 - n);
                                                            return;
                                                        }
                                                        if (n == 1) {
                                                            g2.d(e2.o());
                                                        }
                                                    }
                                                    break block30;
                                                }
                                                if (this.d == 4) {
                                                    object = this.b;
                                                    e e3 = ((e)object).S;
                                                    if (e3 != null && ((n = e3.o0[0]) == 1 || n == 4)) {
                                                        p.b((f)f2, (f)e3.d.h, (int)((e)object).H.e());
                                                        p.b((f)f3, (f)e3.d.i, (int)(-this.b.J.e()));
                                                        return;
                                                    }
                                                }
                                            }
                                            if (g2.j) {
                                                object = this.b;
                                                if (((e)object).a) {
                                                    a2.d[] dArray2 = ((e)object).P;
                                                    a2.d d4 = dArray2[0];
                                                    a2.d d5 = d4.f;
                                                    if (d5 != null && dArray2[1].f != null) {
                                                        if (((e)object).v()) {
                                                            f2.f = this.b.P[0].e();
                                                            object = this.b.P[1];
                                                            break block28;
                                                        } else {
                                                            object = p.h((a2.d)this.b.P[0]);
                                                            if (object != null) {
                                                                p.b((f)f2, (f)object, (int)this.b.P[0].e());
                                                            }
                                                            if ((object = p.h((a2.d)this.b.P[1])) != null) {
                                                                p.b((f)f3, (f)object, (int)(-this.b.P[1].e()));
                                                            }
                                                            f2.b = true;
                                                            f3.b = true;
                                                            return;
                                                        }
                                                    }
                                                    if (d5 != null) {
                                                        object = p.h((a2.d)d4);
                                                        if (object == null) return;
                                                        p.b((f)f2, (f)object, (int)this.b.P[0].e());
                                                    } else {
                                                        a2.d d6 = dArray2[1];
                                                        if (d6.f != null) {
                                                            object = p.h((a2.d)d6);
                                                            if (object == null) return;
                                                            p.b((f)f3, (f)object, (int)(-this.b.P[1].e()));
                                                            p.b((f)f2, (f)f3, (int)(-g2.g));
                                                            return;
                                                        }
                                                        if (object instanceof j) return;
                                                        if (((e)object).S == null) return;
                                                        if (((e)object).j((int)7).f != null) return;
                                                        object = this.b;
                                                        p.b((f)f2, (f)((e)object).S.d.h, (int)((e)object).p());
                                                    }
                                                    p.b((f)f3, (f)f2, (int)g2.g);
                                                    return;
                                                }
                                            }
                                            if (this.d != 3) break block31;
                                            object = this.b;
                                            n = ((e)object).q;
                                            if (n == 2) break block32;
                                            if (n != 3) break block31;
                                            if (((e)object).r != 3) break block33;
                                            f2.a = this;
                                            f3.a = this;
                                            m m2 = ((e)object).e;
                                            m2.h.a = this;
                                            m2.i.a = this;
                                            g2.a = this;
                                            if (!((e)object).w()) break block34;
                                            g2.l.add(this.b.e.e);
                                            this.b.e.e.k.add(g2);
                                            object = this.b.e;
                                            ((p)object).e.a = this;
                                            g2.l.add(((p)object).h);
                                            g2.l.add(this.b.e.i);
                                            this.b.e.h.k.add(g2);
                                            object = this.b.e.i.k;
                                            break block35;
                                        }
                                        if (!this.b.v()) break block36;
                                        this.b.e.e.l.add(g2);
                                        g2.k.add(this.b.e.e);
                                        break block31;
                                    }
                                    object = this.b.e.e.l;
                                    break block35;
                                }
                                object = ((e)object).e.e;
                                g2.l.add(object);
                                ((f)object).k.add(g2);
                                this.b.e.h.k.add(g2);
                                this.b.e.i.k.add(g2);
                                g2.b = true;
                                g2.k.add(f2);
                                g2.k.add(f3);
                                f2.l.add(g2);
                                object = f3.l;
                            }
                            ((ArrayList)object).add(g2);
                            break block31;
                        }
                        object = ((e)object).S;
                        if (object != null) {
                            object = ((e)object).e.e;
                            g2.l.add(object);
                            ((f)object).k.add(g2);
                            g2.b = true;
                            g2.k.add(f2);
                            g2.k.add(f3);
                        }
                    }
                    object = this.b;
                    dArray = ((e)object).P;
                    d3 = dArray[0];
                    d2 = d3.f;
                    if (d2 == null || dArray[1].f == null) break block37;
                    if (!((e)object).v()) break block38;
                    f2.f = this.b.P[0].e();
                    object = this.b.P[1];
                }
                f3.f = -object.e();
                return;
            }
            f3 = p.h((a2.d)this.b.P[0]);
            object = p.h((a2.d)this.b.P[1]);
            if (f3 != null) {
                f3.b((d)this);
            }
            if (object != null) {
                object.b((d)this);
            }
            this.j = 4;
            return;
        }
        if (d2 != null) {
            object = p.h((a2.d)d3);
            if (object == null) return;
            p.b((f)f2, (f)object, (int)this.b.P[0].e());
        } else {
            a2.d d7 = dArray[1];
            if (d7.f != null) {
                object = p.h((a2.d)d7);
                if (object == null) return;
                p.b((f)f3, (f)object, (int)(-this.b.P[1].e()));
                this.c(f2, f3, -1, g2);
                return;
            }
            if (object instanceof j) return;
            e e4 = ((e)object).S;
            if (e4 == null) return;
            p.b((f)f2, (f)e4.d.h, (int)((e)object).p());
        }
        this.c(f3, f2, 1, g2);
    }

    public final void e() {
        f f2 = this.h;
        if (f2.j) {
            this.b.X = f2.g;
        }
    }

    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    public final boolean k() {
        if (this.d == 3) {
            return this.b.q == 0;
        }
        return true;
    }

    public final void n() {
        this.g = false;
        f f2 = this.h;
        f2.c();
        f2.j = false;
        f2 = this.i;
        f2.c();
        f2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("HorizontalRun ");
        stringBuilder.append(this.b.g0);
        return stringBuilder.toString();
    }
}
