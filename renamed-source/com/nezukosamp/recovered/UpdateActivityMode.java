// [reconstructed] Original obfuscated name: u6.g
// [reconstructed] Recovered name: com.nezukosamp.recovered.UpdateActivityMode (confidence: Tinggi)
// [reconstructed] Evidence: constant `Undefined/GameUpdate`; dibaca dari intent extra `"mode"`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UpdateActivityMode {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final g f8997s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final g f8998t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ g[] f8999u;

    static {
        g gVar = new UpdateActivityMode(r6."Undefined", 0);
        f8997s = gVar;
        g gVar2 = new UpdateActivityMode(r6."GameUpdate", 1);
        f8998t = gVar2;
        f8999u = new g[]{gVar, gVar2};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f8999recovered.u.ArrangementStartlone();
    }
}
