package u4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f8972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8973b;

    public /* synthetic */ a(IBinder iBinder, String str, int i9) {
        this.f8972a = iBinder;
        this.f8973b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8972a;
    }

    public final Parcel t() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f8973b);
        return parcelObtain;
    }

    public final Parcel u(Parcel parcel, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f8972a.transact(i9, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e9) {
                parcelObtain.recycle();
                throw e9;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    public final Parcel v() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f8973b);
        return parcelObtain;
    }

    public final Parcel w(Parcel parcel, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f8972a.transact(i9, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e9) {
                parcelObtain.recycle();
                throw e9;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    public final void x(Parcel parcel, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f8972a.transact(i9, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
