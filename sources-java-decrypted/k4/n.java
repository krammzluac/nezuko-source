package k4;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f6099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f6100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile m4.n f6101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f6102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f6103e;

    static {
        new i(0, j.u("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new i(1, j.u("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        f6099a = new i(2, j.u("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        f6100b = new i(3, j.u("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        f6102d = new Object();
    }

    public static synchronized void a(Context context) {
        if (f6103e != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f6103e = context.getApplicationContext();
        }
    }

    /* JADX WARN: Type inference failed for: r13v3, types: [k4.h] */
    public static s b(final String str, final j jVar, final boolean z, boolean z8) {
        j jVar2;
        try {
            c();
            q4.a.v(f6103e);
            try {
                m4.n nVar = f6101c;
                r4.b bVar = new r4.b(f6103e.getPackageManager());
                m4.l lVar = (m4.l) nVar;
                Parcel parcelV = lVar.v();
                int i9 = u4.c.f8974a;
                boolean z9 = true;
                parcelV.writeInt(1);
                int iQ = i8.l.Q(parcelV, 20293);
                i8.l.M(parcelV, 1, str);
                if (jVar == null) {
                    Log.w("GoogleCertificatesQuery", "certificate binder is null");
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                i8.l.K(parcelV, 2, jVar2);
                i8.l.U(parcelV, 3, 4);
                parcelV.writeInt(z ? 1 : 0);
                i8.l.U(parcelV, 4, 4);
                parcelV.writeInt(z8 ? 1 : 0);
                i8.l.T(parcelV, iQ);
                u4.c.c(parcelV, bVar);
                Parcel parcelU = lVar.u(parcelV, 5);
                if (parcelU.readInt() == 0) {
                    z9 = false;
                }
                parcelU.recycle();
                return z9 ? s.f6119d : new r(new Callable() { // from class: k4.h
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        MessageDigest messageDigest;
                        boolean z10 = z;
                        String str2 = str;
                        j jVar3 = jVar;
                        Object[] objArr = new Object[5];
                        objArr[0] = (z10 || !n.b(str2, jVar3, true, false).f6120a) ? "not allowed" : "debug cert rejected";
                        objArr[1] = str2;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= 2) {
                                messageDigest = null;
                                break;
                            }
                            try {
                                messageDigest = MessageDigest.getInstance("SHA-256");
                                if (messageDigest != null) {
                                    break;
                                }
                                i10++;
                            } catch (NoSuchAlgorithmException unused) {
                            }
                        }
                        q4.a.v(messageDigest);
                        byte[] bArrDigest = messageDigest.digest(jVar3.v());
                        int length = bArrDigest.length;
                        char[] cArr = new char[length + length];
                        int i11 = 0;
                        for (byte b9 : bArrDigest) {
                            char[] cArr2 = p4.c.f7081b;
                            cArr[i11] = cArr2[(b9 & 255) >>> 4];
                            cArr[i11 + 1] = cArr2[b9 & 15];
                            i11 += 2;
                        }
                        objArr[2] = new String(cArr);
                        objArr[3] = Boolean.valueOf(z10);
                        objArr[4] = "12451000.false";
                        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", objArr);
                    }
                });
            } catch (RemoteException e9) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e9);
                return new s(false, "module call", e9);
            }
        } catch (s4.b e10) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            return new s(false, "module init: ".concat(String.valueOf(e10.getMessage())), e10);
        }
    }

    public static void c() {
        m4.n lVar;
        if (f6101c != null) {
            return;
        }
        q4.a.v(f6103e);
        synchronized (f6102d) {
            try {
                if (f6101c == null) {
                    IBinder iBinderB = s4.f.c(f6103e, s4.f.f8475c, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i9 = m4.m.f6431a;
                    if (iBinderB == null) {
                        lVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        lVar = iInterfaceQueryLocalInterface instanceof m4.n ? (m4.n) iInterfaceQueryLocalInterface : new m4.l(iBinderB, "com.google.android.gms.common.internal.IGoogleCertificatesApi", 0);
                    }
                    f6101c = lVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
