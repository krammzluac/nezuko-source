package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new androidx.activity.result.a(5);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f1315s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f1316t;

    public c(Parcel parcel) {
        this.f1315s = parcel.createStringArrayList();
        this.f1316t = parcel.createTypedArrayList(b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeStringList(this.f1315s);
        parcel.writeTypedList(this.f1316t);
    }

    public c(ArrayList arrayList, ArrayList arrayList2) {
        this.f1315s = arrayList;
        this.f1316t = arrayList2;
    }
}
