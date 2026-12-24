package n6;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f6742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f6743e;

    public a(String str, String str2, String str3, b bVar, d dVar) {
        this.f6739a = str;
        this.f6740b = str2;
        this.f6741c = str3;
        this.f6742d = bVar;
        this.f6743e = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f6739a;
        if (str != null ? str.equals(aVar.f6739a) : aVar.f6739a == null) {
            String str2 = this.f6740b;
            if (str2 != null ? str2.equals(aVar.f6740b) : aVar.f6740b == null) {
                String str3 = this.f6741c;
                if (str3 != null ? str3.equals(aVar.f6741c) : aVar.f6741c == null) {
                    b bVar = this.f6742d;
                    if (bVar != null ? bVar.equals(aVar.f6742d) : aVar.f6742d == null) {
                        d dVar = this.f6743e;
                        if (dVar == null) {
                            if (aVar.f6743e == null) {
                                return true;
                            }
                        } else if (dVar.equals(aVar.f6743e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f6739a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f6740b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f6741c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        b bVar = this.f6742d;
        int iHashCode4 = (iHashCode3 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        d dVar = this.f6743e;
        return (dVar != null ? dVar.hashCode() : 0) ^ iHashCode4;
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.f6739a + ", fid=" + this.f6740b + ", refreshToken=" + this.f6741c + ", authToken=" + this.f6742d + ", responseCode=" + this.f6743e + "}";
    }
}
