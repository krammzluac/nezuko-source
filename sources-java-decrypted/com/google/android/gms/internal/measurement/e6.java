package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class e6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f2811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f2812b;

    static {
        Charset.forName("US-ASCII");
        f2811a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f2812b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length < 0) {
                throw j6.b();
            }
            int i9 = (0 - 0) + length;
            if (i9 < 0) {
                throw j6.c();
            }
            if (i9 > Integer.MAX_VALUE) {
                throw j6.d();
            }
        } catch (j6 e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public static int a(long j5) {
        return (int) (j5 ^ (j5 >>> 32));
    }
}
