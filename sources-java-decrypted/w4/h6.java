package w4;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9867s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9868t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e6 f9869u;

    public /* synthetic */ h6(e6 e6Var, AtomicReference atomicReference, int i9) {
        this.f9867s = i9;
        this.f9869u = e6Var;
        this.f9868t = atomicReference;
    }

    private final void a() {
        synchronized (this.f9868t) {
            try {
                try {
                    AtomicReference atomicReference = this.f9868t;
                    f fVarK = this.f9869u.k();
                    String strY = this.f9869u.p().y();
                    fVarK.getClass();
                    atomicReference.set(Boolean.valueOf(fVarK.A(strY, y.L)));
                    this.f9868t.notify();
                } catch (Throwable th) {
                    this.f9868t.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void b() {
        synchronized (this.f9868t) {
            try {
                try {
                    AtomicReference atomicReference = this.f9868t;
                    f fVarK = this.f9869u.k();
                    String strY = this.f9869u.p().y();
                    fVarK.getClass();
                    atomicReference.set(fVarK.w(strY, y.M));
                    this.f9868t.notify();
                } catch (Throwable th) {
                    this.f9868t.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void c() {
        synchronized (this.f9868t) {
            try {
                try {
                    this.f9868t.set(Long.valueOf(this.f9869u.k().v(this.f9869u.p().y(), y.N)));
                    this.f9868t.notify();
                } catch (Throwable th) {
                    this.f9868t.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void d() {
        synchronized (this.f9868t) {
            try {
                try {
                    this.f9868t.set(Double.valueOf(this.f9869u.k().p(this.f9869u.p().y(), y.P)));
                    this.f9868t.notify();
                } catch (Throwable th) {
                    this.f9868t.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9867s) {
            case 0:
                AtomicReference atomicReference = this.f9868t;
                e6 e6Var = this.f9869u;
                Bundle bundleS = e6Var.m().f10292o.s();
                y6 y6VarT = e6Var.t();
                if (bundleS == null) {
                    bundleS = new Bundle();
                }
                y6VarT.o();
                y6VarT.v();
                y6VarT.y(new i.g(y6VarT, atomicReference, y6VarT.K(false), bundleS, 4));
                return;
            case 1:
                a();
                return;
            case 2:
                b();
                return;
            case 3:
                c();
                return;
            case 4:
                d();
                return;
            default:
                synchronized (this.f9868t) {
                    try {
                        try {
                            this.f9868t.set(Integer.valueOf(this.f9869u.k().t(this.f9869u.p().y(), y.O)));
                            this.f9868t.notify();
                        } catch (Throwable th) {
                            this.f9868t.notify();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }
}
