package j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.nezukosamp.game.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f5548g;

    public w() {
        this.f5542a = 0;
        this.f5543b = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.f5544c = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.f5545d = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.f5546e = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.f5547f = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f5548g = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public static boolean a(int[] iArr, int i9) {
        for (int i10 : iArr) {
            if (i10 == i9) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList b(Context context, int i9) {
        int iC = r3.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{r3.f5485b, r3.f5487d, r3.f5486c, r3.f5489f}, new int[]{r3.b(context, R.attr.colorButtonNormal), k2.a.c(iC, i9), k2.a.c(iC, i9), i9});
    }

    public static LayerDrawable c(u2 u2Var, Context context, int i9) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i9);
        Drawable drawableF = u2Var.f(context, R.drawable.abc_star_black_48dp);
        Drawable drawableF2 = u2Var.f(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableF instanceof BitmapDrawable) && drawableF.getIntrinsicWidth() == dimensionPixelSize && drawableF.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableF;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableF.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableF.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableF2 instanceof BitmapDrawable) && drawableF2.getIntrinsicWidth() == dimensionPixelSize && drawableF2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableF2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableF2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableF2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void f(Drawable drawable, int i9, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterH;
        int[] iArr = t1.f5500a;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = x.f5560b;
        }
        PorterDuff.Mode mode2 = x.f5560b;
        synchronized (x.class) {
            porterDuffColorFilterH = u2.h(i9, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterH);
    }

    public final ColorStateList d(Context context, int i9) {
        if (i9 == R.drawable.abc_edit_text_material) {
            return i2.h.c(context, R.color.abc_tint_edittext);
        }
        if (i9 == R.drawable.abc_switch_track_mtrl_alpha) {
            return i2.h.c(context, R.color.abc_tint_switch_track);
        }
        if (i9 != R.drawable.abc_switch_thumb_material) {
            if (i9 == R.drawable.abc_btn_default_mtrl_shape) {
                return b(context, r3.c(context, R.attr.colorButtonNormal));
            }
            if (i9 == R.drawable.abc_btn_borderless_material) {
                return b(context, 0);
            }
            if (i9 == R.drawable.abc_btn_colored_material) {
                return b(context, r3.c(context, R.attr.colorAccent));
            }
            if (i9 == R.drawable.abc_spinner_mtrl_am_alpha || i9 == R.drawable.abc_spinner_textfield_background_material) {
                return i2.h.c(context, R.color.abc_tint_spinner);
            }
            if (a((int[]) this.f5544c, i9)) {
                return r3.d(context, R.attr.colorControlNormal);
            }
            if (a((int[]) this.f5547f, i9)) {
                return i2.h.c(context, R.color.abc_tint_default);
            }
            if (a((int[]) this.f5548g, i9)) {
                return i2.h.c(context, R.color.abc_tint_btn_checkable);
            }
            if (i9 == R.drawable.abc_seekbar_thumb_material) {
                return i2.h.c(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = r3.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = r3.f5485b;
            iArr2[0] = r3.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = r3.f5488e;
            iArr2[1] = r3.c(context, R.attr.colorControlActivated);
            iArr[2] = r3.f5489f;
            iArr2[2] = r3.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = r3.f5485b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = r3.f5488e;
            iArr2[1] = r3.c(context, R.attr.colorControlActivated);
            iArr[2] = r3.f5489f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final a8.w e() {
        LinkedHashMap linkedHashMap;
        a8.w wVar = new a8.w();
        wVar.f499d = new LinkedHashMap();
        wVar.f496a = (a8.r) this.f5544c;
        wVar.f497b = (String) this.f5545d;
        if (((Map) this.f5548g).isEmpty()) {
            linkedHashMap = new LinkedHashMap();
        } else {
            Map map = (Map) this.f5548g;
            v4.d.m(map, "<this>");
            linkedHashMap = new LinkedHashMap(map);
        }
        wVar.f499d = linkedHashMap;
        wVar.f498c = ((a8.p) this.f5546e).f();
        return wVar;
    }

    public final String toString() {
        switch (this.f5542a) {
            case 2:
                StringBuilder sb = new StringBuilder("Request{method=");
                sb.append((String) this.f5545d);
                sb.append(", url=");
                sb.append((a8.r) this.f5544c);
                if (((a8.p) this.f5546e).size() != 0) {
                    sb.append(", headers=[");
                    Iterator it = ((a8.p) this.f5546e).iterator();
                    int i9 = 0;
                    while (true) {
                        o.m mVar = (o.m) it;
                        if (mVar.hasNext()) {
                            Object next = mVar.next();
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                v4.d.p0();
                                throw null;
                            }
                            y6.e eVar = (y6.e) next;
                            String str = (String) eVar.f10885s;
                            String str2 = (String) eVar.f10886t;
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(str);
                            sb.append(':');
                            sb.append(str2);
                            i9 = i10;
                        } else {
                            sb.append(']');
                        }
                    }
                }
                if (!((Map) this.f5548g).isEmpty()) {
                    sb.append(", tags=");
                    sb.append((Map) this.f5548g);
                }
                sb.append('}');
                String string = sb.toString();
                v4.d.l(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public w(a8.r rVar, String str, a8.p pVar, v4.d dVar, Map map) {
        this.f5542a = 2;
        v4.d.m(str, "method");
        this.f5544c = rVar;
        this.f5545d = str;
        this.f5546e = pVar;
        this.f5547f = dVar;
        this.f5548g = map;
    }
}
