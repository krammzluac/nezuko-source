package h2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Iterable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f4811s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Context f4812t;

    public v(Context context) {
        this.f4812t = context;
    }

    public final void b(ComponentName componentName) {
        Context context = this.f4812t;
        ArrayList arrayList = this.f4811s;
        int size = arrayList.size();
        while (true) {
            try {
                Intent intentU = q4.a.U(context, componentName);
                if (intentU == null) {
                    return;
                }
                arrayList.add(size, intentU);
                componentName = intentU.getComponent();
            } catch (PackageManager.NameNotFoundException e9) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e9);
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.f4811s;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        Object obj = i2.h.f5223a;
        i2.a.a(this.f4812t, intentArr, null);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f4811s.iterator();
    }
}
