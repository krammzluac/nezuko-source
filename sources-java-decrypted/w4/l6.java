package w4;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class l6 implements Runnable {
    public final /* synthetic */ e6 A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f9980s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f9981t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f9982u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Bundle f9983v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f9984w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ boolean f9985x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ boolean f9986y;
    public final /* synthetic */ String z = null;

    public l6(e6 e6Var, String str, String str2, long j5, Bundle bundle, boolean z, boolean z8, boolean z9) {
        this.f9980s = str;
        this.f9981t = str2;
        this.f9982u = j5;
        this.f9983v = bundle;
        this.f9984w = z;
        this.f9985x = z8;
        this.f9986y = z9;
        this.A = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A.D(this.f9980s, this.f9981t, this.f9982u, this.f9983v, this.f9984w, this.f9985x, this.f9986y, this.z);
    }
}
