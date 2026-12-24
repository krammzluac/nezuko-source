package k3;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends k0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Class f5978m;

    public h0(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.f5978m = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
    }

    @Override // k3.k0
    public final Object a(String str, Bundle bundle) {
        return bundle.get(str);
    }

    @Override // k3.k0
    public final String b() {
        return this.f5978m.getName();
    }

    @Override // k3.k0
    public final Object c(String str) {
        v4.d.m(str, "value");
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    @Override // k3.k0
    public final void d(Bundle bundle, String str, Object obj) {
        v4.d.m(str, "key");
        this.f5978m.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !v4.d.c(h0.class, obj.getClass())) {
            return false;
        }
        return v4.d.c(this.f5978m, ((h0) obj).f5978m);
    }

    public final int hashCode() {
        return this.f5978m.hashCode();
    }
}
