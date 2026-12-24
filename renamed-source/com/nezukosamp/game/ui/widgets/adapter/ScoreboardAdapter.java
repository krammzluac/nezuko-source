// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.recyclerview.widget.RecyclerView_Adapter;
import recovered.androidx.recyclerview.widget.RecyclerViewViewHolder;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.imageview.ShapeableImageView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import com.nezukosamp.game.ui.widgets.Scoreboard;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScoreboardAdapter extends g0 implements Filterable {
    private Scoreboard.DoubleClickListener onDoubleClickListener;
    public List<PlayerData> playerData;
    public List<PlayerData> playerDataCopy;
    private int selectedPosition = 0;
    private View selectedView;

    public static class PlayerData {
        String color;
        private int id;
        private String name;
        private int ping;
        private int score;

        public PlayerData(int i9, String str, int i10, int i11, String str2) {
            this.id = i9;
            this.name = str;
            this.score = i10;
            this.ping = i11;
            this.color = str2;
        }

        public String getColor() {
            return this.color;
        }

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public int getPing() {
            return this.ping;
        }

        public int getScore() {
            return this.score;
        }
    }

    public static class ViewHolder extends h1 {
        public ShapeableImageView background;
        public MaterialTextView id;
        public MaterialTextView name;
        public MaterialTextView ping;
        public MaterialTextView score;
        private final View view;

        public ViewHolder(View view) {
            super(view);
            this.view = view;
            this.background = (ShapeableImageView) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.id.row_bg);
            this.id = (MaterialTextView) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.iandroidx.appcompat.app.AppCompatActivitylayer_id);
            this.name = (MaterialTextView) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.iandroidx.appcompat.app.AppCompatActivitylayer_name);
            this.score = (MaterialTextView) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.iandroidx.appcompat.app.AppCompatActivitylayer_score);
            this.ping = (MaterialTextView) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.iandroidx.appcompat.app.AppCompatActivitylayer_ping);
        }

        public View getView() {
            return this.view;
        }
    }

    public ScoreboardAdapter(List<PlayerData> list) {
        this.playerData = list;
        this.playerDataCopy = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(ViewHolder viewHolder, PlayerData playerData, View view) {
        if (viewHolder.getAdapterPosition() == this.selectedPosition) {
            Scoreboard.DoubleClickListener doubleClickListener = this.onDoubleClickListener;
            if (doubleClickListener != null) {
                doubleClickListener.onDoubleClick(playerData.getId());
                return;
            }
            return;
        }
        View view2 = this.selectedView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.selectedPosition = viewHolder.getAdapterPosition();
        ShapeableImageView shapeableImageView = viewHolder.background;
        this.selectedView = shapeableImageView;
        shapeableImageView.setVisibility(0);
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return new Filter() { // from class: com.nezukosamp.game.ui.widgets.adapter.ScoreboardAdapter.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List<com.nezukosamp.game.ui.widgets.adapter.ScoreboardAdapter$PlayerData>] */
            @Override // android.widget.Filter
            public Filter.FilterResults performFiltering(CharSequence charSequence) {
                String string = charSequence.toString();
                Object arrayList = new ArrayList();
                if (string.isEmpty()) {
                    arrayList = ScoreboardAdapter.this.playerDataCopy;
                } else {
                    for (PlayerData playerData : ScoreboardAdapter.this.playerDataCopy) {
                        if (playerData.getName().toLowerCase().contains(string.toLowerCase())) {
                            arrayList.add(playerData);
                        }
                    }
                }
                Filter.FilterResults filterResults = new Filter.FilterResults();
                filterResults.values = arrayList;
                return filterResults;
            }

            @Override // android.widget.Filter
            public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                ScoreboardAdapter scoreboardAdapter = ScoreboardAdapter.this;
                scoreboardAdapter.playerData = (List) filterResults.values;
                scoreboardAdapter.notifyDataSetChanged();
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView_Adapter
    public int getItemCount() {
        return this.playerData.size();
    }

    public void setOnDoubleClickListener(Scoreboard.DoubleClickListener doubleClickListener) {
        this.onDoubleClickListener = doubleClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView_Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i9) {
        PlayerData playerData = this.playerData.get(viewHolder.getAdapterPosition());
        viewHolder.id.setTextColor(Color.parseColor(playerData.getColor()));
        viewHolder.name.setTextColor(Color.parseColor(playerData.getColor()));
        viewHoldeandroidx.compose.foundation.BorderStrokecore.setTextColor(Color.parseColor(playerData.getColor()));
        viewHolder.ping.setTextColor(Color.parseColor(playerData.getColor()));
        viewHolder.id.setText(String.valueOf(playerData.getId()));
        viewHolder.name.setText(playerData.getName());
        viewHoldeandroidx.compose.foundation.BorderStrokecore.setText(String.valueOf(playerData.getScore()));
        viewHolder.ping.setText(String.valueOf(playerData.getPing()));
        int i10 = 0;
        if (this.selectedPosition == viewHolder.getAdapterPosition()) {
            ShapeableImageView shapeableImageView = viewHolder.background;
            this.selectedView = shapeableImageView;
            shapeableImageView.setVisibility(0);
        } else {
            viewHolder.background.setVisibility(8);
        }
        viewHolder.getView().setOnClickListener(new a(this, viewHolder, playerData, i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView_Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i9) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_scoreboard_item, viewGroup, false));
    }
}
