package q;

import android.os.Bundle;
import c0.c2;
import c0.n2;
import c0.o2;
import c0.s2;
import c0.v2;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7106s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7107t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7108u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f7109v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f7110w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(j7.o oVar, k3.a0 a0Var, k3.w wVar, Bundle bundle) {
        super(1);
        this.f7106s = 3;
        this.f7110w = oVar;
        this.f7107t = a0Var;
        this.f7108u = wVar;
        this.f7109v = bundle;
    }

    public final void a(k kVar) {
        int i9 = this.f7106s;
        Object obj = this.f7110w;
        Object obj2 = this.f7109v;
        Object obj3 = this.f7108u;
        Object obj4 = this.f7107t;
        switch (i9) {
            case 0:
                v4.d.m(kVar, "$this$animate");
                c cVar = (c) obj4;
                i8.d.a0(kVar, cVar.f7127c);
                c0.m1 m1Var = kVar.f7217e;
                Object objA = c.a(cVar, m1Var.getValue());
                if (!v4.d.c(objA, m1Var.getValue())) {
                    cVar.f7127c.f7243t.a(objA);
                    ((m) obj3).f7243t.a(objA);
                    i7.c cVar2 = (i7.c) obj2;
                    if (cVar2 != null) {
                        cVar2.invoke(cVar);
                    }
                    kVar.f7221i.a(Boolean.FALSE);
                    kVar.f7216d.invoke();
                    ((j7.o) obj).f5711s = true;
                } else {
                    i7.c cVar3 = (i7.c) obj2;
                    if (cVar3 != null) {
                        cVar3.invoke(cVar);
                    }
                }
                break;
            default:
                v4.d.m(kVar, "$this$animateDecay");
                c0.m1 m1Var2 = kVar.f7217e;
                j7.p pVar = (j7.p) obj4;
                float fFloatValue = ((Number) m1Var2.getValue()).floatValue() - pVar.f5712s;
                float fA = ((s.d1) obj3).a(fFloatValue);
                pVar.f5712s = ((Number) m1Var2.getValue()).floatValue();
                ((j7.p) obj2).f5712s = ((Number) kVar.f7213a.f7188b.invoke(kVar.f7218f)).floatValue();
                if (Math.abs(fFloatValue - fA) > 0.5f) {
                    kVar.f7221i.a(Boolean.FALSE);
                    kVar.f7216d.invoke();
                }
                ((s.h) obj).getClass();
                break;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        StringBuilder sb;
        String str;
        String string;
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f7106s;
        Object obj2 = this.f7109v;
        Object obj3 = this.f7108u;
        Object obj4 = this.f7107t;
        Object obj5 = this.f7110w;
        switch (i9) {
            case 0:
                a((k) obj);
                return lVar;
            case 1:
                a((k) obj);
                return lVar;
            case 2:
                v4.d.m((c0.w0) obj, "$this$DisposableEffect");
                k0.d dVar = (k0.d) obj4;
                k0.c cVar = new k0.c((s2) obj2, (s2) obj5, dVar);
                Object objInvoke = cVar.invoke();
                if (objInvoke == null || dVar.a(objInvoke)) {
                    return new k0.a(dVar.d((String) obj3, cVar));
                }
                if (objInvoke instanceof n2) {
                    n2 n2Var = (n2) objInvoke;
                    c0.k1 k1Var = c0.k1.f2529a;
                    o2 o2Var = n2Var.f2566s;
                    if (o2Var == k1Var || o2Var == v2.f2645a || o2Var == c2.f2427a) {
                        sb = new StringBuilder("MutableState containing ");
                        sb.append(n2Var.getValue());
                        str = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                    } else {
                        string = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                    }
                    throw new IllegalArgumentException(string);
                }
                sb = new StringBuilder();
                sb.append(objInvoke);
                str = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
                sb.append(str);
                string = sb.toString();
                throw new IllegalArgumentException(string);
            default:
                k3.k kVar = (k3.k) obj;
                v4.d.m(kVar, "it");
                ((j7.o) obj5).f5711s = true;
                ((k3.a0) obj4).a((k3.w) obj3, (Bundle) obj2, kVar, z6.q.f11103s);
                return lVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, int i9) {
        super(1);
        this.f7106s = i9;
        this.f7107t = obj;
        this.f7108u = obj2;
        this.f7109v = obj3;
        this.f7110w = obj4;
    }
}
