package t7;

import android.os.Handler;
import android.os.Looper;
import c7.j;
import java.util.concurrent.CancellationException;
import r.p;
import s7.h;
import s7.h0;
import s7.i1;
import s7.z;
import x7.i;
import x7.q;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {
    private volatile c _immediate;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Handler f8833u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f8834v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f8835w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f8836x;

    public c(Handler handler) {
        this(handler, null, false);
    }

    @Override // s7.u
    public final void I(j jVar, Runnable runnable) {
        if (this.f8833u.post(runnable)) {
            return;
        }
        K(jVar, runnable);
    }

    @Override // s7.u
    public final boolean J() {
        return (this.f8835w && v4.d.c(Looper.myLooper(), this.f8833u.getLooper())) ? false : true;
    }

    public final void K(j jVar, Runnable runnable) {
        z.s(jVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        h0.f8627b.I(jVar, runnable);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f8833u == this.f8833u;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f8833u);
    }

    @Override // s7.e0
    public final void k(long j5, h hVar) {
        i iVar = new i(hVar, this);
        if (j5 > 4611686018427387903L) {
            j5 = 4611686018427387903L;
        }
        if (this.f8833u.postDelayed(iVar, j5)) {
            hVar.n(new p(this, 23, iVar));
        } else {
            K(hVar.f8625w, iVar);
        }
    }

    @Override // s7.u
    public final String toString() {
        c cVar;
        String str;
        y7.d dVar = h0.f8626a;
        i1 i1Var = q.f10673a;
        if (this == i1Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = ((c) i1Var).f8836x;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f8834v;
        if (string == null) {
            string = this.f8833u.toString();
        }
        return this.f8835w ? a2.a.n(string, ".immediate") : string;
    }

    public c(Handler handler, String str, boolean z) {
        this.f8833u = handler;
        this.f8834v = str;
        this.f8835w = z;
        this._immediate = z ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, str, true);
            this._immediate = cVar;
        }
        this.f8836x = cVar;
    }
}
