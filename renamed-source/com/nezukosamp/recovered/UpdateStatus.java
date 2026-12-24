// [reconstructed] Original obfuscated name: u6.d
// [reconstructed] Recovered name: com.nezukosamp.recovered.UpdateStatus (confidence: Tinggi)
// [reconstructed] Evidence: constant `Undefined/GameUpdateRequired/GameFilesUpdateRequired/Updated`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UpdateStatus {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f8989s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f8990t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f8991u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f8992v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ d[] f8993w;

    static {
        d dVar = new UpdateStatus(r6."Undefined", 0);
        f8989s = dVar;
        d dVar2 = new UpdateStatus(r6."GameUpdateRequired", 1);
        f8990t = dVar2;
        d dVar3 = new UpdateStatus(r6."GameFilesUpdateRequired", 2);
        f8991u = dVar3;
        d dVar4 = new UpdateStatus(r6."Updated", 3);
        f8992v = dVar4;
        f8993w = new d[]{dVar, dVar2, dVar3, dVar4};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f8993w.clone();
    }
}
