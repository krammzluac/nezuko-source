package s5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f8503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8504b;

    public b(float f9, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f8503a;
            f9 += ((b) cVar).f8504b;
        }
        this.f8503a = cVar;
        this.f8504b = f9;
    }

    @Override // s5.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f8503a.a(rectF) + this.f8504b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8503a.equals(bVar.f8503a) && this.f8504b == bVar.f8504b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8503a, Float.valueOf(this.f8504b)});
    }
}
