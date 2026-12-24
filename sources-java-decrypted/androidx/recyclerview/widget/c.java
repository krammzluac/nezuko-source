package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1706c;

    public c() {
        this.f1704a = 0;
        this.f1705b = 0L;
    }

    public final void a(int i9) {
        if (i9 < 64) {
            this.f1705b &= ~(1 << i9);
            return;
        }
        Object obj = this.f1706c;
        if (((c) obj) != null) {
            ((c) obj).a(i9 - 64);
        }
    }

    public final int b(int i9) {
        long j5;
        Object obj = this.f1706c;
        if (((c) obj) == null) {
            j5 = this.f1705b;
            if (i9 >= 64) {
                return Long.bitCount(j5);
            }
        } else {
            if (i9 >= 64) {
                return Long.bitCount(this.f1705b) + ((c) obj).b(i9 - 64);
            }
            j5 = this.f1705b;
        }
        return Long.bitCount(j5 & ((1 << i9) - 1));
    }

    public final void c() {
        if (((c) this.f1706c) == null) {
            this.f1706c = new c();
        }
    }

    public final boolean d(int i9) {
        if (i9 < 64) {
            return (this.f1705b & (1 << i9)) != 0;
        }
        c();
        return ((c) this.f1706c).d(i9 - 64);
    }

    public final void e(int i9, boolean z) {
        if (i9 >= 64) {
            c();
            ((c) this.f1706c).e(i9 - 64, z);
            return;
        }
        long j5 = this.f1705b;
        boolean z8 = (Long.MIN_VALUE & j5) != 0;
        long j9 = (1 << i9) - 1;
        this.f1705b = ((j5 & (~j9)) << 1) | (j5 & j9);
        if (z) {
            h(i9);
        } else {
            a(i9);
        }
        if (z8 || ((c) this.f1706c) != null) {
            c();
            ((c) this.f1706c).e(0, z8);
        }
    }

    public final boolean f(int i9) {
        if (i9 >= 64) {
            c();
            return ((c) this.f1706c).f(i9 - 64);
        }
        long j5 = 1 << i9;
        long j9 = this.f1705b;
        boolean z = (j9 & j5) != 0;
        long j10 = j9 & (~j5);
        this.f1705b = j10;
        long j11 = j5 - 1;
        this.f1705b = (j10 & j11) | Long.rotateRight((~j11) & j10, 1);
        Object obj = this.f1706c;
        if (((c) obj) != null) {
            if (((c) obj).d(0)) {
                h(63);
            }
            ((c) this.f1706c).f(0);
        }
        return z;
    }

    public final void g() {
        this.f1705b = 0L;
        Object obj = this.f1706c;
        if (((c) obj) != null) {
            ((c) obj).g();
        }
    }

    public final void h(int i9) {
        if (i9 < 64) {
            this.f1705b |= 1 << i9;
        } else {
            c();
            ((c) this.f1706c).h(i9 - 64);
        }
    }

    public final String toString() {
        switch (this.f1704a) {
            case 0:
                if (((c) this.f1706c) == null) {
                    return Long.toBinaryString(this.f1705b);
                }
                return ((c) this.f1706c).toString() + "xx" + Long.toBinaryString(this.f1705b);
            default:
                return super.toString();
        }
    }

    public c(p4.a aVar) {
        this.f1704a = 1;
        q4.a.v(aVar);
        this.f1706c = aVar;
    }
}
