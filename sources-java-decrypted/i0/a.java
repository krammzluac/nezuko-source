package i0;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5141a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f5141a == ((a) obj).f5141a;
    }

    public final int hashCode() {
        return this.f5141a;
    }

    public final String toString() {
        return y1.i(new StringBuilder("DeltaCounter(count="), this.f5141a, ')');
    }
}
