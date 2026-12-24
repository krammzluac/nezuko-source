package y;

import r.y1;
import s0.r;
import y6.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10691b;

    public c(long j5, long j9) {
        this.f10690a = j5;
        this.f10691b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return r.c(this.f10690a, cVar.f10690a) && r.c(this.f10691b, cVar.f10691b);
    }

    public final int hashCode() {
        int i9 = r.f8403h;
        return j.a(this.f10691b) + (j.a(this.f10690a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        y1.n(this.f10690a, sb, ", selectionBackgroundColor=");
        sb.append((Object) r.i(this.f10691b));
        sb.append(')');
        return sb.toString();
    }
}
