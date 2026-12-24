package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f5 implements q4 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final o.b f2874y = new o.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SharedPreferences f2875s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Runnable f2876t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final e5 f2877u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f2878v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile Map f2879w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f2880x;

    public f5(SharedPreferences sharedPreferences) {
        y4 y4Var = y4.f3221s;
        e5 e5Var = new e5(0, this);
        this.f2877u = e5Var;
        this.f2878v = new Object();
        this.f2880x = new ArrayList();
        this.f2875s = sharedPreferences;
        this.f2876t = y4Var;
        sharedPreferences.registerOnSharedPreferenceChangeListener(e5Var);
    }

    public static f5 a(Context context, String str) {
        f5 f5Var;
        SharedPreferences sharedPreferences;
        if (l4.a() && !str.startsWith("direct_boot:") && l4.a() && !l4.b(context)) {
            return null;
        }
        synchronized (f5.class) {
            try {
                o.b bVar = f2874y;
                f5Var = (f5) bVar.getOrDefault(str, null);
                if (f5Var == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        if (str.startsWith("direct_boot:")) {
                            if (l4.a()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            sharedPreferences = context.getSharedPreferences(str.substring(12), 0);
                        } else {
                            sharedPreferences = context.getSharedPreferences(str, 0);
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        f5Var = new f5(sharedPreferences);
                        bVar.put(str, f5Var);
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f5Var;
    }

    public static synchronized void c() {
        try {
            for (f5 f5Var : (o.j) f2874y.values()) {
                f5Var.f2875s.unregisterOnSharedPreferenceChangeListener(f5Var.f2877u);
            }
            f2874y.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.q4
    public final Object b(String str) {
        Map<String, ?> map = this.f2879w;
        if (map == null) {
            synchronized (this.f2878v) {
                try {
                    map = this.f2879w;
                    if (map == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Map<String, ?> all = this.f2875s.getAll();
                            this.f2879w = all;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = all;
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }
}
