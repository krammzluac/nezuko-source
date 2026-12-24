package k1;

import android.graphics.Canvas;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import r.j0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1.c f5754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l1.s f5757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f5758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f5759f;

    /* JADX WARN: Code duplicated, block: B:100:0x0155  */
    /* JADX WARN: Code duplicated, block: B:154:0x0236  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    public a(s1.c cVar, int i9, boolean z, long j5) {
        CharSequence charSequence;
        int i10;
        int i11;
        int i12;
        u1.b[] bVarArr;
        List list;
        r0.d dVar;
        float f9;
        m mVar;
        v1.k kVar;
        v1.k kVar2;
        this.f5754a = cVar;
        this.f5755b = i9;
        this.f5756c = j5;
        if (w1.a.g(j5) != 0 || w1.a.h(j5) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        if (i9 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0".toString());
        }
        z zVar = cVar.f8423b;
        CharSequence charSequence2 = cVar.f8429h;
        if (z && !w1.j.a(zVar.f5893a.f5859h, s4.h.L(0)) && !w1.j.a(zVar.f5893a.f5859h, w1.j.f9617c) && (kVar = (mVar = zVar.f5894b).f5803a) != null && !v1.k.a(kVar.f9107a, 5) && ((kVar2 = mVar.f5803a) == null || !v1.k.a(kVar2.f9107a, 4))) {
            charSequence = charSequence2;
            charSequence = charSequence2;
            charSequence = charSequence2;
            charSequence = charSequence2;
            charSequence = charSequence2;
            charSequence = charSequence2;
            charSequence = charSequence2;
            charSequence = charSequence2;
            charSequence = charSequence2;
            charSequence = charSequence2;
            charSequence = charSequence2;
            int length = charSequence2.length();
            charSequence = charSequence2;
            if (length != 0) {
                Spannable spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : new SpannableString(charSequence2);
                s4.h.k0(spannableString, new n1.c(), spannableString.length() - 1, spannableString.length() - 1);
                charSequence = spannableString;
            }
        }
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        this.f5758e = charSequence;
        v1.k kVar3 = zVar.f5894b.f5803a;
        int i13 = (kVar3 != null && v1.k.a(kVar3.f9107a, 1)) ? 3 : (kVar3 != null && v1.k.a(kVar3.f9107a, 2)) ? 4 : (kVar3 != null && v1.k.a(kVar3.f9107a, 3)) ? 2 : ((kVar3 != null && v1.k.a(kVar3.f9107a, 5)) || kVar3 == null || !v1.k.a(kVar3.f9107a, 6)) ? 0 : 1;
        m mVar2 = zVar.f5894b;
        v1.k kVar4 = mVar2.f5803a;
        boolean zA = kVar4 == null ? false : v1.k.a(kVar4.f9107a, 4);
        v1.d dVar2 = mVar2.f5810h;
        if (dVar2 != null && dVar2.f9096a == 2) {
            i10 = Build.VERSION.SDK_INT <= 32 ? 1 : 3;
        } else {
            if (dVar2 != null) {
                int i14 = dVar2.f9096a;
            }
            i10 = 0;
        }
        v1.h hVar = mVar2.f5809g;
        v1.e eVar = hVar != null ? new v1.e(hVar.f9101a & 255) : null;
        if (eVar != null && v1.e.a(eVar.f9097a, 1)) {
            i11 = 0;
        } else if (eVar != null && v1.e.a(eVar.f9097a, 2)) {
            i11 = 1;
        } else if (eVar != null && v1.e.a(eVar.f9097a, 3)) {
            i11 = 2;
        } else {
            i11 = 0;
        }
        v1.f fVar = hVar != null ? new v1.f((hVar.f9101a >> 8) & 255) : null;
        if (fVar != null && v1.f.a(fVar.f9098a, 1)) {
            i12 = 0;
        } else if (fVar != null && v1.f.a(fVar.f9098a, 2)) {
            i12 = 1;
        } else if (fVar != null && v1.f.a(fVar.f9098a, 3)) {
            i12 = 2;
        } else if (fVar != null && v1.f.a(fVar.f9098a, 4)) {
            i12 = 3;
        } else {
            i12 = 0;
        }
        v1.g gVar = hVar != null ? new v1.g((hVar.f9101a >> 16) & 255) : null;
        int i15 = ((gVar != null && gVar.f9099a == 1) || gVar == null || gVar.f9099a != 2) ? 0 : 1;
        TextUtils.TruncateAt truncateAt = z ? TextUtils.TruncateAt.END : null;
        l1.s sVarA = a(i13, zA ? 1 : 0, truncateAt, i9, i10, i11, i12, i15);
        if (z && sVarA.a() > w1.a.e(j5) && i9 > 1) {
            int iE = w1.a.e(j5);
            int i16 = 0;
            while (true) {
                int i17 = sVarA.f6306e;
                if (i16 >= i17) {
                    i16 = i17;
                    break;
                } else if (sVarA.d(i16) > iE) {
                    break;
                } else {
                    i16++;
                }
            }
            if (i16 >= 0 && i16 != this.f5755b) {
                sVarA = a(i13, zA ? 1 : 0, truncateAt, i16 < 1 ? 1 : i16, i10, i11, i12, i15);
            }
        }
        this.f5757d = sVarA;
        s1.d dVar3 = this.f5754a.f8428g;
        t tVar = zVar.f5893a;
        dVar3.a(tVar.f5852a.b(), s7.z.i(c(), b()), tVar.f5852a.c());
        l1.s sVar = this.f5757d;
        if (sVar.h() instanceof Spanned) {
            bVarArr = (u1.b[]) ((Spanned) sVar.h()).getSpans(0, sVar.h().length(), u1.b.class);
            v4.d.l(bVarArr, "brushSpans");
            bVarArr = bVarArr.length == 0 ? new u1.b[0] : bVarArr;
        }
        for (u1.b bVar : bVarArr) {
            bVar.f8961c = s7.z.i(c(), b());
        }
        CharSequence charSequence3 = this.f5758e;
        if (charSequence3 instanceof Spanned) {
            Object[] spans = ((Spanned) charSequence3).getSpans(0, charSequence3.length(), n1.i.class);
            v4.d.l(spans, "getSpans(0, length, PlaceholderSpan::class.java)");
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                n1.i iVar = (n1.i) obj;
                Spanned spanned = (Spanned) charSequence3;
                int spanStart = spanned.getSpanStart(iVar);
                int spanEnd = spanned.getSpanEnd(iVar);
                int lineForOffset = this.f5757d.f6305d.getLineForOffset(spanStart);
                boolean z8 = lineForOffset >= this.f5755b;
                boolean z9 = this.f5757d.f6305d.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.f5757d.f6305d.getEllipsisStart(lineForOffset);
                Layout layout = this.f5757d.f6305d;
                boolean z10 = spanEnd > (layout.getEllipsisStart(lineForOffset) == 0 ? layout.getLineEnd(lineForOffset) : layout.getText().length());
                if (z9 || z10 || z8) {
                    dVar = null;
                } else {
                    int iE2 = q.i.e(this.f5757d.f6305d.isRtlCharAt(spanStart) ? 2 : 1);
                    if (iE2 == 0) {
                        f9 = this.f5757d.f(spanStart, false);
                    } else {
                        if (iE2 != 1) {
                            throw new androidx.fragment.app.q();
                        }
                        f9 = this.f5757d.f(spanStart, false) - iVar.c();
                    }
                    float fC = iVar.c() + f9;
                    float fC2 = this.f5757d.c(lineForOffset) - iVar.b();
                    dVar = new r0.d(f9, fC2, fC, iVar.b() + fC2);
                }
                arrayList.add(dVar);
            }
            list = arrayList;
        } else {
            list = z6.q.f11103s;
        }
        this.f5759f = list;
        v4.d.R(new j0(18, this));
    }

    public final l1.s a(int i9, int i10, TextUtils.TruncateAt truncateAt, int i11, int i12, int i13, int i14, int i15) {
        o oVar;
        CharSequence charSequence = this.f5758e;
        float fC = c();
        s1.c cVar = this.f5754a;
        s1.d dVar = cVar.f8428g;
        int i16 = cVar.f8433l;
        l1.g gVar = cVar.f8430i;
        s1.a aVar = s1.b.f8421a;
        z zVar = cVar.f8423b;
        v4.d.m(zVar, "<this>");
        p pVar = zVar.f5895c;
        return new l1.s(charSequence, fC, dVar, i9, truncateAt, i16, (pVar == null || (oVar = pVar.f5818a) == null) ? true : oVar.f5817a, i11, i13, i14, i15, i12, i10, gVar);
    }

    public final float b() {
        return this.f5757d.a();
    }

    public final float c() {
        return w1.a.f(this.f5756c);
    }

    public final void d(s0.p pVar) {
        Canvas canvas = s0.c.f8366a;
        Canvas canvas2 = ((s0.b) pVar).f8356a;
        l1.s sVar = this.f5757d;
        if (sVar.f6304c) {
            canvas2.save();
            canvas2.clipRect(0.0f, 0.0f, c(), b());
        }
        v4.d.m(canvas2, "canvas");
        if (canvas2.getClipBounds(sVar.f6315n)) {
            int i9 = sVar.f6307f;
            if (i9 != 0) {
                canvas2.translate(0.0f, i9);
            }
            l1.r rVar = l1.t.f6317a;
            rVar.getClass();
            rVar.f6301a = canvas2;
            sVar.f6305d.draw(rVar);
            if (i9 != 0) {
                canvas2.translate(0.0f, (-1) * i9);
            }
        }
        if (sVar.f6304c) {
            canvas2.restore();
        }
    }

    public final void e(s0.p pVar, s0.n nVar, float f9, s0.c0 c0Var, v1.l lVar, u0.e eVar, int i9) {
        s1.c cVar = this.f5754a;
        s1.d dVar = cVar.f8428g;
        int i10 = dVar.f8434a.f8373b;
        dVar.a(nVar, s7.z.i(c(), b()), f9);
        dVar.c(c0Var);
        dVar.d(lVar);
        dVar.b(eVar);
        dVar.f8434a.b(i9);
        d(pVar);
        cVar.f8428g.f8434a.b(i10);
    }
}
