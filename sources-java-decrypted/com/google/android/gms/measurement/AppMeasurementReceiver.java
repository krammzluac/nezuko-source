package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import g3.a;
import w4.d5;
import w4.o5;
import w4.p4;
import w4.r4;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends a implements d5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f3250c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        r4 r4Var;
        String str;
        if (this.f3250c == null) {
            this.f3250c = new z(this);
        }
        z zVar = this.f3250c;
        zVar.getClass();
        p4 p4Var = o5.c(context, null, null).f10049i;
        o5.i(p4Var);
        if (intent == null) {
            r4Var = p4Var.f10085i;
            str = "Receiver called with null intent";
        } else {
            String action = intent.getAction();
            p4Var.f10090n.c(action, "Local receiver got");
            if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
                Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
                className.setAction("com.google.android.gms.measurement.UPLOAD");
                p4Var.f10090n.d("Starting wakeful intent.");
                ((AppMeasurementReceiver) ((d5) zVar.f10818t)).getClass();
                SparseArray sparseArray = a.f4630a;
                synchronized (sparseArray) {
                    try {
                        int i9 = a.f4631b;
                        int i10 = i9 + 1;
                        a.f4631b = i10;
                        if (i10 <= 0) {
                            a.f4631b = 1;
                        }
                        className.putExtra("androidx.contentpager.content.wakelockid", i9);
                        ComponentName componentNameStartService = context.startService(className);
                        if (componentNameStartService != null) {
                            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                            wakeLockNewWakeLock.setReferenceCounted(false);
                            wakeLockNewWakeLock.acquire(60000L);
                            sparseArray.put(i9, wakeLockNewWakeLock);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            if (!"com.android.vending.INSTALL_REFERRER".equals(action)) {
                return;
            }
            r4Var = p4Var.f10085i;
            str = "Install Referrer Broadcasts are deprecated";
        }
        r4Var.d(str);
    }
}
