package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class v4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f3173g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile o4 f3174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final q0 f3175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicInteger f3176j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c5 f3177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f3180d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f3181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3182f;

    static {
        new AtomicReference();
        f3175i = new q0();
        f3176j = new AtomicInteger();
    }

    public v4(c5 c5Var, String str, Object obj) {
        String str2 = c5Var.f2773a;
        if (str2 == null && c5Var.f2774b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str2 != null && c5Var.f2774b != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.f3177a = c5Var;
        this.f3178b = str;
        this.f3179c = obj;
        this.f3182f = true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:12:0x0021, B:14:0x0025, B:16:0x002c, B:18:0x003a, B:20:0x004f, B:22:0x0056, B:29:0x0067, B:30:0x0076, B:25:0x005c, B:38:0x0088, B:40:0x008e, B:53:0x00ac, B:56:0x00b4, B:57:0x00b7, B:58:0x00bb, B:43:0x0095, B:52:0x00aa, B:46:0x009c, B:49:0x00a3, B:59:0x00c0, B:60:0x00c5, B:61:0x00c6), top: B:67:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:12:0x0021, B:14:0x0025, B:16:0x002c, B:18:0x003a, B:20:0x004f, B:22:0x0056, B:29:0x0067, B:30:0x0076, B:25:0x005c, B:38:0x0088, B:40:0x008e, B:53:0x00ac, B:56:0x00b4, B:57:0x00b7, B:58:0x00bb, B:43:0x0095, B:52:0x00aa, B:46:0x009c, B:49:0x00a3, B:59:0x00c0, B:60:0x00c5, B:61:0x00c6), top: B:67:0x0021 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0067, please report this as an issue */
    public final Object a() {
        Object objD;
        o.k kVar;
        if (!this.f3182f) {
            q0 q0Var = f3175i;
            String str = this.f3178b;
            q0Var.getClass();
            if (str == null) {
                throw new NullPointerException("flagName must not be null");
            }
        }
        int i9 = f3176j.get();
        if (this.f3180d < i9) {
            synchronized (this) {
                try {
                    if (this.f3180d < i9) {
                        o4 o4Var = f3174h;
                        x5.d dVar = x5.a.f10586s;
                        String str2 = null;
                        if (o4Var != null) {
                            dVar = (x5.d) o4Var.f3073b.get();
                            if (dVar.b()) {
                                p4 p4Var = (p4) dVar.a();
                                c5 c5Var = this.f3177a;
                                Uri uri = c5Var.f2774b;
                                String string = c5Var.f2773a;
                                String str3 = c5Var.f2776d;
                                String str4 = this.f3178b;
                                p4Var.getClass();
                                if (uri != null) {
                                    string = uri.toString();
                                } else {
                                    if (string == null) {
                                        kVar = null;
                                    }
                                    if (kVar != null) {
                                        if (str3 != null) {
                                            str4 = str3 + str4;
                                        }
                                        str2 = (String) kVar.getOrDefault(str4, null);
                                    }
                                }
                                o.k kVar2 = p4Var.f3090a;
                                if (kVar2 == null) {
                                    kVar = null;
                                } else {
                                    kVar = (o.k) kVar2.getOrDefault(string, null);
                                }
                                if (kVar != null) {
                                    if (str3 != null) {
                                        str4 = str3 + str4;
                                    }
                                    str2 = (String) kVar.getOrDefault(str4, null);
                                }
                            }
                        }
                        if (!(o4Var != null)) {
                            throw new IllegalStateException("Must call PhenotypeFlagInitializer.maybeInit() first");
                        }
                        if (this.f3177a.f2778f) {
                            objD = b(o4Var);
                            if (objD == null && (objD = d(o4Var)) == null) {
                                objD = this.f3179c;
                            }
                        } else {
                            objD = d(o4Var);
                            if (objD == null && (objD = b(o4Var)) == null) {
                                objD = this.f3179c;
                            }
                        }
                        if (dVar.b()) {
                            objD = str2 == null ? this.f3179c : c(str2);
                        }
                        this.f3181e = objD;
                        this.f3180d = i9;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f3181e;
    }

    public final Object b(o4 o4Var) {
        r4 r4Var;
        String strN;
        c5 c5Var = this.f3177a;
        if (!c5Var.f2777e) {
            c5Var.getClass();
            Context context = o4Var.f3072a;
            synchronized (r4.class) {
                try {
                    if (r4.f3121v == null) {
                        r4.f3121v = s4.h.o(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new r4(context) : new r4(0);
                    }
                    r4Var = r4.f3121v;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c5 c5Var2 = this.f3177a;
            if (c5Var2.f2777e) {
                strN = null;
            } else {
                String str = c5Var2.f2775c;
                strN = this.f3178b;
                if (str == null || !str.isEmpty()) {
                    strN = a2.a.n(str, strN);
                }
            }
            Object objB = r4Var.b(strN);
            if (objB != null) {
                return c(objB);
            }
        }
        return null;
    }

    public abstract Object c(Object obj);

    public final Object d(o4 o4Var) {
        q4 q4VarA;
        boolean zBooleanValue;
        c5 c5Var = this.f3177a;
        Uri uri = c5Var.f2774b;
        if (uri != null) {
            Context context = o4Var.f3072a;
            x5.d dVar = u4.f3163a;
            String authority = uri.getAuthority();
            if ("com.google.android.gms.phenotype".equals(authority)) {
                if (u4.f3163a.b()) {
                    zBooleanValue = ((Boolean) u4.f3163a.a()).booleanValue();
                } else {
                    synchronized (u4.f3164b) {
                        try {
                            if (u4.f3163a.b()) {
                                zBooleanValue = ((Boolean) u4.f3163a.a()).booleanValue();
                            } else {
                                boolean z = false;
                                try {
                                    if (!"com.google.android.gms".equals(context.getPackageName())) {
                                        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                                        if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                                        }
                                        Boolean boolValueOf = Boolean.valueOf(z);
                                        boolValueOf.getClass();
                                        u4.f3163a = new x5.e(boolValueOf);
                                        zBooleanValue = ((Boolean) u4.f3163a.a()).booleanValue();
                                    }
                                    if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                                        z = true;
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                                Boolean boolValueOf2 = Boolean.valueOf(z);
                                boolValueOf2.getClass();
                                u4.f3163a = new x5.e(boolValueOf2);
                                zBooleanValue = ((Boolean) u4.f3163a.a()).booleanValue();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (zBooleanValue) {
                    if (this.f3177a.f2779g) {
                        ContentResolver contentResolver = o4Var.f3072a.getContentResolver();
                        Context context2 = o4Var.f3072a;
                        String lastPathSegment = this.f3177a.f2774b.getLastPathSegment();
                        o.b bVar = w4.f3195a;
                        if (lastPathSegment.contains("#")) {
                            throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(lastPathSegment));
                        }
                        q4VarA = n4.a(contentResolver, w4.a(lastPathSegment + "#" + context2.getPackageName()), y4.f3221s);
                    } else {
                        q4VarA = n4.a(o4Var.f3072a.getContentResolver(), this.f3177a.f2774b, y4.f3221s);
                    }
                }
            } else {
                Log.e("PhenotypeClientHelper", authority + " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            }
            q4VarA = null;
        } else {
            q4VarA = f5.a(o4Var.f3072a, c5Var.f2773a);
        }
        if (q4VarA != null) {
            String str = this.f3177a.f2776d;
            String strN = this.f3178b;
            if (str == null || !str.isEmpty()) {
                strN = a2.a.n(str, strN);
            }
            Object objB = q4VarA.b(strN);
            if (objB != null) {
                return c(objB);
            }
        }
        return null;
    }
}
