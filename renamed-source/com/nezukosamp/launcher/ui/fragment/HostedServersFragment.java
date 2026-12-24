// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.launcher.ui.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputEditText;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import com.nezukosamp.recovered.ServerListAdapter;
import com.nezukosamp.recovered.ServerSearchEditorActionLambda2;

/* JADX INFO: loaded from: classes.dex */
public class HostedServersFragment extends r {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ int f3561p0 = 0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public g f3562m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ArrayList f3563n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public SwipeRefreshLayout f3564o0;

    @Override // androidx.fragment.app.Fragment
    public final View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_hosted_servers, viewGroup, false);
        this.f3563n0 = new ArrayList();
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.servers_list);
        viewInflate.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        Context context = recyclerView.getContext();
        viewInflate.getContext();
        recyclerView.g(new l(context, new LinearLayoutManager(1).f1622p));
        g gVar = new g(c(), this.f3563n0, true);
        this.f3562m0 = gVar;
        recyclerView.setAdapter(gVar);
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(R.id.search_edit_text);
        textInputEditText.setOnEditorActionListener(new a(this, textInputEditText, 1));
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) viewInflate.findViewById(R.id.refresh);
        this.f3564o0 = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(new recovered.f6.MergedInputConnectionCompatRefresh(4, this));
        this.f3564o0.setRefreshing(true);
        this.f3562m0.b();
        this.f3564o0.setRefreshing(false);
        return viewInflate;
    }
}
