package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class t extends i8.l implements i2.k, i2.l, h2.q, h2.r, androidx.lifecycle.z0, androidx.activity.w, androidx.activity.result.i, t3.e, p0, r2.n {
    public final Context A;
    public final Handler B;
    public final l0 C;
    public final /* synthetic */ u D;
    public final Activity z;

    public t(d.p pVar) {
        this.D = pVar;
        Handler handler = new Handler();
        this.C = new l0();
        this.z = pVar;
        this.A = pVar;
        this.B = handler;
    }

    public final void V(r2.t tVar) {
        this.D.addMenuProvider(tVar);
    }

    public final void W(q2.a aVar) {
        this.D.addOnConfigurationChangedListener(aVar);
    }

    public final void X(q2.a aVar) {
        this.D.addOnMultiWindowModeChangedListener(aVar);
    }

    public final void Y(q2.a aVar) {
        this.D.addOnPictureInPictureModeChangedListener(aVar);
    }

    public final void Z(q2.a aVar) {
        this.D.addOnTrimMemoryListener(aVar);
    }

    @Override // androidx.fragment.app.p0
    public final void a(k0 k0Var, r rVar) {
        this.D.onAttachFragment(rVar);
    }

    public final void a0(r2.t tVar) {
        this.D.removeMenuProvider(tVar);
    }

    public final void b0(q2.a aVar) {
        this.D.removeOnConfigurationChangedListener(aVar);
    }

    public final void c0(q2.a aVar) {
        this.D.removeOnMultiWindowModeChangedListener(aVar);
    }

    public final void d0(q2.a aVar) {
        this.D.removeOnPictureInPictureModeChangedListener(aVar);
    }

    public final void e0(q2.a aVar) {
        this.D.removeOnTrimMemoryListener(aVar);
    }

    @Override // androidx.lifecycle.v
    public final androidx.lifecycle.p getLifecycle() {
        return this.D.mFragmentLifecycleRegistry;
    }

    @Override // androidx.activity.w
    public final androidx.activity.v getOnBackPressedDispatcher() {
        return this.D.getOnBackPressedDispatcher();
    }

    @Override // t3.e
    public final t3.c getSavedStateRegistry() {
        return this.D.getSavedStateRegistry();
    }

    @Override // androidx.lifecycle.z0
    public final androidx.lifecycle.y0 getViewModelStore() {
        return this.D.getViewModelStore();
    }

    @Override // i8.l
    public final View q(int i9) {
        return this.D.findViewById(i9);
    }

    @Override // i8.l
    public final boolean t() {
        Window window = this.D.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }
}
