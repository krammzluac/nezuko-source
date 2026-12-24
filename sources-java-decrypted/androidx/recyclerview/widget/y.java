package androidx.recyclerview.widget;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f1958k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1959l;

    public final void a(View view) {
        int layoutPosition;
        int size = this.f1958k.size();
        View view2 = null;
        int i9 = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            View view3 = ((h1) this.f1958k.get(i10)).itemView;
            s0 s0Var = (s0) view3.getLayoutParams();
            if (view3 != view && !s0Var.f1905a.isRemoved() && (layoutPosition = (s0Var.f1905a.getLayoutPosition() - this.f1951d) * this.f1952e) >= 0 && layoutPosition < i9) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i9 = layoutPosition;
                }
            }
        }
        this.f1951d = view2 == null ? -1 : ((s0) view2.getLayoutParams()).f1905a.getLayoutPosition();
    }

    public final View b(y0 y0Var) {
        List list = this.f1958k;
        if (list == null) {
            View view = y0Var.i(this.f1951d, Long.MAX_VALUE).itemView;
            this.f1951d += this.f1952e;
            return view;
        }
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view2 = ((h1) this.f1958k.get(i9)).itemView;
            s0 s0Var = (s0) view2.getLayoutParams();
            if (!s0Var.f1905a.isRemoved() && this.f1951d == s0Var.f1905a.getLayoutPosition()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
