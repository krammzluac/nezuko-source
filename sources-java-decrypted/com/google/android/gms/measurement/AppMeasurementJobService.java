package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Parcelable;
import h.a;
import j.j;
import w4.k7;
import w4.o5;
import w4.p4;
import w4.y7;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements k7 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f3249s;

    @Override // w4.k7
    public final void a(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    @Override // w4.k7
    public final void b(Intent intent) {
    }

    @Override // w4.k7
    public final boolean c(int i9) {
        throw new UnsupportedOperationException();
    }

    public final a d() {
        if (this.f3249s == null) {
            this.f3249s = new a(this, 3);
        }
        return this.f3249s;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        p4 p4Var = o5.c(d().f4718a, null, null).f10049i;
        o5.i(p4Var);
        p4Var.f10090n.d("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        p4 p4Var = o5.c(d().f4718a, null, null).f10049i;
        o5.i(p4Var);
        p4Var.f10090n.d("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        a aVarD = d();
        if (intent == null) {
            aVarD.d().f10082f.d("onRebind called with null intent");
            return;
        }
        aVarD.getClass();
        aVarD.d().f10090n.c(intent.getAction(), "onRebind called. action");
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        a aVarD = d();
        p4 p4Var = o5.c(aVarD.f4718a, null, null).f10049i;
        o5.i(p4Var);
        String string = jobParameters.getExtras().getString("action");
        p4Var.f10090n.c(string, "Local AppMeasurementJobService called. action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        o2.a aVar = new o2.a((Object) aVarD, (Object) p4Var, (Parcelable) jobParameters, 14);
        y7 y7VarL = y7.l(aVarD.f4718a);
        y7VarL.f().x(new j(y7VarL, aVar));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        a aVarD = d();
        if (intent == null) {
            aVarD.d().f10082f.d("onUnbind called with null intent");
            return true;
        }
        aVarD.getClass();
        aVarD.d().f10090n.c(intent.getAction(), "onUnbind called for intent. action");
        return true;
    }
}
