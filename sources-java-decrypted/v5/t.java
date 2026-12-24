package v5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class t extends ArrayAdapter {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f9240s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f9241t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ MaterialAutoCompleteTextView f9242u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(MaterialAutoCompleteTextView materialAutoCompleteTextView, Context context, int i9, String[] strArr) {
        super(context, i9, strArr);
        this.f9242u = materialAutoCompleteTextView;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f9242u;
        ColorStateList colorStateList2 = materialAutoCompleteTextView.C;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f9241t = colorStateList;
        if (materialAutoCompleteTextView.B != 0 && materialAutoCompleteTextView.C != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{k2.a.c(materialAutoCompleteTextView.C.getColorForState(iArr3, 0), materialAutoCompleteTextView.B), k2.a.c(materialAutoCompleteTextView.C.getColorForState(iArr2, 0), materialAutoCompleteTextView.B), materialAutoCompleteTextView.B});
        }
        this.f9240s = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i9, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f9242u;
            Drawable rippleDrawable = null;
            if (materialAutoCompleteTextView.getText().toString().contentEquals(textView.getText()) && materialAutoCompleteTextView.B != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(materialAutoCompleteTextView.B);
                if (this.f9241t != null) {
                    l2.b.h(colorDrawable, this.f9240s);
                    rippleDrawable = new RippleDrawable(this.f9241t, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = y0.f7923a;
            h0.q(textView, rippleDrawable);
        }
        return view2;
    }
}
