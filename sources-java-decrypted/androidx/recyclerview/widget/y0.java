package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x0 f1966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1967h;

    public y0(RecyclerView recyclerView) {
        this.f1967h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f1960a = arrayList;
        this.f1961b = null;
        this.f1962c = new ArrayList();
        this.f1963d = Collections.unmodifiableList(arrayList);
        this.f1964e = 2;
        this.f1965f = 2;
    }

    public final void a(h1 h1Var, boolean z) {
        RecyclerView.j(h1Var);
        View view = h1Var.itemView;
        RecyclerView recyclerView = this.f1967h;
        j1 j1Var = recyclerView.D0;
        if (j1Var != null) {
            i1 i1Var = j1Var.f1782e;
            r2.y0.p(view, i1Var instanceof i1 ? (r2.c) i1Var.f1775e.remove(view) : null);
        }
        if (z) {
            g0 g0Var = recyclerView.D;
            if (g0Var != null) {
                g0Var.onViewRecycled(h1Var);
            }
            if (recyclerView.f1659w0 != null) {
                recyclerView.f1660x.m(h1Var);
            }
        }
        h1Var.mOwnerRecyclerView = null;
        x0 x0VarC = c();
        x0VarC.getClass();
        int itemViewType = h1Var.getItemViewType();
        ArrayList arrayList = x0VarC.a(itemViewType).f1938a;
        if (((w0) x0VarC.f1946a.get(itemViewType)).f1939b <= arrayList.size()) {
            return;
        }
        h1Var.resetInternal();
        arrayList.add(h1Var);
    }

    public final int b(int i9) {
        RecyclerView recyclerView = this.f1967h;
        if (i9 >= 0 && i9 < recyclerView.f1659w0.b()) {
            return !recyclerView.f1659w0.f1735g ? i9 : recyclerView.f1656v.f(i9, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i9 + ". State item count is " + recyclerView.f1659w0.b() + recyclerView.y());
    }

    public final x0 c() {
        if (this.f1966g == null) {
            x0 x0Var = new x0();
            x0Var.f1946a = new SparseArray();
            x0Var.f1947b = 0;
            this.f1966g = x0Var;
        }
        return this.f1966g;
    }

    public final void d() {
        ArrayList arrayList = this.f1962c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e(size);
        }
        arrayList.clear();
        if (RecyclerView.P0) {
            r rVar = this.f1967h.f1657v0;
            int[] iArr = rVar.f1884d;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            rVar.f1883c = 0;
        }
    }

    public final void e(int i9) {
        ArrayList arrayList = this.f1962c;
        a((h1) arrayList.get(i9), true);
        arrayList.remove(i9);
    }

    public final void f(View view) {
        h1 h1VarI = RecyclerView.I(view);
        boolean zIsTmpDetached = h1VarI.isTmpDetached();
        RecyclerView recyclerView = this.f1967h;
        if (zIsTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (h1VarI.isScrap()) {
            h1VarI.unScrap();
        } else if (h1VarI.wasReturnedFromScrap()) {
            h1VarI.clearReturnedFromScrapFlag();
        }
        g(h1VarI);
        if (recyclerView.f1636e0 == null || h1VarI.isRecyclable()) {
            return;
        }
        recyclerView.f1636e0.d(h1VarI);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095 A[LOOP:2: B:43:0x008a->B:47:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0098 A[EDGE_INSN: B:73:0x0098->B:48:0x0098 BREAK  A[LOOP:1: B:39:0x0075->B:46:0x0092], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0098 A[EDGE_INSN: B:74:0x0098->B:48:0x0098 BREAK  A[LOOP:1: B:39:0x0075->B:46:0x0092, LOOP_LABEL: LOOP:1: B:39:0x0075->B:46:0x0092], SYNTHETIC] */
    public final void g(h1 h1Var) {
        boolean z;
        int i9;
        int i10;
        r rVar;
        int i11;
        int i12;
        boolean zIsScrap = h1Var.isScrap();
        boolean z8 = false;
        boolean z9 = true;
        RecyclerView recyclerView = this.f1967h;
        if (zIsScrap || h1Var.itemView.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(h1Var.isScrap());
            sb.append(" isAttached:");
            sb.append(h1Var.itemView.getParent() != null);
            sb.append(recyclerView.y());
            throw new IllegalArgumentException(sb.toString());
        }
        if (h1Var.isTmpDetached()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + h1Var + recyclerView.y());
        }
        if (h1Var.shouldIgnore()) {
            throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + recyclerView.y());
        }
        boolean zDoesTransientStatePreventRecycling = h1Var.doesTransientStatePreventRecycling();
        g0 g0Var = recyclerView.D;
        if ((g0Var != null && zDoesTransientStatePreventRecycling && g0Var.onFailedToRecycleView(h1Var)) || h1Var.isRecyclable()) {
            if (this.f1965f <= 0 || h1Var.hasAnyOfTheFlags(526)) {
                z = false;
            } else {
                ArrayList arrayList = this.f1962c;
                int size = arrayList.size();
                if (size >= this.f1965f && size > 0) {
                    e(0);
                    size--;
                }
                if (RecyclerView.P0 && size > 0) {
                    r rVar2 = recyclerView.f1657v0;
                    int i13 = h1Var.mPosition;
                    if (rVar2.f1884d != null) {
                        int i14 = rVar2.f1883c * 2;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= i14) {
                                i9 = size - 1;
                                loop1: while (i9 >= 0) {
                                    i10 = ((h1) arrayList.get(i9)).mPosition;
                                    rVar = recyclerView.f1657v0;
                                    if (rVar.f1884d != null) {
                                        break;
                                    }
                                    i11 = rVar.f1883c * 2;
                                    i12 = 0;
                                    while (true) {
                                        if (i12 < i11) {
                                            break loop1;
                                        } else if (rVar.f1884d[i12] == i10) {
                                            break;
                                        } else {
                                            i12 += 2;
                                        }
                                    }
                                    i9--;
                                }
                                size = i9 + 1;
                            } else if (rVar2.f1884d[i15] != i13) {
                                i15 += 2;
                            }
                        }
                    } else {
                        i9 = size - 1;
                        loop1: while (i9 >= 0) {
                            i10 = ((h1) arrayList.get(i9)).mPosition;
                            rVar = recyclerView.f1657v0;
                            if (rVar.f1884d != null) {
                                break;
                                break;
                            }
                            i11 = rVar.f1883c * 2;
                            i12 = 0;
                            while (true) {
                                if (i12 < i11) {
                                    break loop1;
                                    break loop1;
                                } else if (rVar.f1884d[i12] == i10) {
                                    break;
                                } else {
                                    i12 += 2;
                                }
                            }
                            i9--;
                        }
                        size = i9 + 1;
                    }
                }
                arrayList.add(size, h1Var);
                z = true;
            }
            if (z) {
                z8 = z;
                z9 = false;
            } else {
                a(h1Var, true);
                z8 = z;
            }
        } else {
            z9 = false;
        }
        recyclerView.f1660x.m(h1Var);
        if (z8 || z9 || !zDoesTransientStatePreventRecycling) {
            return;
        }
        h1Var.mOwnerRecyclerView = null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    public final void h(View view) {
        ArrayList arrayList;
        m0 m0Var;
        h1 h1VarI = RecyclerView.I(view);
        boolean zHasAnyOfTheFlags = h1VarI.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f1967h;
        if (!zHasAnyOfTheFlags && h1VarI.isUpdated() && (m0Var = recyclerView.f1636e0) != null) {
            k kVar = (k) m0Var;
            if (h1VarI.getUnmodifiedPayloads().isEmpty() && kVar.f1784g && !h1VarI.isInvalid()) {
                if (this.f1961b == null) {
                    this.f1961b = new ArrayList();
                }
                h1VarI.setScrapContainer(this, true);
                arrayList = this.f1961b;
            } else {
                if (!h1VarI.isInvalid()) {
                }
                h1VarI.setScrapContainer(this, false);
                arrayList = this.f1960a;
            }
        } else {
            if (!h1VarI.isInvalid() && !h1VarI.isRemoved() && !recyclerView.D.hasStableIds()) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.y());
            }
            h1VarI.setScrapContainer(this, false);
            arrayList = this.f1960a;
        }
        arrayList.add(h1VarI);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:120:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:121:0x0206  */
    /* JADX WARN: Code duplicated, block: B:123:0x020c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0214  */
    /* JADX WARN: Code duplicated, block: B:177:0x031f A[EDGE_INSN: B:177:0x031f->B:178:0x0320 BREAK  A[LOOP:6: B:172:0x0306->B:176:0x031c]] */
    /* JADX WARN: Code duplicated, block: B:201:0x037f A[PHI: r4 r10
      0x037f: PHI (r4v5 boolean) = (r4v4 boolean), (r4v8 boolean) binds: [B:129:0x0238, B:181:0x0328] A[DONT_GENERATE, DONT_INLINE]
      0x037f: PHI (r10v3 androidx.recyclerview.widget.h1) = (r10v2 androidx.recyclerview.widget.h1), (r10v6 androidx.recyclerview.widget.h1) binds: [B:129:0x0238, B:181:0x0328] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:264:0x049f  */
    /* JADX WARN: Code duplicated, block: B:266:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:268:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:269:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:272:0x04bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x0082 A[EDGE_INSN: B:35:0x0082->B:36:0x0083 BREAK  A[LOOP:0: B:14:0x0026->B:20:0x0040]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0123  */
    public final h1 i(int i9, long j5) {
        boolean z;
        h1 h1Var;
        r2.c cVar;
        boolean z8;
        ViewGroup.LayoutParams layoutParams;
        s0 s0Var;
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        RecyclerView recyclerViewD;
        h1 h1Var2;
        View view;
        int iB;
        int size;
        int iF;
        RecyclerView recyclerView = this.f1967h;
        if (i9 < 0 || i9 >= recyclerView.f1659w0.b()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i9 + "(" + i9 + "). Item count:" + recyclerView.f1659w0.b() + recyclerView.y());
        }
        e1 e1Var = recyclerView.f1659w0;
        boolean z9 = false;
        if (e1Var.f1735g) {
            ArrayList arrayList = this.f1961b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        if (recyclerView.D.hasStableIds() && (iF = recyclerView.f1656v.f(i9, 0)) > 0 && iF < recyclerView.D.getItemCount()) {
                            long itemId = recyclerView.D.getItemId(iF);
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size) {
                                    h1Var = null;
                                    break;
                                }
                                h1 h1Var3 = (h1) this.f1961b.get(i11);
                                if (!h1Var3.wasReturnedFromScrap() && h1Var3.getItemId() == itemId) {
                                    h1Var3.addFlags(32);
                                    h1Var = h1Var3;
                                    break;
                                }
                                i11++;
                            }
                        } else {
                            h1Var = null;
                            break;
                        }
                    } else {
                        h1Var = (h1) this.f1961b.get(i10);
                        if (!h1Var.wasReturnedFromScrap() && h1Var.getLayoutPosition() == i9) {
                            h1Var.addFlags(32);
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                h1Var = null;
                break;
            }
            z = h1Var != null;
        } else {
            z = false;
            h1Var = null;
        }
        ArrayList arrayList2 = this.f1962c;
        ArrayList arrayList3 = this.f1960a;
        if (h1Var == null) {
            int size2 = arrayList3.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size2) {
                    d dVar = recyclerView.f1658w;
                    ArrayList arrayList4 = dVar.f1719c;
                    int size3 = arrayList4.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size3) {
                            view = null;
                            break;
                        }
                        view = (View) arrayList4.get(i13);
                        dVar.f1717a.getClass();
                        h1 h1VarI = RecyclerView.I(view);
                        if (h1VarI.getLayoutPosition() == i9 && !h1VarI.isInvalid() && !h1VarI.isRemoved()) {
                            break;
                        }
                        i13++;
                    }
                    if (view == null) {
                        int size4 = arrayList2.size();
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size4) {
                                h1Var = null;
                                break;
                            }
                            h1Var = (h1) arrayList2.get(i14);
                            if (!h1Var.isInvalid() && h1Var.getLayoutPosition() == i9 && !h1Var.isAttachedToTransitionOverlay()) {
                                arrayList2.remove(i14);
                                break;
                            }
                            i14++;
                        }
                    } else {
                        h1 h1VarI2 = RecyclerView.I(view);
                        d dVar2 = recyclerView.f1658w;
                        int iIndexOfChild = dVar2.f1717a.f1823a.indexOfChild(view);
                        if (iIndexOfChild < 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                        }
                        c cVar2 = dVar2.f1718b;
                        if (!cVar2.d(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                        }
                        cVar2.a(iIndexOfChild);
                        dVar2.k(view);
                        d dVar3 = recyclerView.f1658w;
                        int iIndexOfChild2 = dVar3.f1717a.f1823a.indexOfChild(view);
                        if (iIndexOfChild2 == -1) {
                            iB = -1;
                        } else {
                            c cVar3 = dVar3.f1718b;
                            if (cVar3.d(iIndexOfChild2)) {
                                iB = -1;
                            } else {
                                iB = iIndexOfChild2 - cVar3.b(iIndexOfChild2);
                            }
                        }
                        if (iB == -1) {
                            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + h1VarI2 + recyclerView.y());
                        }
                        recyclerView.f1658w.c(iB);
                        h(view);
                        h1VarI2.addFlags(8224);
                        h1Var = h1VarI2;
                        break;
                    }
                } else {
                    h1 h1Var4 = (h1) arrayList3.get(i12);
                    if (!h1Var4.wasReturnedFromScrap() && h1Var4.getLayoutPosition() == i9 && !h1Var4.isInvalid() && (e1Var.f1735g || !h1Var4.isRemoved())) {
                        h1Var4.addFlags(32);
                        h1Var = h1Var4;
                        break;
                    }
                    i12++;
                }
            }
            if (h1Var != null) {
                if (!h1Var.isRemoved()) {
                    int i15 = h1Var.mPosition;
                    if (i15 < 0 || i15 >= recyclerView.D.getItemCount()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + h1Var + recyclerView.y());
                    }
                    if ((e1Var.f1735g || recyclerView.D.getItemViewType(h1Var.mPosition) == h1Var.getItemViewType()) && (!recyclerView.D.hasStableIds() || h1Var.getItemId() == recyclerView.D.getItemId(h1Var.mPosition))) {
                        z = true;
                    } else {
                        h1Var.addFlags(4);
                        if (h1Var.isScrap()) {
                            recyclerView.removeDetachedView(h1Var.itemView, false);
                            h1Var.unScrap();
                        } else if (h1Var.wasReturnedFromScrap()) {
                            h1Var.clearReturnedFromScrapFlag();
                        }
                        g(h1Var);
                        h1Var = null;
                    }
                } else if (e1Var.f1735g) {
                    z = true;
                } else {
                    h1Var.addFlags(4);
                    if (h1Var.isScrap()) {
                        recyclerView.removeDetachedView(h1Var.itemView, false);
                        h1Var.unScrap();
                    } else if (h1Var.wasReturnedFromScrap()) {
                        h1Var.clearReturnedFromScrapFlag();
                    }
                    g(h1Var);
                    h1Var = null;
                }
            }
        }
        if (h1Var != null) {
            cVar = null;
        } else {
            int iF2 = recyclerView.f1656v.f(i9, 0);
            if (iF2 < 0 || iF2 >= recyclerView.D.getItemCount()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i9 + "(offset:" + iF2 + ").state:" + e1Var.b() + recyclerView.y());
            }
            int itemViewType = recyclerView.D.getItemViewType(iF2);
            if (recyclerView.D.hasStableIds()) {
                long itemId2 = recyclerView.D.getItemId(iF2);
                int size5 = arrayList3.size() - 1;
                while (true) {
                    if (size5 < 0) {
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 >= 0) {
                                h1 h1Var5 = (h1) arrayList2.get(size6);
                                if (h1Var5.getItemId() != itemId2 || h1Var5.isAttachedToTransitionOverlay()) {
                                    size6--;
                                } else {
                                    if (itemViewType == h1Var5.getItemViewType()) {
                                        arrayList2.remove(size6);
                                        h1Var = h1Var5;
                                        break;
                                    }
                                    e(size6);
                                }
                            }
                            h1Var = null;
                            break;
                        }
                    }
                    h1 h1Var6 = (h1) arrayList3.get(size5);
                    if (h1Var6.getItemId() == itemId2 && !h1Var6.wasReturnedFromScrap()) {
                        if (itemViewType == h1Var6.getItemViewType()) {
                            h1Var6.addFlags(32);
                            if (h1Var6.isRemoved() && !e1Var.f1735g) {
                                h1Var6.setFlags(2, 14);
                            }
                            h1Var = h1Var6;
                            break;
                        }
                        arrayList3.remove(size5);
                        recyclerView.removeDetachedView(h1Var6.itemView, false);
                        h1 h1VarI3 = RecyclerView.I(h1Var6.itemView);
                        h1VarI3.mScrapContainer = null;
                        h1VarI3.mInChangeScrap = false;
                        h1VarI3.clearReturnedFromScrapFlag();
                        g(h1VarI3);
                    }
                    size5--;
                }
                if (h1Var != null) {
                    h1Var.mPosition = iF2;
                    z = true;
                }
            }
            if (h1Var == null) {
                w0 w0Var = (w0) c().f1946a.get(itemViewType);
                if (w0Var == null) {
                    h1Var2 = null;
                    break;
                }
                ArrayList arrayList5 = w0Var.f1938a;
                if (!arrayList5.isEmpty()) {
                    int size7 = arrayList5.size() - 1;
                    while (true) {
                        if (size7 < 0) {
                            h1Var2 = null;
                            break;
                        }
                        if (!((h1) arrayList5.get(size7)).isAttachedToTransitionOverlay()) {
                            h1Var2 = (h1) arrayList5.remove(size7);
                            break;
                        }
                        size7--;
                    }
                } else {
                    h1Var2 = null;
                    break;
                }
                if (h1Var2 != null) {
                    h1Var2.resetInternal();
                    int[] iArr = RecyclerView.M0;
                }
                h1Var = h1Var2;
            }
            if (h1Var == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j5 != Long.MAX_VALUE) {
                    long j9 = this.f1966g.a(itemViewType).f1940c;
                    if (j9 != 0 && j9 + nanoTime >= j5) {
                        return null;
                    }
                }
                cVar = null;
                h1 h1VarCreateViewHolder = recyclerView.D.createViewHolder(recyclerView, itemViewType);
                if (RecyclerView.P0 && (recyclerViewD = RecyclerView.D(h1VarCreateViewHolder.itemView)) != null) {
                    h1VarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewD);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                w0 w0VarA = this.f1966g.a(itemViewType);
                long j10 = w0VarA.f1940c;
                if (j10 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j10 / 4) * 3);
                }
                w0VarA.f1940c = nanoTime2;
                h1Var = h1VarCreateViewHolder;
            } else {
                cVar = null;
            }
        }
        if (z && !e1Var.f1735g && h1Var.hasAnyOfTheFlags(8192)) {
            h1Var.setFlags(0, 8192);
            if (e1Var.f1738j) {
                m0.b(h1Var);
                m0 m0Var = recyclerView.f1636e0;
                h1Var.getUnmodifiedPayloads();
                m0Var.getClass();
                l0 l0Var = new l0();
                l0Var.a(h1Var);
                recyclerView.W(h1Var, l0Var);
            }
        }
        if (!e1Var.f1735g || !h1Var.isBound()) {
            if (!h1Var.isBound() || h1Var.needsUpdate() || h1Var.isInvalid()) {
                int iF3 = recyclerView.f1656v.f(i9, 0);
                h1Var.mOwnerRecyclerView = recyclerView;
                int itemViewType2 = h1Var.getItemViewType();
                long nanoTime3 = recyclerView.getNanoTime();
                if (j5 != Long.MAX_VALUE) {
                    long j11 = this.f1966g.a(itemViewType2).f1941d;
                    if (j11 == 0 || j11 + nanoTime3 < j5) {
                    }
                }
                recyclerView.D.bindViewHolder(h1Var, iF3);
                long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
                w0 w0VarA2 = this.f1966g.a(h1Var.getItemViewType());
                long j12 = w0VarA2.f1941d;
                if (j12 != 0) {
                    nanoTime4 = (nanoTime4 / 4) + ((j12 / 4) * 3);
                }
                w0VarA2.f1941d = nanoTime4;
                AccessibilityManager accessibilityManager = recyclerView.R;
                if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                    View view2 = h1Var.itemView;
                    WeakHashMap weakHashMap = r2.y0.f7923a;
                    if (r2.h0.c(view2) == 0) {
                        r2.h0.s(view2, 1);
                    }
                    j1 j1Var = recyclerView.D0;
                    if (j1Var != null) {
                        i1 i1Var = j1Var.f1782e;
                        if (i1Var instanceof i1) {
                            i1Var.getClass();
                            View.AccessibilityDelegate accessibilityDelegateC = r2.y0.c(view2);
                            if (accessibilityDelegateC != null) {
                                cVar = accessibilityDelegateC instanceof r2.a ? ((r2.a) accessibilityDelegateC).f7813a : new r2.c(accessibilityDelegateC);
                            }
                            if (cVar != null && cVar != i1Var) {
                                i1Var.f1775e.put(view2, cVar);
                            }
                        }
                        r2.y0.p(view2, i1Var);
                    }
                }
                if (e1Var.f1735g) {
                    h1Var.mPreLayoutPosition = i9;
                }
                z8 = true;
            }
            layoutParams = h1Var.itemView.getLayoutParams();
            if (layoutParams == null) {
                if (recyclerView.checkLayoutParams(layoutParams)) {
                    s0Var = (s0) layoutParams;
                } else {
                    layoutParamsGenerateLayoutParams = recyclerView.generateLayoutParams(layoutParams);
                }
                s0Var.f1905a = h1Var;
                if (z && z8) {
                    z9 = true;
                }
                s0Var.f1908d = z9;
                return h1Var;
            }
            layoutParamsGenerateLayoutParams = recyclerView.generateDefaultLayoutParams();
            s0Var = (s0) layoutParamsGenerateLayoutParams;
            h1Var.itemView.setLayoutParams(s0Var);
            s0Var.f1905a = h1Var;
            if (z) {
                z9 = true;
            }
            s0Var.f1908d = z9;
            return h1Var;
        }
        h1Var.mPreLayoutPosition = i9;
        z8 = false;
        layoutParams = h1Var.itemView.getLayoutParams();
        if (layoutParams == null) {
            if (recyclerView.checkLayoutParams(layoutParams)) {
                layoutParamsGenerateLayoutParams = recyclerView.generateLayoutParams(layoutParams);
            } else {
                s0Var = (s0) layoutParams;
            }
            s0Var.f1905a = h1Var;
            if (z) {
                z9 = true;
            }
            s0Var.f1908d = z9;
            return h1Var;
        }
        layoutParamsGenerateLayoutParams = recyclerView.generateDefaultLayoutParams();
        s0Var = (s0) layoutParamsGenerateLayoutParams;
        h1Var.itemView.setLayoutParams(s0Var);
        s0Var.f1905a = h1Var;
        if (z) {
            z9 = true;
        }
        s0Var.f1908d = z9;
        return h1Var;
    }

    public final void j(h1 h1Var) {
        (h1Var.mInChangeScrap ? this.f1961b : this.f1960a).remove(h1Var);
        h1Var.mScrapContainer = null;
        h1Var.mInChangeScrap = false;
        h1Var.clearReturnedFromScrapFlag();
    }

    public final void k() {
        r0 r0Var = this.f1967h.E;
        this.f1965f = this.f1964e + (r0Var != null ? r0Var.f1894j : 0);
        ArrayList arrayList = this.f1962c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f1965f; size--) {
            e(size);
        }
    }
}
