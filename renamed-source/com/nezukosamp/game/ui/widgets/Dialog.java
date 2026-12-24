// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import com.nezukosamp.game.Utils;
import com.nezukosamp.game.ui.widgets.adapter.DialogAdapter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import com.nezukosamp.recovered.DialogSettingsEditorActionLambda;

/* JADX INFO: loaded from: classes.dex */
public class Dialog {
    private static final int DIALOG_BUTTON_1_ID = 1;
    private static final int DIALOG_BUTTON_2_ID = 0;
    private static final int DIALOG_STYLE_INPUT = 1;
    private static final int DIALOG_STYLE_LIST = 2;
    private static final int DIALOG_STYLE_MSGBOX = 0;
    private static final int DIALOG_STYLE_PASSWORD = 3;
    private static final int DIALOG_STYLE_TABLIST = 4;
    private static final int DIALOG_STYLE_TABLIST_HEADERS = 5;
    private Activity activity;
    private final FrameLayout dialog_button1;
    private final FrameLayout dialog_button2;
    private final EditText dialog_input;
    private final FrameLayout dialog_input_layout;
    private final ConstraintLayout dialog_layout;
    private final LinearLayout dialog_list_layout;
    private final RecyclerView dialog_list_recycler;
    private final MaterialTextView dialog_message;
    private final ConstraintLayout dialog_message_layout;
    private final MaterialTextView dialog_title;
    private final ArrayList<MaterialTextView> headersList;
    private Listener listener;
    private ArrayList<String> rowsList;
    private int dialog_id = -1;
    private int dialog_style = -1;
    private String inputString = r6."";
    private int list_item = -1;

    public interface Listener {
        void _sendDialogResponse(int i9, int i10, int i11, byte[] bArr);
    }

    public Dialog(Activity activity, Listener listener) {
        this.activity = activity;
        this.listener = listener;
        ConstraintLayout constraintLayout = (ConstraintLayout) activity.getLayoutInflater().inflate(R.layout.activity_game_dialog, (ViewGroup) null);
        this.dialog_layout = constraintLayout;
        activity.addContentView(constraintLayout, new androidx.constraintlayout.widget.ConstraintLayout_LayoutParams(-1, -1));
        this.dialog_title = (MaterialTextView) activity.findViewById(R.id.dialog_title);
        this.dialog_message = (MaterialTextView) activity.findViewById(R.id.dialog_message);
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.dialog_button1_layout);
        this.dialog_button1 = frameLayout;
        FrameLayout frameLayout2 = (FrameLayout) activity.findViewById(R.id.dialog_button2_layout);
        this.dialog_button2 = frameLayout2;
        this.dialog_input_layout = (FrameLayout) activity.findViewById(R.id.dialog_input_layout);
        this.dialog_list_layout = (LinearLayout) activity.findViewById(R.id.dialog_list_layout);
        this.dialog_message_layout = (ConstraintLayout) activity.findViewById(R.id.dialog_message_layout);
        this.dialog_input = (EditText) activity.findViewById(R.id.dialog_input);
        this.dialog_list_recycler = (RecyclerView) activity.findViewById(R.id.dialog_list_recycler);
        final int i9 = 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: com.nezukosamp.game.ui.widgets.b

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ Dialog f3520t;

