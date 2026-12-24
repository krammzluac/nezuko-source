package m4;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.r0;
import w4.f7;
import w4.g7;
import w4.y6;

/* JADX INFO: loaded from: classes.dex */
public final class p extends r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f6435a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(c cVar, Looper looper) {
        super(looper, 0);
        this.f6435a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0176  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        int i9 = 1;
        if (this.f6435a.f6403t.get() != message.arg1) {
            int i10 = message.what;
            if (i10 == 2 || i10 == 1 || i10 == 7) {
                i iVar = (i) message.obj;
                iVar.getClass();
                iVar.e();
                return;
            }
            return;
        }
        int i11 = message.what;
        if (i11 != 1 && i11 != 7) {
            if (i11 == 4) {
                this.f6435a.getClass();
            } else if (i11 == 5) {
            }
            if (!this.f6435a.d()) {
                i iVar2 = (i) message.obj;
                iVar2.getClass();
                iVar2.e();
                return;
            }
        } else if (!this.f6435a.d()) {
            i iVar3 = (i) message.obj;
            iVar3.getClass();
            iVar3.e();
            return;
        }
        int i12 = message.what;
        if (i12 == 4) {
            c cVar = this.f6435a;
            cVar.f6401r = new k4.b(message.arg2);
            if (!cVar.f6402s && !TextUtils.isEmpty("com.google.android.gms.measurement.internal.IMeasurementService") && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName("com.google.android.gms.measurement.internal.IMeasurementService");
                    c cVar2 = this.f6435a;
                    if (!cVar2.f6402s) {
                        cVar2.g(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            c cVar3 = this.f6435a;
            k4.b bVar = cVar3.f6401r;
            if (bVar == null) {
                bVar = new k4.b(8);
            }
            cVar3.f6392i.i(bVar);
            this.f6435a.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i12 == 5) {
            c cVar4 = this.f6435a;
            k4.b bVar2 = cVar4.f6401r;
            if (bVar2 == null) {
                bVar2 = new k4.b(8);
            }
            cVar4.f6392i.i(bVar2);
            this.f6435a.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i12 == 3) {
            Object obj2 = message.obj;
            this.f6435a.f6392i.i(new k4.b(message.arg2, obj2 instanceof PendingIntent ? (PendingIntent) obj2 : null));
            this.f6435a.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i12 == 6) {
            this.f6435a.g(5, null);
            b bVar3 = this.f6435a.f6397n;
            if (bVar3 != null) {
                f7 f7Var = (f7) bVar3;
                q4.a.p("MeasurementServiceConnection.onConnectionSuspended");
                y6 y6Var = f7Var.f9833c;
                y6Var.e().f10089m.d("Service connection suspended");
                y6Var.f().x(new g7(f7Var, i9));
            }
            this.f6435a.getClass();
            System.currentTimeMillis();
            c.f(this.f6435a, 5, 1, null);
            return;
        }
        if (i12 == 2 && !this.f6435a.c()) {
            i iVar4 = (i) message.obj;
            iVar4.getClass();
            iVar4.e();
            return;
        }
        int i13 = message.what;
        if (i13 != 2 && i13 != 1 && i13 != 7) {
            Log.wtf("GmsClient", a2.a.k("Don't know how to handle message: ", i13), new Exception());
            return;
        }
        i iVar5 = (i) message.obj;
        synchronized (iVar5) {
            try {
                obj = iVar5.f6424a;
                if (iVar5.f6425b) {
                    Log.w("GmsClient", "Callback proxy " + iVar5.toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            iVar5.a();
        }
        synchronized (iVar5) {
            iVar5.f6425b = true;
        }
        iVar5.e();
    }
}
