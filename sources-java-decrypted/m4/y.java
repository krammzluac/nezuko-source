package m4;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.internal.measurement.r0;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f6460h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static y f6461i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6462a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile r0 f6464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o4.a f6465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Executor f6468g;

    public y(Context context, Looper looper) {
        x xVar = new x(this);
        this.f6463b = context.getApplicationContext();
        r0 r0Var = new r0(looper, xVar);
        Looper.getMainLooper();
        this.f6464c = r0Var;
        this.f6465d = o4.a.a();
        this.f6466e = 5000L;
        this.f6467f = 300000L;
        this.f6468g = null;
    }

    public final void a(String str, String str2, r rVar, boolean z) {
        v vVar = new v(str, str2, z);
        synchronized (this.f6462a) {
            try {
                w wVar = (w) this.f6462a.get(vVar);
                if (wVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(vVar.toString()));
                }
                if (!wVar.f6451a.containsKey(rVar)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(vVar.toString()));
                }
                wVar.f6451a.remove(rVar);
                if (wVar.f6451a.isEmpty()) {
                    this.f6464c.sendMessageDelayed(this.f6464c.obtainMessage(0, vVar), this.f6466e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(v vVar, r rVar, String str) {
        boolean z;
        synchronized (this.f6462a) {
            try {
                w wVar = (w) this.f6462a.get(vVar);
                Executor executor = this.f6468g;
                if (wVar == null) {
                    wVar = new w(this, vVar);
                    wVar.f6451a.put(rVar, rVar);
                    wVar.a(str, executor);
                    this.f6462a.put(vVar, wVar);
                } else {
                    this.f6464c.removeMessages(0, vVar);
                    if (wVar.f6451a.containsKey(rVar)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(vVar.toString()));
                    }
                    wVar.f6451a.put(rVar, rVar);
                    int i9 = wVar.f6452b;
                    if (i9 == 1) {
                        rVar.onServiceConnected(wVar.f6456f, wVar.f6454d);
                    } else if (i9 == 2) {
                        wVar.a(str, executor);
                    }
                }
                z = wVar.f6453c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
