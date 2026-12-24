package k4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c extends n4.a {
    public static final Parcelable.Creator<c> CREATOR = new androidx.activity.result.a(25);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f6079s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6080t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f6081u;

    public c(int i9, long j5, String str) {
        this.f6079s = str;
        this.f6080t = i9;
        this.f6081u = j5;
    }

    public final long b() {
        long j5 = this.f6081u;
        return j5 == -1 ? this.f6080t : j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            String str = this.f6079s;
            if (((str != null && str.equals(cVar.f6079s)) || (str == null && cVar.f6079s == null)) && b() == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6079s, Long.valueOf(b())});
    }

    public final String toString() {
        g4.b bVar = new g4.b(this);
        bVar.c(this.f6079s, "name");
        bVar.c(Long.valueOf(b()), "version");
        return bVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.M(parcel, 1, this.f6079s);
        i8.l.U(parcel, 2, 4);
        parcel.writeInt(this.f6080t);
        long jB = b();
        i8.l.U(parcel, 3, 8);
        parcel.writeLong(jB);
        i8.l.T(parcel, iQ);
    }
}
