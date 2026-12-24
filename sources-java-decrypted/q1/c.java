package q1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1.c f7378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7379b;

    public c(int i9, String str) {
        this.f7378a = new k1.c(str);
        this.f7379b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return v4.d.c(this.f7378a.f5765s, cVar.f7378a.f5765s) && this.f7379b == cVar.f7379b;
    }

    public final int hashCode() {
        return (this.f7378a.f5765s.hashCode() * 31) + this.f7379b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.f7378a.f5765s);
        sb.append("', newCursorPosition=");
        return y1.i(sb, this.f7379b, ')');
    }
}
