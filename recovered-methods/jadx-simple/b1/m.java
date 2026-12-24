package b1;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class m extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2205t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f2206u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f2207v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ o f2208w;

    public m(boolean r8, o r9, l r10, c7.e r11) {
        this.f2207v = r8;
        this.f2208w = r9;
        super(r11);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        o r10 = this.f2208w;
        m r11 = new m(this.f2207v, r10, null, r9);
        r11.f2206u = r8;
        return r11;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((m) create((c0) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0039 -> B:17:0x003e). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r12) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f2205t;
        if (r9 == 0) goto L8;
        if (r9 != 1) goto L7;
        c0 r10 = (c0) this.f2206u;
        c6.w(r12);
        c0 r11 = r10;
        d7.a r13 = r8;
        m r14 = this;
    L17:
        i r15 = (i) r12;
        boolean r16 = false;
        if (v4.d.E(r15.f2200b, 2) == false) goto L23;
        if (s4.h.R((q) r15.f2199a.get(0), r11.f2159x.z, r0.f.f7801b) == false) goto L23;
        r16 = true;
    L23:
        if (v4.d.E(r15.f2200b, 5) == true) goto L26;
        if (r16 == true) goto L26;
        androidx.compose.ui.platform.u r17 = (androidx.compose.ui.platform.u) r14.f2208w;
        r17.getClass();
        v4.d.m(null, "value");
        r17.f1118a.getClass();
    L26:
        m r18 = r14;
        r8 = r13;
        c0 r19 = r11;
    L10:
        if (r18.f2207v == false) goto L12;
        j r20 = j.f2202t;
    L13:
        r18.f2206u = r19;
        r18.f2205t = 1;
        Object r21 = r19.a(r20, r18);
        if (r21 != r8) goto L16;
        return r8;
    L16:
        d7.a r110 = r8;
        r14 = r18;
        r12 = r21;
        r11 = r19;
        r13 = r110;
        goto L17
    L12:
        r20 = j.f2201s;
        goto L13
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        c6.w(r12);
        r19 = (c0) this.f2206u;
        r18 = this;
        goto L10
    }
}
