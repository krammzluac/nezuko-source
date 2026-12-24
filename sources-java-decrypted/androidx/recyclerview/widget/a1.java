package androidx.recyclerview.widget;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1695a;

    public a1(RecyclerView recyclerView) {
        this.f1695a = recyclerView;
    }

    public final void a() {
        boolean z = RecyclerView.O0;
        RecyclerView recyclerView = this.f1695a;
        if (z && recyclerView.J && recyclerView.I) {
            WeakHashMap weakHashMap = r2.y0.f7923a;
            r2.h0.m(recyclerView, recyclerView.z);
        } else {
            recyclerView.Q = true;
            recyclerView.requestLayout();
        }
    }
}
