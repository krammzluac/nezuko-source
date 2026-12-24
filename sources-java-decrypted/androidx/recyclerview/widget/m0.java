package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n0 f1815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1820f;

    public static void b(h1 h1Var) {
        int i9 = h1Var.mFlags;
        if (!h1Var.isInvalid() && (i9 & 4) == 0) {
            h1Var.getOldPosition();
            h1Var.getAdapterPosition();
        }
    }

    public abstract boolean a(h1 h1Var, h1 h1Var2, l0 l0Var, l0 l0Var2);

    public final void c(h1 h1Var) {
        n0 n0Var = this.f1815a;
        if (n0Var != null) {
            boolean z = true;
            h1Var.setIsRecyclable(true);
            if (h1Var.mShadowedHolder != null && h1Var.mShadowingHolder == null) {
                h1Var.mShadowedHolder = null;
            }
            h1Var.mShadowingHolder = null;
            if (h1Var.shouldBeKeptAsChild()) {
                return;
            }
            View view = h1Var.itemView;
            RecyclerView recyclerView = n0Var.f1823a;
            recyclerView.d0();
            d dVar = recyclerView.f1658w;
            n0 n0Var2 = dVar.f1717a;
            int iIndexOfChild = n0Var2.f1823a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                dVar.k(view);
            } else {
                c cVar = dVar.f1718b;
                if (cVar.d(iIndexOfChild)) {
                    cVar.f(iIndexOfChild);
                    dVar.k(view);
                    n0Var2.h(iIndexOfChild);
                } else {
                    z = false;
                }
            }
            if (z) {
                h1 h1VarI = RecyclerView.I(view);
                y0 y0Var = recyclerView.f1652t;
                y0Var.j(h1VarI);
                y0Var.g(h1VarI);
            }
            recyclerView.e0(!z);
            if (z || !h1Var.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(h1Var.itemView, false);
        }
    }

    public abstract void d(h1 h1Var);

    public abstract void e();

    public abstract boolean f();
}
