package q1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class u implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1.c f7417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7418b;

    public u(int i9, String str) {
        this.f7417a = new k1.c(str);
        this.f7418b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return v4.d.c(this.f7417a.f5765s, uVar.f7417a.f5765s) && this.f7418b == uVar.f7418b;
    }

    public final int hashCode() {
        return (this.f7417a.f5765s.hashCode() * 31) + this.f7418b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.f7417a.f5765s);
        sb.append("', newCursorPosition=");
        return y1.i(sb, this.f7418b, ')');
    }
}
