// [reconstructed] Original obfuscated name: x6.a
// [reconstructed] Recovered name: com.nezukosamp.recovered.ServerFileEntry (confidence: Tinggi)
// [reconstructed] Evidence: field dari JSON `files/name/path/size/url/gpu`; `a(JSONObject)->ArrayList` dipakai UpdateService
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ServerFileEntry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10603f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10604g = r6."OK";

    public ServerFileEntry(String str, String str2, long j5, String str3, String str4) {
        this.f10598a = str;
        this.f10599b = str2;
        this.f10600c = j5;
        this.f10601d = str3;
        this.f10602e = str4;
    }

    public static ArrayList a(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray(r6."files");
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            arrayList.add(new ServerFileEntry(jSONArray.getJSONObject(i9).getString(r6."name"), jSONArray.getJSONObject(i9).getString(r6."path"), jSONArray.getJSONObject(i9).getLong(r6."size"), jSONArray.getJSONObject(i9).getString(r6."url"), jSONArray.getJSONObject(i9).getString(r6."gpu")));
        }
        return arrayList;
    }
}
