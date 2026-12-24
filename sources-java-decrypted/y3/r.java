package y3;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import r2.n0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public abstract class r implements Cloneable {
    public static final int[] M = {2, 1, 3, 4};
    public static final v1.s N = new v1.s();
    public static final ThreadLocal O = new ThreadLocal();
    public ArrayList C;
    public ArrayList D;
    public i8.l K;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f10798s = getClass().getName();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f10799t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f10800u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TimeInterpolator f10801v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f10802w = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f10803x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public h.h f10804y = new h.h(5);
    public h.h z = new h.h(5);
    public w A = null;
    public final int[] B = M;
    public final ArrayList E = new ArrayList();
    public int F = 0;
    public boolean G = false;
    public boolean H = false;
    public ArrayList I = null;
    public ArrayList J = new ArrayList();
    public v1.s L = N;

    public static void c(h.h hVar, View view, y yVar) {
        ((o.b) hVar.f4733a).put(view, yVar);
        int id = view.getId();
        if (id >= 0) {
            if (((SparseArray) hVar.f4734b).indexOfKey(id) >= 0) {
                ((SparseArray) hVar.f4734b).put(id, null);
            } else {
                ((SparseArray) hVar.f4734b).put(id, view);
            }
        }
        WeakHashMap weakHashMap = y0.f7923a;
        String strK = n0.k(view);
        if (strK != null) {
            if (((o.b) hVar.f4736d).containsKey(strK)) {
                ((o.b) hVar.f4736d).put(strK, null);
            } else {
                ((o.b) hVar.f4736d).put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                o.e eVar = (o.e) hVar.f4735c;
                if (eVar.f6778s) {
                    eVar.d();
                }
                if (o.d.b(eVar.f6779t, eVar.f6781v, itemIdAtPosition) < 0) {
                    r2.h0.r(view, true);
                    ((o.e) hVar.f4735c).f(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) ((o.e) hVar.f4735c).e(itemIdAtPosition, null);
                if (view2 != null) {
                    r2.h0.r(view2, false);
                    ((o.e) hVar.f4735c).f(itemIdAtPosition, null);
                }
            }
        }
    }

    public static o.b p() {
        ThreadLocal threadLocal = O;
        o.b bVar = (o.b) threadLocal.get();
        if (bVar != null) {
            return bVar;
        }
        o.b bVar2 = new o.b();
        threadLocal.set(bVar2);
        return bVar2;
    }

    public static boolean u(y yVar, y yVar2, String str) {
        Object obj = yVar.f10814a.get(str);
        Object obj2 = yVar2.f10814a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(long j5) {
        this.f10800u = j5;
    }

    public void B(i8.l lVar) {
        this.K = lVar;
    }

    public void C(TimeInterpolator timeInterpolator) {
        this.f10801v = timeInterpolator;
    }

    public void D(v1.s sVar) {
        if (sVar == null) {
            sVar = N;
        }
        this.L = sVar;
    }

    public void E() {
    }

    public void F(long j5) {
        this.f10799t = j5;
    }

    public final void G() {
        if (this.F == 0) {
            ArrayList arrayList = this.I;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.I.clone();
                int size = arrayList2.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((q) arrayList2.get(i9)).d(this);
                }
            }
            this.H = false;
        }
        this.F++;
    }

    public String H(String str) {
        StringBuilder sbR = a2.a.r(str);
        sbR.append(getClass().getSimpleName());
        sbR.append("@");
        sbR.append(Integer.toHexString(hashCode()));
        sbR.append(": ");
        String string = sbR.toString();
        if (this.f10800u != -1) {
            string = string + "dur(" + this.f10800u + ") ";
        }
        if (this.f10799t != -1) {
            string = string + "dly(" + this.f10799t + ") ";
        }
        if (this.f10801v != null) {
            string = string + "interp(" + this.f10801v + ") ";
        }
        ArrayList arrayList = this.f10802w;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f10803x;
        if (size <= 0 && arrayList2.size() <= 0) {
            return string;
        }
        String strN = a2.a.n(string, "tgts(");
        if (arrayList.size() > 0) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                if (i9 > 0) {
                    strN = a2.a.n(strN, ", ");
                }
                StringBuilder sbR2 = a2.a.r(strN);
                sbR2.append(arrayList.get(i9));
                strN = sbR2.toString();
            }
        }
        if (arrayList2.size() > 0) {
            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                if (i10 > 0) {
                    strN = a2.a.n(strN, ", ");
                }
                StringBuilder sbR3 = a2.a.r(strN);
                sbR3.append(arrayList2.get(i10));
                strN = sbR3.toString();
            }
        }
        return a2.a.n(strN, ")");
    }

    public void a(q qVar) {
        if (this.I == null) {
            this.I = new ArrayList();
        }
        this.I.add(qVar);
    }

    public void b(View view) {
        this.f10803x.add(view);
    }

    public void d() {
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = this.I;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) this.I.clone();
        int size2 = arrayList3.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((q) arrayList3.get(i9)).a();
        }
    }

    public abstract void e(y yVar);

    public final void f(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            y yVar = new y(view);
            if (z) {
                h(yVar);
            } else {
                e(yVar);
            }
            yVar.f10816c.add(this);
            g(yVar);
            c(z ? this.f10804y : this.z, view, yVar);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                f(viewGroup.getChildAt(i9), z);
            }
        }
    }

    public void g(y yVar) {
    }

    public abstract void h(y yVar);

    public final void i(ViewGroup viewGroup, boolean z) {
        j(z);
        ArrayList arrayList = this.f10802w;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f10803x;
        if (size <= 0 && arrayList2.size() <= 0) {
            f(viewGroup, z);
            return;
        }
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i9)).intValue());
            if (viewFindViewById != null) {
                y yVar = new y(viewFindViewById);
                if (z) {
                    h(yVar);
                } else {
                    e(yVar);
                }
                yVar.f10816c.add(this);
                g(yVar);
                c(z ? this.f10804y : this.z, viewFindViewById, yVar);
            }
        }
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            View view = (View) arrayList2.get(i10);
            y yVar2 = new y(view);
            if (z) {
                h(yVar2);
            } else {
                e(yVar2);
            }
            yVar2.f10816c.add(this);
            g(yVar2);
            c(z ? this.f10804y : this.z, view, yVar2);
        }
    }

    public final void j(boolean z) {
        h.h hVar;
        if (z) {
            ((o.b) this.f10804y.f4733a).clear();
            ((SparseArray) this.f10804y.f4734b).clear();
            hVar = this.f10804y;
        } else {
            ((o.b) this.z.f4733a).clear();
            ((SparseArray) this.z.f4734b).clear();
            hVar = this.z;
        }
        ((o.e) hVar.f4735c).b();
    }

    @Override // 
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public r clone() {
        try {
            r rVar = (r) super.clone();
            rVar.J = new ArrayList();
            rVar.f10804y = new h.h(5);
            rVar.z = new h.h(5);
            rVar.C = null;
            rVar.D = null;
            return rVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator l(ViewGroup viewGroup, y yVar, y yVar2) {
        return null;
    }

    public void m(ViewGroup viewGroup, h.h hVar, h.h hVar2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorL;
        int i9;
        View view;
        y yVar;
        Animator animator;
        o.b bVarP = p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            y yVar2 = (y) arrayList.get(i10);
            y yVar3 = (y) arrayList2.get(i10);
            y yVar4 = null;
            if (yVar2 != null && !yVar2.f10816c.contains(this)) {
                yVar2 = null;
            }
            if (yVar3 != null && !yVar3.f10816c.contains(this)) {
                yVar3 = null;
            }
            if (!(yVar2 == null && yVar3 == null) && ((yVar2 == null || yVar3 == null || s(yVar2, yVar3)) && (animatorL = l(viewGroup, yVar2, yVar3)) != null)) {
                String str = this.f10798s;
                if (yVar3 != null) {
                    String[] strArrQ = q();
                    view = yVar3.f10815b;
                    if (strArrQ == null || strArrQ.length <= 0) {
                        i9 = size;
                        yVar = null;
                    } else {
                        yVar = new y(view);
                        y yVar5 = (y) ((o.b) hVar2.f4733a).getOrDefault(view, null);
                        i9 = size;
                        if (yVar5 != null) {
                            int i11 = 0;
                            while (i11 < strArrQ.length) {
                                HashMap map = yVar.f10814a;
                                String str2 = strArrQ[i11];
                                map.put(str2, yVar5.f10814a.get(str2));
                                i11++;
                                strArrQ = strArrQ;
                            }
                        }
                        int i12 = bVarP.f6805u;
                        int i13 = 0;
                        while (true) {
                            if (i13 < i12) {
                                animator = null;
                                p pVar = (p) bVarP.getOrDefault((Animator) bVarP.h(i13), null);
                                if (pVar.f10795c != null && pVar.f10793a == view && pVar.f10794b.equals(str) && pVar.f10795c.equals(yVar)) {
                                    break;
                                } else {
                                    i13++;
                                }
                            }
                        }
                        animatorL = animator;
                        yVar4 = yVar;
                    }
                    animator = animatorL;
                    animatorL = animator;
                    yVar4 = yVar;
                } else {
                    i9 = size;
                    view = yVar2.f10815b;
                }
                if (animatorL != null) {
                    c0 c0Var = a0.f10744a;
                    j0 j0Var = new j0(viewGroup);
                    p pVar2 = new p();
                    pVar2.f10793a = view;
                    pVar2.f10794b = str;
                    pVar2.f10795c = yVar4;
                    pVar2.f10796d = j0Var;
                    pVar2.f10797e = this;
                    bVarP.put(animatorL, pVar2);
                    this.J.add(animatorL);
                }
            } else {
                i9 = size;
            }
            i10++;
            size = i9;
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                Animator animator2 = (Animator) this.J.get(sparseIntArray.keyAt(i14));
                animator2.setStartDelay(animator2.getStartDelay() + (((long) sparseIntArray.valueAt(i14)) - Long.MAX_VALUE));
            }
        }
    }

    public final void n() {
        int i9 = this.F - 1;
        this.F = i9;
        if (i9 == 0) {
            ArrayList arrayList = this.I;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.I.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((q) arrayList2.get(i10)).b(this);
                }
            }
            for (int i11 = 0; i11 < ((o.e) this.f10804y.f4735c).g(); i11++) {
                View view = (View) ((o.e) this.f10804y.f4735c).h(i11);
                if (view != null) {
                    WeakHashMap weakHashMap = y0.f7923a;
                    r2.h0.r(view, false);
                }
            }
            for (int i12 = 0; i12 < ((o.e) this.z.f4735c).g(); i12++) {
                View view2 = (View) ((o.e) this.z.f4735c).h(i12);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = y0.f7923a;
                    r2.h0.r(view2, false);
                }
            }
            this.H = true;
        }
    }

    public final y o(View view, boolean z) {
        w wVar = this.A;
        if (wVar != null) {
            return wVar.o(view, z);
        }
        ArrayList arrayList = z ? this.C : this.D;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            }
            y yVar = (y) arrayList.get(i9);
            if (yVar == null) {
                return null;
            }
            if (yVar.f10815b == view) {
                break;
            }
            i9++;
        }
        if (i9 >= 0) {
            return (y) (z ? this.D : this.C).get(i9);
        }
        return null;
    }

    public String[] q() {
        return null;
    }

    public final y r(View view, boolean z) {
        w wVar = this.A;
        if (wVar != null) {
            return wVar.r(view, z);
        }
        return (y) ((o.b) (z ? this.f10804y : this.z).f4733a).getOrDefault(view, null);
    }

    public boolean s(y yVar, y yVar2) {
        if (yVar == null || yVar2 == null) {
            return false;
        }
        String[] strArrQ = q();
        if (strArrQ == null) {
            Iterator it = yVar.f10814a.keySet().iterator();
            while (it.hasNext()) {
                if (u(yVar, yVar2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrQ) {
            if (!u(yVar, yVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public final boolean t(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f10802w;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f10803x;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return H("");
    }

    public void v(View view) {
        if (this.H) {
            return;
        }
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).pause();
        }
        ArrayList arrayList2 = this.I;
        if (arrayList2 != null && arrayList2.size() > 0) {
            ArrayList arrayList3 = (ArrayList) this.I.clone();
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                ((q) arrayList3.get(i9)).c();
            }
        }
        this.G = true;
    }

    public void w(q qVar) {
        ArrayList arrayList = this.I;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(qVar);
        if (this.I.size() == 0) {
            this.I = null;
        }
    }

    public void x(View view) {
        this.f10803x.remove(view);
    }

    public void y(ViewGroup viewGroup) {
        if (this.G) {
            if (!this.H) {
                ArrayList arrayList = this.E;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((Animator) arrayList.get(size)).resume();
                }
                ArrayList arrayList2 = this.I;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = (ArrayList) this.I.clone();
                    int size2 = arrayList3.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        ((q) arrayList3.get(i9)).e();
                    }
                }
            }
            this.G = false;
        }
    }

    public void z() {
        G();
        o.b bVarP = p();
        for (Animator animator : this.J) {
            if (bVarP.containsKey(animator)) {
                G();
                if (animator != null) {
                    animator.addListener(new o(this, bVarP));
                    long j5 = this.f10800u;
                    if (j5 >= 0) {
                        animator.setDuration(j5);
                    }
                    long j9 = this.f10799t;
                    if (j9 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j9);
                    }
                    TimeInterpolator timeInterpolator = this.f10801v;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new j.d(1, this));
                    animator.start();
                }
            }
        }
        this.J.clear();
        n();
    }
}
