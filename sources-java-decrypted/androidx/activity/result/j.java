package androidx.activity.result;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import d2.m;
import d2.p;
import java.util.ArrayList;
import r2.i2;
import r2.y;

/* JADX INFO: loaded from: classes.dex */
public final class j implements y {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f590s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f591t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f592u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f593v;

    public j(Context context, XmlResourceParser xmlResourceParser) {
        this.f591t = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), p.f3974h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == 0) {
                this.f590s = typedArrayObtainStyledAttributes.getResourceId(index, this.f590s);
            } else if (index == 1) {
                this.f591t = typedArrayObtainStyledAttributes.getResourceId(index, this.f591t);
                String resourceTypeName = context.getResources().getResourceTypeName(this.f591t);
                context.getResources().getResourceName(this.f591t);
                if ("layout".equals(resourceTypeName)) {
                    m mVar = new m();
                    this.f593v = mVar;
                    mVar.b((ConstraintLayout) LayoutInflater.from(context).inflate(this.f591t, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // r2.y
    public final i2 f(View view, i2 i2Var) {
        int i9 = i2Var.f7859a.f(7).f5899b;
        int i10 = this.f590s;
        Object obj = this.f592u;
        if (i10 >= 0) {
            View view2 = (View) obj;
            view2.getLayoutParams().height = this.f590s + i9;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        View view3 = (View) obj;
        view3.setPadding(view3.getPaddingLeft(), this.f591t + i9, view3.getPaddingRight(), view3.getPaddingBottom());
        return i2Var;
    }
}
