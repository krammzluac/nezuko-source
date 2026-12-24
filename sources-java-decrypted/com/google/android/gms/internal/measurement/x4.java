package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x4 implements x5.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Context f3207s;

    @Override // x5.f
    public final Object get() {
        x5.d dVarD;
        Context contextCreateDeviceProtectedStorageContext = this.f3207s;
        x5.d dVar = t4.f3150a;
        if (dVar == null) {
            synchronized (t4.class) {
                try {
                    dVar = t4.f3150a;
                    if (dVar == null) {
                        String str = Build.TYPE;
                        String str2 = Build.TAGS;
                        o.b bVar = w4.f3195a;
                        if ((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys"))) {
                            if (l4.a() && !contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                                contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                            }
                            dVarD = q0.d(contextCreateDeviceProtectedStorageContext);
                        } else {
                            dVarD = x5.a.f10586s;
                        }
                        t4.f3150a = dVarD;
                        dVar = dVarD;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dVar;
    }
}
