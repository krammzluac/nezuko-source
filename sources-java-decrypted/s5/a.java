package s5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8502a;

    public a(float f9) {
        this.f8502a = f9;
    }

    @Override // s5.c
    public final float a(RectF rectF) {
        return this.f8502a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f8502a == ((a) obj).f8502a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8502a)});
    }
}
