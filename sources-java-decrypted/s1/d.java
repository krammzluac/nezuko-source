package s1;

import android.graphics.Paint;
import android.text.TextPaint;
import s0.c0;
import s0.g0;
import s0.n;
import s0.o;
import s0.r;
import u0.j;
import u0.k;
import v1.l;

/* JADX INFO: loaded from: classes.dex */
public final class d extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0.e f8434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f8435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f8436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u0.e f8437d;

    public d(float f9) {
        super(1);
        ((TextPaint) this).density = f9;
        this.f8434a = new s0.e(this);
        this.f8435b = l.f9108b;
        this.f8436c = c0.f8367d;
    }

    public final void a(n nVar, long j5, float f9) {
        float fT;
        boolean z = nVar instanceof g0;
        s0.e eVar = this.f8434a;
        if ((!z || ((g0) nVar).f8382a == r.f8402g) && (!(nVar instanceof o) || j5 == r0.f.f7802c)) {
            if (nVar == null) {
                eVar.d(null);
            }
        } else {
            if (Float.isNaN(f9)) {
                Paint paint = eVar.f8372a;
                v4.d.m(paint, "<this>");
                fT = paint.getAlpha() / 255.0f;
            } else {
                fT = v4.d.t(f9, 0.0f, 1.0f);
            }
            nVar.a(fT, j5, eVar);
        }
    }

    public final void b(u0.e eVar) {
        if (eVar == null || v4.d.c(this.f8437d, eVar)) {
            return;
        }
        this.f8437d = eVar;
        boolean zC = v4.d.c(eVar, j.f8953b);
        s0.e eVar2 = this.f8434a;
        if (zC) {
            eVar2.g(0);
            return;
        }
        if (eVar instanceof k) {
            eVar2.g(1);
            k kVar = (k) eVar;
            Paint paint = eVar2.f8372a;
            v4.d.m(paint, "<this>");
            paint.setStrokeWidth(kVar.f8954b);
            Paint paint2 = eVar2.f8372a;
            v4.d.m(paint2, "<this>");
            paint2.setStrokeMiter(kVar.f8955c);
            eVar2.f(kVar.f8957e);
            eVar2.e(kVar.f8956d);
            Paint paint3 = eVar2.f8372a;
            v4.d.m(paint3, "<this>");
            paint3.setPathEffect(null);
        }
    }

    public final void c(c0 c0Var) {
        if (c0Var == null || v4.d.c(this.f8436c, c0Var)) {
            return;
        }
        this.f8436c = c0Var;
        if (v4.d.c(c0Var, c0.f8367d)) {
            clearShadowLayer();
            return;
        }
        c0 c0Var2 = this.f8436c;
        float f9 = c0Var2.f8370c;
        if (f9 == 0.0f) {
            f9 = Float.MIN_VALUE;
        }
        setShadowLayer(f9, r0.c.c(c0Var2.f8369b), r0.c.d(this.f8436c.f8369b), androidx.compose.ui.graphics.a.l(this.f8436c.f8368a));
    }

    public final void d(l lVar) {
        if (lVar == null || v4.d.c(this.f8435b, lVar)) {
            return;
        }
        this.f8435b = lVar;
        setUnderlineText(lVar.a(l.f9109c));
        setStrikeThruText(this.f8435b.a(l.f9110d));
    }
}
