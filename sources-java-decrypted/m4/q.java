package m4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class q extends u4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f6436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6437b;

    public q(c cVar, int i9) {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        this.f6436a = cVar;
        this.f6437b = i9;
    }

    @Override // u4.b
    public final boolean t(int i9, Parcel parcel, Parcel parcel2) {
        if (i9 == 1) {
            int i10 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) u4.c.a(parcel, Bundle.CREATOR);
            u4.c.b(parcel);
            q4.a.w(this.f6436a, "onPostInitComplete can be called only once per call to getRemoteService");
            c cVar = this.f6436a;
            cVar.getClass();
            s sVar = new s(cVar, i10, strongBinder, bundle);
            p pVar = cVar.f6388e;
            pVar.sendMessage(pVar.obtainMessage(1, this.f6437b, -1, sVar));
            this.f6436a = null;
        } else if (i9 == 2) {
            parcel.readInt();
            u4.c.b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i9 != 3) {
                return false;
            }
            int i11 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            u uVar = (u) u4.c.a(parcel, u.CREATOR);
            u4.c.b(parcel);
            q4.a.w(this.f6436a, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            q4.a.v(uVar);
            Bundle bundle2 = uVar.f6443s;
            q4.a.w(this.f6436a, "onPostInitComplete can be called only once per call to getRemoteService");
            c cVar2 = this.f6436a;
            cVar2.getClass();
            s sVar2 = new s(cVar2, i11, strongBinder2, bundle2);
            p pVar2 = cVar2.f6388e;
            pVar2.sendMessage(pVar2.obtainMessage(1, this.f6437b, -1, sVar2));
            this.f6436a = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
