package k3;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new androidx.activity.result.a(9);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f6003s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6004t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Bundle f6005u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Bundle f6006v;

    public l(Parcel parcel) {
        v4.d.m(parcel, "inParcel");
        String string = parcel.readString();
        v4.d.j(string);
        this.f6003s = string;
        this.f6004t = parcel.readInt();
        this.f6005u = parcel.readBundle(l.class.getClassLoader());
        Bundle bundle = parcel.readBundle(l.class.getClassLoader());
        v4.d.j(bundle);
        this.f6006v = bundle;
    }

    public final k a(Context context, w wVar, androidx.lifecycle.o oVar, r rVar) {
        v4.d.m(context, "context");
        v4.d.m(oVar, "hostLifecycleState");
        Bundle bundle = this.f6005u;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        Bundle bundle3 = this.f6006v;
        String str = this.f6003s;
        v4.d.m(str, "id");
        return new k(context, wVar, bundle2, oVar, rVar, str, bundle3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        v4.d.m(parcel, "parcel");
        parcel.writeString(this.f6003s);
        parcel.writeInt(this.f6004t);
        parcel.writeBundle(this.f6005u);
        parcel.writeBundle(this.f6006v);
    }

    public l(k kVar) {
        v4.d.m(kVar, "entry");
        this.f6003s = kVar.f5989x;
        this.f6004t = kVar.f5985t.z;
        this.f6005u = kVar.f5986u;
        Bundle bundle = new Bundle();
        this.f6006v = bundle;
        kVar.A.c(bundle);
    }
}
