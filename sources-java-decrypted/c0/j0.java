package c0;

import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements n0 {
    public final d0.d A;
    public final ArrayList B;
    public final ArrayList C;
    public final d0.d D;
    public d0.b E;
    public boolean F;
    public final d0 G;
    public boolean H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g0 f2517s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f2518t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicReference f2519u = new AtomicReference(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f2520v = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final HashSet f2521w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final i2 f2522x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d0.d f2523y;
    public final HashSet z;

    public j0(g0 g0Var, a aVar) {
        this.f2517s = g0Var;
        this.f2518t = aVar;
        HashSet hashSet = new HashSet();
        this.f2521w = hashSet;
        i2 i2Var = new i2();
        this.f2522x = i2Var;
        this.f2523y = new d0.d();
        this.z = new HashSet();
        this.A = new d0.d();
        ArrayList arrayList = new ArrayList();
        this.B = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.C = arrayList2;
        this.D = new d0.d();
        this.E = new d0.b();
        d0 d0Var = new d0(aVar, g0Var, i2Var, hashSet, arrayList, arrayList2, this);
        g0Var.j(d0Var);
        this.G = d0Var;
        boolean z = g0Var instanceof b2;
        int i9 = i.f2503a;
    }

    public static final void d(j0 j0Var, boolean z, j7.s sVar, Object obj) {
        j0 j0Var2;
        int iQ;
        HashSet hashSet;
        d0.d dVar = j0Var.f2523y;
        int iD = dVar.d(obj);
        if (iD >= 0) {
            d0.c cVarG = dVar.g(iD);
            int i9 = cVarG.f3795s;
            for (int i10 = 0; i10 < i9; i10++) {
                u1 u1Var = (u1) cVarG.get(i10);
                if (!j0Var.D.e(obj, u1Var) && (j0Var2 = u1Var.f2630b) != null && (iQ = j0Var2.q(u1Var, obj)) != 0 && iQ != 1) {
                    if (u1Var.f2635g == null || z) {
                        hashSet = (HashSet) sVar.f5715s;
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            sVar.f5715s = hashSet;
                        }
                    } else {
                        hashSet = j0Var.z;
                    }
                    hashSet.add(u1Var);
                }
            }
        }
    }

    @Override // c0.f0
    public final void a() {
        synchronized (this.f2520v) {
            try {
                if (!this.H) {
                    this.H = true;
                    int i9 = i.f2503a;
                    ArrayList arrayList = this.G.I;
                    if (arrayList != null) {
                        h(arrayList);
                    }
                    boolean z = this.f2522x.f2511t > 0;
                    if (z || (true ^ this.f2521w.isEmpty())) {
                        i0 i0Var = new i0(this.f2521w);
                        if (z) {
                            l2 l2VarG = this.f2522x.g();
                            try {
                                e0.D(l2VarG, i0Var);
                                l2VarG.f();
                                this.f2518t.clear();
                                i0Var.c();
                                i0Var.b();
                            } catch (Throwable th) {
                                l2VarG.f();
                                throw th;
                            }
                        }
                        i0Var.a();
                    }
                    this.G.m();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f2517s.m(this);
    }

    public final void b() {
        this.f2519u.set(null);
        this.B.clear();
        this.C.clear();
        this.f2521w.clear();
    }

    public final void c(Set set, boolean z) {
        HashSet hashSet;
        j7.s sVar = new j7.s();
        for (Object obj : set) {
            if (obj instanceof u1) {
                u1 u1Var = (u1) obj;
                j0 j0Var = u1Var.f2630b;
                if (j0Var != null) {
                    j0Var.q(u1Var, null);
                }
            } else {
                d(this, z, sVar, obj);
                d0.d dVar = this.A;
                int iD = dVar.d(obj);
                if (iD >= 0) {
                    d0.c cVarG = dVar.g(iD);
                    int i9 = cVarG.f3795s;
                    for (int i10 = 0; i10 < i9; i10++) {
                        d(this, z, sVar, (t0) cVarG.get(i10));
                    }
                }
            }
        }
        d0.d dVar2 = this.f2523y;
        if (z) {
            HashSet hashSet2 = this.z;
            if (!hashSet2.isEmpty()) {
                int i11 = dVar2.f3797a;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    int i14 = ((int[]) dVar2.f3798b)[i13];
                    d0.c cVar = ((d0.c[]) dVar2.f3800d)[i14];
                    v4.d.j(cVar);
                    int i15 = cVar.f3795s;
                    int i16 = 0;
                    for (int i17 = 0; i17 < i15; i17++) {
                        Object obj2 = cVar.f3796t[i17];
                        v4.d.k(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                        u1 u1Var2 = (u1) obj2;
                        if (!hashSet2.contains(u1Var2) && ((hashSet = (HashSet) sVar.f5715s) == null || !hashSet.contains(u1Var2))) {
                            if (i16 != i17) {
                                cVar.f3796t[i16] = obj2;
                            }
                            i16++;
                        }
                    }
                    int i18 = cVar.f3795s;
                    for (int i19 = i16; i19 < i18; i19++) {
                        cVar.f3796t[i19] = null;
                    }
                    cVar.f3795s = i16;
                    if (i16 > 0) {
                        if (i12 != i13) {
                            int[] iArr = (int[]) dVar2.f3798b;
                            int i20 = iArr[i12];
                            iArr[i12] = i14;
                            iArr[i13] = i20;
                        }
                        i12++;
                    }
                }
                int i21 = dVar2.f3797a;
                for (int i22 = i12; i22 < i21; i22++) {
                    ((Object[]) dVar2.f3799c)[((int[]) dVar2.f3798b)[i22]] = null;
                }
                dVar2.f3797a = i12;
                l();
                hashSet2.clear();
                return;
            }
        }
        HashSet hashSet3 = (HashSet) sVar.f5715s;
        if (hashSet3 != null) {
            int i23 = dVar2.f3797a;
            int i24 = 0;
            for (int i25 = 0; i25 < i23; i25++) {
                int i26 = ((int[]) dVar2.f3798b)[i25];
                d0.c cVar2 = ((d0.c[]) dVar2.f3800d)[i26];
                v4.d.j(cVar2);
                int i27 = cVar2.f3795s;
                int i28 = 0;
                for (int i29 = 0; i29 < i27; i29++) {
                    Object obj3 = cVar2.f3796t[i29];
                    v4.d.k(obj3, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                    if (!hashSet3.contains((u1) obj3)) {
                        if (i28 != i29) {
                            cVar2.f3796t[i28] = obj3;
                        }
                        i28++;
                    }
                }
                int i30 = cVar2.f3795s;
                for (int i31 = i28; i31 < i30; i31++) {
                    cVar2.f3796t[i31] = null;
                }
                cVar2.f3795s = i28;
                if (i28 > 0) {
                    if (i24 != i25) {
                        int[] iArr2 = (int[]) dVar2.f3798b;
                        int i32 = iArr2[i24];
                        iArr2[i24] = i26;
                        iArr2[i25] = i32;
                    }
                    i24++;
                }
            }
            int i33 = dVar2.f3797a;
            for (int i34 = i24; i34 < i33; i34++) {
                ((Object[]) dVar2.f3799c)[((int[]) dVar2.f3798b)[i34]] = null;
            }
            dVar2.f3797a = i24;
            l();
        }
    }

    @Override // c0.f0
    public final void e(i7.e eVar) {
        if (!(!this.H)) {
            throw new IllegalStateException("The composition is disposed".toString());
        }
        this.f2517s.a(this, (j0.b) eVar);
    }

    public final void f() {
        synchronized (this.f2520v) {
            try {
                h(this.B);
                o();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f2521w.isEmpty()) {
                            HashSet hashSet = this.f2521w;
                            v4.d.m(hashSet, "abandoning");
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        d2 d2Var = (d2) it.next();
                                        it.remove();
                                        d2Var.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e9) {
                        b();
                        throw e9;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // c0.f0
    public final boolean g() {
        return this.H;
    }

    public final void h(ArrayList arrayList) {
        d dVar;
        e eVar = this.f2518t;
        ArrayList arrayList2 = this.C;
        i0 i0Var = new i0(this.f2521w);
        try {
            if (arrayList.isEmpty()) {
                if (arrayList2.isEmpty()) {
                    i0Var.a();
                    return;
                }
                return;
            }
            Trace.beginSection("Compose:applyChanges");
            try {
                eVar.d();
                l2 l2VarG = this.f2522x.g();
                try {
                    int size = arrayList.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        ((i7.f) arrayList.get(i9)).invoke(eVar, l2VarG, i0Var);
                    }
                    arrayList.clear();
                    l2VarG.f();
                    eVar.g();
                    Trace.endSection();
                    i0Var.c();
                    i0Var.b();
                    ArrayList arrayList3 = i0Var.f2507d;
                    if (!arrayList3.isEmpty()) {
                        Trace.beginSection("Compose:sideeffects");
                        try {
                            int size2 = arrayList3.size();
                            for (int i10 = 0; i10 < size2; i10++) {
                                ((i7.a) arrayList3.get(i10)).invoke();
                            }
                            arrayList3.clear();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (this.F) {
                        Trace.beginSection("Compose:unobserve");
                        try {
                            this.F = false;
                            d0.d dVar2 = this.f2523y;
                            int i11 = dVar2.f3797a;
                            int i12 = 0;
                            for (int i13 = 0; i13 < i11; i13++) {
                                int i14 = ((int[]) dVar2.f3798b)[i13];
                                d0.c cVar = ((d0.c[]) dVar2.f3800d)[i14];
                                v4.d.j(cVar);
                                int i15 = cVar.f3795s;
                                int i16 = 0;
                                for (int i17 = 0; i17 < i15; i17++) {
                                    Object obj = cVar.f3796t[i17];
                                    v4.d.k(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                                    u1 u1Var = (u1) obj;
                                    if (!(!((u1Var.f2630b == null || (dVar = u1Var.f2631c) == null || !dVar.a()) ? false : true))) {
                                        if (i16 != i17) {
                                            cVar.f3796t[i16] = obj;
                                        }
                                        i16++;
                                    }
                                }
                                int i18 = cVar.f3795s;
                                for (int i19 = i16; i19 < i18; i19++) {
                                    cVar.f3796t[i19] = null;
                                }
                                cVar.f3795s = i16;
                                if (i16 > 0) {
                                    if (i12 != i13) {
                                        Object obj2 = dVar2.f3798b;
                                        int i20 = ((int[]) obj2)[i12];
                                        ((int[]) obj2)[i12] = i14;
                                        ((int[]) obj2)[i13] = i20;
                                    }
                                    i12++;
                                }
                            }
                            int i21 = dVar2.f3797a;
                            for (int i22 = i12; i22 < i21; i22++) {
                                ((Object[]) dVar2.f3799c)[((int[]) dVar2.f3798b)[i22]] = null;
                            }
                            dVar2.f3797a = i12;
                            l();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        i0Var.a();
                    }
                } catch (Throwable th3) {
                    l2VarG.f();
                    throw th3;
                }
            } catch (Throwable th4) {
                Trace.endSection();
                throw th4;
            }
        } catch (Throwable th5) {
            if (arrayList2.isEmpty()) {
                i0Var.a();
            }
            throw th5;
        }
    }

    public final void i() {
        synchronized (this.f2520v) {
            try {
                if (!this.C.isEmpty()) {
                    h(this.C);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f2521w.isEmpty()) {
                            HashSet hashSet = this.f2521w;
                            v4.d.m(hashSet, "abandoning");
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        d2 d2Var = (d2) it.next();
                                        it.remove();
                                        d2Var.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e9) {
                        b();
                        throw e9;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void j() {
        synchronized (this.f2520v) {
            try {
                ((SparseArray) this.G.f2449u.f3661t).clear();
                if (!this.f2521w.isEmpty()) {
                    HashSet hashSet = this.f2521w;
                    v4.d.m(hashSet, "abandoning");
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!hashSet.isEmpty()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                d2 d2Var = (d2) it.next();
                                it.remove();
                                d2Var.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f2521w.isEmpty()) {
                            HashSet hashSet2 = this.f2521w;
                            v4.d.m(hashSet2, "abandoning");
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet2.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = hashSet2.iterator();
                                    while (it2.hasNext()) {
                                        d2 d2Var2 = (d2) it2.next();
                                        it2.remove();
                                        d2Var2.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e9) {
                        b();
                        throw e9;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    @Override // c0.f0
    public final boolean k() {
        boolean z;
        synchronized (this.f2520v) {
            z = this.E.f3792a > 0;
        }
        return z;
    }

    public final void l() {
        d0.d dVar = this.A;
        int i9 = dVar.f3797a;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            int i12 = ((int[]) dVar.f3798b)[i11];
            d0.c cVar = ((d0.c[]) dVar.f3800d)[i12];
            v4.d.j(cVar);
            int i13 = cVar.f3795s;
            int i14 = 0;
            for (int i15 = 0; i15 < i13; i15++) {
                Object obj = cVar.f3796t[i15];
                v4.d.k(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                if (!(!this.f2523y.c((t0) obj))) {
                    if (i14 != i15) {
                        cVar.f3796t[i14] = obj;
                    }
                    i14++;
                }
            }
            int i16 = cVar.f3795s;
            for (int i17 = i14; i17 < i16; i17++) {
                cVar.f3796t[i17] = null;
            }
            cVar.f3795s = i14;
            if (i14 > 0) {
                if (i10 != i11) {
                    int[] iArr = (int[]) dVar.f3798b;
                    int i18 = iArr[i10];
                    iArr[i10] = i12;
                    iArr[i11] = i18;
                }
                i10++;
            }
        }
        int i19 = dVar.f3797a;
        for (int i20 = i10; i20 < i19; i20++) {
            ((Object[]) dVar.f3799c)[((int[]) dVar.f3798b)[i20]] = null;
        }
        dVar.f3797a = i10;
        Iterator it = this.z.iterator();
        v4.d.l(it, "iterator()");
        while (it.hasNext()) {
            if (!(((u1) it.next()).f2635g != null)) {
                it.remove();
            }
        }
    }

    public final void m(j0.b bVar) throws Exception {
        try {
            synchronized (this.f2520v) {
                n();
                d0.b bVar2 = this.E;
                this.E = new d0.b();
                try {
                    this.G.i(bVar2, bVar);
                } catch (Exception e9) {
                    this.E = bVar2;
                    throw e9;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f2521w.isEmpty()) {
                    HashSet hashSet = this.f2521w;
                    v4.d.m(hashSet, "abandoning");
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!hashSet.isEmpty()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                d2 d2Var = (d2) it.next();
                                it.remove();
                                d2Var.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e10) {
                b();
                throw e10;
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.f2519u;
        Object obj = k0.f2528a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (v4.d.c(andSet, obj)) {
                e0.q("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                e0.q("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.f2519u;
        Object andSet = atomicReference.getAndSet(null);
        if (v4.d.c(andSet, k0.f2528a)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            e0.q("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        e0.q("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void p(ArrayList arrayList) throws Exception {
        if (arrayList.size() > 0) {
            a2.a.v(((y6.e) arrayList.get(0)).f10885s);
            throw null;
        }
        try {
            d0 d0Var = this.G;
            d0Var.getClass();
            try {
                d0Var.y(arrayList);
                d0Var.h();
            } catch (Throwable th) {
                d0Var.a();
                throw th;
            }
        } catch (Throwable th2) {
            HashSet hashSet = this.f2521w;
            try {
                if (!hashSet.isEmpty()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!hashSet.isEmpty()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                d2 d2Var = (d2) it.next();
                                it.remove();
                                d2Var.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e9) {
                b();
                throw e9;
            }
        }
    }

    public final int q(u1 u1Var, Object obj) {
        v4.d.m(u1Var, "scope");
        int i9 = u1Var.f2629a;
        if ((i9 & 2) != 0) {
            u1Var.f2629a = i9 | 4;
        }
        d dVar = u1Var.f2631c;
        if (dVar != null && this.f2522x.h(dVar) && dVar.a() && dVar.a() && u1Var.f2632d != null) {
            return s(u1Var, dVar, obj);
        }
        return 1;
    }

    public final void r() {
        j0 j0Var;
        synchronized (this.f2520v) {
            try {
                for (Object obj : this.f2522x.f2512u) {
                    u1 u1Var = obj instanceof u1 ? (u1) obj : null;
                    if (u1Var != null && (j0Var = u1Var.f2630b) != null) {
                        j0Var.q(u1Var, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int s(u1 u1Var, d dVar, Object obj) {
        synchronized (this.f2520v) {
            d0 d0Var = this.G;
            if (d0Var.C && d0Var.Y(u1Var, obj)) {
                return 4;
            }
            if (obj == null) {
                this.E.f(u1Var, null);
            } else {
                d0.b bVar = this.E;
                bVar.getClass();
                v4.d.m(u1Var, "key");
                if (bVar.b(u1Var) >= 0) {
                    d0.c cVar = (d0.c) bVar.c(u1Var);
                    if (cVar != null) {
                        cVar.add(obj);
                    }
                } else {
                    d0.c cVar2 = new d0.c();
                    cVar2.add(obj);
                    bVar.f(u1Var, cVar2);
                }
            }
            this.f2517s.g(this);
            return this.G.C ? 3 : 2;
        }
    }

    public final void t(Object obj) {
        int iQ;
        d0.d dVar = this.f2523y;
        int iD = dVar.d(obj);
        if (iD >= 0) {
            d0.c cVarG = dVar.g(iD);
            int i9 = cVarG.f3795s;
            for (int i10 = 0; i10 < i9; i10++) {
                u1 u1Var = (u1) cVarG.get(i10);
                j0 j0Var = u1Var.f2630b;
                if (j0Var != null && (iQ = j0Var.q(u1Var, obj)) != 0 && iQ == 4) {
                    this.D.a(obj, u1Var);
                }
            }
        }
    }

    public final boolean u() {
        boolean zF;
        synchronized (this.f2520v) {
            try {
                n();
                try {
                    d0.b bVar = this.E;
                    this.E = new d0.b();
                    try {
                        zF = this.G.F(bVar);
                        if (!zF) {
                            o();
                        }
                    } catch (Exception e9) {
                        this.E = bVar;
                        throw e9;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f2521w.isEmpty()) {
                            HashSet hashSet = this.f2521w;
                            v4.d.m(hashSet, "abandoning");
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        d2 d2Var = (d2) it.next();
                                        it.remove();
                                        d2Var.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e10) {
                        b();
                        throw e10;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zF;
    }

    public final void v(Object obj) {
        u1 u1VarV;
        v4.d.m(obj, "value");
        d0 d0Var = this.G;
        if (d0Var.z <= 0 && (u1VarV = d0Var.v()) != null) {
            u1VarV.f2629a |= 1;
            this.f2523y.a(obj, u1VarV);
            boolean z = obj instanceof t0;
            if (z) {
                d0.d dVar = this.A;
                dVar.f(obj);
                for (Object obj2 : ((t0) obj).e()) {
                    if (obj2 == null) {
                        break;
                    }
                    dVar.a(obj2, obj);
                }
            }
            if ((u1VarV.f2629a & 32) != 0) {
                return;
            }
            d0.a aVar = u1VarV.f2634f;
            if (aVar == null) {
                aVar = new d0.a();
                u1VarV.f2634f = aVar;
            }
            aVar.a(u1VarV.f2633e, obj);
            if (z) {
                d0.b bVar = u1VarV.f2635g;
                if (bVar == null) {
                    bVar = new d0.b();
                    u1VarV.f2635g = bVar;
                }
                bVar.f(obj, ((t0) obj).c());
            }
        }
    }

    public final void w(Object obj) {
        v4.d.m(obj, "value");
        synchronized (this.f2520v) {
            t(obj);
            d0.d dVar = this.A;
            int iD = dVar.d(obj);
            if (iD >= 0) {
                d0.c cVarG = dVar.g(iD);
                int i9 = cVarG.f3795s;
                for (int i10 = 0; i10 < i9; i10++) {
                    t((t0) cVarG.get(i10));
                }
            }
        }
    }
}
