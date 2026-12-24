package k3;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends k0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Class f5980m;

    public i0(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
        try {
            this.f5980m = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e9) {
            throw new RuntimeException(e9);
        }
    }

    @Override // k3.k0
    public final Object a(String str, Bundle bundle) {
        return (Serializable[]) bundle.get(str);
    }

    @Override // k3.k0
    public final String b() {
        return this.f5980m.getName();
    }

    @Override // k3.k0
    public final Object c(String str) {
        v4.d.m(str, "value");
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Serializable, java.io.Serializable[], java.lang.Object] */
    @Override // k3.k0
    public final void d(Bundle bundle, String str, Object obj) {
        ?? r8 = (Serializable[]) obj;
        v4.d.m(str, "key");
        this.f5980m.cast(r8);
        bundle.putSerializable(str, r8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !v4.d.c(i0.class, obj.getClass())) {
            return false;
        }
        return v4.d.c(this.f5980m, ((i0) obj).f5980m);
    }

    public final int hashCode() {
        return this.f5980m.hashCode();
    }
}
