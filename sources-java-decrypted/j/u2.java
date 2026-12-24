package j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import com.nezukosamp.game.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class u2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static u2 f5512i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f5514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o.k f5515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o.l f5516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap f5517d = new WeakHashMap(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f5518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f5520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f5511h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final s2 f5513j = new s2(6);

    public static synchronized u2 d() {
        try {
            if (f5512i == null) {
                u2 u2Var = new u2();
                f5512i = u2Var;
                j(u2Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5512i;
    }

    public static synchronized PorterDuffColorFilter h(int i9, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        s2 s2Var = f5513j;
        s2Var.getClass();
        int i10 = (31 + i9) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) s2Var.b(Integer.valueOf(mode.hashCode() + i10));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i9, mode);
        }
        return porterDuffColorFilter;
    }

    public static void j(u2 u2Var) {
        if (Build.VERSION.SDK_INT < 24) {
            u2Var.a("vector", new r2(3));
            u2Var.a("animated-vector", new r2(1));
            u2Var.a("animated-selector", new r2(0));
            u2Var.a("drawable", new r2(2));
        }
    }

    public final void a(String str, r2 r2Var) {
        if (this.f5515b == null) {
            this.f5515b = new o.k();
        }
        this.f5515b.put(str, r2Var);
    }

    public final synchronized void b(Context context, long j5, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                o.e eVar = (o.e) this.f5517d.get(context);
                if (eVar == null) {
                    eVar = new o.e();
                    this.f5517d.put(context, eVar);
                }
                eVar.f(j5, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable c(Context context, int i9) {
        int i10;
        if (this.f5518e == null) {
            this.f5518e = new TypedValue();
        }
        TypedValue typedValue = this.f5518e;
        context.getResources().getValue(i9, typedValue, true);
        long j5 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j5);
        if (drawableE != null) {
            return drawableE;
        }
        LayerDrawable layerDrawableC = null;
        if (this.f5520g != null) {
            if (i9 == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else {
                if (i9 == R.drawable.abc_ratingbar_material) {
                    i10 = R.dimen.abc_star_big;
                } else if (i9 == R.drawable.abc_ratingbar_indicator_material) {
                    i10 = R.dimen.abc_star_medium;
                } else if (i9 == R.drawable.abc_ratingbar_small_material) {
                    i10 = R.dimen.abc_star_small;
                }
                layerDrawableC = w.c(this, context, i10);
            }
        }
        if (layerDrawableC != null) {
            layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j5, layerDrawableC);
        }
        return layerDrawableC;
    }

    public final synchronized Drawable e(Context context, long j5) {
        o.e eVar = (o.e) this.f5517d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) eVar.e(j5, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iB = o.d.b(eVar.f6779t, eVar.f6781v, j5);
            if (iB >= 0) {
                Object[] objArr = eVar.f6780u;
                Object obj = objArr[iB];
                Object obj2 = o.e.f6777w;
                if (obj != obj2) {
                    objArr[iB] = obj2;
                    eVar.f6778s = true;
                }
            }
        }
        return null;
    }

    public final synchronized Drawable f(Context context, int i9) {
        return g(context, i9, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:3:0x0001, B:12:0x0026, B:14:0x002b, B:16:0x0031, B:18:0x0037, B:21:0x0045, B:25:0x0057, B:27:0x005b, B:28:0x0062, B:54:0x00e3, B:58:0x00ed, B:60:0x00f5, B:62:0x00fb, B:69:0x0116, B:67:0x0112, B:71:0x011c, B:75:0x0133, B:76:0x0156, B:83:0x0169, B:84:0x018d, B:91:0x019a, B:31:0x007c, B:33:0x0080, B:35:0x008c, B:36:0x0094, B:41:0x00a0, B:43:0x00b3, B:47:0x00c2, B:48:0x00cb, B:49:0x00d2, B:50:0x00d3, B:52:0x00dc, B:24:0x0050, B:6:0x0007, B:8:0x0012, B:10:0x0016, B:95:0x01a0, B:96:0x01a9), top: B:100:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0196  */
    public final synchronized Drawable g(Context context, int i9, boolean z) {
        Drawable drawableB;
        PorterDuff.Mode mode;
        Drawable drawableFindDrawableByLayerId;
        int iC;
        int next;
        try {
            if (!this.f5519f) {
                this.f5519f = true;
                Drawable drawableF = f(context, R.drawable.abc_vector_test);
                if (drawableF == null || (!(drawableF instanceof z3.q) && !"android.graphics.drawable.VectorDrawable".equals(drawableF.getClass().getName()))) {
                    this.f5519f = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            o.k kVar = this.f5515b;
            Drawable drawable = null;
            mode = null;
            PorterDuff.Mode mode2 = null;
            if (kVar == null || kVar.isEmpty()) {
                drawableB = null;
            } else {
                o.l lVar = this.f5516c;
                if (lVar != null) {
                    String str = (String) lVar.e(i9, null);
                    if ("appcompat_skip_skip".equals(str) || (str != null && this.f5515b.getOrDefault(str, null) == null)) {
                        drawableB = null;
                    }
                } else {
                    this.f5516c = new o.l();
                }
                if (this.f5518e == null) {
                    this.f5518e = new TypedValue();
                }
                TypedValue typedValue = this.f5518e;
                Resources resources = context.getResources();
                resources.getValue(i9, typedValue, true);
                long j5 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
                drawableB = e(context, j5);
                if (drawableB == null) {
                    CharSequence charSequence = typedValue.string;
                    if (charSequence != null && charSequence.toString().endsWith(".xml")) {
                        try {
                            XmlResourceParser xml = resources.getXml(i9);
                            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                            do {
                                next = xml.next();
                                if (next == 2) {
                                    break;
                                }
                            } while (next != 1);
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found");
                            }
                            String name = xml.getName();
                            this.f5516c.a(i9, name);
                            t2 t2Var = (t2) this.f5515b.getOrDefault(name, null);
                            if (t2Var != null) {
                                drawableB = ((r2) t2Var).a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                            }
                            if (drawableB != null) {
                                drawableB.setChangingConfigurations(typedValue.changingConfigurations);
                                b(context, j5, drawableB);
                            }
                        } catch (Exception e9) {
                            Log.e("ResourceManagerInternal", "Exception while inflating drawable", e9);
                        }
                    }
                    if (drawableB == null) {
                        this.f5516c.a(i9, "appcompat_skip_skip");
                    }
                }
            }
            if (drawableB == null) {
                drawableB = c(context, i9);
            }
            if (drawableB == null) {
                Object obj = i2.h.f5223a;
                drawableB = i2.c.b(context, i9);
            }
            if (drawableB != null) {
                ColorStateList colorStateListI = i(context, i9);
                if (colorStateListI != null) {
                    int[] iArr = t1.f5500a;
                    Drawable drawableS0 = s4.h.s0(drawableB.mutate());
                    l2.b.h(drawableS0, colorStateListI);
                    if (this.f5520g != null && i9 == R.drawable.abc_switch_thumb_material) {
                        mode2 = PorterDuff.Mode.MULTIPLY;
                    }
                    if (mode2 != null) {
                        l2.b.i(drawableS0, mode2);
                    }
                    drawable = drawableS0;
                } else if (this.f5520g != null) {
                    if (i9 == R.drawable.abc_seekbar_track_material) {
                        LayerDrawable layerDrawable = (LayerDrawable) drawableB;
                        Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(android.R.id.background);
                        int iC2 = r3.c(context, R.attr.colorControlNormal);
                        mode = x.f5560b;
                        w.f(drawableFindDrawableByLayerId2, iC2, mode);
                        w.f(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), r3.c(context, R.attr.colorControlNormal), mode);
                        drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.progress);
                        iC = r3.c(context, R.attr.colorControlActivated);
                    } else if (i9 == R.drawable.abc_ratingbar_material || i9 == R.drawable.abc_ratingbar_indicator_material || i9 == R.drawable.abc_ratingbar_small_material) {
                        LayerDrawable layerDrawable2 = (LayerDrawable) drawableB;
                        Drawable drawableFindDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                        int iB = r3.b(context, R.attr.colorControlNormal);
                        mode = x.f5560b;
                        w.f(drawableFindDrawableByLayerId3, iB, mode);
                        w.f(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), r3.c(context, R.attr.colorControlActivated), mode);
                        drawableFindDrawableByLayerId = layerDrawable2.findDrawableByLayerId(android.R.id.progress);
                        iC = r3.c(context, R.attr.colorControlActivated);
                    } else if (m(context, i9, drawableB)) {
                        drawable = drawableB;
                    } else {
                        drawable = drawableB;
                    }
                    w.f(drawableFindDrawableByLayerId, iC, mode);
                    drawable = drawableB;
                } else if (m(context, i9, drawableB) || !z) {
                    drawable = drawableB;
                }
                drawableB = drawable;
            }
            if (drawableB != null) {
                t1.a(drawableB);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableB;
    }

    public final synchronized ColorStateList i(Context context, int i9) {
        ColorStateList colorStateList;
        o.l lVar;
        WeakHashMap weakHashMap = this.f5514a;
        ColorStateList colorStateListD = null;
        colorStateList = (weakHashMap == null || (lVar = (o.l) weakHashMap.get(context)) == null) ? null : (ColorStateList) lVar.e(i9, null);
        if (colorStateList == null) {
            w wVar = this.f5520g;
            if (wVar != null) {
                colorStateListD = wVar.d(context, i9);
            }
            if (colorStateListD != null) {
                if (this.f5514a == null) {
                    this.f5514a = new WeakHashMap();
                }
                o.l lVar2 = (o.l) this.f5514a.get(context);
                if (lVar2 == null) {
                    lVar2 = new o.l();
                    this.f5514a.put(context, lVar2);
                }
                lVar2.a(i9, colorStateListD);
            }
            colorStateList = colorStateListD;
        }
        return colorStateList;
    }

    public final synchronized void k(Context context) {
        o.e eVar = (o.e) this.f5517d.get(context);
        if (eVar != null) {
            eVar.b();
        }
    }

    public final synchronized void l(w wVar) {
        this.f5520g = wVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    public final boolean m(Context context, int i9, Drawable drawable) {
        int i10;
        int iRound;
        boolean z;
        Drawable drawableMutate;
        int iC;
        w wVar = this.f5520g;
        if (wVar == null) {
            return false;
        }
        PorterDuff.Mode mode = x.f5560b;
        if (w.a((int[]) wVar.f5543b, i9)) {
            i10 = R.attr.colorControlNormal;
        } else if (w.a((int[]) wVar.f5545d, i9)) {
            i10 = R.attr.colorControlActivated;
        } else {
            if (!w.a((int[]) wVar.f5546e, i9)) {
                if (i9 == R.drawable.abc_list_divider_mtrl_alpha) {
                    iRound = Math.round(40.8f);
                    i10 = android.R.attr.colorForeground;
                    z = true;
                } else if (i9 != R.drawable.abc_dialog_material_background) {
                    i10 = 0;
                    iRound = -1;
                    z = false;
                }
                if (z) {
                    return false;
                }
                int[] iArr = t1.f5500a;
                drawableMutate = drawable.mutate();
                iC = r3.c(context, i10);
                synchronized (x.class) {
                    PorterDuffColorFilter porterDuffColorFilterH = h(iC, mode);
                }
                drawableMutate.setColorFilter(porterDuffColorFilterH);
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            mode = PorterDuff.Mode.MULTIPLY;
            i10 = android.R.attr.colorBackground;
        }
        iRound = -1;
        z = true;
        if (z) {
            return false;
        }
        int[] iArr2 = t1.f5500a;
        drawableMutate = drawable.mutate();
        iC = r3.c(context, i10);
        synchronized (x.class) {
            PorterDuffColorFilter porterDuffColorFilterH2 = h(iC, mode);
            drawableMutate.setColorFilter(porterDuffColorFilterH2);
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }
    }
}
