// [reconstructed] Original obfuscated name: d7.a
// [reconstructed] Recovered name: kotlin.coroutines.intrinsics.CoroutineSingletons (confidence: Tinggi)
// [reconstructed] Evidence: enum `COROUTINE_SUSPENDED/UNDECIDED/RESUMED`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package kotlin.coroutines.intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CoroutineSingletons {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f4017s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f4018t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f4019u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ a[] f4020v;

    static {
        a aVar = new CoroutineSingletons("COROUTINE_SUSPENDED", 0);
        f4017s = aVar;
        a aVar2 = new CoroutineSingletons("UNDECIDED", 1);
        f4018t = aVar2;
        a aVar3 = new CoroutineSingletons("RESUMED", 2);
        f4019u = aVar3;
        f4020v = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f4020v.clone();
    }
}
