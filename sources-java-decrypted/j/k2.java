package j;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class k2 implements i.g0 {
    public static final Method S;
    public static final Method T;
    public static final Method U;
    public boolean A;
    public boolean B;
    public boolean C;
    public h2 F;
    public View G;
    public AdapterView.OnItemClickListener H;
    public AdapterView.OnItemSelectedListener I;
    public final Handler N;
    public Rect P;
    public boolean Q;
    public final e0 R;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Context f5380s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ListAdapter f5381t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public x1 f5382u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5385x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5386y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5383v = -2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5384w = -2;
    public final int z = 1002;
    public int D = 0;
    public final int E = Integer.MAX_VALUE;
    public final d2 J = new d2(this, 2);
    public final j2 K = new j2(this);
    public final i2 L = new i2(this);
    public final d2 M = new d2(this, 1);
    public final Rect O = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                S = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                U = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                T = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public k2(Context context, AttributeSet attributeSet, int i9, int i10) {
        int resourceId;
        this.f5380s = context;
        this.N = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f2367o, i9, i10);
        this.f5385x = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f5386y = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.A = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        e0 e0Var = new e0(context, attributeSet, i9, i10);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, c.a.f2371s, i9, i10);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            i8.l.D(e0Var, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        e0Var.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : j7.h.n(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.R = e0Var;
        e0Var.setInputMethodMode(1);
    }

    public final void a(int i9) {
        this.f5385x = i9;
    }

    @Override // i.g0
    public final boolean b() {
        return this.R.isShowing();
    }

    public final int c() {
        return this.f5385x;
    }

    @Override // i.g0
    public final void dismiss() {
        e0 e0Var = this.R;
        e0Var.dismiss();
        e0Var.setContentView(null);
        this.f5382u = null;
        this.N.removeCallbacks(this.J);
    }

    public final int f() {
        if (this.A) {
            return this.f5386y;
        }
        return 0;
    }

    public final Drawable g() {
        return this.R.getBackground();
    }

    @Override // i.g0
    public final x1 i() {
        return this.f5382u;
    }

    @Override // i.g0
    public final void k() {
        int i9;
        int iA;
        int iMakeMeasureSpec;
        int paddingBottom;
        x1 x1Var;
        x1 x1Var2 = this.f5382u;
        e0 e0Var = this.R;
        Context context = this.f5380s;
        if (x1Var2 == null) {
            x1 x1VarQ = q(context, !this.Q);
            this.f5382u = x1VarQ;
            x1VarQ.setAdapter(this.f5381t);
            this.f5382u.setOnItemClickListener(this.H);
            this.f5382u.setFocusable(true);
            this.f5382u.setFocusableInTouchMode(true);
            this.f5382u.setOnItemSelectedListener(new e2(0, this));
            this.f5382u.setOnScrollListener(this.L);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.I;
            if (onItemSelectedListener != null) {
                this.f5382u.setOnItemSelectedListener(onItemSelectedListener);
            }
            e0Var.setContentView(this.f5382u);
        }
        Drawable background = e0Var.getBackground();
        Rect rect = this.O;
        if (background != null) {
            background.getPadding(rect);
            int i10 = rect.top;
            i9 = rect.bottom + i10;
            if (!this.A) {
                this.f5386y = -i10;
            }
        } else {
            rect.setEmpty();
            i9 = 0;
        }
        boolean z = e0Var.getInputMethodMode() == 2;
        View view = this.G;
        int i11 = this.f5386y;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = T;
            if (method != null) {
                try {
                    iA = ((Integer) method.invoke(e0Var, view, Integer.valueOf(i11), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                    iA = e0Var.getMaxAvailableHeight(view, i11);
                }
            } else {
                iA = e0Var.getMaxAvailableHeight(view, i11);
            }
        } else {
            iA = f2.a(e0Var, view, i11, z);
        }
        int i12 = this.f5383v;
        if (i12 == -1) {
            paddingBottom = iA + i9;
        } else {
            int i13 = this.f5384w;
            if (i13 != -2) {
                iMakeMeasureSpec = i13 != -1 ? View.MeasureSpec.makeMeasureSpec(i13, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.f5382u.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f5382u.getPaddingBottom() + this.f5382u.getPaddingTop() + i9 : 0);
        }
        boolean z8 = this.R.getInputMethodMode() == 2;
        i8.l.E(e0Var, this.z);
        if (e0Var.isShowing()) {
            View view2 = this.G;
            WeakHashMap weakHashMap = r2.y0.f7923a;
            if (r2.k0.b(view2)) {
                int width = this.f5384w;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.G.getWidth();
                }
                if (i12 == -1) {
                    i12 = z8 ? paddingBottom : -1;
                    int i14 = this.f5384w;
                    if (z8) {
                        e0Var.setWidth(i14 == -1 ? -1 : 0);
                        e0Var.setHeight(0);
                    } else {
                        e0Var.setWidth(i14 == -1 ? -1 : 0);
                        e0Var.setHeight(-1);
                    }
                } else if (i12 == -2) {
                    i12 = paddingBottom;
                }
                e0Var.setOutsideTouchable(true);
                View view3 = this.G;
                int i15 = this.f5385x;
                int i16 = this.f5386y;
                if (width < 0) {
                    width = -1;
                }
                e0Var.update(view3, i15, i16, width, i12 < 0 ? -1 : i12);
                return;
            }
            return;
        }
        int width2 = this.f5384w;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.G.getWidth();
        }
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = paddingBottom;
        }
        e0Var.setWidth(width2);
        e0Var.setHeight(i12);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = S;
            if (method2 != null) {
                try {
                    method2.invoke(e0Var, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            g2.b(e0Var, true);
        }
        e0Var.setOutsideTouchable(true);
        e0Var.setTouchInterceptor(this.K);
        if (this.C) {
            i8.l.D(e0Var, this.B);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = U;
            if (method3 != null) {
                try {
                    method3.invoke(e0Var, this.P);
                } catch (Exception e9) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e9);
                }
            }
        } else {
            g2.a(e0Var, this.P);
        }
        v2.n.a(e0Var, this.G, this.f5385x, this.f5386y, this.D);
        this.f5382u.setSelection(-1);
        if ((!this.Q || this.f5382u.isInTouchMode()) && (x1Var = this.f5382u) != null) {
            x1Var.setListSelectionHidden(true);
            x1Var.requestLayout();
        }
        if (this.Q) {
            return;
        }
        this.N.post(this.M);
    }

    public final void m(Drawable drawable) {
        this.R.setBackgroundDrawable(drawable);
    }

    public final void n(int i9) {
        this.f5386y = i9;
        this.A = true;
    }

    public void o(ListAdapter listAdapter) {
        h2 h2Var = this.F;
        if (h2Var == null) {
            this.F = new h2(0, this);
        } else {
            ListAdapter listAdapter2 = this.f5381t;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(h2Var);
            }
        }
        this.f5381t = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.F);
        }
        x1 x1Var = this.f5382u;
        if (x1Var != null) {
            x1Var.setAdapter(this.f5381t);
        }
    }

    public x1 q(Context context, boolean z) {
        return new x1(context, z);
    }

    public final void r(int i9) {
        Drawable background = this.R.getBackground();
        if (background == null) {
            this.f5384w = i9;
            return;
        }
        Rect rect = this.O;
        background.getPadding(rect);
        this.f5384w = rect.left + rect.right + i9;
    }
}
