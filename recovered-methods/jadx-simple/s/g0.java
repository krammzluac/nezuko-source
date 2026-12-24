package s;

import java.util.concurrent.CancellationException;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j7.s f8081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j7.s f8082t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8083u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ Object f8084v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ u7.g f8085w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ a1 f8086x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8087y;
    public final /* synthetic */ r0 z;

    public g0(u7.g r8, a1 r9, c0.s2 r10, r0 r11, c7.e r12) {
        this.f8085w = r8;
        this.f8086x = r9;
        this.f8087y = r10;
        this.z = r11;
        super(2, r12);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        g0 r10 = new g0(this.f8085w, this.f8086x, this.f8087y, this.z, r9);
        r10.f8084v = r8;
        return r10;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((g0) create((s7.y) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v21, types: [s.a0] */
    /* JADX WARN: Type inference failed for: r13v23, types: [java.lang.Object, s7.y] */
    /* JADX WARN: Type inference failed for: r13v26, types: [s7.y] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3, types: [s.a0] */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, s7.y] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, s7.y] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v3, types: [s.a0] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, s7.y] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0145 -> B:21:0x006d). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r13) {
        d7.a r8 = d7.a.f4017s;
        ?? r9 = this.f8083u;
        y6.l r10 = y6.l.f10897a;
        switch(r9) {
            case 0: goto L20;
            case 1: goto L19;
            case 2: goto L18;
            case 3: goto L14;
            case 4: goto L11;
            case 5: goto L7;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        s7.y r11 = (s7.y) this.f8084v;
        c6.w(r13);
        d7.a r12 = r8;
        ?? r14 = r11;
        g0 r15 = this;
    L22:
        if (j7.v.k(r14) == false) goto L61;
        j7.s r16 = new j7.s();
        r15.f8084v = r14;
        r15.f8081s = r16;
        r15.f8082t = r16;
        r15.f8083u = 1;
        Object r17 = r15.f8085w.d(r15);
        if (r17 != r12) goto L26;
        return r12;
    L26:
        d7.a r18 = r12;
        g0 r19 = r15;
        j7.s r20 = r16;
        ?? r21 = r14;
        r13 = r17;
        j7.s r22 = r20;
    L27:
        r20.f5715s = r13;
        if ((r22.f5715s instanceof o) == false) goto L59;
        ?? r110 = (a0) r19.f8087y.getValue();
        Object r23 = r22.f5715s;
        v4.d.k(r23, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStarted");
        r19.f8084v = r21;
        r19.f8081s = r22;
        r19.f8082t = null;
        r19.f8083u = 2;
        if (r110.b(r21, (o) r23, r19) != r18) goto L32;
        return r18;
    L32:
        j7.s r24 = r22;
        ?? r25 = r21;
    L66:
        a1 r111 = r19.f8086x;     // Catch: CancellationException -> L54
        f0 r26 = new f0(r24, r19.f8085w, r19.z, null);     // Catch: CancellationException -> L54
        r19.f8084v = r25;     // Catch: CancellationException -> L54
        r19.f8081s = r24;     // Catch: CancellationException -> L54
        r19.f8083u = 3;     // Catch: CancellationException -> L54
        Object r112 = ((x1) r111.f8011a.getValue()).f8313d.d(2, new z0(r111, r26, null), r19);     // Catch: CancellationException -> L54
        if (r112 == r8) goto L37;
        r112 = r10;
    L37:
        if (r112 != r18) goto L39;
        return r18;
    L39:
        g0 r113 = r19;
        ?? r27 = r25;
    L62:
        ?? r28 = (a0) r113.f8087y.getValue();     // Catch: CancellationException -> L47
        Object r29 = r24.f5715s;     // Catch: CancellationException -> L47
        if ((r29 instanceof p) == false) goto L49;
        v4.d.k(r29, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped");     // Catch: CancellationException -> L47
        r113.f8084v = r27;     // Catch: CancellationException -> L47
        r113.f8081s = null;     // Catch: CancellationException -> L47
        r113.f8083u = 4;     // Catch: CancellationException -> L47
        if (r28.c(r27, (p) r29, r113) != r18) goto L45;
        return r18;
    L45:
        ?? r30 = r27;
        r12 = r18;
        r15 = r113;
        r14 = r30;
        goto L22
    L49:
        if ((r29 instanceof m) == false) goto L53;
        r113.f8084v = r27;     // Catch: CancellationException -> L47
        r113.f8081s = null;     // Catch: CancellationException -> L47
        r113.f8083u = 5;     // Catch: CancellationException -> L47
        if (r28.a(r27, r113) != r18) goto L45;
        return r18;
    L53:
        r15 = r113;
        r14 = r27;
    L60:
        r12 = r18;
    L47:
        ?? r31 = r27;
        r19 = r113;
    L55:
        ?? r114 = (a0) r19.f8087y.getValue();
        r19.f8084v = r31;
        r19.f8081s = null;
        r19.f8083u = 6;
        if (r114.a(r31, r19) != r18) goto L58;
        return r18;
    L58:
        r14 = r31;
        r15 = r19;
    L54:
        r31 = r25;
        goto L55
    L59:
        r15 = r19;
        r14 = r21;
        goto L60
    L61:
        return r10;
    L7:
        s7.y r32 = (s7.y) this.f8084v;
        c6.w(r13);     // Catch: CancellationException -> L10
        r9 = r32;
    L13:
        r12 = r8;
        ?? r115 = r9;
        r15 = this;
        r14 = r115;
        goto L22
    L11:
        s7.y r33 = (s7.y) this.f8084v;
        c6.w(r13);     // Catch: CancellationException -> L10
        r9 = r33;
        goto L13
    L14:
        r24 = this.f8081s;
        s7.y r34 = (s7.y) this.f8084v;
        c6.w(r13);     // Catch: CancellationException -> L17
        r113 = this;
        r18 = r8;
        r27 = r34;
    L17:
        r18 = r8;
        r31 = r34;
        r19 = this;
        goto L55
    L18:
        r24 = this.f8081s;
        s7.y r35 = (s7.y) this.f8084v;
        c6.w(r13);
        r18 = r8;
        r25 = r35;
        r19 = this;
        goto L66
    L19:
        r20 = this.f8082t;
        j7.s r36 = this.f8081s;
        s7.y r37 = (s7.y) this.f8084v;
        c6.w(r13);
        r18 = r8;
        r22 = r36;
        r19 = this;
        r21 = r37;
        goto L27
    L20:
        c6.w(r13);
        r14 = (s7.y) this.f8084v;
        r15 = this;
        r12 = r8;
        goto L22
    L5:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        r19 = this;
        r18 = r8;
        r31 = r9;
        goto L55
    }
}
