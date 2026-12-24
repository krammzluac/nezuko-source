package a4;

import android.os.Parcel;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f309k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new o.b(), new o.b(), new o.b());
    }

    @Override // a4.a
    public final b a() {
        Parcel parcel = this.f303e;
        int iDataPosition = parcel.dataPosition();
        int i9 = this.f308j;
        if (i9 == this.f304f) {
            i9 = this.f305g;
        }
        return new b(parcel, iDataPosition, i9, a2.a.q(new StringBuilder(), this.f306h, "  "), this.f299a, this.f300b, this.f301c);
    }

    @Override // a4.a
    public final boolean e(int i9) {
        while (this.f308j < this.f305g) {
            int i10 = this.f309k;
            if (i10 == i9) {
                return true;
            }
            if (String.valueOf(i10).compareTo(String.valueOf(i9)) > 0) {
                return false;
            }
            int i11 = this.f308j;
            Parcel parcel = this.f303e;
            parcel.setDataPosition(i11);
            int i12 = parcel.readInt();
            this.f309k = parcel.readInt();
            this.f308j += i12;
        }
        return this.f309k == i9;
    }

    @Override // a4.a
    public final void h(int i9) {
        int i10 = this.f307i;
        SparseIntArray sparseIntArray = this.f302d;
        Parcel parcel = this.f303e;
        if (i10 >= 0) {
            int i11 = sparseIntArray.get(i10);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
        this.f307i = i9;
        sparseIntArray.put(i9, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i9);
    }

    public b(Parcel parcel, int i9, int i10, String str, o.b bVar, o.b bVar2, o.b bVar3) {
        super(bVar, bVar2, bVar3);
        this.f302d = new SparseIntArray();
        this.f307i = -1;
        this.f309k = -1;
        this.f303e = parcel;
        this.f304f = i9;
        this.f305g = i10;
        this.f308j = i9;
        this.f306h = str;
    }
}
