package f8;

import a8.j;
import a8.p;
import a8.r;
import a8.y;
import j8.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import r7.i;
import z6.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    static {
        m8.h hVar = m8.h.f6563v;
        k.c("\"\\");
        k.c("\t ,=");
    }

    public static final boolean a(y yVar) {
        if (v4.d.c((String) yVar.f513s.f5545d, "HEAD")) {
            return false;
        }
        int i9 = yVar.f516v;
        return (((i9 >= 100 && i9 < 200) || i9 == 204 || i9 == 304) && b8.c.i(yVar) == -1 && !i.C0("chunked", y.a(yVar, "Transfer-Encoding"))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    public static final void b(a8.k kVar, r rVar, p pVar) {
        List list;
        long j5;
        String str;
        j jVar;
        String str2;
        v4.d.m(kVar, "$this$receiveHeaders");
        v4.d.m(rVar, "url");
        v4.d.m(pVar, "headers");
        if (kVar == a8.k.f451b) {
            return;
        }
        Pattern pattern = j.f438j;
        int size = pVar.size();
        int i9 = 0;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (i.C0("Set-Cookie", pVar.d(i10))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(pVar.g(i10));
            }
        }
        List listUnmodifiableList = q.f11103s;
        if (arrayList != null) {
            List listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
            v4.d.l(listUnmodifiableList2, "Collections.unmodifiableList(result)");
            list = listUnmodifiableList2;
        } else {
            list = listUnmodifiableList;
        }
        int size2 = list.size();
        int i11 = 0;
        ArrayList arrayList2 = null;
        while (i11 < size2) {
            String str3 = (String) list.get(i11);
            v4.d.m(str3, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = b8.c.f2346a;
            char c9 = ';';
            int iD = b8.c.d(str3, ';', i9, str3.length());
            char c10 = '=';
            int iD2 = b8.c.d(str3, '=', i9, iD);
            if (iD2 == iD) {
                jVar = null;
                break;
            }
            String strW = b8.c.w(i9, iD2, str3);
            if (strW.length() == 0 || b8.c.k(strW) != -1) {
                jVar = null;
                break;
            }
            String strW2 = b8.c.w(iD2 + 1, iD, str3);
            if (b8.c.k(strW2) != -1) {
                jVar = null;
                break;
            }
            int i12 = iD + 1;
            int length = str3.length();
            long j9 = -1;
            long jR = 253402300799999L;
            String str4 = null;
            boolean z = false;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = true;
            String str5 = null;
            while (true) {
                if (i12 >= length) {
                    if (j9 == Long.MIN_VALUE) {
                        j5 = Long.MIN_VALUE;
                    } else if (j9 != -1) {
                        long j10 = jCurrentTimeMillis + (j9 <= 9223372036854775L ? j9 * ((long) 1000) : Long.MAX_VALUE);
                        j5 = (j10 < jCurrentTimeMillis || j10 > 253402300799999L) ? 253402300799999L : j10;
                    } else {
                        j5 = jR;
                    }
                    String str6 = rVar.f473e;
                    if (str4 == null) {
                        str = str6;
                    } else {
                        if (!v4.d.c(str6, str4)) {
                            if (i.B0(str6, str4) && str6.charAt((str6.length() - str4.length()) - 1) == '.') {
                                r7.d dVar = b8.c.f2351f;
                                dVar.getClass();
                                if (!dVar.f8002s.matcher(str6).matches()) {
                                }
                            }
                            jVar = null;
                            break;
                        }
                        str = str4;
                    }
                    if (str6.length() != str.length() && PublicSuffixDatabase.f6879g.a(str) == null) {
                        jVar = null;
                        break;
                    }
                    String strSubstring = "/";
                    String str7 = str5;
                    if (str7 == null || !i.U0(str7, "/", false)) {
                        String strB = rVar.b();
                        int iK0 = i.K0(strB, '/', 0, 6);
                        if (iK0 != 0) {
                            strSubstring = strB.substring(0, iK0);
                            v4.d.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        }
                        str2 = strSubstring;
                    } else {
                        str2 = str7;
                    }
                    jVar = new j(strW, strW2, j5, str, str2, z, z8, z9, z10);
                    break;
                }
                int iD3 = b8.c.d(str3, c9, i12, length);
                int iD4 = b8.c.d(str3, c10, i12, iD3);
                String strW3 = b8.c.w(i12, iD4, str3);
                String strW4 = iD4 < iD3 ? b8.c.w(iD4 + 1, iD3, str3) : "";
                if (i.C0(strW3, "expires")) {
                    try {
                        jR = i8.d.R(strW4.length(), strW4);
                        z9 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (i.C0(strW3, "max-age")) {
                    try {
                        long j11 = Long.parseLong(strW4);
                        j9 = j11 > 0 ? j11 : Long.MIN_VALUE;
                    } catch (NumberFormatException e9) {
                        Pattern patternCompile = Pattern.compile("-?\\d+");
                        v4.d.l(patternCompile, "compile(pattern)");
                        if (!patternCompile.matcher(strW4).matches()) {
                            throw e9;
                        }
                        j9 = i.U0(strW4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                    }
                    z9 = true;
                } else if (i.C0(strW3, "domain")) {
                    if (!(!strW4.endsWith("."))) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    String strR0 = v4.d.r0(i.O0(".", strW4));
                    if (strR0 == null) {
                        throw new IllegalArgumentException();
                    }
                    str4 = strR0;
                    z10 = false;
                } else if (i.C0(strW3, "path")) {
                    str5 = strW4;
                } else if (i.C0(strW3, "secure")) {
                    z = true;
                } else if (i.C0(strW3, "httponly")) {
                    z8 = true;
                }
                i12 = iD3 + 1;
                c9 = ';';
                c10 = '=';
            }
            if (jVar != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(jVar);
            }
            i11++;
            i9 = 0;
        }
        if (arrayList2 != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            v4.d.l(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
        }
        listUnmodifiableList.isEmpty();
    }
}
