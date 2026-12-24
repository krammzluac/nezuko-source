package s0;

/* JADX INFO: loaded from: classes.dex */
public abstract class t implements Comparable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final j6.d f8407s = new j6.d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final float f8408t;

    static {
        a(1.0f);
        a(-1.0f);
        f8408t = Float.intBitsToFloat(1056964608);
    }

    public static short a(float f9) {
        int i9;
        f8407s.getClass();
        int iFloatToRawIntBits = Float.floatToRawIntBits(f9);
        int i10 = iFloatToRawIntBits >>> 31;
        int i11 = (iFloatToRawIntBits >>> 23) & 255;
        int i12 = 8388607 & iFloatToRawIntBits;
        int i13 = 31;
        int i14 = 0;
        if (i11 != 255) {
            int i15 = i11 - 112;
            if (i15 >= 31) {
                i13 = 49;
            } else {
                if (i15 > 0) {
                    i14 = i12 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i9 = (((i15 << 10) | i14) + 1) | (i10 << 15);
                    } else {
                        i13 = i15;
                    }
                    return (short) i9;
                }
                if (i15 >= -10) {
                    int i16 = (8388608 | i12) >> (1 - i15);
                    if ((i16 & 4096) != 0) {
                        i16 += 8192;
                    }
                    i14 = i16 >> 13;
                }
                i13 = 0;
            }
        } else if (i12 != 0) {
            i14 = 512;
        }
        i9 = (i10 << 15) | (i13 << 10) | i14;
        return (short) i9;
    }

    public static final float b(short s6) {
        int i9;
        int i10;
        int i11 = Short.MIN_VALUE & s6;
        int i12 = ((65535 & s6) >>> 10) & 31;
        int i13 = s6 & 1023;
        if (i12 != 0) {
            int i14 = i13 << 13;
            if (i12 == 31) {
                if (i14 != 0) {
                    i14 |= 4194304;
                }
                i9 = i14;
                i10 = 255;
            } else {
                int i15 = i12 + 112;
                i9 = i14;
                i10 = i15;
            }
        } else {
            if (i13 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i13 + 1056964608) - f8408t;
                return i11 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i10 = 0;
            i9 = 0;
        }
        return Float.intBitsToFloat((i10 << 23) | (i11 << 16) | i9);
    }
}
