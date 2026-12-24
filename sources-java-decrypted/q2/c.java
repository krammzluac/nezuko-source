package q2;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7430b;

    public c(Rect rect, Rect rect2) {
        this.f7429a = rect;
        this.f7430b = rect2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f7429a, this.f7429a) && b.a(cVar.f7430b, this.f7430b);
    }

    public final int hashCode() {
        Object obj = this.f7429a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f7430b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "Pair{" + this.f7429a + " " + this.f7430b + "}";
    }
}
