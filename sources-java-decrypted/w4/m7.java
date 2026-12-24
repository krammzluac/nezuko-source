package w4;

/* JADX INFO: loaded from: classes.dex */
public final class m7 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f10010s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f10011t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.r4 f10012u;

    public m7(com.google.android.gms.internal.measurement.r4 r4Var, long j5, long j9) {
        this.f10012u = r4Var;
        this.f10010s = j5;
        this.f10011t = j9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((j7) this.f10012u.f3124u).f().x(new androidx.activity.f(13, this));
    }
}
