// [reconstructed] Original obfuscated name: w4.c6
// [reconstructed] Recovered name: recovered.w4.FirebaseAnalyticsAndroidXDrawable (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `ga_conversion`, `engagement_time_msec`, `ad_event_id`; pemakaian Nezuko hanya `c6.w(obj)` = throwOnFailure/Result check coroutine
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.w4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import recovered.v4.DiDalamnyaXLong;
import recovered.w4.FirebaseAnalyticsAndroidXDrawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class FirebaseAnalyticsAndroidXDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f9719a = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f9720b = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f9721c = {"items"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f9722d = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f9723e = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f9724f = {"ad_impression"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f9725g = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f9726h = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f9727i = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "gbraid", "session_number", "session_id"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f9728j = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_gbraid", "_sno", "_sid"};

    public static Object a(x4.h hVar) {
        boolean z;
        recovered.q4.KBComposeRuntimeAndroidX.u("Must not be called on the main application thread");
        recovered.q4.KBComposeRuntimeAndroidX.t();
        synchronized (hVar.f10581a) {
            z = hVar.f10583c;
        }
        if (z) {
            return y(hVar);
        }
        recovered.y3.GMSFirebasePRDownloaderDB zVar = new recovered.y3.GMSFirebasePRDownloaderDB();
        z(hVar, zVar);
        zVar.y();
        return y(hVar);
    }

    public static Object b(x4.h hVar, TimeUnit timeUnit) throws TimeoutException {
        boolean z;
        recovered.q4.KBComposeRuntimeAndroidX.u("Must not be called on the main application thread");
        recovered.q4.KBComposeRuntimeAndroidX.t();
        if (hVar == null) {
            throw new NullPointerException("Task must not be null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("TimeUnit must not be null");
        }
        synchronized (hVar.f10581a) {
            z = hVar.f10583c;
        }
        if (z) {
            return y(hVar);
        }
        recovered.y3.GMSFirebasePRDownloaderDB zVar = new recovered.y3.GMSFirebasePRDownloaderDB();
        z(hVar, zVar);
        if (((CountDownLatch) zVar.f10818t).await(30000L, timeUnit)) {
            return y(hVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [b7.a] */
    public static b7.a c(final kotlin.jvm.functions.Function1... cVarArr) {
        if (cVarArr.length > 0) {
            return new Comparator() { // from class: b7.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    kotlin.jvm.functions.Function1[] cVarArr2 = cVarArr;
                    androidx.appcompat.app.AppCompatDialog(cVarArr2, "$selectors");
                    for (kotlin.jvm.functions.Function1 cVar : cVarArr2) {
                        int iD = c6.d((Comparable) cVar.invoke(obj), (Comparable) cVar.invoke(obj2));
                        if (iD != 0) {
                            return iD;
                        }
                    }
                    return 0;
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static int d(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static Drawable e(Drawable drawable, Drawable drawable2) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
        if (drawable2.getIntrinsicWidth() == -1 || drawable2.getIntrinsicHeight() == -1) {
            intrinsicWidth = drawable.getIntrinsicWidth();
            intrinsicHeight = drawable.getIntrinsicHeight();
        } else if (drawable2.getIntrinsicWidth() > drawable.getIntrinsicWidth() || drawable2.getIntrinsicHeight() > drawable.getIntrinsicHeight()) {
            float intrinsicWidth2 = drawable2.getIntrinsicWidth() / drawable2.getIntrinsicHeight();
            if (intrinsicWidth2 >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth3 = drawable.getIntrinsicWidth();
                int i9 = (int) (intrinsicWidth3 / intrinsicWidth2);
                intrinsicWidth = intrinsicWidth3;
                intrinsicHeight = i9;
            } else {
                intrinsicHeight = drawable.getIntrinsicHeight();
                intrinsicWidth = (int) (intrinsicWidth2 * intrinsicHeight);
            }
        } else {
            intrinsicWidth = drawable2.getIntrinsicWidth();
            intrinsicHeight = drawable2.getIntrinsicHeight();
        }
        if (Build.VERSION.SDK_INT >= 23) {
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
        } else {
            int intrinsicWidth4 = (drawable.getIntrinsicWidth() - intrinsicWidth) / 2;
            int intrinsicHeight2 = (drawable.getIntrinsicHeight() - intrinsicHeight) / 2;
            layerDrawable.setLayerInset(1, intrinsicWidth4, intrinsicHeight2, intrinsicWidth4, intrinsicHeight2);
        }
        return layerDrawable;
    }

    public static final void f(int i9, int i10) {
        if (i9 <= i10) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i9 + ") is greater than size (" + i10 + ").");
    }

    public static recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp g(int i9) {
        if (i9 != 0) {
            return i9 != 1 ? new s5.i() : new s5.d();
        }
        return new s5.i();
    }

    public static recovered.s5.CaseComposerEmptySentinel h() {
        return new recovered.s5.CaseComposerEmptySentinel(0);
    }

    public static final y6.f i(Throwable th) {
        recovered.v4.DiDalamnyaXLong.m(th, "exception");
        return new y6.f(th);
    }

    public static Drawable j(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList != null) {
            drawable = recovered.s4.ComposeUnitParcelFirebase.s0(drawable).mutate();
            if (mode != null) {
                l2.b.i(drawable, mode);
            }
        } else if (z) {
            drawable.mutate();
        }
        return drawable;
    }

    public static int[] k(int[] iArr) {
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int i10 = iArr[i9];
            if (i10 == 16842912) {
                return iArr;
            }
            if (i10 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i9] = 16842912;
                return iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArr.length] = 16842912;
        return iArrCopyOf;
    }

    public static ColorStateList l(Context context, TypedArray typedArray, int i9) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (colorStateListC = androidx.core.content.ContextCompat.c(context, resourceId)) == null) ? typedArray.getColorStateList(i9) : colorStateListC;
    }

    public static ColorStateList m(Context context, d.e eVar, int i9) {
        int iS;
        ColorStateList colorStateListC;
        return (!eVar.v(i9) || (iS = eVaandroidx.compose.foundation.BorderStroke(i9, 0)) == 0 || (colorStateListC = androidx.core.content.ContextCompat.c(context, iS)) == null) ? eVar.j(i9) : colorStateListC;
    }

    public static int n(Context context, TypedArray typedArray, int i9, int i10) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i9, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i9, i10);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i10);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static void o(Future future) {
        boolean z = false;
        if (!future.isDone()) {
            throw new IllegalStateException(r("Future was expected to be done: %s", future));
        }
        while (true) {
            try {
                future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static Drawable p(Context context, TypedArray typedArray, int i9) {
        int resourceId;
        Drawable drawableN;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (drawableN = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.n(context, resourceId)) == null) ? typedArray.getDrawable(i9) : drawableN;
    }

    public static boolean q(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static String r(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i9 = 0;
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object obj = objArr[i10];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e9) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + name.length() + 1);
                    sb.append(name);
                    sb.append('@');
                    sb.append(hexString);
                    String string2 = sb.toString();
                    Logger logger = Logger.getLogger("com.google.common.base.Strings");
                    Level level = Level.WARNING;
                    String strValueOf = String.valueOf(string2);
                    logger.log(level, strValueOf.length() != 0 ? "Exception during lenientFormat for ".concat(strValueOf) : new String("Exception during lenientFormat for "), (Throwable) e9);
                    String name2 = e9.getClass().getName();
                    StringBuilder sb2 = new StringBuilder(name2.length() + String.valueOf(string2).length() + 9);
                    sb2.append("<");
                    sb2.append(string2);
                    sb2.append(" threw ");
                    sb2.append(name2);
                    sb2.append(">");
                    string = sb2.toString();
                }
            }
            objArr[i10] = string;
        }
        StringBuilder sb3 = new StringBuilder((objArr.length * 16) + str.length());
        int i11 = 0;
        while (i9 < objArr.length && (iIndexOf = str.indexOf("%s", i11)) != -1) {
            sb3.append((CharSequence) str, i11, iIndexOf);
            sb3.append(objArr[i9]);
            i11 = iIndexOf + 2;
            i9++;
        }
        sb3.append((CharSequence) str, i11, str.length());
        if (i9 < objArr.length) {
            sb3.append(" [");
            sb3.append(objArr[i9]);
            for (int i12 = i9 + 1; i12 < objArr.length; i12++) {
                sb3.append(", ");
                sb3.append(objArr[i12]);
            }
            sb3.append(']');
        }
        return sb3.toString();
    }

    public static int s(int i9) {
        if (i9 < 0) {
            return i9;
        }
        if (i9 < 3) {
            return i9 + 1;
        }
        if (i9 < 1073741824) {
            return (int) ((i9 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Typeface t(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, recovered.a6.OkHttpHeadersComposeText.g(configuration.fontWeightAdjustment + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }

    public static c7.j u(c7.j jVar, c7.j jVar2) {
        recovered.v4.DiDalamnyaXLong.m(jVar2, "context");
        return jVar2 == c7.k.f2744s ? jVar : (c7.j) jVar2.y(jVar, c7.c.f2738u);
    }

    public static void v(View view, s5.g gVar) {
        k5.a aVar = gVar.f8527s.f8507b;
        if (aVar == null || !aVar.f6124a) {
            return;
        }
        float fI = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = r2.y0.f7923a;
            fI += r2.n0.i((View) parent);
        }
        s5.f fVar = gVar.f8527s;
        if (fVar.f8518m != fI) {
            fVar.f8518m = fI;
            gVar.r();
        }
    }

    public static final void w(Object obj) {
        if (obj instanceof y6.f) {
            throw ((y6.f) obj).f10887s;
        }
    }

    public static final Map x(LinkedHashMap linkedHashMap) {
        recovered.v4.DiDalamnyaXLong.m(linkedHashMap, "<this>");
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        recovered.v4.DiDalamnyaXLong.l(mapSingletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return mapSingletonMap;
    }

    public static Object y(x4.h hVar) throws ExecutionException {
        if (hVar.c()) {
            return hVar.b();
        }
        throw new ExecutionException(hVar.a());
    }

    public static void z(x4.h hVar, recovered.y3.GMSFirebasePRDownloaderDB zVar) {
        x4.g gVar = x4.d.f10576a;
        hVar.getClass();
        x4.e eVar = new x4.e(gVar, zVar, (Object) null);
        b1.d dVar = hVar.f10582b;
        dVar.c(eVar);
        hVar.g();
        dVar.c(new x4.e(gVar, zVar, 0));
        hVar.g();
        dVar.c(new x4.e(gVar, zVar));
        hVar.g();
    }
}
