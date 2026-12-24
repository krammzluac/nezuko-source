// [reconstructed] Original obfuscated name: s.e0
// [reconstructed] Recovered name: recovered.s.DetectDragGestures (confidence: Sedang (synthetic))
// [reconstructed] Evidence: Function3 suspend, singleton `s.w2.f8300a`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s;

import recovered.w4.FirebaseAnalyticsAndroidXDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class DetectDragGestures extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8054s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DetectDragGestures(int i9, kotlin.coroutines.Continuation eVar) {
        super(3, eVar);
        this.f8054s = i9;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        kotlin.Unit lVar = kotlin.Unit.f10897a;
        switch (this.f8054s) {
            case 0:
                long j5 = ((r0.c) obj2).f7787a;
                new DetectDragGestures(0, (kotlin.coroutines.Continuation) obj3).invokeSuspend(lVar);
                break;
            case 1:
                long j9 = ((w1.l) obj2).f9622a;
                new DetectDragGestures(1, (kotlin.coroutines.Continuation) obj3).invokeSuspend(lVar);
                break;
            default:
                long j10 = ((r0.c) obj2).f7787a;
                new DetectDragGestures(2, (kotlin.coroutines.Continuation) obj3).invokeSuspend(lVar);
                break;
        }
        return lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.Unit lVar = kotlin.Unit.f10897a;
        switch (this.f8054s) {
            case 0:
                c6.w(obj);
                break;
            case 1:
                c6.w(obj);
                break;
            default:
                c6.w(obj);
                break;
        }
        return lVar;
    }
}
