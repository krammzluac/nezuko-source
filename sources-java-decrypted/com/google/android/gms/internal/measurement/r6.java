package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class r6 extends o6 {
    @Override // com.google.android.gms.internal.measurement.o6
    public final void a(long j5, Object obj, Object obj2) {
        k6 k6VarC = (k6) y7.r(j5, obj);
        k6 k6Var = (k6) y7.r(j5, obj2);
        int size = k6VarC.size();
        int size2 = k6Var.size();
        if (size > 0 && size2 > 0) {
            if (!((k5) k6VarC).f2985s) {
                k6VarC = k6VarC.c(size2 + size);
            }
            k6VarC.addAll(k6Var);
        }
        if (size > 0) {
            k6Var = k6VarC;
        }
        y7.d(j5, obj, k6Var);
    }

    @Override // com.google.android.gms.internal.measurement.o6
    public final void b(long j5, Object obj) {
        k5 k5Var = (k5) ((k6) y7.r(j5, obj));
        if (k5Var.f2985s) {
            k5Var.f2985s = false;
        }
    }
}
