/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  com.google.android.gms.internal.measurement.b7
 *  com.google.android.gms.internal.measurement.c6
 *  com.google.android.gms.internal.measurement.c7
 *  com.google.android.gms.internal.measurement.c8
 *  com.google.android.gms.internal.measurement.d6
 *  com.google.android.gms.internal.measurement.e6
 *  com.google.android.gms.internal.measurement.f6
 *  com.google.android.gms.internal.measurement.g7
 *  com.google.android.gms.internal.measurement.j6
 *  com.google.android.gms.internal.measurement.k5
 *  com.google.android.gms.internal.measurement.k6
 *  com.google.android.gms.internal.measurement.l5
 *  com.google.android.gms.internal.measurement.l7
 *  com.google.android.gms.internal.measurement.m7
 *  com.google.android.gms.internal.measurement.n7
 *  com.google.android.gms.internal.measurement.o6
 *  com.google.android.gms.internal.measurement.p5
 *  com.google.android.gms.internal.measurement.p7
 *  com.google.android.gms.internal.measurement.s5
 *  com.google.android.gms.internal.measurement.s6
 *  com.google.android.gms.internal.measurement.s7
 *  com.google.android.gms.internal.measurement.t4
 *  com.google.android.gms.internal.measurement.t7
 *  com.google.android.gms.internal.measurement.u5
 *  com.google.android.gms.internal.measurement.w7
 *  com.google.android.gms.internal.measurement.x5
 *  com.google.android.gms.internal.measurement.x6
 *  com.google.android.gms.internal.measurement.y7
 *  com.google.android.gms.internal.measurement.z5
 *  com.google.android.gms.internal.measurement.z6
 *  q.i
 *  y3.z
 */
package com.google.android.gms.internal.measurement;

import a2.a;
import com.google.android.gms.internal.measurement.b7;
import com.google.android.gms.internal.measurement.c6;
import com.google.android.gms.internal.measurement.c7;
import com.google.android.gms.internal.measurement.c8;
import com.google.android.gms.internal.measurement.d6;
import com.google.android.gms.internal.measurement.e6;
import com.google.android.gms.internal.measurement.f6;
import com.google.android.gms.internal.measurement.g7;
import com.google.android.gms.internal.measurement.j6;
import com.google.android.gms.internal.measurement.k5;
import com.google.android.gms.internal.measurement.k6;
import com.google.android.gms.internal.measurement.l5;
import com.google.android.gms.internal.measurement.l7;
import com.google.android.gms.internal.measurement.m7;
import com.google.android.gms.internal.measurement.n7;
import com.google.android.gms.internal.measurement.o6;
import com.google.android.gms.internal.measurement.p5;
import com.google.android.gms.internal.measurement.p7;
import com.google.android.gms.internal.measurement.s5;
import com.google.android.gms.internal.measurement.s6;
import com.google.android.gms.internal.measurement.s7;
import com.google.android.gms.internal.measurement.t4;
import com.google.android.gms.internal.measurement.t7;
import com.google.android.gms.internal.measurement.u5;
import com.google.android.gms.internal.measurement.w7;
import com.google.android.gms.internal.measurement.x5;
import com.google.android.gms.internal.measurement.x6;
import com.google.android.gms.internal.measurement.y7;
import com.google.android.gms.internal.measurement.z5;
import com.google.android.gms.internal.measurement.z6;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import q.i;
import sun.misc.Unsafe;
import y3.z;

public final class e7
implements n7 {
    public static final int[] m = new int[0];
    public static final Unsafe n = y7.j();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final c7 e;
    public final int[] f;
    public final int g;
    public final int h;
    public final g7 i;
    public final o6 j;
    public final s7 k;
    public final z6 l;

    public e7(int[] nArray, Object[] objectArray, int n, int n2, c7 c72, int[] nArray2, int n3, int n4, g7 g72, o6 o62, s7 s72, u5 u52, z6 z62) {
        this.a = nArray;
        this.b = objectArray;
        this.c = n;
        this.d = n2;
        boolean bl = c72 instanceof c6;
        this.f = nArray2;
        this.g = n3;
        this.h = n4;
        this.i = g72;
        this.j = o62;
        this.k = s72;
        this.e = c72;
        this.l = z62;
    }

    public static long B(long l, Object object) {
        return (Long)y7.r((long)l, (Object)object);
    }

    public static boolean F(Object object) {
        if (object == null) {
            return false;
        }
        if (object instanceof c6) {
            return ((c6)object).q();
        }
        return true;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public static e7 l(b7 object, g7 g72, o6 o62, s7 s72, u5 u52, z6 z62) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n8;
        int n9;
        int n10;
        int n11;
        if (!(object instanceof m7)) {
            a2.a.v((Object)object);
            throw new NoSuchMethodError();
        }
        m7 m72 = (m7)object;
        String string = m72.c();
        int n12 = string.length();
        if (string.charAt(0) >= '\ud800') {
            n11 = 1;
            while (true) {
                n9 = n10 = n11 + 1;
                if (string.charAt(n11) >= '\ud800') {
                    n11 = n10;
                    continue;
                }
                break;
            }
        } else {
            n9 = 1;
        }
        n11 = n9 + 1;
        int n13 = string.charAt(n9);
        n9 = n11;
        n10 = n13;
        if (n13 >= 55296) {
            n13 &= 0x1FFF;
            n10 = 13;
            while (true) {
                n9 = n11 + 1;
                if ((n11 = (int)string.charAt(n11)) < 55296) break;
                n13 |= (n11 & 0x1FFF) << n10;
                n10 += 13;
                n11 = n9;
            }
            n10 = n13 | n11 << n10;
        }
        if (n10 == 0) {
            int[] nArray = m;
            n8 = 0;
            n6 = 0;
            n5 = 0;
            n4 = 0;
            n10 = 0;
            n3 = 0;
            n13 = 0;
        } else {
            n11 = n9 + 1;
            n9 = n10 = (int)string.charAt(n9);
            n13 = n11;
            if (n10 >= 55296) {
                n10 &= 0x1FFF;
                n9 = 13;
                n13 = n11;
                while (true) {
                    n11 = n13 + 1;
                    if ((n13 = (int)string.charAt(n13)) < 55296) break;
                    n10 |= (n13 & 0x1FFF) << n9;
                    n9 += 13;
                    n13 = n11;
                }
                n9 = n10 | n13 << n9;
                n13 = n11;
            }
            n10 = n13 + 1;
            n3 = n13 = (int)string.charAt(n13);
            n11 = n10;
            if (n13 >= 55296) {
                n13 &= 0x1FFF;
                n11 = 13;
                n5 = n10;
                while (true) {
                    n10 = n5 + 1;
                    if ((n5 = (int)string.charAt(n5)) < 55296) break;
                    n13 |= (n5 & 0x1FFF) << n11;
                    n11 += 13;
                    n5 = n10;
                }
                n3 = n13 | n5 << n11;
                n11 = n10;
            }
            n10 = n11 + 1;
            n11 = n13 = (int)string.charAt(n11);
            n5 = n10;
            if (n13 >= 55296) {
                n13 &= 0x1FFF;
                n11 = 13;
                n5 = n10;
                while (true) {
                    n10 = n5 + 1;
                    if ((n5 = (int)string.charAt(n5)) < 55296) break;
                    n13 |= (n5 & 0x1FFF) << n11;
                    n11 += 13;
                    n5 = n10;
                }
                n11 = n13 | n5 << n11;
                n5 = n10;
            }
            n13 = n5 + 1;
            n10 = n4 = (int)string.charAt(n5);
            n5 = n13;
            if (n4 >= 55296) {
                n10 = n4 & 0x1FFF;
                n5 = 13;
                n4 = n13;
                n13 = n10;
                while (true) {
                    n10 = n4 + 1;
                    if ((n4 = (int)string.charAt(n4)) < 55296) break;
                    n13 |= (n4 & 0x1FFF) << n5;
                    n5 += 13;
                    n4 = n10;
                }
                n13 |= n4 << n5;
                n5 = n10;
                n10 = n13;
            }
            n13 = n5 + 1;
            n6 = string.charAt(n5);
            n5 = n6;
            n4 = n13;
            if (n6 >= 55296) {
                n4 = n6 & 0x1FFF;
                n5 = 13;
                n6 = n13;
                while (true) {
                    n13 = n6 + 1;
                    if ((n6 = (int)string.charAt(n6)) < 55296) break;
                    n4 |= (n6 & 0x1FFF) << n5;
                    n5 += 13;
                    n6 = n13;
                }
                n5 = n4 | n6 << n5;
                n4 = n13;
            }
            n13 = n4 + 1;
            n2 = string.charAt(n4);
            n4 = n2;
            n6 = n13;
            if (n2 >= 55296) {
                n6 = n2 & 0x1FFF;
                n4 = 13;
                n2 = n13;
                while (true) {
                    n13 = n2 + 1;
                    if ((n2 = (int)string.charAt(n2)) < 55296) break;
                    n6 |= (n2 & 0x1FFF) << n4;
                    n4 += 13;
                    n2 = n13;
                }
                n4 = n6 | n2 << n4;
                n6 = n13;
            }
            n13 = n6 + 1;
            n8 = string.charAt(n6);
            n2 = n8;
            n6 = n13;
            if (n8 >= 55296) {
                n2 = n8 & 0x1FFF;
                n6 = 13;
                n8 = n13;
                while (true) {
                    n13 = n8 + 1;
                    if ((n8 = (int)string.charAt(n8)) < 55296) break;
                    n2 |= (n8 & 0x1FFF) << n6;
                    n6 += 13;
                    n8 = n13;
                }
                n2 |= n8 << n6;
                n6 = n13;
            }
            n8 = n6 + 1;
            n13 = n = (int)string.charAt(n6);
            n6 = n8;
            if (n >= 55296) {
                n6 = n & 0x1FFF;
                n13 = 13;
                n = n8;
                n8 = n6;
                while (true) {
                    n6 = n + 1;
                    if ((n = (int)string.charAt(n)) < 55296) break;
                    n8 |= (n & 0x1FFF) << n13;
                    n13 += 13;
                    n = n6;
                }
                n13 = n8 | n << n13;
            }
            int[] nArray = new int[n13 + n4 + n2];
            n8 = n9;
            n2 = n6;
            n6 = (n9 << 1) + n3;
            n3 = n10;
            n10 = n11;
            n9 = n2;
        }
        Object[] objectArray = m72.d();
        Class<?> clazz = m72.a().getClass();
        int[] nArray = new int[n5 * 3];
        Object[] objectArray2 = new Object[n5 << 1];
        int n14 = n13 + n4;
        n11 = n13;
        n5 = n14;
        n4 = 0;
        n2 = 0;
        int n15 = n3;
        n = n10;
        n10 = n12;
        while (true) {
            int n16;
            int n17;
            int n18;
            int n19;
            int n20;
            block60: {
                Object object2;
                Unsafe unsafe;
                block53: {
                    block61: {
                        block65: {
                            block62: {
                                block64: {
                                    block63: {
                                        block54: {
                                            block58: {
                                                block59: {
                                                    block55: {
                                                        block56: {
                                                            block57: {
                                                                n20 = n4;
                                                                if (n9 >= n10) {
                                                                    void var5_8;
                                                                    void var4_7;
                                                                    void var3_6;
                                                                    void var2_5;
                                                                    void var1_4;
                                                                    void var0_3;
                                                                    return new e7(nArray, objectArray2, n, n15, m72.a(), (int[])var0_3, n13, n14, (g7)var1_4, (o6)var2_5, (s7)var3_6, (u5)var4_7, (z6)var5_8);
                                                                }
                                                                n12 = n9 + 1;
                                                                if ((n9 = (int)string.charAt(n9)) >= 55296) {
                                                                    n3 = n9 & 0x1FFF;
                                                                    n9 = 13;
                                                                    while (true) {
                                                                        n4 = n12 + 1;
                                                                        if ((n12 = (int)string.charAt(n12)) < 55296) break;
                                                                        n3 |= (n12 & 0x1FFF) << n9;
                                                                        n9 += 13;
                                                                        n12 = n4;
                                                                    }
                                                                    n9 = n3 | n12 << n9;
                                                                    n3 = n4;
                                                                } else {
                                                                    n3 = n12;
                                                                }
                                                                n4 = n3 + 1;
                                                                n19 = string.charAt(n3);
                                                                if (n19 >= 55296) {
                                                                    n19 &= 0x1FFF;
                                                                    n3 = 13;
                                                                    while (true) {
                                                                        n12 = n4 + 1;
                                                                        n18 = string.charAt(n4);
                                                                        n4 = n10;
                                                                        if (n18 < 55296) break;
                                                                        n19 |= (n18 & 0x1FFF) << n3;
                                                                        n3 += 13;
                                                                        n10 = n4;
                                                                        n4 = n12;
                                                                    }
                                                                    n19 |= n18 << n3;
                                                                    n3 = n12;
                                                                } else {
                                                                    n3 = n4;
                                                                    n4 = n10;
                                                                }
                                                                n17 = n19 & 0xFF;
                                                                n12 = n2;
                                                                if ((n19 & 0x400) != 0) {
                                                                    var0_3[n2] = n20;
                                                                    n12 = n2 + 1;
                                                                }
                                                                unsafe = e7.n;
                                                                if (n17 < 51) break block54;
                                                                n10 = n3 + 1;
                                                                n2 = string.charAt(n3);
                                                                if (n2 >= 55296) {
                                                                    n18 = n2 & 0x1FFF;
                                                                    n3 = 13;
                                                                    while (true) {
                                                                        n2 = n10 + 1;
                                                                        n16 = string.charAt(n10);
                                                                        n10 = n9;
                                                                        if (n16 < 55296) break;
                                                                        n18 |= (n16 & 0x1FFF) << n3;
                                                                        n3 += 13;
                                                                        n9 = n10;
                                                                        n10 = n2;
                                                                    }
                                                                    n3 = n18 | n16 << n3;
                                                                    n9 = n2;
                                                                    n2 = n3;
                                                                } else {
                                                                    n3 = n10;
                                                                    n10 = n9;
                                                                    n9 = n3;
                                                                }
                                                                n3 = n17 - 51;
                                                                if (n3 == 9 || n3 == 17) break block55;
                                                                if (n3 != 12) break block56;
                                                                if (q.i.c((int)m72.b(), (int)1)) break block57;
                                                                n3 = n6;
                                                                if ((n19 & 0x800) == 0) break block58;
                                                            }
                                                            n18 = n20 / 3;
                                                            n3 = n6 + 1;
                                                            objectArray2[(n18 << 1) + 1] = objectArray[n6];
                                                            n6 = n3;
                                                            break block59;
                                                        }
                                                        n3 = n6;
                                                        break block58;
                                                    }
                                                    n18 = n20 / 3;
                                                    n3 = n6 + 1;
                                                    objectArray2[(n18 << 1) + 1] = objectArray[n6];
                                                    n6 = n3;
                                                }
                                                n3 = n6;
                                            }
                                            if ((object2 = objectArray[n6 = n2 << 1]) instanceof Field) {
                                                object2 = (Field)object2;
                                            } else {
                                                objectArray[n6] = object2 = e7.o(clazz, (String)object2);
                                            }
                                            n16 = (int)unsafe.objectFieldOffset((Field)object2);
                                            object2 = objectArray[++n6];
                                            if (object2 instanceof Field) {
                                                object2 = (Field)object2;
                                            } else {
                                                objectArray[n6] = object2 = e7.o(clazz, (String)object2);
                                            }
                                            int n21 = (int)unsafe.objectFieldOffset((Field)object2);
                                            n6 = n9;
                                            n2 = 0;
                                            n9 = n3;
                                            n18 = n10;
                                            n10 = n6;
                                            n3 = n5;
                                            n5 = n11;
                                            n6 = n21;
                                            break block60;
                                        }
                                        n18 = n9;
                                        n2 = n6 + 1;
                                        object2 = e7.o(clazz, (String)objectArray[n6]);
                                        if (n17 == 9 || n17 == 17) break block61;
                                        if (n17 == 27 || n17 == 49) break block62;
                                        if (n17 == 12 || n17 == 30 || n17 == 44) break block63;
                                        n9 = n2;
                                        n10 = n11;
                                        if (n17 == 50) {
                                            n9 = n11 + 1;
                                            var0_3[n11] = n20;
                                            n10 = n20 / 3 << 1;
                                            n11 = n6 + 2;
                                            objectArray2[n10] = objectArray[n2];
                                            if ((n19 & 0x800) != 0) {
                                                objectArray2[n10 + 1] = objectArray[n11];
                                                n10 = n9;
                                                n9 = n6 += 3;
                                                break block53;
                                            } else {
                                                n10 = n9;
                                                n9 = n11;
                                            }
                                        }
                                        break block53;
                                    }
                                    if (m72.b() == 1) break block64;
                                    n9 = n2;
                                    n10 = n11;
                                    if ((n19 & 0x800) == 0) break block53;
                                }
                                n10 = n20 / 3;
                                n9 = n6 + 2;
                                objectArray2[(n10 << 1) + 1] = objectArray[n2];
                                break block65;
                            }
                            n10 = n20 / 3;
                            n9 = n6 + 2;
                            objectArray2[(n10 << 1) + 1] = objectArray[n2];
                        }
                        n10 = n11;
                        break block53;
                    }
                    objectArray2[(n20 / 3 << 1) + 1] = ((Field)object2).getType();
                    n10 = n11;
                    n9 = n2;
                }
                n16 = (int)unsafe.objectFieldOffset((Field)object2);
                if ((n19 & 0x1000) != 0 && n17 <= 17) {
                    n2 = n3 + 1;
                    n6 = string.charAt(n3);
                    if (n6 >= 55296) {
                        n3 = n6 & 0x1FFF;
                        n11 = 13;
                        while (true) {
                            n6 = n2 + 1;
                            if ((n2 = (int)string.charAt(n2)) < 55296) break;
                            n3 |= (n2 & 0x1FFF) << n11;
                            n11 += 13;
                            n2 = n6;
                        }
                        n3 |= n2 << n11;
                        n11 = n6;
                        n6 = n3;
                    } else {
                        n11 = n2;
                    }
                    n3 = n6 / 32 + (n8 << 1);
                    object2 = objectArray[n3];
                    if (object2 instanceof Field) {
                        object2 = (Field)object2;
                    } else {
                        objectArray[n3] = object2 = e7.o(clazz, (String)object2);
                    }
                    n3 = (int)unsafe.objectFieldOffset((Field)object2);
                    n2 = n6 % 32;
                    n6 = n3;
                } else {
                    n6 = 1048575;
                    n11 = n3;
                    n2 = 0;
                }
                n3 = n5;
                if (n17 >= 18) {
                    n3 = n5;
                    if (n17 <= 49) {
                        var0_3[n5] = n16;
                        n3 = n5 + 1;
                    }
                }
                n5 = n10;
                n10 = n11;
            }
            nArray[n20] = n18;
            n11 = (n19 & 0x200) != 0 ? 0x20000000 : 0;
            n18 = (n19 & 0x100) != 0 ? 0x10000000 : 0;
            n19 = (n19 & 0x800) != 0 ? Integer.MIN_VALUE : 0;
            nArray[n20 + 1] = n18 | n11 | n19 | n17 << 20 | n16;
            n19 = n20 + 3;
            nArray[n20 + 2] = n2 << 20 | n6;
            n11 = n10;
            n10 = n4;
            n6 = n9;
            n9 = n11;
            n4 = n19;
            n2 = n12;
            n11 = n5;
            n5 = n3;
        }
    }

    public static Field o(Class object, String string) {
        try {
            Field field = ((Class)object).getDeclaredField(string);
            return field;
        }
        catch (NoSuchFieldException noSuchFieldException) {
            Object object2;
            Object object3 = ((Class)object).getDeclaredFields();
            int n = ((Field[])object3).length;
            for (int j = 0; j < n; ++j) {
                object2 = object3[j];
                if (!string.equals(((Field)object2).getName())) continue;
                return object2;
            }
            object = ((Class)object).getName();
            object2 = Arrays.toString((Object[])object3);
            object3 = new StringBuilder("Field ");
            ((StringBuilder)object3).append(string);
            ((StringBuilder)object3).append(" for ");
            ((StringBuilder)object3).append((String)object);
            ((StringBuilder)object3).append(" not found. Known fields are ");
            ((StringBuilder)object3).append((String)object2);
            throw new RuntimeException(((StringBuilder)object3).toString());
        }
    }

    public static void q(int n, Object object, z z2) {
        if (object instanceof String) {
            object = (String)object;
            z2 = (s5)z2.t;
            z2.F(n, 2);
            z2.p((String)object);
            return;
        }
        z2.p(n, (p5)object);
    }

    public static int x(long l, Object object) {
        return (Integer)y7.r((long)l, (Object)object);
    }

    public final boolean A(Object object, int n, Object object2) {
        return this.z(n, object) == this.z(n, object2);
    }

    public final f6 C(int n) {
        return (f6)this.b[((n /= 3) << 1) + 1];
    }

    public final n7 D(int n) {
        Object[] objectArray = this.b;
        n7 n72 = (n7)objectArray[n = n / 3 << 1];
        if (n72 != null) {
            return n72;
        }
        n72 = l7.c.a((Class)objectArray[n + 1]);
        objectArray[n] = n72;
        return n72;
    }

    public final Object E(int n) {
        return this.b[(n /= 3) << 1];
    }

    public final int a(int n, int n2) {
        int[] nArray = this.a;
        int n3 = nArray.length / 3 - 1;
        while (n2 <= n3) {
            int n4 = n3 + n2 >>> 1;
            int n5 = n4 * 3;
            int n6 = nArray[n5];
            if (n == n6) {
                return n5;
            }
            if (n < n6) {
                n3 = n4 - 1;
                continue;
            }
            n2 = n4 + 1;
        }
        return -1;
    }

    public final c6 b() {
        this.i.getClass();
        return (c6)((c6)this.e).g(4);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void c(Object var1_1, Object var2_2) {
        block30: {
            if (!e7.F(var1_1)) break block30;
            var2_2.getClass();
            block24: for (var3_3 = 0; var3_3 < (var10_8 /* !! */  = this.a).length; var3_3 += 3) {
                var4_4 = this.w(var3_3);
                var8_7 = var4_4 & 1048575;
                var5_5 = var10_8 /* !! */ [var3_3];
                switch ((var4_4 & 0xFF00000) >>> 20) {
                    default: {
                        continue block24;
                    }
                    case 60: 
                    case 68: {
                        this.v(var1_1, var3_3, var2_2);
                        continue block24;
                    }
                    case 61: 
                    case 62: 
                    case 63: 
                    case 64: 
                    case 65: 
                    case 66: 
                    case 67: {
                        if (!this.y(var5_5, var3_3, var2_2)) continue block24;
                        y7.d((long)var8_7, (Object)var1_1, (Object)y7.r((long)var8_7, (Object)var2_2));
                        var4_4 = var10_8 /* !! */ [var3_3 + 2];
lbl18:
                        // 2 sources

                        while (true) {
                            y7.c((int)var5_5, (long)(var4_4 & 1048575), (Object)var1_1);
                            continue block24;
                            break;
                        }
                    }
                    case 51: 
                    case 52: 
                    case 53: 
                    case 54: 
                    case 55: 
                    case 56: 
                    case 57: 
                    case 58: 
                    case 59: {
                        if (!this.y(var5_5, var3_3, var2_2)) continue block24;
                        y7.d((long)var8_7, (Object)var1_1, (Object)y7.r((long)var8_7, (Object)var2_2));
                        var4_4 = var10_8 /* !! */ [var3_3 + 2];
                        ** continue;
                    }
                    case 50: {
                        var10_8 /* !! */  = (int[])p7.a;
                        var11_9 = y7.r((long)var8_7, (Object)var1_1);
                        var10_8 /* !! */  = (int[])y7.r((long)var8_7, (Object)var2_2);
                        this.l.getClass();
                        y7.d((long)var8_7, (Object)var1_1, (Object)z6.a((Object)var11_9, (Object)var10_8 /* !! */ ));
                        continue block24;
                    }
                    case 18: 
                    case 19: 
                    case 20: 
                    case 21: 
                    case 22: 
                    case 23: 
                    case 24: 
                    case 25: 
                    case 26: 
                    case 27: 
                    case 28: 
                    case 29: 
                    case 30: 
                    case 31: 
                    case 32: 
                    case 33: 
                    case 34: 
                    case 35: 
                    case 36: 
                    case 37: 
                    case 38: 
                    case 39: 
                    case 40: 
                    case 41: 
                    case 42: 
                    case 43: 
                    case 44: 
                    case 45: 
                    case 46: 
                    case 47: 
                    case 48: 
                    case 49: {
                        this.j.a(var8_7, var1_1, var2_2);
                        continue block24;
                    }
                    case 9: 
                    case 17: {
                        this.s(var1_1, var2_2, var3_3);
                        continue block24;
                    }
                    case 16: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        var10_8 /* !! */  = (int[])y7.c;
                        var6_6 = var10_8 /* !! */ .f(var8_7, var2_2);
lbl44:
                        // 5 sources

                        while (true) {
                            var10_8 /* !! */ .b(var1_1, var8_7, var6_6);
lbl46:
                            // 6 sources

                            while (true) {
                                this.u(var3_3, var1_1);
                                continue block24;
                                break;
                            }
                            break;
                        }
                    }
                    case 15: {
                        if (!this.z(var3_3, var2_2)) continue block24;
lbl51:
                        // 6 sources

                        while (true) {
                            y7.c((int)y7.c.e(var8_7, var2_2), (long)var8_7, (Object)var1_1);
                            ** GOTO lbl46
                            break;
                        }
                    }
                    case 14: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        var10_8 /* !! */  = (int[])y7.c;
                        var6_6 = var10_8 /* !! */ .f(var8_7, var2_2);
                        ** GOTO lbl44
                    }
                    case 13: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        ** GOTO lbl51
                    }
                    case 12: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        ** GOTO lbl51
                    }
                    case 11: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        ** GOTO lbl51
                    }
                    case 10: {
                        if (!this.z(var3_3, var2_2)) continue block24;
lbl70:
                        // 2 sources

                        while (true) {
                            y7.d((long)var8_7, (Object)var1_1, (Object)y7.r((long)var8_7, (Object)var2_2));
                            ** GOTO lbl46
                            break;
                        }
                    }
                    case 8: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        ** continue;
                    }
                    case 7: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        y7.n((Object)var1_1, (long)var8_7, (boolean)y7.s((long)var8_7, (Object)var2_2));
                        ** GOTO lbl46
                    }
                    case 6: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        ** GOTO lbl51
                    }
                    case 5: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        var10_8 /* !! */  = (int[])y7.c;
                        var6_6 = var10_8 /* !! */ .f(var8_7, var2_2);
                        ** GOTO lbl44
                    }
                    case 4: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        ** continue;
                    }
                    case 3: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        var10_8 /* !! */  = (int[])y7.c;
                        var6_6 = var10_8 /* !! */ .f(var8_7, var2_2);
                        ** GOTO lbl44
                    }
                    case 2: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        var10_8 /* !! */  = (int[])y7.c;
                        var6_6 = var10_8 /* !! */ .f(var8_7, var2_2);
                        ** continue;
                    }
                    case 1: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        y7.f((Object)var1_1, (long)var8_7, (float)y7.h((long)var8_7, (Object)var2_2));
                        ** GOTO lbl46
                    }
                    case 0: {
                        if (!this.z(var3_3, var2_2)) continue block24;
                        y7.e((Object)var1_1, (long)var8_7, (double)y7.a((long)var8_7, (Object)var2_2));
                        ** continue;
                    }
                }
            }
            p7.h((s7)this.k, (Object)var1_1, (Object)var2_2);
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(var1_1)));
    }

    public final void d(Object object, byte[] byArray, int n, int n2, l5 l52) {
        this.k(object, byArray, n, n2, 0, l52);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void e(Object var1_1, z var2_2) {
        var18_3 = this;
        var6_4 = var2_2.j();
        var19_5 = var18_3.l;
        var21_6 /* !! */  = var18_3.k;
        var20_7 = var18_3.a;
        if (var6_4 == 2) {
            var21_6 /* !! */ .getClass();
            ((c6)var1_1).zzb.e(var2_2);
            block142: for (var6_4 = ((int[])var20_7).length - 3; var6_4 >= 0; var6_4 -= 3) {
                var7_10 = var18_3.w(var6_4);
                var8_12 = var20_7[var6_4];
                switch ((var7_10 & 0xFF00000) >>> 20) {
                    default: {
                        continue block142;
                    }
                    case 68: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
lbl18:
                        // 2 sources

                        while (true) {
                            var21_6 /* !! */  = y7.r((long)(var7_10 & 1048575), (Object)var1_1);
                            var2_2.q((int)var8_12, var18_3.D(var6_4), (Object)var21_6 /* !! */ );
                            continue block142;
                            break;
                        }
                    }
                    case 67: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var15_14 = e7.B(var7_10 & 1048575, var1_1);
lbl25:
                        // 2 sources

                        while (true) {
                            var2_2.G(var15_14, (int)var8_12);
                            continue block142;
                            break;
                        }
                    }
                    case 66: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var7_10 = e7.x(var7_10 & 1048575, var1_1);
lbl31:
                        // 2 sources

                        while (true) {
                            var2_2.H((int)var8_12, var7_10);
                            continue block142;
                            break;
                        }
                    }
                    case 65: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var15_14 = e7.B(var7_10 & 1048575, var1_1);
lbl37:
                        // 2 sources

                        while (true) {
                            var2_2.E(var15_14, (int)var8_12);
                            continue block142;
                            break;
                        }
                    }
                    case 64: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var7_10 = e7.x(var7_10 & 1048575, var1_1);
lbl43:
                        // 2 sources

                        while (true) {
                            var2_2.F((int)var8_12, var7_10);
                            continue block142;
                            break;
                        }
                    }
                    case 63: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var7_10 = e7.x(var7_10 & 1048575, var1_1);
