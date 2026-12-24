package h8;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m8.h f4927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f4928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f4929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f4930d;

    static {
        m8.h hVar = m8.h.f6563v;
        f4927a = j8.k.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f4928b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f4929c = new String[64];
        String[] strArr = new String[256];
        for (int i9 = 0; i9 < 256; i9++) {
            String binaryString = Integer.toBinaryString(i9);
            v4.d.l(binaryString, "Integer.toBinaryString(it)");
            String strReplace = b8.c.g("%8s", binaryString).replace(' ', '0');
            v4.d.l(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
            strArr[i9] = strReplace;
        }
        f4930d = strArr;
        String[] strArr2 = f4929c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i10 = iArr[0];
        strArr2[i10 | 8] = strArr2[i10] + ((Object) "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr2[i11];
            int i13 = iArr[0];
            String[] strArr3 = f4929c;
            int i14 = i13 | i12;
            strArr3[i14] = strArr3[i13] + "|" + strArr3[i12];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i13]);
            sb.append("|");
            strArr3[i14 | 8] = a2.a.q(sb, strArr3[i12], "|PADDED");
        }
        int length = f4929c.length;
        for (int i15 = 0; i15 < length; i15++) {
            String[] strArr4 = f4929c;
            if (strArr4[i15] == null) {
                strArr4[i15] = f4930d[i15];
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    public static String a(boolean z, int i9, int i10, int i11, int i12) {
        String strQ0;
        String str;
        String str2;
        String str3;
        String[] strArr = f4928b;
        String strG = i11 < strArr.length ? strArr[i11] : b8.c.g("0x%02x", Integer.valueOf(i11));
        if (i12 == 0) {
            strQ0 = "";
        } else {
            String[] strArr2 = f4930d;
            if (i11 == 2 || i11 == 3) {
                strQ0 = strArr2[i12];
            } else if (i11 == 4 || i11 == 6) {
                strQ0 = i12 == 1 ? "ACK" : strArr2[i12];
            } else if (i11 == 7 || i11 == 8) {
                strQ0 = strArr2[i12];
            } else {
                String[] strArr3 = f4929c;
                if (i12 < strArr3.length) {
                    str = strArr3[i12];
                    v4.d.j(str);
                } else {
                    str = strArr2[i12];
                }
                if (i11 == 5 && (i12 & 4) != 0) {
                    str2 = "HEADERS";
                    str3 = "PUSH_PROMISE";
                } else if (i11 != 0 || (i12 & 32) == 0) {
                    strQ0 = str;
                } else {
                    str2 = "PRIORITY";
                    str3 = "COMPRESSED";
                }
                strQ0 = r7.i.Q0(str, str2, str3);
            }
        }
        return b8.c.g("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i9), Integer.valueOf(i10), strG, strQ0);
    }
}
