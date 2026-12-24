package v7;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9354b;

    public m0(long j5, long j9) {
        this.f9353a = j5;
        this.f9354b = j9;
        if (j5 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j5 + " ms) cannot be negative").toString());
        }
        if (j9 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j9 + " ms) cannot be negative").toString());
    }

    @Override // v7.g0
    public final e a(w7.z zVar) {
        k0 k0Var = new k0(this, null);
        int i9 = o.f9359a;
        return v4.d.C(new k(new w7.o(k0Var, zVar, c7.k.f2744s, -2, u7.a.f9016s), new l0(2, null)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            if (this.f9353a == m0Var.f9353a && this.f9354b == m0Var.f9354b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f9353a;
        int i9 = ((int) (j5 ^ (j5 >>> 32))) * 31;
        long j9 = this.f9354b;
        return i9 + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        a7.a aVar = new a7.a(new Object[2], 0, 0, false, null, null);
        long j5 = this.f9353a;
        if (j5 > 0) {
            aVar.add("stopTimeout=" + j5 + "ms");
        }
        long j9 = this.f9354b;
        if (j9 < Long.MAX_VALUE) {
            aVar.add("replayExpiration=" + j9 + "ms");
        }
        if (aVar.f367w != null) {
            throw new IllegalStateException();
        }
        aVar.h();
        aVar.f366v = true;
        return "SharingStarted.WhileSubscribed(" + z6.o.I0(aVar, null, null, null, null, 63) + ')';
    }
}
