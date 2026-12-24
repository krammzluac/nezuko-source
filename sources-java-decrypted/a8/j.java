package a8;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f438j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f439k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f440l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f441m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f450i;

    public j(String str, String str2, long j5, String str3, String str4, boolean z, boolean z8, boolean z9, boolean z10) {
        this.f442a = str;
        this.f443b = str2;
        this.f444c = j5;
        this.f445d = str3;
        this.f446e = str4;
        this.f447f = z;
        this.f448g = z8;
        this.f449h = z9;
        this.f450i = z10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (v4.d.c(jVar.f442a, this.f442a) && v4.d.c(jVar.f443b, this.f443b) && jVar.f444c == this.f444c && v4.d.c(jVar.f445d, this.f445d) && v4.d.c(jVar.f446e, this.f446e) && jVar.f447f == this.f447f && jVar.f448g == this.f448g && jVar.f449h == this.f449h && jVar.f450i == this.f450i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f443b.hashCode() + ((this.f442a.hashCode() + 527) * 31)) * 31;
        long j5 = this.f444c;
        return ((((((((this.f446e.hashCode() + ((this.f445d.hashCode() + ((iHashCode + ((int) (j5 ^ (j5 >>> 32)))) * 31)) * 31)) * 31) + (this.f447f ? 1231 : 1237)) * 31) + (this.f448g ? 1231 : 1237)) * 31) + (this.f449h ? 1231 : 1237)) * 31) + (this.f450i ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f442a);
        sb.append('=');
        sb.append(this.f443b);
        if (this.f449h) {
            long j5 = this.f444c;
            if (j5 == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String str = ((DateFormat) f8.c.f4413a.get()).format(new Date(j5));
                v4.d.l(str, "STANDARD_DATE_FORMAT.get().format(this)");
                sb.append(str);
            }
        }
        if (!this.f450i) {
            sb.append("; domain=");
            sb.append(this.f445d);
        }
        sb.append("; path=");
        sb.append(this.f446e);
        if (this.f447f) {
            sb.append("; secure");
        }
        if (this.f448g) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        v4.d.l(string, "toString()");
        return string;
    }
}
