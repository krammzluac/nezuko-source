// [reconstructed] Original obfuscated name: s.u2
// [reconstructed] Recovered name: recovered.s.CoroutineGestureSlider (confidence: Sedang (synthetic))
// [reconstructed] Evidence: SuspendLambda Function2, dipakai `v.h(new u2(...), continuation)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s;

import recovered.w4.FirebaseAnalyticsAndroidXDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class CoroutineGestureSlider extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8265t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope f8266u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function3 f8267v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f8268w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f8269x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f8270y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineGestureSlider(androidx.compose.ui.input.pointer.PointerInputScope wVar, kotlin.coroutines.Continuation eVar, kotlin.jvm.functions.Function1 cVar, kotlin.jvm.functions.Function1 cVar2, kotlin.jvm.functions.Function1 cVar3, kotlin.jvm.functions.Function3 fVar) {
        super(2, eVar);
        this.f8266u = wVar;
        this.f8267v = fVar;
        this.f8268w = cVar;
        this.f8269x = cVar2;
        this.f8270y = cVar3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation eVar) {
        u2 u2Var = new CoroutineGestureSlider(this.f8266u, eVar, this.f8268w, this.f8269x, this.f8270y, this.f8267v);
        u2Var.f8265t = obj;
        return u2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((u2) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kotlin.Unit.f10897a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.CoroutineSingletons aVar = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s;
        int i9 = this.f8264s;
        if (i9 == 0) {
            c6.w(obj);
            kotlinx.coroutines.CoroutineScope yVar = (kotlinx.coroutines.CoroutineScope) this.f8265t;
            androidx.compose.ui.input.pointer.PointerInputScope wVar = this.f8266u;
            t2 t2Var = new t2(yVar, this.f8267v, this.f8268w, this.f8269x, this.f8270y, new x0(wVar), null);
            this.f8264s = 1;
            if (recovered.s7.KBCoroutinesJobChannel.n(wVar, t2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return kotlin.Unit.f10897a;
    }
}
