package androidx.compose.ui.platform;

import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static e f957e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k1.x f958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i1.k f959d;

    @Override // androidx.compose.ui.platform.g
    public final int[] a(int i9) {
        int iB;
        if (d().length() <= 0 || i9 >= d().length()) {
            return null;
        }
        try {
            i1.k kVar = this.f959d;
            if (kVar == null) {
                v4.d.q0("node");
                throw null;
            }
            int iX = i8.d.X(kVar.d().b());
            if (i9 <= 0) {
                i9 = 0;
            }
            k1.x xVar = this.f958c;
            if (xVar == null) {
                v4.d.q0("layoutResult");
                throw null;
            }
            int iA = xVar.a(i9);
            k1.x xVar2 = this.f958c;
            if (xVar2 == null) {
                v4.d.q0("layoutResult");
                throw null;
            }
            float fD = xVar2.d(iA) + iX;
            k1.x xVar3 = this.f958c;
            if (xVar3 == null) {
                v4.d.q0("layoutResult");
                throw null;
            }
            if (fD < xVar3.d(xVar3.f5884b.f5783f - 1)) {
                k1.x xVar4 = this.f958c;
                if (xVar4 == null) {
                    v4.d.q0("layoutResult");
                    throw null;
                }
                iB = xVar4.b(fD);
            } else {
                k1.x xVar5 = this.f958c;
                if (xVar5 == null) {
                    v4.d.q0("layoutResult");
                    throw null;
                }
                iB = xVar5.f5884b.f5783f;
            }
            return c(i9, e(iB - 1, 1) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // androidx.compose.ui.platform.g
    public final int[] b(int i9) {
        int iB;
        if (d().length() <= 0 || i9 <= 0) {
            return null;
        }
        try {
            i1.k kVar = this.f959d;
            if (kVar == null) {
                v4.d.q0("node");
                throw null;
            }
            int iX = i8.d.X(kVar.d().b());
            int length = d().length();
            if (length <= i9) {
                i9 = length;
            }
            k1.x xVar = this.f958c;
            if (xVar == null) {
                v4.d.q0("layoutResult");
                throw null;
            }
            int iA = xVar.a(i9);
            k1.x xVar2 = this.f958c;
            if (xVar2 == null) {
                v4.d.q0("layoutResult");
                throw null;
            }
            float fD = xVar2.d(iA) - iX;
            if (fD > 0.0f) {
                k1.x xVar3 = this.f958c;
                if (xVar3 == null) {
                    v4.d.q0("layoutResult");
                    throw null;
                }
                iB = xVar3.b(fD);
            } else {
                iB = 0;
            }
            if (i9 == d().length() && iB < iA) {
                iB++;
            }
            return c(e(iB, 2), i9);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int e(int i9, int i10) {
        k1.x xVar = this.f958c;
        if (xVar == null) {
            v4.d.q0("layoutResult");
            throw null;
        }
        int iC = xVar.c(i9);
        k1.x xVar2 = this.f958c;
        if (xVar2 == null) {
            v4.d.q0("layoutResult");
            throw null;
        }
        if (i10 != xVar2.e(iC)) {
            k1.x xVar3 = this.f958c;
            if (xVar3 != null) {
                return xVar3.c(i9);
            }
            v4.d.q0("layoutResult");
            throw null;
        }
        k1.x xVar4 = this.f958c;
        if (xVar4 == null) {
            v4.d.q0("layoutResult");
            throw null;
        }
        k1.g gVar = xVar4.f5884b;
        gVar.c(i9);
        ArrayList arrayList = gVar.f5785h;
        k1.j jVar = (k1.j) arrayList.get(a6.b.r(i9, arrayList));
        k1.a aVar = jVar.f5793a;
        int i11 = i9 - jVar.f5796d;
        Layout layout = aVar.f5757d.f6305d;
        return ((layout.getEllipsisStart(i11) == 0 ? layout.getLineEnd(i11) : layout.getText().length()) + jVar.f5794b) - 1;
    }
}
