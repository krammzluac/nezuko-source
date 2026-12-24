// [reconstructed] Original obfuscated name: w0.d
// [reconstructed] Recovered name: recovered.w0.ImageVectorBuilder (confidence: Tinggi)
// [reconstructed] Evidence: string `ImageVector.Builder is single use...`; `new d("Filled.Refresh")`, `d.a(builder, path, brush)`, `b()->e` build
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.w0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ImageVectorBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f9454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f9455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9456k;

    public ImageVectorBuilder(String str) {
        long j5 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
        this.f9446a = str;
        this.f9447b = 24.0f;
        this.f9448c = 24.0f;
        this.f9449d = 24.0f;
        this.f9450e = 24.0f;
        this.f9451f = j5;
        this.f9452g = 5;
        this.f9453h = false;
        ArrayList arrayList = new ArrayList();
        this.f9454i = arrayList;
        int i9 = b1.f9434a;
        z6.q qVar = z6.q.f11103s;
        ArrayList arrayList2 = new ArrayList();
        c cVar = new c();
        cVar.f9435a = "";
        cVar.f9436b = 0.0f;
        cVar.f9437c = 0.0f;
        cVar.f9438d = 0.0f;
        cVar.f9439e = 1.0f;
        cVar.f9440f = 1.0f;
        cVar.f9441g = 0.0f;
        cVar.f9442h = 0.0f;
        cVar.f9443i = qVar;
        cVar.f9444j = arrayList2;
        this.f9455j = cVar;
        arrayList.add(cVar);
    }

    public static void a(d dVar, List list, androidx.compose.ui.graphics.SolidColor g0Var) {
        recovered.v4.DiDalamnyaXLong.m(list, "pathData");
        dVar.c();
        ArrayList arrayList = dVar.f9454i;
        ((c) arrayList.get(arrayList.size() - 1)).f9444j.add(new h1("", list, 0, g0Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final e b() {
        c();
        while (true) {
            ArrayList arrayList = this.f9454i;
            if (arrayList.size() <= 1) {
                String str = this.f9446a;
                float f9 = this.f9447b;
                float f10 = this.f9448c;
                float f11 = this.f9449d;
                float f12 = this.f9450e;
                c cVar = this.f9455j;
                e eVar = new e(str, f9, f10, f11, f12, new a1(cVar.f9435a, cVar.f9436b, cVar.f9437c, cVar.f9438d, cVar.f9439e, cVar.f9440f, cVar.f9441g, cVar.f9442h, cVar.f9443i, cVar.f9444j), this.f9451f, this.f9452g, this.f9453h);
                this.f9456k = true;
                return eVar;
            }
            c();
            c cVar2 = (c) arrayList.remove(arrayList.size() - 1);
            ((c) arrayList.get(arrayList.size() - 1)).f9444j.add(new a1(cVar2.f9435a, cVar2.f9436b, cVar2.f9437c, cVar2.f9438d, cVar2.f9439e, cVar2.f9440f, cVar2.f9441g, cVar2.f9442h, cVar2.f9443i, cVar2.f9444j));
        }
    }

    public final void c() {
        if (!(!this.f9456k)) {
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector".toString());
        }
    }
}
