package j6;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5688b;

    public a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f5687a = str;
        this.f5688b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f5687a.equals(aVar.f5687a) && this.f5688b.equals(aVar.f5688b);
    }

    public final int hashCode() {
        return ((this.f5687a.hashCode() ^ 1000003) * 1000003) ^ this.f5688b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f5687a + ", usedDates=" + this.f5688b + "}";
    }
}
