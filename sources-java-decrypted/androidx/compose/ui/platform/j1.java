package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Class[] f1023s = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean d(i1.k kVar) {
        return a6.b.w(kVar.g(), i1.n.f5203i) == null;
    }

    public static final boolean e(i1.k kVar) {
        return kVar.f5182c.I == w1.i.f9614t;
    }

    public static final void f(float[] fArr, float[] fArr2) {
        float fI = i(fArr2, 0, fArr, 0);
        float fI2 = i(fArr2, 0, fArr, 1);
        float fI3 = i(fArr2, 0, fArr, 2);
        float fI4 = i(fArr2, 0, fArr, 3);
        float fI5 = i(fArr2, 1, fArr, 0);
        float fI6 = i(fArr2, 1, fArr, 1);
        float fI7 = i(fArr2, 1, fArr, 2);
        float fI8 = i(fArr2, 1, fArr, 3);
        float fI9 = i(fArr2, 2, fArr, 0);
        float fI10 = i(fArr2, 2, fArr, 1);
        float fI11 = i(fArr2, 2, fArr, 2);
        float fI12 = i(fArr2, 2, fArr, 3);
        float fI13 = i(fArr2, 3, fArr, 0);
        float fI14 = i(fArr2, 3, fArr, 1);
        float fI15 = i(fArr2, 3, fArr, 2);
        float fI16 = i(fArr2, 3, fArr, 3);
        fArr[0] = fI;
        fArr[1] = fI2;
        fArr[2] = fI3;
        fArr[3] = fI4;
        fArr[4] = fI5;
        fArr[5] = fI6;
        fArr[6] = fI7;
        fArr[7] = fI8;
        fArr[8] = fI9;
        fArr[9] = fI10;
        fArr[10] = fI11;
        fArr[11] = fI12;
        fArr[12] = fI13;
        fArr[13] = fI14;
        fArr[14] = fI15;
        fArr[15] = fI16;
    }

    public static final boolean g(Object obj) {
        if (obj instanceof c0.n2) {
            c0.n2 n2Var = (c0.n2) obj;
            c0.o2 o2Var = n2Var.f2566s;
            if (o2Var != c0.k1.f2529a && o2Var != c0.v2.f2645a && o2Var != c0.c2.f2427a) {
                return false;
            }
            Object value = n2Var.getValue();
            if (value == null) {
                return true;
            }
            return g(value);
        }
        if ((obj instanceof y6.a) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = f1023s;
        for (int i9 = 0; i9 < 7; i9++) {
            if (clsArr[i9].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static final float i(float[] fArr, int i9, float[] fArr2, int i10) {
        int i11 = i9 * 4;
        return (fArr[i11 + 3] * fArr2[12 + i10]) + (fArr[i11 + 2] * fArr2[8 + i10]) + (fArr[i11 + 1] * fArr2[4 + i10]) + (fArr[i11] * fArr2[i10]);
    }

    public static final c2 k(int i9, ArrayList arrayList) {
        v4.d.m(arrayList, "<this>");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((c2) arrayList.get(i10)).f935s == i9) {
                return (c2) arrayList.get(i10);
            }
        }
        return null;
    }

    public static final g1.i0 l(g1.i0 i0Var, t tVar) {
        do {
            i0Var = i0Var.k();
            if (i0Var == null) {
                return null;
            }
        } while (!((Boolean) tVar.invoke(i0Var)).booleanValue());
        return i0Var;
    }

    public static final void o(Region region, i1.k kVar, LinkedHashMap linkedHashMap, i1.k kVar2) {
        g1.i0 i0Var;
        g1.i0 i0Var2 = kVar2.f5182c;
        boolean z = (i0Var2.K && i0Var2.u()) ? false : true;
        boolean zIsEmpty = region.isEmpty();
        int i9 = kVar.f5186g;
        int i10 = kVar2.f5186g;
        if (!zIsEmpty || i10 == i9) {
            if (!z || kVar2.f5183d) {
                Rect rect = new Rect(i8.d.X(kVar2.i().f7789a), i8.d.X(kVar2.i().f7790b), i8.d.X(kVar2.i().f7791c), i8.d.X(kVar2.i().f7792d));
                Region region2 = new Region();
                region2.set(rect);
                if (i10 == i9) {
                    i10 = -1;
                }
                if (region2.op(region, region2, Region.Op.INTERSECT)) {
                    Integer numValueOf = Integer.valueOf(i10);
                    Rect bounds = region2.getBounds();
                    v4.d.l(bounds, "region.bounds");
                    linkedHashMap.put(numValueOf, new d2(kVar2, bounds));
                    List listF = kVar2.f(false, true);
                    for (int size = listF.size() - 1; -1 < size; size--) {
                        o(region, kVar, linkedHashMap, (i1.k) listF.get(size));
                    }
                    region.op(rect, region, Region.Op.REVERSE_DIFFERENCE);
                    return;
                }
                if (kVar2.f5183d) {
                    i1.k kVarH = kVar2.h();
                    r0.d dVar = (kVarH == null || (i0Var = kVarH.f5182c) == null || !i0Var.K) ? new r0.d(0.0f, 0.0f, 10.0f, 10.0f) : kVarH.d();
                    linkedHashMap.put(Integer.valueOf(i10), new d2(kVar2, new Rect(i8.d.X(dVar.f7789a), i8.d.X(dVar.f7790b), i8.d.X(dVar.f7791c), i8.d.X(dVar.f7792d))));
                } else if (i10 == -1) {
                    Integer numValueOf2 = Integer.valueOf(i10);
                    Rect bounds2 = region2.getBounds();
                    v4.d.l(bounds2, "region.bounds");
                    linkedHashMap.put(numValueOf2, new d2(kVar2, bounds2));
                }
            }
        }
    }

    public static final boolean p(float[] fArr, float[] fArr2) {
        v4.d.m(fArr, "$this$invertTo");
        v4.d.m(fArr2, "other");
        float f9 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        float f12 = fArr[3];
        float f13 = fArr[4];
        float f14 = fArr[5];
        float f15 = fArr[6];
        float f16 = fArr[7];
        float f17 = fArr[8];
        float f18 = fArr[9];
        float f19 = fArr[10];
        float f20 = fArr[11];
        float f21 = fArr[12];
        float f22 = fArr[13];
        float f23 = fArr[14];
        float f24 = fArr[15];
        float f25 = (f9 * f14) - (f10 * f13);
        float f26 = (f9 * f15) - (f11 * f13);
        float f27 = (f9 * f16) - (f12 * f13);
        float f28 = (f10 * f15) - (f11 * f14);
        float f29 = (f10 * f16) - (f12 * f14);
        float f30 = (f11 * f16) - (f12 * f15);
        float f31 = (f17 * f22) - (f18 * f21);
        float f32 = (f17 * f23) - (f19 * f21);
        float f33 = (f17 * f24) - (f20 * f21);
        float f34 = (f18 * f23) - (f19 * f22);
        float f35 = (f18 * f24) - (f20 * f22);
        float f36 = (f19 * f24) - (f20 * f23);
        float f37 = (f30 * f31) + (((f28 * f33) + ((f27 * f34) + ((f25 * f36) - (f26 * f35)))) - (f29 * f32));
        if (f37 == 0.0f) {
            return false;
        }
        float f38 = 1.0f / f37;
        fArr2[0] = ((f16 * f34) + ((f14 * f36) - (f15 * f35))) * f38;
        fArr2[1] = (((f11 * f35) + ((-f10) * f36)) - (f12 * f34)) * f38;
        fArr2[2] = ((f24 * f28) + ((f22 * f30) - (f23 * f29))) * f38;
        fArr2[3] = (((f19 * f29) + ((-f18) * f30)) - (f20 * f28)) * f38;
        float f39 = -f13;
        fArr2[4] = (((f15 * f33) + (f39 * f36)) - (f16 * f32)) * f38;
        fArr2[5] = ((f12 * f32) + ((f36 * f9) - (f11 * f33))) * f38;
        float f40 = -f21;
        fArr2[6] = (((f23 * f27) + (f40 * f30)) - (f24 * f26)) * f38;
        fArr2[7] = ((f20 * f26) + ((f30 * f17) - (f19 * f27))) * f38;
        fArr2[8] = ((f16 * f31) + ((f13 * f35) - (f14 * f33))) * f38;
        fArr2[9] = (((f33 * f10) + ((-f9) * f35)) - (f12 * f31)) * f38;
        fArr2[10] = ((f24 * f25) + ((f21 * f29) - (f22 * f27))) * f38;
        fArr2[11] = (((f27 * f18) + ((-f17) * f29)) - (f20 * f25)) * f38;
        fArr2[12] = (((f14 * f32) + (f39 * f34)) - (f15 * f31)) * f38;
        fArr2[13] = ((f11 * f31) + ((f9 * f34) - (f10 * f32))) * f38;
        fArr2[14] = (((f22 * f26) + (f40 * f28)) - (f23 * f25)) * f38;
        fArr2[15] = ((f19 * f25) + ((f17 * f28) - (f18 * f26))) * f38;
        return true;
    }

    public static final boolean r(float f9, float f10, float f11, float f12, long j5) {
        float f13 = f9 - f11;
        float f14 = f10 - f12;
        float fB = r0.a.b(j5);
        float fC = r0.a.c(j5);
        return ((f14 * f14) / (fC * fC)) + ((f13 * f13) / (fB * fB)) <= 1.0f;
    }

    public static final String s(Object obj) {
        v4.d.m(obj, "obj");
        String name = obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName();
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append('@');
        String str = String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
        v4.d.l(str, "format(format, *args)");
        sb.append(str);
        return sb.toString();
    }
}
