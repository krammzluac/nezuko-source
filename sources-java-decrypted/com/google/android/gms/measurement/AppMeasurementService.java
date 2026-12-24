package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import h.a;
import j.j;
import j.y0;
import w4.k7;
import w4.o5;
import w4.p4;
import w4.q5;
import w4.y7;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements k7 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f3251s;

    @Override // w4.k7
    public final void a(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    @Override // w4.k7
    public final void b(Intent intent) {
        SparseArray sparseArray = g3.a.f4630a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray sparseArray2 = g3.a.f4630a;
        synchronized (sparseArray2) {
            try {
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // w4.k7
    public final boolean c(int i9) {
        return stopSelfResult(i9);
    }

    public final a d() {
        if (this.f3251s == null) {
            this.f3251s = new a(this, 3);
        }
        return this.f3251s;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        a aVarD = d();
        if (intent == null) {
            aVarD.d().f10082f.d("onBind called with null intent");
            return null;
        }
        aVarD.getClass();
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new q5(y7.l(aVarD.f4718a));
        }
        aVarD.d().f10085i.c(action, "onBind received unknown action");
        return null;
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

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        a aVarD = d();
        p4 p4Var = o5.c(aVarD.f4718a, null, null).f10049i;
        o5.i(p4Var);
        if (intent == null) {
            p4Var.f10085i.d("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        p4Var.f10090n.b(Integer.valueOf(i10), action, "Local AppMeasurementService called. startId, action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        y0 y0Var = new y0(aVarD, i10, p4Var, intent);
        y7 y7VarL = y7.l(aVarD.f4718a);
        y7VarL.f().x(new j(y7VarL, y0Var));
        return 2;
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
