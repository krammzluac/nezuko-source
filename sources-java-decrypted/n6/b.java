package n6;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f6746c;

    public b(String str, long j5, f fVar) {
        this.f6744a = str;
        this.f6745b = j5;
        this.f6746c = fVar;
    }

    public static d.e a() {
        d.e eVar = new d.e(16);
        eVar.f3640u = 0L;
        return eVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f6744a;
        if (str != null ? str.equals(bVar.f6744a) : bVar.f6744a == null) {
            if (this.f6745b == bVar.f6745b) {
                f fVar = bVar.f6746c;
                f fVar2 = this.f6746c;
                if (fVar2 == null) {
                    if (fVar == null) {
                        return true;
                    }
                } else if (fVar2.equals(fVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f6744a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j5 = this.f6745b;
        int i9 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003;
        f fVar = this.f6746c;
        return (fVar != null ? fVar.hashCode() : 0) ^ i9;
    }

    public final String toString() {
        return "TokenResult{token=" + this.f6744a + ", tokenExpirationTimestamp=" + this.f6745b + ", responseCode=" + this.f6746c + "}";
    }
}
