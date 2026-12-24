package r7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p.d0;
import q7.m;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends g {
    public static boolean A0(CharSequence charSequence, String str) {
        v4.d.m(charSequence, "<this>");
        return H0(charSequence, str, 0, false, 2) >= 0;
    }

    public static boolean B0(String str, String str2) {
        v4.d.m(str, "<this>");
        return str.endsWith(str2);
    }

    public static boolean C0(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final int D0(CharSequence charSequence) {
        v4.d.m(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int E0(int i9, CharSequence charSequence, String str, boolean z) {
        v4.d.m(charSequence, "<this>");
        v4.d.m(str, "string");
        return (z || !(charSequence instanceof String)) ? F0(charSequence, str, i9, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i9);
    }

    public static final int F0(CharSequence charSequence, CharSequence charSequence2, int i9, int i10, boolean z, boolean z8) {
        o7.c cVar;
        if (z8) {
            int iD0 = D0(charSequence);
            if (i9 > iD0) {
                i9 = iD0;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            cVar = new o7.c(i9, i10, -1);
        } else {
            if (i9 < 0) {
                i9 = 0;
            }
            int length = charSequence.length();
            if (i10 > length) {
                i10 = length;
            }
            cVar = new o7.e(i9, i10, 1);
        }
        boolean z9 = charSequence instanceof String;
        int i11 = cVar.f6871u;
        int i12 = cVar.f6870t;
        int i13 = cVar.f6869s;
        if (z9 && (charSequence2 instanceof String)) {
            if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
                while (!M0(0, i, charSequence2.length(), (String) charSequence2, (String) charSequence, z)) {
                    if (i13 != i12) {
                        i13 += i11;
                    }
                }
                return i13;
            }
        } else if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
            while (!N0(charSequence2, 0, charSequence, i13, charSequence2.length(), z)) {
                if (i13 != i12) {
                    i13 += i11;
                }
            }
            return i13;
        }
        return -1;
    }

    public static int G0(CharSequence charSequence, char c9, int i9, boolean z, int i10) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            z = false;
        }
        v4.d.m(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? I0(i9, charSequence, z, new char[]{c9}) : ((String) charSequence).indexOf(c9, i9);
    }

    public static /* synthetic */ int H0(CharSequence charSequence, String str, int i9, boolean z, int i10) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            z = false;
        }
        return E0(i9, charSequence, str, z);
    }

    public static final int I0(int i9, CharSequence charSequence, boolean z, char[] cArr) {
        int i10;
        v4.d.m(charSequence, "<this>");
        v4.d.m(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(k.L(cArr), i9);
        }
        if (i9 < 0) {
            i9 = 0;
        }
        int i11 = new o7.e(i9, D0(charSequence), 1).f6870t;
        boolean z8 = i9 <= i11;
        if (!z8) {
            i9 = i11;
        }
        while (z8) {
            if (i9 != i11) {
                i10 = i9 + 1;
            } else {
                if (!z8) {
                    throw new NoSuchElementException();
                }
                i10 = i9;
                z8 = false;
            }
            char cCharAt = charSequence.charAt(i9);
            for (char c9 : cArr) {
                if (v4.d.D(c9, cCharAt, z)) {
                    return i9;
                }
            }
            i9 = i10;
        }
        return -1;
    }

    public static boolean J0(CharSequence charSequence) {
        v4.d.m(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable eVar = new o7.e(0, charSequence.length() - 1, 1);
        if ((eVar instanceof Collection) && ((Collection) eVar).isEmpty()) {
            return true;
        }
        Iterator it = eVar.iterator();
        while (it.hasNext()) {
            if (!v4.d.Q(charSequence.charAt(((o7.d) it).b()))) {
                return false;
            }
        }
        return true;
    }

    public static int K0(CharSequence charSequence, char c9, int i9, int i10) {
        if ((i10 & 2) != 0) {
            i9 = D0(charSequence);
        }
        v4.d.m(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c9, i9);
        }
        char[] cArr = {c9};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(k.L(cArr), i9);
        }
        int iD0 = D0(charSequence);
        if (i9 > iD0) {
            i9 = iD0;
        }
        while (-1 < i9) {
            if (v4.d.D(cArr[0], charSequence.charAt(i9), false)) {
                return i9;
            }
            i9--;
        }
        return -1;
    }

    public static final List L0(CharSequence charSequence) {
        v4.d.m(charSequence, "<this>");
        R0(0);
        m mVar = new m(new c(charSequence, 0, 0, new h(k.A(new String[]{"\r\n", "\n", "\r"}), false, 1)), new d0(25, charSequence), 1);
        ArrayList arrayList = new ArrayList();
        Iterator it = mVar.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return v4.d.Y(arrayList);
    }

    public static final boolean M0(int i9, int i10, int i11, String str, String str2, boolean z) {
        v4.d.m(str, "<this>");
        v4.d.m(str2, "other");
        return !z ? str.regionMatches(i9, str2, i10, i11) : str.regionMatches(z, i9, str2, i10, i11);
    }

    public static final boolean N0(CharSequence charSequence, int i9, CharSequence charSequence2, int i10, int i11, boolean z) {
        v4.d.m(charSequence, "<this>");
        v4.d.m(charSequence2, "other");
        if (i10 < 0 || i9 < 0 || i9 > charSequence.length() - i11 || i10 > charSequence2.length() - i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!v4.d.D(charSequence.charAt(i9 + i12), charSequence2.charAt(i10 + i12), z)) {
                return false;
            }
        }
        return true;
    }

    public static String O0(String str, String str2) {
        if (!U0(str2, str, false)) {
            return str2;
        }
        String strSubstring = str2.substring(str.length());
        v4.d.l(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static String P0(int i9, String str) {
        if (i9 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i9 + '.').toString());
        }
        if (i9 == 0) {
            return "";
        }
        if (i9 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                cArr[i10] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i9);
        int i11 = new o7.e(1, i9, 1).f6870t;
        boolean z = 1 <= i11;
        int i12 = z ? 1 : i11;
        while (z) {
            if (i12 != i11) {
                i12++;
            } else {
                if (!z) {
                    throw new NoSuchElementException();
                }
                z = false;
            }
            sb.append((CharSequence) str);
        }
        String string = sb.toString();
        v4.d.l(string, "{\n                    va…tring()\n                }");
        return string;
    }

    public static String Q0(String str, String str2, String str3) {
        v4.d.m(str, "<this>");
        int iE0 = E0(0, str, str2, false);
        if (iE0 < 0) {
            return str;
        }
        int length = str2.length();
        int i9 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i10 = 0;
        do {
            sb.append((CharSequence) str, i10, iE0);
            sb.append(str3);
            i10 = iE0 + length;
            if (iE0 >= str.length()) {
                break;
            }
            iE0 = E0(iE0 + i9, str, str2, false);
        } while (iE0 > 0);
        sb.append((CharSequence) str, i10, str.length());
        String string = sb.toString();
        v4.d.l(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static final void R0(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException(a2.a.k("Limit must be non-negative, but was ", i9).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List S0(CharSequence charSequence, char[] cArr) {
        v4.d.m(charSequence, "<this>");
        boolean z = false;
        Object[] objArr = 0;
        if (cArr.length != 1) {
            R0(0);
            c cVar = new c(charSequence, 0, 0, new h(cArr, z, objArr == true ? 1 : 0));
            ArrayList arrayList = new ArrayList(e.y0(new q7.k(cVar)));
            Iterator it = cVar.iterator();
            while (it.hasNext()) {
                arrayList.add(V0(charSequence, (o7.e) it.next()));
            }
            return arrayList;
        }
        String strValueOf = String.valueOf(cArr[0]);
        R0(0);
        int iE0 = E0(0, charSequence, strValueOf, false);
        if (iE0 == -1) {
            return v4.d.T(charSequence.toString());
        }
        ArrayList arrayList2 = new ArrayList(10);
        int length = 0;
        do {
            arrayList2.add(charSequence.subSequence(length, iE0).toString());
            length = strValueOf.length() + iE0;
            iE0 = E0(length, charSequence, strValueOf, false);
        } while (iE0 != -1);
        arrayList2.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList2;
    }

    public static boolean T0(String str, String str2, int i9, boolean z) {
        v4.d.m(str, "<this>");
        return !z ? str.startsWith(str2, i9) : M0(i9, 0, str2.length(), str, str2, z);
    }

    public static boolean U0(String str, String str2, boolean z) {
        v4.d.m(str, "<this>");
        v4.d.m(str2, "prefix");
        return !z ? str.startsWith(str2) : M0(0, 0, str2.length(), str, str2, z);
    }

    public static final String V0(CharSequence charSequence, o7.e eVar) {
        v4.d.m(charSequence, "<this>");
        v4.d.m(eVar, "range");
        return charSequence.subSequence(Integer.valueOf(eVar.f6869s).intValue(), Integer.valueOf(eVar.f6870t).intValue() + 1).toString();
    }

    public static String W0(String str, char c9) {
        int iG0 = G0(str, c9, 0, false, 6);
        if (iG0 == -1) {
            return str;
        }
        String strSubstring = str.substring(iG0 + 1, str.length());
        v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String X0(String str, String str2) {
        v4.d.m(str2, "delimiter");
        int iH0 = H0(str, str2, 0, false, 6);
        if (iH0 == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iH0, str.length());
        v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String Y0(String str) {
        v4.d.m(str, "<this>");
        v4.d.m(str, "missingDelimiterValue");
        int iK0 = K0(str, '.', 0, 6);
        if (iK0 == -1) {
            return str;
        }
        String strSubstring = str.substring(iK0 + 1, str.length());
        v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static CharSequence Z0(CharSequence charSequence) {
        v4.d.m(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i9 = 0;
        boolean z = false;
        while (i9 <= length) {
            boolean zQ = v4.d.Q(charSequence.charAt(!z ? i9 : length));
            if (z) {
                if (!zQ) {
                    break;
                }
                length--;
            } else if (zQ) {
                i9++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i9, length + 1);
    }

    public static boolean z0(CharSequence charSequence, char c9) {
        v4.d.m(charSequence, "<this>");
        return G0(charSequence, c9, 0, false, 2) >= 0;
    }
}
