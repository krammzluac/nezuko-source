package f6;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f4371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f4372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f4375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f4376g;

    public c(String str, Set set, Set set2, int i9, int i10, f fVar, Set set3) {
        this.f4370a = str;
        this.f4371b = Collections.unmodifiableSet(set);
        this.f4372c = Collections.unmodifiableSet(set2);
        this.f4373d = i9;
        this.f4374e = i10;
        this.f4375f = fVar;
        this.f4376g = Collections.unmodifiableSet(set3);
    }

    public static b a(t tVar) {
        return new b(tVar, new t[0]);
    }

    public static c b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(t.a(cls));
        for (Class cls2 : clsArr) {
            if (cls2 == null) {
                throw new NullPointerException("Null interface");
            }
            hashSet.add(t.a(cls2));
        }
        return new c(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new a(1, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f4371b.toArray()) + ">{" + this.f4373d + ", type=" + this.f4374e + ", deps=" + Arrays.toString(this.f4372c.toArray()) + "}";
    }
}
