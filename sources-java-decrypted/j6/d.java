package j6;

import a8.v;
import android.graphics.drawable.Drawable;
import c0.l2;
import c0.y1;
import h8.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import l0.h;
import l0.i;
import l0.i0;
import l0.n;
import l0.o;
import z6.k;
import z6.q;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e0, r1.e, x0.a {
    public d() {
        new o1.b();
        o1.c cVar = new o1.c();
        cVar.f6829a = o1.a.f6821a;
        cVar.f6830b = o1.a.f6822b;
        cVar.f6831c = 0;
    }

    public static final List c(l2 l2Var, int i9, l2 l2Var2, boolean z, boolean z8) {
        List list;
        boolean zA;
        int iQ = l2Var.q(i9);
        int i10 = i9 + iQ;
        int iG = l2Var.g(l2Var.f2538b, l2Var.p(i9));
        int iG2 = l2Var.g(l2Var.f2538b, l2Var.p(i10));
        int i11 = iG2 - iG;
        boolean z9 = i9 >= 0 && (l2Var.f2538b[(l2Var.p(i9) * 5) + 1] & 201326592) != 0;
        l2Var2.s(iQ);
        l2Var2.t(i11, l2Var2.f2554r);
        if (l2Var.f2541e < i10) {
            l2Var.w(i10);
        }
        if (l2Var.f2546j < iG2) {
            l2Var.x(iG2, i10);
        }
        int[] iArr = l2Var2.f2538b;
        int i12 = l2Var2.f2554r;
        int i13 = i12 * 5;
        k.C(i13, i9 * 5, i10 * 5, l2Var.f2538b, iArr);
        Object[] objArr = l2Var2.f2539c;
        int i14 = l2Var2.f2544h;
        k.D(i14, iG, iG2, l2Var.f2539c, objArr);
        int i15 = l2Var2.f2555s;
        iArr[i13 + 2] = i15;
        int i16 = i12 - i9;
        int i17 = i12 + iQ;
        int iG3 = i14 - l2Var2.g(iArr, i12);
        int i18 = l2Var2.f2548l;
        int i19 = l2Var2.f2547k;
        int length = objArr.length;
        int i20 = i18;
        boolean z10 = z9;
        int i21 = i12;
        while (i21 < i17) {
            if (i21 != i12) {
                int i22 = (i21 * 5) + 2;
                iArr[i22] = iArr[i22] + i16;
            }
            int i23 = i14;
            iArr[(i21 * 5) + 4] = l2.i(l2Var2.g(iArr, i21) + iG3, i20 < i21 ? 0 : l2Var2.f2546j, i19, length);
            if (i21 == i20) {
                i20++;
            }
            i21++;
            i17 = i17;
            i14 = i23;
        }
        int i24 = i14;
        int i25 = i17;
        l2Var2.f2548l = i20;
        int iJ = c0.e0.j(l2Var.f2540d, i9, l2Var.o());
        int iJ2 = c0.e0.j(l2Var.f2540d, i10, l2Var.o());
        if (iJ < iJ2) {
            ArrayList arrayList = l2Var.f2540d;
            ArrayList arrayList2 = new ArrayList(iJ2 - iJ);
            for (int i26 = iJ; i26 < iJ2; i26++) {
                Object obj = arrayList.get(i26);
                v4.d.l(obj, "sourceAnchors[anchorIndex]");
                c0.d dVar = (c0.d) obj;
                dVar.f2428a += i16;
                arrayList2.add(dVar);
            }
            l2Var2.f2540d.addAll(c0.e0.j(l2Var2.f2540d, l2Var2.f2554r, l2Var2.o()), arrayList2);
            arrayList.subList(iJ, iJ2).clear();
            list = arrayList2;
        } else {
            list = q.f11103s;
        }
        int iY = l2Var.y(l2Var.f2538b, i9);
        if (z) {
            boolean z11 = iY >= 0;
            if (z11) {
                l2Var.I();
                l2Var.a(iY - l2Var.f2554r);
                l2Var.I();
            }
            l2Var.a(i9 - l2Var.f2554r);
            zA = l2Var.A();
            if (z11) {
                l2Var.F();
                l2Var.j();
                l2Var.F();
                l2Var.j();
            }
        } else {
            boolean zB = l2Var.B(i9, iQ);
            l2Var.C(iG, i11, i9 - 1);
            zA = zB;
        }
        if (!(!zA)) {
            c0.e0.q("Unexpectedly removed anchors".toString());
            throw null;
        }
        l2Var2.f2550n += c0.e0.i(iArr, i12) ? 1 : c0.e0.k(iArr, i12);
        if (z8) {
            l2Var2.f2554r = i25;
            l2Var2.f2544h = i24 + i11;
        }
        if (z10) {
            l2Var2.M(i15);
        }
        return list;
    }

    public static ArrayList d(List list) {
        v4.d.m(list, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((v) obj) != v.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(r7.e.y0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((v) it.next()).f495s);
        }
        return arrayList2;
    }

    public static byte[] e(List list) {
        v4.d.m(list, "protocols");
        m8.e eVar = new m8.e();
        for (String str : d(list)) {
            eVar.H(str.length());
            eVar.M(str);
        }
        return eVar.f(eVar.f6562t);
    }

    public static g0.c f() {
        g0.c cVar = g0.c.f4432u;
        v4.d.k(cVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        return cVar;
    }

    public static boolean g() {
        return v4.d.c("Dalvik", System.getProperty("java.vm.name"));
    }

    public static Object h(i7.c cVar, i7.a aVar) {
        i i0Var;
        v4.d.m(aVar, "block");
        if (cVar == null) {
            return aVar.invoke();
        }
        i iVar = (i) o.f6210a.s();
        if (iVar == null || (iVar instanceof l0.c)) {
            i0Var = new i0(iVar instanceof l0.c ? (l0.c) iVar : null, cVar, null, true, false);
        } else {
            if (cVar == null) {
                return aVar.invoke();
            }
            i0Var = iVar.r(cVar);
        }
        try {
            i iVarI = i0Var.i();
            try {
                Object objInvoke = aVar.invoke();
                i.o(iVarI);
                i0Var.c();
                return objInvoke;
            } catch (Throwable th) {
                i.o(iVarI);
                throw th;
            }
        } catch (Throwable th2) {
            i0Var.c();
            throw th2;
        }
    }

    public static h i(y1 y1Var) {
        g4.b bVar = o.f6210a;
        o.f(n.f6208u);
        synchronized (o.f6211b) {
            o.f6215f.add(y1Var);
        }
        return new h(y1Var, 0);
    }

    @Override // r1.e
    public r1.d a() {
        Locale locale = Locale.getDefault();
        v4.d.l(locale, "getDefault()");
        return new r1.d(v4.d.T(new r1.c(new r1.a(locale))));
    }

    @Override // r1.e
    public r1.a b(String str) {
        v4.d.m(str, "languageTag");
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        v4.d.l(localeForLanguageTag, "forLanguageTag(languageTag)");
        return new r1.a(localeForLanguageTag);
    }

    public void j(g4.b bVar, float f9) {
        n.b bVar2 = (n.b) ((Drawable) bVar.f4640t);
        Object obj = bVar.f4641u;
        boolean useCompatPadding = ((n.a) obj).getUseCompatPadding();
        boolean zV = bVar.v();
        if (f9 != bVar2.f6613e || bVar2.f6614f != useCompatPadding || bVar2.f6615g != zV) {
            bVar2.f6613e = f9;
            bVar2.f6614f = useCompatPadding;
            bVar2.f6615g = zV;
            bVar2.b(null);
            bVar2.invalidateSelf();
        }
        if (!((n.a) obj).getUseCompatPadding()) {
            bVar.C(0, 0, 0, 0);
            return;
        }
        n.b bVar3 = (n.b) ((Drawable) bVar.f4640t);
        float f10 = bVar3.f6613e;
        float f11 = bVar3.f6609a;
        int iCeil = (int) Math.ceil(n.c.a(f10, f11, bVar.v()));
        int iCeil2 = (int) Math.ceil(n.c.b(f10, f11, bVar.v()));
        bVar.C(iCeil, iCeil2, iCeil, iCeil2);
    }
}
