// [reconstructed] Original obfuscated name: s.w2
// [reconstructed] Recovered name: recovered.s.DragGestureDetectorKt (confidence: Sedang (bucket))
// [reconstructed] Evidence: method suspend `a/b/d(PointerInputScope,...)` pola detectDragGestures
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class DragGestureDetectorKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f8300a = new e0(2, null);

    /* JADX WARN: Code duplicated, block: B:20:0x004d A[LOOP:0: B:19:0x004b->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c A[LOOP:1: B:22:0x005f->B:26:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object a(b1.c0 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof s.a2
            if (r0 == 0) goto L13
            r0 = r9
            s.a2 r0 = (s.a2) r0
            int r1 = r0.f8015u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8015u = r1
            goto L18
        L13:
            s.a2 r0 = new s.a2
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f8014t
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s
            int r2 = r0.f8015u
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            b1.c0 r8 = r0.f8013s
            recovered.w4.FirebaseAnalyticsAndroidXDrawable.w(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            recovered.w4.FirebaseAnalyticsAndroidXDrawable.w(r9)
        L34:
            r0.f8013s = r8
            r0.f8015u = r3
            b1.j r9 = b1.j.f2202t
            java.lang.Object r9 = r8.a(r9, r0)
            if (r9 != r1) goto L41
            goto L71
        L41:
            b1.i r9 = (b1.i) r9
            java.util.List r2 = r9.f2199a
            int r4 = r2.size()
            r5 = 0
            r6 = 0
        L4b:
            if (r6 >= r4) goto L59
            java.lang.Object r7 = r2.get(r6)
            recovered.b1.PointerInputChange r7 = (recovered.b1.PointerInputChange) r7
            r7.a()
            int r6 = r6 + 1
            goto L4b
        L59:
            java.util.List r9 = r9.f2199a
            int r2 = r9.size()
        L5f:
            if (r5 >= r2) goto L6f
            java.lang.Object r4 = r9.get(r5)
            recovered.b1.PointerInputChange r4 = (recovered.b1.PointerInputChange) r4
            boolean r4 = r4.f2217d
            if (r4 == 0) goto L6c
            goto L34
        L6c:
            int r5 = r5 + 1
            goto L5f
        L6f:
            kotlin.Unit r1 = kotlin.Unit.f10897a
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: recovered.s.DragGestureDetectorKt.a(b1.c0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object b(b1.c0 r10, boolean r11, b1.j r12, kotlin.coroutines.Continuation r13) {
        /*
            boolean r0 = r13 instanceof s.y1
            if (r0 == 0) goto L13
            r0 = r13
            s.y1 r0 = (s.y1) r0
            int r1 = r0.f8335w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8335w = r1
            goto L18
        L13:
            s.y1 r0 = new s.y1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f8334v
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s
            int r2 = r0.f8335w
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            boolean r10 = r0.f8333u
            b1.j r11 = r0.f8332t
            b1.c0 r12 = r0.f8331s
            recovered.w4.FirebaseAnalyticsAndroidXDrawable.w(r13)
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
            goto L4b
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            recovered.w4.FirebaseAnalyticsAndroidXDrawable.w(r13)
        L3c:
            r0.f8331s = r10
            r0.f8332t = r12
            r0.f8333u = r11
            r0.f8335w = r3
            java.lang.Object r13 = r10.a(r12, r0)
            if (r13 != r1) goto L4b
            return r1
        L4b:
            b1.i r13 = (b1.i) r13
            java.util.List r2 = r13.f2199a
            int r4 = r2.size()
            r5 = 0
            r6 = 0
        L55:
            if (r6 >= r4) goto L7d
            java.lang.Object r7 = r2.get(r6)
            recovered.b1.PointerInputChange r7 = (recovered.b1.PointerInputChange) r7
            if (r11 == 0) goto L73
            java.lang.String r8 = "<this>"
            recovered.v4.DiDalamnyaXLong.m(r7, r8)
            boolean r8 = r7.b()
            if (r8 != 0) goto L3c
            boolean r8 = r7.f2220g
            if (r8 != 0) goto L3c
            boolean r7 = r7.f2217d
            if (r7 == 0) goto L3c
            goto L7a
        L73:
            boolean r7 = recovered.s4.ComposeUnitParcelFirebase.j(r7)
            if (r7 != 0) goto L7a
            goto L3c
        L7a:
            int r6 = r6 + 1
            goto L55
        L7d:
            java.util.List r10 = r13.f2199a
            java.lang.Object r10 = r10.get(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: recovered.s.DragGestureDetectorKt.b(b1.c0, boolean, b1.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd A[LOOP:0: B:45:0x00ce->B:49:0x00dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x008e A[ADDED_TO_REGION, EDGE_INSN: B:56:0x008e->B:32:0x008e BREAK  A[LOOP:1: B:23:0x006e->B:31:0x008b], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c2 -> B:13:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:55:0x00e3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(b1.c0 r17, b1.j r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: recovered.s.DragGestureDetectorKt.d(b1.c0, b1.j, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
