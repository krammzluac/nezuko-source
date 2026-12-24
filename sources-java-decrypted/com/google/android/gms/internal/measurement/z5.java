package com.google.android.gms.internal.measurement;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class z5 {
    public static float A(int i9, byte[] bArr) {
        return Float.intBitsToFloat(G(i9, bArr));
    }

    public static int B(double d9) {
        if (Double.isNaN(d9) || Double.isInfinite(d9) || d9 == 0.0d) {
            return 0;
        }
        return (int) ((Math.floor(Math.abs(d9)) * ((double) (d9 > 0.0d ? 1 : -1))) % 4.294967296E9d);
    }

    public static int C(byte[] bArr, int i9, l5 l5Var) throws j6 {
        int iH = H(bArr, i9, l5Var);
        int i10 = l5Var.f3004a;
        if (i10 < 0) {
            throw j6.b();
        }
        if (i10 == 0) {
            l5Var.f3006c = "";
            return iH;
        }
        c8.f2780a.getClass();
        if ((iH | i10 | ((bArr.length - iH) - i10)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(iH), Integer.valueOf(i10)));
        }
        int i11 = iH + i10;
        char[] cArr = new char[i10];
        int i12 = 0;
        while (iH < i11) {
            byte b9 = bArr[iH];
            if (b9 < 0) {
                break;
            }
            iH++;
            cArr[i12] = (char) b9;
            i12++;
        }
        while (iH < i11) {
            int i13 = iH + 1;
            byte b10 = bArr[iH];
            if (b10 >= 0) {
                int i14 = i12 + 1;
                cArr[i12] = (char) b10;
                while (i13 < i11) {
                    byte b11 = bArr[i13];
                    if (b11 < 0) {
                        break;
                    }
                    i13++;
                    cArr[i14] = (char) b11;
                    i14++;
                }
                i12 = i14;
                iH = i13;
            } else if (b10 < -32) {
                if (i13 >= i11) {
                    throw j6.a();
                }
                iH += 2;
                byte b12 = bArr[i13];
                int i15 = i12 + 1;
                if (b10 < -62 || y(b12)) {
                    throw j6.a();
                }
                cArr[i12] = (char) ((b12 & 63) | ((b10 & 31) << 6));
                i12 = i15;
            } else if (b10 < -16) {
                if (i13 >= i11 - 1) {
                    throw j6.a();
                }
                int i16 = iH + 2;
                byte b13 = bArr[i13];
                iH += 3;
                byte b14 = bArr[i16];
                int i17 = i12 + 1;
                if (y(b13) || ((b10 == -32 && b13 < -96) || ((b10 == -19 && b13 >= -96) || y(b14)))) {
                    throw j6.a();
                }
                cArr[i12] = (char) (((b13 & 63) << 6) | ((b10 & 15) << 12) | (b14 & 63));
                i12 = i17;
            } else {
                if (i13 >= i11 - 2) {
                    throw j6.a();
                }
                byte b15 = bArr[i13];
                int i18 = iH + 3;
                byte b16 = bArr[iH + 2];
                iH += 4;
                byte b17 = bArr[i18];
                int i19 = i12 + 1;
                if (y(b15) || (((b15 + 112) + (b10 << 28)) >> 30) != 0 || y(b16) || y(b17)) {
                    throw j6.a();
                }
                int i20 = ((b15 & 63) << 12) | ((b10 & 7) << 18) | ((b16 & 63) << 6) | (b17 & 63);
                cArr[i12] = (char) ((i20 >>> 10) + 55232);
                cArr[i19] = (char) ((i20 & 1023) + 56320);
                i12 += 2;
            }
        }
        l5Var.f3006c = new String(cArr, 0, i12);
        return i11;
    }

    public static void D(f0 f0Var, int i9, ArrayList arrayList) {
        E(f0Var.name(), i9, arrayList);
    }

    public static void E(String str, int i9, List list) {
        if (list.size() < i9) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i9), Integer.valueOf(list.size())));
        }
    }

    public static boolean F(n nVar) {
        if (nVar == null) {
            return false;
        }
        Double dI = nVar.i();
        return !dI.isNaN() && dI.doubleValue() >= 0.0d && dI.equals(Double.valueOf(Math.floor(dI.doubleValue())));
    }

    public static int G(int i9, byte[] bArr) {
        return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
    }

    public static int H(byte[] bArr, int i9, l5 l5Var) {
        int i10 = i9 + 1;
        byte b9 = bArr[i9];
        if (b9 < 0) {
            return e(b9, bArr, i10, l5Var);
        }
        l5Var.f3004a = b9;
        return i10;
    }

    public static void I(String str, int i9, ArrayList arrayList) {
        if (arrayList.size() > i9) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i9), Integer.valueOf(arrayList.size())));
        }
    }

    public static int J(byte[] bArr, int i9, l5 l5Var) {
        int i10 = i9 + 1;
        long j5 = bArr[i9];
        if (j5 >= 0) {
            l5Var.f3005b = j5;
            return i10;
        }
        int i11 = i9 + 2;
        byte b9 = bArr[i10];
        long j9 = (j5 & 127) | (((long) (b9 & 127)) << 7);
        int i12 = 7;
        while (b9 < 0) {
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            i12 += 7;
            j9 |= ((long) (b10 & 127)) << i12;
            b9 = b10;
            i11 = i13;
        }
        l5Var.f3005b = j9;
        return i11;
    }

    public static long K(int i9, byte[] bArr) {
        return ((((long) bArr[i9 + 7]) & 255) << 56) | (((long) bArr[i9]) & 255) | ((((long) bArr[i9 + 1]) & 255) << 8) | ((((long) bArr[i9 + 2]) & 255) << 16) | ((((long) bArr[i9 + 3]) & 255) << 24) | ((((long) bArr[i9 + 4]) & 255) << 32) | ((((long) bArr[i9 + 5]) & 255) << 40) | ((((long) bArr[i9 + 6]) & 255) << 48);
    }

    public static double a(double d9) {
        if (Double.isNaN(d9)) {
            return 0.0d;
        }
        if (Double.isInfinite(d9) || d9 == 0.0d || d9 == -0.0d) {
            return d9;
        }
        return Math.floor(Math.abs(d9)) * ((double) (d9 > 0.0d ? 1 : -1));
    }

    public static double b(int i9, byte[] bArr) {
        return Double.longBitsToDouble(K(i9, bArr));
    }

    public static int c(int i9, byte[] bArr, int i10, int i11, k6 k6Var, l5 l5Var) {
        d6 d6Var = (d6) k6Var;
        int iH = H(bArr, i10, l5Var);
        while (true) {
            d6Var.f(l5Var.f3004a);
            if (iH >= i11) {
                break;
            }
            int iH2 = H(bArr, iH, l5Var);
            if (i9 != l5Var.f3004a) {
                break;
            }
            iH = H(bArr, iH2, l5Var);
        }
        return iH;
    }

    public static int d(int i9, byte[] bArr, int i10, int i11, t7 t7Var, l5 l5Var) throws j6 {
        if ((i9 >>> 3) == 0) {
            throw new j6("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i9 & 7;
        if (i12 == 0) {
            int iJ = J(bArr, i10, l5Var);
            t7Var.c(i9, Long.valueOf(l5Var.f3005b));
            return iJ;
        }
        if (i12 == 1) {
            t7Var.c(i9, Long.valueOf(K(i10, bArr)));
            return i10 + 8;
        }
        if (i12 == 2) {
            int iH = H(bArr, i10, l5Var);
            int i13 = l5Var.f3004a;
            if (i13 < 0) {
                throw j6.b();
            }
            if (i13 > bArr.length - iH) {
                throw j6.d();
            }
            t7Var.c(i9, i13 == 0 ? p5.f3091t : p5.h(iH, bArr, i13));
            return iH + i13;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw new j6("Protocol message contained an invalid tag (zero).");
            }
            t7Var.c(i9, Integer.valueOf(G(i10, bArr)));
            return i10 + 4;
        }
        t7 t7VarF = t7.f();
        int i14 = (i9 & (-8)) | 4;
        int i15 = 0;
        while (i10 < i11) {
            int iH2 = H(bArr, i10, l5Var);
            int i16 = l5Var.f3004a;
            i15 = i16;
            if (i16 == i14) {
                i10 = iH2;
                break;
            }
            int iD = d(i15, bArr, iH2, i11, t7VarF, l5Var);
            i15 = i16;
            i10 = iD;
        }
        if (i10 > i11 || i15 != i14) {
            throw j6.c();
        }
        t7Var.c(i9, t7VarF);
        return i10;
    }

    public static int e(int i9, byte[] bArr, int i10, l5 l5Var) {
        int i11;
        int i12 = i9 & 127;
        int i13 = i10 + 1;
        byte b9 = bArr[i10];
        if (b9 >= 0) {
            i11 = b9 << 7;
        } else {
            int i14 = i12 | ((b9 & 127) << 7);
            int i15 = i10 + 2;
            byte b10 = bArr[i13];
            if (b10 >= 0) {
                l5Var.f3004a = i14 | (b10 << 14);
                return i15;
            }
            i12 = i14 | ((b10 & 127) << 14);
            i13 = i10 + 3;
            byte b11 = bArr[i15];
            if (b11 >= 0) {
                i11 = b11 << 21;
            } else {
                int i16 = i12 | ((b11 & 127) << 21);
                int i17 = i10 + 4;
                byte b12 = bArr[i13];
                if (b12 >= 0) {
                    l5Var.f3004a = i16 | (b12 << 28);
                    return i17;
                }
                int i18 = i16 | ((b12 & 127) << 28);
                while (true) {
                    int i19 = i17 + 1;
                    if (bArr[i17] >= 0) {
                        l5Var.f3004a = i18;
                        return i19;
                    }
                    i17 = i19;
                }
            }
        }
        l5Var.f3004a = i12 | i11;
        return i13;
    }

    public static int f(n7 n7Var, int i9, byte[] bArr, int i10, int i11, k6 k6Var, l5 l5Var) throws j6 {
        c6 c6VarB = n7Var.b();
        int i12 = i(c6VarB, n7Var, bArr, i10, i11, l5Var);
        n7Var.g(c6VarB);
        l5Var.f3006c = c6VarB;
        k6Var.add(c6VarB);
        while (i12 < i11) {
            int iH = H(bArr, i12, l5Var);
            if (i9 != l5Var.f3004a) {
                break;
            }
            c6 c6VarB2 = n7Var.b();
            int i13 = i(c6VarB2, n7Var, bArr, iH, i11, l5Var);
            n7Var.g(c6VarB2);
            l5Var.f3006c = c6VarB2;
            k6Var.add(c6VarB2);
            i12 = i13;
        }
        return i12;
    }

    public static int g(n7 n7Var, byte[] bArr, int i9, int i10, int i11, l5 l5Var) {
        c6 c6VarB = n7Var.b();
        int iH = h(c6VarB, n7Var, bArr, i9, i10, i11, l5Var);
        n7Var.g(c6VarB);
        l5Var.f3006c = c6VarB;
        return iH;
    }

    public static int h(Object obj, n7 n7Var, byte[] bArr, int i9, int i10, int i11, l5 l5Var) {
        int iK = ((e7) n7Var).k(obj, bArr, i9, i10, i11, l5Var);
        l5Var.f3006c = obj;
        return iK;
    }

    public static int i(Object obj, n7 n7Var, byte[] bArr, int i9, int i10, l5 l5Var) throws j6 {
        int iE = i9 + 1;
        int i11 = bArr[i9];
        if (i11 < 0) {
            iE = e(i11, bArr, iE, l5Var);
            i11 = l5Var.f3004a;
        }
        int i12 = iE;
        if (i11 < 0 || i11 > i10 - i12) {
            throw j6.d();
        }
        int i13 = i11 + i12;
        n7Var.d(obj, bArr, i12, i13, l5Var);
        l5Var.f3006c = obj;
        return i13;
    }

    public static int j(byte[] bArr, int i9, l5 l5Var) throws j6 {
        int iH = H(bArr, i9, l5Var);
        int i10 = l5Var.f3004a;
        if (i10 < 0) {
            throw j6.b();
        }
        if (i10 > bArr.length - iH) {
            throw j6.d();
        }
        if (i10 == 0) {
            l5Var.f3006c = p5.f3091t;
            return iH;
        }
        l5Var.f3006c = p5.h(iH, bArr, i10);
        return iH + i10;
    }

    public static int k(byte[] bArr, int i9, k6 k6Var, l5 l5Var) throws j6 {
        d6 d6Var = (d6) k6Var;
        int iH = H(bArr, i9, l5Var);
        int i10 = l5Var.f3004a + iH;
        while (iH < i10) {
            iH = H(bArr, iH, l5Var);
            d6Var.f(l5Var.f3004a);
        }
        if (iH == i10) {
            return iH;
        }
        throw j6.d();
    }

    public static e l(e eVar, h.h hVar, o oVar, Boolean bool, Boolean bool2) {
        e eVar2 = new e();
        Iterator itW = eVar.w();
        while (itW.hasNext()) {
            int iIntValue = ((Integer) itW.next()).intValue();
            if (eVar.v(iIntValue)) {
                n nVarC = oVar.c(hVar, Arrays.asList(eVar.p(iIntValue), new g(Double.valueOf(iIntValue)), eVar));
                if (nVarC.a().equals(bool)) {
                    return eVar2;
                }
                if (bool2 == null || nVarC.a().equals(bool2)) {
                    eVar2.u(iIntValue, nVarC);
                }
            }
        }
        return eVar2;
    }

    public static n m(e eVar, h.h hVar, ArrayList arrayList, boolean z) {
        n nVarC;
        E("reduce", 1, arrayList);
        I("reduce", 2, arrayList);
        n nVarU = hVar.u((n) arrayList.get(0));
        if (!(nVarU instanceof j)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (arrayList.size() == 2) {
            nVarC = hVar.u((n) arrayList.get(1));
            if (nVarC instanceof h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (eVar.r() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            nVarC = null;
        }
        j jVar = (j) nVarU;
        int iR = eVar.r();
        int i9 = z ? 0 : iR - 1;
        int i10 = z ? iR - 1 : 0;
        int i11 = z ? 1 : -1;
        if (nVarC == null) {
            nVarC = eVar.p(i9);
            i9 += i11;
        }
        while ((i10 - i9) * i11 >= 0) {
            if (eVar.v(i9)) {
                nVarC = jVar.c(hVar, Arrays.asList(nVarC, eVar.p(i9), new g(Double.valueOf(i9)), eVar));
                if (nVarC instanceof h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i9 += i11;
            } else {
                i9 += i11;
            }
        }
        return nVarC;
    }

    public static n n(i iVar, p pVar, h.h hVar, ArrayList arrayList) {
        String str = pVar.f3085s;
        if (iVar.d(str)) {
            n nVarB = iVar.b(str);
            if (nVarB instanceof j) {
                return ((j) nVarB).c(hVar, arrayList);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", str));
        }
        if (!"hasOwnProperty".equals(str)) {
            throw new IllegalArgumentException(String.format("Object has no function %s", str));
        }
        x("hasOwnProperty", 1, arrayList);
        return iVar.d(hVar.u((n) arrayList.get(0)).f()) ? n.f3044h : n.f3045i;
    }

    public static n o(d4 d4Var) {
        if (d4Var == null) {
            return n.f3039c;
        }
        int i9 = i5.f2954a[q.i.e(d4Var.s())];
        if (i9 == 1) {
            return d4Var.A() ? new p(d4Var.v()) : n.f3046j;
        }
        if (i9 == 2) {
            return d4Var.z() ? new g(Double.valueOf(d4Var.r())) : new g(null);
        }
        if (i9 == 3) {
            return d4Var.y() ? new f(Boolean.valueOf(d4Var.x())) : new f(null);
        }
        if (i9 != 4) {
            if (i9 != 5) {
                throw new IllegalStateException("Invalid entity: ".concat(String.valueOf(d4Var)));
            }
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listW = d4Var.w();
        ArrayList arrayList = new ArrayList();
        Iterator it = listW.iterator();
        while (it.hasNext()) {
            arrayList.add(o((d4) it.next()));
        }
        return new q(d4Var.u(), arrayList);
    }

    public static n p(Object obj) {
        if (obj == null) {
            return n.f3040d;
        }
        if (obj instanceof String) {
            return new p((String) obj);
        }
        if (obj instanceof Double) {
            return new g((Double) obj);
        }
        if (obj instanceof Long) {
            return new g(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new g(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new f((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            e eVar = new e();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                eVar.q(p(it.next()));
            }
            return eVar;
        }
        m mVar = new m();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            n nVarP = p(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                mVar.n((String) string, nVarP);
            }
        }
        return mVar;
    }

    public static f0 q(String str) {
        f0 f0Var = (str == null || str.isEmpty()) ? null : (f0) f0.D0.get(Integer.valueOf(Integer.parseInt(str)));
        if (f0Var != null) {
            return f0Var;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static t5 r() {
        String str;
        ClassLoader classLoader = z5.class.getClassLoader();
        if (t5.class.equals(t5.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!t5.class.getPackage().equals(z5.class.getPackage())) {
                throw new IllegalArgumentException(t5.class.getName());
            }
            str = String.format("%s.BlazeGenerated%sLoader", t5.class.getPackage().getName(), t5.class.getSimpleName());
        }
        try {
            try {
                try {
                    try {
                        a2.a.v(Class.forName(str, true, classLoader).getConstructor(new Class[0]).newInstance(new Object[0]));
                        throw null;
                    } catch (IllegalAccessException e9) {
                        throw new IllegalStateException(e9);
                    }
                } catch (InvocationTargetException e10) {
                    throw new IllegalStateException(e10);
                }
            } catch (InstantiationException e11) {
                throw new IllegalStateException(e11);
            } catch (NoSuchMethodException e12) {
                throw new IllegalStateException(e12);
            }
        } catch (ClassNotFoundException unused) {
            Iterator it = ServiceLoader.load(z5.class, classLoader).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    a2.a.v(it.next());
                    throw null;
                } catch (ServiceConfigurationError e13) {
                    Logger.getLogger(s5.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(t5.class.getSimpleName()), (Throwable) e13);
                }
            }
            if (arrayList.size() == 1) {
                return (t5) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (t5) t5.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(e14);
            } catch (NoSuchMethodException e15) {
                throw new IllegalStateException(e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(e16);
            }
        }
    }

    public static Object s(n nVar) {
        if (n.f3040d.equals(nVar)) {
            return null;
        }
        if (n.f3039c.equals(nVar)) {
            return "";
        }
        if (nVar instanceof m) {
            return u((m) nVar);
        }
        if (!(nVar instanceof e)) {
            return !nVar.i().isNaN() ? nVar.i() : nVar.f();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((e) nVar).iterator();
        while (true) {
            r rVar = (r) it;
            if (!rVar.hasNext()) {
                return arrayList;
            }
            Object objS = s((n) rVar.next());
            if (objS != null) {
                arrayList.add(objS);
            }
        }
    }

    public static String t(p5 p5Var) {
        String str;
        StringBuilder sb = new StringBuilder(p5Var.o());
        for (int i9 = 0; i9 < p5Var.o(); i9++) {
            int iF = p5Var.f(i9);
            if (iF == 34) {
                str = "\\\"";
            } else if (iF == 39) {
                str = "\\'";
            } else if (iF != 92) {
                switch (iF) {
                    case 7:
                        str = "\\a";
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (iF < 32 || iF > 126) {
                            sb.append('\\');
                            sb.append((char) (((iF >>> 6) & 3) + 48));
                            sb.append((char) (((iF >>> 3) & 7) + 48));
                            iF = (iF & 7) + 48;
                        }
                        sb.append((char) iF);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static HashMap u(m mVar) {
        HashMap map = new HashMap();
        mVar.getClass();
        for (String str : new ArrayList(mVar.f3022s.keySet())) {
            Object objS = s(mVar.b(str));
            if (objS != null) {
                map.put(str, objS);
            }
        }
        return map;
    }

    public static void v(f0 f0Var, int i9, ArrayList arrayList) {
        x(f0Var.name(), i9, arrayList);
    }

    public static void w(h.h hVar) {
        int iB = B(hVar.w("runtime.counter").i().doubleValue() + 1.0d);
        if (iB > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        hVar.B("runtime.counter", new g(Double.valueOf(iB)));
    }

    public static void x(String str, int i9, List list) {
        if (list.size() != i9) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i9), Integer.valueOf(list.size())));
        }
    }

    public static boolean y(byte b9) {
        return b9 > -65;
    }

    public static boolean z(n nVar, n nVar2) {
        if (!nVar.getClass().equals(nVar2.getClass())) {
            return false;
        }
        if ((nVar instanceof t) || (nVar instanceof l)) {
            return true;
        }
        if (nVar instanceof g) {
            if (Double.isNaN(nVar.i().doubleValue()) || Double.isNaN(nVar2.i().doubleValue())) {
                return false;
            }
            return nVar.i().equals(nVar2.i());
        }
        if (nVar instanceof p) {
            return nVar.f().equals(nVar2.f());
        }
        if (nVar instanceof f) {
            return nVar.a().equals(nVar2.a());
        }
        return nVar == nVar2;
    }
}
