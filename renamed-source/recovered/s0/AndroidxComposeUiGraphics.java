// [reconstructed] Original obfuscated name: s0.r
// [reconstructed] Recovered name: recovered.s0.AndroidxComposeUiGraphics (confidence: Tinggi)
// [reconstructed] Evidence: toString `Color(`, field long warna; `r.f8398c` dipakai warna ikon/teks
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s0;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidxComposeUiGraphics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f8397b = androidx.compose.ui.graphics.a.b(4278190080L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f8398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f8399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f8400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f8401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f8402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f8403h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8404a;

    static {
        androidx.compose.ui.graphics.a.b(4282664004L);
        androidx.compose.ui.graphics.a.b(4287137928L);
        androidx.compose.ui.graphics.a.b(4291611852L);
        f8398c = androidx.compose.ui.graphics.a.b(4294967295L);
        f8399d = androidx.compose.ui.graphics.a.b(4294901760L);
        androidx.compose.ui.graphics.a.b(4278255360L);
        f8400e = androidx.compose.ui.graphics.a.b(4278190335L);
        androidx.compose.ui.graphics.a.b(4294967040L);
        androidx.compose.ui.graphics.a.b(4278255615L);
        androidx.compose.ui.graphics.a.b(4294902015L);
        f8401f = ((long) 0) << 32;
        f8402g = androidx.compose.ui.graphics.a.a(0.0f, 0.0f, 0.0f, 0.0f, t0.e.f8736s);
    }

    public /* synthetic */ AndroidxComposeUiGraphics(long j5) {
        this.f8404a = j5;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    public static final long a(long j5, t0.d dVar) {
        t0.h fVar;
        long j9;
        t0.h hVar;
        recovered.v4.DiDalamnyaXLong.m(dVar, "colorSpace");
        t0.d dVarF = f(j5);
        if (recovered.v4.DiDalamnyaXLong.c(dVar, dVarF)) {
            return j5;
        }
        recovered.v4.DiDalamnyaXLong.m(dVarF, "$this$connect");
        t0.p pVar = t0.e.f8720c;
        if (dVarF == pVar) {
            if (dVar == pVar) {
                fVar = t0.h.f8742e;
            } else if (dVar == t0.e.f8737t) {
                fVar = t0.h.f8743f;
            } else if (dVarF == dVar) {
                t0.f fVar2 = t0.h.f8742e;
                fVar = new t0.f(dVarF, dVarF, 1);
            } else {
                j9 = t0.c.f8710a;
                if (t0.c.a(dVarF.f8716b, j9) || !t0.c.a(dVar.f8716b, j9)) {
                    hVar = new t0.h(dVarF, dVar, 0);
                } else {
                    hVar = new t0.g((t0.p) dVarF, (t0.p) dVar, 0);
                }
                fVar = hVar;
            }
        } else if (dVarF == t0.e.f8737t && dVar == pVar) {
            fVar = t0.h.f8744g;
        } else if (dVarF == dVar) {
            t0.f fVar3 = t0.h.f8742e;
            fVar = new t0.f(dVarF, dVarF, 1);
        } else {
            j9 = t0.c.f8710a;
            if (t0.c.a(dVarF.f8716b, j9)) {
                hVar = new t0.h(dVarF, dVar, 0);
            } else {
                hVar = new t0.h(dVarF, dVar, 0);
            }
            fVar = hVar;
        }
        return fVar.a(h(j5), g(j5), e(j5), d(j5));
    }

    public static long b(long j5, float f9) {
        return androidx.compose.ui.graphics.a.a(h(j5), g(j5), e(j5), f9, f(j5));
    }

    public static final boolean c(long j5, long j9) {
        return j5 == j9;
    }

    public static final float d(long j5) {
        float fU0;
        float f9;
        if ((63 & j5) == 0) {
            fU0 = (float) recovered.v4.DiDalamnyaXLong.u0((j5 >>> 56) & 255);
            f9 = 255.0f;
        } else {
            fU0 = (float) recovered.v4.DiDalamnyaXLong.u0((j5 >>> 6) & 1023);
            f9 = 1023.0f;
        }
        return fU0 / f9;
    }

    public static final float e(long j5) {
        return (63 & j5) == 0 ? ((float) recovered.v4.DiDalamnyaXLong.u0((j5 >>> 32) & 255)) / 255.0f : t.b((short) ((j5 >>> 16) & 65535));
    }

    public static final t0.d f(long j5) {
        float[] fArr = t0.e.f8718a;
        return t0.e.f8738u[(int) (j5 & 63)];
    }

    public static final float g(long j5) {
        return (63 & j5) == 0 ? ((float) recovered.v4.DiDalamnyaXLong.u0((j5 >>> 40) & 255)) / 255.0f : t.b((short) ((j5 >>> 32) & 65535));
    }

    public static final float h(long j5) {
        long j9 = 63 & j5;
        long j10 = j5 >>> 48;
        return j9 == 0 ? ((float) recovered.v4.DiDalamnyaXLong.u0(j10 & 255)) / 255.0f : t.b((short) (j10 & 65535));
    }

    public static String i(long j5) {
        return "Color(" + h(j5) + ", " + g(j5) + ", " + e(j5) + ", " + d(j5) + ", " + f(j5).f8715a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f8404a == ((r) obj).f8404a;
        }
        return false;
    }

    public final int hashCode() {
        return y6.j.a(this.f8404a);
    }

    public final String toString() {
        return i(this.f8404a);
    }
}
