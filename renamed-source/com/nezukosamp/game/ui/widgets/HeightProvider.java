// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import recovered.q1.RunnableMerged;

/* JADX INFO: loaded from: classes.dex */
public class HeightProvider extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    private int heightMaxHorizontal;
    private int heightMaxVertical;
    private Listener listener;
    private Activity mActivity;
    private View rootView;

    public interface Listener {
        void onHeightChanged(int i9, int i10);
    }

    public HeightProvider(Activity activity) {
        super(activity);
        this.mActivity = activity;
        View view = new View(activity);
        this.rootView = view;
        setContentView(view);
        this.rootView.getViewTreeObserver().addOnGlobalLayoutListener(this);
        setBackgroundDrawable(new ColorDrawable(0));
        setWidth(0);
        setHeight(-1);
        setSoftInputMode(16);
        setInputMethodMode(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(View view) {
        showAtLocation(view, 0, 0, 0);
    }

    public HeightProvider init(View view) {
        if (!isShowing()) {
            view.post(new j(this, 10, view));
        }
        return this;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i9;
        Rect rect = new Rect();
        this.rootView.getWindowVisibleDisplayFrame(rect);
        int i10 = rect.bottom;
        if (i10 > rect.right) {
            if (i10 > this.heightMaxVertical) {
                this.heightMaxVertical = i10;
            }
            i9 = this.heightMaxVertical;
        } else {
            if (i10 > this.heightMaxHorizontal) {
                this.heightMaxHorizontal = i10;
            }
            i9 = this.heightMaxHorizontal;
        }
        int i11 = i9 - i10;
        Listener listener = this.listener;
        if (listener != null) {
            listener.onHeightChanged(this.mActivity.getResources().getConfiguration().orientation, i11);
        }
    }

    public HeightProvider setHeightListener(Listener listener) {
        this.listener = listener;
        return this;
    }
}
