package q1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class t implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7416b;

    public t(int i9, int i10) {
        this.f7415a = i9;
        this.f7416b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f7415a == tVar.f7415a && this.f7416b == tVar.f7416b;
    }

    public final int hashCode() {
        return (this.f7415a * 31) + this.f7416b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.f7415a);
        sb.append(", end=");
        return y1.i(sb, this.f7416b, ')');
    }
}
