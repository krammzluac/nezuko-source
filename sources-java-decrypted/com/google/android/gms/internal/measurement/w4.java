package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public abstract class w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o.b f3195a = new o.b();

    public static synchronized Uri a(String str) {
        Uri uri;
        o.b bVar = f3195a;
        uri = (Uri) bVar.getOrDefault(str, null);
        if (uri == null) {
            uri = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
            bVar.put(str, uri);
        }
        return uri;
    }
}
