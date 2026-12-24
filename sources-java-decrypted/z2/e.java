package z2;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.activity.f;
import i8.l;
import java.util.Arrays;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f10969v = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10971b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f10973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f10974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f10975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f10976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f10977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f10978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f10979j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10980k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f10981l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f10982m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f10983n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f10984o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final OverScroller f10985p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l f10986q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f10987r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10988s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ViewGroup f10989t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10972c = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final f f10990u = new f(7, this);

    public e(Context context, ViewGroup viewGroup, l lVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (lVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f10989t = viewGroup;
        this.f10986q = lVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f10984o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f10971b = viewConfiguration.getScaledTouchSlop();
        this.f10982m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f10983n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f10985p = new OverScroller(context, f10969v);
    }

    public final void a() {
        this.f10972c = -1;
        float[] fArr = this.f10973d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f10974e, 0.0f);
            Arrays.fill(this.f10975f, 0.0f);
            Arrays.fill(this.f10976g, 0.0f);
            Arrays.fill(this.f10977h, 0);
            Arrays.fill(this.f10978i, 0);
            Arrays.fill(this.f10979j, 0);
            this.f10980k = 0;
        }
        VelocityTracker velocityTracker = this.f10981l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10981l = null;
        }
    }

    public final void b(View view, int i9) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f10989t;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f10987r = view;
        this.f10972c = i9;
        this.f10986q.v(view, i9);
        n(1);
    }

    public final boolean c(View view, float f9, float f10) {
        if (view == null) {
            return false;
        }
        l lVar = this.f10986q;
        boolean z = lVar.n(view) > 0;
        boolean z8 = lVar.o() > 0;
        if (z && z8) {
            float f11 = (f10 * f10) + (f9 * f9);
            int i9 = this.f10971b;
            return f11 > ((float) (i9 * i9));
        }
        if (z) {
            return Math.abs(f9) > ((float) this.f10971b);
        }
        return z8 && Math.abs(f10) > ((float) this.f10971b);
    }

    public final void d(int i9) {
        float[] fArr = this.f10973d;
        if (fArr != null) {
            int i10 = this.f10980k;
            int i11 = 1 << i9;
            if ((i10 & i11) != 0) {
                fArr[i9] = 0.0f;
                this.f10974e[i9] = 0.0f;
                this.f10975f[i9] = 0.0f;
                this.f10976g[i9] = 0.0f;
                this.f10977h[i9] = 0;
                this.f10978i[i9] = 0;
                this.f10979j[i9] = 0;
                this.f10980k = (~i11) & i10;
            }
        }
    }

    public final int e(int i9, int i10, int i11) {
        if (i9 == 0) {
            return 0;
        }
        int width = this.f10989t.getWidth();
        float f9 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i9) / width) - 0.5f) * 0.47123894f)) * f9) + f9;
        int iAbs = Math.abs(i10);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i9) / i11) + 1.0f) * 256.0f), 600);
    }

    public final boolean f() {
        if (this.f10970a == 2) {
            OverScroller overScroller = this.f10985p;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f10987r.getLeft();
            int top = currY - this.f10987r.getTop();
            if (left != 0) {
                y0.j(this.f10987r, left);
            }
            if (top != 0) {
                y0.k(this.f10987r, top);
            }
            if (left != 0 || top != 0) {
                this.f10986q.x(this.f10987r, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
            } else if (!zComputeScrollOffset) {
            }
            this.f10989t.post(this.f10990u);
        }
        return this.f10970a == 2;
    }

    public final View g(int i9, int i10) {
        ViewGroup viewGroup = this.f10989t;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f10986q.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i9 >= childAt.getLeft() && i9 < childAt.getRight() && i10 >= childAt.getTop() && i10 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean h(int i9, int i10, int i11, int i12) {
        float f9;
        float f10;
        float f11;
        float f12;
        int left = this.f10987r.getLeft();
        int top = this.f10987r.getTop();
        int i13 = i9 - left;
        int i14 = i10 - top;
        OverScroller overScroller = this.f10985p;
        if (i13 == 0 && i14 == 0) {
            overScroller.abortAnimation();
            n(0);
            return false;
        }
        View view = this.f10987r;
        int i15 = (int) this.f10983n;
        int i16 = (int) this.f10982m;
        int iAbs = Math.abs(i11);
        if (iAbs < i15) {
            i11 = 0;
        } else if (iAbs > i16) {
            i11 = i11 > 0 ? i16 : -i16;
        }
        int iAbs2 = Math.abs(i12);
        if (iAbs2 < i15) {
            i12 = 0;
        } else if (iAbs2 > i16) {
            i12 = i12 > 0 ? i16 : -i16;
        }
        int iAbs3 = Math.abs(i13);
        int iAbs4 = Math.abs(i14);
        int iAbs5 = Math.abs(i11);
        int iAbs6 = Math.abs(i12);
        int i17 = iAbs5 + iAbs6;
        int i18 = iAbs3 + iAbs4;
        if (i11 != 0) {
            f9 = iAbs5;
            f10 = i17;
        } else {
            f9 = iAbs3;
            f10 = i18;
        }
        float f13 = f9 / f10;
        if (i12 != 0) {
            f11 = iAbs6;
            f12 = i17;
        } else {
            f11 = iAbs4;
            f12 = i18;
        }
        float f14 = f11 / f12;
        l lVar = this.f10986q;
        overScroller.startScroll(left, top, i13, i14, (int) ((e(i14, i12, lVar.o()) * f14) + (e(i13, i11, lVar.n(view)) * f13)));
        n(2);
        return true;
    }

    public final boolean i(int i9) {
        if ((this.f10980k & (1 << i9)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i9 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void j(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f10981l == null) {
            this.f10981l = VelocityTracker.obtain();
        }
        this.f10981l.addMovement(motionEvent);
        int i9 = 0;
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y8 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewG = g((int) x8, (int) y8);
            l(x8, y8, pointerId);
            q(viewG, pointerId);
            int i10 = this.f10977h[pointerId];
            return;
        }
        if (actionMasked != 1) {
            l lVar = this.f10986q;
            if (actionMasked == 2) {
                if (this.f10970a != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i9 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i9);
                        if (i(pointerId2)) {
                            float x9 = motionEvent.getX(i9);
                            float y9 = motionEvent.getY(i9);
                            float f9 = x9 - this.f10973d[pointerId2];
                            float f10 = y9 - this.f10974e[pointerId2];
                            Math.abs(f9);
                            Math.abs(f10);
                            int i11 = this.f10977h[pointerId2];
                            Math.abs(f10);
                            Math.abs(f9);
                            int i12 = this.f10977h[pointerId2];
                            Math.abs(f9);
                            Math.abs(f10);
                            int i13 = this.f10977h[pointerId2];
                            Math.abs(f10);
                            Math.abs(f9);
                            int i14 = this.f10977h[pointerId2];
                            if (this.f10970a != 1) {
                                View viewG2 = g((int) x9, (int) y9);
                                if (c(viewG2, f9, f10) && q(viewG2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i9++;
                    }
                } else {
                    if (!i(this.f10972c)) {
                        return;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f10972c);
                    float x10 = motionEvent.getX(iFindPointerIndex);
                    float y10 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f10975f;
                    int i15 = this.f10972c;
                    int i16 = (int) (x10 - fArr[i15]);
                    int i17 = (int) (y10 - this.f10976g[i15]);
                    int left = this.f10987r.getLeft() + i16;
                    int top = this.f10987r.getTop() + i17;
                    int left2 = this.f10987r.getLeft();
                    int top2 = this.f10987r.getTop();
                    if (i16 != 0) {
                        left = lVar.c(this.f10987r, left);
                        y0.j(this.f10987r, left - left2);
                    }
                    if (i17 != 0) {
                        top = lVar.d(this.f10987r, top);
                        y0.k(this.f10987r, top - top2);
                    }
                    if (i16 != 0 || i17 != 0) {
                        lVar.x(this.f10987r, left, top);
                    }
                }
                m(motionEvent);
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x11 = motionEvent.getX(actionIndex);
                    float y11 = motionEvent.getY(actionIndex);
                    l(x11, y11, pointerId3);
                    if (this.f10970a == 0) {
                        q(g((int) x11, (int) y11), pointerId3);
                        int i18 = this.f10977h[pointerId3];
                        return;
                    }
                    int i19 = (int) x11;
                    int i20 = (int) y11;
                    View view = this.f10987r;
                    if (view != null && i19 >= view.getLeft() && i19 < view.getRight() && i20 >= view.getTop() && i20 < view.getBottom()) {
                        q(this.f10987r, pointerId3);
                        return;
                    }
                    return;
                }
                if (actionMasked != 6) {
                    return;
                }
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.f10970a == 1 && pointerId4 == this.f10972c) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (i9 < pointerCount2) {
                        int pointerId5 = motionEvent.getPointerId(i9);
                        if (pointerId5 != this.f10972c) {
                            View viewG3 = g((int) motionEvent.getX(i9), (int) motionEvent.getY(i9));
                            View view2 = this.f10987r;
                            if (viewG3 == view2 && q(view2, pointerId5)) {
                                if (this.f10972c == -1) {
                                    break;
                                }
                            }
                        }
                        i9++;
                    }
                    k();
                }
                d(pointerId4);
                return;
            }
            if (this.f10970a == 1) {
                this.f10988s = true;
                lVar.y(this.f10987r, 0.0f, 0.0f);
                this.f10988s = false;
                if (this.f10970a == 1) {
                    n(0);
                }
            }
        } else if (this.f10970a == 1) {
            k();
        }
        a();
    }

    public final void k() {
        VelocityTracker velocityTracker = this.f10981l;
        float f9 = this.f10982m;
        velocityTracker.computeCurrentVelocity(1000, f9);
        float xVelocity = this.f10981l.getXVelocity(this.f10972c);
        float f10 = this.f10983n;
        float fAbs = Math.abs(xVelocity);
        float f11 = 0.0f;
        if (fAbs < f10) {
            xVelocity = 0.0f;
        } else if (fAbs > f9) {
            xVelocity = xVelocity > 0.0f ? f9 : -f9;
        }
        float yVelocity = this.f10981l.getYVelocity(this.f10972c);
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f10) {
            if (fAbs2 > f9) {
                if (yVelocity <= 0.0f) {
                    f9 = -f9;
                }
                f11 = f9;
            } else {
                f11 = yVelocity;
            }
        }
        this.f10988s = true;
        this.f10986q.y(this.f10987r, xVelocity, f11);
        this.f10988s = false;
        if (this.f10970a == 1) {
            n(0);
        }
    }

    public final void l(float f9, float f10, int i9) {
        float[] fArr = this.f10973d;
        if (fArr == null || fArr.length <= i9) {
            int i10 = i9 + 1;
            float[] fArr2 = new float[i10];
            float[] fArr3 = new float[i10];
            float[] fArr4 = new float[i10];
            float[] fArr5 = new float[i10];
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f10974e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f10975f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f10976g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f10977h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f10978i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f10979j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f10973d = fArr2;
            this.f10974e = fArr3;
            this.f10975f = fArr4;
            this.f10976g = fArr5;
            this.f10977h = iArr;
            this.f10978i = iArr2;
            this.f10979j = iArr3;
        }
        float[] fArr9 = this.f10973d;
        this.f10975f[i9] = f9;
        fArr9[i9] = f9;
        float[] fArr10 = this.f10974e;
        this.f10976g[i9] = f10;
        fArr10[i9] = f10;
        int[] iArr7 = this.f10977h;
        int i11 = (int) f9;
        int i12 = (int) f10;
        ViewGroup viewGroup = this.f10989t;
        int left = viewGroup.getLeft();
        int i13 = this.f10984o;
        int i14 = i11 < left + i13 ? 1 : 0;
        if (i12 < viewGroup.getTop() + i13) {
            i14 |= 4;
        }
        if (i11 > viewGroup.getRight() - i13) {
            i14 |= 2;
        }
        if (i12 > viewGroup.getBottom() - i13) {
            i14 |= 8;
        }
        iArr7[i9] = i14;
        this.f10980k |= 1 << i9;
    }

    public final void m(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i9 = 0; i9 < pointerCount; i9++) {
            int pointerId = motionEvent.getPointerId(i9);
            if (i(pointerId)) {
                float x8 = motionEvent.getX(i9);
                float y8 = motionEvent.getY(i9);
                this.f10975f[pointerId] = x8;
                this.f10976g[pointerId] = y8;
            }
        }
    }

    public final void n(int i9) {
        this.f10989t.removeCallbacks(this.f10990u);
        if (this.f10970a != i9) {
            this.f10970a = i9;
            this.f10986q.w(i9);
            if (this.f10970a == 0) {
                this.f10987r = null;
            }
        }
    }

    public final boolean o(int i9, int i10) {
        if (this.f10988s) {
            return h(i9, i10, (int) this.f10981l.getXVelocity(this.f10972c), (int) this.f10981l.getYVelocity(this.f10972c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    public final boolean p(MotionEvent motionEvent) {
        View viewG;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f10981l == null) {
            this.f10981l = VelocityTracker.obtain();
        }
        this.f10981l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y8 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            l(x8, y8, pointerId);
            View viewG2 = g((int) x8, (int) y8);
            if (viewG2 == this.f10987r && this.f10970a == 2) {
                q(viewG2, pointerId);
            }
            int i9 = this.f10977h[pointerId];
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x9 = motionEvent.getX(actionIndex);
                float y9 = motionEvent.getY(actionIndex);
                l(x9, y9, pointerId2);
                int i10 = this.f10970a;
                if (i10 == 0) {
                    int i11 = this.f10977h[pointerId2];
                } else if (i10 == 2 && (viewG = g((int) x9, (int) y9)) == this.f10987r) {
                    q(viewG, pointerId2);
                }
            } else if (actionMasked == 6) {
                d(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f10973d != null && this.f10974e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i12 = 0; i12 < pointerCount; i12++) {
                int pointerId3 = motionEvent.getPointerId(i12);
                if (i(pointerId3)) {
                    float x10 = motionEvent.getX(i12);
                    float y10 = motionEvent.getY(i12);
                    float f9 = x10 - this.f10973d[pointerId3];
                    float f10 = y10 - this.f10974e[pointerId3];
                    View viewG3 = g((int) x10, (int) y10);
                    boolean z = viewG3 != null && c(viewG3, f9, f10);
                    if (!z) {
                        Math.abs(f9);
                        Math.abs(f10);
                        int i13 = this.f10977h[pointerId3];
                        Math.abs(f10);
                        Math.abs(f9);
                        int i14 = this.f10977h[pointerId3];
                        Math.abs(f9);
                        Math.abs(f10);
                        int i15 = this.f10977h[pointerId3];
                        Math.abs(f10);
                        Math.abs(f9);
                        int i16 = this.f10977h[pointerId3];
                        if (this.f10970a != 1) {
                            break;
                        }
                    } else {
                        int left = viewG3.getLeft();
                        l lVar = this.f10986q;
                        int iC = lVar.c(viewG3, ((int) f9) + left);
                        int top = viewG3.getTop();
                        int iD = lVar.d(viewG3, ((int) f10) + top);
                        int iN = lVar.n(viewG3);
                        int iO = lVar.o();
                        if ((iN == 0 || (iN > 0 && iC == left)) && (iO == 0 || (iO > 0 && iD == top))) {
                            break;
                        }
                        Math.abs(f9);
                        Math.abs(f10);
                        int i17 = this.f10977h[pointerId3];
                        Math.abs(f10);
                        Math.abs(f9);
                        int i18 = this.f10977h[pointerId3];
                        Math.abs(f9);
                        Math.abs(f10);
                        int i19 = this.f10977h[pointerId3];
                        Math.abs(f10);
                        Math.abs(f9);
                        int i110 = this.f10977h[pointerId3];
                        if (this.f10970a != 1 || (z && q(viewG3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m(motionEvent);
        }
        return this.f10970a == 1;
    }

    public final boolean q(View view, int i9) {
        if (view == this.f10987r && this.f10972c == i9) {
            return true;
        }
        if (view == null || !this.f10986q.I(view, i9)) {
            return false;
        }
        this.f10972c = i9;
        b(view, i9);
        return true;
    }
}
