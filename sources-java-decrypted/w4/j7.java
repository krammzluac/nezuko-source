package w4;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class j7 extends o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.r0 f9927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y3.z f9929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n7 f9930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.r4 f9931g;

    public j7(o5 o5Var) {
        super(o5Var);
        this.f9928d = true;
        int i9 = 12;
        this.f9929e = new y3.z(i9, this);
        this.f9930f = new n7(this);
        this.f9931g = new com.google.android.gms.internal.measurement.r4(i9, this);
    }

    @Override // w4.o4
    public final boolean x() {
        return false;
    }

    public final void y() {
        o();
        if (this.f9927c == null) {
            this.f9927c = new com.google.android.gms.internal.measurement.r0(Looper.getMainLooper());
        }
    }
}
