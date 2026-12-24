package r;

import android.graphics.Typeface;
import android.text.Spannable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7686s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7687t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7688u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(Object obj, int i9, Object obj2) {
        super(3);
        this.f7686s = i9;
        this.f7687t = obj;
        this.f7688u = obj2;
    }

    public final n0.o a(n0.o oVar, c0.m mVar) {
        s5.e eVar = c0.l.f2533s;
        int i9 = this.f7686s;
        Object obj = this.f7688u;
        Object obj2 = this.f7687t;
        switch (i9) {
            case 0:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var = (c0.d0) mVar;
                d0Var.U(-353972293);
                n1 n1Var = (n1) obj2;
                if (n1Var == null) {
                    n1Var = w1.f7750a;
                }
                o1 o1VarA = n1Var.a((t.l) obj, d0Var);
                d0Var.U(1157296644);
                boolean zE = d0Var.e(o1VarA);
                Object objA = d0Var.A();
                if (zE || objA == eVar) {
                    objA = new r1(o1VarA);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                r1 r1Var = (r1) objA;
                d0Var.q(false);
                return r1Var;
            case 5:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var2 = (c0.d0) mVar;
                d0Var2.U(410346167);
                d0Var2.U(773894976);
                d0Var2.U(-492369756);
                Object objA2 = d0Var2.A();
                if (objA2 == eVar) {
                    c0.m0 m0Var = new c0.m0(c0.e0.t(d0Var2));
                    d0Var2.e0(m0Var);
                    objA2 = m0Var;
                }
                d0Var2.q(false);
                s7.y yVar = ((c0.m0) objA2).f2558a;
                d0Var2.q(false);
                a1.d dVar = (a1.d) obj2;
                d0Var2.U(100475956);
                if (dVar == null) {
                    d0Var2.U(-492369756);
                    Object objA3 = d0Var2.A();
                    if (objA3 == eVar) {
                        objA3 = new a1.d();
                        d0Var2.e0(objA3);
                    }
                    d0Var2.q(false);
                    dVar = (a1.d) objA3;
                }
                d0Var2.q(false);
                a1.a aVar = (a1.a) obj;
                d0Var2.U(1618982084);
                boolean zE2 = d0Var2.e(aVar) | d0Var2.e(dVar) | d0Var2.e(yVar);
                Object objA4 = d0Var2.A();
                if (zE2 || objA4 == eVar) {
                    dVar.f119b = yVar;
                    objA4 = new a1.g(dVar, aVar);
                    d0Var2.e0(objA4);
                }
                d0Var2.q(false);
                a1.g gVar = (a1.g) objA4;
                d0Var2.q(false);
                return gVar;
            default:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var3 = (c0.d0) mVar;
                d0Var3.U(664422852);
                w1.b bVar = (w1.b) d0Var3.k(androidx.compose.ui.platform.f1.f973e);
                androidx.compose.ui.platform.h2 h2Var = (androidx.compose.ui.platform.h2) d0Var3.k(androidx.compose.ui.platform.f1.f984p);
                d0Var3.U(1157296644);
                boolean zE3 = d0Var3.e(bVar);
                Object objA5 = d0Var3.A();
                if (zE3 || objA5 == eVar) {
                    objA5 = new b1.d0(h2Var, bVar);
                    d0Var3.e0(objA5);
                }
                d0Var3.q(false);
                Object[] objArr = (Object[]) obj2;
                i7.e eVar2 = (i7.e) obj;
                b1.d0 d0Var4 = (b1.d0) objA5;
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(d0Var4);
                if (objArr != null && objArr.length > 0) {
                    arrayList.ensureCapacity(arrayList.size() + objArr.length);
                    Collections.addAll(arrayList, objArr);
                }
                Object[] array = arrayList.toArray(new Object[arrayList.size()]);
                b1.g0 g0Var = new b1.g0(d0Var4, eVar2, null);
                v4.d.m(array, "keys");
                d0Var3.U(-139560008);
                c7.j jVarF = d0Var3.f2430b.f();
                Object[] objArrCopyOf = Arrays.copyOf(array, array.length);
                d0Var3.U(-568225417);
                boolean zE4 = false;
                for (Object obj3 : objArrCopyOf) {
                    zE4 |= d0Var3.e(obj3);
                }
                Object objA6 = d0Var3.A();
                if (zE4 || objA6 == eVar) {
                    d0Var3.e0(new c0.f1(jVarF, g0Var));
                }
                d0Var3.q(false);
                d0Var3.q(false);
                d0Var3.q(false);
                return d0Var4;
        }
    }

    public final void b(c0.e eVar, c0.l2 l2Var, c0.i0 i0Var) {
        int i9 = this.f7686s;
        Object obj = this.f7688u;
        Object obj2 = this.f7687t;
        switch (i9) {
            case 1:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "<anonymous parameter 1>");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                ((i7.c) obj2).invoke(((c0.d0) obj).f2435g);
                return;
            case 2:
                v4.d.m(eVar, "applier");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                j7.q qVar = (j7.q) obj2;
                int iC = l2Var.c((c0.d) obj);
                c0.e0.E(l2Var.f2554r < iC);
                c0.d0.z(l2Var, eVar, iC);
                int i10 = l2Var.f2554r;
                int iY = l2Var.f2555s;
                while (iY >= 0 && !c0.e0.i(l2Var.f2538b, l2Var.p(iY))) {
                    iY = l2Var.y(l2Var.f2538b, iY);
                }
                int iQ = iY + 1;
                int iE = 0;
                while (iQ < i10) {
                    if (l2Var.r(i10, iQ)) {
                        if (c0.e0.i(l2Var.f2538b, l2Var.p(iQ))) {
                            iE = 0;
                        }
                        iQ++;
                    } else {
                        iE += c0.e0.i(l2Var.f2538b, l2Var.p(iQ)) ? 1 : c0.e0.k(l2Var.f2538b, l2Var.p(iQ));
                        iQ += l2Var.q(iQ);
                    }
                }
                while (true) {
                    int i11 = l2Var.f2554r;
                    if (i11 >= iC) {
                        c0.e0.E(i11 == iC);
                        qVar.f5713s = iE;
                        return;
                    } else if (l2Var.r(iC, i11)) {
                        int i12 = l2Var.f2554r;
                        if (i12 < l2Var.f2543g && c0.e0.i(l2Var.f2538b, l2Var.p(i12))) {
                            int iP = l2Var.p(l2Var.f2554r);
                            eVar.c(c0.e0.i(l2Var.f2538b, iP) ? l2Var.f2539c[l2Var.h(l2Var.g(l2Var.f2538b, iP))] : null);
                            iE = 0;
                        }
                        l2Var.I();
                    } else {
                        iE += l2Var.E();
                    }
                }
                break;
            case 3:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                l2Var.e();
                c0.i2 i2Var = (c0.i2) obj2;
                c0.d dVar = (c0.d) obj;
                dVar.getClass();
                v4.d.m(i2Var, "slots");
                l2Var.v(i2Var, i2Var.b(dVar));
                l2Var.k();
                return;
            default:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                a2.a.v(obj);
                ((c0.d0) obj2).getClass();
                c0.l2 l2VarG = new c0.i2().g();
                try {
                    l2VarG.e();
                    throw null;
                } catch (Throwable th) {
                    l2VarG.f();
                    throw th;
                }
        }
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f7686s) {
            case 0:
                ((Number) obj3).intValue();
                return a((n0.o) obj, (c0.m) obj2);
            case 1:
                b((c0.e) obj, (c0.l2) obj2, (c0.i0) obj3);
                return lVar;
            case 2:
                b((c0.e) obj, (c0.l2) obj2, (c0.i0) obj3);
                return lVar;
            case 3:
                b((c0.e) obj, (c0.l2) obj2, (c0.i0) obj3);
                return lVar;
            case 4:
            default:
                k1.t tVar = (k1.t) obj;
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                v4.d.m(tVar, "spanStyle");
                Spannable spannable = (Spannable) this.f7687t;
                i7.g gVar = (i7.g) this.f7688u;
                p1.l lVar2 = tVar.f5854c;
                if (lVar2 == null) {
                    lVar2 = p1.l.f7031u;
                }
                p1.j jVar = tVar.f5855d;
                p1.j jVar2 = new p1.j(jVar != null ? jVar.f7028a : 0);
                p1.k kVar = tVar.f5856e;
                spannable.setSpan(new n1.m((Typeface) gVar.z(tVar.f5857f, lVar2, jVar2, new p1.k(kVar != null ? kVar.f7029a : 1))), iIntValue, iIntValue2, 33);
                return lVar;
            case 5:
                ((Number) obj3).intValue();
                return a((n0.o) obj, (c0.m) obj2);
            case 6:
                ((Number) obj3).intValue();
                return a((n0.o) obj, (c0.m) obj2);
        }
    }
}
