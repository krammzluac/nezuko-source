package j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f5522b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f5523c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5524d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5525e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f5527g;

    public /* synthetic */ v(TextView textView, int i9) {
        this.f5521a = i9;
        this.f5527g = textView;
    }

    public final void a() {
        TextView textView = this.f5527g;
        Drawable drawableC = s4.h.C((CompoundButton) textView);
        if (drawableC != null) {
            if (this.f5524d || this.f5525e) {
                Drawable drawableMutate = s4.h.s0(drawableC).mutate();
                if (this.f5524d) {
                    l2.b.h(drawableMutate, this.f5522b);
                }
                if (this.f5525e) {
                    l2.b.i(drawableMutate, this.f5523c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(((CompoundButton) textView).getDrawableState());
                }
                ((CompoundButton) textView).setButtonDrawable(drawableMutate);
            }
        }
    }

    public final void b() {
        TextView textView = this.f5527g;
        Drawable checkMarkDrawable = ((CheckedTextView) textView).getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f5524d || this.f5525e) {
                Drawable drawableMutate = s4.h.s0(checkMarkDrawable).mutate();
                if (this.f5524d) {
                    l2.b.h(drawableMutate, this.f5522b);
                }
                if (this.f5525e) {
                    l2.b.i(drawableMutate, this.f5523c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(((CheckedTextView) textView).getDrawableState());
                }
                ((CheckedTextView) textView).setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public final void c(AttributeSet attributeSet, int i9) {
        int iS;
        int iS2;
        int iS3;
        int iS4;
        int i10 = this.f5521a;
        TextView textView = this.f5527g;
        switch (i10) {
            case 0:
                CheckedTextView checkedTextView = (CheckedTextView) textView;
                Context context = checkedTextView.getContext();
                int[] iArr = c.a.f2364l;
                d.e eVarY = d.e.y(context, attributeSet, iArr, i9);
                r2.y0.o(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, (TypedArray) eVarY.f3640u, i9);
                try {
                    if (eVarY.v(1) && (iS2 = eVarY.s(1, 0)) != 0) {
                        try {
                            ((CheckedTextView) textView).setCheckMarkDrawable(j7.h.n(((CheckedTextView) textView).getContext(), iS2));
                        } catch (Resources.NotFoundException unused) {
                            if (eVarY.v(0)) {
                                ((CheckedTextView) textView).setCheckMarkDrawable(j7.h.n(((CheckedTextView) textView).getContext(), iS));
                            }
                        }
                        break;
                    } else if (eVarY.v(0) && (iS = eVarY.s(0, 0)) != 0) {
                        ((CheckedTextView) textView).setCheckMarkDrawable(j7.h.n(((CheckedTextView) textView).getContext(), iS));
                    }
                    if (eVarY.v(2)) {
                        ((CheckedTextView) textView).setCheckMarkTintList(eVarY.j(2));
                    }
                    if (eVarY.v(3)) {
                        ((CheckedTextView) textView).setCheckMarkTintMode(t1.c(eVarY.q(3, -1), null));
                        break;
                    }
                    return;
                } finally {
                    eVarY.z();
                }
            default:
                CompoundButton compoundButton = (CompoundButton) textView;
                Context context2 = compoundButton.getContext();
                int[] iArr2 = c.a.f2365m;
                d.e eVarY2 = d.e.y(context2, attributeSet, iArr2, i9);
                r2.y0.o(compoundButton, compoundButton.getContext(), iArr2, attributeSet, (TypedArray) eVarY2.f3640u, i9);
                try {
                    if (eVarY2.v(1) && (iS4 = eVarY2.s(1, 0)) != 0) {
                        try {
                            ((CompoundButton) textView).setButtonDrawable(j7.h.n(((CompoundButton) textView).getContext(), iS4));
                        } catch (Resources.NotFoundException unused2) {
                            if (eVarY2.v(0)) {
                                ((CompoundButton) textView).setButtonDrawable(j7.h.n(((CompoundButton) textView).getContext(), iS3));
                            }
                        }
                        break;
                    } else if (eVarY2.v(0) && (iS3 = eVarY2.s(0, 0)) != 0) {
                        ((CompoundButton) textView).setButtonDrawable(j7.h.n(((CompoundButton) textView).getContext(), iS3));
                    }
                    if (eVarY2.v(2)) {
                        v2.c.c((CompoundButton) textView, eVarY2.j(2));
                    }
                    if (eVarY2.v(3)) {
                        v2.c.d((CompoundButton) textView, t1.c(eVarY2.q(3, -1), null));
                        break;
                    }
                    return;
                } finally {
                    eVarY2.z();
                }
        }
    }
}
