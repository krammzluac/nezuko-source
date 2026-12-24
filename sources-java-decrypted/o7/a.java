package o7;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6868b;

    public a(float f9, float f10) {
        this.f6867a = f9;
        this.f6868b = f10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            float f9 = this.f6867a;
            float f10 = this.f6868b;
            if (f9 > f10) {
                a aVar = (a) obj;
                if (aVar.f6867a <= aVar.f6868b) {
                }
                return true;
            }
            a aVar2 = (a) obj;
            if (f9 == aVar2.f6867a && f10 == aVar2.f6868b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        float f9 = this.f6868b;
        float f10 = this.f6867a;
        if (f10 > f9) {
            return -1;
        }
        return Float.floatToIntBits(f9) + (Float.floatToIntBits(f10) * 31);
    }

    public final String toString() {
        return this.f6867a + ".." + this.f6868b;
    }
}
