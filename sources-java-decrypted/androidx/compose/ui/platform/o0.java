package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0.x0 f1054a = new c0.x0(c0.k1.f2529a, m0.f1040t);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0.t2 f1055b = new c0.t2(m0.f1041u);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c0.t2 f1056c = new c0.t2(m0.f1042v);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c0.t2 f1057d = new c0.t2(m0.f1043w);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c0.t2 f1058e = new c0.t2(m0.f1044x);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c0.t2 f1059f = new c0.t2(m0.f1045y);

    public static final void a(AndroidComposeView androidComposeView, i7.e eVar, c0.m mVar, int i9) {
        LinkedHashMap linkedHashMap;
        boolean z;
        v4.d.m(androidComposeView, "owner");
        v4.d.m(eVar, "content");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(1396852028);
        Context context = androidComposeView.getContext();
        d0Var.U(-492369756);
        Object objA = d0Var.A();
        s5.e eVar2 = c0.l.f2533s;
        if (objA == eVar2) {
            objA = c0.e0.z(context.getResources().getConfiguration(), c0.k1.f2529a);
            d0Var.e0(objA);
        }
        d0Var.q(false);
        c0.j1 j1Var = (c0.j1) objA;
        d0Var.U(1157296644);
        boolean zE = d0Var.e(j1Var);
        Object objA2 = d0Var.A();
        if (zE || objA2 == eVar2) {
            objA2 = new p.d0(17, j1Var);
            d0Var.e0(objA2);
        }
        d0Var.q(false);
        androidComposeView.setConfigurationChangeObserver((i7.c) objA2);
        d0Var.U(-492369756);
        Object objA3 = d0Var.A();
        if (objA3 == eVar2) {
            v4.d.l(context, "context");
            objA3 = new v0();
            d0Var.e0(objA3);
        }
        d0Var.q(false);
        v0 v0Var = (v0) objA3;
        r viewTreeOwners = androidComposeView.getViewTreeOwners();
        if (viewTreeOwners == null) {
            throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
        }
        d0Var.U(-492369756);
        Object objA4 = d0Var.A();
        t3.e eVar3 = viewTreeOwners.f1069b;
        if (objA4 == eVar2) {
            v4.d.m(eVar3, "owner");
            Object parent = androidComposeView.getParent();
            v4.d.k(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
            String strValueOf = tag instanceof String ? (String) tag : null;
            if (strValueOf == null) {
                strValueOf = String.valueOf(view.getId());
            }
            v4.d.m(strValueOf, "id");
            String str = k0.d.class.getSimpleName() + ':' + strValueOf;
            t3.c savedStateRegistry = eVar3.getSavedStateRegistry();
            Bundle bundleA = savedStateRegistry.a(str);
            if (bundleA != null) {
                linkedHashMap = new LinkedHashMap();
                Set<String> setKeySet = bundleA.keySet();
                v4.d.l(setKeySet, "this.keySet()");
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    Iterator it2 = it;
                    ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                    v4.d.k(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                    v4.d.l(str2, "key");
                    linkedHashMap.put(str2, parcelableArrayList);
                    it = it2;
                    bundleA = bundleA;
                }
            } else {
                linkedHashMap = null;
            }
            c0.t2 t2Var = k0.h.f5748a;
            k0.f fVar = new k0.f(linkedHashMap);
            try {
                savedStateRegistry.c(str, new d.n(1, fVar));
                z = true;
            } catch (IllegalArgumentException unused) {
                z = false;
            }
            h1 h1Var = new h1(fVar, new i1(z, savedStateRegistry, str));
            d0Var.e0(h1Var);
            objA4 = h1Var;
        }
        d0Var.q(false);
        h1 h1Var2 = (h1) objA4;
        c0.e0.b(y6.l.f10897a, new p.d0(18, h1Var2), d0Var);
        v4.d.l(context, "context");
        c0.n2 n2Var = (c0.n2) j1Var;
        Configuration configuration = (Configuration) n2Var.getValue();
        d0Var.U(-485908294);
        d0Var.U(-492369756);
        Object objA5 = d0Var.A();
        if (objA5 == eVar2) {
            objA5 = new h1.a();
            d0Var.e0(objA5);
        }
        d0Var.q(false);
        h1.a aVar = (h1.a) objA5;
        d0Var.U(-492369756);
        Object objA6 = d0Var.A();
        Object obj = objA6;
        if (objA6 == eVar2) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            d0Var.e0(configuration2);
            obj = configuration2;
        }
        d0Var.q(false);
        Configuration configuration3 = (Configuration) obj;
        d0Var.U(-492369756);
        Object objA7 = d0Var.A();
        if (objA7 == eVar2) {
            objA7 = new n0(configuration3, aVar);
            d0Var.e0(objA7);
        }
        d0Var.q(false);
        c0.e0.b(aVar, new e3(context, 1, (n0) objA7), d0Var);
        d0Var.q(false);
        Configuration configuration4 = (Configuration) n2Var.getValue();
        v4.d.l(configuration4, "configuration");
        androidx.lifecycle.v vVar = viewTreeOwners.f1068a;
        int i10 = 6;
        c0.e0.a(new c0.t1[]{f1054a.b(configuration4), f1055b.b(context), f1057d.b(vVar), f1058e.b(eVar3), k0.h.f5748a.b(h1Var2), f1059f.b(androidComposeView.getView()), f1056c.b(aVar)}, q4.a.C(d0Var, 1471621628, new r.u(androidComposeView, v0Var, eVar, i9, 2)), d0Var, 56);
        c0.u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new u.p(i9, i10, androidComposeView, eVar);
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
