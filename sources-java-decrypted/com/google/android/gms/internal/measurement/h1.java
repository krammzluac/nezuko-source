package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile h1 f2909h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2910a = "FA";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p4.b f2911b = p4.b.f7079a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f2912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y3.z f2913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile s0 f2916g;

    public h1(Context context, Bundle bundle) {
        int i9 = 0;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new k1(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f2912c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f2913d = new y3.z(6, this);
        new ArrayList();
        try {
            String strB = m4.h.b(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strB)) {
                strB = m4.h.b(context);
            }
            int identifier = resources.getIdentifier("google_app_id", "string", strB);
            String string = null;
            if (identifier != 0) {
                try {
                    string = resources.getString(identifier);
                } catch (Resources.NotFoundException unused) {
                }
            }
            if (string != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, h1.class.getClassLoader());
                } catch (ClassNotFoundException unused2) {
                    this.f2915f = true;
                    Log.w(this.f2910a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused3) {
        }
        b(new e1(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f2910a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new g1(i9, this));
        }
    }

    public static h1 a(Context context, Bundle bundle) {
        q4.a.v(context);
        if (f2909h == null) {
            synchronized (h1.class) {
                try {
                    if (f2909h == null) {
                        f2909h = new h1(context, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2909h;
    }

    public final void b(f1 f1Var) {
        this.f2912c.execute(f1Var);
    }

    public final void c(Exception exc, boolean z, boolean z8) {
        this.f2915f |= z;
        String str = this.f2910a;
        if (z) {
            Log.w(str, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z8) {
            b(new o1(this, exc));
        }
        Log.w(str, "Error with data collection. Data lost.", exc);
    }
}
