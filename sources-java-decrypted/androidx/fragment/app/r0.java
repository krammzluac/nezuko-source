package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.v2;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g4.b f1466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h.h f1467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f1468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1469d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1470e = -1;

    public r0(g4.b bVar, h.h hVar, r rVar) {
        this.f1466a = bVar;
        this.f1467b = hVar;
        this.f1468c = rVar;
    }

    public final void a() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + rVar);
        }
        Bundle bundle = rVar.f1460t;
        rVar.M.M();
        rVar.f1459s = 3;
        rVar.V = false;
        rVar.l();
        if (!rVar.V) {
            throw new g1("Fragment " + rVar + " did not call through to super.onActivityCreated()");
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + rVar);
        }
        View view = rVar.X;
        if (view != null) {
            Bundle bundle2 = rVar.f1460t;
            SparseArray<Parcelable> sparseArray = rVar.f1461u;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                rVar.f1461u = null;
            }
            if (rVar.X != null) {
                rVar.f1454g0.f1314v.b(rVar.f1462v);
                rVar.f1462v = null;
            }
            rVar.V = false;
            rVar.z(bundle2);
            if (!rVar.V) {
                throw new g1("Fragment " + rVar + " did not call through to super.onViewStateRestored()");
            }
            if (rVar.X != null) {
                rVar.f1454g0.a(androidx.lifecycle.n.ON_CREATE);
            }
        }
        rVar.f1460t = null;
        l0 l0Var = rVar.M;
        l0Var.E = false;
        l0Var.F = false;
        l0Var.L.f1426i = false;
        l0Var.t(4);
        this.f1466a.d(false);
    }

    public final void b() {
        View view;
        View view2;
        h.h hVar = this.f1467b;
        hVar.getClass();
        r rVar = this.f1468c;
        ViewGroup viewGroup = rVar.W;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = ((ArrayList) hVar.f4735c).indexOf(rVar);
            for (int i9 = iIndexOf - 1; i9 >= 0; i9--) {
                r rVar2 = (r) ((ArrayList) hVar.f4735c).get(i9);
                if (rVar2.W == viewGroup && (view2 = rVar2.X) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= ((ArrayList) hVar.f4735c).size()) {
                    break;
                }
                r rVar3 = (r) ((ArrayList) hVar.f4735c).get(iIndexOf);
                if (rVar3.W == viewGroup && (view = rVar3.X) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        rVar.W.addView(rVar.X, iIndexOfChild);
    }

    public final void c() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ATTACHED: " + rVar);
        }
        r rVar2 = rVar.f1465y;
        r0 r0Var = null;
        h.h hVar = this.f1467b;
        if (rVar2 != null) {
            r0 r0Var2 = (r0) ((HashMap) hVar.f4733a).get(rVar2.f1463w);
            if (r0Var2 == null) {
                throw new IllegalStateException("Fragment " + rVar + " declared target fragment " + rVar.f1465y + " that does not belong to this FragmentManager!");
            }
            rVar.z = rVar.f1465y.f1463w;
            rVar.f1465y = null;
            r0Var = r0Var2;
        } else {
            String str = rVar.z;
            if (str != null && (r0Var = (r0) ((HashMap) hVar.f4733a).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(rVar);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(a2.a.q(sb, rVar.z, " that does not belong to this FragmentManager!"));
            }
        }
        if (r0Var != null) {
            r0Var.k();
        }
        k0 k0Var = rVar.K;
        rVar.L = k0Var.f1390t;
        rVar.N = k0Var.f1392v;
        g4.b bVar = this.f1466a;
        bVar.k(false);
        ArrayList arrayList = rVar.f1457j0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            r rVar3 = ((n) it.next()).f1417a;
            rVar3.f1456i0.a();
            androidx.lifecycle.o0.d(rVar3);
        }
        arrayList.clear();
        rVar.M.b(rVar.L, rVar.a(), rVar);
        rVar.f1459s = 0;
        rVar.V = false;
        rVar.n(rVar.L.A);
        if (!rVar.V) {
            throw new g1("Fragment " + rVar + " did not call through to super.onAttach()");
        }
        k0 k0Var2 = rVar.K;
        Iterator it2 = k0Var2.f1383m.iterator();
        while (it2.hasNext()) {
            ((p0) it2.next()).a(k0Var2, rVar);
        }
        l0 l0Var = rVar.M;
        l0Var.E = false;
        l0Var.F = false;
        l0Var.L.f1426i = false;
        l0Var.t(0);
        bVar.e(false);
    }

    public final int d() {
        e1 e1Var;
        r rVar = this.f1468c;
        if (rVar.K == null) {
            return rVar.f1459s;
        }
        int iMin = this.f1470e;
        int iOrdinal = rVar.f1452e0.ordinal();
        int i9 = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (rVar.F) {
            if (rVar.G) {
                iMin = Math.max(this.f1470e, 2);
                View view = rVar.X;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1470e < 4 ? Math.min(iMin, rVar.f1459s) : Math.min(iMin, 1);
            }
        }
        if (!rVar.C) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = rVar.W;
        if (viewGroup != null) {
            f1 f1VarF = f1.f(viewGroup, rVar.g().F());
            f1VarF.getClass();
            e1 e1VarD = f1VarF.d(rVar);
            i9 = e1VarD != null ? e1VarD.f1336b : 0;
            Iterator it = f1VarF.f1351c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    e1Var = null;
                    break;
                }
                e1Var = (e1) it.next();
                if (e1Var.f1337c.equals(rVar) && !e1Var.f1340f) {
                    break;
                }
            }
            if (e1Var != null && (i9 == 0 || i9 == 1)) {
                i9 = e1Var.f1336b;
            }
        }
        if (i9 == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i9 == 3) {
            iMin = Math.max(iMin, 3);
        } else if (rVar.D) {
            iMin = rVar.k() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (rVar.Y && rVar.f1459s < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + rVar);
        }
        return iMin;
    }

    public final void e() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        final r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto CREATED: " + rVar);
        }
        if (rVar.f1450c0) {
            rVar.E(rVar.f1460t);
            rVar.f1459s = 1;
            return;
        }
        g4.b bVar = this.f1466a;
        bVar.l(false);
        Bundle bundle = rVar.f1460t;
        rVar.M.M();
        rVar.f1459s = 1;
        rVar.V = false;
        rVar.f1453f0.a(new androidx.lifecycle.t() { // from class: androidx.fragment.app.Fragment$6
            @Override // androidx.lifecycle.t
            public final void f(androidx.lifecycle.v vVar, androidx.lifecycle.n nVar) {
                View view;
                if (nVar != androidx.lifecycle.n.ON_STOP || (view = rVar.X) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        rVar.f1456i0.b(bundle);
        rVar.o(bundle);
        rVar.f1450c0 = true;
        if (rVar.V) {
            rVar.f1453f0.e(androidx.lifecycle.n.ON_CREATE);
            bVar.g(false);
        } else {
            throw new g1("Fragment " + rVar + " did not call through to super.onCreate()");
        }
    }

    public final void f() {
        String resourceName;
        r rVar = this.f1468c;
        if (rVar.F) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + rVar);
        }
        LayoutInflater layoutInflaterS = rVar.s(rVar.f1460t);
        ViewGroup viewGroup = rVar.W;
        if (viewGroup == null) {
            int i9 = rVar.P;
            if (i9 == 0) {
                viewGroup = null;
            } else {
                if (i9 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + rVar + " for a container view with no id");
                }
                viewGroup = (ViewGroup) rVar.K.f1391u.q(i9);
                if (viewGroup == null) {
                    if (!rVar.H) {
                        try {
                            resourceName = rVar.C().getResources().getResourceName(rVar.P);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(rVar.P) + " (" + resourceName + ") for fragment " + rVar);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    e3.b bVar = e3.c.f4176a;
                    e3.d dVar = new e3.d(rVar, viewGroup, 1);
                    e3.c.c(dVar);
                    e3.b bVarA = e3.c.a(rVar);
                    if (bVarA.f4174a.contains(e3.a.f4171w) && e3.c.e(bVarA, rVar.getClass(), e3.d.class)) {
                        e3.c.b(bVarA, dVar);
                    }
                }
            }
        }
        rVar.W = viewGroup;
        rVar.A(layoutInflaterS, viewGroup, rVar.f1460t);
        View view = rVar.X;
        int i10 = 2;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            rVar.X.setTag(R.id.fragment_container_view_tag, rVar);
            if (viewGroup != null) {
                b();
            }
            if (rVar.R) {
                rVar.X.setVisibility(8);
            }
            View view2 = rVar.X;
            WeakHashMap weakHashMap = r2.y0.f7923a;
            if (r2.k0.b(view2)) {
                r2.l0.c(rVar.X);
            } else {
                View view3 = rVar.X;
                view3.addOnAttachStateChangeListener(new v2(this, i10, view3));
            }
            rVar.y(rVar.X);
            rVar.M.t(2);
            this.f1466a.q(false);
            int visibility = rVar.X.getVisibility();
            rVar.b().f1438l = rVar.X.getAlpha();
            if (rVar.W != null && visibility == 0) {
                View viewFindFocus = rVar.X.findFocus();
                if (viewFindFocus != null) {
                    rVar.b().f1439m = viewFindFocus;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + rVar);
                    }
                }
                rVar.X.setAlpha(0.0f);
            }
        }
        rVar.f1459s = 2;
    }

    public final void g() {
        boolean z;
        r rVarG;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATED: " + rVar);
        }
        boolean z8 = rVar.D && !rVar.k();
        h.h hVar = this.f1467b;
        if (z8 && !rVar.E) {
            hVar.r(rVar.f1463w, null);
        }
        if (!z8) {
            o0 o0Var = (o0) hVar.f4736d;
            if (o0Var.f1421d.containsKey(rVar.f1463w) && o0Var.f1424g && !o0Var.f1425h) {
                String str = rVar.z;
                if (str != null && (rVarG = hVar.g(str)) != null && rVarG.T) {
                    rVar.f1465y = rVarG;
                }
                rVar.f1459s = 0;
                return;
            }
        }
        t tVar = rVar.L;
        if (tVar instanceof androidx.lifecycle.z0) {
            z = ((o0) hVar.f4736d).f1425h;
        } else {
            Context context = tVar.A;
            z = context instanceof Activity ? !((Activity) context).isChangingConfigurations() : true;
        }
        if ((z8 && !rVar.E) || z) {
            ((o0) hVar.f4736d).d(rVar);
        }
        rVar.M.k();
        rVar.f1453f0.e(androidx.lifecycle.n.ON_DESTROY);
        rVar.f1459s = 0;
        rVar.f1450c0 = false;
        rVar.V = true;
        this.f1466a.h(false);
        for (r0 r0Var : hVar.j()) {
            if (r0Var != null) {
                String str2 = rVar.f1463w;
                r rVar2 = r0Var.f1468c;
                if (str2.equals(rVar2.z)) {
                    rVar2.f1465y = rVar;
                    rVar2.z = null;
                }
            }
        }
        String str3 = rVar.z;
        if (str3 != null) {
            rVar.f1465y = hVar.g(str3);
        }
        hVar.o(this);
    }

    public final void h() {
        View view;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + rVar);
        }
        ViewGroup viewGroup = rVar.W;
        if (viewGroup != null && (view = rVar.X) != null) {
            viewGroup.removeView(view);
        }
        rVar.M.t(1);
        if (rVar.X != null) {
            b1 b1Var = rVar.f1454g0;
            b1Var.b();
            if (b1Var.f1313u.f1608c.compareTo(androidx.lifecycle.o.f1575u) >= 0) {
                rVar.f1454g0.a(androidx.lifecycle.n.ON_DESTROY);
            }
        }
        rVar.f1459s = 1;
        rVar.V = false;
        rVar.q();
        if (!rVar.V) {
            throw new g1("Fragment " + rVar + " did not call through to super.onDestroyView()");
        }
        o.l lVar = ((i3.b) new d.e(rVar.getViewModelStore(), i3.b.f5225e, 0).g(i3.b.class)).f5226d;
        if (lVar.h() > 0) {
            a2.a.v(lVar.i(0));
            throw null;
        }
        rVar.I = false;
        this.f1466a.r(false);
        rVar.W = null;
        rVar.X = null;
        rVar.f1454g0 = null;
        rVar.f1455h0.e(null);
        rVar.G = false;
    }

    public final void i() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + rVar);
        }
        rVar.f1459s = -1;
        rVar.V = false;
        rVar.r();
        if (!rVar.V) {
            throw new g1("Fragment " + rVar + " did not call through to super.onDetach()");
        }
        l0 l0Var = rVar.M;
        if (!l0Var.G) {
            l0Var.k();
            rVar.M = new l0();
        }
        this.f1466a.i(false);
        rVar.f1459s = -1;
        rVar.L = null;
        rVar.N = null;
        rVar.K = null;
        if (!rVar.D || rVar.k()) {
            o0 o0Var = (o0) this.f1467b.f4736d;
            if (o0Var.f1421d.containsKey(rVar.f1463w) && o0Var.f1424g && !o0Var.f1425h) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "initState called for fragment: " + rVar);
        }
        rVar.i();
    }

    public final void j() {
        r rVar = this.f1468c;
        if (rVar.F && rVar.G && !rVar.I) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + rVar);
            }
            rVar.A(rVar.s(rVar.f1460t), null, rVar.f1460t);
            View view = rVar.X;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                rVar.X.setTag(R.id.fragment_container_view_tag, rVar);
                if (rVar.R) {
                    rVar.X.setVisibility(8);
                }
                rVar.y(rVar.X);
                rVar.M.t(2);
                this.f1466a.q(false);
                rVar.f1459s = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z = this.f1469d;
        r rVar = this.f1468c;
        if (z) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + rVar);
                return;
            }
            return;
        }
        try {
            this.f1469d = true;
            boolean z8 = false;
            while (true) {
                int iD = d();
                int i9 = rVar.f1459s;
                h.h hVar = this.f1467b;
                if (iD == i9) {
                    if (!z8 && i9 == -1 && rVar.D && !rVar.k() && !rVar.E) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + rVar);
                        }
                        ((o0) hVar.f4736d).d(rVar);
                        hVar.o(this);
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + rVar);
                        }
                        rVar.i();
                    }
                    if (rVar.f1449b0) {
                        if (rVar.X != null && (viewGroup = rVar.W) != null) {
                            f1 f1VarF = f1.f(viewGroup, rVar.g().F());
                            if (rVar.R) {
                                f1VarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + rVar);
                                }
                                f1VarF.a(3, 1, this);
                            } else {
                                f1VarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + rVar);
                                }
                                f1VarF.a(2, 1, this);
                            }
                        }
                        k0 k0Var = rVar.K;
                        if (k0Var != null && rVar.C && k0.H(rVar)) {
                            k0Var.D = true;
                        }
                        rVar.f1449b0 = false;
                        rVar.M.n();
                    }
                    return;
                }
                if (iD <= i9) {
                    switch (i9 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (rVar.E) {
                                if (((q0) ((HashMap) hVar.f4734b).get(rVar.f1463w)) == null) {
                                    o();
                                }
                            }
                            g();
                            break;
                        case 1:
                            h();
                            rVar.f1459s = 1;
                            break;
                        case 2:
                            rVar.G = false;
                            rVar.f1459s = 2;
                            break;
                        case 3:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + rVar);
                            }
                            if (rVar.E) {
                                o();
                            } else if (rVar.X != null && rVar.f1461u == null) {
                                p();
                            }
                            if (rVar.X != null && (viewGroup2 = rVar.W) != null) {
                                f1 f1VarF2 = f1.f(viewGroup2, rVar.g().F());
                                f1VarF2.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + rVar);
                                }
                                f1VarF2.a(1, 3, this);
                            }
                            rVar.f1459s = 3;
                            break;
                        case 4:
                            r();
                            break;
                        case 5:
                            rVar.f1459s = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i9 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (rVar.X != null && (viewGroup3 = rVar.W) != null) {
                                f1 f1VarF3 = f1.f(viewGroup3, rVar.g().F());
                                int iD2 = a2.a.d(rVar.X.getVisibility());
                                f1VarF3.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + rVar);
                                }
                                f1VarF3.a(iD2, 2, this);
                            }
                            rVar.f1459s = 4;
                            break;
                        case 5:
                            q();
                            break;
                        case 6:
                            rVar.f1459s = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z8 = true;
            }
        } finally {
            this.f1469d = false;
        }
    }

    public final void l() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom RESUMED: " + rVar);
        }
        rVar.M.t(5);
        if (rVar.X != null) {
            rVar.f1454g0.a(androidx.lifecycle.n.ON_PAUSE);
        }
        rVar.f1453f0.e(androidx.lifecycle.n.ON_PAUSE);
        rVar.f1459s = 6;
        rVar.V = true;
        this.f1466a.j(false);
    }

    public final void m(ClassLoader classLoader) {
        r rVar = this.f1468c;
        Bundle bundle = rVar.f1460t;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        rVar.f1461u = rVar.f1460t.getSparseParcelableArray("android:view_state");
        rVar.f1462v = rVar.f1460t.getBundle("android:view_registry_state");
        String string = rVar.f1460t.getString("android:target_state");
        rVar.z = string;
        if (string != null) {
            rVar.A = rVar.f1460t.getInt("android:target_req_state", 0);
        }
        boolean z = rVar.f1460t.getBoolean("android:user_visible_hint", true);
        rVar.Z = z;
        if (z) {
            return;
        }
        rVar.Y = true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public final void n() {
        boolean zRequestFocus;
        String str;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto RESUMED: " + rVar);
        }
        p pVar = rVar.f1448a0;
        View view = pVar == null ? null : pVar.f1439m;
        if (view != null) {
            if (view == rVar.X) {
                zRequestFocus = view.requestFocus();
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                    sb.append(view);
                    sb.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    sb.append(" on Fragment ");
                    sb.append(rVar);
                    sb.append(" resulting in focused view ");
                    sb.append(rVar.X.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == rVar.X) {
                            zRequestFocus = view.requestFocus();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                                sb2.append(view);
                                sb2.append(" ");
                                if (zRequestFocus) {
                                    str = "succeeded";
                                } else {
                                    str = "failed";
                                }
                                sb2.append(str);
                                sb2.append(" on Fragment ");
                                sb2.append(rVar);
                                sb2.append(" resulting in focused view ");
                                sb2.append(rVar.X.findFocus());
                                Log.v("FragmentManager", sb2.toString());
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        rVar.b().f1439m = null;
        rVar.M.M();
        rVar.M.x(true);
        rVar.f1459s = 7;
        rVar.V = true;
        androidx.lifecycle.x xVar = rVar.f1453f0;
        androidx.lifecycle.n nVar = androidx.lifecycle.n.ON_RESUME;
        xVar.e(nVar);
        if (rVar.X != null) {
            rVar.f1454g0.f1313u.e(nVar);
        }
        l0 l0Var = rVar.M;
        l0Var.E = false;
        l0Var.F = false;
        l0Var.L.f1426i = false;
        l0Var.t(7);
        this.f1466a.m(false);
        rVar.f1460t = null;
        rVar.f1461u = null;
        rVar.f1462v = null;
    }

    public final void o() {
        r rVar = this.f1468c;
        q0 q0Var = new q0(rVar);
        if (rVar.f1459s <= -1 || q0Var.E != null) {
            q0Var.E = rVar.f1460t;
        } else {
            Bundle bundle = new Bundle();
            rVar.v(bundle);
            rVar.f1456i0.c(bundle);
            bundle.putParcelable("android:support:fragments", rVar.M.T());
            this.f1466a.n(false);
            if (bundle.isEmpty()) {
                bundle = null;
            }
            if (rVar.X != null) {
                p();
            }
            if (rVar.f1461u != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putSparseParcelableArray("android:view_state", rVar.f1461u);
            }
            if (rVar.f1462v != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBundle("android:view_registry_state", rVar.f1462v);
            }
            if (!rVar.Z) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android:user_visible_hint", rVar.Z);
            }
            q0Var.E = bundle;
            if (rVar.z != null) {
                if (bundle == null) {
                    q0Var.E = new Bundle();
                }
                q0Var.E.putString("android:target_state", rVar.z);
                int i9 = rVar.A;
                if (i9 != 0) {
                    q0Var.E.putInt("android:target_req_state", i9);
                }
            }
        }
        this.f1467b.r(rVar.f1463w, q0Var);
    }

    public final void p() {
        r rVar = this.f1468c;
        if (rVar.X == null) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + rVar + " with view " + rVar.X);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        rVar.X.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            rVar.f1461u = sparseArray;
        }
        Bundle bundle = new Bundle();
        rVar.f1454g0.f1314v.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        rVar.f1462v = bundle;
    }

    public final void q() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto STARTED: " + rVar);
        }
        rVar.M.M();
        rVar.M.x(true);
        rVar.f1459s = 5;
        rVar.V = false;
        rVar.w();
        if (!rVar.V) {
            throw new g1("Fragment " + rVar + " did not call through to super.onStart()");
        }
        androidx.lifecycle.x xVar = rVar.f1453f0;
        androidx.lifecycle.n nVar = androidx.lifecycle.n.ON_START;
        xVar.e(nVar);
        if (rVar.X != null) {
            rVar.f1454g0.f1313u.e(nVar);
        }
        l0 l0Var = rVar.M;
        l0Var.E = false;
        l0Var.F = false;
        l0Var.L.f1426i = false;
        l0Var.t(5);
        this.f1466a.o(false);
    }

    public final void r() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f1468c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom STARTED: " + rVar);
        }
        l0 l0Var = rVar.M;
        l0Var.F = true;
        l0Var.L.f1426i = true;
        l0Var.t(4);
        if (rVar.X != null) {
            rVar.f1454g0.a(androidx.lifecycle.n.ON_STOP);
        }
        rVar.f1453f0.e(androidx.lifecycle.n.ON_STOP);
        rVar.f1459s = 4;
        rVar.V = false;
        rVar.x();
        if (rVar.V) {
            this.f1466a.p(false);
            return;
        }
        throw new g1("Fragment " + rVar + " did not call through to super.onStop()");
    }

    public r0(g4.b bVar, h.h hVar, r rVar, q0 q0Var) {
        this.f1466a = bVar;
        this.f1467b = hVar;
        this.f1468c = rVar;
        rVar.f1461u = null;
        rVar.f1462v = null;
        rVar.J = 0;
        rVar.G = false;
        rVar.C = false;
        r rVar2 = rVar.f1465y;
        rVar.z = rVar2 != null ? rVar2.f1463w : null;
        rVar.f1465y = null;
        Bundle bundle = q0Var.E;
        rVar.f1460t = bundle == null ? new Bundle() : bundle;
    }

    public r0(g4.b bVar, h.h hVar, ClassLoader classLoader, d0 d0Var, q0 q0Var) {
        this.f1466a = bVar;
        this.f1467b = hVar;
        r rVarA = q0Var.a(d0Var, classLoader);
        this.f1468c = rVarA;
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Instantiated fragment " + rVarA);
        }
    }
}
