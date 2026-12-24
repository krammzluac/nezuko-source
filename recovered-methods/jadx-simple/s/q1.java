package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1 f8211a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f1.i f8212b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e1 f8213c = null;

    static {
        f8211a = new g1();
        f8212b = new f1.i(f1.f8069s);
        f8213c = new e1();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    public static final Object a(b1.c0 r8, c7.e r9) {
        if ((r9 instanceof h1) == false) goto L7;
        h1 r10 = (h1) r9;
        int r11 = r10.f8104u;
        if ((r11 & Integer.MIN_VALUE) == 0) goto L7;
        r10.f8104u = r11 - Integer.MIN_VALUE;
    L8:
        Object r12 = r10.f8103t;
        d7.a r13 = d7.a.f4017s;
        int r14 = r10.f8104u;
        if (r14 == 0) goto L14;
        if (r14 != 1) goto L13;
        r8 = r10.f8102s;
        c6.w(r12);
    L18:
        b1.i r15 = (b1.i) r12;
        if (v4.d.E(r15.f2200b, 6) == true) goto L21;
    L15:
        r10.f8102s = r8;
        r10.f8104u = 1;
        r12 = r8.a(b1.j.f2202t, r10);
        if (r12 != r13) goto L18;
        return r13;
    L21:
        return r15;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        c6.w(r12);
    L7:
        r10 = new h1(r9);
        goto L8
    }
}
