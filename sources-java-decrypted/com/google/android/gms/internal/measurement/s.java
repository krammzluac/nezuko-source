package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3134b;

    public s(int i9) {
        this.f3134b = i9;
        switch (i9) {
            case 1:
                ArrayList arrayList = this.f3162a;
                arrayList.add(f0.O);
                arrayList.add(f0.f2836b0);
                arrayList.add(f0.f2837c0);
                arrayList.add(f0.f2838d0);
                arrayList.add(f0.f2839e0);
                arrayList.add(f0.f2841g0);
                arrayList.add(f0.f2842h0);
                arrayList.add(f0.f2847m0);
                break;
            case 2:
                ArrayList arrayList2 = this.f3162a;
                arrayList2.add(f0.f2858v);
                arrayList2.add(f0.E);
                arrayList2.add(f0.F);
                arrayList2.add(f0.G);
                arrayList2.add(f0.L);
                arrayList2.add(f0.I);
                arrayList2.add(f0.M);
                arrayList2.add(f0.Q);
                arrayList2.add(f0.f2840f0);
                arrayList2.add(f0.f2852r0);
                arrayList2.add(f0.f2857u0);
                arrayList2.add(f0.f2863x0);
                arrayList2.add(f0.f2865y0);
                break;
            case 3:
                ArrayList arrayList3 = this.f3162a;
                arrayList3.add(f0.f2856u);
                arrayList3.add(f0.f2846l0);
                arrayList3.add(f0.f2849o0);
                break;
            case 4:
                ArrayList arrayList4 = this.f3162a;
                arrayList4.add(f0.R);
                arrayList4.add(f0.S);
                arrayList4.add(f0.T);
                arrayList4.add(f0.U);
                arrayList4.add(f0.V);
                arrayList4.add(f0.W);
                arrayList4.add(f0.X);
                arrayList4.add(f0.C0);
                break;
            case 5:
                ArrayList arrayList5 = this.f3162a;
                arrayList5.add(f0.f2854t);
                arrayList5.add(f0.N);
                arrayList5.add(f0.f2843i0);
                arrayList5.add(f0.f2844j0);
                arrayList5.add(f0.f2845k0);
                arrayList5.add(f0.f2850p0);
                arrayList5.add(f0.f2851q0);
                arrayList5.add(f0.f2853s0);
                arrayList5.add(f0.f2855t0);
                arrayList5.add(f0.f2861w0);
                break;
            case 6:
                break;
            case 7:
                ArrayList arrayList6 = this.f3162a;
                arrayList6.add(f0.f2860w);
                arrayList6.add(f0.H);
                arrayList6.add(f0.J);
                arrayList6.add(f0.K);
                arrayList6.add(f0.P);
                arrayList6.add(f0.Y);
                arrayList6.add(f0.Z);
                arrayList6.add(f0.f2835a0);
                arrayList6.add(f0.f2848n0);
                arrayList6.add(f0.f2859v0);
                arrayList6.add(f0.f2866z0);
                arrayList6.add(f0.A0);
                arrayList6.add(f0.B0);
                break;
            default:
                ArrayList arrayList7 = this.f3162a;
                arrayList7.add(f0.f2862x);
                arrayList7.add(f0.f2864y);
                arrayList7.add(f0.z);
                arrayList7.add(f0.A);
                arrayList7.add(f0.B);
                arrayList7.add(f0.C);
                arrayList7.add(f0.D);
                break;
        }
    }

    public static n b(c0 c0Var, Iterator it, n nVar) {
        if (it != null) {
            while (it.hasNext()) {
                n nVarT = c0Var.a((n) it.next()).t((e) nVar);
                if (nVarT instanceof h) {
                    h hVar = (h) nVarT;
                    if ("break".equals(hVar.f2908t)) {
                        return n.f3039c;
                    }
                    if ("return".equals(hVar.f2908t)) {
                        return hVar;
                    }
                }
            }
        }
        return n.f3039c;
    }

    public static o c(h.h hVar, ArrayList arrayList) {
        z5.D(f0.Q, 2, arrayList);
        n nVarU = hVar.u((n) arrayList.get(0));
        n nVarU2 = hVar.u((n) arrayList.get(1));
        if (!(nVarU2 instanceof e)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", nVarU2.getClass().getCanonicalName()));
        }
        ArrayList arrayListX = ((e) nVarU2).x();
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            arrayList2 = arrayList.subList(2, arrayList.size());
        }
        return new o(nVarU.f(), arrayListX, arrayList2, hVar);
    }

    public static boolean d(n nVar, n nVar2) {
        n gVar;
        n gVar2;
        while (!nVar.getClass().equals(nVar2.getClass())) {
            if (((nVar instanceof t) || (nVar instanceof l)) && ((nVar2 instanceof t) || (nVar2 instanceof l))) {
                return true;
            }
            boolean z = nVar instanceof g;
            if (z && (nVar2 instanceof p)) {
                gVar2 = new g(nVar2.i());
            } else {
                boolean z8 = nVar instanceof p;
                if (z8 && (nVar2 instanceof g)) {
                    gVar = new g(nVar.i());
                } else if (nVar instanceof f) {
                    gVar = new g(nVar.i());
                } else if (nVar2 instanceof f) {
                    gVar2 = new g(nVar2.i());
                } else if ((z8 || z) && (nVar2 instanceof i)) {
                    gVar2 = new p(nVar2.f());
                } else {
                    if (!(nVar instanceof i) || (!(nVar2 instanceof p) && !(nVar2 instanceof g))) {
                        return false;
                    }
                    gVar = new p(nVar.f());
                }
                nVar = gVar;
            }
            nVar2 = gVar2;
        }
        if ((nVar instanceof t) || (nVar instanceof l)) {
            return true;
        }
        if (nVar instanceof g) {
            return (Double.isNaN(nVar.i().doubleValue()) || Double.isNaN(nVar2.i().doubleValue()) || nVar.i().doubleValue() != nVar2.i().doubleValue()) ? false : true;
        }
        if (nVar instanceof p) {
            return nVar.f().equals(nVar2.f());
        }
        if (nVar instanceof f) {
            return nVar.a().equals(nVar2.a());
        }
        return nVar == nVar2;
    }

    public static n e(c0 c0Var, n nVar, n nVar2) {
        if (nVar instanceof Iterable) {
            return b(c0Var, ((Iterable) nVar).iterator(), nVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    public static boolean f(n nVar, n nVar2) {
        if (nVar instanceof i) {
            nVar = new p(nVar.f());
        }
        if (nVar2 instanceof i) {
            nVar2 = new p(nVar2.f());
        }
        if ((nVar instanceof p) && (nVar2 instanceof p)) {
            return nVar.f().compareTo(nVar2.f()) < 0;
        }
        double dDoubleValue = nVar.i().doubleValue();
        double dDoubleValue2 = nVar2.i().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == -0.0d) || ((dDoubleValue == -0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static boolean g(n nVar, n nVar2) {
        if (nVar instanceof i) {
            nVar = new p(nVar.f());
        }
        if (nVar2 instanceof i) {
            nVar2 = new p(nVar2.f());
        }
        return (((nVar instanceof p) && (nVar2 instanceof p)) || !(Double.isNaN(nVar.i().doubleValue()) || Double.isNaN(nVar2.i().doubleValue()))) && !f(nVar2, nVar);
    }
}
