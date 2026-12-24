package m6;

import j.d4;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f6528h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f6530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6535g;

    static {
        d4 d4Var = new d4();
        d4Var.f5329f = 0L;
        d4Var.h(c.f6539s);
        d4Var.f5328e = 0L;
        d4Var.f();
    }

    public a(String str, c cVar, String str2, String str3, long j5, long j9, String str4) {
        this.f6529a = str;
        this.f6530b = cVar;
        this.f6531c = str2;
        this.f6532d = str3;
        this.f6533e = j5;
        this.f6534f = j9;
        this.f6535g = str4;
    }

    public final d4 a() {
        d4 d4Var = new d4();
        d4Var.f5324a = this.f6529a;
        d4Var.f5325b = this.f6530b;
        d4Var.f5326c = this.f6531c;
        d4Var.f5327d = this.f6532d;
        d4Var.f5328e = Long.valueOf(this.f6533e);
        d4Var.f5329f = Long.valueOf(this.f6534f);
        d4Var.f5330g = this.f6535g;
        return d4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f6529a;
        if (str != null ? str.equals(aVar.f6529a) : aVar.f6529a == null) {
            if (this.f6530b.equals(aVar.f6530b)) {
                String str2 = aVar.f6531c;
                String str3 = this.f6531c;
                if (str3 != null ? str3.equals(str2) : str2 == null) {
                    String str4 = aVar.f6532d;
                    String str5 = this.f6532d;
                    if (str5 != null ? str5.equals(str4) : str4 == null) {
                        if (this.f6533e == aVar.f6533e && this.f6534f == aVar.f6534f) {
                            String str6 = aVar.f6535g;
                            String str7 = this.f6535g;
                            if (str7 == null) {
                                if (str6 == null) {
                                    return true;
                                }
                            } else if (str7.equals(str6)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f6529a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f6530b.hashCode()) * 1000003;
        String str2 = this.f6531c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f6532d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j5 = this.f6533e;
        int i9 = (iHashCode3 ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        long j9 = this.f6534f;
        int i10 = (i9 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        String str4 = this.f6535g;
        return (str4 != null ? str4.hashCode() : 0) ^ i10;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f6529a);
        sb.append(", registrationStatus=");
        sb.append(this.f6530b);
        sb.append(", authToken=");
        sb.append(this.f6531c);
        sb.append(", refreshToken=");
        sb.append(this.f6532d);
        sb.append(", expiresInSecs=");
        sb.append(this.f6533e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f6534f);
        sb.append(", fisError=");
        return a2.a.q(sb, this.f6535g, "}");
    }
}
