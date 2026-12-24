package i1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y6.a f5144b;

    public a(String str, y6.a aVar) {
        this.f5143a = str;
        this.f5144b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return v4.d.c(this.f5143a, aVar.f5143a) && v4.d.c(this.f5144b, aVar.f5144b);
    }

    public final int hashCode() {
        String str = this.f5143a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        y6.a aVar = this.f5144b;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f5143a + ", action=" + this.f5144b + ')';
    }
}
