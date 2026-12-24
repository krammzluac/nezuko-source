// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.imageview.ShapeableImageView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutDialogItemBinding {
    public final ConstraintLayout dialogItem;
    public final ShapeableImageView dialogItemBg;
    public final MaterialTextView dialogItemField1;
    public final MaterialTextView dialogItemField2;
    public final MaterialTextView dialogItemField3;
    public final MaterialTextView dialogItemField4;
    private final ConstraintLayout rootView;

    private LayoutDialogItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ShapeableImageView shapeableImageView, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4) {
        this.rootView = constraintLayout;
        this.dialogItem = constraintLayout2;
        this.dialogItemBg = shapeableImageView;
        this.dialogItemField1 = materialTextView;
        this.dialogItemField2 = materialTextView2;
        this.dialogItemField3 = materialTextView3;
        this.dialogItemField4 = materialTextView4;
    }

    public static LayoutDialogItemBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i9 = R.id.dialog_item_bg;
        ShapeableImageView shapeableImageView = (ShapeableImageView) l.h(view, i9);
        if (shapeableImageView != null) {
            i9 = R.id.dialog_item_field1;
            MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
            if (materialTextView != null) {
                i9 = R.id.dialog_item_field2;
                MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
                if (materialTextView2 != null) {
                    i9 = R.id.dialog_item_field3;
                    MaterialTextView materialTextView3 = (MaterialTextView) l.h(view, i9);
                    if (materialTextView3 != null) {
                        i9 = R.id.dialog_item_field4;
                        MaterialTextView materialTextView4 = (MaterialTextView) l.h(view, i9);
                        if (materialTextView4 != null) {
                            return new LayoutDialogItemBinding(constraintLayout, constraintLayout, shapeableImageView, materialTextView, materialTextView2, materialTextView3, materialTextView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static LayoutDialogItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDialogItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dialog_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
