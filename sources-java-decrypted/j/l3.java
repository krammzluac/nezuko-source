package j;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f5400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f5401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f5402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f5403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f5404e;

    public l3(View view) {
        this.f5400a = (TextView) view.findViewById(R.id.text1);
        this.f5401b = (TextView) view.findViewById(R.id.text2);
        this.f5402c = (ImageView) view.findViewById(R.id.icon1);
        this.f5403d = (ImageView) view.findViewById(R.id.icon2);
        this.f5404e = (ImageView) view.findViewById(com.nezukosamp.game.R.id.edit_query);
    }
}
