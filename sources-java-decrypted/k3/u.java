package k3;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f6043m = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6046c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6049f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f6053j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f6055l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f6047d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f6048e = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y6.i f6050g = v4.d.S(new t(this, 1));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y6.i f6054k = v4.d.S(new t(this, 0));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r17v0, types: [k3.u] */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    public u(String str, String str2, String str3) {
        List listT;
        int i9;
        List listP0;
        this.f6044a = str;
        this.f6045b = str2;
        this.f6046c = str3;
        boolean z = true;
        if (str != null) {
            Uri uri = Uri.parse(str);
            boolean z8 = uri.getQuery() != null;
            this.f6051h = z8;
            StringBuilder sb = new StringBuilder("^");
            if (!f6043m.matcher(str).find()) {
                sb.append("http[s]?://");
            }
            Pattern patternCompile = Pattern.compile("\\{(.+?)\\}");
            if (z8) {
                Matcher matcher = Pattern.compile("(\\?)").matcher(str);
                if (matcher.find()) {
                    String strSubstring = str.substring(0, matcher.start());
                    v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    v4.d.l(patternCompile, "fillInPattern");
                    this.f6055l = a(strSubstring, sb, patternCompile);
                }
                for (String str4 : uri.getQueryParameterNames()) {
                    StringBuilder sb2 = new StringBuilder();
                    String queryParameter = uri.getQueryParameter(str4);
                    if (queryParameter == null) {
                        this.f6052i = z;
                        queryParameter = str4;
                    }
                    ?? Matcher = patternCompile.matcher(queryParameter);
                    s sVar = new s();
                    int iEnd = 0;
                    ?? r8 = z;
                    while (Matcher.find()) {
                        String strGroup = Matcher.group(r8);
                        if (strGroup == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        sVar.f6040b.add(strGroup);
                        v4.d.l(queryParameter, "queryParam");
                        String strSubstring2 = queryParameter.substring(iEnd, Matcher.start());
                        v4.d.l(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb2.append(Pattern.quote(strSubstring2));
                        sb2.append("(.+?)?");
                        iEnd = Matcher.end();
                        r8 = 1;
                    }
                    if (iEnd < queryParameter.length()) {
                        String strSubstring3 = queryParameter.substring(iEnd);
                        v4.d.l(strSubstring3, "this as java.lang.String).substring(startIndex)");
                        sb2.append(Pattern.quote(strSubstring3));
                    }
                    String string = sb2.toString();
                    v4.d.l(string, "argRegex.toString()");
                    sVar.f6039a = r7.i.Q0(string, ".*", "\\E.*\\Q");
                    LinkedHashMap linkedHashMap = this.f6048e;
                    v4.d.l(str4, "paramName");
                    linkedHashMap.put(str4, sVar);
                    z = true;
                }
            } else {
                v4.d.l(patternCompile, "fillInPattern");
                this.f6055l = a(str, sb, patternCompile);
            }
            String string2 = sb.toString();
            v4.d.l(string2, "uriRegex.toString()");
            this.f6049f = r7.i.Q0(string2, ".*", "\\E.*\\Q");
        }
        if (this.f6046c != null) {
            if (!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(this.f6046c).matches()) {
                throw new IllegalArgumentException(a2.a.q(new StringBuilder("The given mimeType "), this.f6046c, " does not match to required \"type/subtype\" format").toString());
            }
            String str5 = this.f6046c;
            v4.d.m(str5, "mimeType");
            Pattern patternCompile2 = Pattern.compile("/");
            v4.d.l(patternCompile2, "compile(pattern)");
            r7.i.R0(0);
            Matcher matcher2 = patternCompile2.matcher(str5);
            if (matcher2.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd2 = 0;
                do {
                    arrayList.add(str5.subSequence(iEnd2, matcher2.start()).toString());
                    iEnd2 = matcher2.end();
                } while (matcher2.find());
                arrayList.add(str5.subSequence(iEnd2, str5.length()).toString());
                listT = arrayList;
            } else {
                listT = v4.d.T(str5.toString());
            }
            if (listT.isEmpty()) {
                i9 = 1;
                listP0 = z6.q.f11103s;
                break;
            }
            ListIterator listIterator = listT.listIterator(listT.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        i9 = 1;
                        listP0 = z6.o.P0(listT, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    i9 = 1;
                    listP0 = z6.q.f11103s;
                    break;
                }
            }
            this.f6053j = r7.i.Q0("^(" + ((String) listP0.get(0)) + "|[*]+)/(" + ((String) listP0.get(i9)) + "|[*]+)$", "*|[*]", "[\\s\\S]");
        }
    }

    public static void b(Bundle bundle, String str, String str2, g gVar) {
        if (gVar == null) {
            bundle.putString(str, str2);
            return;
        }
        k0 k0Var = gVar.f5973a;
        k0Var.getClass();
        v4.d.m(str, "key");
        k0Var.d(bundle, str, k0Var.c(str2));
    }

    public final boolean a(String str, StringBuilder sb, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        boolean z = !r7.i.A0(str, ".*");
        int iEnd = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            this.f6047d.add(strGroup);
            String strSubstring = str.substring(iEnd, matcher.start());
            v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(Pattern.quote(strSubstring));
            sb.append("([^/]+?)");
            iEnd = matcher.end();
            z = false;
        }
        if (iEnd < str.length()) {
            String strSubstring2 = str.substring(iEnd);
            v4.d.l(strSubstring2, "this as java.lang.String).substring(startIndex)");
            sb.append(Pattern.quote(strSubstring2));
        }
        sb.append("($|(\\?(.)*)|(\\#(.)*))");
        return z;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return v4.d.c(this.f6044a, uVar.f6044a) && v4.d.c(this.f6045b, uVar.f6045b) && v4.d.c(this.f6046c, uVar.f6046c);
    }

    public final int hashCode() {
        String str = this.f6044a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f6045b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f6046c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
