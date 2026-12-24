package s0;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f8389b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8390a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f8390a == ((k) obj).f8390a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8390a;
    }

    public final String toString() {
        int i9 = this.f8390a;
        if (a(i9, 0)) {
            return "Clear";
        }
        if (a(i9, 1)) {
            return "Src";
        }
        if (a(i9, 2)) {
            return "Dst";
        }
        if (a(i9, 3)) {
            return "SrcOver";
        }
        if (a(i9, 4)) {
            return "DstOver";
        }
        if (a(i9, 5)) {
            return "SrcIn";
        }
        if (a(i9, 6)) {
            return "DstIn";
        }
        if (a(i9, 7)) {
            return "SrcOut";
        }
        if (a(i9, 8)) {
            return "DstOut";
        }
        if (a(i9, 9)) {
            return "SrcAtop";
        }
        if (a(i9, 10)) {
            return "DstAtop";
        }
        if (a(i9, 11)) {
            return "Xor";
        }
        if (a(i9, 12)) {
            return "Plus";
        }
        if (a(i9, 13)) {
            return "Modulate";
        }
        if (a(i9, 14)) {
            return "Screen";
        }
        if (a(i9, 15)) {
            return "Overlay";
        }
        if (a(i9, 16)) {
            return "Darken";
        }
        if (a(i9, 17)) {
            return "Lighten";
        }
        if (a(i9, 18)) {
            return "ColorDodge";
        }
        if (a(i9, 19)) {
            return "ColorBurn";
        }
        if (a(i9, 20)) {
            return "HardLight";
        }
        if (a(i9, 21)) {
            return "Softlight";
        }
        if (a(i9, 22)) {
            return "Difference";
        }
        if (a(i9, 23)) {
            return "Exclusion";
        }
        if (a(i9, 24)) {
            return "Multiply";
        }
        if (a(i9, 25)) {
            return "Hue";
        }
        if (a(i9, 26)) {
            return "Saturation";
        }
        if (a(i9, 27)) {
            return "Color";
        }
        return a(i9, 28) ? "Luminosity" : "Unknown";
    }
}
