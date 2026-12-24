package k3;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends k0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Class f5977m;

    public g0(Class cls) {
        super(true);
        if (!Parcelable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
        }
        try {
            this.f5977m = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e9) {
            throw new RuntimeException(e9);
        }
    }

    @Override // k3.k0
    public final Object a(String str, Bundle bundle) {
        return (Parcelable[]) bundle.get(str);
    }

    @Override // k3.k0
    public final String b() {
        return this.f5977m.getName();
    }

    @Override // k3.k0
    public final Object c(String str) {
        v4.d.m(str, "value");
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    @Override // k3.k0
    public final void d(Bundle bundle, String str, Object obj) {
        Parcelable[] parcelableArr = (Parcelable[]) obj;
        v4.d.m(str, "key");
        this.f5977m.cast(parcelableArr);
        bundle.putParcelableArray(str, parcelableArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !v4.d.c(g0.class, obj.getClass())) {
            return false;
        }
        return v4.d.c(this.f5977m, ((g0) obj).f5977m);
    }

    public final int hashCode() {
        return this.f5977m.hashCode();
    }
}
