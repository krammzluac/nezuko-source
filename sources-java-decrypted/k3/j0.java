package k3;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class j0 extends k0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Class f5983m;

    public j0(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
        if (true ^ cls.isEnum()) {
            this.f5983m = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
    }

    @Override // k3.k0
    public final Object a(String str, Bundle bundle) {
        return (Serializable) bundle.get(str);
    }

    @Override // k3.k0
    public String b() {
        return this.f5983m.getName();
    }

    @Override // k3.k0
    public final void d(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        v4.d.m(str, "key");
        v4.d.m(serializable, "value");
        this.f5983m.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    @Override // k3.k0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Serializable c(String str) {
        v4.d.m(str, "value");
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        return v4.d.c(this.f5983m, ((j0) obj).f5983m);
    }

    public final int hashCode() {
        return this.f5983m.hashCode();
    }

    public j0(Class cls, int i9) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.f5983m = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
    }
}
