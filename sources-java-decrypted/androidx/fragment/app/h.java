package androidx.fragment.app;

import android.transition.Transition;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d.z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1361e;

    /* JADX WARN: Code duplicated, block: B:15:0x0022  */
    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    public h(e1 e1Var, n2.d dVar, boolean z, boolean z8) {
        Object obj;
        super(e1Var, dVar);
        int i9 = e1Var.f1335a;
        Object obj2 = null;
        r rVar = e1Var.f1337c;
        if (i9 == 2) {
            if (z) {
                p pVar = rVar.f1448a0;
                if (pVar == null || (obj = pVar.f1436j) == r.f1447l0) {
                }
                this.f1359c = obj;
                if (z) {
                    p pVar2 = rVar.f1448a0;
                } else {
                    p pVar3 = rVar.f1448a0;
                }
            } else {
                rVar.getClass();
            }
            Object obj3 = null;
            this.f1359c = obj3;
            if (z) {
                p pVar4 = rVar.f1448a0;
            } else {
                p pVar5 = rVar.f1448a0;
            }
        } else {
            if (z) {
                p pVar6 = rVar.f1448a0;
                if (pVar6 == null || (obj = pVar6.f1435i) == r.f1447l0) {
                }
                this.f1359c = obj;
            } else {
                rVar.getClass();
            }
            Object obj4 = null;
            this.f1359c = obj4;
        }
        this.f1360d = true;
        if (z8) {
            if (z) {
                p pVar7 = rVar.f1448a0;
                if (pVar7 != null && (obj = pVar7.f1437k) != r.f1447l0) {
                    obj2 = obj;
                }
            } else {
                rVar.getClass();
            }
        }
        this.f1361e = obj2;
    }

    public final a1 h(Object obj) {
        if (obj == null) {
            return null;
        }
        y0 y0Var = t0.f1482a;
        if (obj instanceof Transition) {
            return y0Var;
        }
        a1 a1Var = t0.f1483b;
        if (a1Var != null && a1Var.e(obj)) {
            return a1Var;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + ((e1) this.f3787a).f1337c + " is not a valid framework Transition or AndroidX Transition");
    }
}
