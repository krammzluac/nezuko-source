package w4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d8 extends n4.a {
    public static final Parcelable.Creator<d8> CREATOR = new j(4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f9764s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f9765t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f9766u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Long f9767v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f9768w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f9769x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Double f9770y;

    public d8(int i9, String str, long j5, Long l9, Float f9, String str2, String str3, Double d9) {
        this.f9764s = i9;
        this.f9765t = str;
        this.f9766u = j5;
        this.f9767v = l9;
        if (i9 == 1) {
            this.f9770y = f9 != null ? Double.valueOf(f9.doubleValue()) : null;
        } else {
            this.f9770y = d9;
        }
        this.f9768w = str2;
        this.f9769x = str3;
    }

    public final Object b() {
        Long l9 = this.f9767v;
        if (l9 != null) {
            return l9;
        }
        Double d9 = this.f9770y;
        if (d9 != null) {
            return d9;
        }
        String str = this.f9768w;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.U(parcel, 1, 4);
        parcel.writeInt(this.f9764s);
        i8.l.M(parcel, 2, this.f9765t);
        i8.l.U(parcel, 3, 8);
        parcel.writeLong(this.f9766u);
        Long l9 = this.f9767v;
        if (l9 != null) {
            i8.l.U(parcel, 4, 8);
            parcel.writeLong(l9.longValue());
        }
        i8.l.M(parcel, 6, this.f9768w);
        i8.l.M(parcel, 7, this.f9769x);
        Double d9 = this.f9770y;
        if (d9 != null) {
            i8.l.U(parcel, 8, 8);
            parcel.writeDouble(d9.doubleValue());
        }
        i8.l.T(parcel, iQ);
    }

    public d8(String str, String str2, long j5, Object obj) {
        q4.a.r(str);
        this.f9764s = 2;
        this.f9765t = str;
        this.f9766u = j5;
        this.f9769x = str2;
        if (obj == null) {
            this.f9767v = null;
            this.f9770y = null;
            this.f9768w = null;
            return;
        }
        if (obj instanceof Long) {
            this.f9767v = (Long) obj;
            this.f9770y = null;
            this.f9768w = null;
        } else if (obj instanceof String) {
            this.f9767v = null;
            this.f9770y = null;
            this.f9768w = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("User attribute given of un-supported type");
            }
            this.f9767v = null;
            this.f9770y = (Double) obj;
            this.f9768w = null;
        }
    }

    public d8(e8 e8Var) {
        this(e8Var.f9816c, e8Var.f9815b, e8Var.f9817d, e8Var.f9818e);
    }
}
