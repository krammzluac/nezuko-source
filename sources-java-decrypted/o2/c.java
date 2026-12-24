package o2;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import androidx.recyclerview.widget.p0;
import g1.d0;
import j.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f6836a = new d0(2);

    /* JADX WARN: Code duplicated, block: B:62:0x018d  */
    public static p0 a(Context context, r rVar) throws Throwable {
        Cursor cursor;
        ArrayList arrayList;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) rVar.f5470c;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
        }
        String str2 = providerInfoResolveContentProvider.packageName;
        String str3 = (String) rVar.f5471d;
        if (!str2.equals(str3)) {
            throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str3);
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList2 = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList2.add(signature.toByteArray());
        }
        d0 d0Var = f6836a;
        Collections.sort(arrayList2, d0Var);
        List listG = (List) rVar.f5473f;
        if (listG == null) {
            listG = a6.b.G(rVar.f5469b, resources);
        }
        int i9 = 0;
        loop1: while (true) {
            if (i9 >= listG.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList3 = new ArrayList((Collection) listG.get(i9));
            Collections.sort(arrayList3, d0Var);
            if (arrayList2.size() == arrayList3.size()) {
                int i10 = 0;
                while (true) {
                    if (i10 >= arrayList2.size()) {
                        break loop1;
                    }
                    if (!Arrays.equals((byte[]) arrayList2.get(i10), (byte[]) arrayList3.get(i10))) {
                        break;
                    }
                    i10++;
                }
            }
            i9++;
        }
        if (providerInfoResolveContentProvider == null) {
            p0 p0Var = new p0();
            p0Var.f1839s = 1;
            p0Var.f1840t = null;
            return p0Var;
        }
        String str4 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList4 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str4).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str4).appendPath("file").build();
        try {
            Cursor cursorA = b.a(context.getContentResolver(), uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{(String) rVar.f5472e}, null, null);
            if (cursorA != null) {
                try {
                    if (cursorA.getCount() > 0) {
                        int columnIndex = cursorA.getColumnIndex("result_code");
                        arrayList = new ArrayList();
                        int columnIndex2 = cursorA.getColumnIndex("_id");
                        int columnIndex3 = cursorA.getColumnIndex("file_id");
                        int columnIndex4 = cursorA.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursorA.getColumnIndex("font_weight");
                        int columnIndex6 = cursorA.getColumnIndex("font_italic");
                        while (cursorA.moveToNext()) {
                            arrayList.add(new h(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorA.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorA.getLong(columnIndex3)), columnIndex4 != -1 ? cursorA.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorA.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorA.getInt(columnIndex6) == 1, columnIndex != -1 ? cursorA.getInt(columnIndex) : 0));
                        }
                    } else {
                        arrayList = arrayList4;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorA;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } else {
                arrayList = arrayList4;
            }
            if (cursorA != null) {
                cursorA.close();
            }
            h[] hVarArr = (h[]) arrayList.toArray(new h[0]);
            p0 p0Var2 = new p0();
            p0Var2.f1839s = 0;
            p0Var2.f1840t = hVarArr;
            return p0Var2;
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
    }
}
