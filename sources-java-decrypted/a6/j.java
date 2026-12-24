package a6;

import android.content.Context;
import android.text.TextUtils;
import i8.l;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f362g;

    public j(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i9 = p4.d.f7084a;
        q4.a.x("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.f357b = str;
        this.f356a = str2;
        this.f358c = str3;
        this.f359d = str4;
        this.f360e = str5;
        this.f361f = str6;
        this.f362g = str7;
    }

    public static j a(Context context) {
        m4.h hVar = new m4.h(context);
        String strA = hVar.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new j(strA, hVar.a("google_api_key"), hVar.a("firebase_database_url"), hVar.a("ga_trackingId"), hVar.a("gcm_defaultSenderId"), hVar.a("google_storage_bucket"), hVar.a("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return l.f(this.f357b, jVar.f357b) && l.f(this.f356a, jVar.f356a) && l.f(this.f358c, jVar.f358c) && l.f(this.f359d, jVar.f359d) && l.f(this.f360e, jVar.f360e) && l.f(this.f361f, jVar.f361f) && l.f(this.f362g, jVar.f362g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f357b, this.f356a, this.f358c, this.f359d, this.f360e, this.f361f, this.f362g});
    }

    public final String toString() {
        g4.b bVar = new g4.b(this);
        bVar.c(this.f357b, "applicationId");
        bVar.c(this.f356a, "apiKey");
        bVar.c(this.f358c, "databaseUrl");
        bVar.c(this.f360e, "gcmSenderId");
        bVar.c(this.f361f, "storageBucket");
        bVar.c(this.f362g, "projectId");
        return bVar.toString();
    }
}
