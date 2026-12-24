package s7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 implements Runnable, Comparable, i0 {
    private volatile Object _heap;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f8638s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8639t = -1;

    public m0(long j5) {
        this.f8638s = j5;
    }

    @Override // s7.i0
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                androidx.emoji2.text.r rVar = z.f8679b;
                if (obj == rVar) {
                    return;
                }
                n0 n0Var = obj instanceof n0 ? (n0) obj : null;
                if (n0Var != null) {
                    n0Var.c(this);
                }
                this._heap = rVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final x7.z b() {
        Object obj = this._heap;
        if (obj instanceof x7.z) {
            return (x7.z) obj;
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j5 = this.f8638s - ((m0) obj).f8638s;
        if (j5 > 0) {
            return 1;
        }
        return j5 < 0 ? -1 : 0;
    }

    public final int d(long j5, n0 n0Var, o0 o0Var) {
        synchronized (this) {
            if (this._heap == z.f8679b) {
                return 2;
            }
            synchronized (n0Var) {
                try {
                    m0[] m0VarArr = n0Var.f10685a;
                    m0 m0Var = m0VarArr != null ? m0VarArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o0.f8646y;
                    o0Var.getClass();
                    if (o0.A.get(o0Var) != 0) {
                        return 1;
                    }
                    if (m0Var == null) {
                        n0Var.f8640c = j5;
                    } else {
                        long j9 = m0Var.f8638s;
                        if (j9 - j5 < 0) {
                            j5 = j9;
                        }
                        if (j5 - n0Var.f8640c > 0) {
                            n0Var.f8640c = j5;
                        }
                    }
                    long j10 = this.f8638s;
                    long j11 = n0Var.f8640c;
                    if (j10 - j11 < 0) {
                        this.f8638s = j11;
                    }
                    n0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void e(n0 n0Var) {
        if (this._heap == z.f8679b) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = n0Var;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f8638s + ']';
    }
}
