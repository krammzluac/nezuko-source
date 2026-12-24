// [reconstructed] Original obfuscated name: a8.r
// [reconstructed] Recovered name: okhttp3.HttpUrl (confidence: Tinggi)
// [reconstructed] Evidence: field scheme/username/password/host/port/pathSegments/query/fragment; string `https`, charset encode URL
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package okhttp3;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class HttpUrl {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final char[] f468j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f477i;

    public HttpUrl(String str, String str2, String str3, String str4, int i9, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.f470b = str;
        this.f471c = str2;
        this.f472d = str3;
        this.f473e = str4;
        this.f474f = i9;
        this.f475g = arrayList2;
        this.f476h = str5;
        this.f477i = str6;
        this.f469a = recovered.v4.DiDalamnyaXLong.c(str, "https");
    }

    public final String a() {
        if (this.f472d.length() == 0) {
            return "";
        }
        int length = this.f470b.length() + 3;
        String str = this.f477i;
        int iG0 = r7.i.G0(str, ':', length, false, 4) + 1;
        int iG1 = r7.i.G0(str, '@', 0, false, 6);
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = standroidx.compose.foundation.BorderStrokeubstring(iG0, iG1);
        recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String b() {
        int length = this.f470b.length() + 3;
        String str = this.f477i;
        int iG0 = r7.i.G0(str, '/', length, false, 4);
        String strSubstring = standroidx.compose.foundation.BorderStrokeubstring(iG0, b8.c.e(str, "?#", iG0, str.length()));
        recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final ArrayList c() {
        int length = this.f470b.length() + 3;
        String str = this.f477i;
        int iG0 = r7.i.G0(str, '/', length, false, 4);
        int iE = b8.c.e(str, "?#", iG0, str.length());
        ArrayList arrayList = new ArrayList();
        while (iG0 < iE) {
            int i9 = iG0 + 1;
            int iD = b8.c.d(str, '/', i9, iE);
            String strSubstring = standroidx.compose.foundation.BorderStrokeubstring(i9, iD);
            recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iG0 = iD;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f475g == null) {
            return null;
        }
        String str = this.f477i;
        int iG0 = r7.i.G0(str, '?', 0, false, 6) + 1;
        String strSubstring = standroidx.compose.foundation.BorderStrokeubstring(iG0, b8.c.d(str, '#', iG0, str.length()));
        recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        if (this.f471c.length() == 0) {
            return "";
        }
        int length = this.f470b.length() + 3;
        String str = this.f477i;
        int iE = b8.c.e(str, ":@", length, str.length());
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = standroidx.compose.foundation.BorderStrokeubstring(length, iE);
        recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof r) && recovered.v4.DiDalamnyaXLong.c(((r) obj).f477i, this.f477i);
    }

    public final String f() {
        q qVar;
        try {
            qVar = new q();
            qVar.c(this, "/...");
        } catch (IllegalArgumentException unused) {
            qVar = null;
        }
        recovered.v4.DiDalamnyaXLong.j(qVar);
        qVar.f461b = m.b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        qVar.f462c = m.b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        return qVar.a().f477i;
    }

    public final URI g() {
        String strSubstring;
        String strReplaceAll;
        q qVar = new q();
        String str = this.f470b;
        qVar.f460a = str;
        qVar.f461b = e();
        qVar.f462c = a();
        qVar.f463d = this.f473e;
        int iC = m.c(str);
        int i9 = this.f474f;
        if (i9 == iC) {
            i9 = -1;
        }
        qVar.f464e = i9;
        ArrayList arrayList = qVar.f465f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        qVar.f466g = strD != null ? m.h(m.b(strD, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
        if (this.f476h == null) {
            strSubstring = null;
        } else {
            String str2 = this.f477i;
            int iG0 = r7.i.G0(str2, '#', 0, false, 6) + 1;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str2.substring(iG0);
            recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.String).substring(startIndex)");
        }
        qVar.f467h = strSubstring;
        String str3 = qVar.f463d;
        if (str3 != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            recovered.v4.DiDalamnyaXLong.l(patternCompile, "compile(pattern)");
            strReplaceAll = patternCompile.matcher(str3).replaceAll("");
            recovered.v4.DiDalamnyaXLong.l(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        } else {
            strReplaceAll = null;
        }
        qVar.f463d = strReplaceAll;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.set(i10, m.b((String) arrayList.get(i10), 0, 0, "[]", true, true, false, false, 227));
        }
        ArrayList arrayList2 = qVar.f466g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String str4 = (String) arrayList2.get(i11);
                arrayList2.set(i11, str4 != null ? m.b(str4, 0, 0, "\\^`{|}", true, true, true, false, 195) : null);
            }
        }
        String str5 = qVar.f467h;
        qVar.f467h = str5 != null ? m.b(str5, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 163) : null;
        String string = qVar.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e9) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                recovered.v4.DiDalamnyaXLong.l(patternCompile2, "compile(pattern)");
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                recovered.v4.DiDalamnyaXLong.l(strReplaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
                URI uriCreate = URI.create(strReplaceAll2);
                recovered.v4.DiDalamnyaXLong.l(uriCreate, "try {\n        val stripp…e) // Unexpected!\n      }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e9);
            }
        }
    }

    public final int hashCode() {
        return this.f477i.hashCode();
    }

    public final String toString() {
        return this.f477i;
    }
}
