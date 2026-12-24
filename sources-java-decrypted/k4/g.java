package k4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static g f6087c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f6089b;

    public g(Context context) {
        this.f6088a = context.getApplicationContext();
    }

    public static g a(Context context) {
        q4.a.v(context);
        synchronized (g.class) {
            try {
                if (f6087c == null) {
                    n.a(context);
                    f6087c = new g(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f6087c;
    }

    public static final j c(PackageInfo packageInfo, j... jVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            k kVar = new k(packageInfo.signatures[0].toByteArray());
            for (int i9 = 0; i9 < jVarArr.length; i9++) {
                if (jVarArr[i9].equals(kVar)) {
                    return jVarArr[i9];
                }
            }
        }
        return null;
    }

    public static final boolean d(PackageInfo packageInfo, boolean z) {
        PackageInfo packageInfo2;
        if (!z) {
            packageInfo2 = packageInfo;
        } else if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z ? c(packageInfo2, m.f6098a) : c(packageInfo2, m.f6098a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    public final boolean b(int i9) {
        s sVar;
        int length;
        boolean zY;
        ApplicationInfo applicationInfo;
        s sVar2;
        String[] packagesForUid = this.f6088a.getPackageManager().getPackagesForUid(i9);
        Exception exc = null;
        boolean z = false;
        if (packagesForUid == null || (length = packagesForUid.length) == 0) {
            sVar = new s(false, "no pkgs", null);
        } else {
            sVar = null;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    q4.a.v(sVar);
                    break;
                }
                String str = packagesForUid[i10];
                if (str == null) {
                    sVar = new s(z, "null pkg", exc);
                } else if (str.equals(this.f6089b)) {
                    sVar = s.f6119d;
                } else {
                    i iVar = n.f6099a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            n.c();
                            zY = ((m4.l) n.f6101c).y();
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th;
                        }
                    } catch (RemoteException | s4.b e9) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e9);
                        zY = false;
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    if (zY) {
                        boolean zA = f.a(this.f6088a);
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                        try {
                            q4.a.v(n.f6103e);
                            try {
                                n.c();
                                Context context = (Context) r4.b.v(r4.b.u(new r4.b(n.f6103e)));
                                try {
                                    m4.l lVar = (m4.l) n.f6101c;
                                    Parcel parcelV = lVar.v();
                                    int i11 = u4.c.f8974a;
                                    parcelV.writeInt(1);
                                    int iQ = i8.l.Q(parcelV, 20293);
                                    i8.l.M(parcelV, 1, str);
                                    i8.l.U(parcelV, 2, 4);
                                    parcelV.writeInt(zA ? 1 : 0);
                                    i8.l.U(parcelV, 3, 4);
                                    parcelV.writeInt(0);
                                    i8.l.K(parcelV, 4, new r4.b(context));
                                    i8.l.U(parcelV, 5, 4);
                                    parcelV.writeInt(0);
                                    i8.l.U(parcelV, 6, 4);
                                    parcelV.writeInt(1);
                                    i8.l.T(parcelV, iQ);
                                    Parcel parcelU = lVar.u(parcelV, 6);
                                    p pVar = (p) u4.c.a(parcelU, p.CREATOR);
                                    parcelU.recycle();
                                    if (pVar.f6110s) {
                                        s4.h.t0(pVar.f6113v);
                                        sVar = new s(true, null, null);
                                    } else {
                                        String str2 = pVar.f6111t;
                                        PackageManager.NameNotFoundException nameNotFoundException = s4.h.z0(pVar.f6112u) == 4 ? new PackageManager.NameNotFoundException() : null;
                                        if (str2 == null) {
                                            str2 = "error checking package certificate";
                                        }
                                        s4.h.t0(pVar.f6113v);
                                        s4.h.z0(pVar.f6112u);
                                        sVar = new s(false, str2, nameNotFoundException);
                                    }
                                } catch (RemoteException e10) {
                                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                                    sVar2 = new s(false, "module call", e10);
                                    sVar = sVar2;
                                }
                            } catch (s4.b e11) {
                                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                                sVar2 = new s(false, "module init: ".concat(String.valueOf(e11.getMessage())), e11);
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                            throw th2;
                        }
                    } else {
                        try {
                            PackageInfo packageInfo = this.f6088a.getPackageManager().getPackageInfo(str, 64);
                            boolean zA2 = f.a(this.f6088a);
                            if (packageInfo == null) {
                                sVar = new s(false, "null pkg", null);
                            } else {
                                Signature[] signatureArr = packageInfo.signatures;
                                if (signatureArr == null || signatureArr.length != 1) {
                                    sVar = new s(false, "single cert required", null);
                                } else {
                                    k kVar = new k(packageInfo.signatures[0].toByteArray());
                                    String str3 = packageInfo.packageName;
                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                    try {
                                        s sVarB = n.b(str3, kVar, zA2, false);
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                        if (!sVarB.f6120a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0) {
                                            sVar = sVarB;
                                        } else {
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                            try {
                                                s sVarB2 = n.b(str3, kVar, false, true);
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                if (sVarB2.f6120a) {
                                                    sVar = new s(false, "debuggable release cert app rejected", null);
                                                } else {
                                                    sVar = sVarB;
                                                }
                                            } catch (Throwable th3) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                throw th3;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                        throw th4;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e12) {
                            sVar = new s(false, "no pkg ".concat(str), e12);
                        }
                    }
                    if (sVar.f6120a) {
                        this.f6089b = str;
                    }
                }
                if (sVar.f6120a) {
                    break;
                }
                i10++;
                exc = null;
                z = false;
            }
        }
        if (!sVar.f6120a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            Throwable th5 = sVar.f6122c;
            if (th5 != null) {
                Log.d("GoogleCertificatesRslt", sVar.a(), th5);
            } else {
                Log.d("GoogleCertificatesRslt", sVar.a());
            }
        }
        return sVar.f6120a;
    }
}
