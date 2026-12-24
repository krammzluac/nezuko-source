package q1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7420b;

    public v(int i9, int i10) {
        this.f7419a = i9;
        this.f7420b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f7419a == vVar.f7419a && this.f7420b == vVar.f7420b;
    }

    public final int hashCode() {
        return (this.f7419a * 31) + this.f7420b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.f7419a);
        sb.append(", end=");
        return y1.i(sb, this.f7420b, ')');
    }
}
