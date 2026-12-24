package d;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3646s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ View f3647t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ View f3648u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ l f3649v;

    public /* synthetic */ f(l lVar, View view, View view2, int i9) {
        this.f3646s = i9;
        this.f3649v = lVar;
        this.f3647t = view;
        this.f3648u = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f3646s;
        View view = this.f3648u;
        View view2 = this.f3647t;
        l lVar = this.f3649v;
        switch (i9) {
            case 0:
                l.b(lVar.f3719w, view2, view);
                break;
            default:
                l.b(lVar.f3703g, view2, view);
                break;
        }
    }
}
