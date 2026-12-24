package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1748s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1749t;

    public /* synthetic */ f0(RecyclerView recyclerView, int i9) {
        this.f1748s = i9;
        this.f1749t = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        int i9 = this.f1748s;
        RecyclerView recyclerView3 = this.f1749t;
        switch (i9) {
            case 0:
                if (recyclerView3.K && !recyclerView3.isLayoutRequested()) {
                    if (!recyclerView3.I) {
                        recyclerView3.requestLayout();
                    } else if (!recyclerView3.N) {
                        recyclerView3.m();
                    } else {
                        recyclerView3.M = true;
                    }
                    break;
                }
                break;
            default:
                m0 m0Var = recyclerView3.f1636e0;
                if (m0Var != null) {
                    k kVar = (k) m0Var;
                    ArrayList arrayList = kVar.f1785h;
                    boolean z = !arrayList.isEmpty();
                    ArrayList arrayList2 = kVar.f1787j;
                    boolean z8 = !arrayList2.isEmpty();
                    ArrayList arrayList3 = kVar.f1788k;
                    boolean z9 = !arrayList3.isEmpty();
                    ArrayList arrayList4 = kVar.f1786i;
                    boolean z10 = !arrayList4.isEmpty();
                    if (z || z8 || z10 || z9) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            recyclerView2 = recyclerView3;
                            long j5 = kVar.f1818d;
                            if (zHasNext) {
                                h1 h1Var = (h1) it.next();
                                View view = h1Var.itemView;
                                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                                kVar.f1794q.add(h1Var);
                                viewPropertyAnimatorAnimate.setDuration(j5).alpha(0.0f).setListener(new f(kVar, h1Var, viewPropertyAnimatorAnimate, view)).start();
                                recyclerView3 = recyclerView2;
                            } else {
                                arrayList.clear();
                                if (z8) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    kVar.f1790m.add(arrayList5);
                                    arrayList2.clear();
                                    e eVar = new e(kVar, arrayList5, 0);
                                    if (z) {
                                        View view2 = ((j) arrayList5.get(0)).f1776a.itemView;
                                        WeakHashMap weakHashMap = r2.y0.f7923a;
                                        r2.h0.n(view2, eVar, j5);
                                    } else {
                                        eVar.run();
                                    }
                                }
                                if (z9) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    kVar.f1791n.add(arrayList6);
                                    arrayList3.clear();
                                    e eVar2 = new e(kVar, arrayList6, 1);
                                    if (z) {
                                        View view3 = ((i) arrayList6.get(0)).f1768a.itemView;
                                        WeakHashMap weakHashMap2 = r2.y0.f7923a;
                                        r2.h0.n(view3, eVar2, j5);
                                    } else {
                                        eVar2.run();
                                    }
                                }
                                if (z10) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    kVar.f1789l.add(arrayList7);
                                    arrayList4.clear();
                                    e eVar3 = new e(kVar, arrayList7, 2);
                                    if (z || z8 || z9) {
                                        if (!z) {
                                            j5 = 0;
                                        }
                                        long jMax = Math.max(z8 ? kVar.f1819e : 0L, z9 ? kVar.f1820f : 0L) + j5;
                                        View view4 = ((h1) arrayList7.get(0)).itemView;
                                        WeakHashMap weakHashMap3 = r2.y0.f7923a;
                                        r2.h0.n(view4, eVar3, jMax);
                                    } else {
                                        eVar3.run();
                                    }
                                }
                            }
                        }
                    } else {
                        recyclerView2 = recyclerView3;
                    }
                    recyclerView = recyclerView2;
                } else {
                    recyclerView = recyclerView3;
                }
                recyclerView.C0 = false;
                break;
        }
    }
}
