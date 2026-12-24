package x4;

import androidx.fragment.app.q;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10581a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b1.d f10582b = new b1.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f10585e;

    public final Exception a() {
        Exception exc;
        synchronized (this.f10581a) {
            exc = this.f10585e;
        }
        return exc;
    }

    public final Object b() {
        Object obj;
        synchronized (this.f10581a) {
            try {
                q4.a.x("Task is not yet complete", this.f10583c);
                Exception exc = this.f10585e;
                if (exc != null) {
                    throw new q(exc);
                }
                obj = this.f10584d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final boolean c() {
        boolean z;
        synchronized (this.f10581a) {
            try {
                z = false;
                if (this.f10583c && this.f10585e == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void d(Exception exc) {
        synchronized (this.f10581a) {
            f();
            this.f10583c = true;
            this.f10585e = exc;
        }
        this.f10582b.d(this);
    }

    public final void e(Object obj) {
        synchronized (this.f10581a) {
            f();
            this.f10583c = true;
            this.f10584d = obj;
        }
        this.f10582b.d(this);
    }

    public final void f() {
        boolean z;
        String strConcat;
        if (this.f10583c) {
            int i9 = a.f10575s;
            synchronized (this.f10581a) {
                z = this.f10583c;
            }
            if (!z) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excA = a();
            if (excA == null) {
                strConcat = c() ? "result ".concat(String.valueOf(b())) : "unknown issue";
            } else {
                strConcat = "failure";
            }
        }
    }

    public final void g() {
        synchronized (this.f10581a) {
            try {
                if (this.f10583c) {
                    this.f10582b.d(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
