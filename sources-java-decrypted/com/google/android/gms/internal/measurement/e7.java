package com.google.android.gms.internal.measurement;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class e7 implements n7 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f2813m = new int[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Unsafe f2814n = y7.j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f2815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f2816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c7 f2819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f2820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g7 f2823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o6 f2824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s7 f2825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z6 f2826l;

    public e7(int[] iArr, Object[] objArr, int i9, int i10, c7 c7Var, int[] iArr2, int i11, int i12, g7 g7Var, o6 o6Var, s7 s7Var, u5 u5Var, z6 z6Var) {
        this.f2815a = iArr;
        this.f2816b = objArr;
        this.f2817c = i9;
        this.f2818d = i10;
        boolean z = c7Var instanceof c6;
        this.f2820f = iArr2;
        this.f2821g = i11;
        this.f2822h = i12;
        this.f2823i = g7Var;
        this.f2824j = o6Var;
        this.f2825k = s7Var;
        this.f2819e = c7Var;
        this.f2826l = z6Var;
    }

    public static long B(long j5, Object obj) {
        return ((Long) y7.r(j5, obj)).longValue();
    }

    public static boolean F(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof c6) {
            return ((c6) obj).q();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0271  */
    /* JADX WARN: Code duplicated, block: B:130:0x0287  */
    /* JADX WARN: Code duplicated, block: B:131:0x028a  */
    public static e7 l(b7 b7Var, g7 g7Var, o6 o6Var, s7 s7Var, u5 u5Var, z6 z6Var) {
        int i9;
        int iCharAt;
        int iCharAt2;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        char cCharAt;
        int i16;
        char cCharAt2;
        int i17;
        char cCharAt3;
        int i18;
        char cCharAt4;
        int i19;
        char cCharAt5;
        int i20;
        char cCharAt6;
        int i21;
        char cCharAt7;
        int i22;
        char cCharAt8;
        int i23;
        int i24;
        int i25;
        int i26;
        int[] iArr2;
        m7 m7Var;
        int iObjectFieldOffset;
        int i27;
        int i28;
        int i29;
        int iObjectFieldOffset2;
        Field fieldO;
        char cCharAt9;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldO2;
        int i35;
        Object obj2;
        Field fieldO3;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        if (!(b7Var instanceof m7)) {
            a2.a.v(b7Var);
            throw new NoSuchMethodError();
        }
        m7 m7Var2 = (m7) b7Var;
        String strC = m7Var2.c();
        int length = strC.length();
        char c9 = 55296;
        if (strC.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i9 = i40 + 1;
                if (strC.charAt(i40) < 55296) {
                    break;
                }
                i40 = i9;
            }
        } else {
            i9 = 1;
        }
        int i41 = i9 + 1;
        int iCharAt3 = strC.charAt(i9);
        if (iCharAt3 >= 55296) {
            int i42 = iCharAt3 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strC.charAt(i41);
                if (cCharAt13 < 55296) {
                    break;
                }
                i42 |= (cCharAt13 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            iCharAt3 = i42 | (cCharAt13 << i43);
            i41 = i39;
        }
        if (iCharAt3 == 0) {
            iArr = f2813m;
            i10 = 0;
            i12 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i11 = 0;
            i14 = 0;
            i13 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt4 = strC.charAt(i41);
            if (iCharAt4 >= 55296) {
                int i45 = iCharAt4 & 8191;
                int i46 = 13;
                while (true) {
                    i22 = i44 + 1;
                    cCharAt8 = strC.charAt(i44);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i22;
                }
                iCharAt4 = i45 | (cCharAt8 << i46);
                i44 = i22;
            }
            int i47 = i44 + 1;
            int iCharAt5 = strC.charAt(i44);
            if (iCharAt5 >= 55296) {
                int i48 = iCharAt5 & 8191;
                int i49 = 13;
                while (true) {
                    i21 = i47 + 1;
                    cCharAt7 = strC.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i21;
                }
                iCharAt5 = i48 | (cCharAt7 << i49);
                i47 = i21;
            }
            int i50 = i47 + 1;
            int iCharAt6 = strC.charAt(i47);
            if (iCharAt6 >= 55296) {
                int i51 = iCharAt6 & 8191;
                int i52 = 13;
                while (true) {
                    i20 = i50 + 1;
                    cCharAt6 = strC.charAt(i50);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i20;
                }
                iCharAt6 = i51 | (cCharAt6 << i52);
                i50 = i20;
            }
            int i53 = i50 + 1;
            int iCharAt7 = strC.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i19 = i53 + 1;
                    cCharAt5 = strC.charAt(i53);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i19;
                }
                iCharAt7 = i54 | (cCharAt5 << i55);
                i53 = i19;
            }
            int i56 = i53 + 1;
            iCharAt = strC.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i18 = i56 + 1;
                    cCharAt4 = strC.charAt(i56);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i18;
                }
                iCharAt = i57 | (cCharAt4 << i58);
                i56 = i18;
            }
            int i59 = i56 + 1;
            iCharAt2 = strC.charAt(i56);
            if (iCharAt2 >= 55296) {
                int i60 = iCharAt2 & 8191;
                int i61 = 13;
                while (true) {
                    i17 = i59 + 1;
                    cCharAt3 = strC.charAt(i59);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i17;
                }
                iCharAt2 = i60 | (cCharAt3 << i61);
                i59 = i17;
            }
            int i62 = i59 + 1;
            int iCharAt8 = strC.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i16 = i62 + 1;
                    cCharAt2 = strC.charAt(i62);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt2 & 8191) << i64;
                    i64 += 13;
                    i62 = i16;
                }
                iCharAt8 = i63 | (cCharAt2 << i64);
                i62 = i16;
            }
            int i65 = i62 + 1;
            int iCharAt9 = strC.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i15 = i65 + 1;
                    cCharAt = strC.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i66 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i65 = i15;
                }
                iCharAt9 = i66 | (cCharAt << i67);
                i65 = i15;
            }
            int i68 = (iCharAt4 << 1) + iCharAt5;
            i10 = iCharAt4;
            i41 = i65;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i11 = iCharAt6;
            i12 = i68;
            i13 = iCharAt9;
            i14 = iCharAt7;
        }
        Object[] objArrD = m7Var2.d();
        Class<?> cls = m7Var2.a().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt << 1];
        int i69 = i13 + iCharAt2;
        int i70 = i13;
        int i71 = i69;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int iCharAt10 = strC.charAt(i41);
            if (iCharAt10 >= c9) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    cCharAt12 = strC.charAt(i76);
                    if (cCharAt12 < c9) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i38;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i23 = i38;
            } else {
                i23 = i74;
            }
            int i78 = i23 + 1;
            int iCharAt11 = strC.charAt(i23);
            if (iCharAt11 >= c9) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt11 = strC.charAt(i80);
                    i24 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                    length = i24;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i25 = i37;
            } else {
                i24 = length;
                i25 = i78;
            }
            int i82 = iCharAt11 & 255;
            int i83 = i14;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i73] = i72;
                i73++;
            }
            Unsafe unsafe = f2814n;
            int i84 = i11;
            if (i82 >= 51) {
                int i85 = i25 + 1;
                int iCharAt12 = strC.charAt(i25);
                if (iCharAt12 >= 55296) {
                    int i86 = iCharAt12 & 8191;
                    int i87 = i85;
                    int i88 = 13;
                    while (true) {
                        i36 = i87 + 1;
                        cCharAt10 = strC.charAt(i87);
                        i26 = iCharAt10;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i86 |= (cCharAt10 & 8191) << i88;
                        i88 += 13;
                        i87 = i36;
                        iCharAt10 = i26;
                    }
                    iCharAt12 = i86 | (cCharAt10 << i88);
                    i31 = i36;
                } else {
                    i26 = iCharAt10;
                    i31 = i85;
                }
                int i89 = i82 - 51;
                int i90 = i31;
                if (i89 == 9 || i89 == 17) {
                    i32 = 1;
                    i33 = i12 + 1;
                    objArr[((i72 / 3) << 1) + 1] = objArrD[i12];
                } else {
                    if (i89 == 12) {
                        i32 = 1;
                        if (q.i.c(m7Var2.b(), 1) || (iCharAt11 & 2048) != 0) {
                            i33 = i12 + 1;
                            objArr[((i72 / 3) << 1) + 1] = objArrD[i12];
                        }
                    } else {
                        i32 = 1;
                    }
                    i34 = iCharAt12 << i32;
                    obj = objArrD[i34];
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = o(cls, (String) obj);
                        objArrD[i34] = fieldO2;
                    }
                    int[] iArr4 = iArr3;
                    int i91 = i12;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO2);
                    i35 = i34 + 1;
                    obj2 = objArrD[i35];
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = o(cls, (String) obj2);
                        objArrD[i35] = fieldO3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
                    i27 = i90;
                    i28 = 0;
                    iArr2 = iArr4;
                    i29 = i91;
                    m7Var = m7Var2;
                }
                i12 = i33;
                i34 = iCharAt12 << i32;
                obj = objArrD[i34];
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = o(cls, (String) obj);
                    objArrD[i34] = fieldO2;
                }
                int[] iArr5 = iArr3;
                int i92 = i12;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO2);
                i35 = i34 + 1;
                obj2 = objArrD[i35];
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = o(cls, (String) obj2);
                    objArrD[i35] = fieldO3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
                i27 = i90;
                i28 = 0;
                iArr2 = iArr5;
                i29 = i92;
                m7Var = m7Var2;
            } else {
                i26 = iCharAt10;
                int[] iArr6 = iArr3;
                int i93 = i12 + 1;
                Field fieldO4 = o(cls, (String) objArrD[i12]);
                iArr2 = iArr6;
                if (i82 == 9 || i82 == 17) {
                    m7Var = m7Var2;
                    objArr[((i72 / 3) << 1) + 1] = fieldO4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        m7Var = m7Var2;
                        i30 = i12 + 2;
                        objArr[((i72 / 3) << 1) + 1] = objArrD[i93];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        m7Var = m7Var2;
                        if (m7Var2.b() == 1 || (iCharAt11 & 2048) != 0) {
                            i30 = i12 + 2;
                            objArr[((i72 / 3) << 1) + 1] = objArrD[i93];
                        }
                    } else if (i82 == 50) {
                        int i94 = i70 + 1;
                        iArr[i70] = i72;
                        int i95 = (i72 / 3) << 1;
                        int i96 = i12 + 2;
                        objArr[i95] = objArrD[i93];
                        if ((iCharAt11 & 2048) != 0) {
                            i93 = i12 + 3;
                            objArr[i95 + 1] = objArrD[i96];
                            m7Var = m7Var2;
                            i70 = i94;
                        } else {
                            i70 = i94;
                            i93 = i96;
                            m7Var = m7Var2;
                        }
                    } else {
                        m7Var = m7Var2;
                    }
                    i93 = i30;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO4);
                if ((iCharAt11 & 4096) == 0 || i82 > 17) {
                    iObjectFieldOffset = 1048575;
                    i27 = i25;
                    i28 = 0;
                } else {
                    int i97 = i25 + 1;
                    int iCharAt13 = strC.charAt(i25);
                    if (iCharAt13 >= 55296) {
                        int i98 = iCharAt13 & 8191;
                        int i99 = 13;
                        while (true) {
                            i27 = i97 + 1;
                            cCharAt9 = strC.charAt(i97);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i98 |= (cCharAt9 & 8191) << i99;
                            i99 += 13;
                            i97 = i27;
                        }
                        iCharAt13 = i98 | (cCharAt9 << i99);
                    } else {
                        i27 = i97;
                    }
                    int i100 = (iCharAt13 / 32) + (i10 << 1);
                    Object obj3 = objArrD[i100];
                    if (obj3 instanceof Field) {
                        fieldO = (Field) obj3;
                    } else {
                        fieldO = o(cls, (String) obj3);
                        objArrD[i100] = fieldO;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO);
                    i28 = iCharAt13 % 32;
                }
                if (i82 >= 18 && i82 <= 49) {
                    iArr[i71] = iObjectFieldOffset3;
                    i71++;
                }
                i29 = i93;
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i101 = i29;
            int i102 = i72 + 1;
            iArr2[i72] = i26;
            int i103 = i72 + 2;
            iArr2[i102] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i82 << 20) | iObjectFieldOffset2;
            i72 += 3;
            iArr2[i103] = (i28 << 20) | iObjectFieldOffset;
            i14 = i83;
            i41 = i27;
            iArr3 = iArr2;
            length = i24;
            m7Var2 = m7Var;
            i12 = i101;
            i11 = i84;
            c9 = 55296;
        }
        return new e7(iArr3, objArr, i11, i14, m7Var2.a(), iArr, i13, i69, g7Var, o6Var, s7Var, u5Var, z6Var);
    }

    public static Field o(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static void q(int i9, Object obj, y3.z zVar) throws r5 {
        if (!(obj instanceof String)) {
            zVar.p(i9, (p5) obj);
            return;
        }
        s5 s5Var = (s5) zVar.f10818t;
        s5Var.F(i9, 2);
        s5Var.p((String) obj);
    }

    public static int x(long j5, Object obj) {
        return ((Integer) y7.r(j5, obj)).intValue();
    }

    public final boolean A(Object obj, int i9, Object obj2) {
        return z(i9, obj) == z(i9, obj2);
    }

    public final f6 C(int i9) {
        return (f6) this.f2816b[((i9 / 3) << 1) + 1];
    }

    public final n7 D(int i9) {
        int i10 = (i9 / 3) << 1;
        Object[] objArr = this.f2816b;
        n7 n7Var = (n7) objArr[i10];
        if (n7Var != null) {
            return n7Var;
        }
        n7 n7VarA = l7.f3014c.a((Class) objArr[i10 + 1]);
        objArr[i10] = n7VarA;
        return n7VarA;
    }

    public final Object E(int i9) {
        return this.f2816b[(i9 / 3) << 1];
    }

    public final int a(int i9, int i10) {
        int[] iArr = this.f2815a;
        int length = (iArr.length / 3) - 1;
        while (i10 <= length) {
            int i11 = (length + i10) >>> 1;
            int i12 = i11 * 3;
            int i13 = iArr[i12];
            if (i9 == i13) {
                return i12;
            }
            if (i9 < i13) {
                length = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final c6 b() {
        this.f2823i.getClass();
        return (c6) ((c6) this.f2819e).g(4);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    @Override // com.google.android.gms.internal.measurement.n7
    public final void c(Object obj, Object obj2) {
        w7 w7Var;
        long jF;
        int i9;
        if (!F(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f2815a;
            if (i10 >= iArr.length) {
                p7.h(this.f2825k, obj, obj2);
                return;
            }
            int iW = w(i10);
            long j5 = iW & 1048575;
            int i11 = iArr[i10];
            switch ((iW & 267386880) >>> 20) {
                case 0:
                    if (z(i10, obj2)) {
                        y7.e(obj, j5, y7.a(j5, obj2));
                        u(i10, obj);
                    }
                    break;
                case 1:
                    if (z(i10, obj2)) {
                        y7.f(obj, j5, y7.h(j5, obj2));
                        u(i10, obj);
                    }
                    break;
                case 2:
                    if (z(i10, obj2)) {
                        w7Var = y7.f3227c;
                        jF = w7Var.f(j5, obj2);
                        w7Var.b(obj, j5, jF);
                        u(i10, obj);
                    }
                    break;
                case 3:
                    if (z(i10, obj2)) {
                        w7Var = y7.f3227c;
                        jF = w7Var.f(j5, obj2);
                        w7Var.b(obj, j5, jF);
                        u(i10, obj);
                    }
                    break;
                case 4:
                    if (z(i10, obj2)) {
                        y7.c(y7.f3227c.e(j5, obj2), j5, obj);
                        u(i10, obj);
                    }
                    break;
                case 5:
                    if (z(i10, obj2)) {
                        w7Var = y7.f3227c;
                        jF = w7Var.f(j5, obj2);
                        w7Var.b(obj, j5, jF);
                        u(i10, obj);
                    }
                    break;
                case 6:
                    if (z(i10, obj2)) {
                        y7.c(y7.f3227c.e(j5, obj2), j5, obj);
                        u(i10, obj);
                    }
                    break;
                case 7:
                    if (z(i10, obj2)) {
                        y7.n(obj, j5, y7.s(j5, obj2));
                        u(i10, obj);
                    }
                    break;
                case NezukoMenu.$stable /* 8 */:
                    if (z(i10, obj2)) {
                        y7.d(j5, obj, y7.r(j5, obj2));
                        u(i10, obj);
                    }
                    break;
                case 9:
                case 17:
                    s(obj, obj2, i10);
                    break;
                case 10:
                    if (z(i10, obj2)) {
                        y7.d(j5, obj, y7.r(j5, obj2));
                        u(i10, obj);
                    }
                    break;
                case 11:
                    if (z(i10, obj2)) {
                        y7.c(y7.f3227c.e(j5, obj2), j5, obj);
                        u(i10, obj);
                    }
                    break;
                case 12:
                    if (z(i10, obj2)) {
                        y7.c(y7.f3227c.e(j5, obj2), j5, obj);
                        u(i10, obj);
                    }
                    break;
                case 13:
                    if (z(i10, obj2)) {
                        y7.c(y7.f3227c.e(j5, obj2), j5, obj);
                        u(i10, obj);
                    }
                    break;
                case 14:
                    if (z(i10, obj2)) {
                        w7Var = y7.f3227c;
                        jF = w7Var.f(j5, obj2);
                        w7Var.b(obj, j5, jF);
                        u(i10, obj);
                    }
                    break;
                case 15:
                    if (z(i10, obj2)) {
                        y7.c(y7.f3227c.e(j5, obj2), j5, obj);
                        u(i10, obj);
                    }
                    break;
                case 16:
                    if (z(i10, obj2)) {
                        w7Var = y7.f3227c;
                        jF = w7Var.f(j5, obj2);
                        w7Var.b(obj, j5, jF);
                        u(i10, obj);
                    }
                    break;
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
                    this.f2824j.a(j5, obj, obj2);
                    break;
                case 50:
                    Class cls = p7.f3094a;
                    Object objR = y7.r(j5, obj);
                    Object objR2 = y7.r(j5, obj2);
                    this.f2826l.getClass();
                    y7.d(j5, obj, z6.a(objR, objR2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (y(i11, i10, obj2)) {
                        y7.d(j5, obj, y7.r(j5, obj2));
                        i9 = iArr[i10 + 2];
                        y7.c(i11, i9 & 1048575, obj);
                    }
                    break;
                case 60:
                case 68:
                    v(obj, i10, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (y(i11, i10, obj2)) {
                        y7.d(j5, obj, y7.r(j5, obj2));
                        i9 = iArr[i10 + 2];
                        y7.c(i11, i9 & 1048575, obj);
                    }
                    break;
            }
            i10 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final void d(Object obj, byte[] bArr, int i9, int i10, l5 l5Var) {
        k(obj, bArr, i9, i10, 0, l5Var);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    @Override // com.google.android.gms.internal.measurement.n7
    public final void e(Object obj, y3.z zVar) throws r5 {
        int i9;
        int i10;
        int i11;
        Object obj2;
        e7 e7Var;
        int i12;
        int i13;
        double dA;
        float fH;
        long jO;
        long jO2;
        int iK;
        long jO3;
        int iK2;
        boolean zS;
        int iK3;
        int iK4;
        int iK5;
        long jO4;
        int iK6;
        long jO5;
        e7 e7Var2 = this;
        int iJ = zVar.j();
        z6 z6Var = e7Var2.f2826l;
        int i14 = 267386880;
        s7 s7Var = e7Var2.f2825k;
        int[] iArr = e7Var2.f2815a;
        int i15 = 1048575;
        if (iJ == 2) {
            s7Var.getClass();
            ((c6) obj).zzb.e(zVar);
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int iW = e7Var2.w(length);
                int i16 = iArr[length];
                switch ((iW & 267386880) >>> 20) {
                    case 0:
                        if (e7Var2.z(length, obj)) {
                            dA = y7.a(iW & 1048575, obj);
                            zVar.m(dA, i16);
                        }
                        break;
                    case 1:
                        if (e7Var2.z(length, obj)) {
                            fH = y7.h(iW & 1048575, obj);
                            zVar.n(i16, fH);
                        }
                        break;
                    case 2:
                        if (e7Var2.z(length, obj)) {
                            jO = y7.o(iW & 1048575, obj);
                            zVar.C(jO, i16);
                        }
                        break;
                    case 3:
                        if (e7Var2.z(length, obj)) {
                            jO2 = y7.o(iW & 1048575, obj);
                            zVar.I(jO2, i16);
                        }
                        break;
                    case 4:
                        if (e7Var2.z(length, obj)) {
                            iK = y7.k(iW & 1048575, obj);
                            zVar.D(i16, iK);
                        }
                        break;
                    case 5:
                        if (e7Var2.z(length, obj)) {
                            jO3 = y7.o(iW & 1048575, obj);
                            zVar.t(jO3, i16);
                        }
                        break;
                    case 6:
                        if (e7Var2.z(length, obj)) {
                            iK2 = y7.k(iW & 1048575, obj);
                            zVar.z(i16, iK2);
                        }
                        break;
                    case 7:
                        if (e7Var2.z(length, obj)) {
                            zS = y7.s(iW & 1048575, obj);
                            zVar.s(i16, zS);
                        }
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        if (e7Var2.z(length, obj)) {
                            q(i16, y7.r(iW & 1048575, obj), zVar);
                        }
                        break;
                    case 9:
                        if (e7Var2.z(length, obj)) {
                            zVar.A(i16, e7Var2.D(length), y7.r(iW & 1048575, obj));
                        }
                        break;
                    case 10:
                        if (e7Var2.z(length, obj)) {
                            zVar.p(i16, (p5) y7.r(iW & 1048575, obj));
                        }
                        break;
                    case 11:
                        if (e7Var2.z(length, obj)) {
                            iK3 = y7.k(iW & 1048575, obj);
                            zVar.J(i16, iK3);
                        }
                        break;
                    case 12:
                        if (e7Var2.z(length, obj)) {
                            iK4 = y7.k(iW & 1048575, obj);
                            zVar.o(i16, iK4);
                        }
                        break;
                    case 13:
                        if (e7Var2.z(length, obj)) {
                            iK5 = y7.k(iW & 1048575, obj);
                            zVar.F(i16, iK5);
                        }
                        break;
                    case 14:
                        if (e7Var2.z(length, obj)) {
                            jO4 = y7.o(iW & 1048575, obj);
                            zVar.E(jO4, i16);
                        }
                        break;
                    case 15:
                        if (e7Var2.z(length, obj)) {
                            iK6 = y7.k(iW & 1048575, obj);
                            zVar.H(i16, iK6);
                        }
                        break;
                    case 16:
                        if (e7Var2.z(length, obj)) {
                            jO5 = y7.o(iW & 1048575, obj);
                            zVar.G(jO5, i16);
                        }
                        break;
                    case 17:
                        if (e7Var2.z(length, obj)) {
                            zVar.q(i16, e7Var2.D(length), y7.r(iW & 1048575, obj));
                        }
                        break;
                    case 18:
                        p7.q(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 19:
                        p7.D(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 20:
                        p7.J(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 21:
                        p7.T(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 22:
                        p7.G(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 23:
                        p7.A(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 24:
                        p7.x(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 25:
                        p7.g(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 26:
                        p7.o(i16, (List) y7.r(iW & 1048575, obj), zVar);
                        break;
                    case 27:
                        p7.p(i16, (List) y7.r(iW & 1048575, obj), zVar, e7Var2.D(length));
                        break;
                    case 28:
                        p7.e(i16, (List) y7.r(iW & 1048575, obj), zVar);
                        break;
                    case 29:
                        p7.S(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 30:
                        p7.u(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 31:
                        p7.M(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 32:
                        p7.P(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 33:
                        p7.Q(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 34:
                        p7.R(i16, (List) y7.r(iW & 1048575, obj), zVar, false);
                        break;
                    case 35:
                        p7.q(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 36:
                        p7.D(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 37:
                        p7.J(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 38:
                        p7.T(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 39:
                        p7.G(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 40:
                        p7.A(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 41:
                        p7.x(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 42:
                        p7.g(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 43:
                        p7.S(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 44:
                        p7.u(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 45:
                        p7.M(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 46:
                        p7.P(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 47:
                        p7.Q(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 48:
                        p7.R(i16, (List) y7.r(iW & 1048575, obj), zVar, true);
                        break;
                    case 49:
                        p7.f(i16, (List) y7.r(iW & 1048575, obj), zVar, e7Var2.D(length));
                        break;
                    case 50:
                        if (y7.r(iW & 1048575, obj) != null) {
                            Object objE = e7Var2.E(length);
                            z6Var.getClass();
                            z6.b(objE);
                            throw null;
                        }
                        break;
                        break;
                    case 51:
                        if (e7Var2.y(i16, length, obj)) {
                            dA = ((Double) y7.r(iW & 1048575, obj)).doubleValue();
                            zVar.m(dA, i16);
                        }
                        break;
                    case 52:
                        if (e7Var2.y(i16, length, obj)) {
                            fH = ((Float) y7.r(iW & 1048575, obj)).floatValue();
                            zVar.n(i16, fH);
                        }
                        break;
                    case 53:
                        if (e7Var2.y(i16, length, obj)) {
                            jO = B(iW & 1048575, obj);
                            zVar.C(jO, i16);
                        }
                        break;
                    case 54:
                        if (e7Var2.y(i16, length, obj)) {
                            jO2 = B(iW & 1048575, obj);
                            zVar.I(jO2, i16);
                        }
                        break;
                    case 55:
                        if (e7Var2.y(i16, length, obj)) {
                            iK = x(iW & 1048575, obj);
                            zVar.D(i16, iK);
                        }
                        break;
                    case 56:
                        if (e7Var2.y(i16, length, obj)) {
                            jO3 = B(iW & 1048575, obj);
                            zVar.t(jO3, i16);
                        }
                        break;
                    case 57:
                        if (e7Var2.y(i16, length, obj)) {
                            iK2 = x(iW & 1048575, obj);
                            zVar.z(i16, iK2);
                        }
                        break;
                    case 58:
                        if (e7Var2.y(i16, length, obj)) {
                            zS = ((Boolean) y7.r(iW & 1048575, obj)).booleanValue();
                            zVar.s(i16, zS);
                        }
                        break;
                    case 59:
                        if (e7Var2.y(i16, length, obj)) {
                            q(i16, y7.r(iW & 1048575, obj), zVar);
                        }
                        break;
                    case 60:
                        if (e7Var2.y(i16, length, obj)) {
                            zVar.A(i16, e7Var2.D(length), y7.r(iW & 1048575, obj));
                        }
                        break;
                    case 61:
                        if (e7Var2.y(i16, length, obj)) {
                            zVar.p(i16, (p5) y7.r(iW & 1048575, obj));
                        }
                        break;
                    case 62:
                        if (e7Var2.y(i16, length, obj)) {
                            iK3 = x(iW & 1048575, obj);
                            zVar.J(i16, iK3);
                        }
                        break;
                    case 63:
                        if (e7Var2.y(i16, length, obj)) {
                            iK4 = x(iW & 1048575, obj);
                            zVar.o(i16, iK4);
                        }
                        break;
                    case 64:
                        if (e7Var2.y(i16, length, obj)) {
                            iK5 = x(iW & 1048575, obj);
                            zVar.F(i16, iK5);
                        }
                        break;
                    case 65:
                        if (e7Var2.y(i16, length, obj)) {
                            jO4 = B(iW & 1048575, obj);
                            zVar.E(jO4, i16);
                        }
                        break;
                    case 66:
                        if (e7Var2.y(i16, length, obj)) {
                            iK6 = x(iW & 1048575, obj);
                            zVar.H(i16, iK6);
                        }
                        break;
                    case 67:
                        if (e7Var2.y(i16, length, obj)) {
                            jO5 = B(iW & 1048575, obj);
                            zVar.G(jO5, i16);
                        }
                        break;
                    case 68:
                        if (e7Var2.y(i16, length, obj)) {
                            zVar.q(i16, e7Var2.D(length), y7.r(iW & 1048575, obj));
                        }
                        break;
                    default:
                        break;
                }
            }
            return;
        }
        int length2 = iArr.length;
        int i17 = 1048575;
        int i18 = 0;
        int i19 = 0;
        while (i19 < length2) {
            int iW2 = e7Var2.w(i19);
            int i20 = iArr[i19];
            int i21 = (iW2 & i14) >>> 20;
            Unsafe unsafe = f2814n;
            if (i21 <= 17) {
                int i22 = iArr[i19 + 2];
                int i23 = i18;
                int i24 = i22 & i15;
                if (i24 != i17) {
                    i13 = i24 == i15 ? 0 : unsafe.getInt(obj, i24);
                    i17 = i24;
                } else {
                    i13 = i23;
                }
                i11 = 1 << (i22 >>> 20);
                i10 = i17;
                i9 = i13;
            } else {
                i9 = i18;
                i10 = i17;
                i11 = 0;
            }
            long j5 = iW2 & 1048575;
            switch (i21) {
                case 0:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.m(y7.a(j5, obj), i20);
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 1:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.n(i20, y7.h(j5, obj));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 2:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.C(unsafe.getLong(obj, j5), i20);
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 3:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.I(unsafe.getLong(obj, j5), i20);
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 4:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.D(i20, unsafe.getInt(obj, j5));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 5:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.t(unsafe.getLong(obj, j5), i20);
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 6:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.z(i20, unsafe.getInt(obj, j5));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 7:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.s(i20, y7.s(j5, obj));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case NezukoMenu.$stable /* 8 */:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        q(i20, unsafe.getObject(obj, j5), zVar);
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 9:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.A(i20, e7Var.D(i12), unsafe.getObject(obj, j5));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 10:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.p(i20, (p5) unsafe.getObject(obj, j5));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 11:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.J(i20, unsafe.getInt(obj, j5));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 12:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.o(i20, unsafe.getInt(obj, j5));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 13:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.F(i20, unsafe.getInt(obj, j5));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 14:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.E(unsafe.getLong(obj, j5), i20);
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 15:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.H(i20, unsafe.getInt(obj, j5));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 16:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    if (t(i12, i10, i9, i11, obj)) {
                        zVar.G(unsafe.getLong(obj, j5), i20);
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 17:
                    obj2 = null;
                    e7Var = this;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    length2 = length2;
                    if (t(i19, i10, i9, i11, obj)) {
                        zVar.q(i20, e7Var.D(i12), unsafe.getObject(obj, j5));
                    }
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 18:
                    obj2 = null;
                    e7Var = this;
                    p7.q(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 19:
                    obj2 = null;
                    e7Var = this;
                    p7.D(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 20:
                    obj2 = null;
                    e7Var = this;
                    p7.J(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 21:
                    obj2 = null;
                    e7Var = this;
                    p7.T(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 22:
                    obj2 = null;
                    e7Var = this;
                    p7.G(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 23:
                    obj2 = null;
                    e7Var = this;
                    p7.A(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 24:
                    obj2 = null;
                    e7Var = this;
                    p7.x(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 25:
                    obj2 = null;
                    e7Var = this;
                    p7.g(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 26:
                    obj2 = null;
                    e7Var = this;
                    p7.o(iArr[i19], (List) unsafe.getObject(obj, j5), zVar);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 27:
                    obj2 = null;
                    e7Var = this;
                    p7.p(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, e7Var.D(i19));
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 28:
                    obj2 = null;
                    e7Var = this;
                    p7.e(iArr[i19], (List) unsafe.getObject(obj, j5), zVar);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 29:
                    obj2 = null;
                    e7Var = this;
                    p7.S(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 30:
                    obj2 = null;
                    e7Var = this;
                    p7.u(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 31:
                    obj2 = null;
                    e7Var = this;
                    p7.M(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 32:
                    obj2 = null;
                    e7Var = this;
                    p7.P(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 33:
                    obj2 = null;
                    e7Var = this;
                    p7.Q(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 34:
                    obj2 = null;
                    e7Var = this;
                    p7.R(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, false);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 35:
                    obj2 = null;
                    e7Var = this;
                    p7.q(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 36:
                    obj2 = null;
                    e7Var = this;
                    p7.D(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 37:
                    obj2 = null;
                    e7Var = this;
                    p7.J(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 38:
                    obj2 = null;
                    e7Var = this;
                    p7.T(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 39:
                    obj2 = null;
                    e7Var = this;
                    p7.G(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 40:
                    obj2 = null;
                    e7Var = this;
                    p7.A(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 41:
                    obj2 = null;
                    e7Var = this;
                    p7.x(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 42:
                    obj2 = null;
                    e7Var = this;
                    p7.g(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 43:
                    obj2 = null;
                    e7Var = this;
                    p7.S(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 44:
                    obj2 = null;
                    e7Var = this;
                    p7.u(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 45:
                    obj2 = null;
                    e7Var = this;
                    p7.M(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 46:
                    obj2 = null;
                    e7Var = this;
                    p7.P(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 47:
                    obj2 = null;
                    e7Var = this;
                    p7.Q(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 48:
                    obj2 = null;
                    e7Var = this;
                    p7.R(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, true);
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 49:
                    obj2 = null;
                    e7Var = this;
                    p7.f(iArr[i19], (List) unsafe.getObject(obj, j5), zVar, e7Var.D(i19));
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 50:
                    e7Var = this;
                    if (unsafe.getObject(obj, j5) != null) {
                        Object objE2 = e7Var.E(i19);
                        z6Var.getClass();
                        z6.b(objE2);
                        throw null;
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 51:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.m(((Double) y7.r(j5, obj)).doubleValue(), i20);
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 52:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.n(i20, ((Float) y7.r(j5, obj)).floatValue());
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 53:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.C(B(j5, obj), i20);
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 54:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.I(B(j5, obj), i20);
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 55:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.D(i20, x(j5, obj));
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 56:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.t(B(j5, obj), i20);
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 57:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.z(i20, x(j5, obj));
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 58:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.s(i20, ((Boolean) y7.r(j5, obj)).booleanValue());
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 59:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        q(i20, unsafe.getObject(obj, j5), zVar);
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 60:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.A(i20, e7Var.D(i19), unsafe.getObject(obj, j5));
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 61:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.p(i20, (p5) unsafe.getObject(obj, j5));
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 62:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.J(i20, x(j5, obj));
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 63:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.o(i20, x(j5, obj));
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 64:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.F(i20, x(j5, obj));
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 65:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.E(B(j5, obj), i20);
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 66:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.H(i20, x(j5, obj));
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 67:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.G(B(j5, obj), i20);
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                case 68:
                    e7Var = this;
                    if (e7Var.y(i20, i19, obj)) {
                        zVar.q(i20, e7Var.D(i19), unsafe.getObject(obj, j5));
                    }
                    obj2 = null;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
                default:
                    obj2 = null;
                    e7Var = this;
                    length2 = length2;
                    z6Var = z6Var;
                    iArr = iArr;
                    i12 = i19;
                    i19 = i12 + 3;
                    i17 = i10;
                    e7Var2 = e7Var;
                    i18 = i9;
                    z6Var = z6Var;
                    iArr = iArr;
                    length2 = length2;
                    i15 = 1048575;
                    i14 = 267386880;
                    break;
            }
        }
        s7Var.getClass();
        ((c6) obj).zzb.e(zVar);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb A[PHI: r0
      0x00cb: PHI (r0v173 java.lang.Object) = (r0v30 java.lang.Object), (r0v36 java.lang.Object), (r0v168 java.lang.Object), (r0v177 java.lang.Object) binds: [B:174:0x03ba, B:167:0x038a, B:57:0x00f1, B:48:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4 A[PHI: r0
      0x00f4: PHI (r0v164 java.lang.Object) = (r0v30 java.lang.Object), (r0v168 java.lang.Object) binds: [B:174:0x03ba, B:57:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x0102  */
    /* JADX WARN: Code duplicated, block: B:65:0x010e  */
    /* JADX WARN: Code duplicated, block: B:68:0x011a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0156  */
    /* JADX WARN: Code duplicated, block: B:86:0x0162  */
    /* JADX WARN: Code duplicated, block: B:91:0x0196 A[PHI: r0
      0x0196: PHI (r0v134 int) = 
      (r0v97 int)
      (r0v100 int)
      (r0v103 int)
      (r0v106 int)
      (r0v109 int)
      (r0v112 int)
      (r0v115 int)
      (r0v118 int)
      (r0v121 int)
      (r0v124 int)
      (r0v127 int)
      (r0v130 int)
      (r0v133 int)
      (r0v137 int)
     binds: [B:129:0x024d, B:126:0x023f, B:123:0x0231, B:120:0x0223, B:117:0x0215, B:114:0x0208, B:111:0x01fb, B:108:0x01ee, B:105:0x01e1, B:102:0x01d4, B:99:0x01c7, B:96:0x01ba, B:93:0x01ad, B:90:0x0194] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.measurement.n7
    public final int f(Object obj) {
        int i9;
        int i10;
        int i11;
        long jB;
        long jB2;
        int iX;
        Object object;
        Object object2;
        int iX2;
        int iX3;
        int iX4;
        long jB3;
        Object object3;
        int iB;
        int iW;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int iB2 = 0;
        while (true) {
            int[] iArr = this.f2815a;
            if (i15 >= iArr.length) {
                this.f2825k.getClass();
                return s7.a(s7.b(obj)) + iB2;
            }
            int iW2 = w(i15);
            int i16 = (267386880 & iW2) >>> 20;
            int i17 = iArr[i15];
            int i18 = iArr[i15 + 2];
            int i19 = i18 & i12;
            Unsafe unsafe = f2814n;
            if (i16 <= 17) {
                if (i19 != i13) {
                    i14 = i19 == i12 ? 0 : unsafe.getInt(obj, i19);
                    i13 = i19;
                }
                i9 = i13;
                i10 = i14;
                i11 = 1 << (i18 >>> 20);
            } else {
                i9 = i13;
                i10 = i14;
                i11 = 0;
            }
            long j5 = iW2 & i12;
            if (i16 >= x5.f3208t.a()) {
                x5.f3209u.a();
            }
            switch (i16) {
                case 0:
                    if (t(i15, i9, i10, i11, obj)) {
                        iB = s5.k(i17);
                        iB2 += iB;
                    }
                    break;
                case 1:
                    if (t(i15, i9, i10, i11, obj)) {
                        iB = s5.b(i17);
                        iB2 += iB;
                    }
                    break;
                case 2:
                    if (t(i15, i9, i10, i11, obj)) {
                        jB = unsafe.getLong(obj, j5);
                        iB = s5.n(jB, i17);
                        iB2 += iB;
                    }
                    break;
                case 3:
                    if (t(i15, i9, i10, i11, obj)) {
                        jB2 = unsafe.getLong(obj, j5);
                        iB = s5.x(jB2, i17);
                        iB2 += iB;
                    }
                    break;
                case 4:
                    if (t(i15, i9, i10, i11, obj)) {
                        iX = unsafe.getInt(obj, j5);
                        iB = s5.r(i17, iX);
                        iB2 += iB;
                    }
                    break;
                case 5:
                    if (t(i15, i9, i10, i11, obj)) {
                        iB = s5.j(i17);
                        iB2 += iB;
                    }
                    break;
                case 6:
                    if (t(i15, i9, i10, i11, obj)) {
                        iB = s5.m(i17);
                        iB2 += iB;
                    }
                    break;
                case 7:
                    if (t(i15, i9, i10, i11, obj)) {
                        iB = s5.i(i17);
                        iB2 += iB;
                    }
                    break;
                case NezukoMenu.$stable /* 8 */:
                    if (t(i15, i9, i10, i11, obj)) {
                        object = unsafe.getObject(obj, j5);
                        if (object instanceof p5) {
                            iB = s5.d(i17, (p5) object);
                        } else {
                            iB = s5.f(i17, (String) object);
                        }
                        iB2 += iB;
                    }
                    break;
                case 9:
                    if (t(i15, i9, i10, i11, obj)) {
                        object2 = unsafe.getObject(obj, j5);
                        iB = p7.a(i17, D(i15), object2);
                        iB2 += iB;
                    }
                    break;
                case 10:
                    if (t(i15, i9, i10, i11, obj)) {
                        object = unsafe.getObject(obj, j5);
                        iB = s5.d(i17, (p5) object);
                        iB2 += iB;
                    }
                    break;
                case 11:
                    if (t(i15, i9, i10, i11, obj)) {
                        iX2 = unsafe.getInt(obj, j5);
                        iB = s5.z(i17, iX2);
                        iB2 += iB;
                    }
                    break;
                case 12:
                    if (t(i15, i9, i10, i11, obj)) {
                        iX3 = unsafe.getInt(obj, j5);
                        iB = s5.c(i17, iX3);
                        iB2 += iB;
                    }
                    break;
                case 13:
                    if (t(i15, i9, i10, i11, obj)) {
                        iB = s5.t(i17);
                        iB2 += iB;
                    }
                    break;
                case 14:
                    if (t(i15, i9, i10, i11, obj)) {
                        iB = s5.q(i17);
                        iB2 += iB;
                    }
                    break;
                case 15:
                    if (t(i15, i9, i10, i11, obj)) {
                        iX4 = unsafe.getInt(obj, j5);
                        iB = s5.v(i17, iX4);
                        iB2 += iB;
                    }
                    break;
                case 16:
                    if (t(i15, i9, i10, i11, obj)) {
                        jB3 = unsafe.getLong(obj, j5);
                        iB = s5.u(jB3, i17);
                        iB2 += iB;
                    }
                    break;
                case 17:
                    if (t(i15, i9, i10, i11, obj)) {
                        object3 = unsafe.getObject(obj, j5);
                        iB = s5.e(i17, (c7) object3, D(i15));
                        iB2 += iB;
                    }
                    break;
                case 18:
                case 23:
                case 32:
                    iB = p7.v(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 19:
                case 24:
                case 31:
                    iB = p7.s(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 20:
                    iB = p7.B(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 21:
                    iB = p7.N(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 22:
                    iB = p7.y(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 25:
                    iB = p7.b(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 26:
                    iB = p7.r(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 27:
                    iB = p7.m(i17, (List) unsafe.getObject(obj, j5), D(i15));
                    iB2 += iB;
                    break;
                case 28:
                    iB = p7.k(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 29:
                    iB = p7.K(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 30:
                    iB = p7.l(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 33:
                    iB = p7.E(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 34:
                    iB = p7.H(i17, (List) unsafe.getObject(obj, j5));
                    iB2 += iB;
                    break;
                case 35:
                    iW = p7.w((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 36:
                    iW = p7.t((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 37:
                    iW = p7.C((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 38:
                    iW = p7.O((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 39:
                    iW = p7.z((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 40:
                    iW = p7.w((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 41:
                    iW = p7.t((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 42:
                    iW = p7.d((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 43:
                    iW = p7.L((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 44:
                    iW = p7.n((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 45:
                    iW = p7.t((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 46:
                    iW = p7.w((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 47:
                    iW = p7.F((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 48:
                    iW = p7.I((List) unsafe.getObject(obj, j5));
                    if (iW > 0) {
                        iB2 += s5.B(iW) + s5.y(i17) + iW;
                    }
                    break;
                case 49:
                    iB = p7.c(i17, (List) unsafe.getObject(obj, j5), D(i15));
                    iB2 += iB;
                    break;
                case 50:
                    Object object4 = unsafe.getObject(obj, j5);
                    Object objE = E(i15);
                    this.f2826l.getClass();
                    z6.c(object4, objE);
                    break;
                case 51:
                    if (y(i17, i15, obj)) {
                        iB = s5.k(i17);
                        iB2 += iB;
                    }
                    break;
                case 52:
                    if (y(i17, i15, obj)) {
                        iB = s5.b(i17);
                        iB2 += iB;
                    }
                    break;
                case 53:
                    if (y(i17, i15, obj)) {
                        jB = B(j5, obj);
                        iB = s5.n(jB, i17);
                        iB2 += iB;
                    }
                    break;
                case 54:
                    if (y(i17, i15, obj)) {
                        jB2 = B(j5, obj);
                        iB = s5.x(jB2, i17);
                        iB2 += iB;
                    }
                    break;
                case 55:
                    if (y(i17, i15, obj)) {
                        iX = x(j5, obj);
                        iB = s5.r(i17, iX);
                        iB2 += iB;
                    }
                    break;
                case 56:
                    if (y(i17, i15, obj)) {
                        iB = s5.j(i17);
                        iB2 += iB;
                    }
                    break;
                case 57:
                    if (y(i17, i15, obj)) {
                        iB = s5.m(i17);
                        iB2 += iB;
                    }
                    break;
                case 58:
                    if (y(i17, i15, obj)) {
                        iB = s5.i(i17);
                        iB2 += iB;
                    }
                    break;
                case 59:
                    if (y(i17, i15, obj)) {
                        object = unsafe.getObject(obj, j5);
                        if (object instanceof p5) {
                            iB = s5.d(i17, (p5) object);
                        } else {
                            iB = s5.f(i17, (String) object);
                        }
                        iB2 += iB;
                    }
                    break;
                case 60:
                    if (y(i17, i15, obj)) {
                        object2 = unsafe.getObject(obj, j5);
                        iB = p7.a(i17, D(i15), object2);
                        iB2 += iB;
                    }
                    break;
                case 61:
                    if (y(i17, i15, obj)) {
                        object = unsafe.getObject(obj, j5);
                        iB = s5.d(i17, (p5) object);
                        iB2 += iB;
                    }
                    break;
                case 62:
                    if (y(i17, i15, obj)) {
                        iX2 = x(j5, obj);
                        iB = s5.z(i17, iX2);
                        iB2 += iB;
                    }
                    break;
                case 63:
                    if (y(i17, i15, obj)) {
                        iX3 = x(j5, obj);
                        iB = s5.c(i17, iX3);
                        iB2 += iB;
                    }
                    break;
                case 64:
                    if (y(i17, i15, obj)) {
                        iB = s5.t(i17);
                        iB2 += iB;
                    }
                    break;
                case 65:
                    if (y(i17, i15, obj)) {
                        iB = s5.q(i17);
                        iB2 += iB;
                    }
                    break;
                case 66:
                    if (y(i17, i15, obj)) {
                        iX4 = x(j5, obj);
                        iB = s5.v(i17, iX4);
                        iB2 += iB;
                    }
                    break;
                case 67:
                    if (y(i17, i15, obj)) {
                        jB3 = B(j5, obj);
                        iB = s5.u(jB3, i17);
                        iB2 += iB;
                    }
                    break;
                case 68:
                    if (y(i17, i15, obj)) {
                        object3 = unsafe.getObject(obj, j5);
                        iB = s5.e(i17, (c7) object3, D(i15));
                        iB2 += iB;
                    }
                    break;
            }
            i15 += 3;
            i13 = i9;
            i14 = i10;
            i12 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Switch 'out' block B:24:0x005f for B:16:0x003b already processed. Defaulting to fallback option. */
    @Override // com.google.android.gms.internal.measurement.n7
    public final void g(Object obj) {
        if (F(obj)) {
            if (obj instanceof c6) {
                c6 c6Var = (c6) obj;
                c6Var.n(Integer.MAX_VALUE);
                c6Var.zza = 0;
                c6Var.p();
            }
            int[] iArr = this.f2815a;
            int length = iArr.length;
            for (int i9 = 0; i9 < length; i9 += 3) {
                int iW = w(i9);
                long j5 = 1048575 & iW;
                int i10 = (iW & 267386880) >>> 20;
                Unsafe unsafe = f2814n;
                if (i10 != 9) {
                    if (i10 != 60 && i10 != 68) {
                        switch (i10) {
                            case 17:
                                if (z(i9, obj)) {
                                    D(i9).g(unsafe.getObject(obj, j5));
                                }
                                break;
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
                                this.f2824j.b(j5, obj);
                                continue;
                            case 50:
                                Object object = unsafe.getObject(obj, j5);
                                if (object != null) {
                                    this.f2826l.getClass();
                                    z6.e(object);
                                    unsafe.putObject(obj, j5, object);
                                } else {
                                    continue;
                                }
                                break;
                            default:
                                continue;
                        }
                    } else if (y(iArr[i9], i9, obj)) {
                        D(i9).g(unsafe.getObject(obj, j5));
                    }
                } else if (z(i9, obj)) {
                    D(i9).g(unsafe.getObject(obj, j5));
                }
            }
            this.f2825k.getClass();
            s7.c(obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final boolean h(Object obj, Object obj2) {
        int[] iArr = this.f2815a;
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9 += 3) {
            int iW = w(i9);
            long j5 = iW & 1048575;
            switch ((iW & 267386880) >>> 20) {
                case 0:
                    if (!A(obj, i9, obj2) || Double.doubleToLongBits(y7.a(j5, obj)) != Double.doubleToLongBits(y7.a(j5, obj2))) {
                        return false;
                    }
                    break;
                    break;
                case 1:
                    if (!A(obj, i9, obj2) || Float.floatToIntBits(y7.h(j5, obj)) != Float.floatToIntBits(y7.h(j5, obj2))) {
                        return false;
                    }
                    break;
                    break;
                case 2:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var = y7.f3227c;
                        if (w7Var.f(j5, obj) == w7Var.f(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 3:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var2 = y7.f3227c;
                        if (w7Var2.f(j5, obj) == w7Var2.f(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 4:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var3 = y7.f3227c;
                        if (w7Var3.e(j5, obj) == w7Var3.e(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 5:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var4 = y7.f3227c;
                        if (w7Var4.f(j5, obj) == w7Var4.f(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 6:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var5 = y7.f3227c;
                        if (w7Var5.e(j5, obj) == w7Var5.e(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 7:
                    if (!A(obj, i9, obj2) || y7.s(j5, obj) != y7.s(j5, obj2)) {
                        return false;
                    }
                    break;
                    break;
                case NezukoMenu.$stable /* 8 */:
                    if (!A(obj, i9, obj2) || !p7.j(y7.r(j5, obj), y7.r(j5, obj2))) {
                        return false;
                    }
                    break;
                    break;
                case 9:
                    if (!A(obj, i9, obj2) || !p7.j(y7.r(j5, obj), y7.r(j5, obj2))) {
                        return false;
                    }
                    break;
                    break;
                case 10:
                    if (!A(obj, i9, obj2) || !p7.j(y7.r(j5, obj), y7.r(j5, obj2))) {
                        return false;
                    }
                    break;
                    break;
                case 11:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var6 = y7.f3227c;
                        if (w7Var6.e(j5, obj) == w7Var6.e(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 12:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var7 = y7.f3227c;
                        if (w7Var7.e(j5, obj) == w7Var7.e(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 13:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var8 = y7.f3227c;
                        if (w7Var8.e(j5, obj) == w7Var8.e(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 14:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var9 = y7.f3227c;
                        if (w7Var9.f(j5, obj) == w7Var9.f(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 15:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var10 = y7.f3227c;
                        if (w7Var10.e(j5, obj) == w7Var10.e(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 16:
                    if (A(obj, i9, obj2)) {
                        w7 w7Var11 = y7.f3227c;
                        if (w7Var11.f(j5, obj) == w7Var11.f(j5, obj2)) {
                            break;
                        }
                    }
                    return false;
                case 17:
                    if (!A(obj, i9, obj2) || !p7.j(y7.r(j5, obj), y7.r(j5, obj2))) {
                        return false;
                    }
                    break;
                    break;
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
                case 50:
                    if (!p7.j(y7.r(j5, obj), y7.r(j5, obj2))) {
                        return false;
                    }
                    break;
                    break;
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
                case 68:
                    long j9 = iArr[i9 + 2] & 1048575;
                    w7 w7Var12 = y7.f3227c;
                    if (w7Var12.e(j9, obj) != w7Var12.e(j9, obj2) || !p7.j(y7.r(j5, obj), y7.r(j5, obj2))) {
                        return false;
                    }
                    break;
                    break;
            }
        }
        this.f2825k.getClass();
        return ((c6) obj).zzb.equals(((c6) obj2).zzb);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad A[PHI: r3
      0x00ad: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:87:0x016d, B:42:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129 A[PHI: r4
      0x0129: PHI (r4v14 java.lang.Object) = (r4v9 java.lang.Object), (r4v15 java.lang.Object) binds: [B:83:0x0154, B:71:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // com.google.android.gms.internal.measurement.n7
    public final int i(Object obj) {
        int i9;
        double dA;
        float fH;
        int i10;
        int iHashCode;
        Object objR;
        long jF;
        Object objR2;
        int[] iArr = this.f2815a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iW = w(i12);
            int i13 = iArr[i12];
            long j5 = 1048575 & iW;
            int i14 = 1237;
            int iHashCode2 = 37;
            switch ((iW & 267386880) >>> 20) {
                case 0:
                    i9 = i11 * 53;
                    dA = y7.a(j5, obj);
                    jF = Double.doubleToLongBits(dA);
                    iHashCode = e6.a(jF);
                    i11 = iHashCode + i9;
                    break;
                case 1:
                    i9 = i11 * 53;
                    fH = y7.h(j5, obj);
                    iHashCode = Float.floatToIntBits(fH);
                    i11 = iHashCode + i9;
                    break;
                case 2:
                    i9 = i11 * 53;
                    jF = y7.f3227c.f(j5, obj);
                    iHashCode = e6.a(jF);
                    i11 = iHashCode + i9;
                    break;
                case 3:
                    i9 = i11 * 53;
                    jF = y7.f3227c.f(j5, obj);
                    iHashCode = e6.a(jF);
                    i11 = iHashCode + i9;
                    break;
                case 4:
                    i9 = i11 * 53;
                    iHashCode = y7.f3227c.e(j5, obj);
                    i11 = iHashCode + i9;
                    break;
                case 5:
                    i9 = i11 * 53;
                    jF = y7.f3227c.f(j5, obj);
                    iHashCode = e6.a(jF);
                    i11 = iHashCode + i9;
                    break;
                case 6:
                    i9 = i11 * 53;
                    iHashCode = y7.f3227c.e(j5, obj);
                    i11 = iHashCode + i9;
                    break;
                case 7:
                    i10 = i11 * 53;
                    boolean zS = y7.s(j5, obj);
                    Charset charset = e6.f2811a;
                    if (zS) {
                        i14 = 1231;
                    }
                    i11 = i14 + i10;
                    break;
                case NezukoMenu.$stable /* 8 */:
                    i9 = i11 * 53;
                    iHashCode = ((String) y7.r(j5, obj)).hashCode();
                    i11 = iHashCode + i9;
                    break;
                case 9:
                    objR = y7.r(j5, obj);
                    if (objR != null) {
                        iHashCode2 = objR.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode2;
                    break;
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
                case 50:
                    i9 = i11 * 53;
                    iHashCode = y7.r(j5, obj).hashCode();
                    i11 = iHashCode + i9;
                    break;
                case 11:
                    i9 = i11 * 53;
                    iHashCode = y7.f3227c.e(j5, obj);
                    i11 = iHashCode + i9;
                    break;
                case 12:
                    i9 = i11 * 53;
                    iHashCode = y7.f3227c.e(j5, obj);
                    i11 = iHashCode + i9;
                    break;
                case 13:
                    i9 = i11 * 53;
                    iHashCode = y7.f3227c.e(j5, obj);
                    i11 = iHashCode + i9;
                    break;
                case 14:
                    i9 = i11 * 53;
                    jF = y7.f3227c.f(j5, obj);
                    iHashCode = e6.a(jF);
                    i11 = iHashCode + i9;
                    break;
                case 15:
                    i9 = i11 * 53;
                    iHashCode = y7.f3227c.e(j5, obj);
                    i11 = iHashCode + i9;
                    break;
                case 16:
                    i9 = i11 * 53;
                    jF = y7.f3227c.f(j5, obj);
                    iHashCode = e6.a(jF);
                    i11 = iHashCode + i9;
                    break;
                case 17:
                    objR = y7.r(j5, obj);
                    if (objR != null) {
                        iHashCode2 = objR.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode2;
                    break;
                case 51:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        dA = ((Double) y7.r(j5, obj)).doubleValue();
                        jF = Double.doubleToLongBits(dA);
                        iHashCode = e6.a(jF);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 52:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        fH = ((Float) y7.r(j5, obj)).floatValue();
                        iHashCode = Float.floatToIntBits(fH);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 53:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        jF = B(j5, obj);
                        iHashCode = e6.a(jF);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 54:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        jF = B(j5, obj);
                        iHashCode = e6.a(jF);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 55:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        iHashCode = x(j5, obj);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 56:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        jF = B(j5, obj);
                        iHashCode = e6.a(jF);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 57:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        iHashCode = x(j5, obj);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 58:
                    if (y(i13, i12, obj)) {
                        i10 = i11 * 53;
                        boolean zBooleanValue = ((Boolean) y7.r(j5, obj)).booleanValue();
                        Charset charset2 = e6.f2811a;
                        if (zBooleanValue) {
                            i14 = 1231;
                        }
                        i11 = i14 + i10;
                    }
                    break;
                case 59:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        iHashCode = ((String) y7.r(j5, obj)).hashCode();
                        i11 = iHashCode + i9;
                    }
                    break;
                case 60:
                    if (y(i13, i12, obj)) {
                        objR2 = y7.r(j5, obj);
                        i9 = i11 * 53;
                        iHashCode = objR2.hashCode();
                        i11 = iHashCode + i9;
                    }
                    break;
                case 61:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        objR2 = y7.r(j5, obj);
                        iHashCode = objR2.hashCode();
                        i11 = iHashCode + i9;
                    }
                    break;
                case 62:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        iHashCode = x(j5, obj);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 63:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        iHashCode = x(j5, obj);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 64:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        iHashCode = x(j5, obj);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 65:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        iHashCode = e6.a(B(j5, obj));
                        i11 = iHashCode + i9;
                    }
                    break;
                case 66:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        iHashCode = x(j5, obj);
                        i11 = iHashCode + i9;
                    }
                    break;
                case 67:
                    if (y(i13, i12, obj)) {
                        i9 = i11 * 53;
                        iHashCode = e6.a(B(j5, obj));
                        i11 = iHashCode + i9;
                    }
                    break;
                case 68:
                    if (y(i13, i12, obj)) {
                        objR2 = y7.r(j5, obj);
                        i9 = i11 * 53;
                        iHashCode = objR2.hashCode();
                        i11 = iHashCode + i9;
                    }
                    break;
            }
        }
        this.f2825k.getClass();
        return ((c6) obj).zzb.hashCode() + (i11 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf A[LOOP:1: B:44:0x00be->B:49:0x00cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.n7
    public final boolean j(Object obj) {
        int i9;
        int i10;
        List list;
        n7 n7VarD;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f2821g) {
            int i15 = this.f2820f[i14];
            int[] iArr = this.f2815a;
            int i16 = iArr[i15];
            int iW = w(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f2814n.getInt(obj, i18);
                }
                i10 = i13;
                i9 = i18;
            } else {
                i9 = i12;
                i10 = i13;
            }
            if ((268435456 & iW) != 0 && !t(i15, i9, i10, i19, obj)) {
                return false;
            }
            int i20 = (267386880 & iW) >>> 20;
            if (i20 == 9 || i20 == 17) {
                if (t(i15, i9, i10, i19, obj) && !D(i15).j(y7.r(iW & 1048575, obj))) {
                    return false;
                }
            } else if (i20 == 27) {
                list = (List) y7.r(iW & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    n7VarD = D(i15);
                    for (i11 = 0; i11 < list.size(); i11++) {
                        if (!n7VarD.j(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (i20 == 60 || i20 == 68) {
                if (y(i16, i15, obj) && !D(i15).j(y7.r(iW & 1048575, obj))) {
                    return false;
                }
            } else if (i20 == 49) {
                list = (List) y7.r(iW & 1048575, obj);
                if (list.isEmpty()) {
                    n7VarD = D(i15);
                    while (i11 < list.size()) {
                        if (!n7VarD.j(list.get(i11))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i20 != 50) {
                continue;
            } else {
                Object objR = y7.r(iW & 1048575, obj);
                this.f2826l.getClass();
                if (!z6.f(objR).isEmpty()) {
                    z6.b(E(i15));
                    throw null;
                }
            }
            i14++;
            i12 = i9;
            i13 = i10;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:245:0x0738  */
    /* JADX WARN: Code duplicated, block: B:247:0x0740  */
    /* JADX WARN: Code duplicated, block: B:249:0x0748 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x074b  */
    /* JADX WARN: Code duplicated, block: B:545:0x0753 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x09a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x0995 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x0727 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x06a2 -> B:209:0x067e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:249:0x0748 -> B:241:0x0727). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:270:0x0795 -> B:260:0x076c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final int k(java.lang.Object r41, byte[] r42, int r43, int r44, int r45, com.google.android.gms.internal.measurement.l5 r46) {
        /*
            Method dump skipped, instruction units count: 3644
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.e7.k(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.l5):int");
    }

    public final Object m(int i9, int i10, Object obj) {
        n7 n7VarD = D(i10);
        if (!y(i9, i10, obj)) {
            return n7VarD.b();
        }
        Object object = f2814n.getObject(obj, w(i10) & 1048575);
        if (F(object)) {
            return object;
        }
        c6 c6VarB = n7VarD.b();
        if (object != null) {
            n7VarD.c(c6VarB, object);
        }
        return c6VarB;
    }

    public final Object n(int i9, Object obj) {
        n7 n7VarD = D(i9);
        long jW = w(i9) & 1048575;
        if (!z(i9, obj)) {
            return n7VarD.b();
        }
        Object object = f2814n.getObject(obj, jW);
        if (F(object)) {
            return object;
        }
        c6 c6VarB = n7VarD.b();
        if (object != null) {
            n7VarD.c(c6VarB, object);
        }
        return c6VarB;
    }

    public final void p(int i9, int i10, Object obj, Object obj2) {
        f2814n.putObject(obj, w(i10) & 1048575, obj2);
        y7.c(i9, this.f2815a[i10 + 2] & 1048575, obj);
    }

    public final void r(Object obj, int i9, Object obj2) {
        f2814n.putObject(obj, w(i9) & 1048575, obj2);
        u(i9, obj);
    }

    public final void s(Object obj, Object obj2, int i9) {
        if (z(i9, obj2)) {
            long jW = w(i9) & 1048575;
            Unsafe unsafe = f2814n;
            Object object = unsafe.getObject(obj2, jW);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f2815a[i9] + " is present but null: " + String.valueOf(obj2));
            }
            n7 n7VarD = D(i9);
            if (!z(i9, obj)) {
                if (F(object)) {
                    c6 c6VarB = n7VarD.b();
                    n7VarD.c(c6VarB, object);
                    unsafe.putObject(obj, jW, c6VarB);
                } else {
                    unsafe.putObject(obj, jW, object);
                }
                u(i9, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jW);
            if (!F(object2)) {
                c6 c6VarB2 = n7VarD.b();
                n7VarD.c(c6VarB2, object2);
                unsafe.putObject(obj, jW, c6VarB2);
                object2 = c6VarB2;
            }
            n7VarD.c(object2, object);
        }
    }

    public final boolean t(int i9, int i10, int i11, int i12, Object obj) {
        if (i10 == 1048575) {
            return z(i9, obj);
        }
        return (i11 & i12) != 0;
    }

    public final void u(int i9, Object obj) {
        int i10 = this.f2815a[i9 + 2];
        long j5 = 1048575 & i10;
        if (j5 == 1048575) {
            return;
        }
        y7.c((1 << (i10 >>> 20)) | y7.f3227c.e(j5, obj), j5, obj);
    }

    public final void v(Object obj, int i9, Object obj2) {
        int[] iArr = this.f2815a;
        int i10 = iArr[i9];
        if (y(i10, i9, obj2)) {
            long jW = w(i9) & 1048575;
            Unsafe unsafe = f2814n;
            Object object = unsafe.getObject(obj2, jW);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i9] + " is present but null: " + String.valueOf(obj2));
            }
            n7 n7VarD = D(i9);
            if (!y(i10, i9, obj)) {
                if (F(object)) {
                    c6 c6VarB = n7VarD.b();
                    n7VarD.c(c6VarB, object);
                    unsafe.putObject(obj, jW, c6VarB);
                } else {
                    unsafe.putObject(obj, jW, object);
                }
                y7.c(i10, iArr[i9 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jW);
            if (!F(object2)) {
                c6 c6VarB2 = n7VarD.b();
                n7VarD.c(c6VarB2, object2);
                unsafe.putObject(obj, jW, c6VarB2);
                object2 = c6VarB2;
            }
            n7VarD.c(object2, object);
        }
    }

    public final int w(int i9) {
        return this.f2815a[i9 + 1];
    }

    public final boolean y(int i9, int i10, Object obj) {
        return y7.f3227c.e((long) (this.f2815a[i10 + 2] & 1048575), obj) == i9;
    }

    public final boolean z(int i9, Object obj) {
        int i10 = this.f2815a[i9 + 2];
        long j5 = i10 & 1048575;
        if (j5 != 1048575) {
            return ((1 << (i10 >>> 20)) & y7.f3227c.e(j5, obj)) != 0;
        }
        int iW = w(i9);
        long j9 = iW & 1048575;
        switch ((iW & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(y7.a(j9, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(y7.h(j9, obj)) != 0;
            case 2:
                return y7.f3227c.f(j9, obj) != 0;
            case 3:
                return y7.f3227c.f(j9, obj) != 0;
            case 4:
                return y7.f3227c.e(j9, obj) != 0;
            case 5:
                return y7.f3227c.f(j9, obj) != 0;
            case 6:
                return y7.f3227c.e(j9, obj) != 0;
            case 7:
                return y7.s(j9, obj);
            case NezukoMenu.$stable /* 8 */:
                Object objR = y7.r(j9, obj);
                if (objR instanceof String) {
                    return !((String) objR).isEmpty();
                }
                if (objR instanceof p5) {
                    return !p5.f3091t.equals(objR);
                }
                throw new IllegalArgumentException();
            case 9:
                return y7.r(j9, obj) != null;
            case 10:
                return !p5.f3091t.equals(y7.r(j9, obj));
            case 11:
                return y7.f3227c.e(j9, obj) != 0;
            case 12:
                return y7.f3227c.e(j9, obj) != 0;
            case 13:
                return y7.f3227c.e(j9, obj) != 0;
            case 14:
                return y7.f3227c.f(j9, obj) != 0;
            case 15:
                return y7.f3227c.e(j9, obj) != 0;
            case 16:
                return y7.f3227c.f(j9, obj) != 0;
            case 17:
                return y7.r(j9, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }
}
