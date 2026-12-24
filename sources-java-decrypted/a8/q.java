package a8;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f460a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f463d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f467h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f461b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f462c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f464e = -1;

    public q() {
        ArrayList arrayList = new ArrayList();
        this.f465f = arrayList;
        arrayList.add("");
    }

    public final r a() {
        ArrayList arrayList;
        String str = this.f460a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strG = m.g(this.f461b, 0, 0, false, 7);
        String strG2 = m.g(this.f462c, 0, 0, false, 7);
        String str2 = this.f463d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iB = b();
        ArrayList arrayList2 = this.f465f;
        ArrayList arrayList3 = new ArrayList(r7.e.y0(arrayList2));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(m.g((String) it.next(), 0, 0, false, 7));
        }
        ArrayList<String> arrayList4 = this.f466g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(r7.e.y0(arrayList4));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? m.g(str3, 0, 0, true, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.f467h;
        return new r(str, strG, strG2, str2, iB, arrayList3, arrayList, str4 != null ? m.g(str4, 0, 0, false, 7) : null, toString());
    }

    public final int b() {
        int i9 = this.f464e;
        if (i9 != -1) {
            return i9;
        }
        String str = this.f460a;
        v4.d.j(str);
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

    /* JADX WARN: Code duplicated, block: B:103:0x021e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0226  */
    /* JADX WARN: Code duplicated, block: B:108:0x022b A[LOOP:4: B:108:0x022b->B:219:?, LOOP_START, PHI: r5
      0x022b: PHI (r5v12 int) = (r5v5 int), (r5v13 int) binds: [B:106:0x0228, B:219:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x022e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0242  */
    /* JADX WARN: Code duplicated, block: B:128:0x027d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0283  */
    /* JADX WARN: Code duplicated, block: B:132:0x0289  */
    /* JADX WARN: Code duplicated, block: B:134:0x02af  */
    /* JADX WARN: Code duplicated, block: B:137:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:192:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:214:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0236 A[EDGE_INSN: B:216:0x0236->B:112:0x0236 BREAK  A[LOOP:4: B:108:0x022b->B:219:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0236 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:4:0x0021  */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0148  */
    /* JADX WARN: Code duplicated, block: B:80:0x014d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public final void c(r rVar, String str) {
        int i9;
        byte b9;
        byte b10;
        int i10;
        int iE;
        byte bCharAt;
        ArrayList arrayList;
        String str2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int i17;
        ArrayList arrayList2;
        ArrayList arrayList3;
        char cCharAt2;
        byte[] bArr = b8.c.f2346a;
        int iL = b8.c.l(0, str.length(), str);
        int iM = b8.c.m(iL, str.length(), str);
        byte b11 = -1;
        if (iM - iL >= 2) {
            char cCharAt3 = str.charAt(iL);
            if ((v4.d.v(cCharAt3, 97) >= 0 && v4.d.v(cCharAt3, 122) <= 0) || (v4.d.v(cCharAt3, 65) >= 0 && v4.d.v(cCharAt3, 90) <= 0)) {
                i9 = iL + 1;
                while (true) {
                    if (i9 < iM) {
                        char cCharAt4 = str.charAt(i9);
                        if (('a' > cCharAt4 || 'z' < cCharAt4) && (('A' > cCharAt4 || 'Z' < cCharAt4) && (('0' > cCharAt4 || '9' < cCharAt4) && cCharAt4 != '+' && cCharAt4 != '-' && cCharAt4 != '.'))) {
                            if (cCharAt4 == ':') {
                                break;
                            } else {
                                break;
                            }
                        }
                        i9++;
                    }
                    i9 = -1;
                    break;
                }
            } else {
                i9 = -1;
                break;
            }
        } else {
            i9 = -1;
            break;
        }
        String str3 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
        if (i9 != -1) {
            if (r7.i.T0(str, "https:", iL, true)) {
                this.f460a = "https";
                iL += 6;
            } else {
                if (!r7.i.T0(str, "http:", iL, true)) {
                    StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = str.substring(0, i9);
                    v4.d.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sb.append(strSubstring);
                    sb.append("'");
                    throw new IllegalArgumentException(sb.toString());
                }
                this.f460a = "http";
                iL += 5;
            }
        } else {
            if (rVar == null) {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            this.f460a = rVar.f470b;
        }
        int i18 = iL;
        int i19 = 0;
        while (true) {
            b9 = 47;
            b10 = 92;
            if (i18 >= iM || !((cCharAt2 = str.charAt(i18)) == '\\' || cCharAt2 == '/')) {
                break;
            }
            i19++;
            i18++;
        }
        ArrayList arrayList4 = this.f465f;
        byte b12 = 63;
        byte b13 = 35;
        if (i19 >= 2 || rVar == null) {
            i10 = iL + i19;
            boolean z = false;
            boolean z8 = false;
            while (true) {
                iE = b8.c.e(str, "@/\\?#", i10, iM);
                if (iE != iM) {
                    bCharAt = str.charAt(iE);
                } else {
                    bCharAt = -1;
                }
                if (bCharAt == b11 || bCharAt == b13 || bCharAt == b9 || bCharAt == b10 || bCharAt == b12) {
                    break;
                }
                if (bCharAt != 64) {
                    arrayList4 = arrayList4;
                    str3 = str3;
                } else {
                    if (z) {
                        i17 = iE;
                        this.f462c += "%40" + m.b(str, i10, i17, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                    } else {
                        int iD = b8.c.d(str, ':', i10, iE);
                        i17 = iE;
                        String strB = m.b(str, i10, iD, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                        if (z8) {
                            strB = this.f461b + "%40" + strB;
                        }
                        this.f461b = strB;
                        if (iD != i17) {
                            this.f462c = m.b(str, iD + 1, i17, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                            z = true;
                        }
                        z8 = true;
                    }
                    i10 = i17 + 1;
                }
                arrayList4 = arrayList4;
                str3 = str3;
                b12 = 63;
                b10 = 92;
                b9 = 47;
                b13 = 35;
                b11 = -1;
            }
            arrayList = arrayList4;
            str2 = str3;
            i11 = i10;
            while (true) {
                if (i11 >= iE) {
                    cCharAt = str.charAt(i11);
                    if (cCharAt != ':') {
                        i12 = i11;
                        break;
                    }
                    if (cCharAt != '[') {
                        do {
                            i11++;
                            if (i11 < iE) {
                                break;
                            }
                        } while (str.charAt(i11) != ']');
                    }
                    i11++;
                } else {
                    i12 = iE;
                    break;
                }
            }
            i13 = i12 + 1;
            if (i13 < iE) {
                this.f463d = v4.d.r0(m.g(str, i10, i12, false, 4));
                i15 = i12;
                try {
                    i16 = Integer.parseInt(m.b(str, i13, iE, "", false, false, false, false, 248));
                    if (1 <= i16 || 65535 < i16) {
                        i16 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.f464e = i16;
                if (i16 != -1) {
                    StringBuilder sb2 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring2 = str.substring(i13, iE);
                    v4.d.l(strSubstring2, str2);
                    sb2.append(strSubstring2);
                    sb2.append('\"');
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
                i14 = i15;
            } else {
                i14 = i12;
                this.f463d = v4.d.r0(m.g(str, i10, i14, false, 4));
                String str4 = this.f460a;
                v4.d.j(str4);
                this.f464e = m.c(str4);
            }
            if (this.f463d != null) {
                StringBuilder sb3 = new StringBuilder("Invalid URL host: \"");
                String strSubstring3 = str.substring(i10, i14);
                v4.d.l(strSubstring3, str2);
                sb3.append(strSubstring3);
                sb3.append('\"');
                throw new IllegalArgumentException(sb3.toString().toString());
            }
            iL = iE;
        } else if (!v4.d.c(rVar.f470b, this.f460a)) {
            i10 = iL + i19;
            boolean z9 = false;
            boolean z10 = false;
            while (true) {
                iE = b8.c.e(str, "@/\\?#", i10, iM);
                if (iE != iM) {
                    bCharAt = str.charAt(iE);
                } else {
                    bCharAt = -1;
                }
                if (bCharAt == b11) {
                    break;
                } else {
                    break;
                }
                arrayList4 = arrayList4;
                str3 = str3;
                b12 = 63;
                b10 = 92;
                b9 = 47;
                b13 = 35;
                b11 = -1;
            }
            arrayList = arrayList4;
            str2 = str3;
            i11 = i10;
            while (true) {
                if (i11 >= iE) {
                    cCharAt = str.charAt(i11);
                    if (cCharAt != ':') {
                        i12 = i11;
                        break;
                    }
                    if (cCharAt != '[') {
                        do {
                            i11++;
                            if (i11 < iE) {
                                break;
                                break;
                            }
                        } while (str.charAt(i11) != ']');
                    }
                    i11++;
                } else {
                    i12 = iE;
                    break;
                }
            }
            i13 = i12 + 1;
            if (i13 < iE) {
                this.f463d = v4.d.r0(m.g(str, i10, i12, false, 4));
                i15 = i12;
                i16 = Integer.parseInt(m.b(str, i13, iE, "", false, false, false, false, 248));
                if (1 <= i16) {
                    i16 = -1;
                } else {
                    i16 = -1;
                }
                this.f464e = i16;
                if (i16 != -1) {
                    StringBuilder sb4 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring4 = str.substring(i13, iE);
                    v4.d.l(strSubstring4, str2);
                    sb4.append(strSubstring4);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                i14 = i15;
            } else {
                i14 = i12;
                this.f463d = v4.d.r0(m.g(str, i10, i14, false, 4));
                String str5 = this.f460a;
                v4.d.j(str5);
                this.f464e = m.c(str5);
            }
            if (this.f463d != null) {
                StringBuilder sb5 = new StringBuilder("Invalid URL host: \"");
                String strSubstring5 = str.substring(i10, i14);
                v4.d.l(strSubstring5, str2);
                sb5.append(strSubstring5);
                sb5.append('\"');
                throw new IllegalArgumentException(sb5.toString().toString());
            }
            iL = iE;
        } else {
            this.f461b = rVar.e();
            this.f462c = rVar.a();
            this.f463d = rVar.f473e;
            this.f464e = rVar.f474f;
            arrayList4.clear();
            arrayList4.addAll(rVar.c());
            if (iL == iM || str.charAt(iL) == '#') {
                String strD = rVar.d();
                this.f466g = strD != null ? m.h(m.b(strD, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
            }
            arrayList = arrayList4;
        }
        int iE2 = b8.c.e(str, "?#", iL, iM);
        if (iL != iE2) {
            char cCharAt5 = str.charAt(iL);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList2 = arrayList;
                arrayList2.clear();
                arrayList2.add("");
                iL++;
            } else {
                arrayList2 = arrayList;
                arrayList2.set(arrayList.size() - 1, "");
            }
            while (iL < iE2) {
                int iE3 = b8.c.e(str, "/\\", iL, iE2);
                boolean z11 = iE3 < iE2;
                ArrayList arrayList5 = arrayList2;
                String strB2 = m.b(str, iL, iE3, " \"<>^`{}|/\\?#", true, false, false, false, 240);
                if (v4.d.c(strB2, ".") || r7.i.C0(strB2, "%2e")) {
                    arrayList3 = arrayList5;
                } else if (v4.d.c(strB2, "..") || r7.i.C0(strB2, "%2e.") || r7.i.C0(strB2, ".%2e") || r7.i.C0(strB2, "%2e%2e")) {
                    arrayList3 = arrayList5;
                    if (((String) arrayList3.remove(arrayList3.size() - 1)).length() == 0 && (!arrayList3.isEmpty())) {
                        arrayList3.set(arrayList3.size() - 1, "");
                    } else {
                        arrayList3.add("");
                    }
                } else {
                    arrayList3 = arrayList5;
                    if (((CharSequence) arrayList3.get(arrayList5.size() - 1)).length() == 0) {
                        arrayList3.set(arrayList3.size() - 1, strB2);
                    } else {
                        arrayList3.add(strB2);
                    }
                    if (z11) {
                        arrayList3.add("");
                    }
                }
                iL = z11 ? iE3 + 1 : iE3;
                arrayList2 = arrayList3;
            }
        }
        if (iE2 < iM && str.charAt(iE2) == '?') {
            int iD2 = b8.c.d(str, '#', iE2, iM);
            this.f466g = m.h(m.b(str, iE2 + 1, iD2, " \"'<>#", true, false, true, false, 208));
            iE2 = iD2;
        }
        if (iE2 >= iM || str.charAt(iE2) != '#') {
            return;
        }
        this.f467h = m.b(str, iE2 + 1, iM, "", true, false, false, true, 176);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = this.f460a;
        if (str2 != null) {
            sb.append(str2);
            str = "://";
        } else {
            str = "//";
        }
        sb.append(str);
        if (this.f461b.length() > 0 || this.f462c.length() > 0) {
            sb.append(this.f461b);
            if (this.f462c.length() > 0) {
                sb.append(':');
                sb.append(this.f462c);
            }
            sb.append('@');
        }
        String str3 = this.f463d;
        if (str3 != null) {
            if (r7.i.z0(str3, ':')) {
                sb.append('[');
                sb.append(this.f463d);
                sb.append(']');
            } else {
                sb.append(this.f463d);
            }
        }
        int i9 = -1;
        if (this.f464e != -1 || this.f460a != null) {
            int iB = b();
            String str4 = this.f460a;
            if (str4 == null) {
                sb.append(':');
                sb.append(iB);
            } else {
                int iHashCode = str4.hashCode();
                if (iHashCode != 3213448) {
                    if (iHashCode == 99617003 && str4.equals("https")) {
                        i9 = 443;
                    }
                } else if (str4.equals("http")) {
                    i9 = 80;
                }
                if (iB != i9) {
                    sb.append(':');
                    sb.append(iB);
                }
            }
        }
        ArrayList arrayList = this.f465f;
        v4.d.m(arrayList, "$this$toPathString");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb.append('/');
            sb.append((String) arrayList.get(i10));
        }
        if (this.f466g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.f466g;
            v4.d.j(arrayList2);
            o7.c cVarM0 = v4.d.m0(v4.d.v0(0, arrayList2.size()), 2);
            int i11 = cVarM0.f6869s;
            int i12 = cVarM0.f6870t;
            int i13 = cVarM0.f6871u;
            if (i13 < 0 ? i11 >= i12 : i11 <= i12) {
                while (true) {
                    String str5 = (String) arrayList2.get(i11);
                    String str6 = (String) arrayList2.get(i11 + 1);
                    if (i11 > 0) {
                        sb.append('&');
                    }
                    sb.append(str5);
                    if (str6 != null) {
                        sb.append('=');
                        sb.append(str6);
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11 += i13;
                }
            }
        }
        if (this.f467h != null) {
            sb.append('#');
            sb.append(this.f467h);
        }
        String string = sb.toString();
        v4.d.l(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
