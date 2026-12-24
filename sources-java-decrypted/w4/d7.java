package w4;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class d7 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9757s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f9758t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f9759u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ String f9760v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ u7 f9761w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ boolean f9762x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ y6 f9763y;

    public d7(y6 y6Var, AtomicReference atomicReference, String str, String str2, u7 u7Var, boolean z) {
        this.f9757s = atomicReference;
        this.f9759u = str;
        this.f9760v = str2;
        this.f9761w = u7Var;
        this.f9762x = z;
        this.f9763y = y6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        List listO;
        synchronized (this.f9757s) {
            try {
                try {
                    y6 y6Var = this.f9763y;
                    i4 i4Var = y6Var.f10375d;
                    if (i4Var == null) {
                        y6Var.e().f10082f.e("(legacy) Failed to get user properties; not connected to service", p4.u(this.f9758t), this.f9759u, this.f9760v);
                        this.f9757s.set(Collections.emptyList());
                        this.f9757s.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(this.f9758t)) {
                        q4.a.v(this.f9761w);
                        atomicReference2 = this.f9757s;
                        listO = i4Var.m(this.f9759u, this.f9760v, this.f9762x, this.f9761w);
                    } else {
                        atomicReference2 = this.f9757s;
                        listO = i4Var.o(this.f9758t, this.f9759u, this.f9760v, this.f9762x);
                    }
                    atomicReference2.set(listO);
                    this.f9763y.J();
                    atomicReference = this.f9757s;
                    atomicReference.notify();
                } catch (RemoteException e9) {
                    this.f9763y.e().f10082f.e("(legacy) Failed to get user properties; remote exception", p4.u(this.f9758t), this.f9759u, e9);
                    this.f9757s.set(Collections.emptyList());
                    atomicReference = this.f9757s;
                }
            } catch (Throwable th) {
                this.f9757s.notify();
                throw th;
            }
        }
    }
}
