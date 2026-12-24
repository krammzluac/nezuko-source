package androidx.compose.ui.platform;

import java.util.Set;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u7.p f1035s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public u7.b f1036t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1037u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ u7.g f1038v;

    public l1(u7.g r8, c7.e r9) {
        this.f1038v = r8;
        super(2, r9);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        return new l1(this.f1038v, r9);
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((l1) create((s7.y) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0038 -> B:51:0x003e). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r9) {
        d7.a r8 = d7.a.f4017s;
        int r10 = this.f1037u;
        if (r10 == 0) goto L12;
        if (r10 != 1) goto L11;
        u7.b r11 = this.f1036t;
        u7.p r12 = this.f1035s;
        c6.w(r9);     // Catch: Throwable -> L8
        u7.p r13 = r12;
        u7.b r14 = r11;
        d7.a r15 = r8;
        l1 r16 = this;
    L51:
    L37:
        th = th;
        u7.p r17 = r13;
    L45:
        throw th;     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        j7.v.g(r17, th);
        throw th;
    L19:
        if (((Boolean) r9).booleanValue() == false) goto L39;
        y6.l r18 = (y6.l) r14.c();     // Catch: Throwable -> L37
        Object r19 = l0.o.f6211b;     // Catch: Throwable -> L37
        monitor-enter(r19);     // Catch: Throwable -> L37
        Set r20 = ((l0.b) l0.o.f6217h.get()).f6157g;     // Catch: Throwable -> L28
        boolean r21 = false;
        if (r20 == null) goto L30;
    L26:
        if ((!r20.isEmpty()) != true) goto L30;
        r21 = true;
    L30:
        monitor-exit(r19);     // Catch: Throwable -> L37
        if (r21 == false) goto L33;
        l0.o.a();     // Catch: Throwable -> L37
    L33:
        l1 r22 = r16;
        r8 = r15;
        u7.b r23 = r14;
        r17 = r13;
    L14:
        r22.f1035s = r17;     // Catch: Throwable -> L8
        r22.f1036t = r23;     // Catch: Throwable -> L8
        r22.f1037u = 1;     // Catch: Throwable -> L8
        Object r24 = r23.b(r22);     // Catch: Throwable -> L8
        if (r24 != r8) goto L17;
        return r8;
    L17:
        d7.a r25 = r8;
        r16 = r22;
        r9 = r24;
        r13 = r17;
        r14 = r23;
        r15 = r25;
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L39:
        j7.v.g(r13, null);
        return y6.l.f10897a;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        c6.w(r9);
        r17 = this.f1038v;
        r23 = r17.iterator();     // Catch: Throwable -> L8
        r22 = this;
    L8:
        th = th;
        goto L45
    }
}
