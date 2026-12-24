package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class p7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f3094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s7 f3095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s7 f3096c;

    static {
        Class<?> cls;
        Class<?> cls2;
        s7 s7Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f3094a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                s7Var = (s7) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        f3095b = s7Var;
        f3096c = new s7();
    }

    public static void A(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i10 = 0;
        if (!z) {
            zVar.getClass();
            while (i10 < list.size()) {
                s5 s5Var = (s5) zVar.f10818t;
                long jLongValue = ((Long) list.get(i10)).longValue();
                s5Var.F(i9, 1);
                s5Var.A(jLongValue);
                i10++;
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).longValue();
            Logger logger = s5.f3136f;
            i11 += 8;
        }
        ((s5) zVar.f10818t).G(i11);
        while (i10 < list.size()) {
            ((s5) zVar.f10818t).A(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static int B(int i9, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (s5.y(i9) * list.size()) + C(list);
    }

    public static int C(List list) {
        int iW;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof s6) {
            s6 s6Var = (s6) list;
            iW = 0;
            while (i9 < size) {
                s6Var.g(i9);
                iW += s5.w(s6Var.f3143t[i9]);
                i9++;
            }
        } else {
            iW = 0;
            while (i9 < size) {
                iW += s5.w(((Long) list.get(i9)).longValue());
                i9++;
            }
        }
        return iW;
    }

    public static void D(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i10 = 0;
        if (!z) {
            zVar.getClass();
            while (i10 < list.size()) {
                s5 s5Var = (s5) zVar.f10818t;
                float fFloatValue = ((Float) list.get(i10)).floatValue();
                s5Var.getClass();
                int iFloatToRawIntBits = Float.floatToRawIntBits(fFloatValue);
                s5Var.F(i9, 5);
                s5Var.C(iFloatToRawIntBits);
                i10++;
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).floatValue();
            Logger logger = s5.f3136f;
            i11 += 4;
        }
        ((s5) zVar.f10818t).G(i11);
        while (i10 < list.size()) {
            s5 s5Var2 = (s5) zVar.f10818t;
            float fFloatValue2 = ((Float) list.get(i10)).floatValue();
            s5Var2.getClass();
            s5Var2.C(Float.floatToRawIntBits(fFloatValue2));
            i10++;
        }
    }

    public static int E(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s5.y(i9) * size) + F(list);
    }

    public static int F(List list) {
        int iB;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof d6) {
            d6 d6Var = (d6) list;
            iB = 0;
            while (i9 < size) {
                d6Var.g(i9);
                int i10 = d6Var.f2796t[i9];
                iB += s5.B((i10 >> 31) ^ (i10 << 1));
                i9++;
            }
        } else {
            iB = 0;
            while (i9 < size) {
                int iIntValue = ((Integer) list.get(i9)).intValue();
                iB += s5.B((iIntValue >> 31) ^ (iIntValue << 1));
                i9++;
            }
        }
        return iB;
    }

    public static void G(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!z) {
            zVar.getClass();
            for (int i10 = 0; i10 < list.size(); i10++) {
                s5 s5Var = (s5) zVar.f10818t;
                int iIntValue = ((Integer) list.get(i10)).intValue();
                s5Var.F(i9, 0);
                s5Var.E(iIntValue);
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int iW = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iW += s5.w(((Integer) list.get(i11)).intValue());
        }
        ((s5) zVar.f10818t).G(iW);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((s5) zVar.f10818t).E(((Integer) list.get(i12)).intValue());
        }
    }

    public static int H(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s5.y(i9) * size) + I(list);
    }

    public static int I(List list) {
        int iW;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof s6) {
            s6 s6Var = (s6) list;
            iW = 0;
            while (i9 < size) {
                s6Var.g(i9);
                long j5 = s6Var.f3143t[i9];
                iW += s5.w((j5 >> 63) ^ (j5 << 1));
                i9++;
            }
        } else {
            iW = 0;
            while (i9 < size) {
                long jLongValue = ((Long) list.get(i9)).longValue();
                iW += s5.w((jLongValue >> 63) ^ (jLongValue << 1));
                i9++;
            }
        }
        return iW;
    }

    public static void J(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!z) {
            zVar.getClass();
            for (int i10 = 0; i10 < list.size(); i10++) {
                s5 s5Var = (s5) zVar.f10818t;
                long jLongValue = ((Long) list.get(i10)).longValue();
                s5Var.F(i9, 0);
                s5Var.D(jLongValue);
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int iW = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iW += s5.w(((Long) list.get(i11)).longValue());
        }
        ((s5) zVar.f10818t).G(iW);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((s5) zVar.f10818t).D(((Long) list.get(i12)).longValue());
        }
    }

    public static int K(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s5.y(i9) * size) + L(list);
    }

    public static int L(List list) {
        int iB;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof d6) {
            d6 d6Var = (d6) list;
            iB = 0;
            while (i9 < size) {
                d6Var.g(i9);
                iB += s5.B(d6Var.f2796t[i9]);
                i9++;
            }
        } else {
            iB = 0;
            while (i9 < size) {
                iB += s5.B(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return iB;
    }

    public static void M(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i10 = 0;
        if (!z) {
            zVar.getClass();
            while (i10 < list.size()) {
                s5 s5Var = (s5) zVar.f10818t;
                int iIntValue = ((Integer) list.get(i10)).intValue();
                s5Var.F(i9, 5);
                s5Var.C(iIntValue);
                i10++;
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).intValue();
            Logger logger = s5.f3136f;
            i11 += 4;
        }
        ((s5) zVar.f10818t).G(i11);
        while (i10 < list.size()) {
            ((s5) zVar.f10818t).C(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static int N(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s5.y(i9) * size) + O(list);
    }

    public static int O(List list) {
        int iW;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof s6) {
            s6 s6Var = (s6) list;
            iW = 0;
            while (i9 < size) {
                s6Var.g(i9);
                iW += s5.w(s6Var.f3143t[i9]);
                i9++;
            }
        } else {
            iW = 0;
            while (i9 < size) {
                iW += s5.w(((Long) list.get(i9)).longValue());
                i9++;
            }
        }
        return iW;
    }

    public static void P(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i10 = 0;
        if (!z) {
            zVar.getClass();
            while (i10 < list.size()) {
                s5 s5Var = (s5) zVar.f10818t;
                long jLongValue = ((Long) list.get(i10)).longValue();
                s5Var.F(i9, 1);
                s5Var.A(jLongValue);
                i10++;
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).longValue();
            Logger logger = s5.f3136f;
            i11 += 8;
        }
        ((s5) zVar.f10818t).G(i11);
        while (i10 < list.size()) {
            ((s5) zVar.f10818t).A(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void Q(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!z) {
            zVar.getClass();
            for (int i10 = 0; i10 < list.size(); i10++) {
                s5 s5Var = (s5) zVar.f10818t;
                int iIntValue = ((Integer) list.get(i10)).intValue();
                s5Var.F(i9, 0);
                s5Var.G((iIntValue >> 31) ^ (iIntValue << 1));
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int iB = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int iIntValue2 = ((Integer) list.get(i11)).intValue();
            iB += s5.B((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        ((s5) zVar.f10818t).G(iB);
        for (int i12 = 0; i12 < list.size(); i12++) {
            s5 s5Var2 = (s5) zVar.f10818t;
            int iIntValue3 = ((Integer) list.get(i12)).intValue();
            s5Var2.G((iIntValue3 >> 31) ^ (iIntValue3 << 1));
        }
    }

    public static void R(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!z) {
            zVar.getClass();
            for (int i10 = 0; i10 < list.size(); i10++) {
                s5 s5Var = (s5) zVar.f10818t;
                long jLongValue = ((Long) list.get(i10)).longValue();
                s5Var.F(i9, 0);
                s5Var.D((jLongValue >> 63) ^ (jLongValue << 1));
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int iW = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            long jLongValue2 = ((Long) list.get(i11)).longValue();
            iW += s5.w((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        ((s5) zVar.f10818t).G(iW);
        for (int i12 = 0; i12 < list.size(); i12++) {
            s5 s5Var2 = (s5) zVar.f10818t;
            long jLongValue3 = ((Long) list.get(i12)).longValue();
            s5Var2.D((jLongValue3 >> 63) ^ (jLongValue3 << 1));
        }
    }

    public static void S(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!z) {
            zVar.getClass();
            for (int i10 = 0; i10 < list.size(); i10++) {
                s5 s5Var = (s5) zVar.f10818t;
                int iIntValue = ((Integer) list.get(i10)).intValue();
                s5Var.F(i9, 0);
                s5Var.G(iIntValue);
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int iB = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iB += s5.B(((Integer) list.get(i11)).intValue());
        }
        ((s5) zVar.f10818t).G(iB);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((s5) zVar.f10818t).G(((Integer) list.get(i12)).intValue());
        }
    }

    public static void T(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!z) {
            zVar.getClass();
            for (int i10 = 0; i10 < list.size(); i10++) {
                s5 s5Var = (s5) zVar.f10818t;
                long jLongValue = ((Long) list.get(i10)).longValue();
                s5Var.F(i9, 0);
                s5Var.D(jLongValue);
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int iW = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iW += s5.w(((Long) list.get(i11)).longValue());
        }
        ((s5) zVar.f10818t).G(iW);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((s5) zVar.f10818t).D(((Long) list.get(i12)).longValue());
        }
    }

    public static int a(int i9, n7 n7Var, Object obj) {
        int iB = s5.B(i9 << 3);
        int iA = ((h5) ((c7) obj)).a(n7Var);
        return s5.B(iA) + iA + iB;
    }

    public static int b(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return s5.i(i9) * size;
    }

    public static int c(int i9, List list, n7 n7Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iE += s5.e(i9, (c7) list.get(i10), n7Var);
        }
        return iE;
    }

    public static int d(List list) {
        return list.size();
    }

    public static void e(int i9, List list, y3.z zVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zVar.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            s5 s5Var = (s5) zVar.f10818t;
            p5 p5Var = (p5) list.get(i10);
            s5Var.F(i9, 2);
            s5Var.o(p5Var);
        }
    }

    public static void f(int i9, List list, y3.z zVar, n7 n7Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zVar.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            zVar.q(i9, n7Var, list.get(i10));
        }
    }

    public static void g(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!z) {
            zVar.getClass();
            for (int i10 = 0; i10 < list.size(); i10++) {
                s5 s5Var = (s5) zVar.f10818t;
                boolean zBooleanValue = ((Boolean) list.get(i10)).booleanValue();
                s5Var.F(i9, 0);
                s5Var.h(zBooleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).booleanValue();
            Logger logger = s5.f3136f;
            i11++;
        }
        ((s5) zVar.f10818t).G(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((s5) zVar.f10818t).h(((Boolean) list.get(i13)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void h(s7 s7Var, Object obj, Object obj2) {
        s7Var.getClass();
        c6 c6Var = (c6) obj;
        t7 t7Var = c6Var.zzb;
        t7 t7Var2 = ((c6) obj2).zzb;
        t7 t7Var3 = t7.f3153f;
        if (!t7Var3.equals(t7Var2)) {
            if (t7Var3.equals(t7Var)) {
                int i9 = t7Var.f3154a + t7Var2.f3154a;
                int[] iArrCopyOf = Arrays.copyOf(t7Var.f3155b, i9);
                System.arraycopy(t7Var2.f3155b, 0, iArrCopyOf, t7Var.f3154a, t7Var2.f3154a);
                Object[] objArrCopyOf = Arrays.copyOf(t7Var.f3156c, i9);
                System.arraycopy(t7Var2.f3156c, 0, objArrCopyOf, t7Var.f3154a, t7Var2.f3154a);
                t7Var = new t7(i9, iArrCopyOf, objArrCopyOf, true);
            } else {
                t7Var.getClass();
                if (!t7Var2.equals(t7Var3)) {
                    if (!t7Var.f3158e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = t7Var.f3154a + t7Var2.f3154a;
                    t7Var.b(i10);
                    System.arraycopy(t7Var2.f3155b, 0, t7Var.f3155b, t7Var.f3154a, t7Var2.f3154a);
                    System.arraycopy(t7Var2.f3156c, 0, t7Var.f3156c, t7Var.f3154a, t7Var2.f3154a);
                    t7Var.f3154a = i10;
                }
            }
        }
        c6Var.zzb = t7Var;
    }

    public static void i(Object obj, int i9, k6 k6Var, f6 f6Var, s7 s7Var) {
        if (f6Var == null) {
            return;
        }
        boolean z = k6Var instanceof RandomAccess;
        t7 t7Var = t7.f3153f;
        t7 t7Var2 = null;
        if (!z) {
            Iterator it = k6Var.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!f6Var.c(iIntValue)) {
                    if (t7Var2 == null) {
                        s7Var.getClass();
                        c6 c6Var = (c6) obj;
                        t7 t7VarF = c6Var.zzb;
                        if (t7VarF == t7Var) {
                            t7VarF = t7.f();
                            c6Var.zzb = t7VarF;
                        }
                        t7Var2 = t7VarF;
                    }
                    s7Var.getClass();
                    t7Var2.c(i9 << 3, Long.valueOf(iIntValue));
                    it.remove();
                }
            }
            return;
        }
        int size = k6Var.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            int iIntValue2 = ((Integer) k6Var.get(i11)).intValue();
            if (f6Var.c(iIntValue2)) {
                if (i11 != i10) {
                    k6Var.set(i10, Integer.valueOf(iIntValue2));
                }
                i10++;
            } else {
                if (t7Var2 == null) {
                    s7Var.getClass();
                    c6 c6Var2 = (c6) obj;
                    t7 t7VarF2 = c6Var2.zzb;
                    if (t7VarF2 == t7Var) {
                        t7VarF2 = t7.f();
                        c6Var2.zzb = t7VarF2;
                    }
                    t7Var2 = t7VarF2;
                }
                s7Var.getClass();
                t7Var2.c(i9 << 3, Long.valueOf(iIntValue2));
            }
        }
        if (i10 != size) {
            k6Var.subList(i10, size).clear();
        }
    }

    public static boolean j(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int k(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = s5.y(i9) * size;
        for (int i10 = 0; i10 < list.size(); i10++) {
            int iO = ((p5) list.get(i10)).o();
            iY += s5.B(iO) + iO;
        }
        return iY;
    }

    public static int l(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s5.y(i9) * size) + n(list);
    }

    public static int m(int i9, List list, n7 n7Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = s5.y(i9) * size;
        for (int i10 = 0; i10 < size; i10++) {
            int iA = ((h5) ((c7) list.get(i10))).a(n7Var);
            iY += s5.B(iA) + iA;
        }
        return iY;
    }

    public static int n(List list) {
        int iW;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof d6) {
            d6 d6Var = (d6) list;
            iW = 0;
            while (i9 < size) {
                d6Var.g(i9);
                iW += s5.w(d6Var.f2796t[i9]);
                i9++;
            }
        } else {
            iW = 0;
            while (i9 < size) {
                iW += s5.w(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return iW;
    }

    public static void o(int i9, List list, y3.z zVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zVar.getClass();
        int i10 = 0;
        if (!(list instanceof p6)) {
            while (i10 < list.size()) {
                s5 s5Var = (s5) zVar.f10818t;
                String str = (String) list.get(i10);
                s5Var.F(i9, 2);
                s5Var.p(str);
                i10++;
            }
            return;
        }
        p6 p6Var = (p6) list;
        while (i10 < list.size()) {
            Object objJ = p6Var.j(i10);
            if (objJ instanceof String) {
                s5 s5Var2 = (s5) zVar.f10818t;
                s5Var2.F(i9, 2);
                s5Var2.p((String) objJ);
            } else {
                s5 s5Var3 = (s5) zVar.f10818t;
                s5Var3.F(i9, 2);
                s5Var3.o((p5) objJ);
            }
            i10++;
        }
    }

    public static void p(int i9, List list, y3.z zVar, n7 n7Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zVar.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            zVar.A(i9, n7Var, list.get(i10));
        }
    }

    public static void q(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i10 = 0;
        if (!z) {
            zVar.getClass();
            while (i10 < list.size()) {
                s5 s5Var = (s5) zVar.f10818t;
                double dDoubleValue = ((Double) list.get(i10)).doubleValue();
                s5Var.getClass();
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(dDoubleValue);
                s5Var.F(i9, 1);
                s5Var.A(jDoubleToRawLongBits);
                i10++;
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).doubleValue();
            Logger logger = s5.f3136f;
            i11 += 8;
        }
        ((s5) zVar.f10818t).G(i11);
        while (i10 < list.size()) {
            s5 s5Var2 = (s5) zVar.f10818t;
            double dDoubleValue2 = ((Double) list.get(i10)).doubleValue();
            s5Var2.getClass();
            s5Var2.A(Double.doubleToRawLongBits(dDoubleValue2));
            i10++;
        }
    }

    public static int r(int i9, List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        int iY = s5.y(i9) * size;
        if (list instanceof p6) {
            p6 p6Var = (p6) list;
            while (i10 < size) {
                Object objJ = p6Var.j(i10);
                if (objJ instanceof p5) {
                    int iO = ((p5) objJ).o();
                    iY = s5.B(iO) + iO + iY;
                } else {
                    iY = s5.g((String) objJ) + iY;
                }
                i10++;
            }
        } else {
            while (i10 < size) {
                Object obj = list.get(i10);
                if (obj instanceof p5) {
                    int iO2 = ((p5) obj).o();
                    iY = s5.B(iO2) + iO2 + iY;
                } else {
                    iY = s5.g((String) obj) + iY;
                }
                i10++;
            }
        }
        return iY;
    }

    public static int s(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return s5.m(i9) * size;
    }

    public static int t(List list) {
        return list.size() << 2;
    }

    public static void u(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!z) {
            zVar.getClass();
            for (int i10 = 0; i10 < list.size(); i10++) {
                s5 s5Var = (s5) zVar.f10818t;
                int iIntValue = ((Integer) list.get(i10)).intValue();
                s5Var.F(i9, 0);
                s5Var.E(iIntValue);
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int iW = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iW += s5.w(((Integer) list.get(i11)).intValue());
        }
        ((s5) zVar.f10818t).G(iW);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((s5) zVar.f10818t).E(((Integer) list.get(i12)).intValue());
        }
    }

    public static int v(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return s5.j(i9) * size;
    }

    public static int w(List list) {
        return list.size() << 3;
    }

    public static void x(int i9, List list, y3.z zVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i10 = 0;
        if (!z) {
            zVar.getClass();
            while (i10 < list.size()) {
                s5 s5Var = (s5) zVar.f10818t;
                int iIntValue = ((Integer) list.get(i10)).intValue();
                s5Var.F(i9, 5);
                s5Var.C(iIntValue);
                i10++;
            }
            return;
        }
        ((s5) zVar.f10818t).F(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).intValue();
            Logger logger = s5.f3136f;
            i11 += 4;
        }
        ((s5) zVar.f10818t).G(i11);
        while (i10 < list.size()) {
            ((s5) zVar.f10818t).C(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static int y(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s5.y(i9) * size) + z(list);
    }

    public static int z(List list) {
        int iW;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof d6) {
            d6 d6Var = (d6) list;
            iW = 0;
            while (i9 < size) {
                d6Var.g(i9);
                iW += s5.w(d6Var.f2796t[i9]);
                i9++;
            }
        } else {
            iW = 0;
            while (i9 < size) {
                iW += s5.w(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return iW;
    }
}
