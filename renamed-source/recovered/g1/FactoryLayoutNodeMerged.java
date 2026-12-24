// [reconstructed] Original obfuscated name: g1.k
// [reconstructed] Recovered name: recovered.g1.FactoryLayoutNodeMerged (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: invoke mengembalikan `new i0(true/false,...)` / LinkedHashMap
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.g1;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class FactoryLayoutNodeMerged extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k f4529t = new FactoryLayoutNodeMerged(1);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final k f4530u = new FactoryLayoutNodeMerged(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4531s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FactoryLayoutNodeMerged(int i9) {
        super(0);
        this.f4531s = i9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i9 = this.f4531s;
        switch (i9) {
            case 0:
                switch (i9) {
                    case 0:
                        return new i0(true, 2);
                    default:
                        return new i0(false, 3);
                }
            case 1:
                return new LinkedHashMap();
            default:
                switch (i9) {
                    case 0:
                        return new i0(true, 2);
                    default:
                        return new i0(false, 3);
                }
        }
    }
}
