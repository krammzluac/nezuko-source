package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class n4 implements q4 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ContentResolver f3051s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Uri f3052t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Runnable f3053u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final androidx.compose.ui.platform.a3 f3054v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Object f3055w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile Map f3056x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f3057y;
    public static final o.b z = new o.b();
    public static final String[] A = {"key", "value"};

    public n4(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        androidx.compose.ui.platform.a3 a3Var = new androidx.compose.ui.platform.a3(this, 4);
        this.f3054v = a3Var;
        this.f3055w = new Object();
        this.f3057y = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f3051s = contentResolver;
        this.f3052t = uri;
        this.f3053u = runnable;
        contentResolver.registerContentObserver(uri, false, a3Var);
    }

    public static n4 a(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        n4 n4Var;
        synchronized (n4.class) {
            o.b bVar = z;
            n4Var = (n4) bVar.getOrDefault(uri, null);
            if (n4Var == null) {
                try {
                    n4 n4Var2 = new n4(contentResolver, uri, runnable);
                    try {
                        bVar.put(uri, n4Var2);
                    } catch (SecurityException unused) {
                    }
                    n4Var = n4Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return n4Var;
    }

    public static synchronized void d() {
        try {
            for (n4 n4Var : (o.j) z.values()) {
                n4Var.f3051s.unregisterContentObserver(n4Var.f3054v);
            }
            z.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.q4
    public final /* synthetic */ Object b(String str) {
        return (String) c().get(str);
    }

    public final Map c() {
        Map map;
        Object objK;
        Map map2 = this.f3056x;
        if (map2 == null) {
            synchronized (this.f3055w) {
                try {
                    map2 = this.f3056x;
                    if (map2 == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            try {
                                y3.z zVar = new y3.z(3, this);
                                try {
                                    objK = zVar.k();
                                } catch (SecurityException unused) {
                                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                                    try {
                                        objK = zVar.k();
                                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                                    } catch (Throwable th) {
                                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                                        throw th;
                                    }
                                }
                                map = (Map) objK;
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            } catch (Throwable th2) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th2;
                            }
                        } catch (SQLiteException | IllegalStateException | SecurityException unused2) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = null;
                        }
                        this.f3056x = map;
                        map2 = map;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return map2 != null ? map2 : Collections.emptyMap();
    }
}
