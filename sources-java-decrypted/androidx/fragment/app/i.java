package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f1 {
    public static void i(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (r2.c1.b(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            if (childAt.getVisibility() == 0) {
                i(arrayList, childAt);
            }
        }
    }

    public static void j(o.b bVar, View view) {
        WeakHashMap weakHashMap = r2.y0.f7923a;
        String strK = r2.n0.k(view);
        if (strK != null) {
            bVar.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = viewGroup.getChildAt(i9);
                if (childAt.getVisibility() == 0) {
                    j(bVar, childAt);
                }
            }
        }
    }

    public static void k(o.b bVar, Collection collection) {
        Iterator it = ((o.h) bVar.entrySet()).iterator();
        while (it.hasNext()) {
            View view = (View) ((Map.Entry) it.next()).getValue();
            WeakHashMap weakHashMap = r2.y0.f7923a;
            if (!collection.contains(r2.n0.k(view))) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:234:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:247:0x071f  */
    /* JADX WARN: Code duplicated, block: B:251:0x073e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0741  */
    /* JADX WARN: Code duplicated, block: B:255:0x0747  */
    /* JADX WARN: Code duplicated, block: B:258:0x076e  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:263:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:267:0x07be  */
    /* JADX WARN: Code duplicated, block: B:270:0x07d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:273:0x07df  */
    /* JADX WARN: Code duplicated, block: B:276:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:277:0x0804  */
    /* JADX WARN: Code duplicated, block: B:279:0x081e  */
    /* JADX WARN: Code duplicated, block: B:284:0x0855 A[LOOP:6: B:282:0x084f->B:284:0x0855, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:287:0x086f  */
    /* JADX WARN: Code duplicated, block: B:319:0x0706 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x0702 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x0739 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x0718 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x07ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x07b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x07d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:247:0x071f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:258:0x076e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:279:0x081e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:287:0x086f, please report this as an issue */
    @Override // androidx.fragment.app.f1
    public final void b(ArrayList arrayList, boolean z) {
        HashMap map;
        String str;
        ArrayList arrayList2;
        ArrayList<g> arrayList3;
        e1 e1Var;
        e1 e1Var2;
        String str2;
        Iterator it;
        e1 e1Var3;
        View view;
        Rect rect;
        View view2;
        ArrayList arrayList4;
        Rect rect2;
        HashMap map2;
        e1 e1Var4;
        String str3;
        View view3;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        View view4;
        boolean zContainsValue;
        Context context;
        ArrayList<g> arrayList10;
        boolean z8;
        e1 e1Var5;
        r rVar;
        StringBuilder sb;
        String str4;
        View view5;
        Animation animation;
        v vVarH;
        Animator animator;
        e1 e1Var6;
        r rVar2;
        boolean z9;
        ArrayList arrayList11;
        Iterator it2 = arrayList.iterator();
        e1 e1Var7 = null;
        e1 e1Var8 = null;
        while (it2.hasNext()) {
            e1 e1Var9 = (e1) it2.next();
            int iE = a2.a.e(e1Var9.f1337c.X);
            int iE2 = q.i.e(e1Var9.f1335a);
            if (iE2 != 0) {
                if (iE2 != 1) {
                    if (iE2 == 2 || iE2 == 3) {
                    }
                } else if (iE != 2) {
                    e1Var8 = e1Var9;
                }
            }
            if (iE == 2 && e1Var7 == null) {
                e1Var7 = e1Var9;
            }
        }
        String str5 = "FragmentManager";
        String str6 = " to ";
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Executing operations from " + e1Var7 + " to " + e1Var8);
        }
        ArrayList arrayList12 = new ArrayList();
        ArrayList<h> arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList(arrayList);
        Iterator it3 = arrayList.iterator();
        while (true) {
            boolean z10 = false;
            if (!it3.hasNext()) {
                break;
            }
            e1 e1Var10 = (e1) it3.next();
            n2.d dVar = new n2.d();
            e1Var10.d();
            HashSet hashSet = e1Var10.f1339e;
            hashSet.add(dVar);
            g gVar = new g(e1Var10, dVar);
            gVar.f1355d = false;
            gVar.f1354c = z;
            arrayList12.add(gVar);
            n2.d dVar2 = new n2.d();
            e1Var10.d();
            hashSet.add(dVar2);
            if (z) {
                if (e1Var10 == e1Var7) {
                    z10 = true;
                }
            } else if (e1Var10 == e1Var8) {
                z10 = true;
            }
            arrayList13.add(new h(e1Var10, dVar2, z, z10));
            e1Var10.f1338d.add(new o2.a(this, arrayList14, e1Var10, 3));
        }
        HashMap map3 = new HashMap();
        Iterator it4 = arrayList13.iterator();
        a1 a1Var = null;
        while (it4.hasNext()) {
            h hVar = (h) it4.next();
            if (!hVar.e()) {
                Object obj = hVar.f1359c;
                a1 a1VarH = hVar.h(obj);
                Object obj2 = hVar.f1361e;
                Iterator it5 = it4;
                a1 a1VarH2 = hVar.h(obj2);
                ArrayList arrayList15 = arrayList14;
                ArrayList arrayList16 = arrayList12;
                if (a1VarH != null && a1VarH2 != null && a1VarH != a1VarH2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + ((e1) hVar.f3787a).f1337c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2);
                }
                if (a1VarH == null) {
                    a1VarH = a1VarH2;
                }
                if (a1Var == null) {
                    a1Var = a1VarH;
                } else if (a1VarH != null && a1Var != a1VarH) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + ((e1) hVar.f3787a).f1337c + " returned Transition " + obj + " which uses a different Transition  type than other Fragments.");
                }
                it4 = it5;
                arrayList14 = arrayList15;
                arrayList12 = arrayList16;
            }
        }
        ArrayList arrayList17 = arrayList14;
        ArrayList arrayList18 = arrayList12;
        ViewGroup viewGroup = this.f1349a;
        if (a1Var == null) {
            for (h hVar2 : arrayList13) {
                map3.put((e1) hVar2.f3787a, Boolean.FALSE);
                hVar2.b();
            }
            map = map3;
            e1Var = e1Var8;
            str = " to ";
            arrayList2 = arrayList17;
            arrayList3 = arrayList18;
        } else {
            View view6 = new View(viewGroup.getContext());
            Rect rect3 = new Rect();
            ArrayList arrayList19 = new ArrayList();
            ArrayList arrayList20 = new ArrayList();
            o.b bVar = new o.b();
            Iterator it6 = arrayList13.iterator();
            Object obj3 = null;
            View view7 = null;
            boolean z11 = false;
            while (it6.hasNext()) {
                ArrayList arrayList21 = arrayList13;
                Object obj4 = ((h) it6.next()).f1361e;
                if (obj4 == null || e1Var7 == null || e1Var8 == null) {
                    arrayList4 = arrayList20;
                    rect2 = rect3;
                    map2 = map3;
                    e1Var4 = e1Var8;
                    str3 = str6;
                    view3 = view7;
                    arrayList5 = arrayList19;
                } else {
                    Object objR = a1Var.r(a1Var.f(obj4));
                    r rVar3 = e1Var8.f1337c;
                    p pVar = rVar3.f1448a0;
                    if (pVar == null || (arrayList6 = pVar.f1433g) == null) {
                        arrayList6 = new ArrayList();
                    }
                    Rect rect4 = rect3;
                    r rVar4 = e1Var7.f1337c;
                    p pVar2 = rVar4.f1448a0;
                    if (pVar2 == null || (arrayList7 = pVar2.f1433g) == null) {
                        arrayList7 = new ArrayList();
                    }
                    str3 = str6;
                    p pVar3 = rVar4.f1448a0;
                    if (pVar3 == null || (arrayList8 = pVar3.f1434h) == null) {
                        arrayList8 = new ArrayList();
                    }
                    HashMap map4 = map3;
                    int i9 = 0;
                    while (i9 < arrayList8.size()) {
                        int iIndexOf = arrayList6.indexOf(arrayList8.get(i9));
                        ArrayList arrayList22 = arrayList8;
                        if (iIndexOf != -1) {
                            arrayList6.set(iIndexOf, (String) arrayList7.get(i9));
                        }
                        i9++;
                        arrayList8 = arrayList22;
                    }
                    p pVar4 = rVar3.f1448a0;
                    if (pVar4 == null || (arrayList9 = pVar4.f1434h) == null) {
                        arrayList9 = new ArrayList();
                    }
                    int i10 = 0;
                    for (int size = arrayList6.size(); i10 < size; size = size) {
                        bVar.put((String) arrayList6.get(i10), (String) arrayList9.get(i10));
                        i10++;
                    }
                    if (Log.isLoggable(str5, 2)) {
                        Log.v(str5, ">>> entering view names <<<");
                        for (Iterator it7 = arrayList9.iterator(); it7.hasNext(); it7 = it7) {
                            Log.v(str5, "Name: " + ((String) it7.next()));
                        }
                        Log.v(str5, ">>> exiting view names <<<");
                        for (Iterator it8 = arrayList6.iterator(); it8.hasNext(); it8 = it8) {
                            Log.v(str5, "Name: " + ((String) it8.next()));
                        }
                    }
                    o.b bVar2 = new o.b();
                    j(bVar2, rVar4.X);
                    i.d.r(bVar2, arrayList6);
                    i.d.r(bVar, bVar2.keySet());
                    o.b bVar3 = new o.b();
                    j(bVar3, rVar3.X);
                    i.d.r(bVar3, arrayList9);
                    i.d.r(bVar3, bVar.values());
                    y0 y0Var = t0.f1482a;
                    for (int i11 = bVar.f6805u - 1; i11 >= 0; i11--) {
                        if (!bVar3.containsKey((String) bVar.j(i11))) {
                            bVar.i(i11);
                        }
                    }
                    k(bVar2, bVar.keySet());
                    k(bVar3, bVar.values());
                    if (bVar.isEmpty()) {
                        arrayList19.clear();
                        arrayList20.clear();
                        bVar = bVar;
                        arrayList4 = arrayList20;
                        e1Var4 = e1Var8;
                        str5 = str5;
                        arrayList17 = arrayList17;
                        arrayList18 = arrayList18;
                        arrayList21 = arrayList21;
                        rect2 = rect4;
                        map2 = map4;
                        obj3 = null;
                        arrayList5 = arrayList19;
                    } else {
                        View view8 = view7;
                        ArrayList arrayList23 = arrayList20;
                        arrayList5 = arrayList19;
                        ArrayList arrayList24 = arrayList6;
                        e1 e1Var11 = e1Var8;
                        view3 = view8;
                        rect2 = rect4;
                        r2.b0.a(viewGroup, new f(this, e1Var8, e1Var7, z, bVar3));
                        arrayList5.addAll(bVar2.values());
                        if (!arrayList24.isEmpty()) {
                            View view9 = (View) bVar2.getOrDefault((String) arrayList24.get(0), null);
                            a1Var.m(view9, objR);
                            view3 = view9;
                        }
                        arrayList4 = arrayList23;
                        arrayList4.addAll(bVar3.values());
                        if (!arrayList9.isEmpty() && (view4 = (View) bVar3.getOrDefault((String) arrayList9.get(0), null)) != null) {
                            r2.b0.a(viewGroup, new i.g(this, a1Var, view4, rect2, 1));
                            z11 = true;
                        }
                        a1Var.p(objR, view6, arrayList5);
                        a1Var.l(objR, null, null, objR, arrayList4);
                        Boolean bool = Boolean.TRUE;
                        map2 = map4;
                        map2.put(e1Var7, bool);
                        e1Var4 = e1Var11;
                        map2.put(e1Var4, bool);
                        obj3 = objR;
                    }
                    arrayList20 = arrayList4;
                    e1Var8 = e1Var4;
                    arrayList19 = arrayList5;
                    arrayList13 = arrayList21;
                    arrayList18 = arrayList18;
                    rect3 = rect2;
                    str6 = str3;
                    str5 = str5;
                    arrayList17 = arrayList17;
                    map3 = map2;
                    bVar = bVar;
                }
                view7 = view3;
                arrayList20 = arrayList4;
                e1Var8 = e1Var4;
                arrayList19 = arrayList5;
                arrayList13 = arrayList21;
                arrayList18 = arrayList18;
                rect3 = rect2;
                str6 = str3;
                str5 = str5;
                arrayList17 = arrayList17;
                map3 = map2;
                bVar = bVar;
            }
            o.k kVar = bVar;
            ArrayList arrayList25 = arrayList20;
            ArrayList arrayList26 = arrayList13;
            Rect rect5 = rect3;
            map = map3;
            e1 e1Var12 = e1Var8;
            String str7 = str5;
            str = str6;
            View view10 = view7;
            arrayList2 = arrayList17;
            arrayList3 = arrayList18;
            ArrayList arrayList27 = arrayList19;
            ArrayList arrayList28 = new ArrayList();
            Iterator it9 = arrayList26.iterator();
            Object objJ = null;
            Object objJ2 = null;
            while (it9.hasNext()) {
                h hVar3 = (h) it9.next();
                if (hVar3.e()) {
                    map.put((e1) hVar3.f3787a, Boolean.FALSE);
                    hVar3.b();
                } else {
                    Object objF = a1Var.f(hVar3.f1359c);
                    e1 e1Var13 = (e1) hVar3.f3787a;
                    boolean z12 = obj3 != null && (e1Var13 == e1Var7 || e1Var13 == e1Var12);
                    if (objF == null) {
                        if (!z12) {
                            map.put(e1Var13, Boolean.FALSE);
                            hVar3.b();
                        }
                        it = it9;
                        e1Var3 = e1Var12;
                        view = view6;
                        arrayList27 = arrayList27;
                        rect = rect5;
                        view2 = view10;
                    } else {
                        it = it9;
                        ArrayList arrayList29 = new ArrayList();
                        e1Var3 = e1Var12;
                        i(arrayList29, e1Var13.f1337c.X);
                        if (z12) {
                            if (e1Var13 == e1Var7) {
                                arrayList29.removeAll(arrayList27);
                            } else {
                                arrayList29.removeAll(arrayList25);
                            }
                        }
                        if (arrayList29.isEmpty()) {
                            a1Var.a(view6, objF);
                            view = view6;
                        } else {
                            a1Var.b(objF, arrayList29);
                            a1Var.l(objF, objF, arrayList29, null, null);
                            view = view6;
                            if (e1Var13.f1335a == 3) {
                                arrayList2.remove(e1Var13);
                                ArrayList arrayList30 = new ArrayList(arrayList29);
                                r rVar5 = e1Var13.f1337c;
                                arrayList30.remove(rVar5.X);
                                a1Var.k(objF, rVar5.X, arrayList30);
                                r2.b0.a(viewGroup, new j.j(this, 4, arrayList29));
                            }
                        }
                        if (e1Var13.f1335a == 2) {
                            arrayList28.addAll(arrayList29);
                            rect = rect5;
                            if (z11) {
                                a1Var.n(objF, rect);
                            }
                            view2 = view10;
                        } else {
                            rect = rect5;
                            view2 = view10;
                            a1Var.m(view2, objF);
                        }
                        map.put(e1Var13, Boolean.TRUE);
                        if (hVar3.f1360d) {
                            objJ = a1Var.j(objJ, objF);
                        } else {
                            objJ2 = a1Var.j(objJ2, objF);
                        }
                    }
                    rect5 = rect;
                    view10 = view2;
                    view6 = view;
                    it9 = it;
                    arrayList27 = arrayList27;
                    e1Var12 = e1Var3;
                }
            }
            e1Var = e1Var12;
            ArrayList arrayList31 = arrayList27;
            Object objI = a1Var.i(objJ, objJ2, obj3);
            if (objI != null) {
                Iterator it10 = arrayList26.iterator();
                while (it10.hasNext()) {
                    h hVar4 = (h) it10.next();
                    if (!hVar4.e()) {
                        e1 e1Var14 = (e1) hVar4.f3787a;
                        e1 e1Var15 = e1Var;
                        boolean z13 = obj3 != null && (e1Var14 == e1Var7 || e1Var14 == e1Var15);
                        if (hVar4.f1359c != null || z13) {
                            WeakHashMap weakHashMap = r2.y0.f7923a;
                            if (r2.k0.c(viewGroup)) {
                                str2 = str7;
                                r rVar6 = ((e1) hVar4.f3787a).f1337c;
                                it10 = it10;
                                a1Var.o(objI, (n2.d) hVar4.f3788b, new o2.a(this, hVar4, e1Var14, 4));
                            } else {
                                str2 = str7;
                                if (Log.isLoggable(str2, 2)) {
                                    Log.v(str2, "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + e1Var14);
                                }
                                hVar4.b();
                            }
                            e1Var = e1Var15;
                            str7 = str2;
                            it10 = it10;
                        } else {
                            str2 = str7;
                        }
                        e1Var = e1Var15;
                        str7 = str2;
                        it10 = it10;
                    }
                }
                str5 = str7;
                e1 e1Var16 = e1Var;
                WeakHashMap weakHashMap2 = r2.y0.f7923a;
                if (r2.k0.c(viewGroup)) {
                    t0.a(arrayList28, 4);
                    ArrayList arrayList32 = new ArrayList();
                    int size2 = arrayList25.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        View view11 = (View) arrayList25.get(i12);
                        WeakHashMap weakHashMap3 = r2.y0.f7923a;
                        arrayList32.add(r2.n0.k(view11));
                        r2.n0.v(view11, null);
                    }
                    if (Log.isLoggable(str5, 2)) {
                        Log.v(str5, ">>>>> Beginning transition <<<<<");
                        Log.v(str5, ">>>>> SharedElementFirstOutViews <<<<<");
                        for (Iterator it11 = arrayList31.iterator(); it11.hasNext(); it11 = it11) {
                            View view12 = (View) it11.next();
                            Log.v(str5, "View: " + view12 + " Name: " + r2.n0.k(view12));
                        }
                        Log.v(str5, ">>>>> SharedElementLastInViews <<<<<");
                        for (Iterator it12 = arrayList25.iterator(); it12.hasNext(); it12 = it12) {
                            View view13 = (View) it12.next();
                            Log.v(str5, "View: " + view13 + " Name: " + r2.n0.k(view13));
                        }
                    }
                    a1Var.c(viewGroup, objI);
                    int size3 = arrayList25.size();
                    ArrayList arrayList33 = new ArrayList();
                    int i13 = 0;
                    while (i13 < size3) {
                        ArrayList arrayList34 = arrayList31;
                        View view14 = (View) arrayList34.get(i13);
                        WeakHashMap weakHashMap4 = r2.y0.f7923a;
                        e1 e1Var17 = e1Var16;
                        String strK = r2.n0.k(view14);
                        arrayList33.add(strK);
                        if (strK == null) {
                            e1Var2 = e1Var7;
                        } else {
                            e1Var2 = e1Var7;
                            r2.n0.v(view14, null);
                            o.k kVar2 = kVar;
                            String str8 = (String) kVar2.getOrDefault(strK, null);
                            kVar = kVar2;
                            for (int i14 = 0; i14 < size3; i14++) {
                                if (str8.equals(arrayList32.get(i14))) {
                                    r2.n0.v((View) arrayList25.get(i14), strK);
                                    break;
                                }
                            }
                        }
                        i13++;
                        arrayList31 = arrayList34;
                        e1Var7 = e1Var2;
                        e1Var16 = e1Var17;
                    }
                    e1Var = e1Var16;
                    e1Var7 = e1Var7;
                    ArrayList arrayList35 = arrayList31;
                    r2.b0.a(viewGroup, new z0(a1Var, size3, arrayList25, arrayList32, arrayList35, arrayList33, 0));
                    t0.a(arrayList28, 0);
                    a1Var.q(obj3, arrayList35, arrayList25);
                } else {
                    e1Var = e1Var16;
                }
                zContainsValue = map.containsValue(Boolean.TRUE);
                context = viewGroup.getContext();
                arrayList10 = new ArrayList();
                z8 = false;
                for (g gVar2 : arrayList3) {
                    if (gVar2.e() || (vVarH = gVar2.h(context)) == null) {
                        gVar2.b();
                    } else {
                        animator = vVarH.f1487b;
                        if (animator == null) {
                            arrayList10.add(gVar2);
                        } else {
                            e1Var6 = (e1) gVar2.f3787a;
                            rVar2 = e1Var6.f1337c;
                            if (Boolean.TRUE.equals(map.get(e1Var6))) {
                                if (Log.isLoggable(str5, 2)) {
                                    Log.v(str5, "Ignoring Animator set on " + rVar2 + " as this Fragment was involved in a Transition.");
                                }
                                gVar2.b();
                            } else {
                                if (e1Var6.f1335a == 3) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                arrayList11 = arrayList2;
                                if (z9) {
                                    arrayList11.remove(e1Var6);
                                }
                                View view15 = rVar2.X;
                                viewGroup.startViewTransition(view15);
                                animator.addListener(new d(viewGroup, view15, z9, e1Var6, gVar2));
                                animator.setTarget(view15);
                                animator.start();
                                if (Log.isLoggable(str5, 2)) {
                                    Log.v(str5, "Animator from operation " + e1Var6 + " has started.");
                                }
                                ((n2.d) gVar2.f3788b).a(new d.e(this, animator, e1Var6, 8));
                                arrayList2 = arrayList11;
                                z8 = true;
                            }
                        }
                    }
                }
                ArrayList<e1> arrayList36 = arrayList2;
                for (g gVar3 : arrayList10) {
                    e1Var5 = (e1) gVar3.f3787a;
                    rVar = e1Var5.f1337c;
                    if (zContainsValue) {
                        if (Log.isLoggable(str5, 2)) {
                            sb = new StringBuilder("Ignoring Animation set on ");
                            sb.append(rVar);
                            str4 = " as Animations cannot run alongside Transitions.";
                            sb.append(str4);
                            Log.v(str5, sb.toString());
                        }
                        gVar3.b();
                    } else if (z8) {
                        if (Log.isLoggable(str5, 2)) {
                            sb = new StringBuilder("Ignoring Animation set on ");
                            sb.append(rVar);
                            str4 = " as Animations cannot run alongside Animators.";
                            sb.append(str4);
                            Log.v(str5, sb.toString());
                        }
                        gVar3.b();
                    } else {
                        view5 = rVar.X;
                        v vVarH2 = gVar3.h(context);
                        vVarH2.getClass();
                        animation = vVarH2.f1486a;
                        animation.getClass();
                        if (e1Var5.f1335a != 1) {
                            view5.startAnimation(animation);
                            gVar3.b();
                        } else {
                            viewGroup.startViewTransition(view5);
                            w wVar = new w(animation, viewGroup, view5);
                            wVar.setAnimationListener(new e(e1Var5, viewGroup, view5, gVar3));
                            view5.startAnimation(wVar);
                            if (Log.isLoggable(str5, 2)) {
                                Log.v(str5, "Animation from operation " + e1Var5 + " has started.");
                            }
                        }
                        ((n2.d) gVar3.f3788b).a(new q0.d(this, view5, viewGroup, gVar3, e1Var5));
                        zContainsValue = zContainsValue;
                    }
                }
                for (e1 e1Var18 : arrayList36) {
                    a2.a.c(e1Var18.f1335a, e1Var18.f1337c.X);
                }
                arrayList36.clear();
                if (Log.isLoggable(str5, 2)) {
                    Log.v(str5, "Completed executing operations from " + e1Var7 + str + e1Var);
                }
            }
            str5 = str7;
        }
        zContainsValue = map.containsValue(Boolean.TRUE);
        context = viewGroup.getContext();
        arrayList10 = new ArrayList();
        z8 = false;
        while (r2.hasNext()) {
            if (gVar2.e()) {
                animator = vVarH.f1487b;
                if (animator == null) {
                    arrayList10.add(gVar2);
                } else {
                    e1Var6 = (e1) gVar2.f3787a;
                    rVar2 = e1Var6.f1337c;
                    if (Boolean.TRUE.equals(map.get(e1Var6))) {
                        if (Log.isLoggable(str5, 2)) {
                            Log.v(str5, "Ignoring Animator set on " + rVar2 + " as this Fragment was involved in a Transition.");
                        }
                        gVar2.b();
                    } else {
                        if (e1Var6.f1335a == 3) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        arrayList11 = arrayList2;
                        if (z9) {
                            arrayList11.remove(e1Var6);
                        }
                        View view16 = rVar2.X;
                        viewGroup.startViewTransition(view16);
                        animator.addListener(new d(viewGroup, view16, z9, e1Var6, gVar2));
                        animator.setTarget(view16);
                        animator.start();
                        if (Log.isLoggable(str5, 2)) {
                            Log.v(str5, "Animator from operation " + e1Var6 + " has started.");
                        }
                        ((n2.d) gVar2.f3788b).a(new d.e(this, animator, e1Var6, 8));
                        arrayList2 = arrayList11;
                        z8 = true;
                    }
                }
            }
            gVar2.b();
        }
        ArrayList<e1> arrayList37 = arrayList2;
        while (r10.hasNext()) {
            e1Var5 = (e1) gVar3.f3787a;
            rVar = e1Var5.f1337c;
            if (zContainsValue) {
                if (Log.isLoggable(str5, 2)) {
                    sb = new StringBuilder("Ignoring Animation set on ");
                    sb.append(rVar);
                    str4 = " as Animations cannot run alongside Transitions.";
                    sb.append(str4);
                    Log.v(str5, sb.toString());
                }
                gVar3.b();
            } else if (z8) {
                if (Log.isLoggable(str5, 2)) {
                    sb = new StringBuilder("Ignoring Animation set on ");
                    sb.append(rVar);
                    str4 = " as Animations cannot run alongside Animators.";
                    sb.append(str4);
                    Log.v(str5, sb.toString());
                }
                gVar3.b();
            } else {
                view5 = rVar.X;
                v vVarH3 = gVar3.h(context);
                vVarH3.getClass();
                animation = vVarH3.f1486a;
                animation.getClass();
                if (e1Var5.f1335a != 1) {
                    view5.startAnimation(animation);
                    gVar3.b();
                } else {
                    viewGroup.startViewTransition(view5);
                    w wVar2 = new w(animation, viewGroup, view5);
                    wVar2.setAnimationListener(new e(e1Var5, viewGroup, view5, gVar3));
                    view5.startAnimation(wVar2);
                    if (Log.isLoggable(str5, 2)) {
                        Log.v(str5, "Animation from operation " + e1Var5 + " has started.");
                    }
                }
                ((n2.d) gVar3.f3788b).a(new q0.d(this, view5, viewGroup, gVar3, e1Var5));
                zContainsValue = zContainsValue;
            }
        }
        while (r0.hasNext()) {
            a2.a.c(e1Var18.f1335a, e1Var18.f1337c.X);
        }
        arrayList37.clear();
        if (Log.isLoggable(str5, 2)) {
            Log.v(str5, "Completed executing operations from " + e1Var7 + str + e1Var);
        }
    }
}
