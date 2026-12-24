package b8;

import a8.p;
import a8.r;
import a8.t;
import a8.u;
import a8.y;
import a8.z;
import j8.k;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import m8.e;
import m8.g;
import m8.h;
import m8.m;
import m8.v;
import r7.d;
import z6.i;
import z6.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f2346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f2347b = q4.a.p0(new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f2348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f2349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeZone f2350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f2351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f2352g;

    static {
        byte[] bArr = new byte[0];
        f2346a = bArr;
        e eVar = new e();
        eVar.t(0, bArr, 0);
        long j5 = 0;
        f2348c = new z(eVar, (t) null, j5);
        if ((j5 | j5) < 0 || j5 > j5 || j5 - j5 < j5) {
            throw new ArrayIndexOutOfBoundsException();
        }
        h hVar = h.f6563v;
        h[] hVarArr = {k.b("efbbbf"), k.b("feff"), k.b("fffe"), k.b("0000ffff"), k.b("ffff0000")};
        ArrayList arrayList = new ArrayList(new i(hVarArr, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(5);
        for (int i9 = 0; i9 < 5; i9++) {
            h hVar2 = hVarArr[i9];
            arrayList2.add(-1);
        }
        Object[] array = arrayList2.toArray(new Integer[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Integer[] numArr = (Integer[]) array;
        ArrayList arrayListV = v4.d.V((Integer[]) Arrays.copyOf(numArr, numArr.length));
        int i10 = 0;
        int i11 = 0;
        while (i10 < 5) {
            arrayListV.set(v4.d.f(arrayList, hVarArr[i10]), Integer.valueOf(i11));
            i10++;
            i11++;
        }
        if (((h) arrayList.get(0)).b() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
        }
        int i12 = 0;
        while (i12 < arrayList.size()) {
            h hVar3 = (h) arrayList.get(i12);
            int i13 = i12 + 1;
            int i14 = i13;
            while (i14 < arrayList.size()) {
                h hVar4 = (h) arrayList.get(i14);
                hVar4.getClass();
                v4.d.m(hVar3, "prefix");
                if (!hVar4.g(hVar3, hVar3.b())) {
                    break;
                }
                if (hVar4.b() == hVar3.b()) {
                    throw new IllegalArgumentException(("duplicate option: " + hVar4).toString());
                }
                if (((Number) arrayListV.get(i14)).intValue() > ((Number) arrayListV.get(i12)).intValue()) {
                    arrayList.remove(i14);
                    arrayListV.remove(i14);
                } else {
                    i14++;
                }
            }
            i12 = i13;
        }
        e eVar2 = new e();
        v4.d.g(0L, eVar2, 0, arrayList, 0, arrayList.size(), arrayListV);
        int[] iArr = new int[(int) (eVar2.f6562t / ((long) 4))];
        int i15 = 0;
        while (!eVar2.A()) {
            iArr[i15] = eVar2.r();
            i15++;
        }
        Object[] objArrCopyOf = Arrays.copyOf(hVarArr, 5);
        v4.d.l(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        f2349d = new m((h[]) objArrCopyOf, iArr);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        v4.d.j(timeZone);
        f2350e = timeZone;
        f2351f = new d();
        String strO0 = r7.i.O0("okhttp3.", u.class.getName());
        if (strO0.endsWith("Client")) {
            strO0 = strO0.substring(0, strO0.length() - "Client".length());
            v4.d.l(strO0, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        f2352g = strO0;
    }

    public static final boolean a(r rVar, r rVar2) {
        v4.d.m(rVar, "$this$canReuseConnectionFor");
        v4.d.m(rVar2, "other");
        return v4.d.c(rVar.f473e, rVar2.f473e) && rVar.f474f == rVar2.f474f && v4.d.c(rVar.f470b, rVar2.f470b);
    }

    public static final void b(Closeable closeable) {
        v4.d.m(closeable, "$this$closeQuietly");
        try {
            closeable.close();
        } catch (RuntimeException e9) {
            throw e9;
        } catch (Exception unused) {
        }
    }

    public static final void c(Socket socket) {
        try {
            socket.close();
        } catch (AssertionError e9) {
            throw e9;
        } catch (RuntimeException e10) {
            if (!v4.d.c(e10.getMessage(), "bio == null")) {
                throw e10;
            }
        } catch (Exception unused) {
        }
    }

    public static final int d(String str, char c9, int i9, int i10) {
        v4.d.m(str, "$this$delimiterOffset");
        while (i9 < i10) {
            if (str.charAt(i9) == c9) {
                return i9;
            }
            i9++;
        }
        return i10;
    }

    public static final int e(String str, String str2, int i9, int i10) {
        v4.d.m(str, "$this$delimiterOffset");
        while (i9 < i10) {
            if (r7.i.z0(str2, str.charAt(i9))) {
                return i9;
            }
            i9++;
        }
        return i10;
    }

    public static final boolean f(m8.t tVar, TimeUnit timeUnit) {
        v4.d.m(tVar, "$this$discard");
        v4.d.m(timeUnit, "timeUnit");
        try {
            return r(tVar, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String g(String str, Object... objArr) {
        v4.d.m(str, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        v4.d.l(str2, "java.lang.String.format(locale, format, *args)");
        return str2;
    }

    public static final boolean h(String[] strArr, String[] strArr2, Comparator comparator) {
        v4.d.m(strArr, "$this$hasIntersection");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long i(y yVar) {
        String strB = yVar.f518x.b("Content-Length");
        if (strB == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strB);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List j(Object... objArr) {
        v4.d.m(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(v4.d.U(Arrays.copyOf(objArr2, objArr2.length)));
        v4.d.l(listUnmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int k(String str) {
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (v4.d.v(cCharAt, 31) <= 0 || v4.d.v(cCharAt, 127) >= 0) {
                return i9;
            }
        }
        return -1;
    }

    public static final int l(int i9, int i10, String str) {
        while (i9 < i10) {
            char cCharAt = str.charAt(i9);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i9;
            }
            i9++;
        }
        return i10;
    }

    public static final int m(int i9, int i10, String str) {
        int i11 = i10 - 1;
        if (i11 >= i9) {
            while (true) {
                char cCharAt = str.charAt(i11);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i11 + 1;
                }
                if (i11 == i9) {
                    break;
                }
                i11--;
            }
        }
        return i9;
    }

    public static final String[] n(String[] strArr, String[] strArr2, Comparator comparator) {
        v4.d.m(strArr2, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final int o(char c9) {
        if ('0' <= c9 && '9' >= c9) {
            return c9 - '0';
        }
        if ('a' <= c9 && 'f' >= c9) {
            return c9 - 'W';
        }
        if ('A' <= c9 && 'F' >= c9) {
            return c9 - '7';
        }
        return -1;
    }

    public static final Charset p(g gVar, Charset charset) {
        Charset charset2;
        String str;
        Charset charsetForName;
        v4.d.m(gVar, "$this$readBomAsCharset");
        v4.d.m(charset, "default");
        int iP = gVar.p(f2349d);
        if (iP == -1) {
            return charset;
        }
        if (iP == 0) {
            charset2 = StandardCharsets.UTF_8;
            str = "UTF_8";
        } else if (iP == 1) {
            charset2 = StandardCharsets.UTF_16BE;
            str = "UTF_16BE";
        } else {
            if (iP != 2) {
                if (iP == 3) {
                    Charset charset3 = r7.a.f7989a;
                    charsetForName = r7.a.f7991c;
                    if (charsetForName == null) {
                        charsetForName = Charset.forName("UTF-32BE");
                        v4.d.l(charsetForName, "forName(\"UTF-32BE\")");
                        r7.a.f7991c = charsetForName;
                    }
                } else {
                    if (iP != 4) {
                        throw new AssertionError();
                    }
                    Charset charset4 = r7.a.f7989a;
                    charsetForName = r7.a.f7990b;
                    if (charsetForName == null) {
                        charsetForName = Charset.forName("UTF-32LE");
                        v4.d.l(charsetForName, "forName(\"UTF-32LE\")");
                        r7.a.f7990b = charsetForName;
                    }
                }
                return charsetForName;
            }
            charset2 = StandardCharsets.UTF_16LE;
            str = "UTF_16LE";
        }
        v4.d.l(charset2, str);
        return charset2;
    }

    public static final int q(g gVar) {
        v4.d.m(gVar, "$this$readMedium");
        return (gVar.F() & 255) | ((gVar.F() & 255) << 16) | ((gVar.F() & 255) << 8);
    }

    public static final boolean r(m8.t tVar, int i9, TimeUnit timeUnit) {
        v4.d.m(tVar, "$this$skipAll");
        v4.d.m(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = tVar.c().e() ? tVar.c().c() - jNanoTime : Long.MAX_VALUE;
        tVar.c().d(Math.min(jC, timeUnit.toNanos(i9)) + jNanoTime);
        try {
            e eVar = new e();
            while (tVar.C(eVar, 8192L) != -1) {
                eVar.l(eVar.f6562t);
            }
            v vVarC = tVar.c();
            if (jC == Long.MAX_VALUE) {
                vVarC.a();
            } else {
                vVarC.d(jNanoTime + jC);
            }
            return true;
        } catch (InterruptedIOException unused) {
            v vVarC2 = tVar.c();
            if (jC == Long.MAX_VALUE) {
                vVarC2.a();
            } else {
                vVarC2.d(jNanoTime + jC);
            }
            return false;
        } catch (Throwable th) {
            v vVarC3 = tVar.c();
            if (jC == Long.MAX_VALUE) {
                vVarC3.a();
            } else {
                vVarC3.d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final p s(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h8.c cVar = (h8.c) it.next();
            String strI = cVar.f4897b.i();
            String strI2 = cVar.f4898c.i();
            arrayList.add(strI);
            arrayList.add(r7.i.Z0(strI2).toString());
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new p((String[]) array);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public static final String t(r rVar, boolean z) {
        int i9;
        v4.d.m(rVar, "$this$toHostHeader");
        String str = rVar.f473e;
        if (r7.i.A0(str, ":")) {
            str = "[" + str + ']';
        }
        int i10 = rVar.f474f;
        if (!z) {
            String str2 = rVar.f470b;
            v4.d.m(str2, "scheme");
            int iHashCode = str2.hashCode();
            if (iHashCode != 3213448) {
                if (iHashCode == 99617003 && str2.equals("https")) {
                    i9 = 443;
                } else {
                    i9 = -1;
                }
            } else if (str2.equals("http")) {
                i9 = 80;
            } else {
                i9 = -1;
            }
            if (i10 == i9) {
                return str;
            }
        }
        return str + ':' + i10;
    }

    public static final List u(List list) {
        v4.d.m(list, "$this$toImmutableList");
        List listUnmodifiableList = Collections.unmodifiableList(o.T0(list));
        v4.d.l(listUnmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final int v(int i9, String str) {
        if (str != null) {
            try {
                long j5 = Long.parseLong(str);
                if (j5 > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
                if (j5 < 0) {
                    return 0;
                }
                return (int) j5;
            } catch (NumberFormatException unused) {
            }
        }
        return i9;
    }

    public static final String w(int i9, int i10, String str) {
        int iL = l(i9, i10, str);
        String strSubstring = str.substring(iL, m(iL, i10, str));
        v4.d.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final void x(IOException iOException, List list) {
        v4.d.m(iOException, "$this$withSuppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i8.d.b(iOException, (Exception) it.next());
        }
    }
}
