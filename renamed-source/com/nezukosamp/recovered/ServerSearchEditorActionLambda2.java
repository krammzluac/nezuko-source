// [reconstructed] Original obfuscated name: w6.a
// [reconstructed] Recovered name: com.nezukosamp.recovered.ServerSearchEditorActionLambda2 (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: dipasang `setOnEditorActionListener(new a(this, editText, 0/1))` di Favorite/Hosted
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

import android.text.Editable;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputEditText;
import com.nezukosamp.launcher.ui.fragment.FavoriteServersFragment;
import com.nezukosamp.launcher.ui.fragment.HostedServersFragment;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ServerSearchEditorActionLambda2 implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f10428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f10429c;

    public /* synthetic */ ServerSearchEditorActionLambda2(r rVar, TextInputEditText textInputEditText, int i9) {
        this.f10427a = i9;
        this.f10429c = rVar;
        this.f10428b = textInputEditText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i9, KeyEvent keyEvent) {
        int i10 = this.f10427a;
        TextInputEditText textInputEditText = this.f10428b;
        r rVar = this.f10429c;
        switch (i10) {
            case 0:
                FavoriteServersFragment favoriteServersFragment = (FavoriteServersFragment) rVar;
                int i11 = FavoriteServersFragment.f3557p0;
                favoriteServersFragment.getClass();
                if (i9 != 3) {
                    return false;
                }
                Editable text = textInputEditText.getText();
                Objects.requireNonNull(text);
                String string = text.toString();
                ArrayList arrayList = new ArrayList();
                if (string.isEmpty()) {
                    arrayList.addAll(favoriteServersFragment.f3559n0);
                } else {
                    String lowerCase = string.toLowerCase();
                    for (x6.c cVar : favoriteServersFragment.f3559n0) {
                        if (cVar.f10612b.toLowerCase().contains(lowerCase) || cVar.f10611a.toLowerCase().contains(lowerCase)) {
                            arrayList.add(cVar);
                        }
                    }
                }
                com.nezukosamp.recovered.ServerListAdapter gVar = favoriteServersFragment.f3558m0;
                gVar.f9284t = arrayList;
                gVar.notifyDataSetChanged();
                return true;
            default:
                HostedServersFragment hostedServersFragment = (HostedServersFragment) rVar;
                int i12 = HostedServersFragment.f3561p0;
                hostedServersFragment.getClass();
                if (i9 != 3) {
                    return false;
                }
                Editable text2 = textInputEditText.getText();
                Objects.requireNonNull(text2);
                String string2 = text2.toString();
                ArrayList arrayList2 = new ArrayList();
                if (string2.isEmpty()) {
                    arrayList2.addAll(hostedServersFragment.f3563n0);
                } else {
                    String lowerCase2 = string2.toLowerCase();
                    for (x6.c cVar2 : hostedServersFragment.f3563n0) {
                        if (cVar2.f10612b.toLowerCase().contains(lowerCase2) || cVar2.f10611a.toLowerCase().contains(lowerCase2)) {
                            arrayList2.add(cVar2);
                        }
                    }
                }
                com.nezukosamp.recovered.ServerListAdapter gVar2 = hostedServersFragment.f3562m0;
                gVar2.f9284t = arrayList2;
                gVar2.notifyDataSetChanged();
                return true;
        }
    }
}
