// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityGameDialogBinding {
    public final LinearLayout dialogBody;
    public final MaterialTextView dialogButton1;
    public final FrameLayout dialogButton1Layout;
    public final MaterialTextView dialogButton2;
    public final FrameLayout dialogButton2Layout;
    public final LinearLayout dialogButtons;
    public final LinearLayout dialogContainer;
    public final MaterialTextView dialogField1;
    public final MaterialTextView dialogField2;
    public final MaterialTextView dialogField3;
    public final MaterialTextView dialogField4;
    public final EditText dialogInput;
    public final FrameLayout dialogInputLayout;
    public final ConstraintLayout dialogLayout;
    public final FrameLayout dialogList;
    public final LinearLayout dialogListLayout;
    public final RecyclerView dialogListRecycler;
    public final MaterialTextView dialogMessage;
    public final ConstraintLayout dialogMessageLayout;
    public final LinearLayout dialogTablistRow;
    public final MaterialTextView dialogTitle;
    private final ConstraintLayout rootView;

    private ActivityGameDialogBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, MaterialTextView materialTextView, FrameLayout frameLayout, MaterialTextView materialTextView2, FrameLayout frameLayout2, LinearLayout linearLayout2, LinearLayout linearLayout3, MaterialTextView materialTextView3, MaterialTextView materialTextView4, MaterialTextView materialTextView5, MaterialTextView materialTextView6, EditText editText, FrameLayout frameLayout3, ConstraintLayout constraintLayout2, FrameLayout frameLayout4, LinearLayout linearLayout4, RecyclerView recyclerView, MaterialTextView materialTextView7, ConstraintLayout constraintLayout3, LinearLayout linearLayout5, MaterialTextView materialTextView8) {
        this.rootView = constraintLayout;
        this.dialogBody = linearLayout;
        this.dialogButton1 = materialTextView;
        this.dialogButton1Layout = frameLayout;
        this.dialogButton2 = materialTextView2;
        this.dialogButton2Layout = frameLayout2;
        this.dialogButtons = linearLayout2;
        this.dialogContainer = linearLayout3;
        this.dialogField1 = materialTextView3;
        this.dialogField2 = materialTextView4;
        this.dialogField3 = materialTextView5;
        this.dialogField4 = materialTextView6;
        this.dialogInput = editText;
        this.dialogInputLayout = frameLayout3;
        this.dialogLayout = constraintLayout2;
        this.dialogList = frameLayout4;
        this.dialogListLayout = linearLayout4;
        this.dialogListRecycler = recyclerView;
        this.dialogMessage = materialTextView7;
        this.dialogMessageLayout = constraintLayout3;
        this.dialogTablistRow = linearLayout5;
        this.dialogTitle = materialTextView8;
    }

    public static ActivityGameDialogBinding bind(View view) {
        int i9 = R.id.dialog_body;
        LinearLayout linearLayout = (LinearLayout) l.h(view, i9);
        if (linearLayout != null) {
            i9 = R.id.dialog_button1;
            MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
            if (materialTextView != null) {
                i9 = R.id.dialog_button1_layout;
                FrameLayout frameLayout = (FrameLayout) l.h(view, i9);
                if (frameLayout != null) {
                    i9 = R.id.dialog_button2;
                    MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
                    if (materialTextView2 != null) {
                        i9 = R.id.dialog_button2_layout;
                        FrameLayout frameLayout2 = (FrameLayout) l.h(view, i9);
                        if (frameLayout2 != null) {
                            i9 = R.id.dialog_buttons;
                            LinearLayout linearLayout2 = (LinearLayout) l.h(view, i9);
                            if (linearLayout2 != null) {
                                i9 = R.id.dialog_container;
                                LinearLayout linearLayout3 = (LinearLayout) l.h(view, i9);
                                if (linearLayout3 != null) {
                                    i9 = R.id.dialog_field1;
                                    MaterialTextView materialTextView3 = (MaterialTextView) l.h(view, i9);
                                    if (materialTextView3 != null) {
                                        i9 = R.id.dialog_field2;
                                        MaterialTextView materialTextView4 = (MaterialTextView) l.h(view, i9);
                                        if (materialTextView4 != null) {
                                            i9 = R.id.dialog_field3;
                                            MaterialTextView materialTextView5 = (MaterialTextView) l.h(view, i9);
                                            if (materialTextView5 != null) {
                                                i9 = R.id.dialog_field4;
                                                MaterialTextView materialTextView6 = (MaterialTextView) l.h(view, i9);
                                                if (materialTextView6 != null) {
                                                    i9 = R.id.dialog_input;
                                                    EditText editText = (EditText) l.h(view, i9);
                                                    if (editText != null) {
                                                        i9 = R.id.dialog_input_layout;
                                                        FrameLayout frameLayout3 = (FrameLayout) l.h(view, i9);
                                                        if (frameLayout3 != null) {
                                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                            i9 = R.id.dialog_list;
                                                            FrameLayout frameLayout4 = (FrameLayout) l.h(view, i9);
                                                            if (frameLayout4 != null) {
                                                                i9 = R.id.dialog_list_layout;
                                                                LinearLayout linearLayout4 = (LinearLayout) l.h(view, i9);
                                                                if (linearLayout4 != null) {
                                                                    i9 = R.id.dialog_list_recycler;
                                                                    RecyclerView recyclerView = (RecyclerView) l.h(view, i9);
                                                                    if (recyclerView != null) {
                                                                        i9 = R.id.dialog_message;
                                                                        MaterialTextView materialTextView7 = (MaterialTextView) l.h(view, i9);
                                                                        if (materialTextView7 != null) {
                                                                            i9 = R.id.dialog_message_layout;
                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) l.h(view, i9);
                                                                            if (constraintLayout2 != null) {
                                                                                i9 = R.id.dialog_tablist_row;
                                                                                LinearLayout linearLayout5 = (LinearLayout) l.h(view, i9);
                                                                                if (linearLayout5 != null) {
                                                                                    i9 = R.id.dialog_title;
                                                                                    MaterialTextView materialTextView8 = (MaterialTextView) l.h(view, i9);
                                                                                    if (materialTextView8 != null) {
                                                                                        return new ActivityGameDialogBinding(constraintLayout, linearLayout, materialTextView, frameLayout, materialTextView2, frameLayout2, linearLayout2, linearLayout3, materialTextView3, materialTextView4, materialTextView5, materialTextView6, editText, frameLayout3, constraintLayout, frameLayout4, linearLayout4, recyclerView, materialTextView7, constraintLayout2, linearLayout5, materialTextView8);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static ActivityGameDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGameDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_game_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
