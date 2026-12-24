package d1;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3812c;

    public c(float f9, float f10, long j5) {
        this.f3810a = f9;
        this.f3811b = f10;
        this.f3812c = j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.f3810a == this.f3810a && cVar.f3811b == this.f3811b && cVar.f3812c == this.f3812c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = a2.a.i(this.f3811b, Float.floatToIntBits(this.f3810a) * 31, 31);
        long j5 = this.f3812c;
        return i9 + ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        return "RotaryScrollEvent(verticalScrollPixels=" + this.f3810a + ",horizontalScrollPixels=" + this.f3811b + ",uptimeMillis=" + this.f3812c + ')';
    }
}
