// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.text.SpannableString;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView_Adapter;
import recovered.androidx.recyclerview.widget.RecyclerViewViewHolder;
import recovered.androidx.recyclerview.widget.RecyclerViewLayoutManager;
import com.nezukosamp.game.R;
import com.nezukosamp.game.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Chat {
    private final Activity activity;
    private final ChatAdapter chatAdapter;
    private final RelativeLayout chatLayout;
    private Listener listener;
    private final List<SpannableString> messageList;
    private final RecyclerView recyclerView;
    private boolean visible = false;

    public static class ChatAdapter extends g0 {
        private List<SpannableString> messageList;

        public static class MessageViewHolder extends h1 {
            private TextView messageTextView;

            public MessageViewHolder(View view) {
                super(view);
                this.messageTextView = (TextView) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.id.textview_message);
            }

            public void bind(SpannableString spannableString) {
                this.messageTextView.setText(Utils.transformColors(spannableString.toString()));
            }
        }

        public ChatAdapter(List<SpannableString> list) {
            this.messageList = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView_Adapter
        public int getItemCount() {
            return this.messageList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView_Adapter
        public void onBindViewHolder(MessageViewHolder messageViewHolder, int i9) {
            messageViewHolder.bind(this.messageList.get(i9));
        }

        @Override // androidx.recyclerview.widget.RecyclerView_Adapter
        public MessageViewHolder onCreateViewHolder(ViewGroup viewGroup, int i9) {
            return new MessageViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_chat_item, viewGroup, false));
        }
    }

    public interface Listener {
        void _chatSend(String str);

        void chatShowKeyboard(boolean z);
    }

    public Chat(Activity activity, Listener listener) {
        this.activity = activity;
        this.listener = listener;
        ArrayList arrayList = new ArrayList();
        this.messageList = arrayList;
        ChatAdapter chatAdapter = new ChatAdapter(arrayList);
        this.chatAdapter = chatAdapter;
        RelativeLayout relativeLayout = (RelativeLayout) activity.getLayoutInflater().inflate(R.layout.activity_game_chat, (ViewGroup) null);
        this.chatLayout = relativeLayout;
        activity.addContentView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        ((LinearLayout) relativeLayout.findViewById(R.id.chat)).setOnClickListener(new v5.b(4, listener));
        RecyclerView recyclerView = (RecyclerView) relativeLayout.findViewById(R.id.recyclerview_chat);
        this.recyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        recyclerView.setAdapter(chatAdapter);
        relativeLayout.setVisibility(8);
    }

    public void addMessage(SpannableString spannableString) {
        this.messageList.add(spannableString);
        this.chatAdapter.notifyItemInserted(this.messageList.size() - 1);
        RecyclerView recyclerView = this.recyclerView;
        int size = this.messageList.size() - 1;
        if (recyclerView.N) {
            return;
        }
        r0 r0Var = recyclerView.E;
        if (r0Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            r0Var.u0(recyclerView, size);
        }
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void onSend(String str) {
        if (str.isEmpty()) {
            return;
        }
        this.listener._chatSend(str);
        this.listener.chatShowKeyboard(false);
    }

    public void show() {
        this.chatLayout.setVisibility(0);
    }
}
