package m3;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.d0;
import androidx.fragment.app.i0;
import androidx.fragment.app.j0;
import androidx.fragment.app.k0;
import androidx.fragment.app.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import k3.c0;
import k3.k;
import k3.m0;
import k3.n0;
import k3.w;
import s4.h;
import z6.m;
import z6.o;

/* JADX INFO: loaded from: classes.dex */
@m0("fragment")
public class e extends n0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f6374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0 f6375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f6377f = new LinkedHashSet();

    public e(Context context, k0 k0Var, int i9) {
        this.f6374c = context;
        this.f6375d = k0Var;
        this.f6376e = i9;
    }

    @Override // k3.n0
    public final w a() {
        return new d(this);
    }

    @Override // k3.n0
    public final void d(List list, c0 c0Var) {
        boolean z;
        k0 k0Var = this.f6375d;
        if (k0Var.K()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            List list2 = (List) b().f6013e.f9393s.getValue();
            boolean zIsEmpty = list2.isEmpty();
            if (c0Var == null || zIsEmpty || !c0Var.f5954b || !this.f6377f.remove(kVar.f5989x)) {
                d dVar = (d) kVar.f5985t;
                String str = dVar.C;
                if (str == null) {
                    throw new IllegalStateException("Fragment class was not set".toString());
                }
                char cCharAt = str.charAt(0);
                Context context = this.f6374c;
                if (cCharAt == '.') {
                    str = context.getPackageName() + str;
                }
                d0 d0VarE = k0Var.E();
                context.getClassLoader();
                r rVarA = d0VarE.a(str);
                v4.d.l(rVarA, "fragmentManager.fragment…t.classLoader, className)");
                rVarA.G(kVar.f5986u);
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(k0Var);
                int i9 = c0Var != null ? c0Var.f5958f : -1;
                int i10 = c0Var != null ? c0Var.f5959g : -1;
                int i11 = c0Var != null ? c0Var.f5960h : -1;
                int i12 = c0Var != null ? c0Var.f5961i : -1;
                if (i9 != -1 || i10 != -1 || i11 != -1 || i12 != -1) {
                    if (i9 == -1) {
                        i9 = 0;
                    }
                    if (i10 == -1) {
                        i10 = 0;
                    }
                    if (i11 == -1) {
                        i11 = 0;
                    }
                    if (i12 == -1) {
                        i12 = 0;
                    }
                    aVar.f1281b = i9;
                    aVar.f1282c = i10;
                    aVar.f1283d = i11;
                    aVar.f1284e = i12;
                }
                int i13 = this.f6376e;
                if (i13 == 0) {
                    throw new IllegalArgumentException("Must use non-zero containerViewId");
                }
                aVar.e(i13, rVarA, null, 2);
                aVar.g(rVarA);
                boolean z8 = c0Var != null && !zIsEmpty && c0Var.f5953a && ((k) o.J0(list2)).f5985t.z == dVar.z;
                if (zIsEmpty) {
                    z = true;
                } else {
                    String str2 = kVar.f5989x;
                    if (z8) {
                        if (list2.size() > 1) {
                            k0Var.v(new i0(k0Var, str2, -1), false);
                            if (!aVar.f1287h) {
                                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
                            }
                            aVar.f1286g = true;
                            aVar.f1288i = str2;
                        }
                        z = false;
                    } else {
                        if (!aVar.f1287h) {
                            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
                        }
                        aVar.f1286g = true;
                        aVar.f1288i = str2;
                        z = true;
                    }
                }
                aVar.f1295p = true;
                aVar.d(false);
                if (z) {
                }
            } else {
                k0Var.v(new j0(k0Var, kVar.f5989x, 0), false);
            }
            b().d(kVar);
        }
    }

    @Override // k3.n0
    public final void f(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            LinkedHashSet linkedHashSet = this.f6377f;
            linkedHashSet.clear();
            m.A0(stringArrayList, linkedHashSet);
        }
    }

    @Override // k3.n0
    public final Bundle g() {
        LinkedHashSet linkedHashSet = this.f6377f;
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return h.h(new y6.e("androidx-nav-fragment:navigator:savedIds", new ArrayList(linkedHashSet)));
    }

    @Override // k3.n0
    public final void h(k kVar, boolean z) {
        v4.d.m(kVar, "popUpTo");
        k0 k0Var = this.f6375d;
        if (k0Var.K()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        if (z) {
            List list = (List) b().f6013e.f9393s.getValue();
            k kVar2 = (k) o.E0(list);
            for (k kVar3 : o.O0(list.subList(list.indexOf(kVar), list.size()))) {
                if (v4.d.c(kVar3, kVar2)) {
                    Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + kVar3);
                } else {
                    k0Var.v(new j0(k0Var, kVar3.f5989x, 1), false);
                    this.f6377f.add(kVar3.f5989x);
                }
            }
        } else {
            k0Var.v(new i0(k0Var, kVar.f5989x, -1), false);
        }
        b().b(kVar, z);
    }
}
