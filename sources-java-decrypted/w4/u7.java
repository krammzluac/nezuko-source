package w4;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u7 extends n4.a {
    public static final Parcelable.Creator<u7> CREATOR = new j(5);
    public final boolean A;
    public final long B;
    public final String C;
    public final long D;
    public final long E;
    public final int F;
    public final boolean G;
    public final boolean H;
    public final String I;
    public final Boolean J;
    public final long K;
    public final List L;
    public final String M;
    public final String N;
    public final String O;
    public final String P;
    public final boolean Q;
    public final long R;
    public final int S;
    public final String T;
    public final int U;
    public final long V;
    public final String W;
    public final String X;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f10216s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f10217t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f10218u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f10219v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f10220w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f10221x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f10222y;
    public final boolean z;

    public u7(String str, String str2, String str3, long j5, String str4, long j9, long j10, String str5, boolean z, boolean z8, String str6, long j11, int i9, boolean z9, boolean z10, String str7, Boolean bool, long j12, List list, String str8, String str9, String str10, boolean z11, long j13, int i10, String str11, int i11, long j14, String str12, String str13) {
        q4.a.r(str);
        this.f10216s = str;
        this.f10217t = TextUtils.isEmpty(str2) ? null : str2;
        this.f10218u = str3;
        this.B = j5;
        this.f10219v = str4;
        this.f10220w = j9;
        this.f10221x = j10;
        this.f10222y = str5;
        this.z = z;
        this.A = z8;
        this.C = str6;
        this.D = 0L;
        this.E = j11;
        this.F = i9;
        this.G = z9;
        this.H = z10;
        this.I = str7;
        this.J = bool;
        this.K = j12;
        this.L = list;
        this.M = null;
        this.N = str8;
        this.O = str9;
        this.P = str10;
        this.Q = z11;
        this.R = j13;
        this.S = i10;
        this.T = str11;
        this.U = i11;
        this.V = j14;
        this.W = str12;
        this.X = str13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.M(parcel, 2, this.f10216s);
        i8.l.M(parcel, 3, this.f10217t);
        i8.l.M(parcel, 4, this.f10218u);
        i8.l.M(parcel, 5, this.f10219v);
        i8.l.U(parcel, 6, 8);
        parcel.writeLong(this.f10220w);
        i8.l.U(parcel, 7, 8);
        parcel.writeLong(this.f10221x);
        i8.l.M(parcel, 8, this.f10222y);
        i8.l.U(parcel, 9, 4);
        parcel.writeInt(this.z ? 1 : 0);
        i8.l.U(parcel, 10, 4);
        parcel.writeInt(this.A ? 1 : 0);
        i8.l.U(parcel, 11, 8);
        parcel.writeLong(this.B);
        i8.l.M(parcel, 12, this.C);
        i8.l.U(parcel, 13, 8);
        parcel.writeLong(this.D);
        i8.l.U(parcel, 14, 8);
        parcel.writeLong(this.E);
        i8.l.U(parcel, 15, 4);
        parcel.writeInt(this.F);
        i8.l.U(parcel, 16, 4);
        parcel.writeInt(this.G ? 1 : 0);
        i8.l.U(parcel, 18, 4);
        parcel.writeInt(this.H ? 1 : 0);
        i8.l.M(parcel, 19, this.I);
        Boolean bool = this.J;
        if (bool != null) {
            i8.l.U(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        i8.l.U(parcel, 22, 8);
        parcel.writeLong(this.K);
        List<String> list = this.L;
        if (list != null) {
            int iQ2 = i8.l.Q(parcel, 23);
            parcel.writeStringList(list);
            i8.l.T(parcel, iQ2);
        }
        i8.l.M(parcel, 24, this.M);
        i8.l.M(parcel, 25, this.N);
        i8.l.M(parcel, 26, this.O);
        i8.l.M(parcel, 27, this.P);
        i8.l.U(parcel, 28, 4);
        parcel.writeInt(this.Q ? 1 : 0);
        i8.l.U(parcel, 29, 8);
        parcel.writeLong(this.R);
        i8.l.U(parcel, 30, 4);
        parcel.writeInt(this.S);
        i8.l.M(parcel, 31, this.T);
        i8.l.U(parcel, 32, 4);
        parcel.writeInt(this.U);
        i8.l.U(parcel, 34, 8);
        parcel.writeLong(this.V);
        i8.l.M(parcel, 35, this.W);
        i8.l.M(parcel, 36, this.X);
        i8.l.T(parcel, iQ);
    }

    public u7(String str, String str2, String str3, String str4, long j5, long j9, String str5, boolean z, boolean z8, long j10, String str6, long j11, long j12, int i9, boolean z9, boolean z10, String str7, Boolean bool, long j13, ArrayList arrayList, String str8, String str9, String str10, String str11, boolean z11, long j14, int i10, String str12, int i11, long j15, String str13, String str14) {
        this.f10216s = str;
        this.f10217t = str2;
        this.f10218u = str3;
        this.B = j10;
        this.f10219v = str4;
        this.f10220w = j5;
        this.f10221x = j9;
        this.f10222y = str5;
        this.z = z;
        this.A = z8;
        this.C = str6;
        this.D = j11;
        this.E = j12;
        this.F = i9;
        this.G = z9;
        this.H = z10;
        this.I = str7;
        this.J = bool;
        this.K = j13;
        this.L = arrayList;
        this.M = str8;
        this.N = str9;
        this.O = str10;
        this.P = str11;
        this.Q = z11;
        this.R = j14;
        this.S = i10;
        this.T = str12;
        this.U = i11;
        this.V = j15;
        this.W = str13;
        this.X = str14;
    }
}
