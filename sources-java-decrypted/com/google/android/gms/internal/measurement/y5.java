package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class y5 implements a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y5 f3222a = new y5();

    @Override // com.google.android.gms.internal.measurement.a7
    public final boolean a(Class cls) {
        return c6.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.a7
    public final b7 b(Class cls) {
        if (!c6.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (b7) c6.d(cls.asSubclass(c6.class)).g(3);
        } catch (Exception e9) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
        }
    }
}
