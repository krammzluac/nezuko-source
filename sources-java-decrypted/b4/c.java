package b4;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Binder implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2317a;

    public c(e eVar) {
        this.f2317a = eVar;
        attachInterface(this, "com.bda.controller.IControllerMonitor");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
        if (i9 != 1) {
            if (i9 != 1598968902) {
                return super.onTransact(i9, parcel, parcel2, i10);
            }
            parcel2.writeString("com.bda.controller.IControllerMonitor");
            return true;
        }
        parcel.enforceInterface("com.bda.controller.IControllerMonitor");
        parcel.readInt();
        parcel.readInt();
        parcel.readString();
        this.f2317a.getClass();
        parcel2.writeNoException();
        return true;
    }
}
