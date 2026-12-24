// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.util.Log;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import com.nezukosamp.game.ui.widgets.Scoreboard;
import com.nezukosamp.game.ui.widgets.adapter.ScoreboardAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Scoreboard {
    private Activity activity;
    private Listener listener;
    private final List<ScoreboardAdapter.PlayerData> playerData;
    public ScoreboardAdapter scoreboardAdapter;
    private final ConstraintLayout scoreboard_layout;
    private final MaterialTextView scoreboard_players;
    private final RecyclerView scoreboard_players_list;
    private final MaterialTextView scoreboard_server;

    public interface DoubleClickListener {
        void onDoubleClick(int i9);
    }

    public interface Listener {
        void _sendScoreboardClick(int i9);
    }

    public Scoreboard(Activity activity, final Listener listener) {
        this.activity = activity;
        this.listener = listener;
        ConstraintLayout constraintLayout = (ConstraintLayout) activity.getLayoutInflater().inflate(R.layout.activity_game_scoreboard, (ViewGroup) null);
        this.scoreboard_layout = constraintLayout;
        activity.addContentView(constraintLayout, new androidx.constraintlayout.widget.ConstraintLayout_LayoutParams(-1, -1));
        this.scoreboard_server = (MaterialTextView) activity.findViewById(R.id.scoreboard_server);
        this.scoreboard_players = (MaterialTextView) activity.findViewById(R.id.scoreboard_players);
        RecyclerView recyclerView = (RecyclerView) activity.findViewById(R.id.scoreboard_players_list);
        this.scoreboard_players_list = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        ArrayList arrayList = new ArrayList();
        this.playerData = arrayList;
        ScoreboardAdapter scoreboardAdapter = new ScoreboardAdapter(arrayList);
        this.scoreboardAdapter = scoreboardAdapter;
        scoreboardAdapteandroidx.compose.foundation.BorderStrokeetOnDoubleClickListener(new DoubleClickListener() { // from class: o3.a
            @Override // com.nezukosamp.game.ui.widgets.Scoreboard.DoubleClickListener
            public final void onDoubleClick(int i9) {
                ((Scoreboard) this).lambda$new$0((Scoreboard.Listener) listener, i9);
            }
        });
        recyclerView.setAdapter(this.scoreboardAdapter);
        show(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Listener listener, int i9) {
        int id;
        if (i9 < 0 || i9 >= this.playerData.size()) {
            Log.e(r6."Scoreboard", r6."Invalid index: " + i9);
            id = -1;
        } else {
            id = this.playerData.get(i9).getId();
        }
        listener._sendScoreboardClick(id);
    }

    public void addPlayer(int i9, String str, int i10, int i11, String str2) {
        this.playerData.add(new ScoreboardAdapter.PlayerData(i9, str, i10, i11, str2));
        this.scoreboardAdapter.notifyItemInserted(this.playerData.size() - 1);
    }

    public void clearStats() {
        this.scoreboard_serveandroidx.compose.foundation.BorderStrokeetText(r6."SA-MP Mobile");
        this.scoreboard_players.setText(r6."Players: 1000");
        this.playerData.clear();
        this.scoreboardAdapter.notifyDataSetChanged();
    }

    public void setStats(String str, int i9) {
        this.scoreboard_serveandroidx.compose.foundation.BorderStrokeetText(str);
        this.scoreboard_players.setText(r6."Players: " + i9);
    }

    public void show(boolean z) {
        if (!z) {
            clearStats();
        }
        this.scoreboard_layout.setVisibility(z ? 0 : 8);
    }
}
