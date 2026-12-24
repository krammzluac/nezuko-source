package androidx.activity;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.platform.AndroidComposeView;
import com.google.android.gms.internal.measurement.oa;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.ra;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import d.k0;
import j.x1;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;
import w4.e6;
import w4.g8;
import w4.j7;
import w4.m7;
import w4.n5;
import w4.n7;
import w4.o5;
import w4.p4;
import w4.y;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f544t;

    public /* synthetic */ f(int i9, Object obj) {
        this.f543s = i9;
        this.f544t = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = 3;
        switch (this.f543s) {
            case 0:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e9) {
                    if (!TextUtils.equals(e9.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e9;
                    }
                    return;
                }
            case 1:
                k0 k0Var = (k0) this.f544t;
                Window.Callback callback = k0Var.f3690b;
                Menu menuP = k0Var.p();
                i.o oVar = menuP instanceof i.o ? (i.o) menuP : null;
                if (oVar != null) {
                    oVar.w();
                }
                try {
                    menuP.clear();
                    if (!callback.onCreatePanelMenu(0, menuP) || !callback.onPreparePanel(0, null, menuP)) {
                        menuP.clear();
                    }
                    if (oVar != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (oVar != null) {
                        oVar.v();
                    }
                }
                break;
            case 2:
                e.h hVar = (e.h) this.f544t;
                hVar.a(true);
                hVar.invalidateSelf();
                return;
            case 3:
                x1 x1Var = (x1) this.f544t;
                x1Var.E = null;
                x1Var.drawableStateChanged();
                return;
            case 4:
                ((Toolbar) this.f544t).w();
                return;
            case 5:
                AndroidComposeView androidComposeView = (AndroidComposeView) this.f544t;
                androidComposeView.removeCallbacks(this);
                MotionEvent motionEvent = androidComposeView.f886w0;
                if (motionEvent != null) {
                    boolean z = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    androidComposeView.F(motionEvent, (actionMasked == 7 || actionMasked == 9) ? 7 : 2, androidComposeView.f888x0, false);
                    return;
                }
                return;
            case 6:
                v2.h hVar2 = (v2.h) this.f544t;
                if (hVar2.G) {
                    if (hVar2.E) {
                        hVar2.E = false;
                        v2.a aVar = hVar2.f9141s;
                        aVar.getClass();
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f9135e = jCurrentAnimationTimeMillis;
                        aVar.f9137g = -1L;
                        aVar.f9136f = jCurrentAnimationTimeMillis;
                        aVar.f9138h = 0.5f;
                    }
                    v2.a aVar2 = hVar2.f9141s;
                    if ((aVar2.f9137g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar2.f9137g + ((long) aVar2.f9139i)) || !hVar2.f()) {
                        hVar2.G = false;
                        return;
                    }
                    if (hVar2.F) {
                        hVar2.F = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        hVar2.f9143u.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar2.f9136f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar2.a(jCurrentAnimationTimeMillis2);
                    long j5 = jCurrentAnimationTimeMillis2 - aVar2.f9136f;
                    aVar2.f9136f = jCurrentAnimationTimeMillis2;
                    v2.i.b(hVar2.I, (int) (j5 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar2.f9134d));
                    View view = hVar2.f9143u;
                    WeakHashMap weakHashMap = y0.f7923a;
                    h0.m(view, this);
                    return;
                }
                return;
            case 7:
                ((z2.e) this.f544t).n(0);
                return;
            case NezukoMenu.$stable /* 8 */:
                a2.a.v(this.f544t);
                SystemClock.uptimeMillis();
                throw null;
            case 9:
                androidx.fragment.app.e eVar = (androidx.fragment.app.e) this.f544t;
                eVar.f1331b.endViewTransition(eVar.f1332c);
                eVar.f1333d.b();
                return;
            case 10:
                androidx.fragment.app.m mVar = (androidx.fragment.app.m) this.f544t;
                mVar.f1399p0.onDismiss(mVar.f1407x0);
                return;
            case 11:
                ((androidx.fragment.app.k0) this.f544t).x(true);
                return;
            case 12:
            case 15:
            default:
                View view2 = (View) this.f544t;
                ((InputMethodManager) view2.getContext().getSystemService("input_method")).showSoftInput(view2, 1);
                return;
            case 13:
                m7 m7Var = (m7) this.f544t;
                r4 r4Var = m7Var.f10012u;
                long j9 = m7Var.f10010s;
                ((j7) r4Var.f3124u).o();
                ((j7) r4Var.f3124u).e().f10089m.d("Application going to the background");
                ((j7) r4Var.f3124u).m().f10297t.a(true);
                j7 j7Var = (j7) r4Var.f3124u;
                j7Var.o();
                j7Var.f9928d = true;
                if (!((j7) r4Var.f3124u).k().D()) {
                    n7 n7Var = ((j7) r4Var.f3124u).f9930f;
                    long j10 = m7Var.f10011t;
                    n7Var.f10030c.a();
                    ((j7) r4Var.f3124u).f9930f.a(false, false, j10);
                }
                ((ra) oa.f3082t.get()).getClass();
                if (((j7) r4Var.f3124u).k().A(null, y.D0)) {
                    ((j7) r4Var.f3124u).e().f10088l.c(Long.valueOf(j9), "Application backgrounded at: timestamp_millis");
                    return;
                } else {
                    ((j7) r4Var.f3124u).r().y(j9, new Bundle(), "auto", "_ab");
                    return;
                }
            case 14:
                o5 o5Var = (o5) this.f544t;
                g8 g8Var = o5Var.f10052l;
                o5.h(g8Var);
                g8Var.o();
                if (g8Var.v0() == 1) {
                    e6 e6Var = o5Var.f10056p;
                    o5.d(e6Var);
                    new Thread(new n5(e6Var, i9)).start();
                    return;
                } else {
                    p4 p4Var = o5Var.f10049i;
                    o5.i(p4Var);
                    p4Var.f10085i.d("registerTrigger called but app not eligible");
                    return;
                }
            case 16:
                c5.d dVar = (c5.d) this.f544t;
                dVar.f2723c = false;
                z2.e eVar2 = ((BottomSheetBehavior) dVar.f2725e).M;
                if (eVar2 != null && eVar2.f()) {
                    dVar.a(dVar.f2722b);
                    return;
                }
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) dVar.f2725e;
                if (bottomSheetBehavior.L == 2) {
                    bottomSheetBehavior.A(dVar.f2722b);
                    return;
                }
                return;
        }
    }
}