            {
                this.f3520t = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = i9;
                Dialog dialog = this.f3520t;
                switch (i10) {
                    case 0:
                        dialog.lambda$new$0(view);
                        break;
                    default:
                        dialog.lambda$new$1(view);
                        break;
                }
            }
        });
        final int i10 = 1;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: com.nezukosamp.game.ui.widgets.b

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ Dialog f3520t;

            {
                this.f3520t = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                Dialog dialog = this.f3520t;
                switch (i11) {
                    case 0:
                        dialog.lambda$new$0(view);
                        break;
                    default:
                        dialog.lambda$new$1(view);
                        break;
                }
            }
        });
        this.rowsList = new ArrayList<>();
        this.headersList = new ArrayList<>();
        LinearLayout linearLayout = (LinearLayout) activity.findViewById(R.id.dialog_tablist_row);
        for (int i11 = 0; i11 < linearLayout.getChildCount(); i11++) {
            this.headersList.add((MaterialTextView) linearLayout.getChildAt(i11));
        }
        this.dialog_input.setOnEditorActionListener(new e(DIALOG_STYLE_TABLIST_HEADERS, this));
        this.dialog_input.setOnClickListener(new c(this, i9, activity));
        this.dialog_layout.setVisibility(8);
    }

    private void clearDialog() {
        this.dialog_input.setText(r6."");
        this.dialog_id = -1;
        this.dialog_style = -1;
        this.list_item = -1;
        this.rowsList.clear();
        for (int i9 = 0; i9 < this.headersList.size(); i9++) {
            this.headersList.get(i9).setVisibility(8);
        }
    }

    private static ArrayList<String> fixFields(ArrayList<String> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            int length = arrayList.get(i10).split(r6."\t").length;
            if (length > i9) {
                i9 = length;
            }
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            StringBuilder sb = new StringBuilder(arrayList.get(i11));
            for (int length2 = arrayList.get(i11).split(r6."\t").length; length2 != i9; length2++) {
                sb.append(r6."\\t ");
            }
            arrayList2.add(sb.toString());
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        sendDialogResponse(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view) {
        sendDialogResponse(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$2(TextView textView, int i9, KeyEvent keyEvent) {
        Editable text;
        if ((i9 != 6 && i9 != DIALOG_STYLE_TABLIST_HEADERS) || (text = this.dialog_input.getText()) == null) {
            return false;
        }
        this.inputString = text.toString();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(Activity activity, View view) {
        this.dialog_input.requestFocus();
        ((InputMethodManager) activity.getSystemService(r6."input_method")).showSoftInput(this.dialog_input, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$4(int i9, String str) {
        this.list_item = i9;
        this.inputString = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5() {
        sendDialogResponse(1);
    }

    private void loadTabList(String str) {
        String[] strArrSplit = standroidx.compose.foundation.BorderStrokeplit(r6."\n");
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            if (this.dialog_style == DIALOG_STYLE_TABLIST_HEADERS && i9 == 0) {
                String[] strArrSplit2 = strArrSplit[i9].split(r6."\t");
                for (int i10 = 0; i10 < strArrSplit2.length; i10++) {
                    this.headersList.get(i10).setText(Utils.transformColors(strArrSplit2[i10]));
                    this.headersList.get(i10).setVisibility(0);
                }
            } else {
                this.rowsList.add(strArrSplit[i9]);
            }
        }
    }

    public boolean isVisible() {
        ConstraintLayout constraintLayout = this.dialog_layout;
        return constraintLayout != null && constraintLayout.getVisibility() == 0;
    }

    public void onHeightChanged(int i9) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.dialog_layout.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, i9);
        this.dialog_layout.setLayoutParams(layoutParams);
    }

    public void sendDialogResponse(int i9) {
        if (!this.inputString.equals(this.dialog_input.getText().toString())) {
            this.inputString = this.dialog_input.getText().toString();
        }
        ((InputMethodManager) this.activity.getSystemService(r6."input_method")).hideSoftInputFromWindow(this.dialog_input.getWindowToken(), 0);
        try {
            this.listener._sendDialogResponse(this.dialog_id, i9, this.list_item, this.inputString.getBytes(r6."windows-1251"));
            this.dialog_layout.setVisibility(8);
        } catch (UnsupportedEncodingException e9) {
            e9.printStackTrace();
        }
        clearDialog();
    }

    public void show(int i9, int i10, String str, String str2, String str3, String str4) {
        clearDialog();
        this.dialog_id = i9;
        this.dialog_style = i10;
        if (i10 == 0) {
            this.dialog_input_layout.setVisibility(8);
            this.dialog_list_layout.setVisibility(8);
            this.dialog_message_layout.setVisibility(0);
        } else {
            if (i10 == 1 || i10 == DIALOG_STYLE_PASSWORD) {
                this.dialog_input.setInputType(i10 == DIALOG_STYLE_PASSWORD ? 129 : 1);
                this.dialog_input_layout.setVisibility(0);
                this.dialog_message_layout.setVisibility(0);
                this.dialog_list_layout.setVisibility(8);
            } else {
                this.dialog_input_layout.setVisibility(8);
                this.dialog_message_layout.setVisibility(8);
                this.dialog_list_layout.setVisibility(0);
                loadTabList(str2);
                ArrayList<String> arrayListFixFields = fixFields(this.rowsList);
                this.rowsList = arrayListFixFields;
                DialogAdapter dialogAdapter = new DialogAdapter(arrayListFixFields, this.headersList);
                dialogAdapteandroidx.compose.foundation.BorderStrokeetOnClickListener(new d(this));
                dialogAdapteandroidx.compose.foundation.BorderStrokeetOnDoubleClickListener(new d(this));
                this.dialog_list_recycleandroidx.compose.foundation.BorderStrokeetLayoutManager(new LinearLayoutManager(1));
                this.dialog_list_recycleandroidx.compose.foundation.BorderStrokeetAdapter(dialogAdapter);
                if (i10 != DIALOG_STYLE_LIST) {
                    this.dialog_list_recycler.post(new recovered.androidx.activity.RunnableMergedBanyakLibrary(18, dialogAdapter));
                }
            }
        }
        this.dialog_title.setText(Utils.transformColors(str));
        this.dialog_message.setText(Utils.transformColors(str2));
        ((MaterialTextView) this.dialog_button1.getChildAt(0)).setText(Utils.transformColors(str3));
        ((MaterialTextView) this.dialog_button2.getChildAt(0)).setText(Utils.transformColors(str4));
        if (str4.equals(r6."")) {
            this.dialog_button2.setVisibility(8);
        } else {
            this.dialog_button2.setVisibility(0);
        }
        this.dialog_layout.setVisibility(0);
    }

    public void showWithoutReset(boolean z) {
        if (this.dialog_id == -1 || this.dialog_style == -1) {
            return;
        }
        this.dialog_layout.setVisibility(z ? 0 : 8);
    }
}
