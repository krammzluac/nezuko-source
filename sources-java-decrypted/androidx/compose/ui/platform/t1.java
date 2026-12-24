package androidx.compose.ui.platform;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w1.b f1098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Outline f1100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s0.d0 f1102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s0.g f1103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s0.x f1104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s0.x f1107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r0.e f1108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1109l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1110m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f1111n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1112o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public w1.i f1113p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public s0.z f1114q;

    public t1(w1.b bVar) {
        v4.d.m(bVar, "density");
        this.f1098a = bVar;
        this.f1099b = true;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f1100c = outline;
        long j5 = r0.f.f7801b;
        this.f1101d = j5;
        this.f1102e = s0.z.f8414a;
        this.f1110m = r0.c.f7783b;
        this.f1111n = j5;
        this.f1113p = w1.i.f9613s;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    public final void a(s0.p pVar) {
        v4.d.m(pVar, "canvas");
        e();
        s0.x xVar = this.f1104g;
        if (xVar != null) {
            pVar.p(xVar, 1);
            return;
        }
        float f9 = this.f1109l;
        if (f9 <= 0.0f) {
            pVar.n(r0.c.c(this.f1110m), r0.c.d(this.f1110m), r0.c.c(this.f1110m) + r0.f.d(this.f1111n), r0.c.d(this.f1110m) + r0.f.b(this.f1111n), 1);
            return;
        }
        s0.x xVarE = this.f1107j;
        r0.e eVar = this.f1108k;
        if (xVarE != null) {
            long j5 = this.f1110m;
            long j9 = this.f1111n;
            if (eVar == null || !j7.h.q(eVar)) {
                float fC = r0.c.c(this.f1110m);
                float fD = r0.c.d(this.f1110m);
                float fD2 = r0.f.d(this.f1111n) + r0.c.c(this.f1110m);
                float fB = r0.f.b(this.f1111n) + r0.c.d(this.f1110m);
                float f10 = this.f1109l;
                long jC = s7.z.c(f10, f10);
                long jC2 = s7.z.c(r0.a.b(jC), r0.a.c(jC));
                r0.e eVar2 = new r0.e(fC, fD, fD2, fB, jC2, jC2, jC2, jC2);
                if (xVarE == null) {
                    xVarE = androidx.compose.ui.graphics.a.e();
                } else {
                    ((s0.g) xVarE).c();
                }
                ((s0.g) xVarE).a(eVar2);
                this.f1108k = eVar2;
                this.f1107j = xVarE;
            } else {
                if (eVar.f7793a == r0.c.c(j5)) {
                    if (eVar.f7794b == r0.c.d(j5)) {
                        if (eVar.f7795c == r0.f.d(j9) + r0.c.c(j5)) {
                            if (eVar.f7796d != r0.f.b(j9) + r0.c.d(j5) || r0.a.b(eVar.f7797e) != f9) {
                                float fC2 = r0.c.c(this.f1110m);
                                float fD3 = r0.c.d(this.f1110m);
                                float fD4 = r0.f.d(this.f1111n) + r0.c.c(this.f1110m);
                                float fB2 = r0.f.b(this.f1111n) + r0.c.d(this.f1110m);
                                float f11 = this.f1109l;
                                long jC3 = s7.z.c(f11, f11);
                                long jC4 = s7.z.c(r0.a.b(jC3), r0.a.c(jC3));
                                r0.e eVar3 = new r0.e(fC2, fD3, fD4, fB2, jC4, jC4, jC4, jC4);
                                if (xVarE == null) {
                                    xVarE = androidx.compose.ui.graphics.a.e();
                                } else {
                                    ((s0.g) xVarE).c();
                                }
                                ((s0.g) xVarE).a(eVar3);
                                this.f1108k = eVar3;
                                this.f1107j = xVarE;
                            }
                        } else {
                            float fC3 = r0.c.c(this.f1110m);
                            float fD5 = r0.c.d(this.f1110m);
                            float fD6 = r0.f.d(this.f1111n) + r0.c.c(this.f1110m);
                            float fB3 = r0.f.b(this.f1111n) + r0.c.d(this.f1110m);
                            float f12 = this.f1109l;
                            long jC5 = s7.z.c(f12, f12);
                            long jC6 = s7.z.c(r0.a.b(jC5), r0.a.c(jC5));
                            r0.e eVar4 = new r0.e(fC3, fD5, fD6, fB3, jC6, jC6, jC6, jC6);
                            if (xVarE == null) {
                                xVarE = androidx.compose.ui.graphics.a.e();
                            } else {
                                ((s0.g) xVarE).c();
                            }
                            ((s0.g) xVarE).a(eVar4);
                            this.f1108k = eVar4;
                            this.f1107j = xVarE;
                        }
                    } else {
                        float fC4 = r0.c.c(this.f1110m);
                        float fD7 = r0.c.d(this.f1110m);
                        float fD8 = r0.f.d(this.f1111n) + r0.c.c(this.f1110m);
                        float fB4 = r0.f.b(this.f1111n) + r0.c.d(this.f1110m);
                        float f13 = this.f1109l;
                        long jC7 = s7.z.c(f13, f13);
                        long jC8 = s7.z.c(r0.a.b(jC7), r0.a.c(jC7));
                        r0.e eVar5 = new r0.e(fC4, fD7, fD8, fB4, jC8, jC8, jC8, jC8);
                        if (xVarE == null) {
                            xVarE = androidx.compose.ui.graphics.a.e();
                        } else {
                            ((s0.g) xVarE).c();
                        }
                        ((s0.g) xVarE).a(eVar5);
                        this.f1108k = eVar5;
                        this.f1107j = xVarE;
                    }
                } else {
                    float fC5 = r0.c.c(this.f1110m);
                    float fD9 = r0.c.d(this.f1110m);
                    float fD10 = r0.f.d(this.f1111n) + r0.c.c(this.f1110m);
                    float fB5 = r0.f.b(this.f1111n) + r0.c.d(this.f1110m);
                    float f14 = this.f1109l;
                    long jC9 = s7.z.c(f14, f14);
                    long jC10 = s7.z.c(r0.a.b(jC9), r0.a.c(jC9));
                    r0.e eVar6 = new r0.e(fC5, fD9, fD10, fB5, jC10, jC10, jC10, jC10);
                    if (xVarE == null) {
                        xVarE = androidx.compose.ui.graphics.a.e();
                    } else {
                        ((s0.g) xVarE).c();
                    }
                    ((s0.g) xVarE).a(eVar6);
                    this.f1108k = eVar6;
                    this.f1107j = xVarE;
                }
            }
        } else {
            float fC6 = r0.c.c(this.f1110m);
            float fD11 = r0.c.d(this.f1110m);
            float fD12 = r0.f.d(this.f1111n) + r0.c.c(this.f1110m);
            float fB6 = r0.f.b(this.f1111n) + r0.c.d(this.f1110m);
            float f15 = this.f1109l;
            long jC11 = s7.z.c(f15, f15);
            long jC12 = s7.z.c(r0.a.b(jC11), r0.a.c(jC11));
            r0.e eVar7 = new r0.e(fC6, fD11, fD12, fB6, jC12, jC12, jC12, jC12);
            if (xVarE == null) {
                xVarE = androidx.compose.ui.graphics.a.e();
            } else {
                ((s0.g) xVarE).c();
            }
            ((s0.g) xVarE).a(eVar7);
            this.f1108k = eVar7;
            this.f1107j = xVarE;
        }
        pVar.p(xVarE, 1);
    }

    public final Outline b() {
        e();
        if (this.f1112o && this.f1099b) {
            return this.f1100c;
        }
        return null;
    }

    public final boolean c(long j5) {
        s0.z zVar;
        float f9;
        boolean zR;
        long j9;
        float f10;
        if (!this.f1112o || (zVar = this.f1114q) == null) {
            return true;
        }
        float fC = r0.c.c(j5);
        float fD = r0.c.d(j5);
        boolean z = false;
        if (zVar instanceof s0.v) {
            r0.d dVar = ((s0.v) zVar).f8410h;
            return dVar.f7789a <= fC && fC < dVar.f7791c && dVar.f7790b <= fD && fD < dVar.f7792d;
        }
        if (!(zVar instanceof s0.w)) {
            throw new androidx.fragment.app.q();
        }
        r0.e eVar = ((s0.w) zVar).f8411h;
        if (fC >= eVar.f7793a) {
            float f11 = eVar.f7795c;
            if (fC < f11) {
                float f12 = eVar.f7794b;
                if (fD >= f12) {
                    float f13 = eVar.f7796d;
                    if (fD < f13) {
                        long j10 = eVar.f7797e;
                        float fB = r0.a.b(j10);
                        long j11 = eVar.f7798f;
                        if (r0.a.b(j11) + fB <= eVar.b()) {
                            long j12 = eVar.f7800h;
                            float fB2 = r0.a.b(j12);
                            f9 = fC;
                            long j13 = eVar.f7799g;
                            if (r0.a.b(j13) + fB2 <= eVar.b()) {
                                if (r0.a.c(j12) + r0.a.c(j10) <= eVar.a()) {
                                    if (r0.a.c(j13) + r0.a.c(j11) <= eVar.a()) {
                                        float fB3 = r0.a.b(j10);
                                        float f14 = eVar.f7793a;
                                        float f15 = fB3 + f14;
                                        float fC2 = r0.a.c(j10) + f12;
                                        float fB4 = f11 - r0.a.b(j11);
                                        float fC3 = f12 + r0.a.c(j11);
                                        float fB5 = f11 - r0.a.b(j13);
                                        float fC4 = f13 - r0.a.c(j13);
                                        float fC5 = f13 - r0.a.c(j12);
                                        float fB6 = f14 + r0.a.b(j12);
                                        if (f9 < f15 && fD < fC2) {
                                            j9 = eVar.f7797e;
                                            fB5 = f15;
                                            f10 = fC2;
                                        } else if (f9 < fB6 && fD > fC5) {
                                            fB5 = fB6;
                                            f10 = fC5;
                                            j9 = eVar.f7800h;
                                        } else if (f9 <= fB4 || fD >= fC3) {
                                            if (f9 <= fB5 || fD <= fC4) {
                                                zR = true;
                                            } else {
                                                j9 = eVar.f7799g;
                                                f10 = fC4;
                                            }
                                            z = zR;
                                        } else {
                                            fB5 = fB4;
                                            f10 = fC3;
                                            j9 = eVar.f7798f;
                                        }
                                        zR = j1.r(f9, fD, fB5, f10, j9);
                                        z = zR;
                                    }
                                }
                            }
                        } else {
                            f9 = fC;
                        }
                        s0.g gVarE = androidx.compose.ui.graphics.a.e();
                        gVarE.a(eVar);
                        float f16 = f9 - 0.005f;
                        float f17 = fD - 0.005f;
                        float f18 = f9 + 0.005f;
                        float f19 = fD + 0.005f;
                        s0.g gVarE2 = androidx.compose.ui.graphics.a.e();
                        if (!(!Float.isNaN(f16))) {
                            throw new IllegalStateException("Rect.left is NaN".toString());
                        }
                        if (!(!Float.isNaN(f17))) {
                            throw new IllegalStateException("Rect.top is NaN".toString());
                        }
                        if (!(!Float.isNaN(f18))) {
                            throw new IllegalStateException("Rect.right is NaN".toString());
                        }
                        if (!(!Float.isNaN(f19))) {
                            throw new IllegalStateException("Rect.bottom is NaN".toString());
                        }
                        RectF rectF = gVarE2.f8380b;
                        rectF.set(f16, f17, f18, f19);
                        gVarE2.f8379a.addRect(rectF, Path.Direction.CCW);
                        s0.g gVarE3 = androidx.compose.ui.graphics.a.e();
                        gVarE3.b(gVarE, gVarE2, 1);
                        boolean zIsEmpty = gVarE3.f8379a.isEmpty();
                        gVarE3.c();
                        gVarE2.c();
                        z = !zIsEmpty;
                    }
                }
            }
        }
        return z;
    }

    public final boolean d(s0.d0 d0Var, float f9, boolean z, float f10, w1.i iVar, w1.b bVar) {
        v4.d.m(d0Var, "shape");
        v4.d.m(iVar, "layoutDirection");
        v4.d.m(bVar, "density");
        this.f1100c.setAlpha(f9);
        boolean z8 = !v4.d.c(this.f1102e, d0Var);
        if (z8) {
            this.f1102e = d0Var;
            this.f1105h = true;
        }
        boolean z9 = z || f10 > 0.0f;
        if (this.f1112o != z9) {
            this.f1112o = z9;
            this.f1105h = true;
        }
        if (this.f1113p != iVar) {
            this.f1113p = iVar;
            this.f1105h = true;
        }
        if (!v4.d.c(this.f1098a, bVar)) {
            this.f1098a = bVar;
            this.f1105h = true;
        }
        return z8;
    }

    public final void e() {
        if (this.f1105h) {
            this.f1110m = r0.c.f7783b;
            long j5 = this.f1101d;
            this.f1111n = j5;
            this.f1109l = 0.0f;
            this.f1104g = null;
            this.f1105h = false;
            this.f1106i = false;
            boolean z = this.f1112o;
            Outline outline = this.f1100c;
            if (!z || r0.f.d(j5) <= 0.0f || r0.f.b(this.f1101d) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            boolean zCanClip = true;
            this.f1099b = true;
            s0.z zVarA = this.f1102e.a(this.f1101d, this.f1113p, this.f1098a);
            this.f1114q = zVarA;
            if (zVarA instanceof s0.v) {
                r0.d dVar = ((s0.v) zVarA).f8410h;
                float f9 = dVar.f7789a;
                float f10 = dVar.f7790b;
                this.f1110m = s7.z.f(f9, f10);
                this.f1111n = s7.z.i(dVar.c(), dVar.b());
                outline.setRect(i8.d.X(dVar.f7789a), i8.d.X(f10), i8.d.X(dVar.f7791c), i8.d.X(dVar.f7792d));
                return;
            }
            if (zVarA instanceof s0.w) {
                r0.e eVar = ((s0.w) zVarA).f8411h;
                float fB = r0.a.b(eVar.f7797e);
                float f11 = eVar.f7793a;
                float f12 = eVar.f7794b;
                this.f1110m = s7.z.f(f11, f12);
                this.f1111n = s7.z.i(eVar.b(), eVar.a());
                if (j7.h.q(eVar)) {
                    this.f1100c.setRoundRect(i8.d.X(f11), i8.d.X(f12), i8.d.X(eVar.f7795c), i8.d.X(eVar.f7796d), fB);
                    this.f1109l = fB;
                    return;
                }
                s0.g gVarE = this.f1103f;
                if (gVarE == null) {
                    gVarE = androidx.compose.ui.graphics.a.e();
                    this.f1103f = gVarE;
                }
                gVarE.c();
                gVarE.a(eVar);
                int i9 = Build.VERSION.SDK_INT;
                Path path = gVarE.f8379a;
                if (i9 > 28 || path.isConvex()) {
                    outline.setConvexPath(path);
                    zCanClip = true ^ outline.canClip();
                } else {
                    this.f1099b = false;
                    outline.setEmpty();
                }
                this.f1106i = zCanClip;
                this.f1104g = gVarE;
            }
        }
    }
}
