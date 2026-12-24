package androidx.navigation.fragment;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.w;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.a;
import androidx.fragment.app.b0;
import androidx.fragment.app.k0;
import androidx.fragment.app.n0;
import androidx.fragment.app.r;
import androidx.lifecycle.p;
import androidx.lifecycle.v;
import androidx.lifecycle.y0;
import com.nezukosamp.game.R;
import d.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import k3.a0;
import k3.l;
import k3.m;
import k3.o0;
import k3.q0;
import m3.c;
import m3.f;
import v4.d;
import z6.j;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public class NavHostFragment extends r {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public a0 f1617m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Boolean f1618n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public View f1619o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f1620p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f1621q0;

    @Override // androidx.fragment.app.r
    public final void n(Context context) {
        d.m(context, "context");
        super.n(context);
        if (this.f1621q0) {
            a aVar = new a(g());
            aVar.g(this);
            aVar.d(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.content.Context, java.lang.Object] */
    @Override // androidx.fragment.app.r
    public final void o(Bundle bundle) {
        Bundle bundle2;
        Object[] objArr;
        p lifecycle;
        ?? C = C();
        a0 a0Var = new a0(C);
        this.f1617m0 = a0Var;
        if (!d.c(this, a0Var.f5928m)) {
            v vVar = a0Var.f5928m;
            m mVar = a0Var.f5933r;
            if (vVar != null && (lifecycle = vVar.getLifecycle()) != null) {
                lifecycle.b(mVar);
            }
            a0Var.f5928m = this;
            this.f1453f0.a(mVar);
        }
        while (C instanceof ContextWrapper) {
            if (C instanceof w) {
                a0 a0Var2 = this.f1617m0;
                d.j(a0Var2);
                androidx.activity.v onBackPressedDispatcher = ((w) C).getOnBackPressedDispatcher();
                d.l(onBackPressedDispatcher, "context as OnBackPressed…).onBackPressedDispatcher");
                if (d.c(onBackPressedDispatcher, a0Var2.f5929n)) {
                    break;
                }
                v vVar2 = a0Var2.f5928m;
                if (vVar2 == null) {
                    throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()".toString());
                }
                b0 b0Var = a0Var2.f5934s;
                Iterator it = b0Var.f563b.iterator();
                while (it.hasNext()) {
                    ((androidx.activity.a) it.next()).cancel();
                }
                a0Var2.f5929n = onBackPressedDispatcher;
                onBackPressedDispatcher.a(vVar2, b0Var);
                p lifecycle2 = vVar2.getLifecycle();
                m mVar2 = a0Var2.f5933r;
                lifecycle2.b(mVar2);
                lifecycle2.a(mVar2);
                break;
            }
            C = ((ContextWrapper) C).getBaseContext();
            d.l(C, "context.baseContext");
        }
        a0 a0Var3 = this.f1617m0;
        d.j(a0Var3);
        Boolean bool = this.f1618n0;
        a0Var3.f5935t = bool != null && bool.booleanValue();
        a0Var3.q();
        this.f1618n0 = null;
        a0 a0Var4 = this.f1617m0;
        d.j(a0Var4);
        y0 viewModelStore = getViewModelStore();
        k3.r rVar = a0Var4.f5930o;
        n0 n0Var = k3.r.f6037e;
        if (!d.c(rVar, (k3.r) new e(viewModelStore, n0Var).g(k3.r.class))) {
            if (!a0Var4.f5922g.isEmpty()) {
                throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
            }
            a0Var4.f5930o = (k3.r) new e(viewModelStore, n0Var).g(k3.r.class);
        }
        a0 a0Var5 = this.f1617m0;
        d.j(a0Var5);
        o0 o0Var = a0Var5.f5936u;
        Context contextC = C();
        k0 k0VarD = d();
        d.l(k0VarD, "childFragmentManager");
        o0Var.a(new c(contextC, k0VarD));
        o0 o0Var2 = a0Var5.f5936u;
        Context contextC2 = C();
        k0 k0VarD2 = d();
        d.l(k0VarD2, "childFragmentManager");
        int i9 = this.O;
        if (i9 == 0 || i9 == -1) {
            i9 = R.id.nav_host_fragment_container;
        }
        o0Var2.a(new m3.e(contextC2, k0VarD2, i9));
        if (bundle != null) {
            bundle2 = bundle.getBundle("android-support-nav:fragment:navControllerState");
            if (bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
                this.f1621q0 = true;
                a aVar = new a(g());
                aVar.g(this);
                aVar.d(false);
            }
            this.f1620p0 = bundle.getInt("android-support-nav:fragment:graphId");
        } else {
            bundle2 = null;
        }
        if (bundle2 != null) {
            a0 a0Var6 = this.f1617m0;
            d.j(a0Var6);
            bundle2.setClassLoader(a0Var6.f5916a.getClassLoader());
            a0Var6.f5919d = bundle2.getBundle("android-support-nav:controller:navigatorState");
            a0Var6.f5920e = bundle2.getParcelableArray("android-support-nav:controller:backStack");
            LinkedHashMap linkedHashMap = a0Var6.f5927l;
            linkedHashMap.clear();
            int[] intArray = bundle2.getIntArray("android-support-nav:controller:backStackDestIds");
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:backStackIds");
            if (intArray != null && stringArrayList != null) {
                int length = intArray.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    a0Var6.f5926k.put(Integer.valueOf(intArray[i10]), stringArrayList.get(i11));
                    i10++;
                    i11++;
                }
            }
            ArrayList<String> stringArrayList2 = bundle2.getStringArrayList("android-support-nav:controller:backStackStates");
            if (stringArrayList2 != null) {
                for (String str : stringArrayList2) {
                    Parcelable[] parcelableArray = bundle2.getParcelableArray("android-support-nav:controller:backStackStates:" + str);
                    if (parcelableArray != null) {
                        d.l(str, "id");
                        int length2 = parcelableArray.length;
                        j jVar = new j();
                        if (length2 == 0) {
                            objArr = j.f11096v;
                        } else {
                            if (length2 <= 0) {
                                throw new IllegalArgumentException(a2.a.k("Illegal Capacity: ", length2));
                            }
                            objArr = new Object[length2];
                        }
                        jVar.f11098t = objArr;
                        o.m mVar3 = new o.m(parcelableArray);
                        while (mVar3.hasNext()) {
                            Parcelable parcelable = (Parcelable) mVar3.next();
                            if (parcelable == null) {
                                throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                            }
                            jVar.g((l) parcelable);
                        }
                        linkedHashMap.put(str, jVar);
                    }
                }
            }
            a0Var6.f5921f = bundle2.getBoolean("android-support-nav:controller:deepLinkHandled");
        }
        if (this.f1620p0 != 0) {
            a0 a0Var7 = this.f1617m0;
            d.j(a0Var7);
            a0Var7.n(((k3.b0) a0Var7.B.getValue()).b(this.f1620p0), null);
        } else {
            Bundle bundle3 = this.f1464x;
            int i12 = bundle3 != null ? bundle3.getInt("android-support-nav:fragment:graphId") : 0;
            Bundle bundle4 = bundle3 != null ? bundle3.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
            if (i12 != 0) {
                a0 a0Var8 = this.f1617m0;
                d.j(a0Var8);
                a0Var8.n(((k3.b0) a0Var8.B.getValue()).b(i12), bundle4);
            }
        }
        super.o(bundle);
    }

    @Override // androidx.fragment.app.r
    public final View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        d.m(layoutInflater, "inflater");
        Context context = layoutInflater.getContext();
        d.l(context, "inflater.context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        int i9 = this.O;
        if (i9 == 0 || i9 == -1) {
            i9 = R.id.nav_host_fragment_container;
        }
        fragmentContainerView.setId(i9);
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.r
    public final void q() {
        this.V = true;
        View view = this.f1619o0;
        if (view != null && i8.l.i(view) == this.f1617m0) {
            view.setTag(R.id.nav_controller_view_tag, null);
        }
        this.f1619o0 = null;
    }

    @Override // androidx.fragment.app.r
    public final void t(Context context, AttributeSet attributeSet, Bundle bundle) {
        d.m(context, "context");
        d.m(attributeSet, "attrs");
        super.t(context, attributeSet, bundle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q0.f6035b);
        d.l(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…yleable.NavHost\n        )");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.f1620p0 = resourceId;
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f.f6380c);
        d.l(typedArrayObtainStyledAttributes2, "context.obtainStyledAttr…tyleable.NavHostFragment)");
        if (typedArrayObtainStyledAttributes2.getBoolean(0, false)) {
            this.f1621q0 = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.r
    public final void u(boolean z) {
        a0 a0Var = this.f1617m0;
        if (a0Var == null) {
            this.f1618n0 = Boolean.valueOf(z);
        } else {
            a0Var.f5935t = z;
            a0Var.q();
        }
    }

    @Override // androidx.fragment.app.r
    public final void v(Bundle bundle) {
        Bundle bundle2;
        a0 a0Var = this.f1617m0;
        d.j(a0Var);
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle3 = new Bundle();
        for (Map.Entry entry : k.N(a0Var.f5936u.f6025a).entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleG = ((k3.n0) entry.getValue()).g();
            if (bundleG != null) {
                arrayList.add(str);
                bundle3.putBundle(str, bundleG);
            }
        }
        if (!arrayList.isEmpty()) {
            bundle2 = new Bundle();
            bundle3.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle2.putBundle("android-support-nav:controller:navigatorState", bundle3);
        } else {
            bundle2 = null;
        }
        j jVar = a0Var.f5922g;
        if (!jVar.isEmpty()) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[jVar.f11099u];
            Iterator<E> it = jVar.iterator();
            int i9 = 0;
            while (it.hasNext()) {
                parcelableArr[i9] = new l((k3.k) it.next());
                i9++;
            }
            bundle2.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        LinkedHashMap linkedHashMap = a0Var.f5926k;
        if (!linkedHashMap.isEmpty()) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            int[] iArr = new int[linkedHashMap.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i10 = 0;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                int iIntValue = ((Number) entry2.getKey()).intValue();
                String str2 = (String) entry2.getValue();
                iArr[i10] = iIntValue;
                arrayList2.add(str2);
                i10++;
            }
            bundle2.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle2.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        LinkedHashMap linkedHashMap2 = a0Var.f5927l;
        if (!linkedHashMap2.isEmpty()) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                String str3 = (String) entry3.getKey();
                j jVar2 = (j) entry3.getValue();
                arrayList3.add(str3);
                Parcelable[] parcelableArr2 = new Parcelable[jVar2.f11099u];
                int i11 = 0;
                for (Object obj : jVar2) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        d.p0();
                        throw null;
                    }
                    parcelableArr2[i11] = (l) obj;
                    i11 = i12;
                }
                bundle2.putParcelableArray("android-support-nav:controller:backStackStates:" + str3, parcelableArr2);
            }
            bundle2.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (a0Var.f5921f) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android-support-nav:controller:deepLinkHandled", a0Var.f5921f);
        }
        if (bundle2 != null) {
            bundle.putBundle("android-support-nav:fragment:navControllerState", bundle2);
        }
        if (this.f1621q0) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
        int i13 = this.f1620p0;
        if (i13 != 0) {
            bundle.putInt("android-support-nav:fragment:graphId", i13);
        }
    }

    @Override // androidx.fragment.app.r
    public final void y(View view) {
        d.m(view, "view");
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        view.setTag(R.id.nav_controller_view_tag, this.f1617m0);
        if (view.getParent() != null) {
            Object parent = view.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            View view2 = (View) parent;
            this.f1619o0 = view2;
            if (view2.getId() == this.O) {
                View view3 = this.f1619o0;
                d.j(view3);
                view3.setTag(R.id.nav_controller_view_tag, this.f1617m0);
            }
        }
    }
}
