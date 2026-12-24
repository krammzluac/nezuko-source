package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.b0;
import androidx.fragment.app.k0;
import androidx.lifecycle.x;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import k3.a0;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z6.j f603b = new z6.j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f607f;

    public v(Runnable runnable) {
        this.f602a = runnable;
        if (Build.VERSION.SDK_INT >= 33) {
            this.f604c = new r(this, 0);
            this.f605d = t.f599a.a(new r(this, 1));
        }
    }

    public final void a(androidx.lifecycle.v vVar, b0 b0Var) {
        v4.d.m(b0Var, "onBackPressedCallback");
        androidx.lifecycle.p lifecycle = vVar.getLifecycle();
        if (((x) lifecycle).f1608c == androidx.lifecycle.o.f1573s) {
            return;
        }
        b0Var.f563b.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, lifecycle, b0Var));
        if (Build.VERSION.SDK_INT >= 33) {
            c();
            b0Var.f564c = this.f604c;
        }
    }

    public final void b() {
        Object objPrevious;
        z6.j jVar = this.f603b;
        ListIterator listIterator = jVar.listIterator(jVar.b());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((q) objPrevious).f562a);
        q qVar = (q) objPrevious;
        if (qVar == null) {
            Runnable runnable = this.f602a;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        b0 b0Var = (b0) qVar;
        int i9 = b0Var.f1309d;
        Object obj = b0Var.f1310e;
        switch (i9) {
            case 0:
                k0 k0Var = (k0) obj;
                k0Var.x(true);
                if (!k0Var.f1378h.f562a) {
                    k0Var.f1377g.b();
                } else {
                    k0Var.N();
                }
                break;
            default:
                a0 a0Var = (a0) obj;
                if (!a0Var.f5922g.isEmpty()) {
                    k3.k kVar = (k3.k) a0Var.f5922g.p();
                    k3.w wVar = kVar != null ? kVar.f5985t : null;
                    v4.d.j(wVar);
                    if (a0Var.i(wVar.z, true, false)) {
                        a0Var.b();
                    }
                    break;
                }
                break;
        }
    }

    public final void c() {
        boolean z;
        OnBackInvokedCallback onBackInvokedCallback;
        z6.j jVar = this.f603b;
        if (!(jVar instanceof Collection) || !jVar.isEmpty()) {
            Iterator it = jVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((q) it.next()).f562a) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f606e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.f605d) == null) {
            return;
        }
        t tVar = t.f599a;
        if (z && !this.f607f) {
            tVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f607f = true;
        } else {
            if (z || !this.f607f) {
                return;
            }
            tVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f607f = false;
        }
    }
}
