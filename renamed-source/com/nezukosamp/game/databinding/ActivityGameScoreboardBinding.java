// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityGameScoreboardBinding {
    private final ConstraintLayout rootView;
    public final LinearLayout scoreboardColumns;
    public final ConstraintLayout scoreboardContainer;
    public final ConstraintLayout scoreboardHeader;
    public final ConstraintLayout scoreboardLayout;
    public final MaterialTextView scoreboardPlayers;
    public final RecyclerView scoreboardPlayersList;
    public final MaterialTextView scoreboardServer;

    private ActivityGameScoreboardBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, MaterialTextView materialTextView, RecyclerView recyclerView, MaterialTextView materialTextView2) {
        this.rootView = constraintLayout;
        this.scoreboardColumns = linearLayout;
        this.scoreboardContainer = constraintLayout2;
        this.scoreboardHeader = constraintLayout3;
        this.scoreboardLayout = constraintLayout4;
        this.scoreboardPlayers = materialTextView;
        this.scoreboardPlayersList = recyclerView;
        this.scoreboardServer = materialTextView2;
    }

    public static ActivityGameScoreboardBinding bind(View view) {
        int i9 = R.id.scoreboard_columns;
        LinearLayout linearLayout = (LinearLayout) l.h(view, i9);
        if (linearLayout != null) {
            i9 = R.id.scoreboard_container;
            ConstraintLayout constraintLayout = (ConstraintLayout) l.h(view, i9);
            if (constraintLayout != null) {
                i9 = R.id.scoreboard_header;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) l.h(view, i9);
                if (constraintLayout2 != null) {
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) view;
                    i9 = R.id.scoreboard_players;
                    MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
                    if (materialTextView != null) {
                        i9 = R.id.scoreboard_players_list;
                        RecyclerView recyclerView = (RecyclerView) l.h(view, i9);
                        if (recyclerView != null) {
                            i9 = R.id.scoreboard_server;
                            MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
                            if (materialTextView2 != null) {
                                return new ActivityGameScoreboardBinding(constraintLayout3, linearLayout, constraintLayout, constraintLayout2, constraintLayout3, materialTextView, recyclerView, materialTextView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static ActivityGameScoreboardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGameScoreboardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_game_scoreboard, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
