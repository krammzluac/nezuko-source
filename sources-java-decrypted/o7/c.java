package o7;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c implements Iterable, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f6869s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6870t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f6871u;

    public c(int i9, int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i11 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f6869s = i9;
        if (i11 > 0) {
            if (i9 < i10) {
                int i12 = i10 % i11;
                int i13 = i9 % i11;
                int i14 = ((i12 < 0 ? i12 + i11 : i12) - (i13 < 0 ? i13 + i11 : i13)) % i11;
                i10 -= i14 < 0 ? i14 + i11 : i14;
            }
        } else {
            if (i11 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i9 > i10) {
                int i15 = -i11;
                int i16 = i9 % i15;
                int i17 = i10 % i15;
                int i18 = ((i16 < 0 ? i16 + i15 : i16) - (i17 < 0 ? i17 + i15 : i17)) % i15;
                i10 += i18 < 0 ? i18 + i15 : i18;
            }
        }
        this.f6870t = i10;
        this.f6871u = i11;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f6869s != cVar.f6869s || this.f6870t != cVar.f6870t || this.f6871u != cVar.f6871u) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f6869s * 31) + this.f6870t) * 31) + this.f6871u;
    }

    public boolean isEmpty() {
        int i9 = this.f6871u;
        int i10 = this.f6870t;
        int i11 = this.f6869s;
        if (i9 > 0) {
            if (i11 <= i10) {
                return false;
            }
        } else if (i11 >= i10) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d(this.f6869s, this.f6870t, this.f6871u);
    }

    public String toString() {
        StringBuilder sb;
        int i9 = this.f6870t;
        int i10 = this.f6869s;
        int i11 = this.f6871u;
        if (i11 > 0) {
            sb = new StringBuilder();
            sb.append(i10);
            sb.append("..");
            sb.append(i9);
            sb.append(" step ");
            sb.append(i11);
        } else {
            sb = new StringBuilder();
            sb.append(i10);
            sb.append(" downTo ");
            sb.append(i9);
            sb.append(" step ");
            sb.append(-i11);
        }
        return sb.toString();
    }
}
