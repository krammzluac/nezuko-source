package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class v6 implements a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a7[] f3185a;

    @Override // com.google.android.gms.internal.measurement.a7
    public final boolean a(Class cls) {
        for (a7 a7Var : this.f3185a) {
            if (a7Var.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.a7
    public final b7 b(Class cls) {
        for (a7 a7Var : this.f3185a) {
            if (a7Var.a(cls)) {
                return a7Var.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
