package j;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5331s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f5332t;

    public /* synthetic */ e(ActionBarOverlayLayout actionBarOverlayLayout, int i9) {
        this.f5331s = i9;
        this.f5332t = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f5331s;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f5332t;
        switch (i9) {
            case 0:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.O = actionBarOverlayLayout.f637v.animate().translationY(0.0f).setListener(actionBarOverlayLayout.P);
                break;
            default:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.O = actionBarOverlayLayout.f637v.animate().translationY(-actionBarOverlayLayout.f637v.getHeight()).setListener(actionBarOverlayLayout.P);
                break;
        }
    }
}
