package w4;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i7 extends s7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f9896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a5 f9897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a5 f9898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a5 f9899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a5 f9900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a5 f9901i;

    public i7(y7 y7Var) {
        super(y7Var);
        this.f9896d = new HashMap();
        this.f9897e = new a5(m(), "last_delete_stale", 0L);
        this.f9898f = new a5(m(), "backoff", 0L);
        this.f9899g = new a5(m(), "last_upload", 0L);
        this.f9900h = new a5(m(), "last_upload_attempt", 0L);
        this.f9901i = new a5(m(), "midnight_offset", 0L);
    }

    @Override // w4.s7
    public final boolean u() {
        return false;
    }

    public final String v(String str, boolean z) {
        o();
        String str2 = z ? (String) w(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestC0 = g8.C0();
        if (messageDigestC0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestC0.digest(str2.getBytes())));
    }

    public final Pair w(String str) {
        h7 h7Var;
        d.j0 j0VarA;
        o();
        ((p4.b) g()).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.f9896d;
        h7 h7Var2 = (h7) map.get(str);
        if (h7Var2 != null && jElapsedRealtime < h7Var2.f9872c) {
            return new Pair(h7Var2.f9870a, Boolean.valueOf(h7Var2.f9871b));
        }
        f fVarK = k();
        fVarK.getClass();
        long jV = fVarK.v(str, y.f10310b) + jElapsedRealtime;
        try {
            long jV2 = k().v(str, y.f10313c);
            if (jV2 > 0) {
                try {
                    j0VarA = j4.a.a(b());
                } catch (PackageManager.NameNotFoundException unused) {
                    if (h7Var2 != null && jElapsedRealtime < h7Var2.f9872c + jV2) {
                        return new Pair(h7Var2.f9870a, Boolean.valueOf(h7Var2.f9871b));
                    }
                    j0VarA = null;
                }
            } else {
                j0VarA = j4.a.a(b());
            }
            if (j0VarA == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = (String) j0VarA.f3688u;
            h7Var = str2 != null ? new h7(str2, j0VarA.f3687t, jV) : new h7("", j0VarA.f3687t, jV);
            map.put(str, h7Var);
            return new Pair(h7Var.f9870a, Boolean.valueOf(h7Var.f9871b));
        } catch (Exception e9) {
            e().f10089m.c(e9, "Unable to get advertising id");
            h7Var = new h7("", false, jV);
        }
    }
}
