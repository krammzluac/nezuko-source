package d8;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f4027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4030d;

    public a(String str, boolean z) {
        v4.d.m(str, "name");
        this.f4029c = str;
        this.f4030d = z;
        this.f4028b = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.f4029c;
    }
}
