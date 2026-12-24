package n5;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6684s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d f6685t;

    public /* synthetic */ b(d dVar, int i9) {
        this.f6684s = i9;
        this.f6685t = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f6684s;
        d dVar = this.f6685t;
        switch (i9) {
            case 0:
                if (dVar.f6692w > 0) {
                    SystemClock.uptimeMillis();
                }
                dVar.setVisibility(0);
                break;
            default:
                ((i) dVar.getCurrentDrawable()).c(false, false, true);
                if (dVar.getProgressDrawable() == null || !dVar.getProgressDrawable().isVisible()) {
                    if (dVar.getIndeterminateDrawable() == null || !dVar.getIndeterminateDrawable().isVisible()) {
                        dVar.setVisibility(4);
                    }
                }
                break;
        }
    }
}
