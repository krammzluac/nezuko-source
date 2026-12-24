package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f1337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f1339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r0 f1342h;

    public e1(int i9, int i10, r0 r0Var, n2.d dVar) {
        r rVar = r0Var.f1468c;
        this.f1338d = new ArrayList();
        this.f1339e = new HashSet();
        this.f1340f = false;
        this.f1341g = false;
        this.f1335a = i9;
        this.f1336b = i10;
        this.f1337c = rVar;
        dVar.a(new d.g0(27, this));
        this.f1342h = r0Var;
    }

    public final void a() {
        if (this.f1340f) {
            return;
        }
        this.f1340f = true;
        if (this.f1339e.isEmpty()) {
            b();
            return;
        }
        for (n2.d dVar : new ArrayList(this.f1339e)) {
            synchronized (dVar) {
                try {
                    if (!dVar.f6678a) {
                        dVar.f6678a = true;
                        dVar.f6680c = true;
                        n2.c cVar = dVar.f6679b;
                        if (cVar != null) {
                            try {
                                cVar.n();
                            } catch (Throwable th) {
                                synchronized (dVar) {
                                    dVar.f6680c = false;
                                    dVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (dVar) {
                            dVar.f6680c = false;
                            dVar.notifyAll();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void b() {
        if (!this.f1341g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f1341g = true;
            Iterator it = this.f1338d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f1342h.k();
    }

    public final void c(int i9, int i10) {
        if (i10 == 0) {
            throw null;
        }
        int i11 = i10 - 1;
        r rVar = this.f1337c;
        if (i11 == 0) {
            if (this.f1335a != 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + rVar + " mFinalState = " + a2.a.C(this.f1335a) + " -> " + a2.a.C(i9) + ". ");
                }
                this.f1335a = i9;
                return;
            }
            return;
        }
        if (i11 == 1) {
            if (this.f1335a == 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + rVar + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + a2.a.B(this.f1336b) + " to ADDING.");
                }
                this.f1335a = 2;
                this.f1336b = 2;
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + rVar + " mFinalState = " + a2.a.C(this.f1335a) + " -> REMOVED. mLifecycleImpact  = " + a2.a.B(this.f1336b) + " to REMOVING.");
        }
        this.f1335a = 1;
        this.f1336b = 3;
    }

    public final void d() {
        int i9 = this.f1336b;
        r0 r0Var = this.f1342h;
        if (i9 != 2) {
            if (i9 == 3) {
                r rVar = r0Var.f1468c;
                View viewD = rVar.D();
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Clearing focus " + viewD.findFocus() + " on view " + viewD + " for Fragment " + rVar);
                }
                viewD.clearFocus();
                return;
            }
            return;
        }
        r rVar2 = r0Var.f1468c;
        View viewFindFocus = rVar2.X.findFocus();
        if (viewFindFocus != null) {
            rVar2.b().f1439m = viewFindFocus;
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + rVar2);
            }
        }
        View viewD2 = this.f1337c.D();
        if (viewD2.getParent() == null) {
            r0Var.b();
            viewD2.setAlpha(0.0f);
        }
        if (viewD2.getAlpha() == 0.0f && viewD2.getVisibility() == 0) {
            viewD2.setVisibility(4);
        }
        p pVar = rVar2.f1448a0;
        viewD2.setAlpha(pVar == null ? 1.0f : pVar.f1438l);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + a2.a.C(this.f1335a) + "} {mLifecycleImpact = " + a2.a.B(this.f1336b) + "} {mFragment = " + this.f1337c + "}";
    }
}
