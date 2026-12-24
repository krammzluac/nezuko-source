package d2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3946d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f3973g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == 1) {
                this.f3945c = typedArrayObtainStyledAttributes.getFloat(index, this.f3945c);
            } else if (index == 0) {
                int i10 = typedArrayObtainStyledAttributes.getInt(index, this.f3943a);
                this.f3943a = i10;
                this.f3943a = m.f3961d[i10];
            } else if (index == 4) {
                this.f3944b = typedArrayObtainStyledAttributes.getInt(index, this.f3944b);
            } else if (index == 3) {
                this.f3946d = typedArrayObtainStyledAttributes.getFloat(index, this.f3946d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
