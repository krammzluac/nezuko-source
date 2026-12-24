package y3;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class t implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r f10805s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ViewGroup f10806t;

    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:104:0x0221  */
    /* JADX WARN: Code duplicated, block: B:108:0x023f  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ec A[EDGE_INSN: B:139:0x01ec->B:92:0x01ec BREAK  A[LOOP:1: B:19:0x0088->B:91:0x01e2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:172:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[LOOP:0: B:15:0x0053->B:17:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
    /* JADX WARN: Code duplicated, block: B:64:0x0158  */
    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    /* JADX WARN: Code duplicated, block: B:79:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:97:0x0200  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        r rVar;
        h.h hVar;
        h.h hVar2;
        o.b bVar;
        o.b bVar2;
        int i9;
        int[] iArr;
        r rVar2;
        int i10;
        int i11;
        o.b bVarP;
        int i12;
        Animator animator;
        p pVar;
        View view;
        y yVar;
        y yVar2;
        int i13;
        r rVar3;
        int i14;
        View view2;
        y yVar3;
        o.b bVar3;
        int i15;
        int i16;
        View view3;
        View view4;
        SparseArray sparseArray;
        int size;
        int i17;
        View view5;
        View view6;
        o.e eVar;
        int iG;
        int i18;
        View view7;
        r rVar4;
        Iterator it;
        ViewGroup viewGroup = this.f10806t;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList2 = u.f10809c;
        ViewGroup viewGroup2 = this.f10806t;
        int i19 = 1;
        if (!arrayList2.remove(viewGroup2)) {
            return true;
        }
        o.b bVarB = u.b();
        Long l9 = null;
        ArrayList arrayList3 = (ArrayList) bVarB.getOrDefault(viewGroup2, null);
        if (arrayList3 != null) {
            arrayList = arrayList3.size() > 0 ? new ArrayList(arrayList3) : null;
            rVar = this.f10805s;
            arrayList3.add(rVar);
            rVar.a(new g(this, 1, bVarB));
            rVar.i(viewGroup2, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).y(viewGroup2);
                }
            }
            rVar.C = new ArrayList();
            rVar.D = new ArrayList();
            hVar = rVar.f10804y;
            hVar2 = rVar.z;
            bVar = new o.b((o.b) hVar.f4733a);
            bVar2 = new o.b((o.b) hVar2.f4733a);
            i9 = 0;
            while (true) {
                iArr = rVar.B;
                if (i9 < iArr.length) {
                    break;
                }
                i13 = iArr[i9];
                if (i13 != i19) {
                    rVar3 = rVar;
                    for (i14 = bVar.f6805u - 1; i14 >= 0; i14--) {
                        view2 = (View) bVar.h(i14);
                        if (view2 == null && rVar3.t(view2) && (yVar3 = (y) bVar2.remove(view2)) != null && rVar3.t(yVar3.f10815b)) {
                            rVar3.C.add((y) bVar.i(i14));
                            rVar3.D.add(yVar3);
                        }
                    }
                } else if (i13 != 2) {
                    rVar3 = rVar;
                    bVar3 = (o.b) hVar.f4736d;
                    o.b bVar4 = (o.b) hVar2.f4736d;
                    i15 = bVar3.f6805u;
                    for (i16 = 0; i16 < i15; i16++) {
                        view3 = (View) bVar3.j(i16);
                        if (view3 == null && rVar3.t(view3) && (view4 = (View) bVar4.getOrDefault(bVar3.h(i16), null)) != null && rVar3.t(view4)) {
                            y yVar4 = (y) bVar.getOrDefault(view3, null);
                            y yVar5 = (y) bVar2.getOrDefault(view4, null);
                            if (yVar4 != null && yVar5 != null) {
                                rVar3.C.add(yVar4);
                                rVar3.D.add(yVar5);
                                bVar.remove(view3);
                                bVar2.remove(view4);
                            }
                        }
                    }
                } else if (i13 != 3) {
                    if (i13 == 4) {
                        eVar = (o.e) hVar.f4735c;
                        o.e eVar2 = (o.e) hVar2.f4735c;
                        iG = eVar.g();
                        i18 = 0;
                        while (i18 < iG) {
                            view7 = (View) eVar.h(i18);
                            if (view7 == null && rVar.t(view7)) {
                                if (eVar.f6778s) {
                                    eVar.d();
                                }
                                View view8 = (View) eVar2.e(eVar.f6779t[i18], l9);
                                rVar4 = rVar;
                                if (view8 != null && rVar4.t(view8)) {
                                    y yVar6 = (y) bVar.getOrDefault(view7, l9);
                                    y yVar7 = (y) bVar2.getOrDefault(view8, l9);
                                    if (yVar6 != null && yVar7 != null) {
                                        rVar4.C.add(yVar6);
                                        rVar4.D.add(yVar7);
                                        bVar.remove(view7);
                                        bVar2.remove(view8);
                                    }
                                }
                            } else {
                                rVar4 = rVar;
                            }
                            i18++;
                            rVar = rVar4;
                            l9 = null;
                        }
                    }
                    rVar3 = rVar;
                } else {
                    rVar3 = rVar;
                    sparseArray = (SparseArray) hVar.f4734b;
                    SparseArray sparseArray2 = (SparseArray) hVar2.f4734b;
                    size = sparseArray.size();
                    for (i17 = 0; i17 < size; i17++) {
                        view5 = (View) sparseArray.valueAt(i17);
                        if (view5 == null && rVar3.t(view5) && (view6 = (View) sparseArray2.get(sparseArray.keyAt(i17))) != null && rVar3.t(view6)) {
                            y yVar8 = (y) bVar.getOrDefault(view5, null);
                            y yVar9 = (y) bVar2.getOrDefault(view6, null);
                            if (yVar8 != null && yVar9 != null) {
                                rVar3.C.add(yVar8);
                                rVar3.D.add(yVar9);
                                bVar.remove(view5);
                                bVar2.remove(view6);
                            }
                        }
                    }
                }
                i9++;
                rVar = rVar3;
                l9 = null;
                i19 = 1;
            }
            rVar2 = rVar;
            for (i10 = 0; i10 < bVar.f6805u; i10++) {
                yVar2 = (y) bVar.j(i10);
                if (rVar2.t(yVar2.f10815b)) {
                    rVar2.C.add(yVar2);
                    rVar2.D.add(null);
                }
            }
            for (i11 = 0; i11 < bVar2.f6805u; i11++) {
                yVar = (y) bVar2.j(i11);
                if (rVar2.t(yVar.f10815b)) {
                    rVar2.D.add(yVar);
                    rVar2.C.add(null);
                }
            }
            bVarP = r.p();
            int i20 = bVarP.f6805u;
            c0 c0Var = a0.f10744a;
            WindowId windowId = viewGroup2.getWindowId();
            for (i12 = i20 - 1; i12 >= 0; i12--) {
                animator = (Animator) bVarP.h(i12);
                if (animator == null && (pVar = (p) bVarP.getOrDefault(animator, null)) != null && (view = pVar.f10793a) != null) {
                    k0 k0Var = pVar.f10796d;
                    if ((k0Var instanceof j0) && ((j0) k0Var).f10780a.equals(windowId)) {
                        y yVarR = rVar2.r(view, true);
                        y yVarO = rVar2.o(view, true);
                        if (yVarR == null && yVarO == null) {
                            yVarO = (y) ((o.b) rVar2.z.f4733a).getOrDefault(view, null);
                        }
                        if ((yVarR != null || yVarO != null) && pVar.f10797e.s(pVar.f10795c, yVarO)) {
                            if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                bVarP.remove(animator);
                            }
                        }
                    }
                }
            }
            rVar2.m(viewGroup2, rVar2.f10804y, rVar2.z, rVar2.C, rVar2.D);
            rVar2.z();
            return true;
        }
        arrayList3 = new ArrayList();
        bVarB.put(viewGroup2, arrayList3);
        rVar = this.f10805s;
        arrayList3.add(rVar);
        rVar.a(new g(this, 1, bVarB));
        rVar.i(viewGroup2, false);
        if (arrayList != null) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((r) it.next()).y(viewGroup2);
            }
        }
        rVar.C = new ArrayList();
        rVar.D = new ArrayList();
        hVar = rVar.f10804y;
        hVar2 = rVar.z;
        bVar = new o.b((o.b) hVar.f4733a);
        bVar2 = new o.b((o.b) hVar2.f4733a);
        i9 = 0;
        while (true) {
            iArr = rVar.B;
            if (i9 < iArr.length) {
                break;
                break;
            }
            i13 = iArr[i9];
            if (i13 != i19) {
                rVar3 = rVar;
                while (i14 >= 0) {
                    view2 = (View) bVar.h(i14);
                    if (view2 == null) {
                    }
                }
            } else if (i13 != 2) {
                rVar3 = rVar;
                bVar3 = (o.b) hVar.f4736d;
                o.b bVar5 = (o.b) hVar2.f4736d;
                i15 = bVar3.f6805u;
                while (i16 < i15) {
                    view3 = (View) bVar3.j(i16);
                    if (view3 == null) {
                    }
                }
            } else if (i13 != 3) {
                if (i13 == 4) {
                    eVar = (o.e) hVar.f4735c;
                    o.e eVar3 = (o.e) hVar2.f4735c;
                    iG = eVar.g();
                    i18 = 0;
                    while (i18 < iG) {
                        view7 = (View) eVar.h(i18);
                        if (view7 == null) {
                            rVar4 = rVar;
                        } else {
                            rVar4 = rVar;
                        }
                        i18++;
                        rVar = rVar4;
                        l9 = null;
                    }
                }
                rVar3 = rVar;
            } else {
                rVar3 = rVar;
                sparseArray = (SparseArray) hVar.f4734b;
                SparseArray sparseArray3 = (SparseArray) hVar2.f4734b;
                size = sparseArray.size();
                while (i17 < size) {
                    view5 = (View) sparseArray.valueAt(i17);
                    if (view5 == null) {
                    }
                }
            }
            i9++;
            rVar = rVar3;
            l9 = null;
            i19 = 1;
        }
        rVar2 = rVar;
        while (i10 < bVar.f6805u) {
            yVar2 = (y) bVar.j(i10);
            if (rVar2.t(yVar2.f10815b)) {
                rVar2.C.add(yVar2);
                rVar2.D.add(null);
            }
        }
        while (i11 < bVar2.f6805u) {
            yVar = (y) bVar2.j(i11);
            if (rVar2.t(yVar.f10815b)) {
                rVar2.D.add(yVar);
                rVar2.C.add(null);
            }
        }
        bVarP = r.p();
        int i21 = bVarP.f6805u;
        c0 c0Var2 = a0.f10744a;
        WindowId windowId2 = viewGroup2.getWindowId();
        while (i12 >= 0) {
            animator = (Animator) bVarP.h(i12);
            if (animator == null) {
            }
        }
        rVar2.m(viewGroup2, rVar2.f10804y, rVar2.z, rVar2.C, rVar2.D);
        rVar2.z();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f10806t;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = u.f10809c;
        ViewGroup viewGroup2 = this.f10806t;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) u.b().getOrDefault(viewGroup2, null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((r) it.next()).y(viewGroup2);
            }
        }
        this.f10805s.j(true);
    }
}
