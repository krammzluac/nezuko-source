package i;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.nezukosamp.game.R;
import java.util.WeakHashMap;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f5023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f5027f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b0 f5030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public x f5031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f5032k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5028g = 8388611;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y f5033l = new y(this);

    public a0(int i9, int i10, Context context, View view, o oVar, boolean z) {
        this.f5022a = context;
        this.f5023b = oVar;
        this.f5027f = view;
        this.f5024c = z;
        this.f5025d = i9;
        this.f5026e = i10;
    }

    public final x a() {
        x h0Var;
        if (this.f5031j == null) {
            Context context = this.f5022a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            z.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                h0Var = new i(this.f5022a, this.f5027f, this.f5025d, this.f5026e, this.f5024c);
            } else {
                Context context2 = this.f5022a;
                o oVar = this.f5023b;
                h0Var = new h0(this.f5025d, this.f5026e, context2, this.f5027f, oVar, this.f5024c);
            }
            h0Var.l(this.f5023b);
            h0Var.r(this.f5033l);
            h0Var.n(this.f5027f);
            h0Var.f(this.f5030i);
            h0Var.o(this.f5029h);
            h0Var.p(this.f5028g);
            this.f5031j = h0Var;
        }
        return this.f5031j;
    }

    public final boolean b() {
        x xVar = this.f5031j;
        return xVar != null && xVar.b();
    }

    public void c() {
        this.f5031j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f5032k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i9, int i10, boolean z, boolean z8) {
        x xVarA = a();
        xVarA.s(z8);
        if (z) {
            int i11 = this.f5028g;
            View view = this.f5027f;
            WeakHashMap weakHashMap = y0.f7923a;
            if ((Gravity.getAbsoluteGravity(i11, r2.i0.d(view)) & 7) == 5) {
                i9 -= this.f5027f.getWidth();
            }
            xVarA.q(i9);
            xVarA.t(i10);
            int i12 = (int) ((this.f5022a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            xVarA.f5139s = new Rect(i9 - i12, i10 - i12, i9 + i12, i10 + i12);
        }
        xVarA.k();
    }
}
