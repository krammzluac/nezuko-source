package r2;

import android.animation.ValueAnimator;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.internal.measurement.r4;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import w4.e6;
import w4.g8;
import w4.i4;
import w4.o5;
import w4.s6;
import w4.u7;
import w4.y6;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7874s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7875t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7876u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f7877v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f7878w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f7879x;

    public /* synthetic */ o1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i9) {
        this.f7874s = i9;
        this.f7879x = obj;
        this.f7875t = obj2;
        this.f7876u = obj3;
        this.f7877v = obj4;
        this.f7878w = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f7876u;
        int i9 = this.f7874s;
        Object obj2 = this.f7879x;
        Object obj3 = this.f7878w;
        Object obj4 = this.f7875t;
        Object obj5 = this.f7877v;
        switch (i9) {
            case 0:
                q1.h((View) obj4, (r4) obj5);
                ((ValueAnimator) obj3).start();
                return;
            case 1:
                y6 y6VarR = ((o5) ((e6) obj2).f7062a).r();
                y6VarR.o();
                y6VarR.v();
                y6VarR.y(new s6(y6VarR, (AtomicReference) obj4, (String) obj5, (String) obj3, y6VarR.K(false)));
                return;
            default:
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        i4 i4Var = ((y6) obj2).f10375d;
                        if (i4Var == null) {
                            ((y6) obj2).e().f10082f.b((String) obj4, (String) obj, "Failed to get conditional properties; not connected to service");
                        } else {
                            q4.a.v((u7) obj5);
                            arrayList = g8.j0(i4Var.f((String) obj4, (String) obj, (u7) obj5));
                            ((y6) obj2).J();
                        }
                        break;
                    } catch (RemoteException e9) {
                        ((y6) obj2).e().f10082f.e("Failed to get conditional properties; remote exception", (String) obj4, (String) obj, e9);
                        break;
                    }
                    return;
                } finally {
                    ((y6) obj2).n().L((com.google.android.gms.internal.measurement.w0) obj3, arrayList);
                }
        }
    }

    public o1(e6 e6Var, AtomicReference atomicReference, String str, String str2) {
        this.f7874s = 1;
        this.f7875t = atomicReference;
        this.f7876u = null;
        this.f7877v = str;
        this.f7878w = str2;
        this.f7879x = e6Var;
    }
}
