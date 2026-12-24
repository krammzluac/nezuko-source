package m4;

import android.content.Context;
import android.content.res.Resources;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f6422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6423b;

    public h(Context context) {
        q4.a.v(context);
        Resources resources = context.getResources();
        this.f6422a = resources;
        this.f6423b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public static String b(Context context) {
        try {
            return context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public final String a(String str) {
        String str2 = this.f6423b;
        Resources resources = this.f6422a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
