package a5;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VelocityTracker f321g;

    @Override // f2.a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f320f < 0) {
            this.f320f = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f317c) {
            int i9 = this.f318d;
            if (i9 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i9)) == -1) {
                return false;
            }
            int y8 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y8 - this.f319e) > this.f320f) {
                this.f319e = y8;
                return true;
            }
        }
        if (motionEvent.getActionMasked() != 0) {
            VelocityTracker velocityTracker = this.f321g;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return false;
        }
        this.f318d = -1;
        motionEvent.getX();
        motionEvent.getY();
        a2.a.x(view);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    @Override // f2.a
    public final boolean q(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f318d);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                this.f319e = (int) motionEvent.getY(iFindPointerIndex);
                a2.a.v(view);
                throw null;
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i9 = motionEvent.getActionIndex() != 0 ? 0 : 1;
                    this.f318d = motionEvent.getPointerId(i9);
                    this.f319e = (int) (motionEvent.getY(i9) + 0.5f);
                }
            }
            velocityTracker = this.f321g;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return this.f317c;
        }
        VelocityTracker velocityTracker2 = this.f321g;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
            this.f321g.computeCurrentVelocity(1000);
            this.f321g.getYVelocity(this.f318d);
            a2.a.v(view);
            throw null;
        }
        this.f317c = false;
        this.f318d = -1;
        VelocityTracker velocityTracker3 = this.f321g;
        if (velocityTracker3 != null) {
            velocityTracker3.recycle();
            this.f321g = null;
        }
        velocityTracker = this.f321g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return this.f317c;
    }
}
