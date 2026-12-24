package okhttp3.internal.publicsuffix;

import a2.a;
import i8.n;
import j8.k;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import m8.j;
import m8.l;
import m8.v;
import q7.b;
import q7.c;
import q7.g;
import r7.i;
import v4.d;
import z6.o;
import z6.q;

/* JADX INFO: loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f6877e = {(byte) 42};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f6878f = d.T("*");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PublicSuffixDatabase f6879g = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f6880a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f6881b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f6882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f6883d;

    public static List c(String str) {
        List listS0 = i.S0(str, new char[]{'.'});
        if (!d.c((String) o.J0(listS0), "")) {
            return listS0;
        }
        List list = listS0;
        int size = listS0.size() - 1;
        return o.P0(list, size >= 0 ? size : 0);
    }

    public final String a(String str) {
        String strA;
        String strA2;
        String strA3;
        List listS0;
        String unicode = IDN.toUnicode(str);
        d.l(unicode, "unicodeDomain");
        List listC = c(unicode);
        int i9 = 0;
        if (this.f6880a.get() || !this.f6880a.compareAndSet(false, true)) {
            try {
                this.f6881b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e9) {
                        n nVar = n.f5268a;
                        n.f5268a.getClass();
                        n.i("Failed to read public suffix list", 5, e9);
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.f6882c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        int size = listC.size();
        byte[][] bArr = new byte[size][];
        for (int i10 = 0; i10 < size; i10++) {
            String str2 = (String) listC.get(i10);
            Charset charset = StandardCharsets.UTF_8;
            d.l(charset, "UTF_8");
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str2.getBytes(charset);
            d.l(bytes, "(this as java.lang.String).getBytes(charset)");
            bArr[i10] = bytes;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                strA = null;
                break;
            }
            byte[] bArr2 = this.f6882c;
            if (bArr2 == null) {
                d.q0("publicSuffixListBytes");
                throw null;
            }
            strA = k.a(bArr2, bArr, i11);
            if (strA != null) {
                break;
            }
            i11++;
        }
        if (size <= 1) {
            strA2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                strA2 = null;
                break;
            }
            bArr3[i12] = f6877e;
            byte[] bArr4 = this.f6882c;
            if (bArr4 == null) {
                d.q0("publicSuffixListBytes");
                throw null;
            }
            strA2 = k.a(bArr4, bArr3, i12);
            if (strA2 != null) {
                break;
            }
            i12++;
        }
        if (strA2 == null) {
            strA3 = null;
            break;
        }
        int i13 = size - 1;
        int i14 = 0;
        while (true) {
            if (i14 >= i13) {
                strA3 = null;
                break;
            }
            byte[] bArr5 = this.f6883d;
            if (bArr5 == null) {
                d.q0("publicSuffixExceptionListBytes");
                throw null;
            }
            strA3 = k.a(bArr5, bArr, i14);
            if (strA3 != null) {
                break;
            }
            i14++;
        }
        if (strA3 != null) {
            listS0 = i.S0("!".concat(strA3), new char[]{'.'});
        } else if (strA == null && strA2 == null) {
            listS0 = f6878f;
        } else {
            List listS1 = q.f11103s;
            List listS2 = strA != null ? i.S0(strA, new char[]{'.'}) : listS1;
            if (strA2 != null) {
                listS1 = i.S0(strA2, new char[]{'.'});
            }
            listS0 = listS2.size() > listS1.size() ? listS2 : listS1;
        }
        if (listC.size() == listS0.size() && ((String) listS0.get(0)).charAt(0) != '!') {
            return null;
        }
        char cCharAt = ((String) listS0.get(0)).charAt(0);
        int size2 = listC.size();
        int size3 = listS0.size();
        if (cCharAt != '!') {
            size3++;
        }
        int i15 = size2 - size3;
        g nVar2 = new z6.n(0, c(str));
        if (i15 < 0) {
            throw new IllegalArgumentException(a.l("Requested element count ", i15, " is less than zero.").toString());
        }
        if (i15 != 0) {
            nVar2 = nVar2 instanceof c ? ((c) nVar2).a(i15) : new b(nVar2, i15);
        }
        d.m(nVar2, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        for (Object obj : nVar2) {
            i9++;
            if (i9 > 1) {
                sb.append((CharSequence) ".");
            }
            d.a(sb, obj, null);
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        d.l(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public final void b() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream != null) {
            Logger logger = l.f6577a;
            m8.o oVar = new m8.o(new j(new m8.c(resourceAsStream, new v())));
            try {
                long jR = oVar.r();
                oVar.w(jR);
                byte[] bArrF = oVar.f6583s.f(jR);
                long jR2 = oVar.r();
                oVar.w(jR2);
                byte[] bArrF2 = oVar.f6583s.f(jR2);
                i8.d.l(oVar, null);
                synchronized (this) {
                    this.f6882c = bArrF;
                    this.f6883d = bArrF2;
                }
                this.f6881b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    i8.d.l(oVar, th);
                    throw th2;
                }
            }
        }
    }
}
