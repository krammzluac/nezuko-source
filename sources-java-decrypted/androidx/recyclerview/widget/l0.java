package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1802a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1803b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1804c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1805d = -1;

    public void a(h1 h1Var) {
        View view = h1Var.itemView;
        this.f1802a = view.getLeft();
        this.f1803b = view.getTop();
        this.f1804c = view.getRight();
        this.f1805d = view.getBottom();
    }
}
