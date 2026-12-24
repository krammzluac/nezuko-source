package s5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8534a;

    public h(float f9) {
        this.f8534a = f9;
    }

    @Override // s5.c
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f8534a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f8534a == ((h) obj).f8534a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8534a)});
    }
}
