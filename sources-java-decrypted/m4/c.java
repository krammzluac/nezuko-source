package m4;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import w4.f7;
import w4.i4;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final k4.c[] f6383u = new k4.c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b1.d f6384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f6386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k4.d f6387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f6388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f6390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f6391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y3.z f6392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IInterface f6393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f6394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public r f6395l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6396m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f6397n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final f7 f6398o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f6399p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f6400q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public k4.b f6401r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6402s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicInteger f6403t;

    public c(Context context, Looper looper, f7 f7Var, f7 f7Var2) {
        synchronized (y.f6460h) {
            try {
                if (y.f6461i == null) {
                    y.f6461i = new y(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        y yVar = y.f6461i;
        k4.d dVar = k4.d.f6083b;
        this.f6389f = new Object();
        this.f6390g = new Object();
        this.f6394k = new ArrayList();
        this.f6396m = 1;
        this.f6401r = null;
        this.f6402s = false;
        this.f6403t = new AtomicInteger(0);
        if (context == null) {
            throw new NullPointerException("Context must not be null");
        }
        this.f6385b = context;
        if (looper == null) {
            throw new NullPointerException("Looper must not be null");
        }
        q4.a.w(yVar, "Supervisor must not be null");
        this.f6386c = yVar;
        q4.a.w(dVar, "API availability must not be null");
        this.f6387d = dVar;
        this.f6388e = new p(this, looper);
        this.f6399p = 93;
        this.f6397n = f7Var;
        this.f6398o = f7Var2;
        this.f6400q = null;
    }

    public static /* bridge */ /* synthetic */ void e(c cVar) {
        int i9;
        int i10;
        synchronized (cVar.f6389f) {
            i9 = cVar.f6396m;
        }
        if (i9 == 3) {
            cVar.f6402s = true;
            i10 = 5;
        } else {
            i10 = 4;
        }
        p pVar = cVar.f6388e;
        pVar.sendMessage(pVar.obtainMessage(i10, cVar.f6403t.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean f(c cVar, int i9, int i10, i4 i4Var) {
        synchronized (cVar.f6389f) {
            try {
                if (cVar.f6396m != i9) {
                    return false;
                }
                cVar.g(i10, i4Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        this.f6387d.getClass();
        int iA = k4.d.a(this.f6385b, 12451000);
        int i9 = 2;
        if (iA == 0) {
            this.f6392i = new y3.z(i9, this);
            g(2, null);
            return;
        }
        g(1, null);
        this.f6392i = new y3.z(i9, this);
        int i10 = this.f6403t.get();
        p pVar = this.f6388e;
        pVar.sendMessage(pVar.obtainMessage(3, i10, iA, null));
    }

    public final IInterface b() {
        IInterface iInterface;
        synchronized (this.f6389f) {
            try {
                if (this.f6396m == 5) {
                    throw new DeadObjectException();
                }
                if (!c()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f6393j;
                q4.a.w(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public final boolean c() {
        boolean z;
        synchronized (this.f6389f) {
            z = this.f6396m == 4;
        }
        return z;
    }

    public final boolean d() {
        boolean z;
        synchronized (this.f6389f) {
            int i9 = this.f6396m;
            z = true;
            if (i9 != 2 && i9 != 3) {
                z = false;
            }
        }
        return z;
    }

    public final void g(int i9, i4 i4Var) {
        b1.d dVar;
        q4.a.o((i9 == 4) == (i4Var != null));
        synchronized (this.f6389f) {
            try {
                this.f6396m = i9;
                this.f6393j = i4Var;
                if (i9 == 1) {
                    r rVar = this.f6395l;
                    if (rVar != null) {
                        y yVar = this.f6386c;
                        String str = (String) this.f6384a.f2161t;
                        q4.a.v(str);
                        String str2 = (String) this.f6384a.f2162u;
                        if (this.f6400q == null) {
                            this.f6385b.getClass();
                        }
                        yVar.a(str, str2, rVar, this.f6384a.f2160s);
                        this.f6395l = null;
                    }
                } else if (i9 == 2 || i9 == 3) {
                    r rVar2 = this.f6395l;
                    if (rVar2 != null && (dVar = this.f6384a) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) dVar.f2161t) + " on " + ((String) dVar.f2162u));
                        y yVar2 = this.f6386c;
                        String str3 = (String) this.f6384a.f2161t;
                        q4.a.v(str3);
                        String str4 = (String) this.f6384a.f2162u;
                        if (this.f6400q == null) {
                            this.f6385b.getClass();
                        }
                        yVar2.a(str3, str4, rVar2, this.f6384a.f2160s);
                        this.f6403t.incrementAndGet();
                    }
                    r rVar3 = new r(this, this.f6403t.get());
                    this.f6395l = rVar3;
                    this.f6384a = new b1.d(0);
                    y yVar3 = this.f6386c;
                    String name = this.f6400q;
                    if (name == null) {
                        name = this.f6385b.getClass().getName();
                    }
                    if (!yVar3.b(new v("com.google.android.gms.measurement.START", "com.google.android.gms", this.f6384a.f2160s), rVar3, name)) {
                        b1.d dVar2 = this.f6384a;
                        Log.w("GmsClient", "unable to connect to service: " + ((String) dVar2.f2161t) + " on " + ((String) dVar2.f2162u));
                        int i10 = this.f6403t.get();
                        t tVar = new t(this, 16);
                        p pVar = this.f6388e;
                        pVar.sendMessage(pVar.obtainMessage(7, i10, -1, tVar));
                    }
                } else if (i9 == 4) {
                    q4.a.v(i4Var);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
