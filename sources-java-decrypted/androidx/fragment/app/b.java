package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new androidx.activity.result.a(4);
    public final CharSequence A;
    public final int B;
    public final CharSequence C;
    public final ArrayList D;
    public final ArrayList E;
    public final boolean F;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f1302s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f1303t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f1304u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int[] f1305v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f1306w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f1307x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f1308y;
    public final int z;

    public b(Parcel parcel) {
        this.f1302s = parcel.createIntArray();
        this.f1303t = parcel.createStringArrayList();
        this.f1304u = parcel.createIntArray();
        this.f1305v = parcel.createIntArray();
        this.f1306w = parcel.readInt();
        this.f1307x = parcel.readString();
        this.f1308y = parcel.readInt();
        this.z = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.A = (CharSequence) creator.createFromParcel(parcel);
        this.B = parcel.readInt();
        this.C = (CharSequence) creator.createFromParcel(parcel);
        this.D = parcel.createStringArrayList();
        this.E = parcel.createStringArrayList();
        this.F = parcel.readInt() != 0;
    }

    public final void a(a aVar) {
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f1302s;
            boolean z = true;
            if (i9 >= iArr.length) {
                aVar.f1285f = this.f1306w;
                aVar.f1288i = this.f1307x;
                aVar.f1286g = true;
                aVar.f1289j = this.z;
                aVar.f1290k = this.A;
                aVar.f1291l = this.B;
                aVar.f1292m = this.C;
                aVar.f1293n = this.D;
                aVar.f1294o = this.E;
                aVar.f1295p = this.F;
                return;
            }
            s0 s0Var = new s0();
            int i11 = i9 + 1;
            s0Var.f1473a = iArr[i9];
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i10 + " base fragment #" + iArr[i11]);
            }
            s0Var.f1480h = androidx.lifecycle.o.values()[this.f1304u[i10]];
            s0Var.f1481i = androidx.lifecycle.o.values()[this.f1305v[i10]];
            int i12 = i9 + 2;
            if (iArr[i11] == 0) {
                z = false;
            }
            s0Var.f1475c = z;
            int i13 = iArr[i12];
            s0Var.f1476d = i13;
            int i14 = iArr[i9 + 3];
            s0Var.f1477e = i14;
            int i15 = i9 + 5;
            int i16 = iArr[i9 + 4];
            s0Var.f1478f = i16;
            i9 += 6;
            int i17 = iArr[i15];
            s0Var.f1479g = i17;
            aVar.f1281b = i13;
            aVar.f1282c = i14;
            aVar.f1283d = i16;
            aVar.f1284e = i17;
            aVar.b(s0Var);
            i10++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeIntArray(this.f1302s);
        parcel.writeStringList(this.f1303t);
        parcel.writeIntArray(this.f1304u);
        parcel.writeIntArray(this.f1305v);
        parcel.writeInt(this.f1306w);
        parcel.writeString(this.f1307x);
        parcel.writeInt(this.f1308y);
        parcel.writeInt(this.z);
        TextUtils.writeToParcel(this.A, parcel, 0);
        parcel.writeInt(this.B);
        TextUtils.writeToParcel(this.C, parcel, 0);
        parcel.writeStringList(this.D);
        parcel.writeStringList(this.E);
        parcel.writeInt(this.F ? 1 : 0);
    }

    public b(a aVar) {
        int size = aVar.f1280a.size();
        this.f1302s = new int[size * 6];
        if (!aVar.f1286g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1303t = new ArrayList(size);
        this.f1304u = new int[size];
        this.f1305v = new int[size];
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            s0 s0Var = (s0) aVar.f1280a.get(i10);
            int i11 = i9 + 1;
            this.f1302s[i9] = s0Var.f1473a;
            ArrayList arrayList = this.f1303t;
            r rVar = s0Var.f1474b;
            arrayList.add(rVar != null ? rVar.f1463w : null);
            int[] iArr = this.f1302s;
            iArr[i11] = s0Var.f1475c ? 1 : 0;
            iArr[i9 + 2] = s0Var.f1476d;
            iArr[i9 + 3] = s0Var.f1477e;
            int i12 = i9 + 5;
            iArr[i9 + 4] = s0Var.f1478f;
            i9 += 6;
            iArr[i12] = s0Var.f1479g;
            this.f1304u[i10] = s0Var.f1480h.ordinal();
            this.f1305v[i10] = s0Var.f1481i.ordinal();
        }
        this.f1306w = aVar.f1285f;
        this.f1307x = aVar.f1288i;
        this.f1308y = aVar.f1298s;
        this.z = aVar.f1289j;
        this.A = aVar.f1290k;
        this.B = aVar.f1291l;
        this.C = aVar.f1292m;
        this.D = aVar.f1293n;
        this.E = aVar.f1294o;
        this.F = aVar.f1295p;
    }
}
