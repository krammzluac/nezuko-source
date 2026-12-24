package androidx.activity;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class l implements k, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f553t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ m f555v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f552s = SystemClock.uptimeMillis() + 10000;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f554u = false;

    public l(androidx.fragment.app.u uVar) {
        this.f555v = uVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f553t = runnable;
        View decorView = this.f555v.getWindow().getDecorView();
        if (!this.f554u) {
            decorView.postOnAnimation(new b(1, this));
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.f553t;
        if (runnable != null) {
            runnable.run();
            this.f553t = null;
            p pVar = this.f555v.mFullyDrawnReporter;
            synchronized (pVar.f559a) {
                z = pVar.f560b;
            }
            if (!z) {
                return;
            }
        } else if (SystemClock.uptimeMillis() <= this.f552s) {
            return;
        }
        this.f554u = false;
        this.f555v.getWindow().getDecorView().post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f555v.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
