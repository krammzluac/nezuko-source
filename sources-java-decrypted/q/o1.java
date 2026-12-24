package q;

import java.util.LinkedHashMap;
import java.util.Map;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f7267a;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        int i9 = w1.g.f9610c;
        int i10 = r0.f.f7803d;
        int i11 = r0.c.f7786e;
        int i12 = w1.e.f9604c;
        y6.e[] eVarArr = {new y6.e(h1.f7192b, Float.valueOf(1.0f)), new y6.e(h1.f7198h, Float.valueOf(1.0f)), new y6.e(h1.f7197g, Float.valueOf(1.0f)), new y6.e(h1.f7191a, Float.valueOf(0.01f)), new y6.e(h1.f7199i, fValueOf), new y6.e(h1.f7195e, fValueOf), new y6.e(h1.f7196f, fValueOf), new y6.e(h1.f7193c, Float.valueOf(0.1f)), new y6.e(h1.f7194d, Float.valueOf(0.1f))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(c6.s(9));
        z6.k.K(linkedHashMap, eVarArr);
        f7267a = linkedHashMap;
    }
}
