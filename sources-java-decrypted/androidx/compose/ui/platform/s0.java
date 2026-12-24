package androidx.compose.ui.platform;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends s7.u {
    public static final y6.i E = v4.d.S(m0.z);
    public static final q0 F = new q0(0);
    public boolean A;
    public boolean B;
    public final u0 D;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Choreographer f1082u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Handler f1083v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Object f1084w = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final z6.j f1085x = new z6.j();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List f1086y = new ArrayList();
    public List z = new ArrayList();
    public final r0 C = new r0(this);

    public s0(Choreographer choreographer, Handler handler) {
        this.f1082u = choreographer;
        this.f1083v = handler;
        this.D = new u0(choreographer);
    }

    public static final void K(s0 s0Var) {
        boolean z;
        do {
            Runnable runnableL = s0Var.L();
            while (runnableL != null) {
                runnableL.run();
                runnableL = s0Var.L();
            }
            synchronized (s0Var.f1084w) {
                if (s0Var.f1085x.isEmpty()) {
                    z = false;
                    s0Var.A = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // s7.u
    public final void I(c7.j jVar, Runnable runnable) {
        v4.d.m(jVar, "context");
        v4.d.m(runnable, "block");
        synchronized (this.f1084w) {
            this.f1085x.g(runnable);
            if (!this.A) {
                this.A = true;
                this.f1083v.post(this.C);
                if (!this.B) {
                    this.B = true;
                    this.f1082u.postFrameCallback(this.C);
                }
            }
        }
    }

    public final Runnable L() {
        Runnable runnable;
        synchronized (this.f1084w) {
            z6.j jVar = this.f1085x;
            runnable = (Runnable) (jVar.isEmpty() ? null : jVar.r());
        }
        return runnable;
    }
}
