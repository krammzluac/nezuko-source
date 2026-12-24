package w4;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.k9;
import com.google.android.gms.internal.measurement.n9;

/* JADX INFO: loaded from: classes.dex */
public final class n7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o7 f10030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f10031d;

    public n7(j7 j7Var) {
        this.f10031d = j7Var;
        this.f10030c = new o7(0, (o5) j7Var.f7062a, this);
        ((p4.b) j7Var.g()).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f10028a = jElapsedRealtime;
        this.f10029b = jElapsedRealtime;
    }

    public final boolean a(boolean z, boolean z8, long j5) {
        j7 j7Var = this.f10031d;
        j7Var.o();
        j7Var.v();
        ((n9) k9.f2989t.get()).getClass();
        if (!j7Var.k().A(null, y.f10334m0) || ((o5) j7Var.f7062a).j()) {
            x4 x4VarM = j7Var.m();
            ((p4.b) j7Var.g()).getClass();
            x4VarM.f10294q.b(System.currentTimeMillis());
        }
        long j9 = j5 - this.f10028a;
        if (!z && j9 < 1000) {
            j7Var.e().f10090n.c(Long.valueOf(j9), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z8) {
            j9 = j5 - this.f10029b;
            this.f10029b = j5;
        }
        j7Var.e().f10090n.c(Long.valueOf(j9), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j9);
        g8.R(j7Var.s().z(!j7Var.k().D()), bundle, true);
        if (!z8) {
            j7Var.r().W("auto", "_e", bundle);
        }
        this.f10028a = j5;
        o7 o7Var = this.f10030c;
        o7Var.a();
        o7Var.b(3600000L);
        return true;
    }
}
