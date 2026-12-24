package w;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!v4.d.c(this.f9398a, eVar.f9398a)) {
            return false;
        }
        if (!v4.d.c(this.f9399b, eVar.f9399b)) {
            return false;
        }
        if (v4.d.c(this.f9400c, eVar.f9400c)) {
            return v4.d.c(this.f9401d, eVar.f9401d);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9401d.hashCode() + ((this.f9400c.hashCode() + ((this.f9399b.hashCode() + (this.f9398a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f9398a + ", topEnd = " + this.f9399b + ", bottomEnd = " + this.f9400c + ", bottomStart = " + this.f9401d + ')';
    }
}
