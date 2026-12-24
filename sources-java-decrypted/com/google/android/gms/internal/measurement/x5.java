package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF6' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class x5 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final x5 f3208t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final x5 f3209u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final x5[] f3210v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ x5[] f3211w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3212s;

    /* JADX INFO: Fake field, exist only in values array */
    x5 EF6;

    static {
        l6 l6Var = l6.DOUBLE;
        x5 x5Var = new x5("DOUBLE", 0, 0, 1, l6Var);
        l6 l6Var2 = l6.FLOAT;
        x5 x5Var2 = new x5("FLOAT", 1, 1, 1, l6Var2);
        l6 l6Var3 = l6.LONG;
        x5 x5Var3 = new x5("INT64", 2, 2, 1, l6Var3);
        x5 x5Var4 = new x5("UINT64", 3, 3, 1, l6Var3);
        l6 l6Var4 = l6.INT;
        x5 x5Var5 = new x5("INT32", 4, 4, 1, l6Var4);
        x5 x5Var6 = new x5("FIXED64", 5, 5, 1, l6Var3);
        x5 x5Var7 = new x5("FIXED32", 6, 6, 1, l6Var4);
        l6 l6Var5 = l6.BOOLEAN;
        x5 x5Var8 = new x5("BOOL", 7, 7, 1, l6Var5);
        l6 l6Var6 = l6.STRING;
        x5 x5Var9 = new x5("STRING", 8, 8, 1, l6Var6);
        l6 l6Var7 = l6.MESSAGE;
        x5 x5Var10 = new x5("MESSAGE", 9, 9, 1, l6Var7);
        l6 l6Var8 = l6.BYTE_STRING;
        x5 x5Var11 = new x5("BYTES", 10, 10, 1, l6Var8);
        x5 x5Var12 = new x5("UINT32", 11, 11, 1, l6Var4);
        l6 l6Var9 = l6.ENUM;
        x5 x5Var13 = new x5("ENUM", 12, 12, 1, l6Var9);
        x5 x5Var14 = new x5("SFIXED32", 13, 13, 1, l6Var4);
        x5 x5Var15 = new x5("SFIXED64", 14, 14, 1, l6Var3);
        x5 x5Var16 = new x5("SINT32", 15, 15, 1, l6Var4);
        x5 x5Var17 = new x5("SINT64", 16, 16, 1, l6Var3);
        x5 x5Var18 = new x5("GROUP", 17, 17, 1, l6Var7);
        x5 x5Var19 = new x5("DOUBLE_LIST", 18, 18, 2, l6Var);
        x5 x5Var20 = new x5("FLOAT_LIST", 19, 19, 2, l6Var2);
        x5 x5Var21 = new x5("INT64_LIST", 20, 20, 2, l6Var3);
        x5 x5Var22 = new x5("UINT64_LIST", 21, 21, 2, l6Var3);
        x5 x5Var23 = new x5("INT32_LIST", 22, 22, 2, l6Var4);
        x5 x5Var24 = new x5("FIXED64_LIST", 23, 23, 2, l6Var3);
        x5 x5Var25 = new x5("FIXED32_LIST", 24, 24, 2, l6Var4);
        x5 x5Var26 = new x5("BOOL_LIST", 25, 25, 2, l6Var5);
        x5 x5Var27 = new x5("STRING_LIST", 26, 26, 2, l6Var6);
        x5 x5Var28 = new x5("MESSAGE_LIST", 27, 27, 2, l6Var7);
        x5 x5Var29 = new x5("BYTES_LIST", 28, 28, 2, l6Var8);
        x5 x5Var30 = new x5("UINT32_LIST", 29, 29, 2, l6Var4);
        x5 x5Var31 = new x5("ENUM_LIST", 30, 30, 2, l6Var9);
        x5 x5Var32 = new x5("SFIXED32_LIST", 31, 31, 2, l6Var4);
        x5 x5Var33 = new x5("SFIXED64_LIST", 32, 32, 2, l6Var3);
        x5 x5Var34 = new x5("SINT32_LIST", 33, 33, 2, l6Var4);
        x5 x5Var35 = new x5("SINT64_LIST", 34, 34, 2, l6Var3);
        x5 x5Var36 = new x5("DOUBLE_LIST_PACKED", 35, 35, 3, l6Var);
        f3208t = x5Var36;
        x5 x5Var37 = new x5("FLOAT_LIST_PACKED", 36, 36, 3, l6Var2);
        x5 x5Var38 = new x5("INT64_LIST_PACKED", 37, 37, 3, l6Var3);
        x5 x5Var39 = new x5("UINT64_LIST_PACKED", 38, 38, 3, l6Var3);
        x5 x5Var40 = new x5("INT32_LIST_PACKED", 39, 39, 3, l6Var4);
        x5 x5Var41 = new x5("FIXED64_LIST_PACKED", 40, 40, 3, l6Var3);
        x5 x5Var42 = new x5("FIXED32_LIST_PACKED", 41, 41, 3, l6Var4);
        x5 x5Var43 = new x5("BOOL_LIST_PACKED", 42, 42, 3, l6Var5);
        x5 x5Var44 = new x5("UINT32_LIST_PACKED", 43, 43, 3, l6Var4);
        x5 x5Var45 = new x5("ENUM_LIST_PACKED", 44, 44, 3, l6Var9);
        x5 x5Var46 = new x5("SFIXED32_LIST_PACKED", 45, 45, 3, l6Var4);
        x5 x5Var47 = new x5("SFIXED64_LIST_PACKED", 46, 46, 3, l6Var3);
        x5 x5Var48 = new x5("SINT32_LIST_PACKED", 47, 47, 3, l6Var4);
        x5 x5Var49 = new x5("SINT64_LIST_PACKED", 48, 48, 3, l6Var3);
        f3209u = x5Var49;
        f3211w = new x5[]{x5Var, x5Var2, x5Var3, x5Var4, x5Var5, x5Var6, x5Var7, x5Var8, x5Var9, x5Var10, x5Var11, x5Var12, x5Var13, x5Var14, x5Var15, x5Var16, x5Var17, x5Var18, x5Var19, x5Var20, x5Var21, x5Var22, x5Var23, x5Var24, x5Var25, x5Var26, x5Var27, x5Var28, x5Var29, x5Var30, x5Var31, x5Var32, x5Var33, x5Var34, x5Var35, x5Var36, x5Var37, x5Var38, x5Var39, x5Var40, x5Var41, x5Var42, x5Var43, x5Var44, x5Var45, x5Var46, x5Var47, x5Var48, x5Var49, new x5("GROUP_LIST", 49, 49, 2, l6Var7), new x5("MAP", 50, 50, 4, l6.VOID)};
        x5[] x5VarArrValues = values();
        f3210v = new x5[x5VarArrValues.length];
        for (x5 x5Var50 : x5VarArrValues) {
            f3210v[x5Var50.f3212s] = x5Var50;
        }
    }

    public x5(String str, int i9, int i10, int i11, l6 l6Var) {
        super(str, i9);
        this.f3212s = i10;
        if (i11 == 0) {
            throw null;
        }
        int i12 = i11 - 1;
        if (i12 == 1 || i12 == 3) {
            l6Var.getClass();
        }
        if (i11 == 1) {
            int i13 = w5.f3196a[l6Var.ordinal()];
        }
    }

    public static x5[] values() {
        return (x5[]) f3211w.clone();
    }

    public final int a() {
        return this.f3212s;
    }
}
