package r2;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 extends j7.g implements i7.c {
    public static final d1 A = new d1(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);

    @Override // i7.c
    public final Object invoke(Object obj) {
        ViewParent viewParent = (ViewParent) obj;
        v4.d.m(viewParent, "p0");
        return viewParent.getParent();
    }
}