lbl49:
                        // 2 sources

                        while (true) {
                            var2_2.o((int)var8_12, var7_10);
                            continue block142;
                            break;
                        }
                    }
                    case 62: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var7_10 = e7.x(var7_10 & 1048575, var1_1);
lbl55:
                        // 2 sources

                        while (true) {
                            var2_2.J((int)var8_12, var7_10);
                            continue block142;
                            break;
                        }
                    }
                    case 61: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
lbl60:
                        // 2 sources

                        while (true) {
                            var2_2.p((int)var8_12, (p5)y7.r((long)(var7_10 & 1048575), (Object)var1_1));
                            continue block142;
                            break;
                        }
                    }
                    case 60: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
lbl65:
                        // 2 sources

                        while (true) {
                            var21_6 /* !! */  = y7.r((long)(var7_10 & 1048575), (Object)var1_1);
                            var2_2.A((int)var8_12, var18_3.D(var6_4), (Object)var21_6 /* !! */ );
                            continue block142;
                            break;
                        }
                    }
                    case 59: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
lbl71:
                        // 2 sources

                        while (true) {
                            e7.q((int)var8_12, y7.r((long)(var7_10 & 1048575), (Object)var1_1), var2_2);
                            continue block142;
                            break;
                        }
                    }
                    case 58: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var17_16 = (Boolean)y7.r((long)(var7_10 & 1048575), (Object)var1_1);
lbl77:
                        // 2 sources

                        while (true) {
                            var2_2.s((int)var8_12, var17_16);
                            continue block142;
                            break;
                        }
                    }
                    case 57: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var7_10 = e7.x(var7_10 & 1048575, var1_1);
lbl83:
                        // 2 sources

                        while (true) {
                            var2_2.z((int)var8_12, var7_10);
                            continue block142;
                            break;
                        }
                    }
                    case 56: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var15_14 = e7.B(var7_10 & 1048575, var1_1);
lbl89:
                        // 2 sources

                        while (true) {
                            var2_2.t(var15_14, (int)var8_12);
                            continue block142;
                            break;
                        }
                    }
                    case 55: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var7_10 = e7.x(var7_10 & 1048575, var1_1);
lbl95:
                        // 2 sources

                        while (true) {
                            var2_2.D((int)var8_12, var7_10);
                            continue block142;
                            break;
                        }
                    }
                    case 54: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var15_14 = e7.B(var7_10 & 1048575, var1_1);
lbl101:
                        // 2 sources

                        while (true) {
                            var2_2.I(var15_14, (int)var8_12);
                            continue block142;
                            break;
                        }
                    }
                    case 53: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var15_14 = e7.B(var7_10 & 1048575, var1_1);
lbl107:
                        // 2 sources

                        while (true) {
                            var2_2.C(var15_14, (int)var8_12);
                            continue block142;
                            break;
                        }
                    }
                    case 52: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var5_9 = ((Float)y7.r((long)(var7_10 & 1048575), (Object)var1_1)).floatValue();
