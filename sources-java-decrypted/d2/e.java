package d2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3872e;

    public e(Context context, XmlResourceParser xmlResourceParser) {
        this.f3868a = Float.NaN;
        this.f3869b = Float.NaN;
        this.f3870c = Float.NaN;
        this.f3871d = Float.NaN;
        this.f3872e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), p.f3976j);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f3872e);
                this.f3872e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new m().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f3871d = typedArrayObtainStyledAttributes.getDimension(index, this.f3871d);
            } else if (index == 2) {
                this.f3869b = typedArrayObtainStyledAttributes.getDimension(index, this.f3869b);
            } else if (index == 3) {
                this.f3870c = typedArrayObtainStyledAttributes.getDimension(index, this.f3870c);
            } else if (index == 4) {
                this.f3868a = typedArrayObtainStyledAttributes.getDimension(index, this.f3868a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
