package w4;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10021s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f10022t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f10023u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f10024v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f10025w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f10026x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ o4 f10027y;

    public n6(e6 e6Var, AtomicReference atomicReference, String str, String str2, boolean z) {
        this.f10021s = 0;
        this.f10025w = atomicReference;
        this.f10022t = null;
        this.f10023u = str;
        this.f10026x = str2;
        this.f10024v = z;
        this.f10027y = e6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [w4.g8] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.internal.measurement.w0] */
    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f10021s;
        q1 q1Var = this.f10027y;
        ?? r8 = this.f10026x;
        Object obj = this.f10025w;
        switch (i9) {
            case 0:
                y6 y6VarR = ((o5) ((e6) q1Var).f7062a).r();
                boolean z = this.f10024v;
                y6VarR.o();
                y6VarR.v();
                y6VarR.y(new d7(y6VarR, (AtomicReference) obj, this.f10023u, (String) r8, y6VarR.K(false), z));
                return;
            default:
                String str = this.f10022t;
                Bundle bundle = new Bundle();
                try {
                    try {
                        i4 i4Var = ((y6) q1Var).f10375d;
                        String str2 = this.f10023u;
                        if (i4Var == null) {
                            ((y6) q1Var).e().f10082f.b(str, str2, "Failed to get user properties; not connected to service");
                        } else {
                            q4.a.v((u7) obj);
                            bundle = g8.A(i4Var.m(str, str2, this.f10024v, (u7) obj));
                            ((y6) q1Var).J();
                        }
                        break;
                    } catch (RemoteException e9) {
                        ((y6) q1Var).e().f10082f.b(str, e9, "Failed to get user properties; remote exception");
                    }
                    return;
                } finally {
                    ((y6) q1Var).n().K((com.google.android.gms.internal.measurement.w0) r8, bundle);
                }
        }
    }

    public n6(y6 y6Var, String str, String str2, u7 u7Var, boolean z, com.google.android.gms.internal.measurement.w0 w0Var) {
        this.f10021s = 1;
        this.f10022t = str;
        this.f10023u = str2;
        this.f10025w = u7Var;
        this.f10024v = z;
        this.f10026x = w0Var;
        this.f10027y = y6Var;
    }
}
