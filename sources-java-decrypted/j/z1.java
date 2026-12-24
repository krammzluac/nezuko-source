package j;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class z1 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5590s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a2 f5591t;

    public /* synthetic */ z1(a2 a2Var, int i9) {
        this.f5590s = i9;
        this.f5591t = a2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f5590s;
        a2 a2Var = this.f5591t;
        switch (i9) {
            case 0:
                ViewParent parent = a2Var.f5279v.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                a2Var.a();
                View view = a2Var.f5279v;
                if (view.isEnabled() && !view.isLongClickable() && a2Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    a2Var.f5282y = true;
                    break;
                }
                break;
        }
    }
}
