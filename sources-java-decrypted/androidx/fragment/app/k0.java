package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.nezukosamp.game.R;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    public androidx.activity.result.e A;
    public androidx.activity.result.e B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public o0 L;
    public final androidx.activity.f M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1372b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f1374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f1375e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.activity.v f1377g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g4.b f1382l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f1383m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final z f1384n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final z f1385o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final z f1386p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final z f1387q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final c0 f1388r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1389s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public t f1390t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i8.l f1391u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public r f1392v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public r f1393w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d0 f1394x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a0 f1395y;
    public androidx.activity.result.e z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1371a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h.h f1373c = new h.h(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f1376f = new y(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0 f1378h = new b0(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f1379i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f1380j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f1381k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.fragment.app.z] */
    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.fragment.app.z] */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.fragment.app.z] */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.fragment.app.z] */
    public k0() {
        Collections.synchronizedMap(new HashMap());
        this.f1382l = new g4.b(this);
        this.f1383m = new CopyOnWriteArrayList();
        final int i9 = 0;
        this.f1384n = new q2.a(this) { // from class: androidx.fragment.app.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f1506b;

            {
                this.f1506b = this;
            }

            @Override // q2.a
            public final void a(Object obj) {
                int i10 = i9;
                k0 k0Var = this.f1506b;
                switch (i10) {
                    case 0:
                        k0Var.h((Configuration) obj);
                        break;
                    case 1:
                        k0Var.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            k0Var.l();
                        }
                        break;
                    case 2:
                        k0Var.getClass();
                        k0Var.m(((h2.n) obj).f4808a);
                        break;
                    default:
                        k0Var.getClass();
                        k0Var.r(((h2.s) obj).f4810a);
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f1385o = new q2.a(this) { // from class: androidx.fragment.app.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f1506b;

            {
                this.f1506b = this;
            }

            @Override // q2.a
            public final void a(Object obj) {
                int i11 = i10;
                k0 k0Var = this.f1506b;
                switch (i11) {
                    case 0:
                        k0Var.h((Configuration) obj);
                        break;
                    case 1:
                        k0Var.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            k0Var.l();
                        }
                        break;
                    case 2:
                        k0Var.getClass();
                        k0Var.m(((h2.n) obj).f4808a);
                        break;
                    default:
                        k0Var.getClass();
                        k0Var.r(((h2.s) obj).f4810a);
                        break;
                }
            }
        };
        final int i11 = 2;
        this.f1386p = new q2.a(this) { // from class: androidx.fragment.app.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f1506b;

            {
                this.f1506b = this;
            }

            @Override // q2.a
            public final void a(Object obj) {
                int i12 = i11;
                k0 k0Var = this.f1506b;
                switch (i12) {
                    case 0:
                        k0Var.h((Configuration) obj);
                        break;
                    case 1:
                        k0Var.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            k0Var.l();
                        }
                        break;
                    case 2:
                        k0Var.getClass();
                        k0Var.m(((h2.n) obj).f4808a);
                        break;
                    default:
                        k0Var.getClass();
                        k0Var.r(((h2.s) obj).f4810a);
                        break;
                }
            }
        };
        final int i12 = 3;
        this.f1387q = new q2.a(this) { // from class: androidx.fragment.app.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f1506b;

            {
                this.f1506b = this;
            }

            @Override // q2.a
            public final void a(Object obj) {
                int i13 = i12;
                k0 k0Var = this.f1506b;
                switch (i13) {
                    case 0:
                        k0Var.h((Configuration) obj);
                        break;
                    case 1:
                        k0Var.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            k0Var.l();
                        }
                        break;
                    case 2:
                        k0Var.getClass();
                        k0Var.m(((h2.n) obj).f4808a);
                        break;
                    default:
                        k0Var.getClass();
                        k0Var.r(((h2.s) obj).f4810a);
                        break;
                }
            }
        };
        this.f1388r = new c0(this);
        this.f1389s = -1;
        this.f1394x = new d0(this);
        this.f1395y = new a0(this, i10);
        this.C = new ArrayDeque();
        this.M = new androidx.activity.f(11, this);
    }

    public static boolean H(r rVar) {
        boolean zH = false;
        for (r rVar2 : rVar.M.f1373c.k()) {
            if (rVar2 != null) {
                zH = H(rVar2);
            }
            if (zH) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(r rVar) {
        if (rVar == null) {
            return true;
        }
        return rVar.U && (rVar.K == null || I(rVar.N));
    }

    public static boolean J(r rVar) {
        if (rVar == null) {
            return true;
        }
        k0 k0Var = rVar.K;
        return rVar.equals(k0Var.f1393w) && J(k0Var.f1392v);
    }

    public static void Z(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "show: " + rVar);
        }
        if (rVar.R) {
            rVar.R = false;
            rVar.f1449b0 = !rVar.f1449b0;
        }
    }

    public final int A(int i9, boolean z, String str) {
        ArrayList arrayList = this.f1374d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i9 < 0) {
            if (z) {
                return 0;
            }
            return this.f1374d.size() - 1;
        }
        int size = this.f1374d.size() - 1;
        while (size >= 0) {
            a aVar = (a) this.f1374d.get(size);
            if ((str != null && str.equals(aVar.f1288i)) || (i9 >= 0 && i9 == aVar.f1298s)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.f1374d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            a aVar2 = (a) this.f1374d.get(size - 1);
            if ((str == null || !str.equals(aVar2.f1288i)) && (i9 < 0 || i9 != aVar2.f1298s)) {
                return size;
            }
            size--;
        }
        return size;
    }

    public final r B(int i9) {
        h.h hVar = this.f1373c;
        for (int size = ((ArrayList) hVar.f4735c).size() - 1; size >= 0; size--) {
            r rVar = (r) ((ArrayList) hVar.f4735c).get(size);
            if (rVar != null && rVar.O == i9) {
                return rVar;
            }
        }
        for (r0 r0Var : ((HashMap) hVar.f4733a).values()) {
            if (r0Var != null) {
                r rVar2 = r0Var.f1468c;
                if (rVar2.O == i9) {
                    return rVar2;
                }
            }
        }
        return null;
    }

    public final r C(String str) {
        h.h hVar = this.f1373c;
        if (str != null) {
            for (int size = ((ArrayList) hVar.f4735c).size() - 1; size >= 0; size--) {
                r rVar = (r) ((ArrayList) hVar.f4735c).get(size);
                if (rVar != null && str.equals(rVar.Q)) {
                    return rVar;
                }
            }
        }
        if (str != null) {
            for (r0 r0Var : ((HashMap) hVar.f4733a).values()) {
                if (r0Var != null) {
                    r rVar2 = r0Var.f1468c;
                    if (str.equals(rVar2.Q)) {
                        return rVar2;
                    }
                }
            }
        } else {
            hVar.getClass();
        }
        return null;
    }

    public final ViewGroup D(r rVar) {
        ViewGroup viewGroup = rVar.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rVar.P > 0 && this.f1391u.t()) {
            View viewQ = this.f1391u.q(rVar.P);
            if (viewQ instanceof ViewGroup) {
                return (ViewGroup) viewQ;
            }
        }
        return null;
    }

    public final d0 E() {
        r rVar = this.f1392v;
        return rVar != null ? rVar.K.E() : this.f1394x;
    }

    public final a0 F() {
        r rVar = this.f1392v;
        return rVar != null ? rVar.K.F() : this.f1395y;
    }

    public final void G(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "hide: " + rVar);
        }
        if (rVar.R) {
            return;
        }
        rVar.R = true;
        rVar.f1449b0 = true ^ rVar.f1449b0;
        Y(rVar);
    }

    public final boolean K() {
        return this.E || this.F;
    }

    public final void L(int i9, boolean z) {
        t tVar;
        if (this.f1390t == null && i9 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i9 != this.f1389s) {
            this.f1389s = i9;
            h.h hVar = this.f1373c;
            Iterator it = ((ArrayList) hVar.f4735c).iterator();
            while (it.hasNext()) {
                r0 r0Var = (r0) ((HashMap) hVar.f4733a).get(((r) it.next()).f1463w);
                if (r0Var != null) {
                    r0Var.k();
                }
            }
            for (r0 r0Var2 : ((HashMap) hVar.f4733a).values()) {
                if (r0Var2 != null) {
                    r0Var2.k();
                    r rVar = r0Var2.f1468c;
                    if (rVar.D && !rVar.k()) {
                        if (rVar.E && !((HashMap) hVar.f4734b).containsKey(rVar.f1463w)) {
                            r0Var2.o();
                        }
                        hVar.o(r0Var2);
                    }
                }
            }
            a0();
            if (this.D && (tVar = this.f1390t) != null && this.f1389s == 7) {
                tVar.D.invalidateOptionsMenu();
                this.D = false;
            }
        }
    }

    public final void M() {
        if (this.f1390t == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.L.f1426i = false;
        for (r rVar : this.f1373c.l()) {
            if (rVar != null) {
                rVar.M.M();
            }
        }
    }

    public final boolean N() {
        return O(-1, 0);
    }

    public final boolean O(int i9, int i10) {
        x(false);
        w(true);
        r rVar = this.f1393w;
        if (rVar != null && i9 < 0 && rVar.d().O(-1, 0)) {
            return true;
        }
        boolean zP = P(this.I, this.J, null, i9, i10);
        if (zP) {
            this.f1372b = true;
            try {
                R(this.I, this.J);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        c0();
        if (this.H) {
            this.H = false;
            a0();
        }
        ((HashMap) this.f1373c.f4733a).values().removeAll(Collections.singleton(null));
        return zP;
    }

    public final boolean P(ArrayList arrayList, ArrayList arrayList2, String str, int i9, int i10) {
        int iA = A(i9, (i10 & 1) != 0, str);
        if (iA < 0) {
            return false;
        }
        for (int size = this.f1374d.size() - 1; size >= iA; size--) {
            arrayList.add((a) this.f1374d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void Q(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "remove: " + rVar + " nesting=" + rVar.J);
        }
        boolean z = !rVar.k();
        if (!rVar.S || z) {
            this.f1373c.q(rVar);
            if (H(rVar)) {
                this.D = true;
            }
            rVar.D = true;
            Y(rVar);
        }
    }

    public final void R(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            if (!((a) arrayList.get(i9)).f1295p) {
                if (i10 != i9) {
                    z(arrayList, arrayList2, i10, i9);
                }
                i10 = i9 + 1;
                if (((Boolean) arrayList2.get(i9)).booleanValue()) {
                    while (i10 < size && ((Boolean) arrayList2.get(i10)).booleanValue() && !((a) arrayList.get(i10)).f1295p) {
                        i10++;
                    }
                }
                z(arrayList, arrayList2, i9, i10);
                i9 = i10 - 1;
            }
            i9++;
        }
        if (i10 != size) {
            z(arrayList, arrayList2, i10, size);
        }
    }

    public final void S(Parcelable parcelable) {
        g4.b bVar;
        r0 r0Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f1390t.A.getClassLoader());
                this.f1381k.put(str.substring(7), bundle2);
            }
        }
        ArrayList<q0> arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f1390t.A.getClassLoader());
                arrayList.add((q0) bundle.getParcelable("state"));
            }
        }
        h.h hVar = this.f1373c;
        ((HashMap) hVar.f4734b).clear();
        for (q0 q0Var : arrayList) {
            ((HashMap) hVar.f4734b).put(q0Var.f1441t, q0Var);
        }
        m0 m0Var = (m0) bundle3.getParcelable("state");
        if (m0Var == null) {
            return;
        }
        ((HashMap) hVar.f4733a).clear();
        Iterator it = m0Var.f1410s.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            bVar = this.f1382l;
            if (!zHasNext) {
                break;
            }
            q0 q0VarR = hVar.r((String) it.next(), null);
            if (q0VarR != null) {
                r rVar = (r) this.L.f1421d.get(q0VarR.f1441t);
                if (rVar != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + rVar);
                    }
                    r0Var = new r0(bVar, hVar, rVar, q0VarR);
                } else {
                    r0Var = new r0(this.f1382l, this.f1373c, this.f1390t.A.getClassLoader(), E(), q0VarR);
                }
                r rVar2 = r0Var.f1468c;
                rVar2.K = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + rVar2.f1463w + "): " + rVar2);
                }
                r0Var.m(this.f1390t.A.getClassLoader());
                hVar.n(r0Var);
                r0Var.f1470e = this.f1389s;
            }
        }
        o0 o0Var = this.L;
        o0Var.getClass();
        for (r rVar3 : new ArrayList(o0Var.f1421d.values())) {
            if (((HashMap) hVar.f4733a).get(rVar3.f1463w) == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + rVar3 + " that was not found in the set of active Fragments " + m0Var.f1410s);
                }
                this.L.f(rVar3);
                rVar3.K = this;
                r0 r0Var2 = new r0(bVar, hVar, rVar3);
                r0Var2.f1470e = 1;
                r0Var2.k();
                rVar3.D = true;
                r0Var2.k();
            }
        }
        ArrayList<String> arrayList2 = m0Var.f1411t;
        ((ArrayList) hVar.f4735c).clear();
        if (arrayList2 != null) {
            for (String str3 : arrayList2) {
                r rVarG = hVar.g(str3);
                if (rVarG == null) {
                    throw new IllegalStateException(a2.a.o("No instantiated fragment for (", str3, ")"));
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + rVarG);
                }
                hVar.e(rVarG);
            }
        }
        if (m0Var.f1412u != null) {
            this.f1374d = new ArrayList(m0Var.f1412u.length);
            int i9 = 0;
            while (true) {
                b[] bVarArr = m0Var.f1412u;
                if (i9 >= bVarArr.length) {
                    break;
                }
                b bVar2 = bVarArr[i9];
                bVar2.getClass();
                a aVar = new a(this);
                bVar2.a(aVar);
                aVar.f1298s = bVar2.f1308y;
                int i10 = 0;
                while (true) {
                    ArrayList arrayList3 = bVar2.f1303t;
                    if (i10 >= arrayList3.size()) {
                        break;
                    }
                    String str4 = (String) arrayList3.get(i10);
                    if (str4 != null) {
                        ((s0) aVar.f1280a.get(i10)).f1474b = hVar.g(str4);
                    }
                    i10++;
                }
                aVar.c(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i9 + " (index " + aVar.f1298s + "): " + aVar);
                    PrintWriter printWriter = new PrintWriter(new c1());
                    aVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1374d.add(aVar);
                i9++;
            }
        } else {
            this.f1374d = null;
        }
        this.f1379i.set(m0Var.f1413v);
        String str5 = m0Var.f1414w;
        if (str5 != null) {
            r rVarG2 = hVar.g(str5);
            this.f1393w = rVarG2;
            q(rVarG2);
        }
        ArrayList arrayList4 = m0Var.f1415x;
        if (arrayList4 != null) {
            for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                this.f1380j.put((String) arrayList4.get(i11), (c) m0Var.f1416y.get(i11));
            }
        }
        this.C = new ArrayDeque(m0Var.z);
    }

    public final Bundle T() {
        int i9;
        ArrayList arrayList;
        b[] bVarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            f1 f1Var = (f1) it.next();
            if (f1Var.f1353e) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                f1Var.f1353e = false;
                f1Var.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((f1) it2.next()).e();
        }
        x(true);
        this.E = true;
        this.L.f1426i = true;
        h.h hVar = this.f1373c;
        hVar.getClass();
        ArrayList arrayList2 = new ArrayList(((HashMap) hVar.f4733a).size());
        for (r0 r0Var : ((HashMap) hVar.f4733a).values()) {
            if (r0Var != null) {
                r0Var.o();
                r rVar = r0Var.f1468c;
                arrayList2.add(rVar.f1463w);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Saved state of " + rVar + ": " + rVar.f1460t);
                }
            }
        }
        h.h hVar2 = this.f1373c;
        hVar2.getClass();
        ArrayList<q0> arrayList3 = new ArrayList(((HashMap) hVar2.f4734b).values());
        if (!arrayList3.isEmpty()) {
            h.h hVar3 = this.f1373c;
            synchronized (((ArrayList) hVar3.f4735c)) {
                try {
                    if (((ArrayList) hVar3.f4735c).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) hVar3.f4735c).size());
                        for (r rVar2 : (ArrayList) hVar3.f4735c) {
                            arrayList.add(rVar2.f1463w);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + rVar2.f1463w + "): " + rVar2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList4 = this.f1374d;
            if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
                bVarArr = null;
            } else {
                bVarArr = new b[size];
                for (i9 = 0; i9 < size; i9++) {
                    bVarArr[i9] = new b((a) this.f1374d.get(i9));
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i9 + ": " + this.f1374d.get(i9));
                    }
                }
            }
            m0 m0Var = new m0();
            m0Var.f1414w = null;
            ArrayList arrayList5 = new ArrayList();
            m0Var.f1415x = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            m0Var.f1416y = arrayList6;
            m0Var.f1410s = arrayList2;
            m0Var.f1411t = arrayList;
            m0Var.f1412u = bVarArr;
            m0Var.f1413v = this.f1379i.get();
            r rVar3 = this.f1393w;
            if (rVar3 != null) {
                m0Var.f1414w = rVar3.f1463w;
            }
            arrayList5.addAll(this.f1380j.keySet());
            arrayList6.addAll(this.f1380j.values());
            m0Var.z = new ArrayList(this.C);
            bundle.putParcelable("state", m0Var);
            for (String str : this.f1381k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f1381k.get(str));
            }
            for (q0 q0Var : arrayList3) {
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", q0Var);
                bundle.putBundle("fragment_" + q0Var.f1441t, bundle2);
            }
        } else if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    public final void U() {
        synchronized (this.f1371a) {
            try {
                if (this.f1371a.size() == 1) {
                    this.f1390t.B.removeCallbacks(this.M);
                    this.f1390t.B.post(this.M);
                    c0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void V(r rVar, boolean z) {
        ViewGroup viewGroupD = D(rVar);
        if (viewGroupD == null || !(viewGroupD instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupD).setDrawDisappearingViewsLast(!z);
    }

    public final void W(r rVar, androidx.lifecycle.o oVar) {
        if (rVar.equals(this.f1373c.g(rVar.f1463w)) && (rVar.L == null || rVar.K == this)) {
            rVar.f1452e0 = oVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + rVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void X(r rVar) {
        if (rVar != null) {
            if (!rVar.equals(this.f1373c.g(rVar.f1463w)) || (rVar.L != null && rVar.K != this)) {
                throw new IllegalArgumentException("Fragment " + rVar + " is not an active fragment of FragmentManager " + this);
            }
        }
        r rVar2 = this.f1393w;
        this.f1393w = rVar;
        q(rVar2);
        q(this.f1393w);
    }

    public final void Y(r rVar) {
        ViewGroup viewGroupD = D(rVar);
        if (viewGroupD != null) {
            p pVar = rVar.f1448a0;
            if ((pVar == null ? 0 : pVar.f1431e) + (pVar == null ? 0 : pVar.f1430d) + (pVar == null ? 0 : pVar.f1429c) + (pVar == null ? 0 : pVar.f1428b) > 0) {
                if (viewGroupD.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupD.setTag(R.id.visible_removing_fragment_view_tag, rVar);
                }
                r rVar2 = (r) viewGroupD.getTag(R.id.visible_removing_fragment_view_tag);
                p pVar2 = rVar.f1448a0;
                boolean z = pVar2 != null ? pVar2.f1427a : false;
                if (rVar2.f1448a0 == null) {
                    return;
                }
                rVar2.b().f1427a = z;
            }
        }
    }

    public final r0 a(r rVar) {
        String str = rVar.f1451d0;
        if (str != null) {
            e3.c.d(rVar, str);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "add: " + rVar);
        }
        r0 r0VarF = f(rVar);
        rVar.K = this;
        h.h hVar = this.f1373c;
        hVar.n(r0VarF);
        if (!rVar.S) {
            hVar.e(rVar);
            rVar.D = false;
            if (rVar.X == null) {
                rVar.f1449b0 = false;
            }
            if (H(rVar)) {
                this.D = true;
            }
        }
        return r0VarF;
    }

    public final void a0() {
        for (r0 r0Var : this.f1373c.j()) {
            r rVar = r0Var.f1468c;
            if (rVar.Y) {
                if (this.f1372b) {
                    this.H = true;
                } else {
                    rVar.Y = false;
                    r0Var.k();
                }
            }
        }
    }

    public final void b(t tVar, i8.l lVar, r rVar) {
        if (this.f1390t != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1390t = tVar;
        this.f1391u = lVar;
        this.f1392v = rVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f1383m;
        if (rVar != null) {
            copyOnWriteArrayList.add(new e0(rVar));
        } else if (tVar instanceof p0) {
            copyOnWriteArrayList.add(tVar);
        }
        if (this.f1392v != null) {
            c0();
        }
        if (tVar instanceof androidx.activity.w) {
            androidx.activity.v onBackPressedDispatcher = tVar.D.getOnBackPressedDispatcher();
            this.f1377g = onBackPressedDispatcher;
            onBackPressedDispatcher.a(rVar != null ? rVar : tVar, this.f1378h);
        }
        int i9 = 0;
        if (rVar != null) {
            o0 o0Var = rVar.K.L;
            HashMap map = o0Var.f1422e;
            o0 o0Var2 = (o0) map.get(rVar.f1463w);
            if (o0Var2 == null) {
                o0Var2 = new o0(o0Var.f1424g);
                map.put(rVar.f1463w, o0Var2);
            }
            this.L = o0Var2;
        } else {
            this.L = tVar instanceof androidx.lifecycle.z0 ? (o0) new d.e(tVar.D.getViewModelStore(), o0.f1420j, 0).g(o0.class) : new o0(false);
        }
        this.L.f1426i = K();
        this.f1373c.f4736d = this.L;
        t tVar2 = this.f1390t;
        int i10 = 2;
        if ((tVar2 instanceof t3.e) && rVar == null) {
            t3.c savedStateRegistry = tVar2.D.getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new androidx.activity.d(2, this));
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                S(bundleA);
            }
        }
        t tVar3 = this.f1390t;
        if (tVar3 instanceof androidx.activity.result.i) {
            androidx.activity.result.h activityResultRegistry = tVar3.D.getActivityResultRegistry();
            String str = "FragmentManager:" + (rVar != null ? a2.a.q(new StringBuilder(), rVar.f1463w, ":") : "");
            this.z = activityResultRegistry.d(a2.a.n(str, "StartActivityForResult"), new b.c(), new a0(this, i10));
            this.A = activityResultRegistry.d(a2.a.n(str, "StartIntentSenderForResult"), new f0(), new a0(this, 3));
            this.B = activityResultRegistry.d(a2.a.n(str, "RequestPermissions"), new b.b(), new a0(this, i9));
        }
        t tVar4 = this.f1390t;
        if (tVar4 instanceof i2.k) {
            tVar4.W(this.f1384n);
        }
        t tVar5 = this.f1390t;
        if (tVar5 instanceof i2.l) {
            tVar5.Z(this.f1385o);
        }
        t tVar6 = this.f1390t;
        if (tVar6 instanceof h2.q) {
            tVar6.X(this.f1386p);
        }
        t tVar7 = this.f1390t;
        if (tVar7 instanceof h2.r) {
            tVar7.Y(this.f1387q);
        }
        t tVar8 = this.f1390t;
        if ((tVar8 instanceof r2.n) && rVar == null) {
            tVar8.V(this.f1388r);
        }
    }

    public final void b0(IllegalArgumentException illegalArgumentException) {
        Log.e("FragmentManager", illegalArgumentException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new c1());
        t tVar = this.f1390t;
        try {
            if (tVar != null) {
                tVar.D.dump("  ", null, printWriter, new String[0]);
            } else {
                u("  ", null, printWriter, new String[0]);
            }
            throw illegalArgumentException;
        } catch (Exception e9) {
            Log.e("FragmentManager", "Failed dumping state", e9);
            throw illegalArgumentException;
        }
    }

    public final void c(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "attach: " + rVar);
        }
        if (rVar.S) {
            rVar.S = false;
            if (rVar.C) {
                return;
            }
            this.f1373c.e(rVar);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "add from attach: " + rVar);
            }
            if (H(rVar)) {
                this.D = true;
            }
        }
    }

    public final void c0() {
        synchronized (this.f1371a) {
            try {
                if (!this.f1371a.isEmpty()) {
                    b0 b0Var = this.f1378h;
                    b0Var.f562a = true;
                    i7.a aVar = b0Var.f564c;
                    if (aVar != null) {
                        aVar.invoke();
                    }
                    return;
                }
                b0 b0Var2 = this.f1378h;
                ArrayList arrayList = this.f1374d;
                b0Var2.f562a = arrayList != null && arrayList.size() > 0 && J(this.f1392v);
                i7.a aVar2 = b0Var2.f564c;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        this.f1372b = false;
        this.J.clear();
        this.I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f1373c.j().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((r0) it.next()).f1468c.W;
            if (viewGroup != null) {
                hashSet.add(f1.f(viewGroup, F()));
            }
        }
        return hashSet;
    }

    public final r0 f(r rVar) {
        String str = rVar.f1463w;
        h.h hVar = this.f1373c;
        r0 r0Var = (r0) ((HashMap) hVar.f4733a).get(str);
        if (r0Var != null) {
            return r0Var;
        }
        r0 r0Var2 = new r0(this.f1382l, hVar, rVar);
        r0Var2.m(this.f1390t.A.getClassLoader());
        r0Var2.f1470e = this.f1389s;
        return r0Var2;
    }

    public final void g(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "detach: " + rVar);
        }
        if (rVar.S) {
            return;
        }
        rVar.S = true;
        if (rVar.C) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "remove from detach: " + rVar);
            }
            this.f1373c.q(rVar);
            if (H(rVar)) {
                this.D = true;
            }
            Y(rVar);
        }
    }

    public final void h(Configuration configuration) {
        for (r rVar : this.f1373c.l()) {
            if (rVar != null) {
                rVar.onConfigurationChanged(configuration);
                rVar.M.h(configuration);
            }
        }
    }

    public final boolean i() {
        if (this.f1389s < 1) {
            return false;
        }
        for (r rVar : this.f1373c.l()) {
            if (rVar != null && !rVar.R && rVar.M.i()) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.f1389s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (r rVar : this.f1373c.l()) {
            if (rVar != null && I(rVar) && !rVar.R && rVar.M.j()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(rVar);
                z = true;
            }
        }
        if (this.f1375e != null) {
            for (int i9 = 0; i9 < this.f1375e.size(); i9++) {
                r rVar2 = (r) this.f1375e.get(i9);
                if (arrayList == null || !arrayList.contains(rVar2)) {
                    rVar2.getClass();
                }
            }
        }
        this.f1375e = arrayList;
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd A[LOOP:3: B:41:0x00d7->B:43:0x00dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:57:0x011a  */
    /* JADX WARN: Code duplicated, block: B:58:0x011e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0074, please report this as an issue */
    public final void k() {
        boolean zIsChangingConfigurations;
        t tVar;
        t tVar2;
        t tVar3;
        t tVar4;
        t tVar5;
        androidx.activity.result.e eVar;
        int i9;
        String str;
        androidx.activity.result.h hVar;
        int i10;
        String str2;
        androidx.activity.result.h hVar2;
        int i11;
        String str3;
        androidx.activity.result.h hVar3;
        Iterator it;
        Iterator it2;
        this.G = true;
        x(true);
        Iterator it3 = e().iterator();
        while (it3.hasNext()) {
            ((f1) it3.next()).e();
        }
        t tVar6 = this.f1390t;
        boolean z = tVar6 instanceof androidx.lifecycle.z0;
        h.h hVar4 = this.f1373c;
        if (!z) {
            Context context = tVar6.A;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            } else {
                it2 = this.f1380j.values().iterator();
                while (it2.hasNext()) {
                    for (String str4 : ((c) it2.next()).f1315s) {
                        o0 o0Var = (o0) hVar4.f4736d;
                        o0Var.getClass();
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str4);
                        }
                        o0Var.e(str4);
                    }
                }
            }
            t(-1);
            tVar = this.f1390t;
            if (tVar instanceof i2.l) {
                tVar.e0(this.f1385o);
            }
            tVar2 = this.f1390t;
            if (tVar2 instanceof i2.k) {
                tVar2.b0(this.f1384n);
            }
            tVar3 = this.f1390t;
            if (tVar3 instanceof h2.q) {
                tVar3.c0(this.f1386p);
            }
            tVar4 = this.f1390t;
            if (tVar4 instanceof h2.r) {
                tVar4.d0(this.f1387q);
            }
            tVar5 = this.f1390t;
            if (tVar5 instanceof r2.n) {
                tVar5.a0(this.f1388r);
            }
            this.f1390t = null;
            this.f1391u = null;
            this.f1392v = null;
            if (this.f1377g != null) {
                it = this.f1378h.f563b.iterator();
                while (it.hasNext()) {
                    ((androidx.activity.a) it.next()).cancel();
                }
                this.f1377g = null;
            }
            eVar = this.z;
            if (eVar != null) {
                i9 = eVar.f574a;
                str = eVar.f575b;
                hVar = eVar.f577d;
                switch (i9) {
                    case 0:
                        hVar.f(str);
                        break;
                    default:
                        hVar.f(str);
                        break;
                }
                androidx.activity.result.e eVar2 = this.A;
                i10 = eVar2.f574a;
                str2 = eVar2.f575b;
                hVar2 = eVar2.f577d;
                switch (i10) {
                    case 0:
                        hVar2.f(str2);
                        break;
                    default:
                        hVar2.f(str2);
                        break;
                }
                androidx.activity.result.e eVar3 = this.B;
                i11 = eVar3.f574a;
                str3 = eVar3.f575b;
                hVar3 = eVar3.f577d;
                switch (i11) {
                    case 0:
                        hVar3.f(str3);
                        break;
                    default:
                        hVar3.f(str3);
                        break;
                }
            }
        }
        zIsChangingConfigurations = ((o0) hVar4.f4736d).f1425h;
        if (zIsChangingConfigurations) {
            it2 = this.f1380j.values().iterator();
            while (it2.hasNext()) {
                while (r1.hasNext()) {
                    o0 o0Var2 = (o0) hVar4.f4736d;
                    o0Var2.getClass();
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str4);
                    }
                    o0Var2.e(str4);
                }
            }
        }
        t(-1);
        tVar = this.f1390t;
        if (tVar instanceof i2.l) {
            tVar.e0(this.f1385o);
        }
        tVar2 = this.f1390t;
        if (tVar2 instanceof i2.k) {
            tVar2.b0(this.f1384n);
        }
        tVar3 = this.f1390t;
        if (tVar3 instanceof h2.q) {
            tVar3.c0(this.f1386p);
        }
        tVar4 = this.f1390t;
        if (tVar4 instanceof h2.r) {
            tVar4.d0(this.f1387q);
        }
        tVar5 = this.f1390t;
        if (tVar5 instanceof r2.n) {
            tVar5.a0(this.f1388r);
        }
        this.f1390t = null;
        this.f1391u = null;
        this.f1392v = null;
        if (this.f1377g != null) {
            it = this.f1378h.f563b.iterator();
            while (it.hasNext()) {
                ((androidx.activity.a) it.next()).cancel();
            }
            this.f1377g = null;
        }
        eVar = this.z;
        if (eVar != null) {
            i9 = eVar.f574a;
            str = eVar.f575b;
            hVar = eVar.f577d;
            switch (i9) {
                case 0:
                    hVar.f(str);
                    break;
                default:
                    hVar.f(str);
                    break;
            }
            androidx.activity.result.e eVar4 = this.A;
            i10 = eVar4.f574a;
            str2 = eVar4.f575b;
            hVar2 = eVar4.f577d;
            switch (i10) {
                case 0:
                    hVar2.f(str2);
                    break;
                default:
                    hVar2.f(str2);
                    break;
            }
            androidx.activity.result.e eVar5 = this.B;
            i11 = eVar5.f574a;
            str3 = eVar5.f575b;
            hVar3 = eVar5.f577d;
            switch (i11) {
                case 0:
                    hVar3.f(str3);
                    break;
                default:
                    hVar3.f(str3);
                    break;
            }
        }
    }

    public final void l() {
        for (r rVar : this.f1373c.l()) {
            if (rVar != null) {
                rVar.onLowMemory();
                rVar.M.l();
            }
        }
    }

    public final void m(boolean z) {
        for (r rVar : this.f1373c.l()) {
            if (rVar != null) {
                rVar.M.m(z);
            }
        }
    }

    public final void n() {
        for (r rVar : this.f1373c.k()) {
            if (rVar != null) {
                rVar.j();
                rVar.M.n();
            }
        }
    }

    public final boolean o() {
        if (this.f1389s < 1) {
            return false;
        }
        for (r rVar : this.f1373c.l()) {
            if (rVar != null && !rVar.R && rVar.M.o()) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        if (this.f1389s < 1) {
            return;
        }
        for (r rVar : this.f1373c.l()) {
            if (rVar != null && !rVar.R) {
                rVar.M.p();
            }
        }
    }

    public final void q(r rVar) {
        if (rVar != null) {
            if (rVar.equals(this.f1373c.g(rVar.f1463w))) {
                rVar.K.getClass();
                boolean zJ = J(rVar);
                Boolean bool = rVar.B;
                if (bool == null || bool.booleanValue() != zJ) {
                    rVar.B = Boolean.valueOf(zJ);
                    rVar.u(zJ);
                    l0 l0Var = rVar.M;
                    l0Var.c0();
                    l0Var.q(l0Var.f1393w);
                }
            }
        }
    }

    public final void r(boolean z) {
        for (r rVar : this.f1373c.l()) {
            if (rVar != null) {
                rVar.M.r(z);
            }
        }
    }

    public final boolean s() {
        boolean z = false;
        if (this.f1389s < 1) {
            return false;
        }
        for (r rVar : this.f1373c.l()) {
            if (rVar != null && I(rVar) && !rVar.R && rVar.M.s()) {
                z = true;
            }
        }
        return z;
    }

    public final void t(int i9) {
        try {
            this.f1372b = true;
            for (r0 r0Var : ((HashMap) this.f1373c.f4733a).values()) {
                if (r0Var != null) {
                    r0Var.f1470e = i9;
                }
            }
            L(i9, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((f1) it.next()).e();
            }
            this.f1372b = false;
            x(true);
        } catch (Throwable th) {
            this.f1372b = false;
            throw th;
        }
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        r rVar = this.f1392v;
        if (rVar == null) {
            t tVar = this.f1390t;
            if (tVar != null) {
                sb.append(tVar.getClass().getSimpleName());
                sb.append("{");
                obj = this.f1390t;
            } else {
                sb.append("null");
            }
            sb.append("}}");
            return sb.toString();
        }
        sb.append(rVar.getClass().getSimpleName());
        sb.append("{");
        obj = this.f1392v;
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public final void u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String strN = a2.a.n(str, "    ");
        h.h hVar = this.f1373c;
        hVar.getClass();
        String str3 = str + "    ";
        if (!((HashMap) hVar.f4733a).isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (r0 r0Var : ((HashMap) hVar.f4733a).values()) {
                printWriter.print(str);
                if (r0Var != null) {
                    r rVar = r0Var.f1468c;
                    printWriter.println(rVar);
                    rVar.getClass();
                    printWriter.print(str3);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(rVar.O));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(rVar.P));
                    printWriter.print(" mTag=");
                    printWriter.println(rVar.Q);
                    printWriter.print(str3);
                    printWriter.print("mState=");
                    printWriter.print(rVar.f1459s);
                    printWriter.print(" mWho=");
                    printWriter.print(rVar.f1463w);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(rVar.J);
                    printWriter.print(str3);
                    printWriter.print("mAdded=");
                    printWriter.print(rVar.C);
                    printWriter.print(" mRemoving=");
                    printWriter.print(rVar.D);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(rVar.F);
                    printWriter.print(" mInLayout=");
                    printWriter.println(rVar.G);
                    printWriter.print(str3);
                    printWriter.print("mHidden=");
                    printWriter.print(rVar.R);
                    printWriter.print(" mDetached=");
                    printWriter.print(rVar.S);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(rVar.U);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str3);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(rVar.T);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(rVar.Z);
                    if (rVar.K != null) {
                        printWriter.print(str3);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(rVar.K);
                    }
                    if (rVar.L != null) {
                        printWriter.print(str3);
                        printWriter.print("mHost=");
                        printWriter.println(rVar.L);
                    }
                    if (rVar.N != null) {
                        printWriter.print(str3);
                        printWriter.print("mParentFragment=");
                        printWriter.println(rVar.N);
                    }
                    if (rVar.f1464x != null) {
                        printWriter.print(str3);
                        printWriter.print("mArguments=");
                        printWriter.println(rVar.f1464x);
                    }
                    if (rVar.f1460t != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(rVar.f1460t);
                    }
                    if (rVar.f1461u != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(rVar.f1461u);
                    }
                    if (rVar.f1462v != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(rVar.f1462v);
                    }
                    Object objG = rVar.f1465y;
                    if (objG == null) {
                        k0 k0Var = rVar.K;
                        objG = (k0Var == null || (str2 = rVar.z) == null) ? null : k0Var.f1373c.g(str2);
                    }
                    if (objG != null) {
                        printWriter.print(str3);
                        printWriter.print("mTarget=");
                        printWriter.print(objG);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(rVar.A);
                    }
                    printWriter.print(str3);
                    printWriter.print("mPopDirection=");
                    p pVar = rVar.f1448a0;
                    printWriter.println(pVar == null ? false : pVar.f1427a);
                    p pVar2 = rVar.f1448a0;
                    if (pVar2 != null && pVar2.f1428b != 0) {
                        printWriter.print(str3);
                        printWriter.print("getEnterAnim=");
                        p pVar3 = rVar.f1448a0;
                        printWriter.println(pVar3 == null ? 0 : pVar3.f1428b);
                    }
                    p pVar4 = rVar.f1448a0;
                    if (pVar4 != null && pVar4.f1429c != 0) {
                        printWriter.print(str3);
                        printWriter.print("getExitAnim=");
                        p pVar5 = rVar.f1448a0;
                        printWriter.println(pVar5 == null ? 0 : pVar5.f1429c);
                    }
                    p pVar6 = rVar.f1448a0;
                    if (pVar6 != null && pVar6.f1430d != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopEnterAnim=");
                        p pVar7 = rVar.f1448a0;
                        printWriter.println(pVar7 == null ? 0 : pVar7.f1430d);
                    }
                    p pVar8 = rVar.f1448a0;
                    if (pVar8 != null && pVar8.f1431e != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopExitAnim=");
                        p pVar9 = rVar.f1448a0;
                        printWriter.println(pVar9 == null ? 0 : pVar9.f1431e);
                    }
                    if (rVar.W != null) {
                        printWriter.print(str3);
                        printWriter.print("mContainer=");
                        printWriter.println(rVar.W);
                    }
                    if (rVar.X != null) {
                        printWriter.print(str3);
                        printWriter.print("mView=");
                        printWriter.println(rVar.X);
                    }
                    if (rVar.e() != null) {
                        o.l lVar = ((i3.b) new d.e(rVar.getViewModelStore(), i3.b.f5225e, 0).g(i3.b.class)).f5226d;
                        if (lVar.h() > 0) {
                            printWriter.print(str3);
                            printWriter.println("Loaders:");
                            if (lVar.h() > 0) {
                                a2.a.v(lVar.i(0));
                                printWriter.print(str3);
                                printWriter.print("  #");
                                printWriter.print(lVar.f(0));
                                printWriter.print(": ");
                                throw null;
                            }
                        }
                    }
                    printWriter.print(str3);
                    printWriter.println("Child " + rVar.M + ":");
                    rVar.M.u(a2.a.n(str3, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = ((ArrayList) hVar.f4735c).size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i9 = 0; i9 < size3; i9++) {
                r rVar2 = (r) ((ArrayList) hVar.f4735c).get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(rVar2.toString());
            }
        }
        ArrayList arrayList = this.f1375e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                r rVar3 = (r) this.f1375e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(rVar3.toString());
            }
        }
        ArrayList arrayList2 = this.f1374d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = (a) this.f1374d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.f(strN, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f1379i.get());
        synchronized (this.f1371a) {
            try {
                int size4 = this.f1371a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size4; i12++) {
                        Object obj = (h0) this.f1371a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1390t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1391u);
        if (this.f1392v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1392v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1389s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void v(h0 h0Var, boolean z) {
        if (!z) {
            if (this.f1390t == null) {
                if (!this.G) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (K()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1371a) {
            try {
                if (this.f1390t == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f1371a.add(h0Var);
                    U();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(boolean z) {
        if (this.f1372b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1390t == null) {
            if (!this.G) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1390t.B.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && K()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean x(boolean z) {
        w(z);
        boolean z8 = false;
        while (true) {
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = this.J;
            synchronized (this.f1371a) {
                if (this.f1371a.isEmpty()) {
                    break;
                }
                try {
                    int size = this.f1371a.size();
                    boolean zA = false;
                    for (int i9 = 0; i9 < size; i9++) {
                        zA |= ((h0) this.f1371a.get(i9)).a(arrayList, arrayList2);
                    }
                    this.f1371a.clear();
                    this.f1390t.B.removeCallbacks(this.M);
                    if (!zA) {
                        break;
                    }
                    z8 = true;
                    this.f1372b = true;
                    try {
                        R(this.I, this.J);
                        d();
                    } catch (Throwable th) {
                        d();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.f1371a.clear();
                    this.f1390t.B.removeCallbacks(this.M);
                    throw th2;
                }
            }
        }
        c0();
        if (this.H) {
            this.H = false;
            a0();
        }
        ((HashMap) this.f1373c.f4733a).values().removeAll(Collections.singleton(null));
        return z8;
    }

    public final void y(h0 h0Var, boolean z) {
        if (z && (this.f1390t == null || this.G)) {
            return;
        }
        w(z);
        if (h0Var.a(this.I, this.J)) {
            this.f1372b = true;
            try {
                R(this.I, this.J);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        c0();
        if (this.H) {
            this.H = false;
            a0();
        }
        ((HashMap) this.f1373c.f4733a).values().removeAll(Collections.singleton(null));
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0167  */
    public final void z(ArrayList arrayList, ArrayList arrayList2, int i9, int i10) {
        ViewGroup viewGroup;
        h.h hVar;
        h.h hVar2;
        h.h hVar3;
        int i11;
        r rVar;
        int i12;
        ArrayList arrayList3 = arrayList;
        boolean z = ((a) arrayList3.get(i9)).f1295p;
        ArrayList arrayList4 = this.K;
        if (arrayList4 == null) {
            this.K = new ArrayList();
        } else {
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.K;
        h.h hVar4 = this.f1373c;
        arrayList5.addAll(hVar4.l());
        r rVar2 = this.f1393w;
        int i13 = i9;
        boolean z8 = false;
        while (true) {
            int i14 = 1;
            if (i13 >= i10) {
                h.h hVar5 = hVar4;
                this.K.clear();
                if (!z && this.f1389s >= 1) {
                    for (int i15 = i9; i15 < i10; i15++) {
                        Iterator it = ((a) arrayList.get(i15)).f1280a.iterator();
                        while (it.hasNext()) {
                            r rVar3 = ((s0) it.next()).f1474b;
                            if (rVar3 == null || rVar3.K == null) {
                                hVar = hVar5;
                            } else {
                                hVar = hVar5;
                                hVar.n(f(rVar3));
                            }
                            hVar5 = hVar;
                        }
                    }
                }
                for (int i16 = i9; i16 < i10; i16++) {
                    a aVar = (a) arrayList.get(i16);
                    if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                        aVar.c(-1);
                        for (int size = aVar.f1280a.size() - 1; size >= 0; size--) {
                            s0 s0Var = (s0) aVar.f1280a.get(size);
                            r rVar4 = s0Var.f1474b;
                            if (rVar4 != null) {
                                rVar4.E = aVar.f1299t;
                                if (rVar4.f1448a0 != null) {
                                    rVar4.b().f1427a = true;
                                }
                                int i17 = aVar.f1285f;
                                int i18 = 8194;
                                if (i17 != 4097) {
                                    if (i17 != 8194) {
                                        i18 = 4100;
                                        if (i17 != 8197) {
                                            i18 = i17 != 4099 ? i17 != 4100 ? 0 : 8197 : 4099;
                                        }
                                    } else {
                                        i18 = 4097;
                                    }
                                }
                                if (rVar4.f1448a0 != null || i18 != 0) {
                                    rVar4.b();
                                    rVar4.f1448a0.f1432f = i18;
                                }
                                ArrayList arrayList6 = aVar.f1294o;
                                ArrayList arrayList7 = aVar.f1293n;
                                rVar4.b();
                                p pVar = rVar4.f1448a0;
                                pVar.f1433g = arrayList6;
                                pVar.f1434h = arrayList7;
                            }
                            int i19 = s0Var.f1473a;
                            k0 k0Var = aVar.f1296q;
                            switch (i19) {
                                case 1:
                                    rVar4.F(s0Var.f1476d, s0Var.f1477e, s0Var.f1478f, s0Var.f1479g);
                                    k0Var.V(rVar4, true);
                                    k0Var.Q(rVar4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + s0Var.f1473a);
                                case 3:
                                    rVar4.F(s0Var.f1476d, s0Var.f1477e, s0Var.f1478f, s0Var.f1479g);
                                    k0Var.a(rVar4);
                                    break;
                                case 4:
                                    rVar4.F(s0Var.f1476d, s0Var.f1477e, s0Var.f1478f, s0Var.f1479g);
                                    k0Var.getClass();
                                    Z(rVar4);
                                    break;
                                case 5:
                                    rVar4.F(s0Var.f1476d, s0Var.f1477e, s0Var.f1478f, s0Var.f1479g);
                                    k0Var.V(rVar4, true);
                                    k0Var.G(rVar4);
                                    break;
                                case 6:
                                    rVar4.F(s0Var.f1476d, s0Var.f1477e, s0Var.f1478f, s0Var.f1479g);
                                    k0Var.c(rVar4);
                                    break;
                                case 7:
                                    rVar4.F(s0Var.f1476d, s0Var.f1477e, s0Var.f1478f, s0Var.f1479g);
                                    k0Var.V(rVar4, true);
                                    k0Var.g(rVar4);
                                    break;
                                case NezukoMenu.$stable /* 8 */:
                                    k0Var.X(null);
                                    break;
                                case 9:
                                    k0Var.X(rVar4);
                                    break;
                                case 10:
                                    k0Var.W(rVar4, s0Var.f1480h);
                                    break;
                            }
                        }
                    } else {
                        aVar.c(1);
                        int size2 = aVar.f1280a.size();
                        for (int i20 = 0; i20 < size2; i20++) {
                            s0 s0Var2 = (s0) aVar.f1280a.get(i20);
                            r rVar5 = s0Var2.f1474b;
                            if (rVar5 != null) {
                                rVar5.E = aVar.f1299t;
                                if (rVar5.f1448a0 != null) {
                                    rVar5.b().f1427a = false;
                                }
                                int i21 = aVar.f1285f;
                                if (rVar5.f1448a0 != null || i21 != 0) {
                                    rVar5.b();
                                    rVar5.f1448a0.f1432f = i21;
                                }
                                ArrayList arrayList8 = aVar.f1293n;
                                ArrayList arrayList9 = aVar.f1294o;
                                rVar5.b();
                                p pVar2 = rVar5.f1448a0;
                                pVar2.f1433g = arrayList8;
                                pVar2.f1434h = arrayList9;
                            }
                            int i22 = s0Var2.f1473a;
                            k0 k0Var2 = aVar.f1296q;
                            switch (i22) {
                                case 1:
                                    rVar5.F(s0Var2.f1476d, s0Var2.f1477e, s0Var2.f1478f, s0Var2.f1479g);
                                    k0Var2.V(rVar5, false);
                                    k0Var2.a(rVar5);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + s0Var2.f1473a);
                                case 3:
                                    rVar5.F(s0Var2.f1476d, s0Var2.f1477e, s0Var2.f1478f, s0Var2.f1479g);
                                    k0Var2.Q(rVar5);
                                    break;
                                case 4:
                                    rVar5.F(s0Var2.f1476d, s0Var2.f1477e, s0Var2.f1478f, s0Var2.f1479g);
                                    k0Var2.G(rVar5);
                                    break;
                                case 5:
                                    rVar5.F(s0Var2.f1476d, s0Var2.f1477e, s0Var2.f1478f, s0Var2.f1479g);
                                    k0Var2.V(rVar5, false);
                                    Z(rVar5);
                                    break;
                                case 6:
                                    rVar5.F(s0Var2.f1476d, s0Var2.f1477e, s0Var2.f1478f, s0Var2.f1479g);
                                    k0Var2.g(rVar5);
                                    break;
                                case 7:
                                    rVar5.F(s0Var2.f1476d, s0Var2.f1477e, s0Var2.f1478f, s0Var2.f1479g);
                                    k0Var2.V(rVar5, false);
                                    k0Var2.c(rVar5);
                                    break;
                                case NezukoMenu.$stable /* 8 */:
                                    k0Var2.X(rVar5);
                                    break;
                                case 9:
                                    k0Var2.X(null);
                                    break;
                                case 10:
                                    k0Var2.W(rVar5, s0Var2.f1481i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i10 - 1)).booleanValue();
                for (int i23 = i9; i23 < i10; i23++) {
                    a aVar2 = (a) arrayList.get(i23);
                    if (zBooleanValue) {
                        for (int size3 = aVar2.f1280a.size() - 1; size3 >= 0; size3--) {
                            r rVar6 = ((s0) aVar2.f1280a.get(size3)).f1474b;
                            if (rVar6 != null) {
                                f(rVar6).k();
                            }
                        }
                    } else {
                        Iterator it2 = aVar2.f1280a.iterator();
                        while (it2.hasNext()) {
                            r rVar7 = ((s0) it2.next()).f1474b;
                            if (rVar7 != null) {
                                f(rVar7).k();
                            }
                        }
                    }
                }
                L(this.f1389s, true);
                HashSet<f1> hashSet = new HashSet();
                for (int i24 = i9; i24 < i10; i24++) {
                    Iterator it3 = ((a) arrayList.get(i24)).f1280a.iterator();
                    while (it3.hasNext()) {
                        r rVar8 = ((s0) it3.next()).f1474b;
                        if (rVar8 != null && (viewGroup = rVar8.W) != null) {
                            hashSet.add(f1.f(viewGroup, F()));
                        }
                    }
                }
                for (f1 f1Var : hashSet) {
                    f1Var.f1352d = zBooleanValue;
                    f1Var.g();
                    f1Var.c();
                }
                for (int i25 = i9; i25 < i10; i25++) {
                    a aVar3 = (a) arrayList.get(i25);
                    if (((Boolean) arrayList2.get(i25)).booleanValue() && aVar3.f1298s >= 0) {
                        aVar3.f1298s = -1;
                    }
                    aVar3.getClass();
                }
                return;
            }
            a aVar4 = (a) arrayList3.get(i13);
            if (((Boolean) arrayList2.get(i13)).booleanValue()) {
                hVar2 = hVar4;
                int i26 = 1;
                ArrayList arrayList10 = this.K;
                int size4 = aVar4.f1280a.size() - 1;
                while (size4 >= 0) {
                    s0 s0Var3 = (s0) aVar4.f1280a.get(size4);
                    int i27 = s0Var3.f1473a;
                    if (i27 != i26) {
                        if (i27 != 3) {
                            switch (i27) {
                                case 6:
                                    arrayList10.add(s0Var3.f1474b);
                                    break;
                                case NezukoMenu.$stable /* 8 */:
                                    rVar2 = null;
                                    break;
                                case 9:
                                    rVar2 = s0Var3.f1474b;
                                    break;
                                case 10:
                                    s0Var3.f1481i = s0Var3.f1480h;
                                    break;
                            }
                        } else {
                            arrayList10.add(s0Var3.f1474b);
                        }
                        size4--;
                        i26 = 1;
                    }
                    arrayList10.remove(s0Var3.f1474b);
                    size4--;
                    i26 = 1;
                }
            } else {
                ArrayList arrayList11 = this.K;
                int i28 = 0;
                while (i28 < aVar4.f1280a.size()) {
                    s0 s0Var4 = (s0) aVar4.f1280a.get(i28);
                    int i29 = s0Var4.f1473a;
                    if (i29 == i14) {
                        hVar3 = hVar4;
                        i11 = 1;
                        rVar = s0Var4.f1474b;
                        arrayList11.add(rVar);
                    } else {
                        if (i29 != 2) {
                            if (i29 == 3 || i29 == 6) {
                                arrayList11.remove(s0Var4.f1474b);
                                r rVar9 = s0Var4.f1474b;
                                if (rVar9 == rVar2) {
                                    aVar4.f1280a.add(i28, new s0(9, rVar9));
                                    i28++;
                                    hVar3 = hVar4;
                                    i11 = 1;
                                    rVar2 = null;
                                }
                            } else {
                                if (i29 != 7) {
                                    if (i29 == 8) {
                                        aVar4.f1280a.add(i28, new s0(9, rVar2, 0));
                                        s0Var4.f1475c = true;
                                        i28++;
                                        rVar2 = s0Var4.f1474b;
                                    }
                                }
                                hVar3 = hVar4;
                                i11 = 1;
                                rVar = s0Var4.f1474b;
                                arrayList11.add(rVar);
                            }
                            hVar3 = hVar4;
                        } else {
                            rVar = s0Var4.f1474b;
                            int i30 = rVar.P;
                            int size5 = arrayList11.size() - 1;
                            boolean z9 = false;
                            while (size5 >= 0) {
                                r rVar10 = (r) arrayList11.get(size5);
                                h.h hVar6 = hVar4;
                                if (rVar10.P != i30) {
                                    i30 = i30;
                                } else if (rVar10 == rVar) {
                                    i30 = i30;
                                    z9 = true;
                                } else {
                                    if (rVar10 == rVar2) {
                                        i12 = 0;
                                        aVar4.f1280a.add(i28, new s0(9, rVar10, 0));
                                        i28++;
                                        rVar2 = null;
                                    } else {
                                        i12 = 0;
                                    }
                                    s0 s0Var5 = new s0(3, rVar10, i12);
                                    s0Var5.f1476d = s0Var4.f1476d;
                                    s0Var5.f1478f = s0Var4.f1478f;
                                    s0Var5.f1477e = s0Var4.f1477e;
                                    s0Var5.f1479g = s0Var4.f1479g;
                                    aVar4.f1280a.add(i28, s0Var5);
                                    arrayList11.remove(rVar10);
                                    i28++;
                                }
                                size5--;
                                hVar4 = hVar6;
                                i30 = i30;
                            }
                            hVar3 = hVar4;
                            if (z9) {
                                aVar4.f1280a.remove(i28);
                                i28--;
                            } else {
                                i11 = 1;
                                s0Var4.f1473a = 1;
                                s0Var4.f1475c = true;
                                arrayList11.add(rVar);
                            }
                        }
                        i11 = 1;
                    }
                    i28 += i11;
                    hVar4 = hVar3;
                    i14 = 1;
                }
                hVar2 = hVar4;
            }
            z8 = z8 || aVar4.f1286g;
            i13++;
            arrayList3 = arrayList;
            hVar4 = hVar2;
        }
    }
}
