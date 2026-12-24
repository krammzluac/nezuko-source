package a5;

import android.os.Parcel;
import android.os.Parcelable;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public final class b extends y2.b {
    public static final Parcelable.Creator<b> CREATOR = new i3(6);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f312u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f313v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f314w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f315x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f316y;

    public b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f312u = parcel.readByte() != 0;
        this.f313v = parcel.readByte() != 0;
        this.f314w = parcel.readInt();
        this.f315x = parcel.readFloat();
        this.f316y = parcel.readByte() != 0;
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        parcel.writeByte(this.f312u ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f313v ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f314w);
        parcel.writeFloat(this.f315x);
        parcel.writeByte(this.f316y ? (byte) 1 : (byte) 0);
    }
}
