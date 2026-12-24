package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f1545b;

    public d(int i9, Method method) {
        this.f1544a = i9;
        this.f1545b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f1544a == dVar.f1544a && this.f1545b.getName().equals(dVar.f1545b.getName());
    }

    public final int hashCode() {
        return this.f1545b.getName().hashCode() + (this.f1544a * 31);
    }
}
