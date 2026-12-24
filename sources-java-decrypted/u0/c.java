package u0;

import android.graphics.Paint;
import androidx.fragment.app.q;
import r.y1;
import s0.h0;
import s0.i0;
import s0.n;
import s0.r;
import s0.s;
import s0.x;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a f8942s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final b f8943t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public s0.e f8944u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public s0.e f8945v;

    public c() {
        w1.c cVar = e.f8947a;
        w1.i iVar = w1.i.f9613s;
        i iVar2 = new i();
        long j5 = r0.f.f7801b;
        a aVar = new a();
        aVar.f8936a = cVar;
        aVar.f8937b = iVar;
        aVar.f8938c = iVar2;
        aVar.f8939d = j5;
        this.f8942s = aVar;
        this.f8943t = new b(this);
    }

    public static s0.e a(c cVar, long j5, e eVar, float f9, s sVar, int i9) {
        h.f8952p.getClass();
        int i10 = g.f8951c;
        s0.e eVarI = cVar.i(eVar);
        if (f9 != 1.0f) {
            j5 = r.b(j5, r.d(j5) * f9);
        }
        Paint paint = eVarI.f8372a;
        v4.d.m(paint, "<this>");
        if (!r.c(((long) paint.getColor()) << 32, j5)) {
            eVarI.c(j5);
        }
        if (eVarI.f8374c != null) {
            eVarI.d(null);
        }
        if (!v4.d.c(eVarI.f8375d, sVar)) {
            eVarI.f8375d = sVar;
            Paint paint2 = eVarI.f8372a;
            v4.d.m(paint2, "<this>");
            paint2.setColorFilter(sVar != null ? sVar.f8406a : null);
        }
        if (!s0.k.a(eVarI.f8373b, i9)) {
            eVarI.b(i9);
        }
        Paint paint3 = eVarI.f8372a;
        v4.d.m(paint3, "<this>");
        if (paint3.isFilterBitmap() != i10) {
            Paint paint4 = eVarI.f8372a;
            v4.d.m(paint4, "$this$setNativeFilterQuality");
            paint4.setFilterBitmap(true ^ (i10 == 0));
        }
        return eVarI;
    }

    public static s0.e c(c cVar, n nVar, e eVar, float f9, s sVar, int i9) {
        h.f8952p.getClass();
        return cVar.b(nVar, eVar, f9, sVar, i9, g.f8951c);
    }

    @Override // u0.h
    public final b A() {
        return this.f8943t;
    }

    @Override // w1.b
    public final float D(int i9) {
        return i9 / getDensity();
    }

    @Override // w1.b
    public final float E(float f9) {
        return f9 / getDensity();
    }

    @Override // u0.h
    public final void G(s0.d dVar, long j5, long j9, long j10, long j11, float f9, e eVar, s sVar, int i9, int i10) {
        v4.d.m(dVar, "image");
        v4.d.m(eVar, "style");
        this.f8942s.f8938c.j(dVar, j5, j9, j10, j11, b(null, eVar, f9, sVar, i9, i10));
    }

    public final s0.e b(n nVar, e eVar, float f9, s sVar, int i9, int i10) {
        s0.e eVarI = i(eVar);
        if (nVar != null) {
            nVar.a(f9, d(), eVarI);
        } else {
            Paint paint = eVarI.f8372a;
            v4.d.m(paint, "<this>");
            if (paint.getAlpha() / 255.0f != f9) {
                eVarI.a(f9);
            }
        }
        if (!v4.d.c(eVarI.f8375d, sVar)) {
            eVarI.f8375d = sVar;
            Paint paint2 = eVarI.f8372a;
            v4.d.m(paint2, "<this>");
            paint2.setColorFilter(sVar != null ? sVar.f8406a : null);
        }
        if (!s0.k.a(eVarI.f8373b, i9)) {
            eVarI.b(i9);
        }
        Paint paint3 = eVarI.f8372a;
        v4.d.m(paint3, "<this>");
        if (paint3.isFilterBitmap() != i10) {
            Paint paint4 = eVarI.f8372a;
            v4.d.m(paint4, "$this$setNativeFilterQuality");
            paint4.setFilterBitmap(true ^ (i10 == 0));
        }
        return eVarI;
    }

    @Override // u0.h
    public final long d() {
        int i9 = f.f8948a;
        return A().b();
    }

    @Override // u0.h
    public final void e(long j5, float f9, long j9, float f10, e eVar, s sVar, int i9) {
        v4.d.m(eVar, "style");
        this.f8942s.f8938c.d(f9, j9, a(this, j5, eVar, f10, sVar, i9));
    }

    @Override // w1.b
    public final /* synthetic */ int g(float f9) {
        return y1.b(f9, this);
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f8942s.f8936a.getDensity();
    }

    @Override // u0.h
    public final w1.i getLayoutDirection() {
        return this.f8942s.f8937b;
    }

    public final void h(s0.g gVar, long j5, float f9, e eVar, s sVar, int i9) {
        v4.d.m(eVar, "style");
        this.f8942s.f8938c.f(gVar, a(this, j5, eVar, f9, sVar, i9));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    public final s0.e i(e eVar) {
        int i9;
        int i10 = 0;
        if (v4.d.c(eVar, j.f8953b)) {
            s0.e eVar2 = this.f8944u;
            if (eVar2 != null) {
                return eVar2;
            }
            s0.e eVarD = androidx.compose.ui.graphics.a.d();
            eVarD.g(0);
            this.f8944u = eVarD;
            return eVarD;
        }
        if (!(eVar instanceof k)) {
            throw new q();
        }
        s0.e eVarD2 = this.f8945v;
        if (eVarD2 == null) {
            eVarD2 = androidx.compose.ui.graphics.a.d();
            eVarD2.g(1);
            this.f8945v = eVarD2;
        }
        Paint paint = eVarD2.f8372a;
        v4.d.m(paint, "<this>");
        float strokeWidth = paint.getStrokeWidth();
        k kVar = (k) eVar;
        float f9 = kVar.f8954b;
        if (strokeWidth != f9) {
            Paint paint2 = eVarD2.f8372a;
            v4.d.m(paint2, "<this>");
            paint2.setStrokeWidth(f9);
        }
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i11 = strokeCap == null ? -1 : s0.f.f8377a[strokeCap.ordinal()];
        if (i11 == 1) {
            i9 = 0;
        } else if (i11 == 2) {
            i9 = 1;
        } else if (i11 != 3) {
            i9 = 0;
        } else {
            i9 = 2;
        }
        int i12 = kVar.f8956d;
        if (!h0.a(i9, i12)) {
            eVarD2.e(i12);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f10 = kVar.f8955c;
        if (strokeMiter != f10) {
            Paint paint3 = eVarD2.f8372a;
            v4.d.m(paint3, "<this>");
            paint3.setStrokeMiter(f10);
        }
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i13 = strokeJoin != null ? s0.f.f8378b[strokeJoin.ordinal()] : -1;
        if (i13 != 1) {
            if (i13 == 2) {
                i10 = 2;
            } else if (i13 == 3) {
                i10 = 1;
            }
        }
        int i14 = kVar.f8957e;
        if (!i0.a(i10, i14)) {
            eVarD2.f(i14);
        }
        if (!v4.d.c(null, null)) {
            Paint paint4 = eVarD2.f8372a;
            v4.d.m(paint4, "<this>");
            paint4.setPathEffect(null);
        }
        return eVarD2;
    }

    @Override // w1.b
    public final float k() {
        return this.f8942s.f8936a.k();
    }

    @Override // u0.h
    public final long l() {
        int i9 = f.f8948a;
        long jB = this.f8943t.b();
        return z.f(r0.f.d(jB) / 2.0f, r0.f.b(jB) / 2.0f);
    }

    @Override // u0.h
    public final void o(n nVar, long j5, long j9, long j10, float f9, e eVar, s sVar, int i9) {
        v4.d.m(nVar, "brush");
        v4.d.m(eVar, "style");
        this.f8942s.f8938c.b(r0.c.c(j5), r0.c.d(j5), r0.c.c(j5) + r0.f.d(j9), r0.c.d(j5) + r0.f.b(j9), r0.a.b(j10), r0.a.c(j10), c(this, nVar, eVar, f9, sVar, i9));
    }

    @Override // w1.b
    public final /* synthetic */ long p(long j5) {
        return y1.e(j5, this);
    }

    @Override // w1.b
    public final float r(float f9) {
        return getDensity() * f9;
    }

    @Override // w1.b
    public final /* synthetic */ float s(long j5) {
        return y1.d(j5, this);
    }

    @Override // u0.h
    public final void t(x xVar, n nVar, float f9, e eVar, s sVar, int i9) {
        v4.d.m(xVar, "path");
        v4.d.m(nVar, "brush");
        v4.d.m(eVar, "style");
        this.f8942s.f8938c.f(xVar, c(this, nVar, eVar, f9, sVar, i9));
    }

    @Override // u0.h
    public final void u(long j5, long j9, long j10, float f9, e eVar, s sVar, int i9) {
        v4.d.m(eVar, "style");
        this.f8942s.f8938c.h(r0.c.c(j9), r0.c.d(j9), r0.f.d(j10) + r0.c.c(j9), r0.f.b(j10) + r0.c.d(j9), a(this, j5, eVar, f9, sVar, i9));
    }

    @Override // u0.h
    public final void y(n nVar, long j5, long j9, float f9, e eVar, s sVar, int i9) {
        v4.d.m(nVar, "brush");
        v4.d.m(eVar, "style");
        this.f8942s.f8938c.h(r0.c.c(j5), r0.c.d(j5), r0.f.d(j9) + r0.c.c(j5), r0.f.b(j9) + r0.c.d(j5), c(this, nVar, eVar, f9, sVar, i9));
    }
}
