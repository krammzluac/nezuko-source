// [reconstructed] Original obfuscated name: androidx.fragment.app.r
// [reconstructed] Recovered name: androidx.fragment.app.Fragment (confidence: Tinggi)
// [reconstructed] Evidence: string `Fragment ... not attached to an activity.`, `getViewLifecycleOwner()`, `android:support:fragments`; superclass semua fragment launcher
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.fragment.app;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.v, androidx.lifecycle.z0, androidx.lifecycle.j, t3.e {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final Object f1447l0 = new Object();
    public int A;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public k0 K;
    public t L;
    public r N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public View X;
    public boolean Y;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p f1448a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f1449b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f1450c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f1451d0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public androidx.lifecycle.x f1453f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public b1 f1454g0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public t3.d f1456i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ArrayList f1457j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final n f1458k0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Bundle f1460t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SparseArray f1461u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Bundle f1462v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Bundle f1464x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public r f1465y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1459s = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f1463w = UUID.randomUUID().toString();
    public String z = null;
    public Boolean B = null;
    public l0 M = new l0();
    public final boolean U = true;
    public boolean Z = true;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public androidx.lifecycle.o f1452e0 = androidx.lifecycle.o.f1577w;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final androidx.lifecycle.b0 f1455h0 = new androidx.lifecycle.b0();

    public Fragment() {
        new AtomicInteger();
        this.f1457j0 = new ArrayList();
        this.f1458k0 = new n(this);
        h();
    }

    public void A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.M.M();
        this.I = true;
        this.f1454g0 = new b1(this, getViewModelStore());
        View viewP = p(layoutInflater, viewGroup);
        this.X = viewP;
        if (viewP == null) {
            if (this.f1454g0.f1313u != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f1454g0 = null;
            return;
        }
        this.f1454g0.b();
        recovered.q4.KBComposeRuntimeAndroidX.w0(this.X, this.f1454g0);
        View view = this.X;
        b1 b1Var = this.f1454g0;
        recovered.v4.DiDalamnyaXLong.m(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, b1Var);
        recovered.s4.ComposeUnitParcelFirebase.d0(this.X, this.f1454g0);
        this.f1455h0.e(this.f1454g0);
    }

    public final u B() {
        u uVarC = c();
        if (uVarC != null) {
            return uVarC;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Context C() {
        Context contextE = e();
        if (contextE != null) {
            return contextE;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View D() {
        View view = this.X;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void E(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.M.S(parcelable);
        l0 l0Var = this.M;
        l0Var.E = false;
        l0Var.F = false;
        l0Var.L.f1426i = false;
        l0Var.t(1);
    }

    public final void F(int i9, int i10, int i11, int i12) {
        if (this.f1448a0 == null && i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) {
            return;
        }
        b().f1428b = i9;
        b().f1429c = i10;
        b().f1430d = i11;
        b().f1431e = i12;
    }

    public final void G(Bundle bundle) {
        k0 k0Var = this.K;
        if (k0Var != null && k0Var != null && k0Var.K()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f1464x = bundle;
    }

    public final void H(Intent intent) {
        t tVar = this.L;
        if (tVar != null) {
            Object obj = androidx.core.content.ContextCompat.f5223a;
            i2.a.b(tVar.A, intent, null);
        } else {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
    }

    public recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp a() {
        return new o(this);
    }

    public final p b() {
        if (this.f1448a0 == null) {
            p pVar = new p();
            Object obj = f1447l0;
            pVar.f1435i = obj;
            pVar.f1436j = obj;
            pVar.f1437k = obj;
            pVar.f1438l = 1.0f;
            pVar.f1439m = null;
            this.f1448a0 = pVar;
        }
        return this.f1448a0;
    }

    public final u c() {
        t tVar = this.L;
        if (tVar == null) {
            return null;
        }
        return (u) tVar.z;
    }

    public final k0 d() {
        if (this.L != null) {
            return this.M;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final Context e() {
        t tVar = this.L;
        if (tVar == null) {
            return null;
        }
        return tVar.A;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final int f() {
        androidx.lifecycle.o oVar = this.f1452e0;
        return (oVar == androidx.lifecycle.o.f1574t || this.N == null) ? oVar.ordinal() : Math.min(oVar.ordinal(), this.N.f());
    }

    public final k0 g() {
        k0 k0Var = this.K;
        if (k0Var != null) {
            return k0Var;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Override // androidx.lifecycle.j
    public final h3.b getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = C().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + C().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        h3.d dVar = new h3.d(0);
        LinkedHashMap linkedHashMap = dVar.f4814a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.u0.f1599s, application);
        }
        linkedHashMap.put(androidx.lifecycle.o0.f1579a, this);
        linkedHashMap.put(androidx.lifecycle.o0.f1580b, this);
        Bundle bundle = this.f1464x;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.o0.f1581c, bundle);
        }
        return dVar;
    }

    @Override // androidx.lifecycle.v
    public final androidx.lifecycle.p getLifecycle() {
        return this.f1453f0;
    }

    @Override // t3.e
    public final t3.c getSavedStateRegistry() {
        return this.f1456i0.f8794b;
    }

    @Override // androidx.lifecycle.z0
    public final androidx.lifecycle.y0 getViewModelStore() {
        if (this.K == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (f() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.K.L.f1423f;
        androidx.lifecycle.y0 y0Var = (androidx.lifecycle.y0) map.get(this.f1463w);
        if (y0Var != null) {
            return y0Var;
        }
        androidx.lifecycle.y0 y0Var2 = new androidx.lifecycle.y0();
        map.put(this.f1463w, y0Var2);
        return y0Var2;
    }

    public final void h() {
        this.f1453f0 = new androidx.lifecycle.x(this);
        this.f1456i0 = new t3.d(this);
        ArrayList arrayList = this.f1457j0;
        n nVar = this.f1458k0;
        if (arrayList.contains(nVar)) {
            return;
        }
        if (this.f1459s < 0) {
            arrayList.add(nVar);
            return;
        }
        r rVar = nVar.f1417a;
        rVar.f1456i0.a();
        androidx.lifecycle.o0.d(rVar);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final void i() {
        h();
        this.f1451d0 = this.f1463w;
        this.f1463w = UUID.randomUUID().toString();
        this.C = false;
        this.D = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.J = 0;
        this.K = null;
        this.M = new l0();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final boolean j() {
        if (!this.R) {
            k0 k0Var = this.K;
            if (k0Var != null) {
                r rVar = this.N;
                k0Var.getClass();
                if (rVar != null && rVar.j()) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean k() {
        return this.J > 0;
    }

    public void l() {
        this.V = true;
    }

    public final void m(int i9, int i10, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i9 + " resultCode: " + i10 + " data: " + intent);
        }
    }

    public void n(Context context) {
        this.V = true;
        t tVar = this.L;
        if ((tVar == null ? null : tVar.z) != null) {
            this.V = true;
        }
    }

    public void o(Bundle bundle) {
        this.V = true;
        E(bundle);
        l0 l0Var = this.M;
        if (l0Var.f1389s >= 1) {
            return;
        }
        l0Var.E = false;
        l0Var.F = false;
        l0Var.L.f1426i = false;
        l0Var.t(1);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        B().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void q() {
        this.V = true;
    }

    public void Fragment() {
        this.V = true;
    }

    public LayoutInflater s(Bundle bundle) {
        t tVar = this.L;
        if (tVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        u uVar = tVar.D;
        LayoutInflater layoutInflaterCloneInContext = uVar.getLayoutInflater().cloneInContext(uVar);
        layoutInflaterCloneInContext.setFactory2(this.M.f1376f);
        return layoutInflaterCloneInContext;
    }

    public void t(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.V = true;
        t tVar = this.L;
        if ((tVar == null ? null : tVar.z) != null) {
            this.V = true;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f1463w);
        if (this.O != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.O));
        }
        if (this.Q != null) {
            sb.append(" tag=");
            sb.append(this.Q);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u(boolean z) {
    }

    public void v(Bundle bundle) {
    }

    public void w() {
        this.V = true;
    }

    public void x() {
        this.V = true;
    }

    public void y(View view) {
    }

    public void z(Bundle bundle) {
        this.V = true;
    }
}
