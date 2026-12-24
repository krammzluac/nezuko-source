// [reconstructed] Original obfuscated name: w1.i
// [reconstructed] Recovered name: androidx.compose.ui.unit.LayoutDirection (confidence: Tinggi)
// [reconstructed] Evidence: enum `Ltr/Rtl`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui.unit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutDirection {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final i f9613s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final i f9614t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ i[] f9615u;

    static {
        i iVar = new LayoutDirection("Ltr", 0);
        f9613s = iVar;
        i iVar2 = new LayoutDirection("Rtl", 1);
        f9614t = iVar2;
        f9615u = new i[]{iVar, iVar2};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f9615recovered.u.ArrangementStartlone();
    }
}
