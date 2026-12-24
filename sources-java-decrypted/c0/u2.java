package c0;

/* JADX INFO: loaded from: classes.dex */
public final class u2 implements s2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f2636s;

    public u2(Object obj) {
        this.f2636s = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u2) {
            return v4.d.c(this.f2636s, ((u2) obj).f2636s);
        }
        return false;
    }

    @Override // c0.s2
    public final Object getValue() {
        return this.f2636s;
    }

    public final int hashCode() {
        Object obj = this.f2636s;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f2636s + ')';
    }
}
