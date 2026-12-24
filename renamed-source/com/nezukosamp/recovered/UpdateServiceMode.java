// [reconstructed] Original obfuscated name: u6.h
// [reconstructed] Recovered name: com.nezukosamp.recovered.UpdateServiceMode (confidence: Tinggi)
// [reconstructed] Evidence: constant `Undefined/CheckUpdate/DownloadGame/DownloadGameFiles`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UpdateServiceMode {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final h f9000s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final h f9001t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final h f9002u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ h[] f9003v;

    static {
        h hVar = new UpdateServiceMode(r6."Undefined", 0);
        f9000s = hVar;
        h hVar2 = new UpdateServiceMode(r6."CheckUpdate", 1);
        f9001t = hVar2;
        h hVar3 = new UpdateServiceMode(r6."DownloadGame", 2);
        h hVar4 = new UpdateServiceMode(r6."DownloadGameFiles", 3);
        f9002u = hVar4;
        f9003v = new h[]{hVar, hVar2, hVar3, hVar4};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f9003v.clone();
    }
}
