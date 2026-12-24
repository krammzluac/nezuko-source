package q;

import c0.s2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u7.b f7167s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7168t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f7169u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ u7.g f7170v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ c f7171w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ s2 f7172x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ s2 f7173y;

    public f(u7.g r8, c r9, s2 r10, s2 r11, c7.e r12) {
        this.f7170v = r8;
        this.f7171w = r9;
        this.f7172x = r10;
        this.f7173y = r11;
        super(2, r12);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        f r10 = new f(this.f7170v, this.f7171w, this.f7172x, this.f7173y, r9);
        r10.f7169u = r8;
        return r10;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((f) create((s7.y) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:12:0x0040). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r18) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f7168t;
        if (r9 == 0) goto L8;
        if (r9 != 1) goto L7;
        u7.b r10 = this.f7167s;
        s7.y r11 = (s7.y) this.f7169u;
        c6.w(r18);
        Object r12 = r18;
        f r13 = this;
    L13:
        if (((Boolean) r12).booleanValue() == false) goto L23;
        Object r14 = r10.c();
        Object r15 = r13.f7170v.i();
        if ((r15 instanceof u7.i) == false) goto L18;
        r15 = null;
    L18:
        if (r15 != null) goto L20;
        Object r16 = r14;
    L21:
        j7.v.o(r11, null, 0, new e(r16, r13.f7171w, r13.f7172x, r13.f7173y, null), 3);
    L9:
        r13.f7169u = r11;
        r13.f7167s = r10;
        r13.f7168t = 1;
        r12 = r10.b(r13);
        if (r12 != r8) goto L13;
        return r8;
    L20:
        r16 = r15;
        goto L21
    L23:
        return y6.l.f10897a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        c6.w(r18);
        s7.y r17 = (s7.y) this.f7169u;
        r13 = this;
        r11 = r17;
        r10 = iterator();
        goto L9
    }
}
