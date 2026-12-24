package j;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.nezukosamp.game.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c4 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static c4 C;
    public static c4 D;
    public boolean A;
    public boolean B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f5307s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CharSequence f5308t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f5309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b4 f5310v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b4 f5311w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5312x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5313y;
    public d4 z;

    /* JADX WARN: Type inference failed for: r0v0, types: [j.b4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [j.b4] */
    public c4(View view, CharSequence charSequence) {
        final int i9 = 0;
        this.f5310v = new Runnable(this) { // from class: j.b4

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ c4 f5292t;

            {
                this.f5292t = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i10 = i9;
                c4 c4Var = this.f5292t;
                switch (i10) {
                    case 0:
                        c4Var.c(false);
                        break;
                    default:
                        c4Var.a();
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f5311w = new Runnable(this) { // from class: j.b4

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ c4 f5292t;

            {
                this.f5292t = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i11 = i10;
                c4 c4Var = this.f5292t;
                switch (i11) {
                    case 0:
                        c4Var.c(false);
                        break;
                    default:
                        c4Var.a();
                        break;
                }
            }
        };
        this.f5307s = view;
        this.f5308t = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = r2.b1.f7827a;
        this.f5309u = Build.VERSION.SDK_INT >= 28 ? r2.a1.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.B = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(c4 c4Var) {
        c4 c4Var2 = C;
        if (c4Var2 != null) {
            c4Var2.f5307s.removeCallbacks(c4Var2.f5310v);
        }
        C = c4Var;
        if (c4Var != null) {
            c4Var.f5307s.postDelayed(c4Var.f5310v, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        c4 c4Var = D;
        View view = this.f5307s;
        if (c4Var == this) {
            D = null;
            d4 d4Var = this.z;
            if (d4Var != null) {
                if (((View) d4Var.f5325b).getParent() != null) {
                    ((WindowManager) ((Context) d4Var.f5324a).getSystemService("window")).removeView((View) d4Var.f5325b);
                }
                this.z = null;
                this.B = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (C == this) {
            b(null);
        }
        view.removeCallbacks(this.f5311w);
    }

    public final void c(boolean z) {
        int height;
        int i9;
        long longPressTimeout;
        long j5;
        long j9;
        WeakHashMap weakHashMap = r2.y0.f7923a;
        View view = this.f5307s;
        if (r2.k0.b(view)) {
            b(null);
            c4 c4Var = D;
            if (c4Var != null) {
                c4Var.a();
            }
            D = this;
            this.A = z;
            Context context = view.getContext();
            d4 d4Var = new d4();
            d4Var.f5327d = new WindowManager.LayoutParams();
            d4Var.f5328e = new Rect();
            d4Var.f5329f = new int[2];
            d4Var.f5330g = new int[2];
            d4Var.f5324a = context;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
            d4Var.f5325b = viewInflate;
            d4Var.f5326c = (TextView) viewInflate.findViewById(R.id.message);
            ((WindowManager.LayoutParams) d4Var.f5327d).setTitle(d4.class.getSimpleName());
            ((WindowManager.LayoutParams) d4Var.f5327d).packageName = ((Context) d4Var.f5324a).getPackageName();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) d4Var.f5327d;
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
            layoutParams.flags = 24;
            this.z = d4Var;
            int width = this.f5312x;
            int i10 = this.f5313y;
            boolean z8 = this.A;
            if (((View) d4Var.f5325b).getParent() != null && ((View) d4Var.f5325b).getParent() != null) {
                ((WindowManager) ((Context) d4Var.f5324a).getSystemService("window")).removeView((View) d4Var.f5325b);
            }
            ((TextView) d4Var.f5326c).setText(this.f5308t);
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) d4Var.f5327d;
            layoutParams2.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = ((Context) d4Var.f5324a).getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = ((Context) d4Var.f5324a).getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i10 + dimensionPixelOffset2;
                i9 = i10 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i9 = 0;
            }
            layoutParams2.gravity = 49;
            int dimensionPixelOffset3 = ((Context) d4Var.f5324a).getResources().getDimensionPixelOffset(z8 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
            if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
            } else {
                rootView.getWindowVisibleDisplayFrame((Rect) d4Var.f5328e);
                Rect rect = (Rect) d4Var.f5328e;
                if (rect.left < 0 && rect.top < 0) {
                    Resources resources = ((Context) d4Var.f5324a).getResources();
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    ((Rect) d4Var.f5328e).set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen((int[]) d4Var.f5330g);
                view.getLocationOnScreen((int[]) d4Var.f5329f);
                int[] iArr = (int[]) d4Var.f5329f;
                int i11 = iArr[0];
                int[] iArr2 = (int[]) d4Var.f5330g;
                int i12 = i11 - iArr2[0];
                iArr[0] = i12;
                iArr[1] = iArr[1] - iArr2[1];
                layoutParams2.x = (i12 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                ((View) d4Var.f5325b).measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = ((View) d4Var.f5325b).getMeasuredHeight();
                int i13 = ((int[]) d4Var.f5329f)[1];
                int i14 = ((i9 + i13) - dimensionPixelOffset3) - measuredHeight;
                int i15 = i13 + height + dimensionPixelOffset3;
                if (!z8 ? measuredHeight + i15 > ((Rect) d4Var.f5328e).height() : i14 >= 0) {
                    layoutParams2.y = i14;
                } else {
                    layoutParams2.y = i15;
                }
            }
            ((WindowManager) ((Context) d4Var.f5324a).getSystemService("window")).addView((View) d4Var.f5325b, (WindowManager.LayoutParams) d4Var.f5327d);
            view.addOnAttachStateChangeListener(this);
            if (this.A) {
                j9 = 2500;
            } else {
                if ((r2.h0.g(view) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j5 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j5 = 15000;
                }
                j9 = j5 - longPressTimeout;
            }
            b4 b4Var = this.f5311w;
            view.removeCallbacks(b4Var);
            view.postDelayed(b4Var, j9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.z != null && this.A) {
            return false;
        }
        View view2 = this.f5307s;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.B = true;
                a();
            }
        } else if (view2.isEnabled() && this.z == null) {
            int x8 = (int) motionEvent.getX();
            int y8 = (int) motionEvent.getY();
            if (this.B) {
                this.f5312x = x8;
                this.f5313y = y8;
                this.B = false;
                b(this);
            } else {
                int iAbs = Math.abs(x8 - this.f5312x);
                int i9 = this.f5309u;
                if (iAbs > i9 || Math.abs(y8 - this.f5313y) > i9) {
                    this.f5312x = x8;
                    this.f5313y = y8;
                    this.B = false;
                    b(this);
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f5312x = view.getWidth() / 2;
        this.f5313y = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }
}
