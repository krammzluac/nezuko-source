package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class h8 implements e8 {
    public static final d5 A;
    public static final d5 B;
    public static final d5 C;
    public static final z4 D;
    public static final z4 E;
    public static final z4 F;
    public static final z4 G;
    public static final z4 H;
    public static final z4 I;
    public static final z4 J;
    public static final z4 K;
    public static final z4 L;
    public static final z4 M;
    public static final z4 N;
    public static final z4 O;
    public static final z4 P;
    public static final z4 Q;
    public static final z4 R;
    public static final z4 S;
    public static final z4 T;
    public static final d5 U;
    public static final z4 V;
    public static final d5 W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z4 f2921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z4 f2922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z4 f2923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z4 f2924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d5 f2925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d5 f2926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final z4 f2927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d5 f2928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z4 f2929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z4 f2930j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z4 f2931k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final z4 f2932l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final z4 f2933m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final z4 f2934n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final z4 f2935o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final z4 f2936p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final z4 f2937q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final z4 f2938r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final z4 f2939s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d5 f2940t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final z4 f2941u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final z4 f2942v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final z4 f2943w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d5 f2944x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final z4 f2945y;
    public static final d5 z;

    static {
        c5 c5Var = new c5(null, w4.a("com.google.android.gms.measurement"), "", "", true, false, true, false, null);
        f2921a = c5Var.a("measurement.ad_id_cache_time", 10000L);
        f2922b = c5Var.a("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L);
        f2923c = c5Var.a("measurement.max_bundles_per_iteration", 100L);
        f2924d = c5Var.a("measurement.config.cache_time", 86400000L);
        c5Var.c("measurement.log_tag", "FA");
        f2925e = c5Var.c("measurement.config.url_authority", "app-measurement.com");
        f2926f = c5Var.c("measurement.config.url_scheme", "https");
        f2927g = c5Var.a("measurement.upload.debug_upload_interval", 1000L);
        f2928h = c5Var.c("measurement.rb.attribution.event_params", "value|currency");
        c5Var.a("measurement.id.rb.attribution.app_allowlist", 0L);
        f2929i = c5Var.a("measurement.lifetimevalue.max_currency_tracked", 4L);
        f2930j = c5Var.a("measurement.dma_consent.max_daily_dcu_realtime_events", 1L);
        f2931k = c5Var.a("measurement.upload.max_event_parameter_value_length", 100L);
        f2932l = c5Var.a("measurement.store.max_stored_events_per_app", 100000L);
        f2933m = c5Var.a("measurement.experiment.max_ids", 50L);
        f2934n = c5Var.a("measurement.audience.filter_result_max_count", 200L);
        f2935o = c5Var.a("measurement.upload.max_item_scoped_custom_parameters", 27L);
        f2936p = c5Var.a("measurement.rb.attribution.client.min_ad_services_version", 7L);
        f2937q = c5Var.a("measurement.alarm_manager.minimum_interval", 60000L);
        f2938r = c5Var.a("measurement.upload.minimum_delay", 500L);
        f2939s = c5Var.a("measurement.monitoring.sample_period_millis", 86400000L);
        f2940t = c5Var.c("measurement.rb.attribution.app_allowlist", "com.labpixies.flood,com.sofascore.results,games.spearmint.triplecrush,com.block.juggle,io.supercent.linkedcubic,com.cdtg.gunsound,com.corestudios.storemanagementidle,com.cdgames.fidget3d,io.supercent.burgeridle,io.supercent.pizzaidle,jp.ne.ibis.ibispaintx.app,com.dencreak.dlcalculator,com.ebay.kleinanzeigen,de.wetteronline.wetterapp,com.game.shape.shift,com.champion.cubes,bubbleshooter.orig,com.wolt.android,com.master.hotelmaster,com.games.bus.arrival,com.playstrom.dop2,com.huuuge.casino.slots,com.ig.spider.fighting,com.jura.coloring.page,com.rikkogame.ragdoll2,com.ludo.king,com.sigma.prank.sound.haircut,com.crazy.block.robo.monster.cliffs.craft,com.fugo.wow,com.maps.locator.gps.gpstracker.phone,com.gamovation.tileclub,com.pronetis.ironball2,com.meesho.supply,pdf.pdfreader.viewer.editor.free,com.dino.race.master,com.ig.moto.racing,com.callapp.contacts,ai.photo.enhancer.photoclear,com.duolingo,com.candle.magic_piano,com.free.vpn.super.hotspot.open,sg.bigo.live,com.cdg.tictactoe,com.zhiliaoapp.musically.go,com.wildspike.wormszone,com.mast.status.video.edit,com.vyroai.photoeditorone,com.pujiagames.deeeersimulator,com.superbinogo.jungleboyadventure,com.trustedapp.pdfreaderpdfviewer,com.artimind.aiart.artgenerator.artavatar,de.cellular.ottohybrid");
        f2941u = c5Var.a("measurement.upload.realtime_upload_interval", 10000L);
        f2942v = c5Var.a("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        c5Var.a("measurement.config.cache_time.service", 3600000L);
        f2943w = c5Var.a("measurement.service_client.idle_disconnect_millis", 5000L);
        c5Var.c("measurement.log_tag.service", "FA-SVC");
        f2944x = c5Var.c("measurement.sgtm.app_allowlist", "");
        f2945y = c5Var.a("measurement.upload.stale_data_deletion_interval", 86400000L);
        z = c5Var.c("measurement.rb.attribution.uri_authority", "google-analytics.com");
        A = c5Var.c("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion");
        B = c5Var.c("measurement.rb.attribution.query_parameters_to_remove", "");
        C = c5Var.c("measurement.rb.attribution.uri_scheme", "https");
        D = c5Var.a("measurement.sdk.attribution.cache.ttl", 604800000L);
        E = c5Var.a("measurement.redaction.app_instance_id.ttl", 7200000L);
        F = c5Var.a("measurement.upload.backoff_period", 43200000L);
        G = c5Var.a("measurement.upload.initial_upload_delay_time", 15000L);
        H = c5Var.a("measurement.upload.interval", 3600000L);
        I = c5Var.a("measurement.upload.max_bundle_size", 65536L);
        J = c5Var.a("measurement.upload.max_bundles", 100L);
        K = c5Var.a("measurement.upload.max_conversions_per_day", 500L);
        L = c5Var.a("measurement.upload.max_error_events_per_day", 1000L);
        M = c5Var.a("measurement.upload.max_events_per_bundle", 1000L);
        N = c5Var.a("measurement.upload.max_events_per_day", 100000L);
        O = c5Var.a("measurement.upload.max_public_events_per_day", 50000L);
        P = c5Var.a("measurement.upload.max_queue_time", 2419200000L);
        Q = c5Var.a("measurement.upload.max_realtime_events_per_day", 10L);
        R = c5Var.a("measurement.upload.max_batch_size", 65536L);
        S = c5Var.a("measurement.upload.retry_count", 6L);
        T = c5Var.a("measurement.upload.retry_time", 1800000L);
        U = c5Var.c("measurement.upload.url", "https://app-measurement.com/a");
        V = c5Var.a("measurement.upload.window_interval", 3600000L);
        W = c5Var.c("measurement.rb.attribution.user_properties", "_npa,npa");
    }
}
