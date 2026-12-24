package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1722s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1723t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ k f1724u;

    public /* synthetic */ e(k kVar, ArrayList arrayList, int i9) {
        this.f1722s = i9;
        this.f1724u = kVar;
        this.f1723t = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f1722s;
        k kVar = this.f1724u;
        ArrayList<j> arrayList = this.f1723t;
        switch (i9) {
            case 0:
                for (j jVar : arrayList) {
                    h1 h1Var = jVar.f1776a;
                    kVar.getClass();
                    View view = h1Var.itemView;
                    int i10 = jVar.f1779d - jVar.f1777b;
                    int i11 = jVar.f1780e - jVar.f1778c;
                    if (i10 != 0) {
                        view.animate().translationX(0.0f);
                    }
                    if (i11 != 0) {
                        view.animate().translationY(0.0f);
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    kVar.f1793p.add(h1Var);
                    viewPropertyAnimatorAnimate.setDuration(kVar.f1819e).setListener(new g(kVar, h1Var, i10, view, i11, viewPropertyAnimatorAnimate)).start();
                }
                arrayList.clear();
                kVar.f1790m.remove(arrayList);
                break;
            case 1:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    i iVar = (i) it.next();
                    kVar.getClass();
                    h1 h1Var2 = iVar.f1768a;
                    View view2 = h1Var2 == null ? null : h1Var2.itemView;
                    h1 h1Var3 = iVar.f1769b;
                    View view3 = h1Var3 != null ? h1Var3.itemView : null;
                    ArrayList arrayList2 = kVar.f1795r;
                    long j5 = kVar.f1820f;
                    if (view2 != null) {
                        ViewPropertyAnimator duration = view2.animate().setDuration(j5);
                        arrayList2.add(iVar.f1768a);
                        duration.translationX(iVar.f1772e - iVar.f1770c);
                        duration.translationY(iVar.f1773f - iVar.f1771d);
                        duration.alpha(0.0f).setListener(new h(kVar, iVar, duration, view2, 0)).start();
                    }
                    if (view3 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                        arrayList2.add(iVar.f1769b);
                        viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j5).alpha(1.0f).setListener(new h(kVar, iVar, viewPropertyAnimatorAnimate2, view3, 1)).start();
                    }
                }
                arrayList.clear();
                kVar.f1791n.remove(arrayList);
                break;
            default:
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    h1 h1Var4 = (h1) it2.next();
                    kVar.getClass();
                    View view4 = h1Var4.itemView;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                    kVar.f1792o.add(h1Var4);
                    viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(kVar.f1817c).setListener(new f(kVar, h1Var4, view4, viewPropertyAnimatorAnimate3)).start();
                }
                arrayList.clear();
                kVar.f1789l.remove(arrayList);
                break;
        }
    }
}
