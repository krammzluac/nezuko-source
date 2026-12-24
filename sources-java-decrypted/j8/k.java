package j8;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import s7.z;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final String a(byte[] bArr, byte[][] bArr2, int i9) {
        int i10;
        boolean z;
        int i11;
        int i12;
        byte[] bArr3 = PublicSuffixDatabase.f6877e;
        int length = bArr.length;
        int i13 = 0;
        while (i13 < length) {
            int i14 = (i13 + length) / 2;
            while (i14 > -1 && bArr[i14] != ((byte) 10)) {
                i14--;
            }
            int i15 = i14 + 1;
            int i16 = 1;
            while (true) {
                i10 = i15 + i16;
                if (bArr[i10] == ((byte) 10)) {
                    break;
                }
                i16++;
            }
            int i17 = i10 - i15;
            int i18 = i9;
            boolean z8 = false;
            int i19 = 0;
            int i20 = 0;
            while (true) {
                if (z8) {
                    i11 = 46;
                    z = false;
                } else {
                    byte b9 = bArr2[i18][i19];
                    byte[] bArr4 = b8.c.f2346a;
                    int i21 = b9 & 255;
                    z = z8;
                    i11 = i21;
                }
                byte b10 = bArr[i15 + i20];
                byte[] bArr5 = b8.c.f2346a;
                i12 = i11 - (b10 & 255);
                if (i12 != 0) {
                    break;
                }
                i20++;
                i19++;
                if (i20 == i17) {
                    break;
                }
                if (bArr2[i18].length != i19) {
                    z8 = z;
                } else {
                    if (i18 == bArr2.length - 1) {
                        break;
                    }
                    i18++;
                    z8 = true;
                    i19 = -1;
                }
            }
            if (i12 >= 0) {
                if (i12 <= 0) {
                    int i22 = i17 - i20;
                    int length2 = bArr2[i18].length - i19;
                    int length3 = bArr2.length;
                    for (int i23 = i18 + 1; i23 < length3; i23++) {
                        length2 += bArr2[i23].length;
                    }
                    if (length2 >= i22) {
                        if (length2 <= i22) {
                            Charset charset = StandardCharsets.UTF_8;
                            v4.d.l(charset, "UTF_8");
                            return new String(bArr, i15, i17, charset);
                        }
                    }
                }
                i13 = i10 + 1;
            }
            length = i14;
        }
        return null;
    }

    public static m8.h b(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            bArr[i9] = (byte) (n8.b.a(str.charAt(i10 + 1)) + (n8.b.a(str.charAt(i10)) << 4));
        }
        return new m8.h(bArr);
    }

    public static m8.h c(String str) {
        v4.d.m(str, "$this$encodeUtf8");
        byte[] bytes = str.getBytes(r7.a.f7989a);
        v4.d.l(bytes, "(this as java.lang.String).getBytes(charset)");
        m8.h hVar = new m8.h(bytes);
        hVar.f6565t = str;
        return hVar;
    }

    public static m8.h d(byte[] bArr) {
        m8.h hVar = m8.h.f6563v;
        int length = bArr.length;
        z.u(bArr.length, 0, length);
        c6.f(length, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, length);
        v4.d.l(bArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return new m8.h(bArrCopyOfRange);
    }
}
