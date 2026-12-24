package w6;

import android.content.SharedPreferences;
import android.view.KeyEvent;
import android.widget.TextView;
import com.nezukosamp.game.ui.widgets.Dialog;
import com.nezukosamp.launcher.ui.fragment.SettingsPageFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10437b;

    public /* synthetic */ e(int i9, Object obj) {
        this.f10436a = i9;
        this.f10437b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i9, KeyEvent keyEvent) {
        int i10 = this.f10436a;
        Object obj = this.f10437b;
        switch (i10) {
            case 0:
                SettingsPageFragment settingsPageFragment = (SettingsPageFragment) obj;
                int i11 = SettingsPageFragment.K0;
                settingsPageFragment.getClass();
                if (i9 != 6 && i9 != 5) {
                    return false;
                }
                settingsPageFragment.E0.setText(textView.getText().toString());
                SharedPreferences.Editor editorEdit = settingsPageFragment.J0.edit();
                editorEdit.putFloat(r6."font_size", textView.getText().toString().equals(r6."") ? 16.0f : Float.parseFloat(textView.getText().toString()));
                editorEdit.apply();
                x6.e.j(settingsPageFragment.e());
                return true;
            case 1:
                SettingsPageFragment settingsPageFragment2 = (SettingsPageFragment) obj;
                int i12 = SettingsPageFragment.K0;
                settingsPageFragment2.getClass();
                if (i9 != 6 && i9 != 5) {
                    return false;
                }
                settingsPageFragment2.F0.setText(textView.getText().toString());
                int i13 = Integer.parseInt(textView.getText().toString().equals(r6."") ? r6."100" : textView.getText().toString());
                SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                editorEdit2.putInt(r6."chat_posx", i13);
                editorEdit2.apply();
                x6.e.k(r6."chat_posx", i13);
                x6.e.j(settingsPageFragment2.e());
                return true;
            case 2:
                SettingsPageFragment settingsPageFragment3 = (SettingsPageFragment) obj;
                int i14 = SettingsPageFragment.K0;
                settingsPageFragment3.getClass();
                if (i9 != 6 && i9 != 5) {
                    return false;
                }
                settingsPageFragment3.G0.setText(textView.getText().toString());
                int i15 = Integer.parseInt(textView.getText().toString().equals(r6."") ? r6."10" : textView.getText().toString());
                SharedPreferences.Editor editorEdit3 = settingsPageFragment3.J0.edit();
                editorEdit3.putInt(r6."chat_posy", i15);
                editorEdit3.apply();
                x6.e.k(r6."chat_posy", i15);
                x6.e.j(settingsPageFragment3.e());
                return true;
            case 3:
                SettingsPageFragment settingsPageFragment4 = (SettingsPageFragment) obj;
                int i16 = SettingsPageFragment.K0;
                settingsPageFragment4.getClass();
                if (i9 != 6 && i9 != 5) {
                    return false;
                }
                settingsPageFragment4.H0.setText(textView.getText().toString());
                SharedPreferences.Editor editorEdit4 = settingsPageFragment4.J0.edit();
                editorEdit4.putInt(r6."chat_sizex", Integer.parseInt(textView.getText().toString().equals(r6."") ? r6."400" : textView.getText().toString()));
                editorEdit4.apply();
                x6.e.j(settingsPageFragment4.e());
                return true;
            case 4:
                SettingsPageFragment settingsPageFragment5 = (SettingsPageFragment) obj;
                int i17 = SettingsPageFragment.K0;
                settingsPageFragment5.getClass();
                if (i9 != 6 && i9 != 5) {
                    return false;
                }
                settingsPageFragment5.I0.setText(textView.getText().toString());
                SharedPreferences.Editor editorEdit5 = settingsPageFragment5.J0.edit();
                editorEdit5.putInt(r6."chat_sizey", Integer.parseInt(textView.getText().toString().equals(r6."") ? r6."150" : textView.getText().toString()));
                editorEdit5.apply();
                x6.e.j(settingsPageFragment5.e());
                return true;
            default:
                return ((Dialog) obj).lambda$new$2(textView, i9, keyEvent);
        }
    }
}
