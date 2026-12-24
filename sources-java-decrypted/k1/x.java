package k1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f5883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f5884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f5888f;

    public x(w wVar, g gVar, long j5) {
        this.f5883a = wVar;
        this.f5884b = gVar;
        this.f5885c = j5;
        ArrayList arrayList = gVar.f5785h;
        float fC = 0.0f;
        this.f5886d = arrayList.isEmpty() ? 0.0f : ((j) arrayList.get(0)).f5793a.f5757d.c(0);
        ArrayList arrayList2 = gVar.f5785h;
        if (!arrayList2.isEmpty()) {
            j jVar = (j) z6.o.J0(arrayList2);
            l1.s sVar = jVar.f5793a.f5757d;
            fC = sVar.c(sVar.f6306e - 1) + jVar.f5798f;
        }
        this.f5887e = fC;
        this.f5888f = gVar.f5784g;
    }

    public final int a(int i9) {
        int iQ;
        g gVar = this.f5884b;
        int length = gVar.f5778a.f5788a.f5765s.length();
        ArrayList arrayList = gVar.f5785h;
        if (i9 >= length) {
            iQ = v4.d.K(arrayList);
        } else {
            iQ = i9 < 0 ? 0 : a6.b.q(i9, arrayList);
        }
        j jVar = (j) arrayList.get(iQ);
        a aVar = jVar.f5793a;
        int i10 = jVar.f5794b;
        return aVar.f5757d.f6305d.getLineForOffset(v4.d.u(i9, i10, jVar.f5795c) - i10) + jVar.f5796d;
    }

    public final int b(float f9) {
        int iK;
        g gVar = this.f5884b;
        ArrayList arrayList = gVar.f5785h;
        if (f9 <= 0.0f) {
            iK = 0;
        } else {
            iK = f9 >= gVar.f5782e ? v4.d.K(arrayList) : a6.b.s(arrayList, f9);
        }
        j jVar = (j) arrayList.get(iK);
        int i9 = jVar.f5795c;
        int i10 = jVar.f5794b;
        if (i9 - i10 == 0) {
            return Math.max(0, i10 - 1);
        }
        float f10 = f9 - jVar.f5798f;
        l1.s sVar = jVar.f5793a.f5757d;
        return sVar.f6305d.getLineForVertical(sVar.f6307f + ((int) f10)) + jVar.f5796d;
    }

    public final int c(int i9) {
        g gVar = this.f5884b;
        gVar.c(i9);
        ArrayList arrayList = gVar.f5785h;
        j jVar = (j) arrayList.get(a6.b.r(i9, arrayList));
        a aVar = jVar.f5793a;
        return aVar.f5757d.f6305d.getLineStart(i9 - jVar.f5796d) + jVar.f5794b;
    }

    public final float d(int i9) {
        g gVar = this.f5884b;
        gVar.c(i9);
        ArrayList arrayList = gVar.f5785h;
        j jVar = (j) arrayList.get(a6.b.r(i9, arrayList));
        a aVar = jVar.f5793a;
        return aVar.f5757d.e(i9 - jVar.f5796d) + jVar.f5798f;
    }

    public final int e(int i9) {
        g gVar = this.f5884b;
        i iVar = gVar.f5778a;
        if (i9 < 0 || i9 > iVar.f5788a.f5765s.length()) {
            throw new IllegalArgumentException(("offset(" + i9 + ") is out of bounds [0, " + iVar.f5788a.f5765s.length() + ']').toString());
        }
        int length = iVar.f5788a.f5765s.length();
        ArrayList arrayList = gVar.f5785h;
        j jVar = (j) arrayList.get(i9 == length ? v4.d.K(arrayList) : a6.b.q(i9, arrayList));
        a aVar = jVar.f5793a;
        int i10 = jVar.f5794b;
        int iU = v4.d.u(i9, i10, jVar.f5795c) - i10;
        l1.s sVar = aVar.f5757d;
        return sVar.f6305d.getParagraphDirection(sVar.f6305d.getLineForOffset(iU)) == 1 ? 1 : 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return v4.d.c(this.f5883a, xVar.f5883a) && v4.d.c(this.f5884b, xVar.f5884b) && w1.h.a(this.f5885c, xVar.f5885c) && this.f5886d == xVar.f5886d && this.f5887e == xVar.f5887e && v4.d.c(this.f5888f, xVar.f5888f);
    }

    public final int hashCode() {
        int iHashCode = (this.f5884b.hashCode() + (this.f5883a.hashCode() * 31)) * 31;
        long j5 = this.f5885c;
        return this.f5888f.hashCode() + a2.a.i(this.f5887e, a2.a.i(this.f5886d, (((int) (j5 ^ (j5 >>> 32))) + iHashCode) * 31, 31), 31);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f5883a + ", multiParagraph=" + this.f5884b + ", size=" + ((Object) w1.h.b(this.f5885c)) + ", firstBaseline=" + this.f5886d + ", lastBaseline=" + this.f5887e + ", placeholderRects=" + this.f5888f + ')';
    }
}
