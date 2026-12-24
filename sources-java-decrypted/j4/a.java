package j4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import d.j0;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import k4.e;
import t4.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k4.a f5675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f5676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5678d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f5679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f5680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5681g;

    public a(Context context) {
        q4.a.v(context);
        Context applicationContext = context.getApplicationContext();
        this.f5680f = applicationContext != null ? applicationContext : context;
        this.f5677c = false;
        this.f5681g = -1L;
    }

    public static j0 a(Context context) {
        a aVar = new a(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.c();
            j0 j0VarE = aVar.e();
            d(j0VarE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            aVar.b();
            return j0VarE;
        } catch (Throwable th) {
            try {
                d(null, -1L, th);
                throw th;
            } catch (Throwable th2) {
                aVar.b();
                throw th2;
            }
        }
    }

    public static void d(j0 j0Var, long j5, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            map.put("app_context", "1");
            if (j0Var != null) {
                map.put("limit_ad_tracking", true != j0Var.f3687t ? "0" : "1");
                String str = (String) j0Var.f3688u;
                if (str != null) {
                    map.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                map.put("error", th.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j5));
            new b(map).start();
        }
    }

    public final void b() {
        q4.a.u("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f5680f == null || this.f5675a == null) {
                    return;
                }
                try {
                    if (this.f5677c) {
                        o4.a.a().b(this.f5680f, this.f5675a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f5677c = false;
                this.f5676b = null;
                this.f5675a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        q4.a.u("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f5677c) {
                    b();
                }
                Context context = this.f5680f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    k4.d.f6083b.getClass();
                    int iA = k4.d.a(context, 12451000);
                    if (iA != 0 && iA != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    k4.a aVar = new k4.a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!o4.a.a().c(context, context.getClass().getName(), intent, aVar, 1, null)) {
                            throw new IOException("Connection failure");
                        }
                        this.f5675a = aVar;
                        try {
                            IBinder iBinderA = aVar.a(TimeUnit.MILLISECONDS);
                            int i9 = t4.c.f8801a;
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.f5676b = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new t4.b(iBinderA);
                            this.f5677c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new e();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final j0 e() {
        j0 j0Var;
        q4.a.u("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f5677c) {
                    synchronized (this.f5678d) {
                        c cVar = this.f5679e;
                        if (cVar == null || !cVar.f5686v) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.f5677c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e9) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e9);
                    }
                }
                q4.a.v(this.f5675a);
                q4.a.v(this.f5676b);
                try {
                    t4.b bVar = (t4.b) this.f5676b;
                    bVar.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    boolean z = true;
                    Parcel parcelT = bVar.t(parcelObtain, 1);
                    String string = parcelT.readString();
                    parcelT.recycle();
                    t4.b bVar2 = (t4.b) this.f5676b;
                    bVar2.getClass();
                    Parcel parcelObtain2 = Parcel.obtain();
                    parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i9 = t4.a.f8799a;
                    parcelObtain2.writeInt(1);
                    int i10 = 2;
                    Parcel parcelT2 = bVar2.t(parcelObtain2, 2);
                    if (parcelT2.readInt() == 0) {
                        z = false;
                    }
                    parcelT2.recycle();
                    j0Var = new j0(string, z, i10);
                } catch (RemoteException e10) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e10);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f();
        return j0Var;
    }

    public final void f() {
        synchronized (this.f5678d) {
            c cVar = this.f5679e;
            if (cVar != null) {
                cVar.f5685u.countDown();
                try {
                    this.f5679e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j5 = this.f5681g;
            if (j5 > 0) {
                this.f5679e = new c(this, j5);
            }
        }
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
