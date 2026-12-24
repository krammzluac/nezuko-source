package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1678d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        int i9 = this.f1675a;
        if (i9 != aVar.f1675a) {
            return false;
        }
        if (i9 == 8 && Math.abs(this.f1678d - this.f1676b) == 1 && this.f1678d == aVar.f1676b && this.f1676b == aVar.f1678d) {
            return true;
        }
        if (this.f1678d != aVar.f1678d || this.f1676b != aVar.f1676b) {
            return false;
        }
        Object obj2 = this.f1677c;
        Object obj3 = aVar.f1677c;
        if (obj2 != null) {
            if (!obj2.equals(obj3)) {
                return false;
            }
        } else if (obj3 != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f1675a * 31) + this.f1676b) * 31) + this.f1678d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i9 = this.f1675a;
        if (i9 == 1) {
            str = "add";
        } else if (i9 == 2) {
            str = "rm";
        } else if (i9 != 4) {
            str = i9 != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.f1676b);
        sb.append("c:");
        sb.append(this.f1678d);
        sb.append(",p:");
        sb.append(this.f1677c);
        sb.append("]");
        return sb.toString();
    }
}
