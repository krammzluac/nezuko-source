package n8;

import java.io.EOFException;
import m8.e;
import m8.m;
import m8.p;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f6764a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(r7.a.f7989a);
        d.l(bytes, "(this as java.lang.String).getBytes(charset)");
        f6764a = bytes;
    }

    public static final String a(e eVar, long j5) throws EOFException {
        d.m(eVar, "$this$readUtf8Line");
        if (j5 > 0) {
            long j9 = j5 - 1;
            if (eVar.b(j9) == ((byte) 13)) {
                String strG = eVar.g(j9, r7.a.f7989a);
                eVar.l(2L);
                return strG;
            }
        }
        String strG2 = eVar.g(j5, r7.a.f7989a);
        eVar.l(1L);
        return strG2;
    }

    public static final int b(e eVar, m mVar, boolean z) {
        int i9;
        int i10;
        p pVar;
        byte[] bArr;
        int i11;
        d.m(eVar, "$this$selectPrefix");
        d.m(mVar, "options");
        p pVar2 = eVar.f6561s;
        int i12 = -2;
        if (pVar2 == null) {
            return z ? -2 : -1;
        }
        int i13 = pVar2.f6587b;
        int i14 = pVar2.f6588c;
        byte[] bArr2 = pVar2.f6586a;
        p pVar3 = pVar2;
        int i15 = 0;
        int i16 = -1;
        loop0: while (true) {
            int i17 = i15 + 1;
            int[] iArr = mVar.f6579t;
            int i18 = iArr[i15];
            int i19 = i15 + 2;
            int i20 = iArr[i17];
            if (i20 != -1) {
                i16 = i20;
            }
            if (pVar3 == null) {
                break;
            }
            if (i18 >= 0) {
                int i21 = i13 + 1;
                int i22 = bArr2[i13] & 255;
                int i23 = i19 + i18;
                while (i19 != i23) {
                    if (i22 == iArr[i19]) {
                        i9 = iArr[i19 + i18];
                        if (i21 == i14) {
                            pVar3 = pVar3.f6591f;
                            d.j(pVar3);
                            i10 = pVar3.f6587b;
                            i14 = pVar3.f6588c;
                            bArr2 = pVar3.f6586a;
                            if (pVar3 == pVar2) {
                                pVar3 = null;
                            }
                        } else {
                            i10 = i21;
                        }
                    } else {
                        i19++;
                    }
                }
                return i16;
            }
            int i24 = (i18 * (-1)) + i19;
            while (true) {
                int i25 = i13 + 1;
                int i26 = i19 + 1;
                if ((bArr2[i13] & 255) != iArr[i19]) {
                    return i16;
                }
                boolean z8 = i26 == i24;
                if (i25 == i14) {
                    d.j(pVar3);
                    p pVar4 = pVar3.f6591f;
                    d.j(pVar4);
                    i11 = pVar4.f6587b;
                    int i27 = pVar4.f6588c;
                    bArr = pVar4.f6586a;
                    if (pVar4 != pVar2) {
                        pVar = pVar4;
                        i14 = i27;
                    } else {
                        if (!z8) {
                            break loop0;
                        }
                        i14 = i27;
                        pVar = null;
                    }
                } else {
                    pVar = pVar3;
                    bArr = bArr2;
                    i11 = i25;
                }
                if (z8) {
                    i9 = iArr[i26];
                    i10 = i11;
                    bArr2 = bArr;
                    pVar3 = pVar;
                    break;
                }
                i13 = i11;
                bArr2 = bArr;
                pVar3 = pVar;
                i19 = i26;
            }
            if (i9 >= 0) {
                return i9;
            }
            i15 = -i9;
            i13 = i10;
            i12 = -2;
        }
        return z ? i12 : i16;
    }
}
