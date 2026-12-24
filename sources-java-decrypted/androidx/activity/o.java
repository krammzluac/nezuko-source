package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.x;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public class o extends Dialog implements androidx.lifecycle.v, w, t3.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x f556s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final t3.d f557t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final v f558u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, int i9) {
        super(context, i9);
        v4.d.m(context, "context");
        this.f557t = new t3.d(this);
        this.f558u = new v(new b(2, this));
    }

    public static void a(o oVar) {
        v4.d.m(oVar, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        v4.d.m(view, "view");
        c();
        super.addContentView(view, layoutParams);
    }

    public final x b() {
        x xVar = this.f556s;
        if (xVar != null) {
            return xVar;
        }
        x xVar2 = new x(this);
        this.f556s = xVar2;
        return xVar2;
    }

    public final void c() {
        Window window = getWindow();
        v4.d.j(window);
        View decorView = window.getDecorView();
        v4.d.l(decorView, "window!!.decorView");
        q4.a.w0(decorView, this);
        Window window2 = getWindow();
        v4.d.j(window2);
        View decorView2 = window2.getDecorView();
        v4.d.l(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        v4.d.j(window3);
        View decorView3 = window3.getDecorView();
        v4.d.l(decorView3, "window!!.decorView");
        s4.h.d0(decorView3, this);
    }

    @Override // androidx.lifecycle.v
    public final androidx.lifecycle.p getLifecycle() {
        return b();
    }

    @Override // androidx.activity.w
    public final v getOnBackPressedDispatcher() {
        return this.f558u;
    }

    @Override // t3.e
    public final t3.c getSavedStateRegistry() {
        return this.f557t.f8794b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f558u.b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            v4.d.l(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            v vVar = this.f558u;
            vVar.getClass();
            vVar.f606e = onBackInvokedDispatcher;
            vVar.c();
        }
        this.f557t.b(bundle);
        b().e(androidx.lifecycle.n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        v4.d.l(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f557t.c(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        b().e(androidx.lifecycle.n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        b().e(androidx.lifecycle.n.ON_DESTROY);
        this.f556s = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i9) {
        c();
        super.setContentView(i9);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        v4.d.m(view, "view");
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        v4.d.m(view, "view");
        c();
        super.setContentView(view, layoutParams);
    }
}
