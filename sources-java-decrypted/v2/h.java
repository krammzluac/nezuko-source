package v2;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements View.OnTouchListener {
    public static final int J = ViewConfiguration.getTapTimeout();
    public final float[] A;
    public final float[] B;
    public final float[] C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public final ListView I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a f9141s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AccelerateInterpolator f9142t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final View f9143u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.activity.f f9144v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float[] f9145w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float[] f9146x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f9147y;
    public final int z;

    public h(ListView listView) {
        a aVar = new a();
        aVar.f9135e = Long.MIN_VALUE;
        aVar.f9137g = -1L;
        aVar.f9136f = 0L;
        this.f9141s = aVar;
        this.f9142t = new AccelerateInterpolator();
        this.f9145w = new float[]{0.0f, 0.0f};
        this.f9146x = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.A = new float[]{0.0f, 0.0f};
        this.B = new float[]{0.0f, 0.0f};
        this.C = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.f9143u = listView;
        float f9 = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.C;
        float f10 = ((int) ((1575.0f * f9) + 0.5f)) / 1000.0f;
        fArr[0] = f10;
        fArr[1] = f10;
        float[] fArr2 = this.B;
        float f11 = ((int) ((f9 * 315.0f) + 0.5f)) / 1000.0f;
        fArr2[0] = f11;
        fArr2[1] = f11;
        this.f9147y = 1;
        float[] fArr3 = this.f9146x;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.f9145w;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.A;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        this.z = J;
        aVar.f9131a = 500;
        aVar.f9132b = 500;
        this.I = listView;
    }

    public static float b(float f9, float f10, float f11) {
        if (f9 > f11) {
            return f11;
        }
        return f9 < f10 ? f10 : f9;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final float a(float f9, float f10, float f11, int i9) {
        float fB;
        float interpolation;
        float fB2 = b(this.f9145w[i9] * f10, 0.0f, this.f9146x[i9]);
        float fC = c(f10 - f9, fB2) - c(f9, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f9142t;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f12 = this.A[i9];
            float f13 = this.B[i9];
            float f14 = this.C[i9];
            float f15 = f12 * f11;
            return fB > 0.0f ? b(fB * f15, f13, f14) : -b((-fB) * f15, f13, f14);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f16 = this.A[i9];
        float f17 = this.B[i9];
        float f18 = this.C[i9];
        float f19 = f16 * f11;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f9, float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        int i9 = this.f9147y;
        if (i9 != 0 && i9 != 1) {
            if (i9 == 2 && f9 < 0.0f) {
                return f9 / (-f10);
            }
            return 0.0f;
        }
        if (f9 >= f10) {
            return 0.0f;
        }
        if (f9 >= 0.0f) {
            return 1.0f - (f9 / f10);
        }
        return (this.G && i9 == 1) ? 1.0f : 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    public final boolean d(View view, MotionEvent motionEvent) {
        int i9;
        if (!this.H) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                e();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    e();
                }
            }
            return false;
        }
        this.F = true;
        this.D = false;
        float x8 = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.f9143u;
        float fA = a(x8, width, view2.getWidth(), 0);
        float fA2 = a(motionEvent.getY(), view.getHeight(), view2.getHeight(), 1);
        a aVar = this.f9141s;
        aVar.f9133c = fA;
        aVar.f9134d = fA2;
        if (!this.G && f()) {
            if (this.f9144v == null) {
                this.f9144v = new androidx.activity.f(6, this);
            }
            this.G = true;
            this.E = true;
            if (this.D || (i9 = this.z) <= 0) {
                this.f9144v.run();
            } else {
                androidx.activity.f fVar = this.f9144v;
                long j5 = i9;
                WeakHashMap weakHashMap = y0.f7923a;
                h0.n(view2, fVar, j5);
            }
            this.D = true;
        }
        return false;
    }

    public final void e() {
        int i9 = 0;
        if (this.E) {
            this.G = false;
            return;
        }
        a aVar = this.f9141s;
        aVar.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i10 = (int) (jCurrentAnimationTimeMillis - aVar.f9135e);
        int i11 = aVar.f9132b;
        if (i10 > i11) {
            i9 = i11;
        } else if (i10 >= 0) {
            i9 = i10;
        }
        aVar.f9139i = i9;
        aVar.f9138h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f9137g = jCurrentAnimationTimeMillis;
    }

    public final boolean f() {
        ListView listView;
        int count;
        a aVar = this.f9141s;
        float f9 = aVar.f9134d;
        int iAbs = (int) (f9 / Math.abs(f9));
        Math.abs(aVar.f9133c);
        if (iAbs == 0 || (count = (listView = this.I).getCount()) == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i9 = firstVisiblePosition + childCount;
        if (iAbs > 0) {
            if (i9 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (iAbs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final /* bridge */ /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
        d(view, motionEvent);
        return false;
    }
}
