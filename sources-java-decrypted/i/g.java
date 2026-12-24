package i;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.a1;
import com.google.android.gms.internal.measurement.w0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.concurrent.atomic.AtomicReference;
import r2.o1;
import w4.g8;
import w4.i4;
import w4.u7;
import w4.y6;
import w4.y7;
import w4.z7;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5042s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f5043t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f5044u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f5045v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f5046w;

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, Object obj4, int i9) {
        this.f5042s = i9;
        this.f5046w = obj;
        this.f5043t = obj2;
        this.f5044u = obj3;
        this.f5045v = obj4;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0091 -> B:66:0x009c). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        byte[] bArrI = null;
        switch (this.f5042s) {
            case 0:
                h hVar = (h) this.f5043t;
                if (hVar != null) {
                    d.g0 g0Var = (d.g0) this.f5046w;
                    ((i) g0Var.f3661t).S = true;
                    hVar.f5048b.c(false);
                    ((i) g0Var.f3661t).S = false;
                }
                MenuItem menuItem = (MenuItem) this.f5044u;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((o) this.f5045v).q(menuItem, null, 4);
                    return;
                }
                return;
            case 1:
                a1 a1Var = (a1) this.f5043t;
                View view = (View) this.f5044u;
                Rect rect = (Rect) this.f5045v;
                a1Var.getClass();
                a1.g(view, rect);
                return;
            case 2:
                y6 y6VarR = ((AppMeasurementDynamiteService) this.f5046w).f3252a.r();
                w0 w0Var = (w0) this.f5043t;
                w4.w wVar = (w4.w) this.f5044u;
                String str = (String) this.f5045v;
                y6VarR.o();
                y6VarR.v();
                g8 g8VarN = y6VarR.n();
                k4.d dVar = k4.d.f6083b;
                Context contextB = g8VarN.b();
                dVar.getClass();
                if (k4.d.a(contextB, 12451000) == 0) {
                    y6VarR.y(new g(y6VarR, wVar, str, w0Var, 5));
                    return;
                } else {
                    y6VarR.e().f10085i.d("Not bundling data. Service unavailable or out of date");
                    y6VarR.n().N(w0Var, new byte[0]);
                    return;
                }
            case 3:
                y6 y6VarR2 = ((AppMeasurementDynamiteService) this.f5046w).f3252a.r();
                w0 w0Var2 = (w0) this.f5043t;
                String str2 = (String) this.f5044u;
                String str3 = (String) this.f5045v;
                y6VarR2.o();
                y6VarR2.v();
                y6VarR2.y(new o1(y6VarR2, str2, str3, y6VarR2.K(false), w0Var2, 2));
                return;
            case 4:
                synchronized (((AtomicReference) this.f5043t)) {
                    try {
                        try {
                            Object obj = this.f5046w;
                            i4 i4Var = ((y6) obj).f10375d;
                            if (i4Var == null) {
                                ((y6) obj).e().f10082f.d("Failed to get trigger URIs; not connected to service");
                                ((AtomicReference) this.f5043t).notify();
                            } else {
                                q4.a.v((u7) this.f5044u);
                                ((AtomicReference) this.f5043t).set(i4Var.b((Bundle) this.f5045v, (u7) this.f5044u));
                                ((y6) this.f5046w).J();
                                atomicReference = (AtomicReference) this.f5043t;
                                atomicReference.notify();
                            }
                        } catch (RemoteException e9) {
                            ((y6) this.f5046w).e().f10082f.c(e9, "Failed to get trigger URIs; remote exception");
                            atomicReference = (AtomicReference) this.f5043t;
                        }
                    } catch (Throwable th) {
                        ((AtomicReference) this.f5043t).notify();
                        throw th;
                    }
                }
                return;
            case 5:
                Object obj2 = this.f5045v;
                Object obj3 = this.f5046w;
                try {
                    try {
                        i4 i4Var2 = ((y6) obj3).f10375d;
                        if (i4Var2 == null) {
                            ((y6) obj3).e().f10082f.d("Discarding data. Failed to send event to service to bundle");
                            g8 g8VarN2 = ((y6) obj3).n();
                            w0 w0Var3 = (w0) obj2;
                            g8VarN2.N(w0Var3, null);
                            obj2 = w0Var3;
                            obj3 = g8VarN2;
                        } else {
                            bArrI = i4Var2.i((w4.w) this.f5043t, (String) this.f5044u);
                            ((y6) obj3).J();
                            g8 g8VarN3 = ((y6) obj3).n();
                            w0 w0Var4 = (w0) obj2;
                            g8VarN3.N(w0Var4, bArrI);
                            obj2 = w0Var4;
                            obj3 = g8VarN3;
                        }
                    } catch (RemoteException e10) {
                        ((y6) obj3).e().f10082f.c(e10, "Failed to send event to the service to bundle");
                        g8 g8VarN4 = ((y6) obj3).n();
                        w0 w0Var5 = (w0) obj2;
                        g8VarN4.N(w0Var5, bArrI);
                        obj2 = w0Var5;
                        obj3 = g8VarN4;
                    }
                    return;
                } catch (Throwable th2) {
                    ((y6) obj3).n().N((w0) obj2, bArrI);
                    throw th2;
                }
            default:
                z7 z7Var = (z7) this.f5046w;
                g8 g8VarV = z7Var.f10424s.V();
                String str4 = (String) this.f5043t;
                String str5 = (String) this.f5044u;
                Bundle bundle = (Bundle) this.f5045v;
                ((p4.b) z7Var.f10424s.g()).getClass();
                w4.w wVarD = g8VarV.D(str5, bundle, "auto", System.currentTimeMillis(), false);
                y7 y7Var = z7Var.f10424s;
                q4.a.v(wVarD);
                y7Var.u(wVarD, str4);
                return;
        }
    }
}
