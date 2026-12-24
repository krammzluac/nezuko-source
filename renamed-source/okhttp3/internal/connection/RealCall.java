// [reconstructed] Original obfuscated name: e8.i
// [reconstructed] Recovered name: okhttp3.internal.connection.RealCall (confidence: Tinggi)
// [reconstructed] Evidence: field client/originalRequest/executed/canceled; string `Canceled`, `web socket`; `new i(client, request, false)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package okhttp3.internal.connection;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import a8.y;
import j.w;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class RealCall implements a8.d {
    public d A;
    public boolean B;
    public boolean C;
    public boolean D;
    public volatile boolean E;
    public volatile d F;
    public volatile k G;
    public final u H;
    public final w I;
    public final boolean J;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m f4253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a8.m f4254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final h f4255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicBoolean f4256v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f4257w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public e f4258x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public k f4259y;
    public boolean z;

    public RealCall(u uVar, w wVar, boolean z) {
        recovered.v4.DiDalamnyaXLong.m(uVar, "client");
        recovered.v4.DiDalamnyaXLong.m(wVar, "originalRequest");
        this.H = uVar;
        this.I = wVar;
        this.J = z;
        this.f4253s = (m) uVar.f483t.f10818t;
        b8.a aVar = uVar.f486w;
        aVar.getClass();
        this.f4254t = aVar.f2343a;
        h hVar = new h(0, this);
        hVar.g(0, TimeUnit.MILLISECONDS);
        this.f4255u = hVar;
        this.f4256v = new AtomicBoolean();
        this.D = true;
    }

    public static final String a(i iVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(iVar.E ? "canceled " : "");
        sb.append(iVar.J ? "web socket" : "call");
        sb.append(" to ");
        sb.append(((r) iVar.I.f5544c).f());
        return sb.toString();
    }

    public final void b(k kVar) {
        byte[] bArr = b8.c.f2346a;
        if (this.f4259y != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f4259y = kVar;
        kVar.f4274o.add(new g(this, this.f4257w));
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        a8.m mVar;
        Socket socketI;
        byte[] bArr = b8.c.f2346a;
        k kVar = this.f4259y;
        if (kVar != null) {
            synchronized (kVar) {
                socketI = i();
            }
            if (this.f4259y == null) {
                if (socketI != null) {
                    b8.c.c(socketI);
                }
                this.f4254t.getClass();
            } else if (socketI != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        if (!this.z && this.f4255u.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            mVar = this.f4254t;
            recovered.v4.DiDalamnyaXLong.j(interruptedIOException);
        } else {
            mVar = this.f4254t;
        }
        mVar.getClass();
        return interruptedIOException;
    }

    public final Object clone() {
        return new RealCall(this.H, this.I, this.J);
    }

    public final void d() {
        Socket socket;
        if (this.E) {
            return;
        }
        this.E = true;
        d dVar = this.F;
        if (dVar != null) {
            dVar.f4236f.cancel();
        }
        k kVar = this.G;
        if (kVar != null && (socket = kVar.f4261b) != null) {
            b8.c.c(socket);
        }
        this.f4254t.getClass();
    }

    public final void e(boolean z) {
        d dVar;
        synchronized (this) {
            if (!this.D) {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z && (dVar = this.F) != null) {
            dVar.f4236f.cancel();
            dVar.f4233c.g(dVar, true, true, null);
        }
        this.A = null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0094  */
    public final y f() throws Throwable {
        ArrayList arrayList = new ArrayList();
        z6.m.A0(this.H.f484u, arrayList);
        arrayList.add(new f8.g(this.H));
        arrayList.add(new f8.a(this.H.B));
        this.H.getClass();
        arrayList.add(new c8.b());
        arrayList.add(a.f4217a);
        if (!this.J) {
            z6.m.A0(this.H.f485v, arrayList);
        }
        arrayList.add(new f8.b(this.J));
        w wVar = this.I;
        u uVar = this.H;
        boolean z = false;
        try {
            y yVarB = new f8.f(this, arrayList, 0, null, wVar, uVar.N, uVar.O, uVar.P).b(this.I);
            if (this.E) {
                b8.c.b(yVarB);
                throw new IOException("Canceled");
            }
            h(null);
            return yVarB;
        } catch (IOException e9) {
            try {
                IOException iOExceptionH = h(e9);
                if (iOExceptionH == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw iOExceptionH;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    h(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z) {
                h(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0023 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:8:0x0014, B:17:0x0023, B:19:0x0027, B:20:0x0029, B:22:0x002d, B:27:0x0036, B:29:0x003a, B:14:0x001d), top: B:46:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0027 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:8:0x0014, B:17:0x0023, B:19:0x0027, B:20:0x0029, B:22:0x002d, B:27:0x0036, B:29:0x003a, B:14:0x001d), top: B:46:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0033  */
    /* JADX WARN: Code duplicated, block: B:32:0x003f  */
    public final IOException g(d dVar, boolean z, boolean z8, IOException iOException) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        recovered.v4.DiDalamnyaXLong.m(dVar, "exchange");
        if (!recovered.v4.DiDalamnyaXLong.c(dVar, this.F)) {
            return iOException;
        }
        synchronized (this) {
            z9 = false;
            if (z) {
                try {
                    if (this.B) {
                        if (z) {
                            this.B = false;
                        }
                        if (z8) {
                            this.C = false;
                        }
                        z11 = this.B;
                        if (z11) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        if (!z11) {
                        }
                        z9 = z12;
                    } else if (z8 || !this.C) {
                        z10 = false;
                    } else {
                        if (z) {
                            this.B = false;
                        }
                        if (z8) {
                            this.C = false;
                        }
                        z11 = this.B;
                        if (z11 || this.C) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        z10 = (!z11 || this.C || this.D) ? false : true;
                        z9 = z12;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z8) {
                }
                z10 = false;
            }
        }
        if (z9) {
            this.F = null;
            k kVar = this.f4259y;
            if (kVar != null) {
                kVar.h();
            }
        }
        return z10 ? c(iOException) : iOException;
    }

    public final IOException h(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.D) {
                this.D = false;
                if (!this.B && !this.C) {
                    z = true;
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket RealCall() {
        k kVar = this.f4259y;
        recovered.v4.DiDalamnyaXLong.j(kVar);
        byte[] bArr = b8.c.f2346a;
        ArrayList arrayList = kVar.f4274o;
        Iterator it = arrayList.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            }
            if (recovered.v4.DiDalamnyaXLong.c((i) ((Reference) it.next()).get(), this)) {
                break;
            }
            i9++;
        }
        if (i9 == -1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        arrayList.remove(i9);
        this.f4259y = null;
        if (arrayList.isEmpty()) {
            kVar.f4275p = System.nanoTime();
            m mVar = this.f4253s;
            mVar.getClass();
            byte[] bArr2 = b8.c.f2346a;
            boolean z = kVar.f4268i;
            d8.c cVar = mVar.f4279b;
            if (z || mVar.f4282e == 0) {
                kVar.f4268i = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = mVar.f4281d;
                concurrentLinkedQueue.remove(kVar);
                if (concurrentLinkedQueue.isEmpty()) {
                    cVar.a();
                }
                Socket socket = kVar.f4262c;
                recovered.v4.DiDalamnyaXLong.j(socket);
                return socket;
            }
            cVar.c(mVar.f4280c, 0L);
        }
        return null;
    }
}
