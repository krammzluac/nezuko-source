package b4;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f2329a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2329a;
    }

    public final int t() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bda.controller.IControllerService");
            parcelObtain.writeInt(1);
            parcelObtain.writeInt(4);
            this.f2329a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final void u(b bVar, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bda.controller.IControllerService");
            if (bVar == null) {
                bVar = null;
            }
            parcelObtain.writeStrongBinder(bVar);
            parcelObtain.writeInt(i9);
            this.f2329a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final void v(b bVar, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bda.controller.IControllerService");
            if (bVar == null) {
                bVar = null;
            }
            parcelObtain.writeStrongBinder(bVar);
            parcelObtain.writeInt(i9);
            this.f2329a.transact(10, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final void w(int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bda.controller.IControllerService");
            parcelObtain.writeInt(1);
            parcelObtain.writeInt(i9);
            this.f2329a.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final void x(b bVar, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bda.controller.IControllerService");
            if (bVar == null) {
                bVar = null;
            }
            parcelObtain.writeStrongBinder(bVar);
            parcelObtain.writeInt(i9);
            this.f2329a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final void y(c cVar, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bda.controller.IControllerService");
            if (cVar == null) {
                cVar = null;
            }
            parcelObtain.writeStrongBinder(cVar);
            parcelObtain.writeInt(i9);
            this.f2329a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
