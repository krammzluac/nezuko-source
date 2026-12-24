// [reconstructed] Original obfuscated name: s.w
// [reconstructed] Recovered name: recovered.s.TapGestureDetectorKt (confidence: Sedang (bucket))
// [reconstructed] Evidence: method suspend `a(scope,long,int,...)`, `b(scope,long,...)` pola detectTapGestures
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class TapGestureDetectorKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f8289a = new q(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f8290b = new q(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f8291c = ((float) 0.125d) / 18;

    /* JADX WARN: Code duplicated, block: B:29:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fe A[LOOP:0: B:28:0x00e4->B:32:0x00fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0141 -> B:53:0x014c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01c8 -> B:79:0x01d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x021a -> B:23:0x00b1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(b1.c0 r20, long r21, int r23, s.t r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instruction units count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: recovered.s.TapGestureDetectorKt.a(b1.c0, long, int, s.t, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x0098 A[LOOP:0: B:24:0x0084->B:28:0x0098, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x009c A[EDGE_INSN: B:68:0x009c->B:30:0x009c BREAK  A[LOOP:0: B:24:0x0084->B:28:0x0098], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0075 -> B:23:0x007b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(b1.c0 r17, long r18, s.s r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: recovered.s.TapGestureDetectorKt.b(b1.c0, long, s.s, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean c(b1.i iVar, long j5) {
        Object obj;
        List list = iVar.f2199a;
        int size = list.size();
        boolean z = false;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i9);
            if (b1.p.a(((recovered.b1.PointerInputChange) obj).f2214a, j5)) {
                break;
            }
            i9++;
        }
        recovered.b1.PointerInputChange qVar = (recovered.b1.PointerInputChange) obj;
        if (qVar != null && qVar.f2217d) {
            z = true;
        }
        return true ^ z;
    }
}
