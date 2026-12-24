package androidx.compose.ui.platform;

import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d f943d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k1.x f944c;

    @Override // androidx.compose.ui.platform.g
    public final int[] a(int i9) {
        int iA;
        if (d().length() <= 0 || i9 >= d().length()) {
            return null;
        }
        if (i9 < 0) {
            k1.x xVar = this.f944c;
            if (xVar == null) {
                v4.d.q0("layoutResult");
                throw null;
            }
            iA = xVar.a(0);
        } else {
            k1.x xVar2 = this.f944c;
            if (xVar2 == null) {
                v4.d.q0("layoutResult");
                throw null;
            }
            int iA2 = xVar2.a(i9);
            iA = e(iA2, 2) == i9 ? iA2 : iA2 + 1;
        }
        k1.x xVar3 = this.f944c;
        if (xVar3 == null) {
            v4.d.q0("layoutResult");
            throw null;
        }
        if (iA >= xVar3.f5884b.f5783f) {
            return null;
        }
        return c(e(iA, 2), e(iA, 1) + 1);
    }

    @Override // androidx.compose.ui.platform.g
    public final int[] b(int i9) {
        int iA;
        if (d().length() <= 0 || i9 <= 0) {
            return null;
        }
        if (i9 > d().length()) {
            k1.x xVar = this.f944c;
            if (xVar == null) {
                v4.d.q0("layoutResult");
                throw null;
            }
            iA = xVar.a(d().length());
        } else {
            k1.x xVar2 = this.f944c;
            if (xVar2 == null) {
                v4.d.q0("layoutResult");
                throw null;
            }
            int iA2 = xVar2.a(i9);
            iA = e(iA2, 1) + 1 == i9 ? iA2 : iA2 - 1;
        }
        if (iA < 0) {
            return null;
        }
        return c(e(iA, 2), e(iA, 1) + 1);
    }

    public final int e(int i9, int i10) {
        k1.x xVar = this.f944c;
        if (xVar == null) {
            v4.d.q0("layoutResult");
            throw null;
        }
        int iC = xVar.c(i9);
        k1.x xVar2 = this.f944c;
        if (xVar2 == null) {
            v4.d.q0("layoutResult");
            throw null;
        }
        if (i10 != xVar2.e(iC)) {
            k1.x xVar3 = this.f944c;
            if (xVar3 != null) {
                return xVar3.c(i9);
            }
            v4.d.q0("layoutResult");
            throw null;
        }
        k1.x xVar4 = this.f944c;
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
