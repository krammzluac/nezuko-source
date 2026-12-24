package j;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f5588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.g0 f5589b;

    public z(TextView textView) {
        this.f5588a = textView;
        this.f5589b = new d.g0(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((v1.s) this.f5589b.f3661t).n(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes = this.f5588a.getContext().obtainStyledAttributes(attributeSet, c.a.f2361i, i9, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z) {
        ((v1.s) this.f5589b.f3661t).t(z);
    }

    public final void d(boolean z) {
        ((v1.s) this.f5589b.f3661t).u(z);
    }
}
