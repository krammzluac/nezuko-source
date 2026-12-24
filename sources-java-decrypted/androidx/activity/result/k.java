package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new a(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final IntentSender f594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Intent f595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f596u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f597v;

    public k(IntentSender intentSender, Intent intent, int i9, int i10) {
        v4.d.m(intentSender, "intentSender");
        this.f594s = intentSender;
        this.f595t = intent;
        this.f596u = i9;
        this.f597v = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        v4.d.m(parcel, "dest");
        parcel.writeParcelable(this.f594s, i9);
        parcel.writeParcelable(this.f595t, i9);
        parcel.writeInt(this.f596u);
        parcel.writeInt(this.f597v);
    }
}
