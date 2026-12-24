package androidx.core.app;

import a4.a;
import a4.b;
import a4.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.f1180a;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.f1180a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f1181b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f303e);
        }
        remoteActionCompat.f1181b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1182c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f303e);
        }
        remoteActionCompat.f1182c = charSequence2;
        remoteActionCompat.f1183d = (PendingIntent) aVar.f(remoteActionCompat.f1183d, 4);
        boolean z = remoteActionCompat.f1184e;
        if (aVar.e(5)) {
            z = ((b) aVar).f303e.readInt() != 0;
        }
        remoteActionCompat.f1184e = z;
        boolean z8 = remoteActionCompat.f1185f;
        if (aVar.e(6)) {
            z8 = ((b) aVar).f303e.readInt() != 0;
        }
        remoteActionCompat.f1185f = z8;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f1180a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1181b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).f303e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f1182c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f1183d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.f1184e;
        aVar.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z8 = remoteActionCompat.f1185f;
        aVar.h(6);
        parcel.writeInt(z8 ? 1 : 0);
    }
}
