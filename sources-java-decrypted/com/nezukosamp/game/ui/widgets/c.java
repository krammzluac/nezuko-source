package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.p0;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.nezukosamp.game.R;
import com.nezukosamp.game.ui.widgets.adapter.DialogAdapter;
import com.nezukosamp.launcher.ui.fragment.FavoriteServersFragment;
import d.i;
import d.m;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3521s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f3522t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f3523u;

    public /* synthetic */ c(Object obj, int i9, Object obj2) {
        this.f3521s = i9;
        this.f3522t = obj;
        this.f3523u = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i9 = this.f3521s;
        Object obj = this.f3523u;
        Object obj2 = this.f3522t;
        switch (i9) {
            case 0:
                ((Dialog) obj2).lambda$new$3((Activity) obj, view);
                break;
            case 1:
                ((DialogAdapter) obj2).lambda$onBindViewHolder$0((DialogAdapter.ViewHolder) obj, view);
                break;
            default:
                FavoriteServersFragment favoriteServersFragment = (FavoriteServersFragment) obj2;
                int i10 = FavoriteServersFragment.f3557p0;
                favoriteServersFragment.getClass();
                View viewInflate = ((LayoutInflater) obj).inflate(R.layout.layout_server_add, (ViewGroup) null);
                p0 p0Var = new p0(favoriteServersFragment.B());
                ((i) p0Var.f1840t).f3679o = viewInflate;
                m mVarA = p0Var.a();
                TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(R.id.address_input_text);
                MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.add_server);
                textInputEditText.setOnEditorActionListener(new v6.b(2));
                materialButton.setOnClickListener(new com.nezukosamp.game.ui.widgets.adapter.a(favoriteServersFragment, textInputEditText, mVarA, 1));
                mVarA.show();
                break;
        }
    }
}
