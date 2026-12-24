// [reconstructed] Original obfuscated name: c0.r1
// [reconstructed] Recovered name: recovered.c0.PathBuilderVector (confidence: Sedang (bucket))
// [reconstructed] Evidence: method `d(float x6)`=curveTo, `g/h`=lineTo pola Path; dipakai bangun ikon `Filled.Refresh`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.c0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PathBuilderVector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2607a = new ArrayList();

    public PathBuilderVector() {
    }

    public final void a(int i9) {
        List list = this.f2607a;
        if ((!list.isEmpty()) && (((Number) list.get(0)).intValue() == i9 || ((Number) list.get(list.size() - 1)).intValue() == i9)) {
            return;
        }
        int size = list.size();
        list.add(Integer.valueOf(i9));
        while (size > 0) {
            int i10 = ((size + 1) >>> 1) - 1;
            int iIntValue = ((Number) list.get(i10)).intValue();
            if (i9 <= iIntValue) {
                break;
            }
            list.set(size, Integer.valueOf(iIntValue));
            size = i10;
        }
        list.set(size, Integer.valueOf(i9));
    }

    public final void b() {
        this.f2607a.add(w0.h.f9513b);
    }

    public final void c(float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f2607a.add(new w0.i(f9, f10, f11, f12, f13, f14));
    }

    public final void d(float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f2607a.add(new w0.n(f9, f10, f11, f12, f13, f14));
    }

    public final void e(float f9) {
        this.f2607a.add(new w0.j(f9));
    }

    public final void f(float f9) {
        this.f2607a.add(new w0.o(f9));
    }

    public final void g(float f9, float f10) {
        this.f2607a.add(new w0.k(f9, f10));
    }

    public final void h(float f9, float f10) {
        this.f2607a.add(new w0.p(f9, f10));
    }

    public final void i(float f9, float f10) {
        this.f2607a.add(new w0.l(f9, f10));
    }

    public final void j(float f9, float f10, float f11, float f12) {
        this.f2607a.add(new w0.q(f9, f10, f11, f12));
    }

    public final int k() {
        int iIntValue;
        List list = this.f2607a;
        if (list.size() <= 0) {
            e0.q("Set is empty".toString());
            throw null;
        }
        int iIntValue2 = ((Number) list.get(0)).intValue();
        while ((!list.isEmpty()) && ((Number) list.get(0)).intValue() == iIntValue2) {
            list.set(0, z6.o.J0(list));
            list.remove(list.size() - 1);
            int size = list.size();
            int size2 = list.size() >>> 1;
            int i9 = 0;
            while (i9 < size2) {
                int iIntValue3 = ((Number) list.get(i9)).intValue();
                int i10 = (i9 + 1) * 2;
                int i11 = i10 - 1;
                int iIntValue4 = ((Number) list.get(i11)).intValue();
                if (i10 < size && (iIntValue = ((Number) list.get(i10)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    list.set(i9, Integer.valueOf(iIntValue));
                    list.set(i10, Integer.valueOf(iIntValue3));
                    i9 = i10;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    list.set(i9, Integer.valueOf(iIntValue4));
                    list.set(i11, Integer.valueOf(iIntValue3));
                    i9 = i11;
                }
            }
        }
        return iIntValue2;
    }

    public final void l(float f9) {
        this.f2607a.add(new w0.s(f9));
    }

    public final void m(float f9) {
        this.f2607a.add(new w0.r(f9));
    }

    public PathBuilderVector(int i9) {
    }
}
