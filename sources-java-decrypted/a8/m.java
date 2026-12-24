package a8;

import java.io.EOFException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m implements b, k, l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f453d = new m();

    public static final g a(m mVar, String str) {
        g gVar = new g(str);
        g.f409c.put(str, gVar);
        return gVar;
    }

    public static String b(String str, int i9, int i10, String str2, boolean z, boolean z8, boolean z9, boolean z10, int i11) throws EOFException {
        int i12 = (i11 & 1) != 0 ? 0 : i9;
        int length = (i11 & 2) != 0 ? str.length() : i10;
        boolean z11 = (i11 & 8) != 0 ? false : z;
        boolean z12 = (i11 & 16) != 0 ? false : z8;
        boolean z13 = (i11 & 32) != 0 ? false : z9;
        boolean z14 = (i11 & 64) == 0 ? z10 : false;
        v4.d.m(str, "$this$canonicalize");
        int iCharCount = i12;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i13 = 32;
            int i14 = 128;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z14) || r7.i.z0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z11 || (z12 && !e(iCharCount, length, str)))) || (iCodePointAt == 43 && z13)))) {
                m8.e eVar = new m8.e();
                eVar.L(i12, iCharCount, str);
                m8.e eVar2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z11 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z13) {
                            eVar.M(z11 ? "+" : "%2B");
                        } else if (iCodePointAt2 < i13 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i14 && !z14) || r7.i.z0(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z11 || (z12 && !e(iCharCount, length, str)))))) {
                            if (eVar2 == null) {
                                eVar2 = new m8.e();
                            }
                            eVar2.N(iCodePointAt2);
                            while (!eVar2.A()) {
                                byte bF = eVar2.F();
                                eVar.H(37);
                                char[] cArr = r.f468j;
                                eVar.H(cArr[((bF & 255) >> 4) & 15]);
                                eVar.H(cArr[bF & 15]);
                            }
                        } else {
                            eVar.N(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i13 = 32;
                    i14 = 128;
                }
                return eVar.g(eVar.f6562t, r7.a.f7989a);
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i12, length);
        v4.d.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static int c(String str) {
        v4.d.m(str, "scheme");
        int iHashCode = str.hashCode();
        if (iHashCode != 3213448) {
            if (iHashCode == 99617003 && str.equals("https")) {
                return 443;
            }
        } else if (str.equals("http")) {
            return 80;
        }
        return -1;
    }

    public static boolean e(int i9, int i10, String str) {
        int i11 = i9 + 2;
        return i11 < i10 && str.charAt(i9) == '%' && b8.c.o(str.charAt(i9 + 1)) != -1 && b8.c.o(str.charAt(i11)) != -1;
    }

    public static String g(String str, int i9, int i10, boolean z, int i11) {
        int i12;
        if ((i11 & 1) != 0) {
            i9 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        if ((i11 & 4) != 0) {
            z = false;
        }
        v4.d.m(str, "$this$percentDecode");
        int iCharCount = i9;
        while (iCharCount < i10) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                m8.e eVar = new m8.e();
                eVar.L(i9, iCharCount, str);
                while (iCharCount < i10) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i12 = iCharCount + 2) < i10) {
                        int iO = b8.c.o(str.charAt(iCharCount + 1));
                        int iO2 = b8.c.o(str.charAt(i12));
                        if (iO == -1 || iO2 == -1) {
                            eVar.N(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            eVar.H((iO << 4) + iO2);
                            iCharCount = Character.charCount(iCodePointAt) + i12;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        eVar.H(32);
                        iCharCount++;
                    } else {
                        eVar.N(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return eVar.g(eVar.f6562t, r7.a.f7989a);
            }
            iCharCount++;
        }
        String strSubstring = str.substring(i9, i10);
        v4.d.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static ArrayList h(String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (i9 <= str.length()) {
            int iG0 = r7.i.G0(str, '&', i9, false, 4);
            if (iG0 == -1) {
                iG0 = str.length();
            }
            int iG1 = r7.i.G0(str, '=', i9, false, 4);
            if (iG1 == -1 || iG1 > iG0) {
                String strSubstring2 = str.substring(i9, iG0);
                v4.d.l(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                arrayList.add(strSubstring2);
                strSubstring = null;
            } else {
                String strSubstring3 = str.substring(i9, iG1);
                v4.d.l(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                arrayList.add(strSubstring3);
                strSubstring = str.substring(iG1 + 1, iG0);
                v4.d.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
            arrayList.add(strSubstring);
            i9 = iG0 + 1;
        }
        return arrayList;
    }

    public synchronized g d(String str) {
        g gVar;
        String strConcat;
        try {
            v4.d.m(str, "javaName");
            LinkedHashMap linkedHashMap = g.f409c;
            gVar = (g) linkedHashMap.get(str);
            if (gVar == null) {
                if (r7.i.U0(str, "TLS_", false)) {
                    String strSubstring = str.substring(4);
                    v4.d.l(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    strConcat = "SSL_".concat(strSubstring);
                } else if (r7.i.U0(str, "SSL_", false)) {
                    String strSubstring2 = str.substring(4);
                    v4.d.l(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                    strConcat = "TLS_".concat(strSubstring2);
                } else {
                    strConcat = str;
                }
                gVar = (g) linkedHashMap.get(strConcat);
                if (gVar == null) {
                    gVar = new g(str);
                }
                linkedHashMap.put(str, gVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return gVar;
    }

    public List f(String str) throws UnknownHostException {
        v4.d.m(str, "hostname");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            v4.d.l(allByName, "InetAddress.getAllByName(hostname)");
            int length = allByName.length;
            if (length != 0) {
                return length != 1 ? new ArrayList(new z6.i(allByName, false)) : v4.d.T(allByName[0]);
            }
            return z6.q.f11103s;
        } catch (NullPointerException e9) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e9);
            throw unknownHostException;
        }
    }
}
