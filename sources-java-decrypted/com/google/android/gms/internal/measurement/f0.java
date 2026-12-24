package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public enum f0 {
    f2854t("ADD"),
    f2856u("AND"),
    f2858v("APPLY"),
    f2860w("ASSIGN"),
    f2862x("BITWISE_AND"),
    f2864y("BITWISE_LEFT_SHIFT"),
    z("BITWISE_NOT"),
    A("BITWISE_OR"),
    B("BITWISE_RIGHT_SHIFT"),
    C("BITWISE_UNSIGNED_RIGHT_SHIFT"),
    D("BITWISE_XOR"),
    E("BLOCK"),
    F("BREAK"),
    G("CASE"),
    H("CONST"),
    I("CONTINUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("CONTROL"),
    J("CREATE_ARRAY"),
    K("CREATE_OBJECT"),
    L("DEFAULT"),
    M("DEFINE_FUNCTION"),
    N("DIVIDE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("DO"),
    O("EQUALS"),
    P("EXPRESSION_LIST"),
    Q("FN"),
    R("FOR_IN"),
    S("FOR_IN_CONST"),
    T("FOR_IN_LET"),
    U("FOR_LET"),
    V("FOR_OF"),
    W("FOR_OF_CONST"),
    X("FOR_OF_LET"),
    Y("GET"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("GET_CONTAINER_VARIABLE"),
    Z("GET_INDEX"),
    f2835a0("GET_PROPERTY"),
    f2836b0("GREATER_THAN"),
    f2837c0("GREATER_THAN_EQUALS"),
    f2838d0("IDENTITY_EQUALS"),
    f2839e0("IDENTITY_NOT_EQUALS"),
    f2840f0("IF"),
    f2841g0("LESS_THAN"),
    f2842h0("LESS_THAN_EQUALS"),
    f2843i0("MODULUS"),
    f2844j0("MULTIPLY"),
    f2845k0("NEGATE"),
    f2846l0("NOT"),
    f2847m0("NOT_EQUALS"),
    f2848n0("NULL"),
    f2849o0("OR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF10("PLUS_EQUALS"),
    f2850p0("POST_DECREMENT"),
    f2851q0("POST_INCREMENT"),
    f2852r0("QUOTE"),
    f2853s0("PRE_DECREMENT"),
    f2855t0("PRE_INCREMENT"),
    f2857u0("RETURN"),
    f2859v0("SET_PROPERTY"),
    f2861w0("SUBTRACT"),
    f2863x0("SWITCH"),
    f2865y0("TERNARY"),
    f2866z0("TYPEOF"),
    A0("UNDEFINED"),
    B0("VAR"),
    C0("WHILE");

    public static final HashMap D0 = new HashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2867s;

    static {
        for (f0 f0Var : values()) {
            D0.put(Integer.valueOf(f0Var.f2867s), f0Var);
        }
    }

    f0(String str) {
        if (i > 100) {
            throw new AssertionError("Native functions over 100 are reserved for runtime implementations.");
        }
        this.f2867s = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.valueOf(this.f2867s).toString();
    }
}