lbl113:
                        // 2 sources

                        while (true) {
                            var2_2.n((int)var8_12, var5_9);
                            continue block142;
                            break;
                        }
                    }
                    case 51: {
                        if (!var18_3.y((int)var8_12, var6_4, var1_1)) continue block142;
                        var3_8 = (Double)y7.r((long)(var7_10 & 1048575), (Object)var1_1);
lbl119:
                        // 2 sources

                        while (true) {
                            var2_2.m(var3_8, (int)var8_12);
                            continue block142;
                            break;
                        }
                    }
                    case 50: {
                        if (y7.r((long)(var7_10 & 1048575), (Object)var1_1) == null) continue block142;
                        var1_1 = var18_3.E(var6_4);
                        var19_5.getClass();
                        z6.b((Object)var1_1);
                        throw null;
                    }
                    case 49: {
                        p7.f((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (n7)var18_3.D(var6_4));
                        continue block142;
                    }
                    case 48: {
                        p7.R((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 47: {
                        p7.Q((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 46: {
                        p7.P((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 45: {
                        p7.M((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 44: {
                        p7.u((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 43: {
                        p7.S((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 42: {
                        p7.g((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 41: {
                        p7.x((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 40: {
                        p7.A((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 39: {
                        p7.G((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 38: {
                        p7.T((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 37: {
                        p7.J((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 36: {
                        p7.D((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 35: {
                        p7.q((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)true);
                        continue block142;
                    }
                    case 34: {
                        p7.R((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 33: {
                        p7.Q((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 32: {
                        p7.P((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 31: {
                        p7.M((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 30: {
                        p7.u((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 29: {
                        p7.S((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 28: {
                        p7.e((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2);
                        continue block142;
                    }
                    case 27: {
                        p7.p((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (n7)var18_3.D(var6_4));
                        continue block142;
                    }
                    case 26: {
                        p7.o((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2);
                        continue block142;
                    }
                    case 25: {
                        p7.g((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 24: {
                        p7.x((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 23: {
                        p7.A((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 22: {
                        p7.G((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 21: {
                        p7.T((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 20: {
                        p7.J((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 19: {
                        p7.D((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 18: {
                        p7.q((int)var8_12, (List)((List)y7.r((long)(var7_10 & 1048575), (Object)var1_1)), (z)var2_2, (boolean)false);
                        continue block142;
                    }
                    case 17: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        ** continue;
                    }
                    case 16: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var15_14 = y7.o((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 15: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var7_10 = y7.k((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 14: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var15_14 = y7.o((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 13: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var7_10 = y7.k((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 12: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var7_10 = y7.k((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 11: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var7_10 = y7.k((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 10: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        ** continue;
                    }
                    case 9: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        ** continue;
                    }
                    case 8: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        ** continue;
                    }
                    case 7: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var17_16 = y7.s((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 6: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var7_10 = y7.k((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 5: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var15_14 = y7.o((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 4: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var7_10 = y7.k((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 3: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var15_14 = y7.o((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 2: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var15_14 = y7.o((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 1: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var5_9 = y7.h((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                    case 0: {
                        if (!var18_3.z(var6_4, var1_1)) continue block142;
                        var3_8 = y7.a((long)(var7_10 & 1048575), (Object)var1_1);
                        ** continue;
                    }
                }
            }
            return;
        }
        var8_13 = ((int[])var20_7).length;
        var6_4 = 1048575;
        var7_11 = 0;
        var9_17 = 0;
        var18_3 = var20_7;
        while (true) {
            var20_7 = this;
            if (var9_17 >= var8_13) break;
            var12_20 = var20_7.w(var9_17);
            var13_21 = var18_3[var9_17];
            var14_22 = (var12_20 & 0xFF00000) >>> 20;
            var20_7 = e7.n;
            if (var14_22 <= 17) {
                var11_19 /* !! */  = var18_3[var9_17 + 2];
                var10_18 = var11_19 /* !! */  & 1048575;
                if (var10_18 != var6_4) {
                    var6_4 = var10_18 == 1048575 ? 0 : var20_7.getInt(var1_1, var10_18);
                    var7_11 = var6_4;
                    var6_4 = var10_18;
                }
                var11_19 /* !! */  = 1 << (var11_19 /* !! */  >>> 20);
                var10_18 = var6_4;
                var6_4 = var7_11;
                var7_11 = var10_18;
            } else {
                var10_18 = var7_11;
                var11_19 /* !! */  = false;
                var7_11 = var6_4;
                var6_4 = var10_18;
            }
            var15_15 = var12_20 & 1048575;
            switch (var14_22) {
                default: {
                    break;
                }
                case 68: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var20_7 = var20_7.getObject(var1_1, var15_15);
                    var2_2.q((int)var13_21, this.D(var9_17), var20_7);
                    break;
                }
                case 67: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.G(e7.B(var15_15, var1_1), (int)var13_21);
                    break;
                }
                case 66: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.H((int)var13_21, e7.x(var15_15, var1_1));
                    break;
                }
                case 65: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.E(e7.B(var15_15, var1_1), (int)var13_21);
                    break;
                }
                case 64: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.F((int)var13_21, e7.x(var15_15, var1_1));
                    break;
                }
                case 63: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.o((int)var13_21, e7.x(var15_15, var1_1));
                    break;
                }
                case 62: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.J((int)var13_21, e7.x(var15_15, var1_1));
                    break;
                }
                case 61: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.p((int)var13_21, (p5)var20_7.getObject(var1_1, var15_15));
                    break;
                }
                case 60: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var20_7 = var20_7.getObject(var1_1, var15_15);
                    var2_2.A((int)var13_21, this.D(var9_17), var20_7);
                    break;
                }
                case 59: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    e7.q((int)var13_21, var20_7.getObject(var1_1, var15_15), var2_2);
                    break;
                }
                case 58: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.s((int)var13_21, ((Boolean)y7.r((long)var15_15, (Object)var1_1)).booleanValue());
                    break;
                }
                case 57: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.z((int)var13_21, e7.x(var15_15, var1_1));
                    break;
                }
                case 56: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.t(e7.B(var15_15, var1_1), (int)var13_21);
                    break;
                }
                case 55: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.D((int)var13_21, e7.x(var15_15, var1_1));
                    break;
                }
                case 54: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.I(e7.B(var15_15, var1_1), (int)var13_21);
                    break;
                }
                case 53: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.C(e7.B(var15_15, var1_1), (int)var13_21);
                    break;
                }
                case 52: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.n((int)var13_21, ((Float)y7.r((long)var15_15, (Object)var1_1)).floatValue());
                    break;
                }
                case 51: {
                    if (!this.y((int)var13_21, var9_17, var1_1)) break;
                    var2_2.m(((Double)y7.r((long)var15_15, (Object)var1_1)).doubleValue(), (int)var13_21);
                    break;
                }
                case 50: {
                    if (var20_7.getObject(var1_1, var15_15) == null) break;
                    var1_1 = this.E(var9_17);
                    var19_5.getClass();
                    z6.b((Object)var1_1);
                    throw null;
                }
                case 49: {
                    p7.f((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (n7)this.D(var9_17));
                    break;
                }
                case 48: {
                    p7.R((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 47: {
                    p7.Q((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 46: {
                    p7.P((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 45: {
                    p7.M((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 44: {
                    p7.u((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 43: {
                    p7.S((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 42: {
                    p7.g((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 41: {
                    p7.x((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 40: {
                    p7.A((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 39: {
                    p7.G((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 38: {
                    p7.T((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 37: {
                    p7.J((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 36: {
                    p7.D((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 35: {
                    p7.q((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)true);
                    break;
                }
                case 34: {
                    p7.R((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 33: {
                    p7.Q((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 32: {
                    p7.P((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 31: {
                    p7.M((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 30: {
                    p7.u((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 29: {
                    p7.S((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 28: {
                    p7.e((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2);
                    break;
                }
                case 27: {
                    p7.p((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (n7)this.D(var9_17));
                    break;
                }
                case 26: {
                    p7.o((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2);
                    break;
                }
                case 25: {
                    p7.g((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 24: {
                    p7.x((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 23: {
                    p7.A((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 22: {
                    p7.G((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 21: {
                    p7.T((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 20: {
                    p7.J((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 19: {
                    p7.D((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 18: {
                    p7.q((int)var18_3[var9_17], (List)((List)var20_7.getObject(var1_1, var15_15)), (z)var2_2, (boolean)false);
                    break;
                }
                case 17: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var20_7 = var20_7.getObject(var1_1, var15_15);
                    var2_2.q((int)var13_21, this.D(var9_17), var20_7);
                    break;
                }
                case 16: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.G(var20_7.getLong(var1_1, var15_15), (int)var13_21);
                    break;
                }
                case 15: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.H((int)var13_21, var20_7.getInt(var1_1, var15_15));
                    break;
                }
                case 14: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.E(var20_7.getLong(var1_1, var15_15), (int)var13_21);
                    break;
                }
                case 13: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.F((int)var13_21, var20_7.getInt(var1_1, var15_15));
                    break;
                }
                case 12: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.o((int)var13_21, var20_7.getInt(var1_1, var15_15));
                    break;
                }
                case 11: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.J((int)var13_21, var20_7.getInt(var1_1, var15_15));
                    break;
                }
                case 10: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.p((int)var13_21, (p5)var20_7.getObject(var1_1, var15_15));
                    break;
                }
                case 9: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var20_7 = var20_7.getObject(var1_1, var15_15);
                    var2_2.A((int)var13_21, this.D(var9_17), var20_7);
                    break;
                }
                case 8: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    e7.q((int)var13_21, var20_7.getObject(var1_1, var15_15), var2_2);
                    break;
                }
                case 7: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.s((int)var13_21, y7.s((long)var15_15, (Object)var1_1));
                    break;
                }
                case 6: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.z((int)var13_21, var20_7.getInt(var1_1, var15_15));
                    break;
                }
                case 5: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.t(var20_7.getLong(var1_1, var15_15), (int)var13_21);
                    break;
                }
                case 4: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.D((int)var13_21, var20_7.getInt(var1_1, var15_15));
                    break;
                }
                case 3: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.I(var20_7.getLong(var1_1, var15_15), (int)var13_21);
                    break;
                }
                case 2: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.C(var20_7.getLong(var1_1, var15_15), (int)var13_21);
                    break;
                }
                case 1: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.n((int)var13_21, y7.h((long)var15_15, (Object)var1_1));
                    break;
                }
                case 0: {
                    if (!this.t(var9_17, var7_11, var6_4, (int)var11_19 /* !! */ , var1_1)) break;
                    var2_2.m(y7.a((long)var15_15, (Object)var1_1), (int)var13_21);
                }
            }
            var10_18 = var9_17 + 3;
            var20_7 = this;
            var9_17 = var6_4;
            var6_4 = var7_11;
            var7_11 = var9_17;
            var9_17 = var10_18;
        }
        var21_6 /* !! */ .getClass();
        ((c6)var1_1).zzb.e(var2_2);
    }

    /*
     * Unable to fully structure code
     */
    public final int f(Object var1_1) {
        var2_2 = 1048575;
        var3_3 = 0;
        var7_5 = 0;
        for (var6_4 = 0; var6_4 < ((int[])(var14_13 = this.a)).length; var6_4 += 3) {
            var10_10 = this.w(var6_4);
            var9_9 = (0xFF00000 & var10_10) >>> 20;
            var8_8 = var14_13[var6_4];
            var11_11 = var14_13[var6_4 + 2];
            var5_7 = var11_11 & 1048575;
            var14_13 = e7.n;
            if (var9_9 <= 17) {
                var4_6 = var2_2;
                if (var5_7 != var2_2) {
                    var3_3 = var5_7 == 1048575 ? 0 : var14_13.getInt(var1_1, var5_7);
                    var4_6 = var5_7;
                }
                var2_2 = 1 << (var11_11 >>> 20);
            } else {
                var5_7 = 0;
                var4_6 = var2_2;
                var2_2 = var5_7;
            }
            var12_12 = var10_10 & 1048575;
            if (var9_9 >= x5.t.a()) {
                x5.u.a();
            }
            block0 : switch (var9_9) {
                default: {
                    var5_7 = var7_5;
                    break;
                }
                case 68: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var14_13 = var14_13.getObject(var1_1, var12_12);
lbl33:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.e((int)var8_8, (c7)((c7)var14_13), (n7)this.D(var6_4));
lbl35:
                        // 32 sources

                        while (true) {
                            var5_7 = var7_5 + var2_2;
                            break block0;
                            break;
                        }
                        break;
                    }
                }
                case 67: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var12_12 = e7.B(var12_12, var1_1);
lbl42:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.u((long)var12_12, (int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 66: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var2_2 = e7.x(var12_12, var1_1);
lbl49:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.v((int)var8_8, (int)var2_2);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 65: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
lbl55:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.q((int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 64: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
lbl61:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.t((int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 63: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var2_2 = e7.x(var12_12, var1_1);
lbl68:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.c((int)var8_8, (int)var2_2);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 62: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var2_2 = e7.x(var12_12, var1_1);
lbl75:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.z((int)var8_8, (int)var2_2);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 61: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var14_13 = var14_13.getObject(var1_1, var12_12);
lbl82:
                    // 4 sources

                    while (true) {
                        var2_2 = s5.d((int)var8_8, (p5)((p5)var14_13));
                        ** GOTO lbl35
                        break;
                    }
                }
                case 60: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var14_13 = var14_13.getObject(var1_1, var12_12);
lbl89:
                    // 2 sources

                    while (true) {
                        var2_2 = p7.a((int)var8_8, (n7)this.D(var6_4), (Object)var14_13);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 59: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var14_13 = var15_14 = var14_13.getObject(var1_1, var12_12);
                    if (!(var15_14 instanceof p5)) ** GOTO lbl99
                    var14_13 = var15_14;
                    ** GOTO lbl82
lbl99:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.f((int)var8_8, (String)((String)var14_13));
                        ** GOTO lbl35
                        break;
                    }
                }
                case 58: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
lbl105:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.i((int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 57: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
lbl111:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.m((int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 56: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
lbl117:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.j((int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 55: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var2_2 = e7.x(var12_12, var1_1);
lbl124:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.r((int)var8_8, (int)var2_2);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 54: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var12_12 = e7.B(var12_12, var1_1);
lbl131:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.x((long)var12_12, (int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 53: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    var12_12 = e7.B(var12_12, var1_1);
lbl138:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.n((long)var12_12, (int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 52: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
lbl144:
                    // 2 sources

                    while (true) {
                        var2_2 = s5.b((int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 51: {
                    var5_7 = var7_5;
                    if (!this.y(var8_8, var6_4, var1_1)) break;
                    while (true) {
                        var2_2 = s5.k((int)var8_8);
                        ** GOTO lbl35
                        break;
                    }
                }
                case 50: {
                    var14_13 = var14_13.getObject(var1_1, var12_12);
                    var15_14 = this.E(var6_4);
                    this.l.getClass();
                    z6.c((Object)var14_13, (Object)var15_14);
                    var5_7 = var7_5;
                    break;
                }
                case 49: {
                    var2_2 = p7.c((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)), (n7)this.D(var6_4));
                    ** GOTO lbl35
                }
                case 48: {
                    var2_2 = p7.I((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
lbl168:
                    // 14 sources

                    while (true) {
                        var5_7 = s5.y((int)var8_8);
                        var5_7 = var7_5 + (s5.B((int)var2_2) + var5_7 + var2_2);
                        break block0;
                        break;
                    }
                }
                case 47: {
                    var2_2 = p7.F((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 46: {
                    var2_2 = p7.w((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 45: {
                    var2_2 = p7.t((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 44: {
                    var2_2 = p7.n((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 43: {
                    var2_2 = p7.L((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 42: {
                    var2_2 = p7.d((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 41: {
                    var2_2 = p7.t((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 40: {
                    var2_2 = p7.w((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 39: {
                    var2_2 = p7.z((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 38: {
                    var2_2 = p7.O((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 37: {
                    var2_2 = p7.C((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 36: {
                    var2_2 = p7.t((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** GOTO lbl168
                }
                case 35: {
                    var2_2 = p7.w((List)((List)var14_13.getObject(var1_1, var12_12)));
                    var5_7 = var7_5;
                    if (var2_2 <= 0) break;
                    ** continue;
                }
                case 34: {
                    var2_2 = p7.H((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 33: {
                    var2_2 = p7.E((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 18: 
                case 23: 
                case 32: {
                    var2_2 = p7.v((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 19: 
                case 24: 
                case 31: {
                    var2_2 = p7.s((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 30: {
                    var2_2 = p7.l((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 29: {
                    var2_2 = p7.K((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 28: {
                    var2_2 = p7.k((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 27: {
                    var2_2 = p7.m((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)), (n7)this.D(var6_4));
                    ** GOTO lbl35
                }
                case 26: {
                    var2_2 = p7.r((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 25: {
                    var2_2 = p7.b((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 22: {
                    var2_2 = p7.y((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 21: {
                    var2_2 = p7.N((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** GOTO lbl35
                }
                case 20: {
                    var2_2 = p7.B((int)var8_8, (List)((List)var14_13.getObject(var1_1, var12_12)));
                    ** continue;
                }
                case 17: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var14_13 = var14_13.getObject(var1_1, var12_12);
                    ** continue;
                }
                case 16: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var12_12 = var14_13.getLong(var1_1, var12_12);
                    ** continue;
                }
                case 15: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var2_2 = var14_13.getInt(var1_1, var12_12);
                    ** continue;
                }
                case 14: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    ** continue;
                }
                case 13: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    ** continue;
                }
                case 12: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var2_2 = var14_13.getInt(var1_1, var12_12);
                    ** continue;
                }
                case 11: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var2_2 = var14_13.getInt(var1_1, var12_12);
                    ** continue;
                }
                case 10: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var14_13 = var14_13.getObject(var1_1, var12_12);
                    ** GOTO lbl82
                }
                case 9: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var14_13 = var14_13.getObject(var1_1, var12_12);
                    ** continue;
                }
                case 8: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var14_13 = var15_14 = var14_13.getObject(var1_1, var12_12);
                    if (!(var15_14 instanceof p5)) ** continue;
                    var14_13 = var15_14;
                    ** continue;
                }
                case 7: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    ** continue;
                }
                case 6: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    ** continue;
                }
                case 5: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    ** continue;
                }
                case 4: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var2_2 = var14_13.getInt(var1_1, var12_12);
                    ** continue;
                }
                case 3: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var12_12 = var14_13.getLong(var1_1, var12_12);
                    ** continue;
                }
                case 2: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    var12_12 = var14_13.getLong(var1_1, var12_12);
                    ** continue;
                }
                case 1: {
                    var5_7 = var7_5;
                    if (!this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) break;
                    ** continue;
                }
                case 0: {
                    var5_7 = var7_5;
                    if (this.t(var6_4, var4_6, var3_3, var2_2, var1_1)) ** continue;
                }
            }
            var2_2 = var4_6;
            var7_5 = var5_7;
        }
        this.k.getClass();
        return s7.a((t7)s7.b((Object)var1_1)) + var7_5;
    }

    /*
     * Unable to fully structure code
     */
    public final void g(Object var1_1) {
        if (!e7.F(var1_1)) {
            return;
        }
        var7_2 = var1_1 instanceof c6;
        var2_3 = 0;
        if (var7_2) {
            var8_4 = (c6)var1_1;
            var8_4.n(0x7FFFFFFF);
            var8_4.zza = 0;
            var8_4.p();
        }
        var9_5 = this.a;
        var3_6 = var9_5.length;
        while (var2_3 < var3_6) {
            var4_7 = this.w(var2_3);
            var5_8 = 1048575 & var4_7;
            var4_7 = (var4_7 & 0xFF00000) >>> 20;
            var8_4 = e7.n;
            if (var4_7 == 9) ** GOTO lbl-1000
            if (var4_7 == 60 || var4_7 == 68) ** GOTO lbl33
            block0 : switch (var4_7) {
                default: {
                    break;
                }
                case 50: {
                    var10_9 = var8_4.getObject(var1_1, var5_8);
                    if (var10_9 == null) break;
                    this.l.getClass();
                    z6.e((Object)var10_9);
                    var8_4.putObject(var1_1, var5_8, var10_9);
                    break;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 31: 
                case 32: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 47: 
                case 48: 
                case 49: {
                    this.j.b(var5_8, var1_1);
                    break;
                }
lbl33:
                // 1 sources

                if (!this.y(var9_5[var2_3], var2_3, var1_1)) break;
                while (true) {
                    this.D(var2_3).g(var8_4.getObject(var1_1, var5_8));
                    break block0;
                    break;
                }
                case 17: lbl-1000:
                // 2 sources

                {
                    if (this.z(var2_3, var1_1)) ** continue;
                }
            }
            var2_3 += 3;
        }
        this.k.getClass();
        s7.c((Object)var1_1);
    }

    public final boolean h(Object object, Object object2) {
        int[] nArray = this.a;
        int n = nArray.length;
        block22: for (int j = 0; j < n; j += 3) {
            block23: {
                int n2 = this.w(j);
                long l = n2 & 0xFFFFF;
                switch ((n2 & 0xFF00000) >>> 20) {
                    default: {
                        continue block22;
                    }
                    case 51: 
                    case 52: 
                    case 53: 
                    case 54: 
                    case 55: 
                    case 56: 
                    case 57: 
                    case 58: 
                    case 59: 
                    case 60: 
                    case 61: 
                    case 62: 
                    case 63: 
                    case 64: 
                    case 65: 
                    case 66: 
                    case 67: 
                    case 68: {
                        long l2 = nArray[j + 2] & 0xFFFFF;
                        w7 w72 = y7.c;
                        if (w72.e(l2, object) == w72.e(l2, object2) && p7.j((Object)y7.r((long)l, (Object)object), (Object)y7.r((long)l, (Object)object2))) continue block22;
                        break block23;
                    }
                    case 18: 
                    case 19: 
                    case 20: 
                    case 21: 
                    case 22: 
                    case 23: 
                    case 24: 
                    case 25: 
                    case 26: 
                    case 27: 
                    case 28: 
                    case 29: 
                    case 30: 
                    case 31: 
                    case 32: 
                    case 33: 
                    case 34: 
                    case 35: 
                    case 36: 
                    case 37: 
                    case 38: 
                    case 39: 
                    case 40: 
                    case 41: 
                    case 42: 
                    case 43: 
                    case 44: 
                    case 45: 
                    case 46: 
                    case 47: 
                    case 48: 
                    case 49: 
                    case 50: {
                        if (p7.j((Object)y7.r((long)l, (Object)object), (Object)y7.r((long)l, (Object)object2))) continue block22;
                        break block23;
                    }
                    case 17: {
                        if (this.A(object, j, object2) && p7.j((Object)y7.r((long)l, (Object)object), (Object)y7.r((long)l, (Object)object2))) continue block22;
                        break block23;
                    }
                    case 16: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).f(l, object) == w72.f(l, object2)) continue block22;
                        break block23;
                    }
                    case 15: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).e(l, object) == w72.e(l, object2)) continue block22;
                        break block23;
                    }
                    case 14: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).f(l, object) == w72.f(l, object2)) continue block22;
                        break block23;
                    }
                    case 13: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).e(l, object) == w72.e(l, object2)) continue block22;
                        break block23;
                    }
                    case 12: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).e(l, object) == w72.e(l, object2)) continue block22;
                        break block23;
                    }
                    case 11: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).e(l, object) == w72.e(l, object2)) continue block22;
                        break block23;
                    }
                    case 10: {
                        if (this.A(object, j, object2) && p7.j((Object)y7.r((long)l, (Object)object), (Object)y7.r((long)l, (Object)object2))) continue block22;
                        break block23;
                    }
                    case 9: {
                        if (this.A(object, j, object2) && p7.j((Object)y7.r((long)l, (Object)object), (Object)y7.r((long)l, (Object)object2))) continue block22;
                        break block23;
                    }
                    case 8: {
                        if (this.A(object, j, object2) && p7.j((Object)y7.r((long)l, (Object)object), (Object)y7.r((long)l, (Object)object2))) continue block22;
                        break block23;
                    }
                    case 7: {
                        if (this.A(object, j, object2) && y7.s((long)l, (Object)object) == y7.s((long)l, (Object)object2)) continue block22;
                        break block23;
                    }
                    case 6: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).e(l, object) == w72.e(l, object2)) continue block22;
                        break block23;
                    }
                    case 5: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).f(l, object) == w72.f(l, object2)) continue block22;
                        break block23;
                    }
                    case 4: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).e(l, object) == w72.e(l, object2)) continue block22;
                        break block23;
                    }
                    case 3: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).f(l, object) == w72.f(l, object2)) continue block22;
                        break block23;
                    }
                    case 2: {
                        w7 w72;
                        if (this.A(object, j, object2) && (w72 = y7.c).f(l, object) == w72.f(l, object2)) continue block22;
                        break block23;
                    }
                    case 1: {
                        if (this.A(object, j, object2) && Float.floatToIntBits(y7.h((long)l, (Object)object)) == Float.floatToIntBits(y7.h((long)l, (Object)object2))) continue block22;
                        break block23;
                    }
                    case 0: {
                        if (!this.A(object, j, object2) || Double.doubleToLongBits(y7.a((long)l, (Object)object)) != Double.doubleToLongBits(y7.a((long)l, (Object)object2))) break block23;
                    }
                }
                continue;
            }
            return false;
        }
        this.k.getClass();
        return ((c6)object).zzb.equals((Object)((c6)object2).zzb);
    }

    /*
     * Unable to fully structure code
     */
    public final int i(Object var1_1) {
        var16_2 = this.a;
        var10_3 = var16_2.length;
        var6_5 = 0;
        for (var7_4 = 0; var7_4 < var10_3; var7_4 += 3) {
            var11_11 = this.w(var7_4);
            var8_9 = var16_2[var7_4];
            var12_12 = 1048575 & var11_11;
            var9_10 = 1237;
            var5_8 = 37;
            block0 : switch ((var11_11 & 0xFF00000) >>> 20) {
                default: {
                    var5_8 = var6_5;
                    break;
                }
                case 68: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
lbl17:
                    // 2 sources

                    while (true) {
                        var15_14 = y7.r((long)var12_12, (Object)var1_1);
                        var5_8 = var6_5 * 53;
lbl20:
                        // 2 sources

                        while (true) {
                            var6_5 = var15_14.hashCode();
lbl22:
                            // 10 sources

                            while (true) {
                                var5_8 = var6_5 + var5_8;
                                break block0;
                                break;
                            }
                            break;
                        }
                        break;
                    }
                }
                case 67: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
lbl28:
                    // 2 sources

                    while (true) {
                        var5_8 = var6_5 * 53;
                        var6_5 = e6.a((long)e7.B(var12_12, var1_1));
                        ** GOTO lbl22
                        break;
                    }
                }
                case 66: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
lbl35:
                    // 4 sources

                    while (true) {
                        var5_8 = var6_5 * 53;
                        var6_5 = e7.x(var12_12, var1_1);
                        ** GOTO lbl22
                        break;
                    }
                }
                case 65: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    ** continue;
                }
                case 64: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    ** GOTO lbl35
                }
                case 63: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    ** GOTO lbl35
                }
                case 62: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    ** continue;
                }
                case 61: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    var5_8 = var6_5 * 53;
                    var15_14 = y7.r((long)var12_12, (Object)var1_1);
                    ** continue;
                }
                case 60: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    ** continue;
                }
                case 59: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    var5_8 = var6_5 * 53;
                    var6_5 = ((String)y7.r((long)var12_12, (Object)var1_1)).hashCode();
                    ** GOTO lbl22
                }
                case 58: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    var8_9 = var6_5 * 53;
                    var14_13 = (Boolean)y7.r((long)var12_12, (Object)var1_1);
                    var15_14 = e6.a;
                    var5_8 = var8_9;
                    var6_5 = var9_10;
                    if (!var14_13) ** GOTO lbl83
                    var5_8 = var8_9;
lbl81:
                    // 2 sources

                    while (true) {
                        var6_5 = 1231;
lbl83:
                        // 3 sources

                        while (true) {
                            var5_8 = var6_5 + var5_8;
                            break block0;
                            break;
                        }
                        break;
                    }
                }
                case 57: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
lbl89:
                    // 2 sources

                    while (true) {
                        var5_8 = var6_5 * 53;
                        var6_5 = e7.x(var12_12, var1_1);
                        ** GOTO lbl22
                        break;
                    }
                }
                case 56: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
lbl96:
                    // 3 sources

                    while (true) {
                        var5_8 = var6_5 * 53;
                        var12_12 = e7.B(var12_12, var1_1);
lbl99:
                        // 3 sources

                        while (true) {
                            var6_5 = e6.a((long)var12_12);
                            ** GOTO lbl22
                            break;
                        }
                        break;
                    }
                }
                case 55: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    ** continue;
                }
                case 54: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    ** GOTO lbl96
                }
                case 53: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    ** continue;
                }
                case 52: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    var5_8 = var6_5 * 53;
                    var4_7 = ((Float)y7.r((long)var12_12, (Object)var1_1)).floatValue();
lbl119:
                    // 2 sources

                    while (true) {
                        var6_5 = Float.floatToIntBits(var4_7);
                        ** GOTO lbl22
                        break;
                    }
                }
                case 51: {
                    var5_8 = var6_5;
                    if (!this.y(var8_9, var7_4, var1_1)) break;
                    var5_8 = var6_5 * 53;
                    var2_6 = (Double)y7.r((long)var12_12, (Object)var1_1);
lbl127:
                    // 2 sources

                    while (true) {
                        var12_12 = Double.doubleToLongBits(var2_6);
                        ** GOTO lbl99
                        break;
                    }
                }
                case 10: 
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 31: 
                case 32: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 47: 
                case 48: 
                case 49: 
                case 50: {
                    var5_8 = var6_5 * 53;
                    var6_5 = y7.r((long)var12_12, (Object)var1_1).hashCode();
                    ** GOTO lbl22
                }
                case 17: {
                    var15_14 = y7.r((long)var12_12, (Object)var1_1);
                    if (var15_14 == null) ** GOTO lbl139
lbl137:
                    // 2 sources

                    while (true) {
                        var5_8 = var15_14.hashCode();
lbl139:
                        // 3 sources

                        while (true) {
                            var5_8 = var6_5 * 53 + var5_8;
                            break block0;
                            break;
                        }
                        break;
                    }
                }
                case 16: {
                    var5_8 = var6_5 * 53;
lbl144:
                    // 5 sources

                    while (true) {
                        var12_12 = y7.c.f(var12_12, var1_1);
                        ** continue;
                        break;
                    }
                }
                case 15: {
                    var5_8 = var6_5 * 53;
lbl149:
                    // 6 sources

                    while (true) {
                        var6_5 = y7.c.e(var12_12, var1_1);
                        ** GOTO lbl22
                        break;
                    }
                }
                case 14: {
                    var5_8 = var6_5 * 53;
                    ** GOTO lbl144
                }
                case 13: {
                    var5_8 = var6_5 * 53;
                    ** GOTO lbl149
                }
                case 12: {
                    var5_8 = var6_5 * 53;
                    ** GOTO lbl149
                }
                case 11: {
                    var5_8 = var6_5 * 53;
                    ** GOTO lbl149
                }
                case 9: {
                    if ((var15_14 = y7.r((long)var12_12, (Object)var1_1)) == null) ** continue;
                    ** continue;
                }
                case 8: {
                    var5_8 = var6_5 * 53;
                    var6_5 = ((String)y7.r((long)var12_12, (Object)var1_1)).hashCode();
                    ** continue;
                }
                case 7: {
                    var8_9 = var6_5 * 53;
                    var14_13 = y7.s((long)var12_12, (Object)var1_1);
                    var15_14 = e6.a;
                    var5_8 = var8_9;
                    var6_5 = var9_10;
                    if (!var14_13) ** continue;
                    var5_8 = var8_9;
                    ** continue;
                }
                case 6: {
                    var5_8 = var6_5 * 53;
                    ** GOTO lbl149
                }
                case 5: {
                    var5_8 = var6_5 * 53;
                    ** GOTO lbl144
                }
                case 4: {
                    var5_8 = var6_5 * 53;
                    ** continue;
                }
                case 3: {
                    var5_8 = var6_5 * 53;
                    ** GOTO lbl144
                }
                case 2: {
                    var5_8 = var6_5 * 53;
                    ** continue;
                }
                case 1: {
                    var5_8 = var6_5 * 53;
                    var4_7 = y7.h((long)var12_12, (Object)var1_1);
                    ** continue;
                }
                case 0: {
                    var5_8 = var6_5 * 53;
                    var2_6 = y7.a((long)var12_12, (Object)var1_1);
                    ** continue;
                }
            }
            var6_5 = var5_8;
        }
        this.k.getClass();
        return ((c6)var1_1).zzb.hashCode() + var6_5 * 53;
    }

    public final boolean j(Object object) {
        int n = 1048575;
        int n2 = 0;
        for (int j = 0; j < this.g; ++j) {
            int n3 = this.f[j];
            Object object2 = this.a;
            int n4 = object2[n3];
            int n5 = this.w(n3);
            int n6 = object2[n3 + 2];
            int n8 = n6 & 0xFFFFF;
            n6 = 1 << (n6 >>> 20);
            if (n8 != n) {
                if (n8 != 1048575) {
                    n2 = e7.n.getInt(object, n8);
                }
                n = n8;
            }
            if ((0x10000000 & n5) != 0 && !this.t(n3, n, n2, n6, object)) {
                return false;
            }
            n8 = (0xFF00000 & n5) >>> 20;
            if (n8 != 9 && n8 != 17) {
                if (n8 != 27) {
                    if (n8 != 60 && n8 != 68) {
                        if (n8 != 49) {
                            if (n8 != 50) continue;
                            object2 = y7.r((long)(n5 & 0xFFFFF), (Object)object);
                            this.l.getClass();
                            if (z6.f((Object)object2).isEmpty()) continue;
                            z6.b((Object)this.E(n3));
                            throw null;
                        }
                    } else {
                        if (!this.y(n4, n3, object) || this.D(n3).j(y7.r((long)(n5 & 0xFFFFF), (Object)object))) continue;
                        return false;
                    }
                }
                if ((object2 = (Object)((List)y7.r((long)(n5 & 0xFFFFF), (Object)object))).isEmpty()) continue;
                n7 n72 = this.D(n3);
                for (n8 = 0; n8 < object2.size(); ++n8) {
                    if (n72.j(object2.get(n8))) continue;
                    return false;
                }
                continue;
            }
            if (!this.t(n3, n, n2, n6, object) || this.D(n3).j(y7.r((long)(n5 & 0xFFFFF), (Object)object))) continue;
            return false;
        }
        return true;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final int k(Object var1_1, byte[] var2_2, int var3_3, int var4_4, int var5_5, l5 var6_6) {
        block171: {
            block183: {
                block182: {
                    block181: {
                        block170: {
                            block166: {
                                var28_7 = this;
                                var27_8 = var1_1;
                                var26_9 /* !! */  = var2_2 /* !! */ ;
                                var9_10 = var4_4;
                                var7_11 = var5_5;
                                var25_12 = var6_6 /* !! */ ;
                                if (!e7.F(var1_1)) break block171;
                                var23_13 = e7.n;
                                var12_14 = -1;
                                var13_15 = 0;
                                var8_16 = 0;
                                var11_17 = 0;
                                var10_18 = 1048575;
                                var7_11 = var3_3;
                                var3_3 = var9_10;
                                block48: while (true) {
                                    block173: {
                                        block168: {
                                            block169: {
                                                block180: {
                                                    block176: {
                                                        block177: {
                                                            block178: {
                                                                block179: {
                                                                    block167: {
                                                                        block175: {
                                                                            block174: {
                                                                                block172: {
                                                                                    var9_10 = var5_5;
                                                                                    var31_29 = var28_7.a;
                                                                                    var30_28 = var28_7.l;
                                                                                    if (var7_11 >= var3_3) break block166;
                                                                                    var9_10 = var7_11 + 1;
                                                                                    if ((var7_11 = var26_9 /* !! */ [var7_11]) < 0) {
                                                                                        var9_10 = z5.e((int)var7_11, (byte[])var26_9 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                        var7_11 = var25_12.a;
                                                                                    }
                                                                                    var8_16 = var7_11 >>> 3;
                                                                                    var16_21 = var7_11 & 7;
                                                                                    var3_3 = var28_7.d;
                                                                                    var14_19 = var28_7.c;
                                                                                    if (var8_16 > var12_14) {
                                                                                        var12_14 = var13_15 / 3;
                                                                                        var3_3 = var8_16 >= var14_19 && var8_16 <= var3_3 ? var28_7.a(var8_16, var12_14) : -1;
                                                                                    } else {
                                                                                        var3_3 = var8_16 >= var14_19 && var8_16 <= var3_3 ? var28_7.a(var8_16, 0) : -1;
                                                                                    }
                                                                                    var24_26 /* !! */  = t7.f;
                                                                                    if (var3_3 != -1) break block172;
                                                                                    var28_7 = var25_12;
                                                                                    var25_12 = var24_26 /* !! */ ;
                                                                                    var3_3 = var7_11;
                                                                                    var7_11 = var4_4;
                                                                                    var12_14 = var11_17;
                                                                                    var11_17 = 0;
                                                                                    var24_26 /* !! */  = var28_7;
                                                                                    break block173;
                                                                                }
                                                                                var14_19 = var31_29[var3_3 + 1];
                                                                                var17_22 = (var14_19 & 0xFF00000) >>> 20;
                                                                                var18_23 = var14_19 & 1048575;
                                                                                if (var17_22 > 17) break block174;
                                                                                var12_14 = var31_29[var3_3 + 2];
                                                                                var15_20 = 1 << (var12_14 >>> 20);
                                                                                if ((var12_14 &= 1048575) != var10_18) {
                                                                                    if (var10_18 != 1048575) {
                                                                                        var23_13.putInt(var27_8, var10_18, var11_17);
                                                                                    }
                                                                                    var10_18 = var12_14 == 1048575 ? 0 : var23_13.getInt(var27_8, var12_14);
                                                                                    var11_17 = var10_18;
                                                                                    var10_18 = var12_14;
                                                                                }
                                                                                block0 : switch (var17_22) lbl-1000:
                                                                                // 2 sources

                                                                                {
                                                                                    default: {
                                                                                        var12_14 = var8_16;
                                                                                        var26_9 /* !! */  = (byte[])var23_13;
                                                                                        var12_14 = var3_3;
                                                                                        break;
                                                                                    }
                                                                                    case 17: {
                                                                                        if (var16_21 != 3) ** GOTO lbl-1000
                                                                                        var24_26 /* !! */  = var28_7.n(var3_3, var27_8);
                                                                                        var9_10 = z5.h((Object)var24_26 /* !! */ , (n7)var28_7.D(var3_3), (byte[])var2_2 /* !! */ , (int)var9_10, (int)var4_4, (int)(var8_16 << 3 | 4), (l5)var6_6 /* !! */ );
                                                                                        var28_7.r(var27_8, var3_3, var24_26 /* !! */ );
                                                                                        var11_17 |= var15_20;
lbl69:
                                                                                        // 2 sources

                                                                                        while (true) {
                                                                                            var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                            var14_19 = var7_11;
                                                                                            var13_15 = var3_3;
                                                                                            var3_3 = var4_4;
                                                                                            var7_11 = var5_5;
                                                                                            var7_11 = var9_10;
                                                                                            var12_14 = var8_16;
                                                                                            var8_16 = var14_19;
                                                                                            continue block48;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    case 16: {
                                                                                        if (var16_21 == 0) {
                                                                                            var9_10 = z5.J((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                            var23_13.putLong(var1_1, var18_23, t4.b((long)var25_12.b));
                                                                                            var11_17 |= var15_20;
                                                                                            var28_7 = this;
lbl85:
                                                                                            // 2 sources

                                                                                            while (true) {
                                                                                                var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                                var14_19 = var7_11;
                                                                                                var13_15 = var3_3;
                                                                                                var3_3 = var5_5;
                                                                                                var3_3 = var4_4;
                                                                                                var7_11 = var9_10;
                                                                                                var12_14 = var8_16;
                                                                                                var8_16 = var14_19;
                                                                                                continue block48;
                                                                                                break;
                                                                                            }
                                                                                        }
lbl95:
                                                                                        // 4 sources

                                                                                        while (true) {
                                                                                            var12_14 = var8_16;
                                                                                            var26_9 /* !! */  = (byte[])var23_13;
                                                                                            var12_14 = var3_3;
                                                                                            break block0;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    case 15: {
                                                                                        if (var16_21 == 0) {
                                                                                            var12_14 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                            var23_13.putInt(var27_8, var18_23, t4.a((int)var25_12.a));
                                                                                            var11_17 |= var15_20;
                                                                                            var9_10 = var4_4;
                                                                                            var9_10 = var8_16;
                                                                                            var9_10 = var7_11;
                                                                                            var24_26 /* !! */  = var23_13;
                                                                                            var7_11 = var12_14;
                                                                                            var13_15 = var3_3;
lbl111:
                                                                                            // 2 sources

                                                                                            while (true) {
                                                                                                var3_3 = var4_4;
                                                                                                var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                                var12_14 = var5_5;
                                                                                                var28_7 = this;
                                                                                                var12_14 = var8_16;
                                                                                                var8_16 = var9_10;
                                                                                                continue block48;
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        var12_14 = var8_16;
                                                                                        var12_14 = var3_3;
                                                                                        var26_9 /* !! */  = (byte[])var23_13;
                                                                                        break;
                                                                                    }
                                                                                    case 12: {
                                                                                        if (var16_21 == 0) {
                                                                                            var9_10 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                            var12_14 = var25_12.a;
                                                                                            var26_9 /* !! */  = (byte[])this;
                                                                                            var28_7 = var26_9 /* !! */ .C(var3_3);
                                                                                            if ((var14_19 & -2147483648) != 0 && var28_7 != null && !var28_7.c(var12_14)) {
                                                                                                var30_28 = (c6)var27_8;
                                                                                                var28_7 = var29_27 = var30_28.zzb;
                                                                                                if (var29_27 == var24_26 /* !! */ ) {
                                                                                                    var28_7 = t7.f();
                                                                                                    var30_28.zzb = var28_7;
                                                                                                }
                                                                                                var28_7.c(var7_11, (Object)((long)var12_14));
lbl136:
                                                                                                // 2 sources

                                                                                                while (true) {
                                                                                                    var24_26 /* !! */  = (t7)var2_2 /* !! */ ;
                                                                                                    var24_26 /* !! */  = var25_12;
                                                                                                    var12_14 = var7_11;
                                                                                                    var12_14 = var8_16;
                                                                                                    var12_14 = var3_3;
                                                                                                    var24_26 /* !! */  = var23_13;
                                                                                                    var28_7 = var26_9 /* !! */ ;
lbl144:
                                                                                                    // 2 sources

                                                                                                    while (true) {
                                                                                                        var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                                        var14_19 = var7_11;
                                                                                                        var13_15 = var3_3;
                                                                                                        var3_3 = var5_5;
                                                                                                        var3_3 = var4_4;
                                                                                                        var7_11 = var9_10;
                                                                                                        var12_14 = var8_16;
                                                                                                        var8_16 = var14_19;
                                                                                                        continue block48;
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                            var23_13.putInt(var27_8, var18_23, var12_14);
                                                                                            var11_17 |= var15_20;
                                                                                            ** continue;
                                                                                        }
                                                                                        var12_14 = var8_16;
                                                                                        var12_14 = var3_3;
                                                                                        var26_9 /* !! */  = (byte[])var23_13;
                                                                                        break;
                                                                                    }
                                                                                    case 10: {
                                                                                        if (var16_21 == 2) {
                                                                                            var12_14 = z5.j((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                            var23_13.putObject(var27_8, var18_23, var25_12.c);
                                                                                            var14_19 = var11_17 | var15_20;
                                                                                            var11_17 = var4_4;
                                                                                            var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                            var13_15 = var3_3;
                                                                                            var9_10 = var7_11;
                                                                                            var3_3 = var5_5;
                                                                                            var7_11 = var12_14;
                                                                                            var3_3 = var11_17;
                                                                                            var12_14 = var8_16;
                                                                                            var8_16 = var9_10;
                                                                                            var11_17 = var14_19;
                                                                                            continue block48;
                                                                                        }
                                                                                        while (true) {
                                                                                            var12_14 = var3_3;
                                                                                            var12_14 = var8_16;
                                                                                            var26_9 /* !! */  = (byte[])var23_13;
                                                                                            break block0;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    case 9: {
                                                                                        if (var16_21 != 2) ** continue;
                                                                                        var26_9 /* !! */  = (byte[])var28_7.n(var3_3, var27_8);
                                                                                        var24_26 /* !! */  = var28_7.D(var3_3);
                                                                                        var12_14 = var4_4;
                                                                                        var14_19 = z5.i((Object)var26_9 /* !! */ , (n7)var24_26 /* !! */ , (byte[])var2_2 /* !! */ , (int)var9_10, (int)var12_14, (l5)var6_6 /* !! */ );
                                                                                        var28_7.r(var27_8, var3_3, var26_9 /* !! */ );
                                                                                        var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                        var13_15 = var3_3;
                                                                                        var3_3 = var5_5;
                                                                                        var9_10 = var7_11;
                                                                                        var7_11 = var14_19;
                                                                                        var11_17 |= var15_20;
                                                                                        var3_3 = var12_14;
                                                                                        var12_14 = var8_16;
                                                                                        var8_16 = var9_10;
                                                                                        continue block48;
                                                                                    }
                                                                                    case 8: {
                                                                                        if (var16_21 != 2) ** GOTO lbl227
                                                                                        if ((var14_19 & 0x20000000) == 0) ** GOTO lbl204
                                                                                        var9_10 = z5.C((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                        ** GOTO lbl212
lbl204:
                                                                                        // 1 sources

                                                                                        var9_10 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                        var12_14 = var25_12.a;
                                                                                        if (var12_14 < 0) ** GOTO lbl226
                                                                                        if (var12_14 == 0) {
                                                                                            var25_12.c = "";
                                                                                        } else {
                                                                                            var25_12.c = new String(var2_2 /* !! */ , var9_10, var12_14, e6.a);
                                                                                            var9_10 += var12_14;
                                                                                        }
lbl212:
                                                                                        // 3 sources

                                                                                        var23_13.putObject(var27_8, var18_23, var25_12.c);
lbl213:
                                                                                        // 3 sources

                                                                                        while (true) {
                                                                                            var14_19 = var11_17 | var15_20;
                                                                                            var12_14 = var4_4;
                                                                                            var11_17 = var5_5;
                                                                                            var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                            var11_17 = var7_11;
                                                                                            var7_11 = var9_10;
                                                                                            var13_15 = var3_3;
                                                                                            var3_3 = var12_14;
                                                                                            var12_14 = var8_16;
                                                                                            var8_16 = var11_17;
                                                                                            var11_17 = var14_19;
                                                                                            continue block48;
                                                                                            break;
                                                                                        }
lbl226:
                                                                                        // 1 sources

                                                                                        throw j6.b();
lbl227:
                                                                                        // 4 sources

                                                                                        while (true) {
                                                                                            var12_14 = var8_16;
                                                                                            var26_9 /* !! */  = (byte[])var23_13;
                                                                                            var12_14 = var3_3;
                                                                                            break block0;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    case 7: {
                                                                                        if (var16_21 != 0) ** GOTO lbl227
                                                                                        var9_10 = z5.J((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                        var22_25 = var25_12.b != 0L;
                                                                                        y7.n((Object)var27_8, (long)var18_23, (boolean)var22_25);
                                                                                        ** GOTO lbl213
                                                                                    }
                                                                                    case 6: 
                                                                                    case 13: {
                                                                                        if (var16_21 != 5) ** GOTO lbl227
                                                                                        var23_13.putInt(var27_8, var18_23, z5.G((int)var9_10, (byte[])var2_2 /* !! */ ));
                                                                                        var9_10 += 4;
                                                                                        ** continue;
                                                                                    }
                                                                                    case 5: 
                                                                                    case 14: {
                                                                                        if (var16_21 == 1) ** break;
                                                                                        ** continue;
                                                                                        var23_13.putLong(var1_1, var18_23, z5.K((int)var9_10, (byte[])var2_2 /* !! */ ));
                                                                                        var14_19 = var11_17 | var15_20;
                                                                                        var12_14 = var4_4;
                                                                                        var11_17 = var5_5;
                                                                                        var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                        var11_17 = var7_11;
                                                                                        var7_11 = var9_10 + 8;
                                                                                        var13_15 = var3_3;
                                                                                        var3_3 = var12_14;
                                                                                        var12_14 = var8_16;
                                                                                        var8_16 = var11_17;
                                                                                        var11_17 = var14_19;
                                                                                        continue block48;
                                                                                    }
                                                                                    case 4: 
                                                                                    case 11: {
                                                                                        if (var16_21 != 0) ** GOTO lbl95
                                                                                        var9_10 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                        var23_13.putInt(var27_8, var18_23, var25_12.a);
                                                                                        var11_17 |= var15_20;
                                                                                        ** continue;
                                                                                    }
                                                                                    case 2: 
                                                                                    case 3: {
                                                                                        if (var16_21 != 0) ** continue;
                                                                                        var9_10 = z5.J((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var25_12);
                                                                                        var23_13.putLong(var1_1, var18_23, var25_12.b);
                                                                                        var11_17 |= var15_20;
                                                                                        ** continue;
                                                                                    }
                                                                                    case 1: {
                                                                                        var12_14 = var8_16;
                                                                                        var26_9 /* !! */  = (byte[])var23_13;
                                                                                        var12_14 = var3_3;
                                                                                        if (var16_21 != 5) break;
                                                                                        y7.f((Object)var27_8, (long)var18_23, (float)z5.A((int)var9_10, (byte[])var2_2 /* !! */ ));
                                                                                        var9_10 += 4;
lbl278:
                                                                                        // 2 sources

                                                                                        while (true) {
                                                                                            var11_17 |= var15_20;
                                                                                            var24_26 /* !! */  = var25_12;
                                                                                            var24_26 /* !! */  = (t7)var2_2 /* !! */ ;
                                                                                            var12_14 = var8_16;
                                                                                            var12_14 = var7_11;
                                                                                            var24_26 /* !! */  = var23_13;
                                                                                            var12_14 = var3_3;
                                                                                            ** continue;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    case 0: {
                                                                                        var12_14 = var8_16;
                                                                                        var26_9 /* !! */  = (byte[])var23_13;
                                                                                        var12_14 = var3_3;
                                                                                        if (var16_21 != 1) break;
                                                                                        y7.e((Object)var27_8, (long)var18_23, (double)z5.b((int)var9_10, (byte[])var2_2 /* !! */ ));
                                                                                        var9_10 += 8;
                                                                                        ** continue;
                                                                                    }
                                                                                }
                                                                                var12_14 = var3_3;
                                                                                var28_7 = var24_26 /* !! */ ;
                                                                                var3_3 = var7_11;
                                                                                var24_26 /* !! */  = var25_12;
                                                                                var13_15 = var11_17;
                                                                                var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                var7_11 = var4_4;
                                                                                var11_17 = var12_14;
                                                                                var12_14 = var13_15;
                                                                                var25_12 = var28_7;
                                                                                break block173;
                                                                            }
                                                                            if (var17_22 != 27) break block175;
                                                                            if (var16_21 == 2) {
                                                                                var25_12 = (k5)((k6)var23_13.getObject(var27_8, var18_23));
                                                                                var24_26 /* !! */  = var25_12;
                                                                                if (!var25_12.d()) {
                                                                                    var12_14 = var25_12.size();
                                                                                    var12_14 = var12_14 == 0 ? 10 : (var12_14 <<= 1);
                                                                                    var24_26 /* !! */  = var25_12.c(var12_14);
                                                                                    var23_13.putObject(var27_8, var18_23, var24_26 /* !! */ );
                                                                                }
                                                                                var12_14 = z5.f((n7)var28_7.D(var3_3), (int)var7_11, (byte[])var2_2 /* !! */ , (int)var9_10, (int)var4_4, (k6)var24_26 /* !! */ , (l5)var6_6 /* !! */ );
                                                                                var13_15 = var3_3;
                                                                                var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                                var9_10 = var7_11;
                                                                                var3_3 = var4_4;
                                                                                var7_11 = var5_5;
                                                                                var25_12 = var6_6 /* !! */ ;
                                                                                var7_11 = var12_14;
                                                                                var12_14 = var8_16;
                                                                                var8_16 = var9_10;
                                                                                continue;
                                                                            }
                                                                            break block176;
                                                                        }
                                                                        var13_15 = var11_17;
                                                                        var29_27 = e7.n;
                                                                        if (var17_22 > 49) break block177;
                                                                        var20_24 = var14_19;
                                                                        var26_9 /* !! */  = (byte[])((k5)((k6)var29_27.getObject(var27_8, var18_23)));
                                                                        var25_12 = var26_9 /* !! */ ;
                                                                        if (!var26_9 /* !! */ .d()) {
                                                                            var11_17 = var26_9 /* !! */ .size();
                                                                            var11_17 = var11_17 == 0 ? 10 : (var11_17 <<= 1);
                                                                            var25_12 = var26_9 /* !! */ .c(var11_17);
                                                                            var29_27.putObject(var27_8, var18_23, var25_12);
                                                                        }
                                                                        block16 : switch (var17_22) lbl-1000:
                                                                        // 2 sources

                                                                        {
                                                                            default: {
                                                                                var25_12 = var24_26 /* !! */ ;
                                                                                var25_12 = var23_13;
                                                                                var11_17 = var8_16;
                                                                                var11_17 = var4_4;
                                                                                var11_17 = var7_11;
                                                                                var11_17 = var3_3;
                                                                                break;
                                                                            }
                                                                            case 49: {
                                                                                if (var16_21 != 3) ** GOTO lbl-1000
                                                                                var26_9 /* !! */  = (byte[])var28_7.D(var3_3);
                                                                                var14_19 = var7_11 & -8 | 4;
                                                                                var11_17 = z5.g((n7)var26_9 /* !! */ , (byte[])var2_2 /* !! */ , (int)var9_10, (int)var4_4, (int)var14_19, (l5)var6_6 /* !! */ );
                                                                                var25_12.add(var6_6 /* !! */ .c);
                                                                                var12_14 = var4_4;
                                                                                while (var11_17 < var12_14) {
                                                                                    var15_20 = z5.H((byte[])var2_2 /* !! */ , (int)var11_17, (l5)var6_6 /* !! */ );
                                                                                    if (var7_11 != var6_6 /* !! */ .a) break;
                                                                                    var11_17 = z5.g((n7)var26_9 /* !! */ , (byte[])var2_2 /* !! */ , (int)var15_20, (int)var4_4, (int)var14_19, (l5)var6_6 /* !! */ );
                                                                                    var25_12.add(var6_6 /* !! */ .c);
                                                                                }
lbl364:
                                                                                // 8 sources

                                                                                while (true) {
                                                                                    var14_19 = var7_11;
                                                                                    var14_19 = var8_16;
lbl367:
                                                                                    // 2 sources

                                                                                    while (true) {
                                                                                        var14_19 = var7_11;
                                                                                        var14_19 = var8_16;
                                                                                        var25_12 = var24_26 /* !! */ ;
                                                                                        var14_19 = var3_3;
                                                                                        var25_12 = var23_13;
                                                                                        break block167;
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                            }
                                                                            case 34: 
                                                                            case 48: {
                                                                                var15_20 = var4_4;
                                                                                if (var16_21 != 2) ** GOTO lbl388
                                                                                var25_12 = (s6)var25_12;
                                                                                var11_17 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                var12_14 = var6_6 /* !! */ .a + var11_17;
                                                                                while (var11_17 < var12_14) {
                                                                                    var11_17 = z5.J((byte[])var2_2 /* !! */ , (int)var11_17, (l5)var6_6 /* !! */ );
                                                                                    var25_12.f(t4.b((long)var6_6 /* !! */ .b));
                                                                                }
                                                                                if (var11_17 != var12_14) ** GOTO lbl387
                                                                                var12_14 = var15_20;
                                                                                ** GOTO lbl364
lbl387:
                                                                                // 1 sources

                                                                                throw j6.d();
lbl388:
                                                                                // 1 sources

                                                                                if (var16_21 != 0) ** GOTO lbl402
                                                                                var25_12 = (s6)var25_12;
                                                                                var14_19 = z5.J((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                while (true) {
                                                                                    var25_12.f(t4.b((long)var6_6 /* !! */ .b));
                                                                                    var11_17 = var14_19;
                                                                                    var12_14 = var15_20;
                                                                                    if (var14_19 >= var15_20) ** GOTO lbl364
                                                                                    var16_21 = z5.H((byte[])var2_2 /* !! */ , (int)var14_19, (l5)var6_6 /* !! */ );
                                                                                    var11_17 = var14_19;
                                                                                    var12_14 = var15_20;
                                                                                    if (var7_11 != var6_6 /* !! */ .a) ** GOTO lbl364
                                                                                    var14_19 = z5.J((byte[])var2_2 /* !! */ , (int)var16_21, (l5)var6_6 /* !! */ );
                                                                                }
lbl402:
                                                                                // 3 sources

                                                                                while (true) {
                                                                                    var11_17 = var4_4;
                                                                                    var11_17 = var7_11;
lbl405:
                                                                                    // 2 sources

                                                                                    while (true) {
                                                                                        var11_17 = var7_11;
                                                                                        var11_17 = var4_4;
                                                                                        var25_12 = var24_26 /* !! */ ;
                                                                                        var11_17 = var8_16;
                                                                                        var11_17 = var3_3;
                                                                                        var25_12 = var23_13;
                                                                                        break block16;
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                            }
                                                                            case 33: 
                                                                            case 47: {
                                                                                var15_20 = var4_4;
                                                                                if (var16_21 != 2) ** GOTO lbl427
                                                                                var25_12 = (d6)var25_12;
                                                                                var11_17 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                var12_14 = var6_6 /* !! */ .a + var11_17;
                                                                                while (var11_17 < var12_14) {
                                                                                    var11_17 = z5.H((byte[])var2_2 /* !! */ , (int)var11_17, (l5)var6_6 /* !! */ );
                                                                                    var25_12.f(t4.a((int)var6_6 /* !! */ .a));
                                                                                }
                                                                                if (var11_17 != var12_14) ** GOTO lbl426
                                                                                var12_14 = var15_20;
                                                                                ** GOTO lbl364
lbl426:
                                                                                // 1 sources

                                                                                throw j6.d();
lbl427:
                                                                                // 1 sources

                                                                                if (var16_21 != 0) ** GOTO lbl402
                                                                                var25_12 = (d6)var25_12;
                                                                                var14_19 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                while (true) {
                                                                                    var25_12.f(t4.a((int)var6_6 /* !! */ .a));
                                                                                    var11_17 = var14_19;
                                                                                    var12_14 = var15_20;
                                                                                    if (var14_19 >= var15_20) ** GOTO lbl364
                                                                                    var16_21 = z5.H((byte[])var2_2 /* !! */ , (int)var14_19, (l5)var6_6 /* !! */ );
                                                                                    var11_17 = var14_19;
                                                                                    var12_14 = var15_20;
                                                                                    if (var7_11 == var6_6 /* !! */ .a) ** break;
                                                                                    ** continue;
                                                                                    var14_19 = z5.H((byte[])var2_2 /* !! */ , (int)var16_21, (l5)var6_6 /* !! */ );
                                                                                }
                                                                            }
                                                                            case 30: 
                                                                            case 44: {
                                                                                if (var16_21 == 2) {
                                                                                    var11_17 = z5.k((byte[])var2_2 /* !! */ , (int)var9_10, (k6)var25_12, (l5)var6_6 /* !! */ );
                                                                                } else {
                                                                                    if (var16_21 != 0) ** continue;
                                                                                    var11_17 = z5.c((int)var7_11, (byte[])var2_2 /* !! */ , (int)var9_10, (int)var4_4, (k6)var25_12, (l5)var6_6 /* !! */ );
                                                                                }
                                                                                p7.i((Object)var27_8, (int)var8_16, (k6)var25_12, (f6)var28_7.C(var3_3), (s7)var28_7.k);
lbl449:
                                                                                // 3 sources

                                                                                while (true) {
                                                                                    var12_14 = var4_4;
                                                                                    var14_19 = var7_11;
                                                                                    var14_19 = var8_16;
                                                                                    ** continue;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            case 28: {
                                                                                if (var16_21 != 2) ** GOTO lbl491
                                                                                var14_19 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                var15_20 = var6_6 /* !! */ .a;
                                                                                if (var15_20 < 0) ** GOTO lbl490
                                                                                if (var15_20 > var2_2 /* !! */ .length - var14_19) ** GOTO lbl489
                                                                                var11_17 = var14_19;
                                                                                var12_14 = var15_20;
                                                                                if (var15_20 != 0) ** GOTO lbl468
                                                                                var12_14 = var14_19;
                                                                                block71: while (true) {
                                                                                    var25_12.add(p5.t);
                                                                                    ** GOTO lbl472
lbl468:
                                                                                    // 1 sources

                                                                                    do {
                                                                                        var25_12.add(p5.h((int)var11_17, (byte[])var2_2 /* !! */ , (int)var12_14));
                                                                                        var12_14 = var11_17 + var12_14;
lbl472:
                                                                                        // 2 sources

                                                                                        var11_17 = var12_14;
                                                                                        if (var12_14 >= var4_4) ** GOTO lbl449
                                                                                        var14_19 = z5.H((byte[])var2_2 /* !! */ , (int)var12_14, (l5)var6_6 /* !! */ );
                                                                                        var11_17 = var12_14;
                                                                                        if (var7_11 == var6_6 /* !! */ .a) ** break;
                                                                                        ** continue;
                                                                                        var14_19 = z5.H((byte[])var2_2 /* !! */ , (int)var14_19, (l5)var6_6 /* !! */ );
                                                                                        var15_20 = var6_6 /* !! */ .a;
                                                                                        if (var15_20 < 0) ** GOTO lbl488
                                                                                        if (var15_20 > var2_2 /* !! */ .length - var14_19) break block71;
                                                                                        var11_17 = var14_19;
                                                                                        var12_14 = var15_20;
                                                                                    } while (var15_20 != 0);
                                                                                    var12_14 = var14_19;
                                                                                }
                                                                                throw j6.d();
lbl488:
                                                                                // 1 sources

                                                                                throw j6.b();
lbl489:
                                                                                // 1 sources

                                                                                throw j6.d();
lbl490:
                                                                                // 1 sources

                                                                                throw j6.b();
lbl491:
                                                                                // 1 sources

                                                                                var11_17 = var4_4;
                                                                                var11_17 = var7_11;
                                                                                ** continue;
                                                                            }
                                                                            case 27: {
                                                                                if (var16_21 == 2) {
                                                                                    var11_17 = z5.f((n7)var28_7.D(var3_3), (int)var7_11, (byte[])var2_2 /* !! */ , (int)var9_10, (int)var4_4, (k6)var25_12, (l5)var6_6 /* !! */ );
                                                                                    var25_12 = var23_13;
                                                                                    var12_14 = var8_16;
                                                                                    var12_14 = var4_4;
lbl500:
                                                                                    // 3 sources

                                                                                    while (true) {
                                                                                        var25_12 = var23_13;
                                                                                        var12_14 = var8_16;
                                                                                        var12_14 = var4_4;
                                                                                        var14_19 = var7_11;
                                                                                        var14_19 = var3_3;
                                                                                        var25_12 = var24_26 /* !! */ ;
                                                                                        break block167;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                var11_17 = var4_4;
                                                                                var11_17 = var3_3;
                                                                                var11_17 = var7_11;
                                                                                var25_12 = var24_26 /* !! */ ;
                                                                                var25_12 = var23_13;
                                                                                var11_17 = var8_16;
                                                                                break;
                                                                            }
                                                                            case 26: {
                                                                                if (var16_21 != 2) ** GOTO lbl582
                                                                                if ((0x20000000L & var20_24) != 0L) ** GOTO lbl549
                                                                                var12_14 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                var11_17 = var6_6 /* !! */ .a;
                                                                                if (var11_17 < 0) ** GOTO lbl548
                                                                                if (var11_17 != 0) ** GOTO lbl526
                                                                                while (true) {
                                                                                    var25_12.add("");
                                                                                    ** GOTO lbl531
                                                                                    break;
                                                                                }
lbl526:
                                                                                // 1 sources

                                                                                var26_9 /* !! */  = (byte[])new String(var2_2 /* !! */ , var12_14, var11_17, e6.a);
                                                                                while (true) {
                                                                                    var25_12.add(var26_9 /* !! */ );
                                                                                    var12_14 += var11_17;
lbl531:
                                                                                    // 2 sources

                                                                                    var11_17 = var12_14;
                                                                                    if (var12_14 >= var4_4) ** GOTO lbl543
                                                                                    var14_19 = z5.H((byte[])var2_2 /* !! */ , (int)var12_14, (l5)var6_6 /* !! */ );
                                                                                    var11_17 = var12_14;
                                                                                    if (var7_11 != var6_6 /* !! */ .a) ** GOTO lbl543
                                                                                    var12_14 = z5.H((byte[])var2_2 /* !! */ , (int)var14_19, (l5)var6_6 /* !! */ );
                                                                                    var11_17 = var6_6 /* !! */ .a;
                                                                                    if (var11_17 < 0) break;
                                                                                    if (var11_17 == 0) ** continue;
                                                                                    var26_9 /* !! */  = (byte[])new String(var2_2 /* !! */ , var12_14, var11_17, e6.a);
                                                                                }
                                                                                throw j6.b();
lbl543:
                                                                                // 4 sources

                                                                                while (true) {
                                                                                    var25_12 = var23_13;
                                                                                    var12_14 = var8_16;
                                                                                    var12_14 = var4_4;
                                                                                    ** GOTO lbl500
                                                                                    break;
                                                                                }
lbl548:
                                                                                // 1 sources

                                                                                throw j6.b();
lbl549:
                                                                                // 1 sources

                                                                                var12_14 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                var14_19 = var6_6 /* !! */ .a;
                                                                                if (var14_19 < 0) ** GOTO lbl581
                                                                                if (var14_19 != 0) ** GOTO lbl557
                                                                                while (true) {
                                                                                    var25_12.add("");
                                                                                    ** GOTO lbl564
                                                                                    break;
                                                                                }
lbl557:
                                                                                // 1 sources

                                                                                var11_17 = var12_14 + var14_19;
                                                                                if (!c8.d((int)var12_14, (byte[])var2_2 /* !! */ , (int)var11_17)) ** GOTO lbl580
                                                                                var26_9 /* !! */  = (byte[])new String(var2_2 /* !! */ , var12_14, var14_19, e6.a);
                                                                                while (true) {
                                                                                    var25_12.add(var26_9 /* !! */ );
                                                                                    var12_14 = var11_17;
lbl564:
                                                                                    // 2 sources

                                                                                    var11_17 = var12_14;
                                                                                    if (var12_14 >= var4_4) ** GOTO lbl543
                                                                                    var14_19 = z5.H((byte[])var2_2 /* !! */ , (int)var12_14, (l5)var6_6 /* !! */ );
                                                                                    var11_17 = var12_14;
                                                                                    if (var7_11 == var6_6 /* !! */ .a) ** break;
                                                                                    ** continue;
                                                                                    var12_14 = z5.H((byte[])var2_2 /* !! */ , (int)var14_19, (l5)var6_6 /* !! */ );
                                                                                    var14_19 = var6_6 /* !! */ .a;
                                                                                    if (var14_19 < 0) ** GOTO lbl579
                                                                                    if (var14_19 == 0) ** continue;
                                                                                    var11_17 = var12_14 + var14_19;
                                                                                    if (!c8.d((int)var12_14, (byte[])var2_2 /* !! */ , (int)var11_17)) break;
                                                                                    var26_9 /* !! */  = (byte[])new String(var2_2 /* !! */ , var12_14, var14_19, e6.a);
                                                                                }
                                                                                throw j6.a();
lbl579:
                                                                                // 1 sources

                                                                                throw j6.b();
lbl580:
                                                                                // 1 sources

                                                                                throw j6.a();
lbl581:
                                                                                // 1 sources

                                                                                throw j6.b();
lbl582:
                                                                                // 5 sources

                                                                                while (true) {
                                                                                    var11_17 = var7_11;
                                                                                    var11_17 = var3_3;
                                                                                    var25_12 = var23_13;
                                                                                    var11_17 = var8_16;
                                                                                    var11_17 = var4_4;
                                                                                    var25_12 = var24_26 /* !! */ ;
                                                                                    break block16;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            case 25: 
                                                                            case 42: {
                                                                                if (var16_21 == 2) {
                                                                                    a2.a.u((k6)var25_12);
                                                                                    var11_17 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                    var12_14 = var6_6 /* !! */ .a + var11_17;
                                                                                    if (var11_17 >= var12_14) {
                                                                                        if (var11_17 == var12_14) lbl-1000:
                                                                                        // 4 sources

                                                                                        {
                                                                                            while (true) {
                                                                                                var25_12 = var23_13;
                                                                                                var12_14 = var8_16;
lbl600:
                                                                                                // 2 sources

                                                                                                while (true) {
                                                                                                    var25_12 = var23_13;
                                                                                                    var12_14 = var8_16;
                                                                                                    var12_14 = var4_4;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        throw j6.d();
                                                                                    }
                                                                                    z5.J((byte[])var2_2 /* !! */ , (int)var11_17, (l5)var6_6 /* !! */ );
                                                                                    throw null;
                                                                                }
                                                                                if (var16_21 != 0) ** GOTO lbl582
                                                                                a2.a.u((k6)var25_12);
                                                                                z5.J((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                throw null;
                                                                            }
                                                                            case 24: 
                                                                            case 31: 
                                                                            case 41: 
                                                                            case 45: {
                                                                                if (var16_21 != 2) ** GOTO lbl623
                                                                                var25_12 = (d6)var25_12;
                                                                                var12_14 = var6_6 /* !! */ .a + var11_17;
                                                                                for (var11_17 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ ); var11_17 < var12_14; var11_17 += 4) {
                                                                                    var25_12.f(z5.G((int)var11_17, (byte[])var2_2 /* !! */ ));
                                                                                }
                                                                                if (var11_17 == var12_14) ** GOTO lbl-1000
                                                                                throw j6.d();
lbl623:
                                                                                // 1 sources

                                                                                if (var16_21 != 5) ** GOTO lbl582
                                                                                var25_12 = (d6)var25_12;
                                                                                var25_12.f(z5.G((int)var9_10, (byte[])var2_2 /* !! */ ));
                                                                                var12_14 = var9_10 + 4;
                                                                                while (true) {
                                                                                    var11_17 = var12_14;
                                                                                    if (var12_14 >= var4_4) break;
                                                                                    var14_19 = z5.H((byte[])var2_2 /* !! */ , (int)var12_14, (l5)var6_6 /* !! */ );
                                                                                    var11_17 = var12_14;
                                                                                    if (var7_11 != var6_6 /* !! */ .a) break;
                                                                                    var25_12.f(z5.G((int)var14_19, (byte[])var2_2 /* !! */ ));
                                                                                    var12_14 = var14_19 + 4;
                                                                                }
lbl636:
                                                                                // 4 sources

                                                                                while (true) {
                                                                                    var25_12 = var23_13;
                                                                                    var12_14 = var8_16;
                                                                                    ** continue;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            case 23: 
                                                                            case 32: 
                                                                            case 40: 
                                                                            case 46: {
                                                                                if (var16_21 != 2) ** GOTO lbl649
                                                                                var25_12 = (s6)var25_12;
                                                                                var12_14 = var6_6 /* !! */ .a + var11_17;
                                                                                for (var11_17 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ ); var11_17 < var12_14; var11_17 += 8) {
                                                                                    var25_12.f(z5.K((int)var11_17, (byte[])var2_2 /* !! */ ));
                                                                                }
                                                                                if (var11_17 == var12_14) ** GOTO lbl-1000
                                                                                throw j6.d();
lbl649:
                                                                                // 1 sources

                                                                                if (var16_21 != 1) ** GOTO lbl582
                                                                                var25_12 = (s6)var25_12;
                                                                                var25_12.f(z5.K((int)var9_10, (byte[])var2_2 /* !! */ ));
                                                                                var12_14 = var9_10 + 8;
                                                                                while (true) {
                                                                                    var11_17 = var12_14;
                                                                                    if (var12_14 >= var4_4) ** GOTO lbl636
                                                                                    var14_19 = z5.H((byte[])var2_2 /* !! */ , (int)var12_14, (l5)var6_6 /* !! */ );
                                                                                    var11_17 = var12_14;
                                                                                    if (var7_11 == var6_6 /* !! */ .a) ** break;
                                                                                    ** continue;
                                                                                    var25_12.f(z5.K((int)var14_19, (byte[])var2_2 /* !! */ ));
                                                                                    var12_14 = var14_19 + 8;
                                                                                }
                                                                            }
                                                                            case 22: 
                                                                            case 29: 
                                                                            case 39: 
                                                                            case 43: {
                                                                                if (var16_21 == 2) {
                                                                                    var11_17 = z5.k((byte[])var2_2 /* !! */ , (int)var9_10, (k6)var25_12, (l5)var6_6 /* !! */ );
                                                                                    ** continue;
                                                                                }
                                                                                if (var16_21 == 0) ** break;
                                                                                ** continue;
                                                                                var11_17 = z5.c((int)var7_11, (byte[])var2_2 /* !! */ , (int)var9_10, (int)var4_4, (k6)var25_12, (l5)var6_6 /* !! */ );
lbl670:
                                                                                // 3 sources

                                                                                while (true) {
                                                                                    var25_12 = var24_26 /* !! */ ;
                                                                                    var12_14 = var7_11;
                                                                                    var12_14 = var3_3;
                                                                                    var25_12 = var23_13;
                                                                                    var12_14 = var8_16;
                                                                                    var12_14 = var4_4;
                                                                                    break block167;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            case 20: 
                                                                            case 21: 
                                                                            case 37: 
                                                                            case 38: {
                                                                                var26_9 /* !! */  = (byte[])var24_26 /* !! */ ;
                                                                                var26_9 /* !! */  = (byte[])var23_13;
                                                                                var11_17 = var8_16;
                                                                                var15_20 = var7_11;
                                                                                var14_19 = var4_4;
                                                                                var11_17 = var3_3;
                                                                                if (var16_21 == 2) {
                                                                                    var25_12 = (s6)var25_12;
                                                                                    var11_17 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                    var12_14 = var6_6 /* !! */ .a + var11_17;
                                                                                    while (var11_17 < var12_14) {
                                                                                        var11_17 = z5.J((byte[])var2_2 /* !! */ , (int)var11_17, (l5)var6_6 /* !! */ );
                                                                                        var25_12.f(var6_6 /* !! */ .b);
                                                                                    }
                                                                                    if (var11_17 == var12_14) lbl-1000:
                                                                                    // 3 sources

                                                                                    {
                                                                                        while (true) {
                                                                                            var12_14 = var14_19;
                                                                                            break block167;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    throw j6.d();
                                                                                }
                                                                                if (var16_21 != 0) break;
                                                                                var25_12 = (s6)var25_12;
                                                                                var12_14 = z5.J((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                while (true) {
                                                                                    var25_12.f(var6_6 /* !! */ .b);
                                                                                    var11_17 = var12_14;
                                                                                    if (var12_14 >= var14_19) ** GOTO lbl-1000
                                                                                    var16_21 = z5.H((byte[])var2_2 /* !! */ , (int)var12_14, (l5)var6_6 /* !! */ );
                                                                                    var11_17 = var12_14;
                                                                                    if (var15_20 == var6_6 /* !! */ .a) ** break;
                                                                                    ** continue;
                                                                                    var12_14 = z5.J((byte[])var2_2 /* !! */ , (int)var16_21, (l5)var6_6 /* !! */ );
                                                                                }
                                                                            }
                                                                            case 19: 
                                                                            case 36: {
                                                                                var26_9 /* !! */  = (byte[])var24_26 /* !! */ ;
                                                                                var26_9 /* !! */  = (byte[])var23_13;
                                                                                var11_17 = var8_16;
                                                                                var11_17 = var7_11;
                                                                                var11_17 = var4_4;
                                                                                var11_17 = var3_3;
                                                                                if (var16_21 != 2) ** GOTO lbl728
                                                                                a2.a.u((k6)var25_12);
                                                                                var11_17 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                var12_14 = var6_6 /* !! */ .a + var11_17;
                                                                                if (var11_17 < var12_14) ** GOTO lbl725
                                                                                if (var11_17 == var12_14) ** GOTO lbl670
                                                                                throw j6.d();
lbl725:
                                                                                // 1 sources

                                                                                z5.A((int)var11_17, (byte[])var2_2 /* !! */ );
                                                                                throw null;
lbl728:
                                                                                // 1 sources

                                                                                if (var16_21 != 5) break;
                                                                                a2.a.u((k6)var25_12);
                                                                                z5.A((int)var9_10, (byte[])var2_2 /* !! */ );
                                                                                throw null;
                                                                            }
                                                                            case 18: 
                                                                            case 35: {
                                                                                var26_9 /* !! */  = (byte[])var24_26 /* !! */ ;
                                                                                var26_9 /* !! */  = (byte[])var23_13;
                                                                                var11_17 = var8_16;
                                                                                var11_17 = var7_11;
                                                                                var11_17 = var4_4;
                                                                                var11_17 = var3_3;
                                                                                if (var16_21 == 2) {
                                                                                    a2.a.u((k6)var25_12);
                                                                                    var11_17 = z5.H((byte[])var2_2 /* !! */ , (int)var9_10, (l5)var6_6 /* !! */ );
                                                                                    var12_14 = var6_6 /* !! */ .a + var11_17;
                                                                                    if (var11_17 >= var12_14) {
                                                                                        if (var11_17 == var12_14) ** continue;
                                                                                        throw j6.d();
                                                                                    }
                                                                                    z5.b((int)var11_17, (byte[])var2_2 /* !! */ );
                                                                                    throw null;
                                                                                }
                                                                                if (var16_21 == 1) break block178;
                                                                            }
                                                                        }
                                                                        var25_12 = var24_26 /* !! */ ;
                                                                        var11_17 = var7_11;
                                                                        var11_17 = var3_3;
                                                                        var25_12 = var23_13;
                                                                        var11_17 = var8_16;
                                                                        var12_14 = var4_4;
                                                                        var11_17 = var9_10;
                                                                    }
                                                                    var14_19 = var3_3;
                                                                    if (var11_17 != var9_10) break block179;
                                                                    var9_10 = var11_17;
                                                                    var3_3 = var7_11;
                                                                    var25_12 = var24_26 /* !! */ ;
                                                                    var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                    var24_26 /* !! */  = var6_6 /* !! */ ;
                                                                    var7_11 = var12_14;
                                                                    var27_8 = var1_1;
                                                                    var11_17 = var14_19;
                                                                    var12_14 = var13_15;
                                                                    break block173;
                                                                }
                                                                var3_3 = var5_5;
                                                                var26_9 /* !! */  = var2_2 /* !! */ ;
                                                                var25_12 = var6_6 /* !! */ ;
                                                                var3_3 = var12_14;
                                                                var12_14 = var8_16;
                                                                var8_16 = var7_11;
                                                                var9_10 = var13_15;
                                                                var28_7 = this;
                                                                var27_8 = var1_1;
                                                                var7_11 = var11_17;
                                                                var13_15 = var14_19;
                                                                var11_17 = var9_10;
                                                                continue;
                                                            }
                                                            a2.a.u((k6)var25_12);
                                                            z5.b((int)var9_10, (byte[])var2_2 /* !! */ );
                                                            throw null;
                                                        }
                                                        if (var17_22 != 50) break block180;
                                                        if (var16_21 == 2) {
                                                            var6_6 /* !! */  = this.E(var3_3);
                                                            var2_2 /* !! */  = (byte[])var29_27.getObject(var1_1, var18_23);
                                                            var30_28.getClass();
                                                            if (z6.g((Object)var2_2 /* !! */ )) {
                                                                var23_13 = z6.d();
                                                                z6.a((Object)var23_13, (Object)var2_2 /* !! */ );
                                                                var29_27.putObject(var1_1, var18_23, var23_13);
                                                            }
                                                            z6.b((Object)var6_6 /* !! */ );
                                                            throw null;
                                                        }
                                                        var27_8 = var1_1;
                                                    }
                                                    var12_14 = var11_17;
                                                    var11_17 = var3_3;
                                                    var26_9 /* !! */  = var2_2 /* !! */ ;
                                                    var25_12 = var24_26 /* !! */ ;
                                                    var3_3 = var7_11;
                                                    var24_26 /* !! */  = var6_6 /* !! */ ;
                                                    var7_11 = var4_4;
                                                    break block173;
                                                }
                                                var27_8 = var1_1;
                                                var28_7 = var2_2 /* !! */ ;
                                                var11_17 = var31_29[var3_3 + 2];
                                                var25_12 = var24_26 /* !! */ ;
                                                var20_24 = var11_17 & 1048575;
                                                switch (var17_22) lbl-1000:
                                                // 2 sources

                                                {
                                                    default: {
                                                        var11_17 = var9_10;
                                                        var11_17 = var7_11;
                                                        var11_17 = var3_3;
                                                        break block169;
                                                    }
                                                    case 68: {
                                                        if (var16_21 != 3) ** GOTO lbl-1000
                                                        var26_9 /* !! */  = (byte[])this.m(var8_16, var3_3, var27_8);
                                                        var11_17 = z5.h((Object)var26_9 /* !! */ , (n7)this.D(var3_3), (byte[])var2_2 /* !! */ , (int)var9_10, (int)var4_4, (int)(var7_11 & -8 | 4), (l5)var6_6 /* !! */ );
                                                        this.p(var8_16, var3_3, var27_8, var26_9 /* !! */ );
                                                        var12_14 = var3_3;
                                                        var12_14 = var7_11;
                                                        var12_14 = var9_10;
                                                        break block168;
                                                    }
                                                    case 67: {
                                                        if (var16_21 == 0) {
                                                            var11_17 = z5.J((byte[])var28_7, (int)var9_10, (l5)var6_6 /* !! */ );
                                                            var29_27.putObject(var27_8, var18_23, t4.b((long)var6_6 /* !! */ .b));
                                                            var29_27.putInt(var27_8, var20_24, var8_16);
lbl840:
                                                            // 2 sources

                                                            while (true) {
                                                                var12_14 = var9_10;
                                                                var12_14 = var3_3;
lbl843:
                                                                // 2 sources

                                                                while (true) {
                                                                    var12_14 = var3_3;
                                                                    var12_14 = var9_10;
                                                                    var25_12 = var24_26 /* !! */ ;
                                                                    var12_14 = var7_11;
                                                                    break block168;
                                                                    break;
                                                                }
                                                                break;
                                                            }
                                                        }
                                                        var11_17 = var3_3;
                                                        var11_17 = var7_11;
                                                        var11_17 = var9_10;
                                                        break block169;
                                                    }
                                                    case 66: {
                                                        if (var16_21 == 0) {
                                                            var11_17 = z5.H((byte[])var28_7, (int)var9_10, (l5)var6_6 /* !! */ );
                                                            var29_27.putObject(var27_8, var18_23, t4.a((int)var6_6 /* !! */ .a));
                                                            var29_27.putInt(var27_8, var20_24, var8_16);
                                                            ** continue;
                                                        }
                                                        while (true) {
                                                            var11_17 = var9_10;
                                                            var11_17 = var3_3;
                                                            var11_17 = var7_11;
                                                            break block169;
                                                            break;
                                                        }
                                                    }
                                                    case 63: {
                                                        if (var16_21 != 0) ** continue;
                                                        var11_17 = z5.H((byte[])var28_7, (int)var9_10, (l5)var6_6 /* !! */ );
                                                        var12_14 = var6_6 /* !! */ .a;
                                                        var26_9 /* !! */  = (byte[])this.C(var3_3);
                                                        if (var26_9 /* !! */  != null && !var26_9 /* !! */ .c(var12_14)) ** GOTO lbl872
                                                        var25_12 = var12_14;
                                                        ** GOTO lbl889
lbl872:
                                                        // 1 sources

                                                        var32_30 = (c6)var27_8;
                                                        var29_27 = var32_30.zzb;
                                                        var26_9 /* !! */  = (byte[])var29_27;
                                                        if (var29_27 == var25_12) {
                                                            var26_9 /* !! */  = (byte[])t7.f();
                                                            var32_30.zzb = (t7)var26_9 /* !! */ ;
                                                        }
                                                        var26_9 /* !! */ .c(var7_11, (Object)((long)var12_14));
lbl879:
                                                        // 2 sources

                                                        while (true) {
                                                            var12_14 = var9_10;
                                                            var25_12 = var24_26 /* !! */ ;
                                                            var12_14 = var3_3;
                                                            var12_14 = var7_11;
                                                            break block168;
                                                            break;
                                                        }
                                                    }
                                                    case 61: {
                                                        if (var16_21 != 2) ** GOTO lbl892
                                                        var11_17 = z5.j((byte[])var28_7, (int)var9_10, (l5)var6_6 /* !! */ );
                                                        var25_12 = var6_6 /* !! */ .c;
lbl889:
                                                        // 2 sources

                                                        var29_27.putObject(var27_8, var18_23, var25_12);
                                                        var29_27.putInt(var27_8, var20_24, var8_16);
                                                        ** continue;
lbl892:
                                                        // 2 sources

                                                        while (true) {
                                                            var11_17 = var3_3;
                                                            var11_17 = var9_10;
                                                            var11_17 = var7_11;
                                                            break block169;
                                                            break;
                                                        }
                                                    }
                                                    case 60: {
                                                        if (var16_21 != 2) ** continue;
                                                        var25_12 = this.m(var8_16, var3_3, var27_8);
                                                        var26_9 /* !! */  = (byte[])this.D(var3_3);
                                                        var11_17 = var3_3;
                                                        var12_14 = z5.i((Object)var25_12, (n7)var26_9 /* !! */ , (byte[])var2_2 /* !! */ , (int)var9_10, (int)var4_4, (l5)var6_6 /* !! */ );
                                                        this.p(var8_16, var11_17, var27_8, var25_12);
                                                        var11_17 = var12_14;
                                                        var12_14 = var9_10;
                                                        ** continue;
                                                    }
                                                    case 59: {
                                                        var11_17 = var7_11;
                                                        var11_17 = var3_3;
                                                        var11_17 = var9_10;
                                                        if (var16_21 != 2) break block169;
                                                        var11_17 = z5.H((byte[])var28_7, (int)var11_17, (l5)var6_6 /* !! */ );
                                                        var12_14 = var6_6 /* !! */ .a;
                                                        if (var12_14 == 0) {
                                                            var29_27.putObject(var27_8, var18_23, "");
                                                        } else {
                                                            if ((var14_19 & 0x20000000) != 0 && !c8.d((int)var11_17, (byte[])var28_7, (int)(var11_17 + var12_14))) {
                                                                throw j6.a();
                                                            }
                                                            var29_27.putObject(var27_8, var18_23, new String((byte[])var28_7, var11_17, var12_14, e6.a));
                                                            var11_17 += var12_14;
                                                        }
                                                        var29_27.putInt(var27_8, var20_24, var8_16);
                                                        break block168;
                                                    }
                                                    case 58: {
                                                        var11_17 = var3_3;
                                                        var12_14 = var9_10;
                                                        var11_17 = var7_11;
                                                        if (var16_21 == 0) {
                                                            var11_17 = z5.J((byte[])var28_7, (int)var12_14, (l5)var6_6 /* !! */ );
                                                            var22_25 = var6_6 /* !! */ .b != 0L;
                                                            var25_12 = var22_25;
lbl931:
                                                            // 2 sources

                                                            while (true) {
                                                                var12_14 = var3_3;
                                                                var12_14 = var7_11;
                                                                var12_14 = var9_10;
                                                                var29_27.putObject(var27_8, var18_23, var25_12);
                                                                var29_27.putInt(var27_8, var20_24, var8_16);
                                                                break block168;
                                                                break;
                                                            }
                                                        }
                                                        break block169;
                                                    }
                                                    case 57: 
                                                    case 64: {
                                                        var11_17 = var3_3;
                                                        var12_14 = var9_10;
                                                        var11_17 = var7_11;
                                                        if (var16_21 == 5) {
                                                            var25_12 = z5.G((int)var12_14, (byte[])var28_7);
lbl945:
                                                            // 2 sources

                                                            while (true) {
                                                                var29_27.putObject(var27_8, var18_23, var25_12);
                                                                var11_17 = var9_10 + 4;
lbl948:
                                                                // 3 sources

                                                                while (true) {
                                                                    var12_14 = var3_3;
                                                                    var12_14 = var7_11;
                                                                    var12_14 = var9_10;
                                                                    var29_27.putInt(var27_8, var20_24, var8_16);
                                                                    break block168;
                                                                    break;
                                                                }
                                                                break;
                                                            }
                                                        }
                                                        break block169;
                                                    }
                                                    case 56: 
                                                    case 65: {
                                                        var11_17 = var3_3;
                                                        var12_14 = var9_10;
                                                        var11_17 = var7_11;
                                                        if (var16_21 != 1) break block169;
                                                        var25_12 = z5.K((int)var12_14, (byte[])var28_7);
lbl961:
                                                        // 2 sources

                                                        while (true) {
                                                            var29_27.putObject(var27_8, var18_23, var25_12);
                                                            var11_17 = var9_10 + 8;
                                                            ** GOTO lbl948
                                                            break;
                                                        }
                                                    }
                                                    case 55: 
                                                    case 62: {
                                                        var11_17 = var3_3;
                                                        var11_17 = var9_10;
                                                        var12_14 = var7_11;
                                                        if (var16_21 == 0) {
                                                            var11_17 = z5.H((byte[])var28_7, (int)var11_17, (l5)var6_6 /* !! */ );
                                                            var29_27.putObject(var27_8, var18_23, var6_6 /* !! */ .a);
                                                            ** continue;
                                                        }
                                                        break block169;
                                                    }
                                                    case 53: 
                                                    case 54: {
                                                        var11_17 = var3_3;
                                                        var12_14 = var9_10;
                                                        var11_17 = var7_11;
                                                        if (var16_21 == 0) {
                                                            var11_17 = z5.J((byte[])var28_7, (int)var12_14, (l5)var6_6 /* !! */ );
                                                            var25_12 = var6_6 /* !! */ .b;
                                                            ** continue;
                                                        }
                                                        break block169;
                                                    }
                                                    case 52: {
                                                        var11_17 = var3_3;
                                                        var12_14 = var9_10;
                                                        var11_17 = var7_11;
                                                        if (var16_21 == 5) {
                                                            var25_12 = Float.valueOf(z5.A((int)var12_14, (byte[])var28_7));
                                                            ** continue;
                                                        }
                                                        break block169;
                                                    }
                                                    case 51: 
                                                }
                                                var11_17 = var3_3;
                                                var11_17 = var9_10;
                                                var12_14 = var7_11;
                                                if (var16_21 == 1) {
                                                    var25_12 = z5.b((int)var11_17, (byte[])var28_7);
                                                    ** continue;
                                                }
                                            }
                                            var11_17 = var3_3;
                                            var11_17 = var7_11;
                                            var11_17 = var9_10;
                                            var25_12 = var24_26 /* !! */ ;
                                        }
                                        var25_12 = var24_26 /* !! */ ;
                                        var12_14 = var3_3;
                                        var3_3 = var7_11;
                                        var14_19 = var9_10;
                                        var26_9 /* !! */  = (byte[])var23_13;
                                        var7_11 = var4_4;
                                        var24_26 /* !! */  = var6_6 /* !! */ ;
                                        var9_10 = var8_16;
                                        if (var11_17 != var14_19) break;
                                        var14_19 = var11_17;
                                        var11_17 = var12_14;
                                        var23_13 = var26_9 /* !! */ ;
                                        var12_14 = var13_15;
                                        var26_9 /* !! */  = (byte[])var28_7;
                                        var8_16 = var9_10;
                                        var9_10 = var14_19;
                                    }
                                    var13_15 = var5_5;
                                    if (var3_3 == var13_15 && var13_15 != 0) {
                                        var8_16 = var3_3;
                                        var3_3 = var7_11;
                                        var7_11 = var9_10;
                                        var11_17 = var12_14;
                                        break block170;
                                    }
                                    var30_28 = (c6)var27_8;
                                    var28_7 = var29_27 = var30_28.zzb;
                                    if (var29_27 == var25_12) {
                                        var28_7 = t7.f();
                                        var30_28.zzb = var28_7;
                                    }
                                    var14_19 = z5.d((int)var3_3, (byte[])var2_2 /* !! */ , (int)var9_10, (int)var4_4, (t7)var28_7, (l5)var6_6 /* !! */ );
                                    var28_7 = this;
                                    var13_15 = var11_17;
                                    var9_10 = var3_3;
                                    var11_17 = var12_14;
                                    var12_14 = var14_19;
                                    var25_12 = var24_26 /* !! */ ;
                                    var3_3 = var7_11;
                                    var7_11 = var12_14;
                                    var12_14 = var8_16;
                                    var8_16 = var9_10;
                                }
                                var14_19 = var13_15;
                                var7_11 = var11_17;
                                var25_12 = var24_26 /* !! */ ;
                                var13_15 = var12_14;
                                var9_10 = var3_3;
                                var11_17 = var14_19;
                                ** while (true)
                            }
                            var13_15 = var9_10;
                        }
                        if (var10_18 != 1048575) {
                            var23_13.putInt(var27_8, var10_18, var11_17);
                        }
                        for (var4_4 = this.g; var4_4 < this.h; ++var4_4) {
                            var9_10 = this.f[var4_4];
                            var5_5 = var31_29[var9_10];
                            var1_1 = y7.r((long)(this.w(var9_10) & 1048575), (Object)var27_8);
                            if (var1_1 == null || this.C(var9_10) == null) {
                                continue;
                            }
                            var30_28.getClass();
                            var1_1 = (x6)var1_1;
                            z6.b((Object)this.E(var9_10));
                            throw null;
                        }
                        if (var13_15 != 0) break block181;
                        if (var7_11 != var3_3) {
                            throw j6.c();
                        }
                        break block182;
                    }
                    if (var7_11 > var3_3 || var8_16 != var13_15) break block183;
                }
                return var7_11;
            }
            throw j6.c();
        }
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(var1_1)));
    }

    public final Object m(int n, int n2, Object object) {
        n7 n72 = this.D(n2);
        if (!this.y(n, n2, object)) {
            return n72.b();
        }
        long l = this.w(n2) & 0xFFFFF;
        if (e7.F(object = e7.n.getObject(object, l))) {
            return object;
        }
        c6 c62 = n72.b();
        if (object != null) {
            n72.c((Object)c62, object);
        }
        return c62;
    }

    public final Object n(int n, Object object) {
        n7 n72 = this.D(n);
        long l = this.w(n) & 0xFFFFF;
        if (!this.z(n, object)) {
            return n72.b();
        }
        if (e7.F(object = e7.n.getObject(object, l))) {
            return object;
        }
        c6 c62 = n72.b();
        if (object != null) {
            n72.c((Object)c62, object);
        }
        return c62;
    }

    public final void p(int n, int n2, Object object, Object object2) {
        long l = this.w(n2) & 0xFFFFF;
        e7.n.putObject(object, l, object2);
        y7.c((int)n, (long)(this.a[n2 + 2] & 0xFFFFF), (Object)object);
    }

    public final void r(Object object, int n, Object object2) {
        long l = this.w(n) & 0xFFFFF;
        e7.n.putObject(object, l, object2);
        this.u(n, object);
    }

    public final void s(Object object, Object object2, int n) {
        if (!this.z(n, object2)) {
            return;
        }
        Unsafe unsafe = e7.n;
        long l = this.w(n) & 0xFFFFF;
        Object object3 = unsafe.getObject(object2, l);
        if (object3 != null) {
            Object object4;
            n7 n72 = this.D(n);
            if (!this.z(n, object)) {
                if (!e7.F(object3)) {
                    unsafe.putObject(object, l, object3);
                } else {
                    object2 = n72.b();
                    n72.c(object2, object3);
                    unsafe.putObject(object, l, object2);
                }
                this.u(n, object);
                return;
            }
            object2 = object4 = unsafe.getObject(object, l);
            if (!e7.F(object4)) {
                object2 = n72.b();
                n72.c(object2, object4);
                unsafe.putObject(object, l, object2);
            }
            n72.c(object2, object3);
            return;
        }
        n = this.a[n];
        object2 = String.valueOf(object2);
        object = new StringBuilder("Source subfield ");
        ((StringBuilder)object).append(n);
        ((StringBuilder)object).append(" is present but null: ");
        ((StringBuilder)object).append((String)object2);
        throw new IllegalStateException(((StringBuilder)object).toString());
    }

    public final boolean t(int n, int n2, int n3, int n4, Object object) {
        if (n2 == 1048575) {
            return this.z(n, object);
        }
        return (n3 & n4) != 0;
    }

    public final void u(int n, Object object) {
        long l = 0xFFFFF & (n = this.a[n + 2]);
        if (l == 1048575L) {
            return;
        }
        y7.c((int)(1 << (n >>> 20) | y7.c.e(l, object)), (long)l, (Object)object);
    }

    public final void v(Object object, int n, Object object2) {
        Object object3 = this.a;
        int n2 = object3[n];
        if (!this.y(n2, n, object2)) {
            return;
        }
        Unsafe unsafe = e7.n;
        long l = this.w(n) & 0xFFFFF;
        Object object4 = unsafe.getObject(object2, l);
        if (object4 != null) {
            n7 n72 = this.D(n);
            if (!this.y(n2, n, object)) {
                if (!e7.F(object4)) {
                    unsafe.putObject(object, l, object4);
                } else {
                    object2 = n72.b();
                    n72.c(object2, object4);
                    unsafe.putObject(object, l, object2);
                }
                y7.c((int)n2, (long)(object3[n + 2] & 0xFFFFF), (Object)object);
                return;
            }
            object3 = unsafe.getObject(object, l);
            object2 = object3;
            if (!e7.F(object3)) {
                object2 = n72.b();
                n72.c(object2, object3);
                unsafe.putObject(object, l, object2);
            }
            n72.c(object2, object4);
            return;
        }
        n = object3[n];
        object2 = String.valueOf(object2);
        object = new StringBuilder("Source subfield ");
        ((StringBuilder)object).append(n);
        ((StringBuilder)object).append(" is present but null: ");
        ((StringBuilder)object).append((String)object2);
        throw new IllegalStateException(((StringBuilder)object).toString());
    }

    public final int w(int n) {
        return this.a[n + 1];
    }

    public final boolean y(int n, int n2, Object object) {
        long l = this.a[n2 + 2] & 0xFFFFF;
        return y7.c.e(l, object) == n;
    }

    public final boolean z(int n, Object object) {
        int n2 = this.a[n + 2];
        long l = n2 & 0xFFFFF;
        if (l == 1048575L) {
            n = this.w(n);
            l = n & 0xFFFFF;
            switch ((n & 0xFF00000) >>> 20) {
                default: {
                    throw new IllegalArgumentException();
                }
                case 17: {
                    return y7.r((long)l, (Object)object) != null;
                }
                case 16: {
                    return y7.c.f(l, object) != 0L;
                }
                case 15: {
                    return y7.c.e(l, object) != 0;
                }
                case 14: {
                    return y7.c.f(l, object) != 0L;
                }
                case 13: {
                    return y7.c.e(l, object) != 0;
                }
                case 12: {
                    return y7.c.e(l, object) != 0;
                }
                case 11: {
                    return y7.c.e(l, object) != 0;
                }
                case 10: {
                    return !p5.t.equals(y7.r((long)l, (Object)object));
                }
                case 9: {
                    return y7.r((long)l, (Object)object) != null;
                }
                case 8: {
                    object = y7.r((long)l, (Object)object);
                    if (object instanceof String) {
                        return !((String)object).isEmpty();
                    }
                    if (object instanceof p5) {
                        return !p5.t.equals(object);
                    }
                    throw new IllegalArgumentException();
                }
                case 7: {
                    return y7.s((long)l, (Object)object);
                }
                case 6: {
                    return y7.c.e(l, object) != 0;
                }
                case 5: {
                    return y7.c.f(l, object) != 0L;
                }
                case 4: {
                    return y7.c.e(l, object) != 0;
                }
                case 3: {
                    return y7.c.f(l, object) != 0L;
                }
                case 2: {
                    return y7.c.f(l, object) != 0L;
                }
                case 1: {
                    return Float.floatToRawIntBits(y7.h((long)l, (Object)object)) != 0;
                }
                case 0: 
            }
            return Double.doubleToRawLongBits(y7.a((long)l, (Object)object)) != 0L;
        }
        return (1 << (n2 >>> 20) & y7.c.e(l, object)) != 0;
    }
}
