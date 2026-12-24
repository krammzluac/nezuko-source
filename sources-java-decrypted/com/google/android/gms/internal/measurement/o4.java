package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x5.f f3073b;

    public o4(Context context, x5.f fVar) {
        this.f3072a = context;
        this.f3073b = fVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o4) {
            o4 o4Var = (o4) obj;
            if (this.f3072a.equals(o4Var.f3072a)) {
                x5.f fVar = o4Var.f3073b;
                x5.f fVar2 = this.f3073b;
                if (fVar2 != null ? fVar2.equals(fVar) : fVar == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f3072a.hashCode() ^ 1000003) * 1000003;
        x5.f fVar = this.f3073b;
        return iHashCode ^ (fVar == null ? 0 : fVar.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + String.valueOf(this.f3072a) + ", hermeticFileOverrides=" + String.valueOf(this.f3073b) + "}";
    }
}
