// [reconstructed] Original obfuscated name: k3.a0
// [reconstructed] Recovered name: androidx.navigation.NavController (confidence: Tinggi)
// [reconstructed] Evidence: string `NavController's back stack`, `You must call setGraph() before calling getGraph()`, `android-support-nav:controller:deepLinkIds`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.lifecycle.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import recovered.w4.FirebaseAnalyticsAndroidXDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class NavController {
    public final ArrayList A;
    public final y6.i B;
    public final v7.b0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f5917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f5918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f5919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Parcelable[] f5920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z6.j f5922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v7.p0 f5923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f5924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f5925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f5926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f5927l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.lifecycle.v f5928m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.activity.v f5929n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public r f5930o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f5931p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.lifecycle.o f5932q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m f5933r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.fragment.app.b0 f5934s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5935t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final o0 f5936u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinkedHashMap f5937v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f5938w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f5939x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LinkedHashMap f5940y;
    public int z;

    public NavController(Context context) {
        this.f5916a = context;
        for (Object obj : recovered.q7.KotlinSequencesSequencesKtBucket.y(context, b.f5942u)) {
            if (((Context) obj) instanceof Activity) {
                this.f5917b = (Activity) obj;
                this.f5922g = new z6.j();
                this.f5923h = v7.c0.b(z6.q.f11103s);
                this.f5924i = new LinkedHashMap();
                this.f5925j = new LinkedHashMap();
                this.f5926k = new LinkedHashMap();
                this.f5927l = new LinkedHashMap();
                this.f5931p = new CopyOnWriteArrayList();
                this.f5932q = androidx.lifecycle.o.f1574t;
                this.f5933r = new m(0, this);
                this.f5934s = new androidx.fragment.app.b0(this);
                this.f5935t = true;
                this.f5936u = new o0();
                this.f5937v = new LinkedHashMap();
                this.f5940y = new LinkedHashMap();
                o0 o0Var = this.f5936u;
                o0Var.a(new z(o0Var));
                this.f5936u.a(new c(this.f5916a));
                this.A = new ArrayList();
                this.B = recovered.v4.DiDalamnyaXLong.S(new r.j0(24, this));
                this.C = v7.c0.a(1, 0, 2);
            }
        }
        obj = null;
        this.f5917b = (Activity) obj;
        this.f5922g = new z6.j();
        this.f5923h = v7.c0.b(z6.q.f11103s);
        this.f5924i = new LinkedHashMap();
        this.f5925j = new LinkedHashMap();
        this.f5926k = new LinkedHashMap();
        this.f5927l = new LinkedHashMap();
        this.f5931p = new CopyOnWriteArrayList();
        this.f5932q = androidx.lifecycle.o.f1574t;
        this.f5933r = new m(0, this);
        this.f5934s = new androidx.fragment.app.b0(this);
        this.f5935t = true;
        this.f5936u = new o0();
        this.f5937v = new LinkedHashMap();
        this.f5940y = new LinkedHashMap();
        o0 o0Var2 = this.f5936u;
        o0Var2.a(new z(o0Var2));
        this.f5936u.a(new c(this.f5916a));
        this.A = new ArrayList();
        this.B = recovered.v4.DiDalamnyaXLong.S(new r.j0(24, this));
        this.C = v7.c0.a(1, 0, 2);
    }

    public static /* synthetic */ void k(a0 a0Var, k kVar) {
        a0Var.j(kVar, false, new z6.j());
    }

    public final void a(w wVar, Bundle bundle, k kVar, List list) {
        w wVar2;
        Object objPrevious;
        Object objPrevious2;
        w wVar3 = kVar.f5985t;
        boolean z = wVar3 instanceof e;
        z6.j jVar = this.f5922g;
        if (!z) {
            while (!jVar.isEmpty() && (((k) jVar.last()).f5985t instanceof e) && i(((k) jVar.last()).f5985t.z, true, false)) {
            }
        }
        z6.j<k> jVar2 = new z6.j();
        boolean z8 = wVar instanceof y;
        Context context = this.f5916a;
        Object obj = null;
        if (z8) {
            w wVar4 = wVar3;
            do {
                recovered.v4.DiDalamnyaXLong.j(wVar4);
                wVar4 = wVar4.f6062t;
                if (wVar4 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!recovered.v4.DiDalamnyaXLong.c(((k) objPrevious2).f5985t, wVar4));
                    k kVarI = (k) objPrevious2;
                    if (kVarI == null) {
                        kVarI = v1.s.i(context, wVar4, bundle, e(), this.f5930o);
                    }
                    jVar2.f(kVarI);
                    if ((!jVar.isEmpty()) && ((k) jVar.last()).f5985t == wVar4) {
                        k(this, (k) jVar.last());
                    }
                }
                if (wVar4 == null) {
                    break;
                }
            } while (wVar4 != wVar);
        }
        if (jVar2.isEmpty()) {
            wVar2 = wVar3;
        } else {
            if (jVar2.isEmpty()) {
                throw new NoSuchElementException("ArrayDeque is empty.");
            }
            wVar2 = ((k) jVar2.f11098t[jVar2.f11097s]).f5985t;
        }
        while (wVar2 != null && c(wVar2.z) == null) {
            wVar2 = wVar2.f6062t;
            if (wVar2 != null) {
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!recovered.v4.DiDalamnyaXLong.c(((k) objPrevious).f5985t, wVar2));
                k kVarI2 = (k) objPrevious;
                if (kVarI2 == null) {
                    kVarI2 = v1.s.i(context, wVar2, wVar2.d(bundle), e(), this.f5930o);
                }
                jVar2.f(kVarI2);
            }
        }
        if (!jVar2.isEmpty()) {
            wVar3 = ((k) jVar2.last()).f5985t;
        }
        while (!jVar.isEmpty() && (((k) jVar.last()).f5985t instanceof y) && ((y) ((k) jVar.last()).f5985t).o(wVar3.z, false) == null) {
            k(this, (k) jVar.last());
        }
        k kVar2 = (k) (jVar.isEmpty() ? null : jVar.f11098t[jVar.f11097s]);
        if (kVar2 == null) {
            kVar2 = (k) (jVar2.isEmpty() ? null : jVar2.f11098t[jVar2.f11097s]);
        }
        if (!recovered.v4.DiDalamnyaXLong.c(kVar2 != null ? kVar2.f5985t : null, this.f5918c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                w wVar5 = ((k) objPrevious3).f5985t;
                y yVar = this.f5918c;
                recovered.v4.DiDalamnyaXLong.j(yVar);
                if (recovered.v4.DiDalamnyaXLong.c(wVar5, yVar)) {
                    obj = objPrevious3;
                    break;
                }
            }
            k kVarI3 = (k) obj;
            if (kVarI3 == null) {
                y yVar2 = this.f5918c;
                recovered.v4.DiDalamnyaXLong.j(yVar2);
                y yVar3 = this.f5918c;
                recovered.v4.DiDalamnyaXLong.j(yVar3);
                kVarI3 = v1.s.i(context, yVar2, yVar3.d(bundle), e(), this.f5930o);
            }
            jVar2.f(kVarI3);
        }
        for (k kVar3 : jVar2) {
            Object obj2 = this.f5937v.get(this.f5936u.b(kVar3.f5985t.f6061s));
            if (obj2 == null) {
                throw new IllegalStateException(recovered.a2.StringBuilderConstraintLayoutCompose.q(new StringBuilder("NavigatorBackStack for "), wVar.f6061s, " should already be created").toString());
            }
            ((n) obj2).a(kVar3);
        }
        jVar.addAll(jVar2);
        jVar.g(kVar);
        for (k kVar4 : z6.o.N0(jVar2, kVar)) {
            y yVar4 = kVar4.f5985t.f6062t;
            if (yVar4 != null) {
                f(kVar4, d(yVar4.z));
            }
        }
    }

    public final boolean b() {
        z6.j jVar;
        while (true) {
            jVar = this.f5922g;
            if (jVar.isEmpty() || !(((k) jVar.last()).f5985t instanceof y)) {
                break;
            }
            k(this, (k) jVar.last());
        }
        k kVar = (k) jVar.p();
        ArrayList arrayList = this.A;
        if (kVar != null) {
            arrayList.add(kVar);
        }
        this.z++;
        p();
        int i9 = this.z - 1;
        this.z = i9;
        if (i9 == 0) {
            ArrayList<k> arrayListT0 = z6.o.T0(arrayList);
            arrayList.clear();
            for (k kVar2 : arrayListT0) {
                Iterator it = this.f5931p.iterator();
                if (it.hasNext()) {
                    recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
                    w wVar = kVar2.f5985t;
                    throw null;
                }
                this.C.b(kVar2);
            }
            this.f5923h.k(l());
        }
        return kVar != null;
    }

    public final w c(int i9) {
        w wVar;
        y yVar;
        y yVar2 = this.f5918c;
        if (yVar2 == null) {
            return null;
        }
        if (yVar2.z == i9) {
            return yVar2;
        }
        k kVar = (k) this.f5922g.p();
        if (kVar == null || (wVar = kVar.f5985t) == null) {
            wVar = this.f5918c;
            recovered.v4.DiDalamnyaXLong.j(wVar);
        }
        if (wVar.z == i9) {
            return wVar;
        }
        if (wVar instanceof y) {
            yVar = (y) wVar;
        } else {
            yVar = wVar.f6062t;
            recovered.v4.DiDalamnyaXLong.j(yVar);
        }
        return yVar.o(i9, true);
    }

    public final k d(int i9) {
        Object objPrevious;
        z6.j jVar = this.f5922g;
        ListIterator listIterator = jVar.listIterator(jVar.b());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((k) objPrevious).f5985t.z != i9);
        k kVar = (k) objPrevious;
        if (kVar != null) {
            return kVar;
        }
        StringBuilder sb = new StringBuilder("No destination with ID ");
        sb.append(i9);
        sb.append(" is on the NavController's back stack. The current destination is ");
        k kVar2 = (k) jVar.p();
        sb.append(kVar2 != null ? kVar2.f5985t : null);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final androidx.lifecycle.o e() {
        return this.f5928m == null ? androidx.lifecycle.o.f1575u : this.f5932q;
    }

    public final void f(k kVar, k kVar2) {
        this.f5924i.put(kVar, kVar2);
        LinkedHashMap linkedHashMap = this.f5925j;
        if (linkedHashMap.get(kVar2) == null) {
            linkedHashMap.put(kVar2, new AtomicInteger(0));
        }
        Object obj = linkedHashMap.get(kVar2);
        recovered.v4.DiDalamnyaXLong.j(obj);
        ((AtomicInteger) obj).incrementAndGet();
    }

    public final void g(int i9, Bundle bundle, c0 c0Var) {
        int i10;
        int i11;
        z6.j jVar = this.f5922g;
        w wVar = jVar.isEmpty() ? this.f5918c : ((k) jVar.last()).f5985t;
        if (wVar == null) {
            throw new IllegalStateException("no current navigation node");
        }
        f fVarF = wVar.f(i9);
        Bundle bundle2 = null;
        if (fVarF != null) {
            Bundle bundle3 = fVarF.f5971c;
            i10 = fVarF.f5969a;
            if (bundle3 != null) {
                bundle2 = new Bundle();
                bundle2.putAll(bundle3);
            }
        } else {
            i10 = i9;
        }
        if (bundle != null) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putAll(bundle);
        }
        if (i10 == 0 && (i11 = c0Var.f5955c) != -1) {
            if (i(i11, c0Var.f5956d, false)) {
                b();
                return;
            }
            return;
        }
        if (i10 == 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo".toString());
        }
        w wVarC = c(i10);
        if (wVarC != null) {
            h(wVarC, bundle2, c0Var);
            return;
        }
        int i12 = w.B;
        Context context = this.f5916a;
        String strM = v1.s.m(context, i10);
        if (fVarF == null) {
            throw new IllegalArgumentException("Navigation action/destination " + strM + " cannot be found from the current destination " + wVar);
        }
        throw new IllegalArgumentException(("Navigation destination " + strM + " referenced from action " + v1.s.m(context, i9) + " cannot be found from the current destination " + wVar).toString());
    }

    /* JADX WARN: Code duplicated, block: B:55:0x015a A[LOOP:1: B:53:0x0154->B:55:0x015a, LOOP_END] */
    public final void h(w wVar, Bundle bundle, c0 c0Var) {
        w wVar2;
        boolean z;
        boolean z8;
        Iterator it;
        int i9;
        LinkedHashMap linkedHashMap = this.f5937v;
        Iterator it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            ((n) it2.next()).f6012d = true;
        }
        j7.o oVar = new j7.o();
        boolean zI = (c0Var == null || (i9 = c0Var.f5955c) == -1) ? false : i(i9, c0Var.f5956d, c0Var.f5957e);
        Bundle bundleD = wVar.d(bundle);
        if (c0Var == null || !c0Var.f5954b || !this.f5926k.containsKey(Integer.valueOf(wVar.z))) {
            z6.j jVar = this.f5922g;
            k kVar = (k) jVar.p();
            n0 n0VarB = this.f5936u.b(wVar.f6061s);
            if (c0Var == null || !c0Var.f5953a || kVar == null || (wVar2 = kVar.f5985t) == null || wVar.z != wVar2.z) {
                List listT = recovered.v4.DiDalamnyaXLong.T(v1.s.i(this.f5916a, wVar, bundleD, e(), this.f5930o));
                this.f5938w = new q.a(oVar, this, wVar, bundleD);
                n0VarB.d(listT, c0Var);
                this.f5938w = null;
            } else {
                o((k) jVaandroidx.compose.foundation.BorderStroke());
                zI = zI;
                k kVar2 = new k(kVar.f5984s, kVar.f5985t, bundleD, kVar.f5987v, kVar.f5988w, kVar.f5989x, kVar.f5990y);
                kVar2.f5987v = kVar.f5987v;
                kVar2.a(kVar.C);
                jVar.g(kVar2);
                y yVar = kVar2.f5985t.f6062t;
                if (yVar != null) {
                    f(kVar2, d(yVar.z));
                }
                w wVar3 = kVar2.f5985t;
                if (!(wVar3 instanceof w)) {
                    wVar3 = null;
                }
                if (wVar3 != null) {
                    n0VarB.c(wVar3, null, recovered.q4.KBComposeRuntimeAndroidX.o0(b.D));
                    v7.p0 p0Var = n0VarB.b().f6010b;
                    Iterable iterable = (Iterable) p0Var.getValue();
                    Object objJ0 = z6.o.J0((List) p0Var.getValue());
                    recovered.v4.DiDalamnyaXLong.m(iterable, "<this>");
                    ArrayList arrayList = new ArrayList(r7.e.y0(iterable));
                    boolean z9 = false;
                    for (Object obj : iterable) {
                        if (z9 || !recovered.v4.DiDalamnyaXLong.c(obj, objJ0)) {
                            z8 = true;
                        } else {
                            z9 = true;
                            z8 = false;
                        }
                        if (z8) {
                            arrayList.add(obj);
                        }
                    }
                    p0Var.k(z6.o.N0(arrayList, kVar2));
                }
                z = true;
            }
            q();
            it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                ((n) it.next()).f6012d = false;
            }
            if (zI && !oVar.f5711s && !z) {
                p();
                return;
            }
            b();
        }
        oVar.f5711s = m(wVar.z, bundleD, c0Var);
        z = false;
        q();
        it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((n) it.next()).f6012d = false;
        }
        if (zI) {
        }
        b();
    }

    public final boolean i(int i9, boolean z, boolean z8) {
        w wVar;
        String str;
        String str2;
        z6.j jVar = this.f5922g;
        if (!jVar.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = z6.o.O0(jVar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    wVar = null;
                    break;
                }
                w wVar2 = ((k) it.next()).f5985t;
                n0 n0VarB = this.f5936u.b(wVar2.f6061s);
                if (z || wVar2.z != i9) {
                    arrayList.add(n0VarB);
                }
                if (wVar2.z == i9) {
                    wVar = wVar2;
                    break;
                }
            }
            if (wVar != null) {
                j7.o oVar = new j7.o();
                z6.j jVar2 = new z6.j();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str = null;
                        break;
                    }
                    n0 n0Var = (n0) it2.next();
                    j7.o oVar2 = new j7.o();
                    k kVar = (k) jVar.last();
                    z6.j jVar3 = jVar;
                    this.f5939x = new o(oVar2, oVar, this, z8, jVar2);
                    n0Var.h(kVar, z8);
                    str = null;
                    this.f5939x = null;
                    if (!oVar2.f5711s) {
                        break;
                    }
                    jVar = jVar3;
                }
                if (z8) {
                    LinkedHashMap linkedHashMap = this.f5926k;
                    if (!z) {
                        Iterator it3 = new q7.m(recovered.q7.KotlinSequencesSequencesKtBucket.y(wVar, b.f5945x), new p(this, 0), 0).iterator();
                        while (it3.hasNext()) {
                            Integer numValueOf = Integer.valueOf(((w) it3.next()).z);
                            l lVar = (l) (jVar2.isEmpty() ? str : jVar2.f11098t[jVar2.f11097s]);
                            linkedHashMap.put(numValueOf, lVar != null ? lVar.f6003s : str);
                        }
                    }
                    int i10 = 1;
                    if (!jVar2.isEmpty()) {
                        if (jVar2.isEmpty()) {
                            throw new NoSuchElementException("ArrayDeque is empty.");
                        }
                        l lVar2 = (l) jVar2.f11098t[jVar2.f11097s];
                        Iterator it4 = new q7.m(recovered.q7.KotlinSequencesSequencesKtBucket.y(c(lVar2.f6004t), b.f5946y), new p(this, i10), 0).iterator();
                        while (true) {
                            boolean zHasNext = it4.hasNext();
                            str2 = lVar2.f6003s;
                            if (!zHasNext) {
                                break;
                            }
                            linkedHashMap.put(Integer.valueOf(((w) it4.next()).z), str2);
                        }
                        this.f5927l.put(str2, jVar2);
                    }
                }
                q();
                return oVar.f5711s;
            }
            int i11 = w.B;
            Log.i("NavController", "Ignoring popBackStack to destination " + v1.s.m(this.f5916a, i9) + " as it was not found on the current back stack");
        }
        return false;
    }

    public final void j(k kVar, boolean z, z6.j jVar) {
        r rVar;
        v7.x xVar;
        Set set;
        z6.j jVar2 = this.f5922g;
        k kVar2 = (k) jVar2.last();
        if (!recovered.v4.DiDalamnyaXLong.c(kVar2, kVar)) {
            throw new IllegalStateException(("Attempted to pop " + kVar.f5985t + ", which is not the top of the back stack (" + kVar2.f5985t + ')').toString());
        }
        jVar2.s();
        n nVar = (n) this.f5937v.get(this.f5936u.b(kVar2.f5985t.f6061s));
        boolean z8 = true;
        if ((nVar == null || (xVar = nVar.f6014f) == null || (set = (Set) xVar.f9393s.getValue()) == null || !set.contains(kVar2)) && !this.f5925j.containsKey(kVar2)) {
            z8 = false;
        }
        androidx.lifecycle.o oVar = kVar2.z.f1608c;
        androidx.lifecycle.o oVar2 = androidx.lifecycle.o.f1575u;
        if (oVar.compareTo(oVar2) >= 0) {
            if (z) {
                kVar2.a(oVar2);
                jVar.f(new l(kVar2));
            }
            if (z8) {
                kVar2.a(oVar2);
            } else {
                kVar2.a(androidx.lifecycle.o.f1573s);
                o(kVar2);
            }
        }
        if (z || z8 || (rVar = this.f5930o) == null) {
            return;
        }
        String str = kVar2.f5989x;
        recovered.v4.DiDalamnyaXLong.m(str, "backStackEntryId");
        y0 y0Var = (y0) rVar.f6038d.remove(str);
        if (y0Var != null) {
            y0Var.a();
        }
    }

    public final ArrayList l() {
        androidx.lifecycle.o oVar;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f5937v.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            oVar = androidx.lifecycle.o.f1576v;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((n) it.next()).f6014f.f9393s.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                k kVar = (k) obj;
                if (!arrayList.contains(kVar) && kVar.C.compareTo(oVar) < 0) {
                    arrayList2.add(obj);
                }
            }
            z6.m.A0(arrayList2, arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f5922g) {
            k kVar2 = (k) obj2;
            if (!arrayList.contains(kVar2) && kVar2.C.compareTo(oVar) >= 0) {
                arrayList3.add(obj2);
            }
        }
        z6.m.A0(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((k) obj3).f5985t instanceof y)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean m(int i9, Bundle bundle, c0 c0Var) {
        w wVar;
        k kVar;
        w wVar2;
        y yVar;
        w wVarO;
        LinkedHashMap linkedHashMap = this.f5926k;
        if (!linkedHashMap.containsKey(Integer.valueOf(i9))) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i9));
        Collection collectionValues = linkedHashMap.values();
        androidx.compose.material3.m mVar = new androidx.compose.material3.m(2, str);
        recovered.v4.DiDalamnyaXLong.m(collectionValues, "<this>");
        z6.m.B0(collectionValues, mVar);
        LinkedHashMap linkedHashMap2 = this.f5927l;
        recovererecovered.d.HandlerAppCompatDialogHandler7.CoroutinesCollectionsSocket.c(linkedHashMap2);
        z6.j<l> jVar = (z6.j) linkedHashMap2.remove(str);
        ArrayList arrayList = new ArrayList();
        k kVar2 = (k) this.f5922g.p();
        if ((kVar2 == null || (wVar = kVar2.f5985t) == null) && (wVar = this.f5918c) == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
        }
        if (jVar != null) {
            for (l lVar : jVar) {
                int i10 = lVar.f6004t;
                if (wVar.z == i10) {
                    wVarO = wVar;
                } else {
                    if (wVar instanceof y) {
                        yVar = (y) wVar;
                    } else {
                        yVar = wVar.f6062t;
                        recovered.v4.DiDalamnyaXLong.j(yVar);
                    }
                    wVarO = yVar.o(i10, true);
                }
                Context context = this.f5916a;
                if (wVarO == null) {
                    int i11 = w.B;
                    throw new IllegalStateException(("Restore State failed: destination " + v1.s.m(context, lVar.f6004t) + " cannot be found from the current destination " + wVar).toString());
                }
                arrayList.add(lVar.a(context, wVarO, e(), this.f5930o));
                wVar = wVarO;
            }
        }
        ArrayList<List> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((k) obj).f5985t instanceof y)) {
                arrayList3.add(obj);
            }
        }
        Iterator it = arrayList3.iterator();
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                break;
            }
            k kVar3 = (k) it.next();
            List list = (List) z6.o.K0(arrayList2);
            if (list != null && (kVar = (k) z6.o.J0(list)) != null && (wVar2 = kVar.f5985t) != null) {
                str2 = wVar2.f6061s;
            }
            if (recovered.v4.DiDalamnyaXLong.c(str2, kVar3.f5985t.f6061s)) {
                list.add(kVar3);
            } else {
                arrayList2.add(recovered.v4.DiDalamnyaXLong.V(kVar3));
            }
        }
        j7.o oVar = new j7.o();
        for (List list2 : arrayList2) {
            n0 n0VarB = this.f5936u.b(((k) z6.o.E0(list2)).f5985t.f6061s);
            this.f5938w = new q(oVar, arrayList, new j7.q(), this, bundle);
            n0VarB.d(list2, c0Var);
            this.f5938w = null;
        }
        return oVar.f5711s;
    }

    public final void n(y yVar, Bundle bundle) {
        Activity activity;
        Intent intent;
        String strM;
        w wVarO;
        y yVar2;
        Bundle bundle2;
        w wVarO2;
        y yVar3;
        ArrayList<String> stringArrayList;
        boolean zC = recovered.v4.DiDalamnyaXLong.c(this.f5918c, yVar);
        int i9 = 0;
        z6.j jVar = this.f5922g;
        if (zC) {
            o.l lVar = yVar.C;
            int iH = lVar.h();
            while (i9 < iH) {
                w wVar = (w) lVar.i(i9);
                y yVar4 = this.f5918c;
                recovered.v4.DiDalamnyaXLong.j(yVar4);
                o.l lVar2 = yVar4.C;
                if (lVar2.f6807s) {
                    lVar2.d();
                }
                int iA = o.d.a(lVar2.f6810v, i9, lVar2.f6808t);
                if (iA >= 0) {
                    Object[] objArr = lVar2.f6809u;
                    Object obj = objArr[iA];
                    objArr[iA] = wVar;
                }
                ArrayList<k> arrayList = new ArrayList();
                for (Object obj2 : jVar) {
                    k kVar = (k) obj2;
                    if (wVar != null && kVar.f5985t.z == wVar.z) {
                        arrayList.add(obj2);
                    }
                }
                for (k kVar2 : arrayList) {
                    recovered.v4.DiDalamnyaXLong.l(wVar, "newDestination");
                    kVar2.getClass();
                    kVar2.f5985t = wVar;
                }
                i9++;
            }
            return;
        }
        y yVar5 = this.f5918c;
        LinkedHashMap linkedHashMap = this.f5937v;
        if (yVar5 != null) {
            for (Integer num : new ArrayList(this.f5926k.keySet())) {
                recovered.v4.DiDalamnyaXLong.l(num, "id");
                int iIntValue = num.intValue();
                Iterator it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    ((n) it.next()).f6012d = true;
                }
                boolean zM = m(iIntValue, null, null);
                Iterator it2 = linkedHashMap.values().iterator();
                while (it2.hasNext()) {
                    ((n) it2.next()).f6012d = false;
                }
                if (zM) {
                    i(iIntValue, true, false);
                }
            }
            i(yVar5.z, true, false);
        }
        this.f5918c = yVar;
        Bundle bundle3 = this.f5919d;
        if (bundle3 != null && (stringArrayList = bundle3.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            for (String str : stringArrayList) {
                o0 o0Var = this.f5936u;
                recovered.v4.DiDalamnyaXLong.l(str, "name");
                n0 n0VarB = o0Var.b(str);
                Bundle bundle4 = bundle3.getBundle(str);
                if (bundle4 != null) {
                    n0VarB.f(bundle4);
                }
            }
        }
        Parcelable[] parcelableArr = this.f5920e;
        Context context = this.f5916a;
        if (parcelableArr != null) {
            for (Parcelable parcelable : parcelableArr) {
                l lVar3 = (l) parcelable;
                w wVarC = c(lVar3.f6004t);
                if (wVarC == null) {
                    int i10 = w.B;
                    String strM2 = v1.s.m(context, lVar3.f6004t);
                    StringBuilder sb = new StringBuilder("Restoring the Navigation back stack failed: destination ");
                    sb.append(strM2);
                    sb.append(" cannot be found from the current destination ");
                    k kVar3 = (k) jVar.p();
                    sb.append(kVar3 != null ? kVar3.f5985t : null);
                    throw new IllegalStateException(sb.toString());
                }
                k kVarA = lVar3.a(context, wVarC, e(), this.f5930o);
                n0 n0VarB2 = this.f5936u.b(wVarC.f6061s);
                Object nVar = linkedHashMap.get(n0VarB2);
                if (nVar == null) {
                    nVar = new n(this, n0VarB2);
                    linkedHashMap.put(n0VarB2, nVar);
                }
                jVar.g(kVarA);
                ((n) nVar).a(kVarA);
                y yVar6 = kVarA.f5985t.f6062t;
                if (yVar6 != null) {
                    f(kVarA, d(yVar6.z));
                }
            }
            q();
            this.f5920e = null;
        }
        Collection collectionValues = z6.k.N(this.f5936u.f6025a).values();
        ArrayList<n0> arrayList2 = new ArrayList();
        for (Object obj3 : collectionValues) {
            if (!((n0) obj3).f6018b) {
                arrayList2.add(obj3);
            }
        }
        for (n0 n0Var : arrayList2) {
            Object nVar2 = linkedHashMap.get(n0Var);
            if (nVar2 == null) {
                nVar2 = new n(this, n0Var);
                linkedHashMap.put(n0Var, nVar2);
            }
            n0Var.e((n) nVar2);
        }
        if (this.f5918c == null || !jVar.isEmpty()) {
            b();
            return;
        }
        if (!this.f5921f && (activity = this.f5917b) != null && (intent = activity.getIntent()) != null) {
            Bundle extras = intent.getExtras();
            int[] intArray = extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null;
            ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
            Bundle bundle5 = new Bundle();
            Bundle bundle6 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
            if (bundle6 != null) {
                bundle5.putAll(bundle6);
            }
            if (intArray == null || intArray.length == 0) {
                y yVar7 = this.f5918c;
                recovered.v4.DiDalamnyaXLong.j(yVar7);
                v vVarG = yVar7.g(new d.e(intent));
                if (vVarG != null) {
                    w wVar2 = vVarG.f6056s;
                    wVar2.getClass();
                    z6.j jVar2 = new z6.j();
                    w wVar3 = wVar2;
                    while (true) {
                        y yVar8 = wVar3.f6062t;
                        if (yVar8 == null || yVar8.D != wVar3.z) {
                            jVar2.f(wVar3);
                        }
                        if (recovered.v4.DiDalamnyaXLong.c(yVar8, null) || yVar8 == null) {
                            break;
                        } else {
                            wVar3 = yVar8;
                        }
                    }
                    List listS0 = z6.o.S0(jVar2);
                    ArrayList arrayList3 = new ArrayList(r7.e.y0(listS0));
                    Iterator it3 = listS0.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(Integer.valueOf(((w) it3.next()).z));
                    }
                    intArray = z6.o.R0(arrayList3);
                    Bundle bundleD = wVar2.d(vVarG.f6057t);
                    if (bundleD != null) {
                        bundle5.putAll(bundleD);
                    }
                    parcelableArrayList = null;
                }
            }
            if (intArray != null && intArray.length != 0) {
                y yVar9 = this.f5918c;
                int length = intArray.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        strM = null;
                        break;
                    }
                    int i12 = intArray[i11];
                    if (i11 == 0) {
                        y yVar10 = this.f5918c;
                        recovered.v4.DiDalamnyaXLong.j(yVar10);
                        wVarO2 = yVar10.z == i12 ? this.f5918c : null;
                    } else {
                        recovered.v4.DiDalamnyaXLong.j(yVar9);
                        wVarO2 = yVar9.o(i12, true);
                    }
                    if (wVarO2 == null) {
                        int i13 = w.B;
                        strM = v1.s.m(context, i12);
                        break;
                    }
                    if (i11 != intArray.length - 1 && (wVarO2 instanceof y)) {
                        while (true) {
                            yVar3 = (y) wVarO2;
                            recovered.v4.DiDalamnyaXLong.j(yVar3);
                            if (!(yVar3.o(yVar3.D, true) instanceof y)) {
                                break;
                            } else {
                                wVarO2 = yVar3.o(yVar3.D, true);
                            }
                        }
                        yVar9 = yVar3;
                    }
                    i11++;
                }
                if (strM == null) {
                    bundle5.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                    int length2 = intArray.length;
                    Bundle[] bundleArr = new Bundle[length2];
                    for (int i14 = 0; i14 < length2; i14++) {
                        Bundle bundle7 = new Bundle();
                        bundle7.putAll(bundle5);
                        if (parcelableArrayList != null && (bundle2 = (Bundle) parcelableArrayList.get(i14)) != null) {
                            bundle7.putAll(bundle2);
                        }
                        bundleArr[i14] = bundle7;
                    }
                    int flags = intent.getFlags();
                    int i15 = 268435456 & flags;
                    if (i15 != 0 && (flags & 32768) == 0) {
                        intent.addFlags(32768);
                        h2.v vVar = new h2.v(context);
                        ComponentName component = intent.getComponent();
                        if (component == null) {
                            component = intent.resolveActivity(vVar.f4812t.getPackageManager());
                        }
                        if (component != null) {
                            vVar.b(component);
                        }
                        vVar.f4811s.add(intent);
                        vVar.d();
                        Activity activity2 = this.f5917b;
                        if (activity2 != null) {
                            activity2.finish();
                            activity2.overridePendingTransition(0, 0);
                            return;
                        }
                        return;
                    }
                    if (i15 != 0) {
                        if (!jVar.isEmpty()) {
                            y yVar11 = this.f5918c;
                            recovered.v4.DiDalamnyaXLong.j(yVar11);
                            i(yVar11.z, true, false);
                        }
                        while (i9 < intArray.length) {
                            int i16 = intArray[i9];
                            int i17 = i9 + 1;
                            Bundle bundle8 = bundleArr[i9];
                            w wVarC2 = c(i16);
                            if (wVarC2 == null) {
                                int i18 = w.B;
                                String strM3 = v1.s.m(context, i16);
                                StringBuilder sb2 = new StringBuilder("Deep Linking failed: destination ");
                                sb2.append(strM3);
                                sb2.append(" cannot be found from the current destination ");
                                k kVar4 = (k) jVar.p();
                                sb2.append(kVar4 != null ? kVar4.f5985t : null);
                                throw new IllegalStateException(sb2.toString());
                            }
                            h(wVarC2, bundle8, recovered.q4.KBComposeRuntimeAndroidX.o0(new r.p(wVarC2, 21, this)));
                            i9 = i17;
                        }
                        return;
                    }
                    y yVar12 = this.f5918c;
                    int length3 = intArray.length;
                    while (i9 < length3) {
                        int i19 = intArray[i9];
                        Bundle bundle9 = bundleArr[i9];
                        if (i9 == 0) {
                            wVarO = this.f5918c;
                        } else {
                            recovered.v4.DiDalamnyaXLong.j(yVar12);
                            wVarO = yVar12.o(i19, true);
                        }
                        if (wVarO == null) {
                            int i20 = w.B;
                            throw new IllegalStateException("Deep Linking failed: destination " + v1.s.m(context, i19) + " cannot be found in graph " + yVar12);
                        }
                        if (i9 == intArray.length - 1) {
                            y yVar13 = this.f5918c;
                            recovered.v4.DiDalamnyaXLong.j(yVar13);
                            h(wVarO, bundle9, new c0(false, false, yVar13.z, true, false, 0, 0, -1, -1));
                        } else if (wVarO instanceof y) {
                            while (true) {
                                yVar2 = (y) wVarO;
                                recovered.v4.DiDalamnyaXLong.j(yVar2);
                                if (!(yVar2.o(yVar2.D, true) instanceof y)) {
                                    break;
                                } else {
                                    wVarO = yVar2.o(yVar2.D, true);
                                }
                            }
                            yVar12 = yVar2;
                        }
                        i9++;
                    }
                    this.f5921f = true;
                    return;
                }
                Log.i("NavController", "Could not find destination " + strM + " in the navigation graph, ignoring the deep link from " + intent);
            }
        }
        w wVar4 = this.f5918c;
        recovered.v4.DiDalamnyaXLong.j(wVar4);
        h(wVar4, bundle, null);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    public final void o(k kVar) {
        r rVar;
        y0 y0Var;
        recovered.v4.DiDalamnyaXLong.m(kVar, "child");
        k kVar2 = (k) this.f5924i.remove(kVar);
        if (kVar2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f5925j;
        AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(kVar2);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            n nVar = (n) this.f5937v.get(this.f5936u.b(kVar2.f5985t.f6061s));
            if (nVar != null) {
                a0 a0Var = nVar.f6016h;
                boolean zC = recovered.v4.DiDalamnyaXLong.c(a0Var.f5940y.get(kVar2), Boolean.TRUE);
                v7.p0 p0Var = nVar.f6011c;
                Set set = (Set) p0Var.getValue();
                recovered.v4.DiDalamnyaXLong.m(set, "<this>");
                LinkedHashSet linkedHashSet = new LinkedHashSet(c6.s(set.size()));
                boolean z = false;
                for (Object obj : set) {
                    boolean z8 = true;
                    if (!z && recovered.v4.DiDalamnyaXLong.c(obj, kVar2)) {
                        z = true;
                        z8 = false;
                    }
                    if (z8) {
                        linkedHashSet.add(obj);
                    }
                }
                p0Var.k(linkedHashSet);
                a0Var.f5940y.remove(kVar2);
                z6.j jVar = a0Var.f5922g;
                boolean zContains = jVar.contains(kVar2);
                v7.p0 p0Var2 = a0Var.f5923h;
                if (!zContains) {
                    a0Var.o(kVar2);
                    if (kVar2.z.f1608c.compareTo(androidx.lifecycle.o.f1575u) >= 0) {
                        kVar2.a(androidx.lifecycle.o.f1573s);
                    }
                    boolean zIsEmpty = jVar.isEmpty();
                    String str = kVar2.f5989x;
                    if (!zIsEmpty) {
                        Iterator it = jVar.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (recovered.v4.DiDalamnyaXLong.c(((k) it.next()).f5989x, str)) {
                                }
                            } else if (!zC) {
                                recovered.v4.DiDalamnyaXLong.m(str, "backStackEntryId");
                                y0Var = (y0) rVar.f6038d.remove(str);
                                if (y0Var != null) {
                                    y0Var.a();
                                }
                            }
                        }
                    } else if (!zC && (rVar = a0Var.f5930o) != null) {
                        recovered.v4.DiDalamnyaXLong.m(str, "backStackEntryId");
                        y0Var = (y0) rVar.f6038d.remove(str);
                        if (y0Var != null) {
                            y0Var.a();
                        }
                    }
                    a0Var.p();
                } else if (!nVar.f6012d) {
                    a0Var.p();
                }
                p0Var2.k(a0Var.l());
            }
            linkedHashMap.remove(kVar2);
        }
    }

    public final void p() {
        w wVar;
        AtomicInteger atomicInteger;
        v7.x xVar;
        Set set;
        ArrayList<k> arrayListT0 = z6.o.T0(this.f5922g);
        if (arrayListT0.isEmpty()) {
            return;
        }
        w wVar2 = ((k) z6.o.J0(arrayListT0)).f5985t;
        if (!(wVar2 instanceof e)) {
            wVar = null;
            break;
        }
        Iterator it = z6.o.O0(arrayListT0).iterator();
        while (true) {
            if (!it.hasNext()) {
                wVar = null;
                break;
            }
            wVar = ((k) it.next()).f5985t;
            if (!(wVar instanceof y) && !(wVar instanceof e)) {
                break;
            }
        }
        HashMap map = new HashMap();
        for (k kVar : z6.o.O0(arrayListT0)) {
            androidx.lifecycle.o oVar = kVar.C;
            w wVar3 = kVar.f5985t;
            androidx.lifecycle.o oVar2 = androidx.lifecycle.o.f1577w;
            androidx.lifecycle.o oVar3 = androidx.lifecycle.o.f1576v;
            if (wVar2 != null && wVar3.z == wVar2.z) {
                if (oVar != oVar2) {
                    n nVar = (n) this.f5937v.get(this.f5936u.b(wVar3.f6061s));
                    if (recovered.v4.DiDalamnyaXLong.c((nVar == null || (xVar = nVar.f6014f) == null || (set = (Set) xVar.f9393s.getValue()) == null) ? null : Boolean.valueOf(set.contains(kVar)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.f5925j.get(kVar)) != null && atomicInteger.get() == 0)) {
                        map.put(kVar, oVar3);
                    } else {
                        map.put(kVar, oVar2);
                    }
                }
                wVar2 = wVar2.f6062t;
            } else if (wVar == null || wVar3.z != wVar.z) {
                kVar.a(androidx.lifecycle.o.f1575u);
            } else {
                if (oVar == oVar2) {
                    kVar.a(oVar3);
                } else if (oVar != oVar3) {
                    map.put(kVar, oVar3);
                }
                wVar = wVar.f6062t;
            }
        }
        for (k kVar2 : arrayListT0) {
            androidx.lifecycle.o oVar4 = (androidx.lifecycle.o) map.get(kVar2);
            if (oVar4 != null) {
                kVar2.a(oVar4);
            } else {
                kVar2.b();
            }
        }
    }

    public final void q() {
        boolean z = false;
        if (this.f5935t) {
            z6.j jVar = this.f5922g;
            if (!(jVar instanceof Collection) || !jVar.isEmpty()) {
                Iterator it = jVar.iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    if ((!(((k) it.next()).f5985t instanceof y)) && (i9 = i9 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
                if (i9 > 1) {
                    z = true;
                }
            }
        }
        androidx.fragment.app.b0 b0Var = this.f5934s;
        b0Var.f562a = z;
        kotlin.jvm.functions.Function0 aVar = b0Var.f564c;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
