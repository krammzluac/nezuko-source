package w4;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class r7 extends s7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AlarmManager f10135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o7 f10136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f10137f;

    public r7(y7 y7Var) {
        super(y7Var);
        this.f10135d = (AlarmManager) b().getSystemService("alarm");
    }

    @Override // w4.s7
    public final boolean u() {
        JobScheduler jobScheduler;
        AlarmManager alarmManager = this.f10135d;
        if (alarmManager != null) {
            alarmManager.cancel(x());
        }
        if (Build.VERSION.SDK_INT < 24 || (jobScheduler = (JobScheduler) b().getSystemService("jobscheduler")) == null) {
            return false;
        }
        jobScheduler.cancel(w());
        return false;
    }

    public final void v() {
        JobScheduler jobScheduler;
        s();
        e().f10090n.d("Unscheduling upload");
        AlarmManager alarmManager = this.f10135d;
        if (alarmManager != null) {
            alarmManager.cancel(x());
        }
        y().a();
        if (Build.VERSION.SDK_INT < 24 || (jobScheduler = (JobScheduler) b().getSystemService("jobscheduler")) == null) {
            return;
        }
        jobScheduler.cancel(w());
    }

    public final int w() {
        if (this.f10137f == null) {
            this.f10137f = Integer.valueOf(("measurement" + b().getPackageName()).hashCode());
        }
        return this.f10137f.intValue();
    }

    public final PendingIntent x() {
        Context contextB = b();
        return PendingIntent.getBroadcast(contextB, 0, new Intent().setClassName(contextB, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.p0.f3086a);
    }

    public final o y() {
        if (this.f10136e == null) {
            this.f10136e = new o7(1, this.f10203b.f10392l, this);
        }
        return this.f10136e;
    }
}
