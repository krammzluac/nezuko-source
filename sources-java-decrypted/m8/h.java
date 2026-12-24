package m8;

import java.io.Serializable;
import java.util.Arrays;
import r.y1;
import s7.z;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public class h implements Serializable, Comparable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final h f6563v = new h(new byte[0]);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public transient int f6564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public transient String f6565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final byte[] f6566u;

    public h(byte[] bArr) {
        v4.d.m(bArr, "data");
        this.f6566u = bArr;
    }

    public String a() {
        byte[] bArr = a.f6548a;
        byte[] bArr2 = this.f6566u;
        v4.d.m(bArr2, "$this$encodeBase64");
        v4.d.m(bArr, "map");
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            byte b9 = bArr2[i9];
            int i11 = i9 + 2;
            byte b10 = bArr2[i9 + 1];
            i9 += 3;
            byte b11 = bArr2[i11];
            bArr3[i10] = bArr[(b9 & 255) >> 2];
            bArr3[i10 + 1] = bArr[((b9 & 3) << 4) | ((b10 & 255) >> 4)];
            int i12 = i10 + 3;
            bArr3[i10 + 2] = bArr[((b10 & 15) << 2) | ((b11 & 255) >> 6)];
            i10 += 4;
            bArr3[i12] = bArr[b11 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b12 = bArr2[i9];
            bArr3[i10] = bArr[(b12 & 255) >> 2];
            bArr3[i10 + 1] = bArr[(b12 & 3) << 4];
            byte b13 = (byte) 61;
            bArr3[i10 + 2] = b13;
            bArr3[i10 + 3] = b13;
        } else if (length2 == 2) {
            int i13 = i9 + 1;
            byte b14 = bArr2[i9];
            byte b15 = bArr2[i13];
            bArr3[i10] = bArr[(b14 & 255) >> 2];
            bArr3[i10 + 1] = bArr[((b14 & 3) << 4) | ((b15 & 255) >> 4)];
            bArr3[i10 + 2] = bArr[(b15 & 15) << 2];
            bArr3[i10 + 3] = (byte) 61;
        }
        return new String(bArr3, r7.a.f7989a);
    }

    public int b() {
        return this.f6566u.length;
    }

    public String c() {
        byte[] bArr = this.f6566u;
        char[] cArr = new char[bArr.length * 2];
        int i9 = 0;
        for (byte b9 : bArr) {
            int i10 = i9 + 1;
            char[] cArr2 = n8.b.f6765a;
            cArr[i9] = cArr2[(b9 >> 4) & 15];
            i9 += 2;
            cArr[i10] = cArr2[b9 & 15];
        }
        return new String(cArr);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002c A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h hVar = (h) obj;
        v4.d.m(hVar, "other");
        int iB = b();
        int iB2 = hVar.b();
        int iMin = Math.min(iB, iB2);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iE = e(i9) & 255;
            int iE2 = hVar.e(i9) & 255;
            if (iE != iE2) {
                if (iE < iE2) {
                    return -1;
                }
                return 1;
            }
        }
        if (iB == iB2) {
            return 0;
        }
        if (iB < iB2) {
            return -1;
        }
        return 1;
    }

    public byte[] d() {
        return this.f6566u;
    }

    public byte e(int i9) {
        return this.f6566u[i9];
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            int iB = hVar.b();
            byte[] bArr = this.f6566u;
            if (iB == bArr.length && hVar.f(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public boolean f(int i9, int i10, int i11, byte[] bArr) {
        v4.d.m(bArr, "other");
        if (i9 >= 0) {
            byte[] bArr2 = this.f6566u;
            if (i9 <= bArr2.length - i11 && i10 >= 0 && i10 <= bArr.length - i11 && z.l(i9, i10, i11, bArr2, bArr)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(h hVar, int i9) {
        v4.d.m(hVar, "other");
        return hVar.f(0, 0, i9, this.f6566u);
    }

    public h h() {
        byte b9;
        int i9 = 0;
        while (true) {
            byte[] bArr = this.f6566u;
            if (i9 >= bArr.length) {
                return this;
            }
            byte b10 = bArr[i9];
            byte b11 = (byte) 65;
            if (b10 >= b11 && b10 <= (b9 = (byte) 90)) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                v4.d.l(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i9] = (byte) (b10 + 32);
                for (int i10 = i9 + 1; i10 < bArrCopyOf.length; i10++) {
                    byte b12 = bArrCopyOf[i10];
                    if (b12 >= b11 && b12 <= b9) {
                        bArrCopyOf[i10] = (byte) (b12 + 32);
                    }
                }
                return new h(bArrCopyOf);
            }
            i9++;
        }
    }

    public int hashCode() {
        int i9 = this.f6564s;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = Arrays.hashCode(this.f6566u);
        this.f6564s = iHashCode;
        return iHashCode;
    }

    public final String i() {
        String str = this.f6565t;
        if (str != null) {
            return str;
        }
        byte[] bArrD = d();
        v4.d.m(bArrD, "$this$toUtf8String");
        String str2 = new String(bArrD, r7.a.f7989a);
        this.f6565t = str2;
        return str2;
    }

    public void j(e eVar, int i9) {
        v4.d.m(eVar, "buffer");
        eVar.t(0, this.f6566u, i9);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c A[EDGE_INSN: B:22:0x003c->B:181:0x01a8 BREAK  A[LOOP:0: B:6:0x000f->B:241:0x000f]] */
    public String toString() {
        StringBuilder sb;
        StringBuilder sb2;
        h hVar;
        byte b9;
        int i9;
        byte[] bArr = this.f6566u;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        loop0: while (i10 < length) {
            byte b10 = bArr[i10];
            if (b10 < 0) {
                if ((b10 >> 5) != -2) {
                    if ((b10 >> 4) != -2) {
                        if ((b10 >> 3) != -2) {
                            if (i12 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                        int i13 = i10 + 3;
                        if (length > i13) {
                            byte b11 = bArr[i10 + 1];
                            if ((b11 & 192) != 128) {
                                if (i12 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            byte b12 = bArr[i10 + 2];
                            if ((b12 & 192) != 128) {
                                if (i12 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            byte b13 = bArr[i13];
                            if ((b13 & 192) != 128) {
                                if (i12 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            int i14 = (((b13 ^ 3678080) ^ (b12 << 6)) ^ (b11 << 12)) ^ (b10 << 18);
                            if (i14 <= 1114111) {
                                if (55296 > i14 || 57343 < i14) {
                                    if (i14 >= 65536) {
                                        i9 = i12 + 1;
                                        if (i12 == 64) {
                                            break;
                                        }
                                        if ((i14 != 10 && i14 != 13 && ((i14 >= 0 && 31 >= i14) || (127 <= i14 && 159 >= i14))) || i14 == 65533) {
                                            i11 = -1;
                                            break;
                                        }
                                        i11 += i14 < 65536 ? 1 : 2;
                                        i10 += 4;
                                        i12 = i9;
                                    } else {
                                        if (i12 == 64) {
                                            break;
                                        }
                                        i11 = -1;
                                        break;
                                    }
                                } else {
                                    if (i12 == 64) {
                                        break;
                                    }
                                    i11 = -1;
                                    break;
                                }
                            } else {
                                if (i12 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                        } else {
                            if (i12 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                    } else {
                        int i15 = i10 + 2;
                        if (length > i15) {
                            byte b14 = bArr[i10 + 1];
                            if ((b14 & 192) != 128) {
                                if (i12 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            byte b15 = bArr[i15];
                            if ((b15 & 192) != 128) {
                                if (i12 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            int i16 = ((b15 ^ (-123008)) ^ (b14 << 6)) ^ (b10 << 12);
                            if (i16 >= 2048) {
                                if (55296 > i16 || 57343 < i16) {
                                    i9 = i12 + 1;
                                    if (i12 == 64) {
                                        break;
                                    }
                                    if ((i16 != 10 && i16 != 13 && ((i16 >= 0 && 31 >= i16) || (127 <= i16 && 159 >= i16))) || i16 == 65533) {
                                        i11 = -1;
                                        break;
                                    }
                                    i11 += i16 < 65536 ? 1 : 2;
                                    i10 += 3;
                                    i12 = i9;
                                } else {
                                    if (i12 == 64) {
                                        break;
                                    }
                                    i11 = -1;
                                    break;
                                }
                            } else {
                                if (i12 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                        } else {
                            if (i12 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                    }
                } else {
                    int i17 = i10 + 1;
                    if (length > i17) {
                        byte b16 = bArr[i17];
                        if ((b16 & 192) != 128) {
                            if (i12 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                        int i18 = (b16 ^ 3968) ^ (b10 << 6);
                        if (i18 >= 128) {
                            i9 = i12 + 1;
                            if (i12 == 64) {
                                break;
                            }
                            if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && 31 >= i18) || (127 <= i18 && 159 >= i18))) || i18 == 65533) {
                                i11 = -1;
                                break;
                            }
                            i11 += i18 < 65536 ? 1 : 2;
                            i10 += 2;
                            i12 = i9;
                        } else {
                            if (i12 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                    } else {
                        if (i12 == 64) {
                            break;
                        }
                        i11 = -1;
                        break;
                    }
                }
            } else {
                int i19 = i12 + 1;
                if (i12 == 64) {
                    break;
                }
                if ((b10 == 10 || b10 == 13 || ((b10 < 0 || 31 < b10) && (127 > b10 || 159 < b10))) && b10 != 65533) {
                    i11 += b10 < 65536 ? 1 : 2;
                    i10++;
                    while (true) {
                        i12 = i19;
                        if (i10 < length && (b9 = bArr[i10]) >= 0) {
                            i10++;
                            i19 = i12 + 1;
                            if (i12 == 64) {
                                break loop0;
                            }
                            if ((b9 == 10 || b9 == 13 || ((b9 < 0 || 31 < b9) && (127 > b9 || 159 < b9))) && b9 != 65533) {
                                i11 += b9 < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i11 = -1;
                break;
            }
        }
        if (i11 != -1) {
            String strI = i();
            String strSubstring = strI.substring(0, i11);
            v4.d.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String strQ0 = r7.i.Q0(r7.i.Q0(r7.i.Q0(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i11 >= strI.length()) {
                sb = new StringBuilder("[text=");
                sb.append(strQ0);
                sb.append(']');
                return sb.toString();
            }
            sb2 = new StringBuilder("[size=");
            sb2.append(bArr.length);
            sb2.append(" text=");
            sb2.append(strQ0);
            sb2.append("…]");
            return sb2.toString();
        }
        if (bArr.length <= 64) {
            sb = new StringBuilder("[hex=");
            sb.append(c());
            sb.append(']');
            return sb.toString();
        }
        sb2 = new StringBuilder("[size=");
        sb2.append(bArr.length);
        sb2.append(" hex=");
        if (64 > bArr.length) {
            throw new IllegalArgumentException(y1.i(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        if (64 == bArr.length) {
            hVar = this;
        } else {
            c6.f(64, bArr.length);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 64);
            v4.d.l(bArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
            hVar = new h(bArrCopyOfRange);
        }
        sb2.append(hVar.c());
        sb2.append("…]");
        return sb2.toString();
    }
}
