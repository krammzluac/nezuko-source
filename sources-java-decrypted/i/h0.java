package i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.nezukosamp.game.R;
import j.q2;
import j.x1;
import java.util.WeakHashMap;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends x implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final q2 A;
    public final e B;
    public final f C;
    public PopupWindow.OnDismissListener D;
    public View E;
    public View F;
    public b0 G;
    public ViewTreeObserver H;
    public boolean I;
    public boolean J;
    public int K;
    public int L = 0;
    public boolean M;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Context f5050t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final o f5051u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l f5052v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f5053w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f5054x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5055y;
    public final int z;

    public h0(int i9, int i10, Context context, View view, o oVar, boolean z) {
        int i11 = 1;
        this.B = new e(i11, this);
        this.C = new f(i11, this);
        this.f5050t = context;
        this.f5051u = oVar;
        this.f5053w = z;
        this.f5052v = new l(oVar, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.f5055y = i9;
        this.z = i10;
        Resources resources = context.getResources();
        this.f5054x = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.E = view;
        this.A = new q2(context, null, i9, i10);
        oVar.b(this, context);
    }

    @Override // i.c0
    public final void a(o oVar, boolean z) {
        if (oVar != this.f5051u) {
            return;
        }
        dismiss();
        b0 b0Var = this.G;
        if (b0Var != null) {
            b0Var.a(oVar, z);
        }
    }

    @Override // i.g0
    public final boolean b() {
        return !this.I && this.A.R.isShowing();
    }

    @Override // i.c0
    public final boolean d() {
        return false;
    }

    @Override // i.g0
    public final void dismiss() {
        if (b()) {
            this.A.dismiss();
        }
    }

    @Override // i.c0
    public final void f(b0 b0Var) {
        this.G = b0Var;
    }

    @Override // i.c0
    public final void h() {
        this.J = false;
        l lVar = this.f5052v;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
    }

    @Override // i.g0
    public final x1 i() {
        return this.A.f5382u;
    }

    @Override // i.c0
    public final boolean j(i0 i0Var) {
        if (i0Var.hasVisibleItems()) {
            a0 a0Var = new a0(this.f5055y, this.z, this.f5050t, this.F, i0Var, this.f5053w);
            b0 b0Var = this.G;
            a0Var.f5030i = b0Var;
            x xVar = a0Var.f5031j;
            if (xVar != null) {
                xVar.f(b0Var);
            }
            boolean zU = x.u(i0Var);
            a0Var.f5029h = zU;
            x xVar2 = a0Var.f5031j;
            if (xVar2 != null) {
                xVar2.o(zU);
            }
            a0Var.f5032k = this.D;
            this.D = null;
            this.f5051u.c(false);
            q2 q2Var = this.A;
            int width = q2Var.f5385x;
            int iF = q2Var.f();
            int i9 = this.L;
            View view = this.E;
            WeakHashMap weakHashMap = y0.f7923a;
            if ((Gravity.getAbsoluteGravity(i9, r2.i0.d(view)) & 7) == 5) {
                width += this.E.getWidth();
            }
            if (!a0Var.b()) {
                if (a0Var.f5027f != null) {
                    a0Var.d(width, iF, true, true);
                }
            }
            b0 b0Var2 = this.G;
            if (b0Var2 != null) {
                b0Var2.d(i0Var);
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // i.g0
    public final void k() {
        View view;
        if (b()) {
            return;
        }
        if (this.I || (view = this.E) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.F = view;
        q2 q2Var = this.A;
        q2Var.R.setOnDismissListener(this);
        q2Var.H = this;
        q2Var.Q = true;
        q2Var.R.setFocusable(true);
        View view2 = this.F;
        boolean z = this.H == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.H = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.B);
        }
        view2.addOnAttachStateChangeListener(this.C);
        q2Var.G = view2;
        q2Var.D = this.L;
        boolean z8 = this.J;
        Context context = this.f5050t;
        l lVar = this.f5052v;
        if (!z8) {
            this.K = x.m(lVar, context, this.f5054x);
            this.J = true;
        }
        q2Var.r(this.K);
        q2Var.R.setInputMethodMode(2);
        Rect rect = this.f5139s;
        q2Var.P = rect != null ? new Rect(rect) : null;
        q2Var.k();
        x1 x1Var = q2Var.f5382u;
        x1Var.setOnKeyListener(this);
        if (this.M) {
            o oVar = this.f5051u;
            if (oVar.f5089m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) x1Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(oVar.f5089m);
                }
                frameLayout.setEnabled(false);
                x1Var.addHeaderView(frameLayout, null, false);
            }
        }
        q2Var.o(lVar);
        q2Var.k();
    }

    @Override // i.x
    public final void l(o oVar) {
    }

    @Override // i.x
    public final void n(View view) {
        this.E = view;
    }

    @Override // i.x
    public final void o(boolean z) {
        this.f5052v.f5072u = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.I = true;
        this.f5051u.c(true);
        ViewTreeObserver viewTreeObserver = this.H;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.H = this.F.getViewTreeObserver();
            }
            this.H.removeGlobalOnLayoutListener(this.B);
            this.H = null;
        }
        this.F.removeOnAttachStateChangeListener(this.C);
        PopupWindow.OnDismissListener onDismissListener = this.D;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i9 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // i.x
    public final void p(int i9) {
        this.L = i9;
    }

    @Override // i.x
    public final void q(int i9) {
        this.A.f5385x = i9;
    }

    @Override // i.x
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.D = onDismissListener;
    }

    @Override // i.x
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // i.x
    public final void t(int i9) {
        this.A.n(i9);
    }
}
