package r0;

import s7.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f7777a = z.c(0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f7778b = 0;

    public static final boolean a(long j5, long j9) {
        return j5 == j9;
    }

    public static final float b(long j5) {
        return Float.intBitsToFloat((int) (j5 >> 32));
    }

    public static final float c(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static String d(long j5) {
        StringBuilder sb;
        float fC;
        if (b(j5) == c(j5)) {
            sb = new StringBuilder("CornerRadius.circular(");
            fC = b(j5);
        } else {
            sb = new StringBuilder("CornerRadius.elliptical(");
            sb.append(q4.a.H0(b(j5)));
            sb.append(", ");
            fC = c(j5);
        }
        sb.append(q4.a.H0(fC));
        sb.append(')');
        return sb.toString();
    }
}
