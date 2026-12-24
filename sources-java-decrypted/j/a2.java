package j;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class a2 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final int[] A = new int[2];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f5276s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f5277t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f5278u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final View f5279v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public z1 f5280w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public z1 f5281x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5282y;
    public int z;

    public a2(View view) {
        this.f5279v = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f5276s = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f5277t = tapTimeout;
        this.f5278u = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        z1 z1Var = this.f5281x;
        View view = this.f5279v;
        if (z1Var != null) {
            view.removeCallbacks(z1Var);
        }
        z1 z1Var2 = this.f5280w;
        if (z1Var2 != null) {
            view.removeCallbacks(z1Var2);
        }
    }

    public abstract i.g0 b();

    public abstract boolean c();

    public boolean d() {
        i.g0 g0VarB = b();
        if (g0VarB == null || !g0VarB.b()) {
            return true;
        }
        g0VarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        x1 x1VarI;
        boolean z8 = this.f5282y;
        View view2 = this.f5279v;
        if (z8) {
            i.g0 g0VarB = b();
            if (g0VarB != null && g0VarB.b() && (x1VarI = g0VarB.i()) != null && x1VarI.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.A;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                x1VarI.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = x1VarI.b(motionEventObtainNoHistory, this.z);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z9 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z9) {
                    z = true;
                } else if (d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.z = motionEvent.getPointerId(0);
                    if (this.f5280w == null) {
                        this.f5280w = new z1(this, 0);
                    }
                    view2.postDelayed(this.f5280w, this.f5277t);
                    if (this.f5281x == null) {
                        this.f5281x = new z1(this, 1);
                    }
                    view2.postDelayed(this.f5281x, this.f5278u);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.z);
                    if (iFindPointerIndex >= 0) {
                        float x8 = motionEvent.getX(iFindPointerIndex);
                        float y8 = motionEvent.getY(iFindPointerIndex);
                        float f9 = this.f5276s;
                        float f10 = -f9;
                        if (x8 < f10 || y8 < f10 || x8 >= (view2.getRight() - view2.getLeft()) + f9 || y8 >= (view2.getBottom() - view2.getTop()) + f9) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            z = c();
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f5282y = z;
        return z || z8;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f5282y = false;
        this.z = -1;
        z1 z1Var = this.f5280w;
        if (z1Var != null) {
            this.f5279v.removeCallbacks(z1Var);
        }
    }
}
