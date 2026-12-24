package androidx.compose.ui.platform;

import android.content.ClipData;
import android.view.ContentInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {
    public static /* synthetic */ ContentInfo.Builder e(ClipData clipData, int i9) {
        return new ContentInfo.Builder(clipData, i9);
    }

    public static /* bridge */ /* synthetic */ ContentInfo g(Object obj) {
        return (ContentInfo) obj;
    }
}
