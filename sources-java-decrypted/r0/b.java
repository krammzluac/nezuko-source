package r0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7782d;

    public final void a(float f9, float f10, float f11, float f12) {
        this.f7779a = Math.max(f9, this.f7779a);
        this.f7780b = Math.max(f10, this.f7780b);
        this.f7781c = Math.min(f11, this.f7781c);
        this.f7782d = Math.min(f12, this.f7782d);
    }

    public final boolean b() {
        return this.f7779a >= this.f7781c || this.f7780b >= this.f7782d;
    }

    public final String toString() {
        return "MutableRect(" + q4.a.H0(this.f7779a) + ", " + q4.a.H0(this.f7780b) + ", " + q4.a.H0(this.f7781c) + ", " + q4.a.H0(this.f7782d) + ')';
    }
}
