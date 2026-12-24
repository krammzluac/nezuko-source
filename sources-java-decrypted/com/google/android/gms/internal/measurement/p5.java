package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class p5 implements Serializable, Iterable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final q5 f3091t = new q5(e6.f2812b);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final q0 f3092u = new q0();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3093s;

    public static int g(int i9, int i10, int i11) {
        int i12 = i10 - i9;
        if ((i9 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i9 < 0) {
            throw new IndexOutOfBoundsException(a2.a.l("Beginning index: ", i9, " < 0"));
        }
        if (i10 < i9) {
            throw new IndexOutOfBoundsException(a2.a.m("Beginning index larger than ending index: ", i9, ", ", i10));
        }
        throw new IndexOutOfBoundsException(a2.a.m("End index: ", i10, " >= ", i11));
    }

    public static q5 h(int i9, byte[] bArr, int i10) {
        g(i9, i9 + i10, bArr.length);
        f3092u.getClass();
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i9, bArr2, 0, i10);
        return new q5(bArr2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int hashCode() {
        int i9 = this.f3093s;
        if (i9 == 0) {
            int iO = o();
            q5 q5Var = (q5) this;
            int iP = q5Var.p();
            int i10 = iO;
            for (int i11 = iP; i11 < iP + iO; i11++) {
                i10 = (i10 * 31) + q5Var.f3106v[i11];
            }
            i9 = i10 == 0 ? 1 : i10;
            this.f3093s = i9;
        }
        return i9;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        q5 o5Var;
        String strN;
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(o());
        if (o() <= 50) {
            strN = z5.t(this);
        } else {
            q5 q5Var = (q5) this;
            int iG = g(0, 47, q5Var.o());
            if (iG == 0) {
                o5Var = f3091t;
            } else {
                o5Var = new o5(q5Var.p(), q5Var.f3106v, iG);
            }
            strN = a2.a.n(z5.t(o5Var), "...");
        }
        objArr[2] = strN;
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract byte f(int i9);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new m5(this);
    }

    public abstract byte n(int i9);

    public abstract int o();
}
