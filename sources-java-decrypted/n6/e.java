package n6;

import androidx.fragment.app.n0;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f6755d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f6756e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l6.f f6757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6759c;

    public e() {
        if (n0.f1418t == null) {
            Pattern pattern = l6.f.f6360c;
            n0.f1418t = new n0(3);
        }
        n0 n0Var = n0.f1418t;
        if (l6.f.f6361d == null) {
            l6.f.f6361d = new l6.f(n0Var);
        }
        this.f6757a = l6.f.f6361d;
    }

    public final synchronized long a(int i9) {
        try {
            if (i9 != 429 && (i9 < 500 || i9 >= 600)) {
                return f6755d;
            }
            double dPow = Math.pow(2.0d, this.f6759c);
            this.f6757a.getClass();
            return (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), f6756e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    public final synchronized boolean b() {
        boolean z;
        if (this.f6759c != 0) {
            this.f6757a.f6362a.getClass();
            if (System.currentTimeMillis() > this.f6758b) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        return z;
    }

    public final synchronized void c() {
        this.f6759c = 0;
    }

    public final synchronized void d(int i9) {
        try {
            if ((i9 >= 200 && i9 < 300) || i9 == 401 || i9 == 404) {
                c();
                return;
            }
            this.f6759c++;
            long jA = a(i9);
            this.f6757a.f6362a.getClass();
            this.f6758b = System.currentTimeMillis() + jA;
        } catch (Throwable th) {
            throw th;
        }
    }
}
