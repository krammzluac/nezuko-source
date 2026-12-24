package y6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Throwable f10887s;

    public f(Throwable th) {
        v4.d.m(th, "exception");
        this.f10887s = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            if (v4.d.c(this.f10887s, ((f) obj).f10887s)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10887s.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f10887s + ')';
    }
}
