// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView_Adapter;
import recovered.androidx.recyclerview.widget.RecyclerViewViewHolder;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.imageview.ShapeableImageView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import com.nezukosamp.game.Utils;
import com.nezukosamp.game.ui.widgets.WidgetClickLambda;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class DialogAdapter extends g0 {
    private final ArrayList<MaterialTextView> fieldHeaders;
    private final ArrayList<String> fieldTexts;
    private OnClickListener onClickListener;
    private OnDoubleClickListener onDoubleClickListener;
    private View selectedView;
    private int selectedPosition = 0;
    private final ArrayList<ArrayList<MaterialTextView>> fields = new ArrayList<>();

    public interface OnClickListener {
        void onClick(int i9, String str);
    }

    public interface OnDoubleClickListener {
        void onDoubleClick();
    }

    public static class ViewHolder extends h1 {
        public ShapeableImageView fieldBg;
        public ArrayList<MaterialTextView> fields;
        private final View view;

        public ViewHolder(View view) {
            super(view);
            this.fields = new ArrayList<>();
            this.view = view;
            this.fieldBg = (ShapeableImageView) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.id.dialog_item_bg);
            ConstraintLayout constraintLayout = (ConstraintLayout) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.id.dialog_item);
            for (int i9 = 1; i9 < constraintLayout.getChildCount(); i9++) {
                MaterialTextView materialTextView = (MaterialTextView) constraintLayout.getChildAt(i9);
                materialTextView.setVisibility(8);
                this.fields.add(materialTextView);
            }
        }

        public View getView() {
            return this.view;
        }
    }

    public DialogAdapter(ArrayList<String> arrayList, ArrayList<MaterialTextView> arrayList2) {
        this.fieldTexts = arrayList;
        this.fieldHeaders = arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(ViewHolder viewHolder, View view) {
        if (this.selectedPosition == viewHolder.getAdapterPosition()) {
            OnDoubleClickListener onDoubleClickListener = this.onDoubleClickListener;
            if (onDoubleClickListener != null) {
                onDoubleClickListener.onDoubleClick();
                return;
            }
            return;
        }
        View view2 = this.selectedView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.selectedPosition = viewHolder.getAdapterPosition();
        ShapeableImageView shapeableImageView = viewHolder.fieldBg;
        this.selectedView = shapeableImageView;
        shapeableImageView.setVisibility(0);
        this.onClickListener.onClick(viewHolder.getAdapterPosition(), viewHolder.fields.get(0).getText().toString());
    }

    public ArrayList<ArrayList<MaterialTextView>> getFields() {
        return this.fields;
    }

    @Override // androidx.recyclerview.widget.RecyclerView_Adapter
    public int getItemCount() {
        return this.fieldTexts.size();
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setOnDoubleClickListener(OnDoubleClickListener onDoubleClickListener) {
        this.onDoubleClickListener = onDoubleClickListener;
    }

    public void updateSizes() {
        int[] iArr = new int[4];
        for (int i9 = 0; i9 < this.fields.size(); i9++) {
            for (int i10 = 0; i10 < this.fields.get(i9).size(); i10++) {
                int width = this.fields.get(i9).get(i10).getWidth();
                if (iArr[i10] < width) {
                    iArr[i10] = width;
                }
            }
        }
        for (int i11 = 0; i11 < 4; i11++) {
            int width2 = this.fieldHeaders.get(i11).getWidth();
            Log.i(r6."DIALOG", iArr[i11] + r6."\t" + ((Object) this.fieldHeaders.get(i11).getText()) + r6." " + width2);
            if (iArr[i11] < width2) {
                iArr[i11] = width2;
            }
        }
        for (int i12 = 0; i12 < this.fields.size(); i12++) {
            for (int i13 = 0; i13 < this.fields.get(i12).size(); i13++) {
                this.fields.get(i12).get(i13).setWidth(iArr[i13]);
            }
        }
        for (int i14 = 0; i14 < this.fieldHeaders.size(); i14++) {
            this.fieldHeaders.get(i14).setWidth(iArr[i14]);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView_Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i9) {
        String[] strArrSplit = this.fieldTexts.get(i9).split(r6."\t");
        ArrayList<MaterialTextView> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            MaterialTextView materialTextView = viewHolder.fields.get(i10);
            materialTextView.setText(Utils.transformColors(strArrSplit[i10].replace(r6."\\t", r6."")));
            materialTextView.setVisibility(0);
            arrayList.add(materialTextView);
        }
        this.fields.add(arrayList);
        if (this.selectedPosition == i9) {
            ShapeableImageView shapeableImageView = viewHolder.fieldBg;
            this.selectedView = shapeableImageView;
            shapeableImageView.setVisibility(0);
            this.onClickListener.onClick(i9, viewHolder.fields.get(0).getText().toString());
        } else {
            viewHolder.fieldBg.setVisibility(8);
        }
        viewHolder.getView().setOnClickListener(new c(this, 1, viewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView_Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i9) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_dialog_item, viewGroup, false));
    }
}
