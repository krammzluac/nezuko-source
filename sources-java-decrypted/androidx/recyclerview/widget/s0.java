package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class s0 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h1 f1905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f1906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1908d;

    public s0(int i9, int i10) {
        super(i9, i10);
        this.f1906b = new Rect();
        this.f1907c = true;
        this.f1908d = false;
    }

    public s0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1906b = new Rect();
        this.f1907c = true;
        this.f1908d = false;
    }

    public s0(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f1906b = new Rect();
        this.f1907c = true;
        this.f1908d = false;
    }

    public s0(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f1906b = new Rect();
        this.f1907c = true;
        this.f1908d = false;
    }

    public s0(s0 s0Var) {
        super((ViewGroup.LayoutParams) s0Var);
        this.f1906b = new Rect();
        this.f1907c = true;
        this.f1908d = false;
    }
}
