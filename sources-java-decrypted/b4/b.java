package b4;

import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Binder implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2316a;

    public b(e eVar) {
        this.f2316a = eVar;
        attachInterface(this, "com.bda.controller.IControllerListener");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
        j jVarCreateFromParcel;
        e eVar = this.f2316a;
        if (i9 == 1) {
            parcel.enforceInterface("com.bda.controller.IControllerListener");
            jVarCreateFromParcel = parcel.readInt() != 0 ? j.CREATOR.createFromParcel(parcel) : null;
            if (jVarCreateFromParcel.f2315t == 1 && eVar.f2328i != null) {
                j.j jVar = new j.j(eVar, 6, jVarCreateFromParcel);
                Handler handler = eVar.f2327h;
                if (handler != null) {
                    handler.post(jVar);
                } else {
                    jVar.run();
                }
            }
            parcel2.writeNoException();
            return true;
        }
        if (i9 == 2) {
            parcel.enforceInterface("com.bda.controller.IControllerListener");
            jVarCreateFromParcel = parcel.readInt() != 0 ? k.CREATOR.createFromParcel(parcel) : null;
            if (jVarCreateFromParcel.f2315t == 1 && eVar.f2328i != null) {
                j.j jVar2 = new j.j(eVar, 7, jVarCreateFromParcel);
                Handler handler2 = eVar.f2327h;
                if (handler2 != null) {
                    handler2.post(jVar2);
                } else {
                    jVar2.run();
                }
            }
            parcel2.writeNoException();
            return true;
        }
        if (i9 != 3) {
            if (i9 != 1598968902) {
                return super.onTransact(i9, parcel, parcel2, i10);
            }
            parcel2.writeString("com.bda.controller.IControllerListener");
            return true;
        }
        parcel.enforceInterface("com.bda.controller.IControllerListener");
        jVarCreateFromParcel = parcel.readInt() != 0 ? l.CREATOR.createFromParcel(parcel) : null;
        if (jVarCreateFromParcel.f2315t == 1 && eVar.f2328i != null) {
            j.j jVar3 = new j.j(eVar, 8, jVarCreateFromParcel);
            Handler handler3 = eVar.f2327h;
            if (handler3 != null) {
                handler3.post(jVar3);
            } else {
                jVar3.run();
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
