package b;

import android.content.Intent;
import androidx.activity.m;
import androidx.recyclerview.widget.p0;
import i2.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import r7.e;
import v4.d;
import w4.c6;
import z6.k;
import z6.r;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    @Override // b.a
    public final Intent a(m mVar, Object obj) {
        String[] strArr = (String[]) obj;
        d.m(mVar, "context");
        d.m(strArr, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
        d.l(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return intentPutExtra;
    }

    @Override // b.a
    public final p0 b(m mVar, Object obj) {
        String[] strArr = (String[]) obj;
        d.m(mVar, "context");
        d.m(strArr, "input");
        if (strArr.length == 0) {
            return new p0(0, r.f11104s);
        }
        for (String str : strArr) {
            if (h.a(mVar, str) != 0) {
                return null;
            }
        }
        int iS = c6.s(strArr.length);
        if (iS < 16) {
            iS = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
        for (String str2 : strArr) {
            linkedHashMap.put(str2, Boolean.TRUE);
        }
        return new p0(0, linkedHashMap);
    }

    @Override // b.a
    public final Object c(Intent intent, int i9) {
        r rVar = r.f11104s;
        if (i9 != -1 || intent == null) {
            return rVar;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return rVar;
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i10 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i10 == 0));
        }
        ArrayList arrayListI = k.I(stringArrayExtra);
        Iterator it = arrayListI.iterator();
        Iterator it2 = arrayList.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(e.y0(arrayListI), e.y0(arrayList)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList2.add(new y6.e(it.next(), it2.next()));
        }
        return k.M(arrayList2);
    }
}
