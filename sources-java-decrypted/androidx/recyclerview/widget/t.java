package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ThreadLocal f1913w = new ThreadLocal();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final c0.v f1914x = new c0.v(4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f1915s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f1916t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f1917u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f1918v;

    public static h1 c(RecyclerView recyclerView, int i9, long j5) {
        int iH = recyclerView.f1658w.h();
        for (int i10 = 0; i10 < iH; i10++) {
            h1 h1VarI = RecyclerView.I(recyclerView.f1658w.g(i10));
            if (h1VarI.mPosition == i9 && !h1VarI.isInvalid()) {
                return null;
            }
        }
        y0 y0Var = recyclerView.f1652t;
        try {
            recyclerView.Q();
            h1 h1VarI2 = y0Var.i(i9, j5);
            if (h1VarI2 != null) {
                if (!h1VarI2.isBound() || h1VarI2.isInvalid()) {
                    y0Var.a(h1VarI2, false);
                } else {
                    y0Var.f(h1VarI2.itemView);
                }
            }
            return h1VarI2;
        } finally {
            recyclerView.R(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i9, int i10) {
        if (recyclerView.isAttachedToWindow() && this.f1916t == 0) {
            this.f1916t = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        r rVar = recyclerView.f1657v0;
        rVar.f1881a = i9;
        rVar.f1882b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0138  */
    public final void b(long j5) {
        s sVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        s sVar2;
        ArrayList arrayList = this.f1915s;
        int size = arrayList.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i10);
            if (recyclerView3.getWindowVisibility() == 0) {
                r rVar = recyclerView3.f1657v0;
                rVar.b(recyclerView3, false);
                i9 += rVar.f1883c;
            }
        }
        ArrayList arrayList2 = this.f1918v;
        arrayList2.ensureCapacity(i9);
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i12);
            if (recyclerView4.getWindowVisibility() == 0) {
                r rVar2 = recyclerView4.f1657v0;
                int iAbs = Math.abs(rVar2.f1882b) + Math.abs(rVar2.f1881a);
                for (int i13 = 0; i13 < rVar2.f1883c * 2; i13 += 2) {
                    if (i11 >= arrayList2.size()) {
                        sVar2 = new s();
                        arrayList2.add(sVar2);
                    } else {
                        sVar2 = (s) arrayList2.get(i11);
                    }
                    int[] iArr = rVar2.f1884d;
                    int i14 = iArr[i13 + 1];
                    sVar2.f1900a = i14 <= iAbs;
                    sVar2.f1901b = iAbs;
                    sVar2.f1902c = i14;
                    sVar2.f1903d = recyclerView4;
                    sVar2.f1904e = iArr[i13];
                    i11++;
                }
            }
        }
        Collections.sort(arrayList2, f1914x);
        for (int i15 = 0; i15 < arrayList2.size() && (recyclerView = (sVar = (s) arrayList2.get(i15)).f1903d) != null; i15++) {
            h1 h1VarC = c(recyclerView, sVar.f1904e, sVar.f1900a ? Long.MAX_VALUE : j5);
            if (h1VarC != null && h1VarC.mNestedRecyclerView != null && h1VarC.isBound() && !h1VarC.isInvalid() && (recyclerView2 = h1VarC.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.S && recyclerView2.f1658w.h() != 0) {
                    m0 m0Var = recyclerView2.f1636e0;
                    if (m0Var != null) {
                        m0Var.e();
                    }
                    r0 r0Var = recyclerView2.E;
                    y0 y0Var = recyclerView2.f1652t;
                    if (r0Var != null) {
                        r0Var.d0(y0Var);
                        recyclerView2.E.e0(y0Var);
                    }
                    y0Var.f1960a.clear();
                    y0Var.d();
                }
                r rVar3 = recyclerView2.f1657v0;
                rVar3.b(recyclerView2, true);
                if (rVar3.f1883c != 0) {
                    try {
                        int i16 = n2.g.f6682a;
                        n2.f.a("RV Nested Prefetch");
                        e1 e1Var = recyclerView2.f1659w0;
                        g0 g0Var = recyclerView2.D;
                        e1Var.f1732d = 1;
                        e1Var.f1733e = g0Var.getItemCount();
                        e1Var.f1735g = false;
                        e1Var.f1736h = false;
                        e1Var.f1737i = false;
                        for (int i17 = 0; i17 < rVar3.f1883c * 2; i17 += 2) {
                            c(recyclerView2, rVar3.f1884d[i17], j5);
                        }
                        n2.f.b();
                    } catch (Throwable th) {
                        int i18 = n2.g.f6682a;
                        n2.f.b();
                        throw th;
                    }
                }
            }
            sVar.f1900a = false;
            sVar.f1901b = 0;
            sVar.f1902c = 0;
            sVar.f1903d = null;
            sVar.f1904e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i9 = n2.g.f6682a;
            n2.f.a("RV Prefetch");
            ArrayList arrayList = this.f1915s;
            if (arrayList.isEmpty()) {
                this.f1916t = 0L;
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i10);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f1916t = 0L;
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f1917u);
                this.f1916t = 0L;
            }
        } finally {
            this.f1916t = 0L;
            int i11 = n2.g.f6682a;
            n2.f.b();
        }
    }
}
