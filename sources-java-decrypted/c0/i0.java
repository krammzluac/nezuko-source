package c0;

import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f2504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f2506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f2507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f2508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f2509f;

    public i0(HashSet hashSet) {
        v4.d.m(hashSet, "abandoning");
        this.f2504a = hashSet;
        this.f2505b = new ArrayList();
        this.f2506c = new ArrayList();
        this.f2507d = new ArrayList();
    }

    public final void a() {
        Set set = this.f2504a;
        if (!set.isEmpty()) {
            Trace.beginSection("Compose:abandons");
            try {
                Iterator it = set.iterator();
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

    public final void b() {
        ArrayList arrayList = this.f2508e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Trace.beginSection("Compose:deactivations");
            try {
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    g1.i0 i0Var = (g1.i0) ((j) arrayList.get(size));
                    i0Var.Y = true;
                    i0Var.J();
                }
                Trace.endSection();
                arrayList.clear();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        ArrayList arrayList2 = this.f2509f;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:releases");
        try {
            for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                g1.x0 x0Var = ((g1.i0) ((j) arrayList2.get(size2))).P;
                g1.c1 c1Var = x0Var.f4608b.z;
                for (g1.c1 c1Var2 = x0Var.f4609c; !v4.d.c(c1Var2, c1Var) && c1Var2 != null; c1Var2 = c1Var2.z) {
                    c1Var2.B = true;
                    if (c1Var2.Q != null) {
                        c1Var2.t0(null, false);
                    }
                }
            }
            Trace.endSection();
            arrayList2.clear();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void c() {
        ArrayList arrayList = this.f2506c;
        boolean z = !arrayList.isEmpty();
        Set set = this.f2504a;
        if (z) {
            Trace.beginSection("Compose:onForgotten");
            try {
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    d2 d2Var = (d2) arrayList.get(size);
                    if (!set.contains(d2Var)) {
                        d2Var.a();
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        ArrayList arrayList2 = this.f2505b;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onRemembered");
            try {
                int size2 = arrayList2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    d2 d2Var2 = (d2) arrayList2.get(i9);
                    set.remove(d2Var2);
                    d2Var2.b();
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    public final void d(d2 d2Var) {
        v4.d.m(d2Var, "instance");
        ArrayList arrayList = this.f2505b;
        int iLastIndexOf = arrayList.lastIndexOf(d2Var);
        if (iLastIndexOf < 0) {
            this.f2506c.add(d2Var);
        } else {
            arrayList.remove(iLastIndexOf);
            this.f2504a.remove(d2Var);
        }
    }

    public final void e(d2 d2Var) {
        v4.d.m(d2Var, "instance");
        ArrayList arrayList = this.f2506c;
        int iLastIndexOf = arrayList.lastIndexOf(d2Var);
        if (iLastIndexOf < 0) {
            this.f2505b.add(d2Var);
        } else {
            arrayList.remove(iLastIndexOf);
            this.f2504a.remove(d2Var);
        }
    }
}
