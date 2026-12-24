package com.nezukosamp.launcher.ui.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.r;
import com.nezukosamp.game.R;
import i8.l;
import k3.a0;
import u6.a;

/* JADX INFO: loaded from: classes.dex */
public class ServersPageFragment extends r {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f3566m0 = 0;

    @Override // androidx.fragment.app.r
    public final View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.fragment_servers_page, viewGroup, false);
    }

    @Override // androidx.fragment.app.r
    public final void y(View view) {
        a0 a0VarI = l.i(view.findViewById(R.id.servers_nav_host_fragment));
        ((Button) view.findViewById(R.id.favorite_servers)).setOnClickListener(new a(a0VarI, 3));
        ((Button) view.findViewById(R.id.hosted_servers)).setOnClickListener(new a(a0VarI, 4));
    }
}
