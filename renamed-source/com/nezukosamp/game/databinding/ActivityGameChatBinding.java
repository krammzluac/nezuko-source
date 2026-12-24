// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityGameChatBinding {
    public final LinearLayout chat;
    public final RelativeLayout chatLayout;
    public final RecyclerView recyclerviewChat;
    private final RelativeLayout rootView;

    private ActivityGameChatBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, RelativeLayout relativeLayout2, RecyclerView recyclerView) {
        this.rootView = relativeLayout;
        this.chat = linearLayout;
        this.chatLayout = relativeLayout2;
        this.recyclerviewChat = recyclerView;
    }

    public static ActivityGameChatBinding bind(View view) {
        int i9 = R.id.chat;
        LinearLayout linearLayout = (LinearLayout) l.h(view, i9);
        if (linearLayout != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            int i10 = R.id.recyclerview_chat;
            RecyclerView recyclerView = (RecyclerView) l.h(view, i10);
            if (recyclerView != null) {
                return new ActivityGameChatBinding(relativeLayout, linearLayout, relativeLayout, recyclerView);
            }
            i9 = i10;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static ActivityGameChatBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGameChatBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_game_chat, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
