package a8;

import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 implements Closeable {
    public final Charset a() {
        t tVarB;
        z zVar = (z) this;
        String str = null;
        int i9 = zVar.f520s;
        Object obj = zVar.f523v;
        switch (i9) {
            case 0:
                tVarB = (t) obj;
                break;
            default:
                String str2 = (String) obj;
                if (str2 == null) {
                    tVarB = null;
                } else {
                    Pattern pattern = t.f478c;
                    try {
                        tVarB = s4.h.B(str2);
                    } catch (IllegalArgumentException unused) {
                        tVarB = null;
                    }
                }
                break;
        }
        if (tVarB != null) {
            Charset charsetForName = r7.a.f7989a;
            String[] strArr = tVarB.f481b;
            v4.d.m(strArr, "<this>");
            o7.c cVarM0 = v4.d.m0(new o7.e(0, strArr.length - 1, 1), 2);
            int i10 = cVarM0.f6869s;
            int i11 = cVarM0.f6870t;
            int i12 = cVarM0.f6871u;
            if (i12 < 0 ? i10 >= i11 : i10 <= i11) {
                while (true) {
                    if (r7.i.C0(strArr[i10], "charset")) {
                        str = strArr[i10 + 1];
                    } else if (i10 != i11) {
                        i10 += i12;
                    }
                }
            }
            if (str != null) {
                try {
                    charsetForName = Charset.forName(str);
                } catch (IllegalArgumentException unused2) {
                }
            }
            if (charsetForName != null) {
                return charsetForName;
            }
        }
        return r7.a.f7989a;
    }

    public final String b() throws IOException {
        m8.g gVar = ((z) this).f522u;
        try {
            String strE = gVar.E(b8.c.p(gVar, a()));
            i8.d.l(gVar, null);
            return strE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                i8.d.l(gVar, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b8.c.b(((z) this).f522u);
    }
}
