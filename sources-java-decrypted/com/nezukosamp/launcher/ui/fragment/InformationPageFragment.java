package com.nezukosamp.launcher.ui.fragment;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import com.google.android.material.button.MaterialButton;
import com.nezukosamp.game.R;
import com.nezukosamp.launcher.ui.fragment.InformationPageFragment;

/* JADX INFO: loaded from: classes.dex */
public class InformationPageFragment extends r {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f3565m0 = 0;

    @Override // androidx.fragment.app.r
    public final View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        final int i9 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_information_page, viewGroup, false);
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.discord_button);
        MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.web_button);
        materialButton.setOnClickListener(new View.OnClickListener(this) { // from class: w6.b

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ InformationPageFragment f10431t;

            {
                this.f10431t = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = i9;
                InformationPageFragment informationPageFragment = this.f10431t;
                switch (i10) {
                    case 0:
                        int i11 = InformationPageFragment.f3565m0;
                        informationPageFragment.getClass();
                        Intent intent = new Intent(r6."android.intent.action.VIEW");
                        intent.setData(Uri.parse(x6.e.f10630g));
                        informationPageFragment.H(intent);
                        break;
                    default:
                        int i12 = InformationPageFragment.f3565m0;
                        informationPageFragment.getClass();
                        Intent intent2 = new Intent(r6."android.intent.action.VIEW");
                        intent2.setData(Uri.parse(x6.e.f10628e));
                        informationPageFragment.H(intent2);
                        break;
                }
            }
        });
        final int i10 = 1;
        materialButton2.setOnClickListener(new View.OnClickListener(this) { // from class: w6.b

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ InformationPageFragment f10431t;

            {
                this.f10431t = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                InformationPageFragment informationPageFragment = this.f10431t;
                switch (i11) {
                    case 0:
                        int i12 = InformationPageFragment.f3565m0;
                        informationPageFragment.getClass();
                        Intent intent = new Intent(r6."android.intent.action.VIEW");
                        intent.setData(Uri.parse(x6.e.f10630g));
                        informationPageFragment.H(intent);
                        break;
                    default:
                        int i13 = InformationPageFragment.f3565m0;
                        informationPageFragment.getClass();
                        Intent intent2 = new Intent(r6."android.intent.action.VIEW");
                        intent2.setData(Uri.parse(x6.e.f10628e));
                        informationPageFragment.H(intent2);
                        break;
                }
            }
        });
        return viewInflate;
    }
}
