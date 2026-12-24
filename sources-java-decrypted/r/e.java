package r;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import java.util.List;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z1 f7536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r0.c f7537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EdgeEffect f7538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EdgeEffect f7539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f7540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f7541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f7542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EdgeEffect f7543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EdgeEffect f7544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final EdgeEffect f7545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final EdgeEffect f7546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c0.m1 f7547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f7548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f7550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b1.p f7551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final n0.o f7552q;

    public e(Context context, z1 z1Var) {
        v4.d.m(context, "context");
        this.f7536a = z1Var;
        EdgeEffect edgeEffectJ = a6.b.j(context);
        this.f7538c = edgeEffectJ;
        EdgeEffect edgeEffectJ2 = a6.b.j(context);
        this.f7539d = edgeEffectJ2;
        EdgeEffect edgeEffectJ3 = a6.b.j(context);
        this.f7540e = edgeEffectJ3;
        EdgeEffect edgeEffectJ4 = a6.b.j(context);
        this.f7541f = edgeEffectJ4;
        List listU = v4.d.U(edgeEffectJ3, edgeEffectJ, edgeEffectJ4, edgeEffectJ2);
        this.f7542g = listU;
        this.f7543h = a6.b.j(context);
        this.f7544i = a6.b.j(context);
        this.f7545j = a6.b.j(context);
        this.f7546k = a6.b.j(context);
        int size = listU.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((EdgeEffect) listU.get(i9)).setColor(androidx.compose.ui.graphics.a.l(this.f7536a.f7775a));
        }
        y6.l lVar = y6.l.f10897a;
        this.f7547l = c0.e0.z(lVar, c0.k1.f2529a);
        this.f7548m = true;
        this.f7550o = r0.f.f7801b;
        d dVar = new d(this);
        n0.o oVar = h.f7585a;
        v4.d.m(oVar, "other");
        n0.o oVarA = b1.h0.a(oVar, lVar, new c(this, null));
        v4.d.m(oVarA, "<this>");
        this.f7552q = oVarA.c(new e1.d0(dVar)).c(new p0(this));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0182 A[PHI: r4 r5
      0x0182: PHI (r4v28 int) = (r4v27 int), (r4v27 int), (r4v41 int), (r4v41 int) binds: [B:105:0x019e, B:108:0x01a5, B:97:0x0179, B:100:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0182: PHI (r5v4 android.widget.EdgeEffect) = 
      (r5v3 android.widget.EdgeEffect)
      (r5v3 android.widget.EdgeEffect)
      (r5v8 android.widget.EdgeEffect)
      (r5v8 android.widget.EdgeEffect)
     binds: [B:105:0x019e, B:108:0x01a5, B:97:0x0179, B:100:0x0180] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:102:0x0186  */
    /* JADX WARN: Code duplicated, block: B:104:0x018e  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c8 A[PHI: r4 r5
      0x01c8: PHI (r4v36 int) = (r4v35 int), (r4v35 int), (r4v39 int), (r4v39 int) binds: [B:121:0x01e4, B:124:0x01eb, B:113:0x01bf, B:116:0x01c6] A[DONT_GENERATE, DONT_INLINE]
      0x01c8: PHI (r5v6 android.widget.EdgeEffect) = 
      (r5v5 android.widget.EdgeEffect)
      (r5v5 android.widget.EdgeEffect)
      (r5v7 android.widget.EdgeEffect)
      (r5v7 android.widget.EdgeEffect)
     binds: [B:121:0x01e4, B:124:0x01eb, B:113:0x01bf, B:116:0x01c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[PHI: r4 r14
      0x008c: PHI (r4v14 android.widget.EdgeEffect) = 
      (r4v8 android.widget.EdgeEffect)
      (r4v8 android.widget.EdgeEffect)
      (r4v15 android.widget.EdgeEffect)
      (r4v15 android.widget.EdgeEffect)
     binds: [B:48:0x00c1, B:51:0x00c8, B:32:0x008a, B:35:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r14v13 int) = (r14v6 int), (r14v6 int), (r14v18 int), (r14v18 int) binds: [B:48:0x00c1, B:51:0x00c8, B:32:0x008a, B:35:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2 A[PHI: r7 r10
      0x00f2: PHI (r7v12 int) = (r7v8 int), (r7v8 int), (r7v14 int), (r7v14 int) binds: [B:80:0x0127, B:83:0x012e, B:64:0x00f0, B:67:0x00fa] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r10v8 android.widget.EdgeEffect) = 
      (r10v7 android.widget.EdgeEffect)
      (r10v7 android.widget.EdgeEffect)
      (r10v9 android.widget.EdgeEffect)
      (r10v9 android.widget.EdgeEffect)
     binds: [B:80:0x0127, B:83:0x012e, B:64:0x00f0, B:67:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:72:0x010a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0113  */
    /* JADX WARN: Code duplicated, block: B:75:0x0118  */
    /* JADX WARN: Code duplicated, block: B:79:0x011e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:96:0x016a  */
    @Override // r.b2
    public final Object a(long j5, s.w1 w1Var, c7.e eVar) {
        a aVar;
        float fB;
        EdgeEffect edgeEffect;
        int i9;
        float fB2;
        int iX;
        float fC;
        EdgeEffect edgeEffect2;
        int i10;
        float fB3;
        int iX2;
        long jD;
        e eVar2;
        long jD2;
        int iX3;
        EdgeEffect edgeEffect3;
        int iX4;
        EdgeEffect edgeEffect4;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i11 = aVar.f7488w;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f7488w = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object objInvoke = aVar.f7486u;
        Object obj = d7.a.f4017s;
        int i12 = aVar.f7488w;
        y6.l lVar = y6.l.f10897a;
        if (i12 != 0) {
            if (i12 == 1) {
                c6.w(objInvoke);
            }
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jD = aVar.f7485t;
            eVar2 = aVar.f7484s;
            c6.w(objInvoke);
            jD2 = w1.l.d(jD, ((w1.l) objInvoke).f9622a);
            eVar2.f7549n = false;
            if (w1.l.b(jD2) > 0.0f) {
                iX3 = i8.d.X(w1.l.b(jD2));
                edgeEffect3 = eVar2.f7540e;
                v4.d.m(edgeEffect3, "<this>");
                if (Build.VERSION.SDK_INT < 31 || edgeEffect3.isFinished()) {
                    edgeEffect3.onAbsorb(iX3);
                }
            } else if (w1.l.b(jD2) < 0.0f) {
                iX3 = -i8.d.X(w1.l.b(jD2));
                edgeEffect3 = eVar2.f7541f;
                v4.d.m(edgeEffect3, "<this>");
                if (Build.VERSION.SDK_INT < 31 || edgeEffect3.isFinished()) {
                    edgeEffect3.onAbsorb(iX3);
                }
            }
            if (w1.l.c(jD2) > 0.0f) {
                iX4 = i8.d.X(w1.l.c(jD2));
                edgeEffect4 = eVar2.f7538c;
                v4.d.m(edgeEffect4, "<this>");
                if (Build.VERSION.SDK_INT < 31 || edgeEffect4.isFinished()) {
                    edgeEffect4.onAbsorb(iX4);
                }
            } else if (w1.l.c(jD2) < 0.0f) {
                iX4 = -i8.d.X(w1.l.c(jD2));
                edgeEffect4 = eVar2.f7539d;
                v4.d.m(edgeEffect4, "<this>");
                if (Build.VERSION.SDK_INT < 31 || edgeEffect4.isFinished()) {
                    edgeEffect4.onAbsorb(iX4);
                }
            }
            if (jD2 != w1.l.f9620b) {
                eVar2.i();
            }
            eVar2.e();
            return lVar;
        }
        c6.w(objInvoke);
        if (r0.f.e(this.f7550o)) {
            Object lVar2 = new w1.l(j5);
            aVar.f7488w = 1;
            return w1Var.invoke(lVar2, aVar) == obj ? obj : lVar;
        }
        float fB4 = w1.l.b(j5);
        i iVar = i.f7600a;
        if (fB4 > 0.0f) {
            edgeEffect = this.f7540e;
            v4.d.m(edgeEffect, "<this>");
            int i13 = Build.VERSION.SDK_INT;
            if ((i13 >= 31 ? iVar.b(edgeEffect) : 0.0f) == 0.0f) {
                if (w1.l.b(j5) < 0.0f) {
                    edgeEffect = this.f7541f;
                    v4.d.m(edgeEffect, "<this>");
                    i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 31) {
                        fB2 = iVar.b(edgeEffect);
                    } else {
                        fB2 = 0.0f;
                    }
                    if (fB2 == 0.0f) {
                        iX = -i8.d.X(w1.l.b(j5));
                        if (i9 < 31 || edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb(iX);
                        }
                        fB = w1.l.b(j5);
                    }
                }
                fB = 0.0f;
            } else {
                iX = i8.d.X(w1.l.b(j5));
                if (i13 >= 31 || edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb(iX);
                }
                fB = w1.l.b(j5);
            }
        } else {
            if (w1.l.b(j5) < 0.0f) {
                edgeEffect = this.f7541f;
                v4.d.m(edgeEffect, "<this>");
                i9 = Build.VERSION.SDK_INT;
                if (i9 >= 31) {
                    fB2 = iVar.b(edgeEffect);
                } else {
                    fB2 = 0.0f;
                }
                if (fB2 == 0.0f) {
                    iX = -i8.d.X(w1.l.b(j5));
                    if (i9 < 31) {
                        edgeEffect.onAbsorb(iX);
                    } else {
                        edgeEffect.onAbsorb(iX);
                    }
                    fB = w1.l.b(j5);
                }
            }
            fB = 0.0f;
        }
        if (w1.l.c(j5) > 0.0f) {
            edgeEffect2 = this.f7538c;
            v4.d.m(edgeEffect2, "<this>");
            int i14 = Build.VERSION.SDK_INT;
            if ((i14 >= 31 ? iVar.b(edgeEffect2) : 0.0f) == 0.0f) {
                if (w1.l.c(j5) < 0.0f) {
                    edgeEffect2 = this.f7539d;
                    v4.d.m(edgeEffect2, "<this>");
                    i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 31) {
                        fB3 = iVar.b(edgeEffect2);
                    } else {
                        fB3 = 0.0f;
                    }
                    if (fB3 == 0.0f) {
                        iX2 = -i8.d.X(w1.l.c(j5));
                        if (i10 < 31 || edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb(iX2);
                        }
                        fC = w1.l.c(j5);
                    }
                }
                fC = 0.0f;
            } else {
                iX2 = i8.d.X(w1.l.c(j5));
                if (i14 >= 31 || edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb(iX2);
                }
                fC = w1.l.c(j5);
            }
        } else {
            if (w1.l.c(j5) < 0.0f) {
                edgeEffect2 = this.f7539d;
                v4.d.m(edgeEffect2, "<this>");
                i10 = Build.VERSION.SDK_INT;
                if (i10 >= 31) {
                    fB3 = iVar.b(edgeEffect2);
                } else {
                    fB3 = 0.0f;
                }
                if (fB3 == 0.0f) {
                    iX2 = -i8.d.X(w1.l.c(j5));
                    if (i10 < 31) {
                        edgeEffect2.onAbsorb(iX2);
                    } else {
                        edgeEffect2.onAbsorb(iX2);
                    }
                    fC = w1.l.c(j5);
                }
            }
            fC = 0.0f;
        }
        long jD3 = a6.b.d(fB, fC);
        if (jD3 != w1.l.f9620b) {
            i();
        }
        jD = w1.l.d(j5, jD3);
        Object lVar3 = new w1.l(jD);
        aVar.f7484s = this;
        aVar.f7485t = jD;
        aVar.f7488w = 2;
        objInvoke = w1Var.invoke(lVar3, aVar);
        if (objInvoke == obj) {
            return obj;
        }
        eVar2 = this;
        jD2 = w1.l.d(jD, ((w1.l) objInvoke).f9622a);
        eVar2.f7549n = false;
        if (w1.l.b(jD2) > 0.0f) {
            iX3 = i8.d.X(w1.l.b(jD2));
            edgeEffect3 = eVar2.f7540e;
            v4.d.m(edgeEffect3, "<this>");
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffect3.onAbsorb(iX3);
            } else {
                edgeEffect3.onAbsorb(iX3);
            }
        } else if (w1.l.b(jD2) < 0.0f) {
            iX3 = -i8.d.X(w1.l.b(jD2));
            edgeEffect3 = eVar2.f7541f;
            v4.d.m(edgeEffect3, "<this>");
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffect3.onAbsorb(iX3);
            } else {
                edgeEffect3.onAbsorb(iX3);
            }
        }
        if (w1.l.c(jD2) > 0.0f) {
            iX4 = i8.d.X(w1.l.c(jD2));
            edgeEffect4 = eVar2.f7538c;
            v4.d.m(edgeEffect4, "<this>");
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffect4.onAbsorb(iX4);
            } else {
                edgeEffect4.onAbsorb(iX4);
            }
        } else if (w1.l.c(jD2) < 0.0f) {
            iX4 = -i8.d.X(w1.l.c(jD2));
            edgeEffect4 = eVar2.f7539d;
            v4.d.m(edgeEffect4, "<this>");
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffect4.onAbsorb(iX4);
            } else {
                edgeEffect4.onAbsorb(iX4);
            }
        }
        if (jD2 != w1.l.f9620b) {
            eVar2.i();
        }
        eVar2.e();
        return lVar;
    }

    @Override // r.b2
    public final n0.o b() {
        return this.f7552q;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x025a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x0157  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0164  */
    /* JADX WARN: Code duplicated, block: B:80:0x0168  */
    /* JADX WARN: Code duplicated, block: B:82:0x016b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x016f  */
    @Override // r.b2
    public final long c(long j5, int i9, k2 k2Var) {
        long jF;
        float fM;
        float fK;
        boolean z;
        boolean zIsFinished;
        boolean z8;
        boolean z9;
        if (r0.f.e(this.f7550o)) {
            return ((r0.c) k2Var.invoke(new r0.c(j5))).f7787a;
        }
        boolean z10 = this.f7549n;
        EdgeEffect edgeEffect = this.f7539d;
        EdgeEffect edgeEffect2 = this.f7538c;
        EdgeEffect edgeEffect3 = this.f7541f;
        EdgeEffect edgeEffect4 = this.f7540e;
        if (!z10) {
            long j9 = this.f7550o;
            long jF2 = s7.z.f(r0.f.d(j9) / 2.0f, r0.f.b(j9) / 2.0f);
            if (a6.b.v(edgeEffect4) != 0.0f) {
                k(r0.c.f7783b, jF2);
            }
            if (a6.b.v(edgeEffect3) != 0.0f) {
                l(r0.c.f7783b, jF2);
            }
            if (a6.b.v(edgeEffect2) != 0.0f) {
                m(r0.c.f7783b, jF2);
            }
            if (a6.b.v(edgeEffect) != 0.0f) {
                j(r0.c.f7783b, jF2);
            }
            this.f7549n = true;
        }
        r0.c cVar = this.f7537b;
        if (cVar != null) {
            jF = cVar.f7787a;
        } else {
            long j10 = this.f7550o;
            jF = s7.z.f(r0.f.d(j10) / 2.0f, r0.f.b(j10) / 2.0f);
        }
        if (r0.c.d(j5) == 0.0f) {
            fM = 0.0f;
        } else if (a6.b.v(edgeEffect2) != 0.0f) {
            fM = m(j5, jF);
            if (a6.b.v(edgeEffect2) == 0.0f) {
                edgeEffect2.onRelease();
            }
        } else if (a6.b.v(edgeEffect) == 0.0f) {
            fM = 0.0f;
        } else {
            fM = j(j5, jF);
            if (a6.b.v(edgeEffect) == 0.0f) {
                edgeEffect.onRelease();
            }
        }
        if (r0.c.c(j5) == 0.0f) {
            fK = 0.0f;
        } else if (a6.b.v(edgeEffect4) != 0.0f) {
            fK = k(j5, jF);
            if (a6.b.v(edgeEffect4) == 0.0f) {
                edgeEffect4.onRelease();
            }
        } else if (a6.b.v(edgeEffect3) == 0.0f) {
            fK = 0.0f;
        } else {
            fK = l(j5, jF);
            if (a6.b.v(edgeEffect3) == 0.0f) {
                edgeEffect3.onRelease();
            }
        }
        long jF3 = s7.z.f(fK, fM);
        if (!r0.c.a(jF3, r0.c.f7783b)) {
            i();
        }
        long jE = r0.c.e(j5, jF3);
        long j11 = ((r0.c) k2Var.invoke(new r0.c(jE))).f7787a;
        long jE2 = r0.c.e(jE, j11);
        boolean z11 = true;
        if (i9 == 1) {
            if (r0.c.c(jE2) > 0.5f) {
                k(jE2, jF);
            } else {
                if (r0.c.c(jE2) < -0.5f) {
                    l(jE2, jF);
                } else {
                    z8 = false;
                }
                if (r0.c.d(jE2) > 0.5f) {
                    m(jE2, jF);
                } else {
                    if (r0.c.d(jE2) < -0.5f) {
                        j(jE2, jF);
                    } else {
                        z9 = false;
                    }
                    if (!z8 || z9) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                z9 = true;
                if (z8) {
                }
                z = true;
            }
            z8 = true;
            if (r0.c.d(jE2) > 0.5f) {
                m(jE2, jF);
            } else {
                if (r0.c.d(jE2) < -0.5f) {
                    j(jE2, jF);
                } else {
                    z9 = false;
                }
                if (z8) {
                }
                z = true;
            }
            z9 = true;
            if (z8) {
            }
            z = true;
        } else {
            z = false;
        }
        if (edgeEffect4.isFinished() || r0.c.c(j5) >= 0.0f) {
            zIsFinished = false;
        } else {
            float fC = r0.c.c(j5);
            if (edgeEffect4 instanceof f1) {
                f1 f1Var = (f1) edgeEffect4;
                float f9 = f1Var.f7569b + fC;
                f1Var.f7569b = f9;
                if (Math.abs(f9) > f1Var.f7568a) {
                    f1Var.onRelease();
                }
            } else {
                edgeEffect4.onRelease();
            }
            zIsFinished = edgeEffect4.isFinished();
        }
        if (!edgeEffect3.isFinished() && r0.c.c(j5) > 0.0f) {
            float fC2 = r0.c.c(j5);
            if (edgeEffect3 instanceof f1) {
                f1 f1Var2 = (f1) edgeEffect3;
                float f10 = f1Var2.f7569b + fC2;
                f1Var2.f7569b = f10;
                if (Math.abs(f10) > f1Var2.f7568a) {
                    f1Var2.onRelease();
                }
            } else {
                edgeEffect3.onRelease();
            }
            zIsFinished = zIsFinished || edgeEffect3.isFinished();
        }
        if (!edgeEffect2.isFinished() && r0.c.d(j5) < 0.0f) {
            float fD = r0.c.d(j5);
            if (edgeEffect2 instanceof f1) {
                f1 f1Var3 = (f1) edgeEffect2;
                float f11 = f1Var3.f7569b + fD;
                f1Var3.f7569b = f11;
                if (Math.abs(f11) > f1Var3.f7568a) {
                    f1Var3.onRelease();
                }
            } else {
                edgeEffect2.onRelease();
            }
            if (!zIsFinished && !edgeEffect2.isFinished()) {
                z11 = false;
            }
            zIsFinished = z11;
        }
        if (edgeEffect.isFinished() || r0.c.d(j5) <= 0.0f) {
            if (!zIsFinished) {
                if (z) {
                }
            }
            return r0.c.f(jF3, j11);
        }
        float fD2 = r0.c.d(j5);
        if (edgeEffect instanceof f1) {
            f1 f1Var4 = (f1) edgeEffect;
            float f12 = f1Var4.f7569b + fD2;
            f1Var4.f7569b = f12;
            if (Math.abs(f12) > f1Var4.f7568a) {
                f1Var4.onRelease();
            }
        } else {
            edgeEffect.onRelease();
        }
        if (!zIsFinished && !edgeEffect.isFinished()) {
            if (z) {
            }
        }
        return r0.c.f(jF3, j11);
        i();
        return r0.c.f(jF3, j11);
    }

    @Override // r.b2
    public final boolean d() {
        List list = this.f7542g;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            EdgeEffect edgeEffect = (EdgeEffect) list.get(i9);
            v4.d.m(edgeEffect, "<this>");
            if (!((Build.VERSION.SDK_INT >= 31 ? i.f7600a.b(edgeEffect) : 0.0f) == 0.0f)) {
                return true;
            }
        }
        return false;
    }

    public final void e() {
        List list = this.f7542g;
        int size = list.size();
        boolean z = false;
        for (int i9 = 0; i9 < size; i9++) {
            EdgeEffect edgeEffect = (EdgeEffect) list.get(i9);
            edgeEffect.onRelease();
            z = edgeEffect.isFinished() || z;
        }
        if (z) {
            i();
        }
    }

    public final boolean f(u0.h hVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-r0.f.d(this.f7550o), (-r0.f.b(this.f7550o)) + hVar.r(this.f7536a.f7776b.f8858d));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean g(u0.h hVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        float f9 = -r0.f.b(this.f7550o);
        u.f0 f0Var = this.f7536a.f7776b;
        w1.i layoutDirection = hVar.getLayoutDirection();
        f0Var.getClass();
        v4.d.m(layoutDirection, "layoutDirection");
        canvas.translate(f9, hVar.r(layoutDirection == w1.i.f9613s ? f0Var.f8855a : f0Var.f8857c));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean h(u0.h hVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iX = i8.d.X(r0.f.d(this.f7550o));
        u.f0 f0Var = this.f7536a.f7776b;
        w1.i layoutDirection = hVar.getLayoutDirection();
        f0Var.getClass();
        v4.d.m(layoutDirection, "layoutDirection");
        float f9 = layoutDirection == w1.i.f9613s ? f0Var.f8857c : f0Var.f8855a;
        canvas.rotate(90.0f);
        canvas.translate(0.0f, hVar.r(f9) + (-iX));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final void i() {
        if (this.f7548m) {
            this.f7547l.a(y6.l.f10897a);
        }
    }

    public final float j(long j5, long j9) {
        float fC = r0.c.c(j9) / r0.f.d(this.f7550o);
        float fC2 = -(r0.c.d(j5) / r0.f.b(this.f7550o));
        float f9 = 1 - fC;
        EdgeEffect edgeEffect = this.f7539d;
        v4.d.m(edgeEffect, "<this>");
        int i9 = Build.VERSION.SDK_INT;
        i iVar = i.f7600a;
        if (i9 >= 31) {
            fC2 = iVar.c(edgeEffect, fC2, f9);
        } else {
            edgeEffect.onPull(fC2, f9);
        }
        float fB = r0.f.b(this.f7550o) * (-fC2);
        v4.d.m(edgeEffect, "<this>");
        return (Build.VERSION.SDK_INT >= 31 ? iVar.b(edgeEffect) : 0.0f) == 0.0f ? fB : r0.c.d(j5);
    }

    public final float k(long j5, long j9) {
        float fD = r0.c.d(j9) / r0.f.b(this.f7550o);
        float fC = r0.c.c(j5) / r0.f.d(this.f7550o);
        float f9 = 1 - fD;
        EdgeEffect edgeEffect = this.f7540e;
        v4.d.m(edgeEffect, "<this>");
        int i9 = Build.VERSION.SDK_INT;
        i iVar = i.f7600a;
        if (i9 >= 31) {
            fC = iVar.c(edgeEffect, fC, f9);
        } else {
            edgeEffect.onPull(fC, f9);
        }
        float fD2 = r0.f.d(this.f7550o) * fC;
        v4.d.m(edgeEffect, "<this>");
        return (Build.VERSION.SDK_INT >= 31 ? iVar.b(edgeEffect) : 0.0f) == 0.0f ? fD2 : r0.c.c(j5);
    }

    public final float l(long j5, long j9) {
        float fD = r0.c.d(j9) / r0.f.b(this.f7550o);
        float fC = -(r0.c.c(j5) / r0.f.d(this.f7550o));
        EdgeEffect edgeEffect = this.f7541f;
        v4.d.m(edgeEffect, "<this>");
        int i9 = Build.VERSION.SDK_INT;
        i iVar = i.f7600a;
        if (i9 >= 31) {
            fC = iVar.c(edgeEffect, fC, fD);
        } else {
            edgeEffect.onPull(fC, fD);
        }
        float fD2 = r0.f.d(this.f7550o) * (-fC);
        v4.d.m(edgeEffect, "<this>");
        return (Build.VERSION.SDK_INT >= 31 ? iVar.b(edgeEffect) : 0.0f) == 0.0f ? fD2 : r0.c.c(j5);
    }

    public final float m(long j5, long j9) {
        float fC = r0.c.c(j9) / r0.f.d(this.f7550o);
        float fD = r0.c.d(j5) / r0.f.b(this.f7550o);
        EdgeEffect edgeEffect = this.f7538c;
        v4.d.m(edgeEffect, "<this>");
        int i9 = Build.VERSION.SDK_INT;
        i iVar = i.f7600a;
        if (i9 >= 31) {
            fD = iVar.c(edgeEffect, fD, fC);
        } else {
            edgeEffect.onPull(fD, fC);
        }
        float fB = r0.f.b(this.f7550o) * fD;
        v4.d.m(edgeEffect, "<this>");
        return (Build.VERSION.SDK_INT >= 31 ? iVar.b(edgeEffect) : 0.0f) == 0.0f ? fB : r0.c.d(j5);
    }
}
