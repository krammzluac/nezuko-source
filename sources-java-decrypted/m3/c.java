package m3;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.d0;
import androidx.fragment.app.k0;
import androidx.fragment.app.p0;
import androidx.fragment.app.r;
import androidx.lifecycle.x;
import j7.v;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import k3.c0;
import k3.k;
import k3.m;
import k3.m0;
import k3.n;
import k3.n0;
import k3.w;
import z6.o;

/* JADX INFO: loaded from: classes.dex */
@m0("dialog")
public final class c extends n0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f6370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0 f6371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f6372e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f6373f = new m(1, this);

    public c(Context context, k0 k0Var) {
        this.f6370c = context;
        this.f6371d = k0Var;
    }

    @Override // k3.n0
    public final w a() {
        return new b(this);
    }

    @Override // k3.n0
    public final void d(List list, c0 c0Var) {
        k0 k0Var = this.f6371d;
        if (k0Var.K()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            b bVar = (b) kVar.f5985t;
            String str = bVar.C;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set".toString());
            }
            char cCharAt = str.charAt(0);
            Context context = this.f6370c;
            if (cCharAt == '.') {
                str = context.getPackageName() + str;
            }
            d0 d0VarE = k0Var.E();
            context.getClassLoader();
            r rVarA = d0VarE.a(str);
            v4.d.l(rVarA, "fragmentManager.fragment…ader, className\n        )");
            if (!androidx.fragment.app.m.class.isAssignableFrom(rVarA.getClass())) {
                StringBuilder sb = new StringBuilder("Dialog destination ");
                String str2 = bVar.C;
                if (str2 == null) {
                    throw new IllegalStateException("DialogFragment class was not set".toString());
                }
                throw new IllegalArgumentException(a2.a.q(sb, str2, " is not an instance of DialogFragment").toString());
            }
            androidx.fragment.app.m mVar = (androidx.fragment.app.m) rVarA;
            mVar.G(kVar.f5986u);
            mVar.f1453f0.a(this.f6373f);
            mVar.f1409z0 = false;
            mVar.A0 = true;
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(k0Var);
            aVar.f1295p = true;
            aVar.e(0, mVar, kVar.f5989x, 1);
            aVar.d(false);
            b().d(kVar);
        }
    }

    @Override // k3.n0
    public final void e(n nVar) {
        x xVar;
        this.f6017a = nVar;
        this.f6018b = true;
        Iterator it = ((List) nVar.f6013e.f9393s.getValue()).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k0 k0Var = this.f6371d;
            if (!zHasNext) {
                k0Var.f1383m.add(new p0() { // from class: m3.a
                    @Override // androidx.fragment.app.p0
                    public final void a(k0 k0Var2, r rVar) {
                        c cVar = this.f6369s;
                        v4.d.m(cVar, "this$0");
                        LinkedHashSet linkedHashSet = cVar.f6372e;
                        String str = rVar.Q;
                        v.b(linkedHashSet);
                        if (linkedHashSet.remove(str)) {
                            rVar.f1453f0.a(cVar.f6373f);
                        }
                    }
                });
                return;
            }
            k kVar = (k) it.next();
            androidx.fragment.app.m mVar = (androidx.fragment.app.m) k0Var.C(kVar.f5989x);
            if (mVar == null || (xVar = mVar.f1453f0) == null) {
                this.f6372e.add(kVar.f5989x);
            } else {
                xVar.a(this.f6373f);
            }
        }
    }

    @Override // k3.n0
    public final void h(k kVar, boolean z) {
        v4.d.m(kVar, "popUpTo");
        k0 k0Var = this.f6371d;
        if (k0Var.K()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) b().f6013e.f9393s.getValue();
        Iterator it = o.O0(list.subList(list.indexOf(kVar), list.size())).iterator();
        while (it.hasNext()) {
            r rVarC = k0Var.C(((k) it.next()).f5989x);
            if (rVarC != null) {
                rVarC.f1453f0.b(this.f6373f);
                ((androidx.fragment.app.m) rVarC).I(false, false);
            }
        }
        b().b(kVar, z);
    }
}
