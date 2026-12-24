package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends m0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f1783s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f1785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f1786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f1787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f1788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f1789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f1790m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f1791n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f1792o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f1793p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f1794q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f1795r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((h1) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.m0
    public final boolean a(h1 h1Var, h1 h1Var2, l0 l0Var, l0 l0Var2) {
        int i9;
        int i10;
        int i11 = l0Var.f1802a;
        int i12 = l0Var.f1803b;
        if (h1Var2.shouldIgnore()) {
            int i13 = l0Var.f1802a;
            i10 = l0Var.f1803b;
            i9 = i13;
        } else {
            i9 = l0Var2.f1802a;
            i10 = l0Var2.f1803b;
        }
        if (h1Var == h1Var2) {
            return g(h1Var, i11, i12, i9, i10);
        }
        float translationX = h1Var.itemView.getTranslationX();
        float translationY = h1Var.itemView.getTranslationY();
        float alpha = h1Var.itemView.getAlpha();
        l(h1Var);
        h1Var.itemView.setTranslationX(translationX);
        h1Var.itemView.setTranslationY(translationY);
        h1Var.itemView.setAlpha(alpha);
        l(h1Var2);
        h1Var2.itemView.setTranslationX(-((int) ((i9 - i11) - translationX)));
        h1Var2.itemView.setTranslationY(-((int) ((i10 - i12) - translationY)));
        h1Var2.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.f1788k;
        i iVar = new i();
        iVar.f1768a = h1Var;
        iVar.f1769b = h1Var2;
        iVar.f1770c = i11;
        iVar.f1771d = i12;
        iVar.f1772e = i9;
        iVar.f1773f = i10;
        arrayList.add(iVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.m0
    public final void d(h1 h1Var) {
        View view = h1Var.itemView;
        view.animate().cancel();
        ArrayList arrayList = this.f1787j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) arrayList.get(size)).f1776a == h1Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(h1Var);
                arrayList.remove(size);
            }
        }
        j(h1Var, this.f1788k);
        if (this.f1785h.remove(h1Var)) {
            view.setAlpha(1.0f);
            c(h1Var);
        }
        if (this.f1786i.remove(h1Var)) {
            view.setAlpha(1.0f);
            c(h1Var);
        }
        ArrayList arrayList2 = this.f1791n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(h1Var, arrayList3);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f1790m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((j) arrayList5.get(size4)).f1776a == h1Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(h1Var);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList arrayList6 = this.f1789l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(h1Var)) {
                view.setAlpha(1.0f);
                c(h1Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f1794q.remove(h1Var);
        this.f1792o.remove(h1Var);
        this.f1795r.remove(h1Var);
        this.f1793p.remove(h1Var);
        i();
    }

    @Override // androidx.recyclerview.widget.m0
    public final void e() {
        ArrayList arrayList = this.f1787j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) arrayList.get(size);
            View view = jVar.f1776a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(jVar.f1776a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f1785h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((h1) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f1786i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            h1 h1Var = (h1) arrayList3.get(size3);
            h1Var.itemView.setAlpha(1.0f);
            c(h1Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f1788k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            i iVar = (i) arrayList4.get(size4);
            h1 h1Var2 = iVar.f1768a;
            if (h1Var2 != null) {
                k(iVar, h1Var2);
            }
            h1 h1Var3 = iVar.f1769b;
            if (h1Var3 != null) {
                k(iVar, h1Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.f1790m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList6.get(size6);
                    View view2 = jVar2.f1776a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(jVar2.f1776a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f1789l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    h1 h1Var4 = (h1) arrayList8.get(size8);
                    h1Var4.itemView.setAlpha(1.0f);
                    c(h1Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f1791n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    i iVar2 = (i) arrayList10.get(size10);
                    h1 h1Var5 = iVar2.f1768a;
                    if (h1Var5 != null) {
                        k(iVar2, h1Var5);
                    }
                    h1 h1Var6 = iVar2.f1769b;
                    if (h1Var6 != null) {
                        k(iVar2, h1Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.f1794q);
            h(this.f1793p);
            h(this.f1792o);
            h(this.f1795r);
            ArrayList arrayList11 = this.f1816b;
            if (arrayList11.size() > 0) {
                a2.a.v(arrayList11.get(0));
                throw null;
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.m0
    public final boolean f() {
        return (this.f1786i.isEmpty() && this.f1788k.isEmpty() && this.f1787j.isEmpty() && this.f1785h.isEmpty() && this.f1793p.isEmpty() && this.f1794q.isEmpty() && this.f1792o.isEmpty() && this.f1795r.isEmpty() && this.f1790m.isEmpty() && this.f1789l.isEmpty() && this.f1791n.isEmpty()) ? false : true;
    }

    public final boolean g(h1 h1Var, int i9, int i10, int i11, int i12) {
        View view = h1Var.itemView;
        int translationX = i9 + ((int) view.getTranslationX());
        int translationY = i10 + ((int) h1Var.itemView.getTranslationY());
        l(h1Var);
        int i13 = i11 - translationX;
        int i14 = i12 - translationY;
        if (i13 == 0 && i14 == 0) {
            c(h1Var);
            return false;
        }
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        ArrayList arrayList = this.f1787j;
        j jVar = new j();
        jVar.f1776a = h1Var;
        jVar.f1777b = translationX;
        jVar.f1778c = translationY;
        jVar.f1779d = i11;
        jVar.f1780e = i12;
        arrayList.add(jVar);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f1816b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            a2.a.v(arrayList.get(0));
            throw null;
        }
    }

    public final void j(h1 h1Var, ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            i iVar = (i) arrayList.get(size);
            if (k(iVar, h1Var) && iVar.f1768a == null && iVar.f1769b == null) {
                arrayList.remove(iVar);
            }
        }
    }

    public final boolean k(i iVar, h1 h1Var) {
        if (iVar.f1769b == h1Var) {
            iVar.f1769b = null;
        } else {
            if (iVar.f1768a != h1Var) {
                return false;
            }
            iVar.f1768a = null;
        }
        h1Var.itemView.setAlpha(1.0f);
        h1Var.itemView.setTranslationX(0.0f);
        h1Var.itemView.setTranslationY(0.0f);
        c(h1Var);
        return true;
    }

    public final void l(h1 h1Var) {
        if (f1783s == null) {
            f1783s = new ValueAnimator().getInterpolator();
        }
        h1Var.itemView.animate().setInterpolator(f1783s);
        d(h1Var);
    }
}
