# MAPPING — Nama Obfuscated R8 Nezuko SA-MP v1.0.3

Pemulihan nama dari string/konteks saja. Sumber: `sources-java-decrypted/` (4.197 file Java),
`strings-decrypted.json` (762 key, 301 nilai unik), dan kode `com/nezukosamp` (124 file).

## Metode & batas jujur

- Cakupan: semua class obfuscated yang **diimpor** kode `com.nezukosamp` (128 nama),
  4 class obfuscated di dalam `com.nezukosamp` sendiri, plus class yang dirujuk
  fully-qualified inline tanpa import (mis. `x6.e`, `q4.a`, `p1.l`, `n0.l`).
- Bukti dipakai: string literal yang tidak ikut ter-obfuscate (toString, pesan error,
  nama parameter Kotlin seperti `"$this$SectionCard"`, cast message
  `"null cannot be cast to non-null type ..."`), signature method yang tidak bisa
  diganti R8 (override AndroidX/Kotlin), enum constant, dan konteks pemakaian di Nezuko.
- `@Metadata` Kotlin sudah distrip R8 (hanya 1 file tersisa), jadi tidak ada nama
  asli yang bocor dari metadata. Nama di kolom "dugaan" adalah rekonstruksi, bukan
  mapping R8 asli.
- **Class synthetic hasil merging R8 tidak punya satu nama asli.** R8 menggabungkan
  banyak static method/lambda tak berhubungan ke satu class bucket (ditandai
  `/* synthetic */`, field switch `int`, atau ukuran file raksasa berisi method dari
  banyak library). Untuk class seperti itu kolom dugaan menyebut isi bucket-nya,
  bukan mengarang satu nama.
- Tingkat keyakinan: **Tinggi** = string/signature unik mengunci identitas;
  **Sedang** = bentuk API + konteks cocok tapi ada kandidat lain;
  **Rendah** = tebakan peran saja, nama asli tidak terpulihkan.

## Package

| Package obfuscated | Dugaan package asli | Bukti | Keyakinan |
|---|---|---|---|
| `r6` | (generated) string decryptor | satu-satunya class `r6.a`, tabel char terenkripsi | Tinggi |
| `x6` | kode Nezuko (settings/server) | string `com.nezukosamp.game`, `servers.json`, `samp_settings` | Tinggi |
| `u6` | kode Nezuko (update) | enum `GameUpdateRequired`, handler `UpdateActivity` | Tinggi |
| `v6` | kode Nezuko (server list) | adapter string `SAMPQuery`, `samp_server` | Tinggi |
| `w6` | kode Nezuko (settings listener) | string `chat_posx`, `modify_files`, `cleo_scripts` | Tinggi |
| `t6` | kode Nezuko (UI lambda) | runnable memanggil `UI.lambda$addChatMessage$15` dll | Tinggi |
| `i7` | `kotlin.jvm.functions` | interface `invoke` 0–3 argumen | Tinggi |
| `j7` | `kotlin.jvm.internal` | `renderLambdaToString(this)`, `getArity()` | Tinggi |
| `y6` | `kotlin` | `y6.l` toString `"kotlin.Unit"` | Tinggi |
| `c7` | `kotlin.coroutines` | `c7.e` = Continuation (`getContext`, `resumeWith`) | Tinggi |
| `e7` | `kotlin.coroutines.jvm.internal` | anotasi debug `c/f/l/m`, `"create(Continuation) has not been overridden"` | Tinggi |
| `d7` | `kotlin.coroutines.intrinsics` | enum `COROUTINE_SUSPENDED/UNDECIDED/RESUMED` | Tinggi |
| `o7` | `kotlin.ranges` | `o7.a` toString `a + ".." + b` | Tinggi |
| `q7` | `kotlin.sequences` | `q7.j.y(Iterator, Function1)` pola Sequence | Sedang |
| `s7` | bucket campuran `kotlinx.coroutines` + Compose foundation | string `RESUME_TOKEN`, `$this$padding` dalam satu file 737 KB | Tinggi (bucket) |
| `t` | `kotlinx.coroutines.sync` | `t.m` pola Mutex (channel 16, suspend `a`) | Sedang |
| `c0` | `androidx.compose.runtime` | string `CompositionImpl`, `RecomposeScopeImpl`, `compositionLocalMap` | Tinggi |
| `n0` | `androidx.compose.ui` | `n0.l` toString `"Modifier"`, `BiasAlignment(...)` | Tinggi |
| `u` | `androidx.compose.foundation.layout` | `BoxWithConstraintsScopeImpl`, `Arrangement#Start`, `$this$height` | Tinggi |
| `e1` | `androidx.compose.ui.layout` | `e1.v.a(y, List, long)` pola MeasurePolicy | Tinggi |
| `g1` | `androidx.compose.ui.node` | setter density/layoutDirection/viewConfiguration untuk LayoutNode | Tinggi |
| `s0` | `androidx.compose.ui.graphics` | `SolidColor(value=`, `Color(`, `RectangleShape` | Tinggi |
| `w0` | `androidx.compose.ui.graphics.vector` | `"ImageVector.Builder is single use..."`, `pathData` | Tinggi |
| `b1` | `androidx.compose.ui.input.pointer` | `PointerInputChange(id=, uptimeMillis=, position=, pressed=...)` | Tinggi |
| `s` | `androidx.compose.foundation.gestures` | `"The press gesture was canceled."`, drag detector | Tinggi |
| `q` | `androidx.compose.animation.core` | `animateFloatAsState` pola (`typeConverter`, label `"WindowFade"`) | Tinggi |
| `p` | `androidx.compose.animation` | receiver AnimatedVisibility, `animationSpec` | Sedang |
| `r` | `androidx.compose.foundation` | `BorderStroke(width=, brush=`, ScrollState | Tinggi |
| `k0` | `androidx.compose.runtime.saveable` | cast message `androidx.compose.runtime.saveable.Saver<...RememberSaveableKt.rememberSaveable...>` | Tinggi |
| `v1` | `androidx.compose.ui.text.style` | enum `Left/Right/Center/Justify/Start/End` (TextAlign) | Tinggi |
| `p1` | `androidx.compose.ui.text.font` | `"Font weight can be in range [1, 1000]..."` | Tinggi |
| `w1` | `androidx.compose.ui.unit` | enum `Ltr/Rtl`, interface Density (`getDensity()`) | Tinggi |
| `a8` | `okhttp3` | string `kotlin.collections.List<okhttp3.Interceptor?>`, `sslSocketFactory == null` | Tinggi |
| `e8` | `okhttp3.internal.connection` | `"OkHttp "`, `originalRequest`, `web socket` | Tinggi |
| `d` | `androidx.appcompat.app` | `getSupportActionBar()`, string `androidx:appcompat` | Tinggi |
| `j` | `androidx.appcompat.widget` | `j.c0` AppCompatImageView (`getSupportImageTintList`) | Tinggi |
| `h2` | `androidx.core.app` | `ActivityCompat.requestPermissions` pola, `POST_NOTIFICATIONS` | Tinggi |
| `i2` | `androidx.core.content` | `checkOpNoThrow`, `OP_POST_NOTIFICATION` | Tinggi |
| `k3` | `androidx.navigation` | string `NavController's back stack`, `android-support-nav:controller:...` | Tinggi |
| `v4`,`i8`,`q4`,`a2`,`s4`,`a6`,`w4` | bucket utility synthetic campuran | method dari Kotlin/AndroidX/Material/OkHttp/Firebase dalam satu file | Tinggi (bucket) |

## A. Decryptor & mixer

| Obfuscated | Dugaan nama/peran | Bukti string/konteks | Keyakinan |
|---|---|---|---|
| `r6.a` | String decryptor generated (bukan class asli; pola string-encryption obfuscator) | field `String[] f7988a` berisi char terenkripsi; satu method `a(long)->String` mengekstrak panjang+char lewat mixer; 762 key di `strings-decrypted.json` terdekripsi dari pemanggilan ini; dipakai 8 file Nezuko + 6 file lain | Tinggi |
| `v4.d` | Bucket synthetic; di dalamnya `X(long)->long` = mixer/hash decryptor `r6.a`, `m/l/k(Object,String)` = `kotlin.jvm.internal.Intrinsics.checkNotNullParameter/checkNotNullExpressionValue`, `c(Object,Object)` = `Intrinsics.areEqual` | `r6.a` memanggil `d.X(...)` berulang; string `"Parameter specified as non-null is null: method ..., parameter ..."`; pemakaian Nezuko `d.m(state, "state")`, `v4.d.l(view, "requireViewById<View>(activity, viewId)")`; file 56 KB juga berisi method Material/OkHttp/coroutines | Tinggi (bucket) |

## B. Kode Nezuko sendiri yang ter-obfuscate

| Obfuscated | Dugaan nama/peran | Bukti string/konteks | Keyakinan |
|---|---|---|---|
| `x6.e` | `Utils`/Settings helper Nezuko (static) | string `/Android/data/com.nezukosamp.game/`, endpoint update, Discord, `files/SAMP/settings.json`, `samp_settings`, `chat_posx/chat_posy`, `127.0.0.1:7777`; method `getInt/getFloat/putInt/putFloat` pola `e("page_size")`, `d("chat_posx",350f)` | Tinggi |
| `x6.a` | Model server / parser `servers.json` | field dari JSON `files/name/path/size/url/gpu`; `a(JSONObject)->ArrayList` dipakai UpdateService | Tinggi |
| `x6.d` | Enum `GpuType` | constant `NONE/DXT/PVR/ETC`; log `"Restored GPU_TYPE from prefs: "` | Tinggi |
| `u6.d` | Enum status update | constant `Undefined/GameUpdateRequired/GameFilesUpdateRequired/Updated` | Tinggi |
| `u6.h` | Enum mode update service | constant `Undefined/CheckUpdate/DownloadGame/DownloadGameFiles` | Tinggi |
| `u6.g` | Enum mode UpdateActivity | constant `Undefined/GameUpdate`; dibaca dari intent extra `"mode"` | Tinggi |
| `u6.f` | Handler UpdateActivity (Messenger) | string `UpdateService.UPDATE_GAME`, `FINISH_UPDATE_GAME`, `Updating game files...` | Tinggi |
| `u6.k` | Callback OkHttp cek update | implements `a8.e`; string `app_server_status`, `game_version`, `client_url`, `lite_list_url`, `samp_list_url` | Tinggi |
| `u6.a` | Lambda klik navigasi (synthetic merged) | `onClick` switch; dipasang di MainActivity/ServersPageFragment untuk pindah fragment | Tinggi (synthetic) |
| `u6.b` | Lambda Runnable SplashActivity (synthetic merged) | `postDelayed(new b(this,i9),2500L)`, `runOnUiThread(new b(this,1))` | Tinggi (synthetic) |
| `v6.g` | Adapter daftar server (RecyclerView) | extends `androidx.recyclerview.widget.g0`; string `SAMPQuery`, `Address: `, `Gamemode: `, `Players: `, `samp_server`, `nick_name`; dipakai Favorite/HostedServersFragment | Tinggi |
| `v6.b` | Lambda editor-action server search (synthetic) | implements `TextView.OnEditorActionListener`, dipakai widget `c` | Sedang (synthetic) |
| `w6.a` | Lambda editor-action pencarian server (synthetic merged) | dipasang `setOnEditorActionListener(new a(this, editText, 0/1))` di Favorite/Hosted | Tinggi (synthetic) |
| `w6.e` | Lambda editor-action Dialog + settings (synthetic merged) | string `font_size`, `chat_posx/chat_posy/chat_sizex/chat_sizey` | Tinggi (synthetic) |
| `w6.d` | Lambda checkbox settings (synthetic merged) | string `aml_scripts`, `monet_scripts`, `modloader`, `modify_files`, `voice_chat`, `display_fps`, `cleo_scripts` | Tinggi (synthetic) |
| `w6.i` | TextWatcher settings (synthetic merged) | string sama `font_size/chat_posx/...`; `addTextChangedListener(new i(this,i9))` x5 | Tinggi (synthetic) |
| `t6.a`/`t6.c`/`t6.d`/`t6.g` | Lambda Runnable UI (synthetic merged) | memanggil `UI.lambda$addChatMessage$15`, `lambda$setScoreboardStats$4`, `lambda$setInputText$10` dll; nama lambda asli bocor dari jadx | Tinggi (synthetic) |
| `d.j` | Bucket Handler synthetic: AppCompat dialog handler + Handler Splash/Update Nezuko | case 0 = `DialogInterface.OnClickListener` WeakReference (AppCompat); case lain string `SplashActivity`, `Server down!`, `Versi client tidak didukung...`, `update_files_info` | Tinggi (bucket) |
| `b4.d` | Bucket ServiceConnection synthetic: controller service + koneksi UpdateService | case 0 string `com.bda.controller.IControllerService`; case 1/2 dipakai Splash/UpdateActivity `new d(1/2,this)` | Tinggi (bucket) |
| `com.nezukosamp.game.ui.widgets.c` | Lambda klik widget (synthetic merged) | implements `View.OnClickListener`, switch int; dipakai Dialog | Tinggi (synthetic) |
| `com.nezukosamp.game.ui.widgets.d` | Lambda klik DialogAdapter (synthetic) | implements `DialogAdapter.OnClickListener/OnDoubleClickListener` | Tinggi (synthetic) |
| `com.nezukosamp.game.ui.widgets.nezukomenu.a` | Lambda Runnable NezukoMenu (synthetic) | implements Runnable, switch int | Sedang (synthetic) |
| `com.nezukosamp.game.ui.widgets.adapter.a` | Lambda tambah server favorit (synthetic) | string `:7777`, `Successfully added server to favorites.`, `Invalid host. (Use format HOST:PORT or HOST)` | Tinggi (synthetic) |

## C. Kotlin stdlib & coroutines

| Obfuscated | Dugaan nama asli | Bukti string/konteks | Keyakinan |
|---|---|---|---|
| `y6.l` | `kotlin.Unit` | toString persis `"kotlin.Unit"`; singleton `f10897a` dikembalikan semua lambda | Tinggi |
| `i7.a` | `kotlin.jvm.functions.Function0` | `Object invoke()` tanpa argumen | Tinggi |
| `i7.c` | `kotlin.jvm.functions.Function1` | `Object invoke(Object)`; field `$onSelect`, `$onCheckedChange` | Tinggi |
| `i7.e` | `kotlin.jvm.functions.Function2` | `Object invoke(Object,Object)`; composable `(Composer,int)` | Tinggi |
| `i7.f` | `kotlin.jvm.functions.Function3` | `Object invoke(Object,Object,Object)`; receiver+Composer+changed | Tinggi |
| `j7.i` | `kotlin.jvm.internal.Lambda` | field `arity`, `getArity()`, toString via `renderLambdaToString(this)`; superclass semua lambda Nezuko | Tinggi |
| `j7.e` | `kotlin.jvm.internal.DefaultConstructorMarker` | class kosong; parameter terakhir konstruktor synthetic `NezukoSettingsState(..., e eVar)`, `NezukoMenu(..., e eVar)` | Tinggi |
| `j7.h` | Bucket synthetic (Compose animation/background + collections) | string `Crossfade`, `$this$background`, `Index ... is out of bounds. The list has ... elements.`; pemakaian `h.d(modifier, composer)` = Spacer, `h.l(modifier,color,shape)` = background | Tinggi (bucket) |
| `j7.v` | Bucket synthetic (coroutines + collections + socket) | string `kotlin.collections.MutableCollection`, `Scope cannot be cancelled because it does not have a job:`, `getsockname failed` | Tinggi (bucket) |
| `c7.e` | `kotlin.coroutines.Continuation` | `getContext()` + `resumeWith(Object)` | Tinggi |
| `e7.e` | `kotlin.coroutines.jvm.internal.DebugMetadata` | anotasi `@e(c="...NezukoComponentsKt$NezukoCustomSlider$2$1$1", f="NezukoComponents.kt", l={342}, m="invokeSuspend")` | Tinggi |
| `e7.i` | `kotlin.coroutines.jvm.internal.SuspendLambda` | extends `e7.a`, implements Function; superclass lambda suspend slider | Tinggi |
| `e7.a` | `kotlin.coroutines.jvm.internal.BaseContinuationImpl` | string `create(Continuation) has not been overridden`, `Debug metadata version mismatch. Expected: 1` | Tinggi |
| `d7.a` | `kotlin.coroutines.intrinsics.CoroutineSingletons` | enum `COROUTINE_SUSPENDED/UNDECIDED/RESUMED` | Tinggi |
| `o7.b` | `kotlin.ranges.ClosedRange` | interface kosong; tipe `$range` slider | Tinggi |
| `o7.a` | `kotlin.ranges.ClosedFloatingPointRange` | dua float, toString `start + ".." + endInclusive`, hashCode pola range kosong | Tinggi |
| `q7.j` | `kotlin.sequences.SequencesKt` (bucket) | `y(Iterator, Function1)->g`, `x(Iterator)->g` | Sedang |
| `q7.i` | `kotlin.sequences.SequencesKt` lanjutan (bucket) | extends `q7.j`; `z(f)->Object` = firstOrNull pola, dipakai ambil NavController dari sequence parent view | Sedang |
| `s7.z` | Bucket synthetic raksasa (737 KB): coroutines Job/Channel + Compose padding/border/clickable + emoji | string `RESUME_TOKEN`, `COMPLETING_WAITING_CHILDREN`, `Current context doesn't contain Job in it:`, `$this$padding`; pemakaian Nezuko `z.q(modifier,1,color,shape)`=border, `z.G/H(modifier,dp)`=padding, `z.v(...)`=clickable | Tinggi (bucket) |
| `s7.y` | `kotlinx.coroutines.CoroutineScope` | satu method `c7.j l()` = `getCoroutineContext()` mengembalikan Job/context | Sedang |
| `t.m` | `kotlinx.coroutines.sync.MutexImpl` | field channel `c0.a(0,16,1)`, suspend `a(k, Continuation)` pola lock | Sedang |

## D. Compose runtime

| Obfuscated | Dugaan nama asli | Bukti string/konteks | Keyakinan |
|---|---|---|---|
| `c0.m` | `androidx.compose.runtime.Composer` | interface kosong (method distrip/inline); parameter semua composable Nezuko, di-cast ke `c0.d0` | Tinggi |
| `c0.d0` | `androidx.compose.runtime.ComposerImpl` | string `null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl`, `createNode()/emitNode()/useNode()`, `Compose:recompose`, `Invalid restart scope` | Tinggi |
| `c0.e0` | Bucket `androidx.compose.runtime.CompositionLocalKt` + `ComposerKt` + effects | string `compositionLocalMap`, `providerValues`, `rememberManager`, `goo.gle/compose-feedback`; pemakaian `e0.z(value,policy)`=mutableStateOf, `e0.C(...)`=rememberUpdatedState, `e0.r(...)`=compositionLocalOf, `e0.H(changed)` | Tinggi (bucket) |
| `c0.s2` | `androidx.compose.runtime.State` | satu method `getValue()`; field `$currentState$delegate` | Tinggi |
| `c0.j1` | `androidx.compose.runtime.MutableState` | extends `c0.s2`; delegate `$selectedSubTab$delegate` yang bisa di-set | Tinggi |
| `c0.n2` | `androidx.compose.runtime.SnapshotMutableStateImpl` | toString `"MutableState(value=...)"`, field policy; `((n2)state).a(value)` = setValue | Tinggi |
| `c0.m1` | `androidx.compose.runtime.ParcelableSnapshotMutableState` | extends `n2` implements Parcelable; string `Only known types of MutableState's SnapshotMutationPolicy are supported` | Tinggi |
| `c0.v2` | `androidx.compose.runtime.StructuralEqualityPolicy` | toString persis `"StructuralEqualityPolicy"`; singleton dipakai `mutableStateOf(..., v2.f2645a)` | Tinggi |
| `c0.l` | Holder `androidx.compose.runtime.ComposerKt` (Empty sentinel) | field `f2533s = new s5.e(7)` dibandingkan `rememberedValue() == eVar` | Tinggi |
| `s5.e` | Bucket synthetic; case 7 = `Composer.Empty` sentinel | switch int; toString case tertentu `"Empty"`; case lain snapshot/emoji | Tinggi (bucket) |
| `c0.s1` | `androidx.compose.runtime.CompositionLocal` | string `defaultFactory`; tipe `LocalActiveDraggingSlider`, `LocalDraggingChanged` | Tinggi |
| `c0.t2` | `androidx.compose.runtime.StaticCompositionLocal` | extends `s1`; semua Local* di `androidx.compose.ui.platform.f1` bertipe ini | Tinggi |
| `c0.t1` | `androidx.compose.runtime.ProvidedValue` | field `compositionLocal`+value+boolean; array `t1[2]` untuk CompositionLocalProvider | Tinggi |
| `c0.u1` | `androidx.compose.runtime.RecomposeScopeImpl` | dikembalikan `d0Var.s()` = `endRestartGroup()`; field block Function2 | Tinggi |
| `c0.u0` | `androidx.compose.runtime.DisposableEffectImpl` | field effect Function1; `d0Var2.e0(new u0(aVar))` pola DisposableEffect | Sedang |
| `c0.e` | `androidx.compose.runtime.Applier` | method insert/remove/move/clear pola applier; cek `composer.f2429a instanceof c0.e` sebelum emit node | Tinggi |
| `c0.r1` | Bucket synthetic (path builder vector) | method `d(float x6)`=curveTo, `g/h`=lineTo pola Path; dipakai bangun ikon `Filled.Refresh` | Sedang (bucket) |
| `k0.h` | Holder `LocalSaveableStateRegistry` | field `t2 f5748a`; dibaca `composer.k(h.f5748a)` lalu cast `k0.d` | Tinggi |
| `k0.d` | `androidx.compose.runtime.saveable.SaveableStateRegistry` | method `a(Object)`, `Map b()`, `c(String)`, `d(String, Function0)` pola registry | Tinggi |
| `k0.k` | `androidx.compose.runtime.saveable.Saver` | dua field Function2/Function1 (save/restore); cast message menyebut `saveable.Saver<...>` | Tinggi |
| `k0.b` | `androidx.compose.runtime.saveable.SaverScope` | class kosong dibuat di `k0.c.invoke()` sebelum `saver.save(scope, value)` | Sedang |
| `k0.c` | Lambda rememberSaveable (synthetic) | invoke membaca saver+state lalu `kVar.f5751a.invoke(new b(), value)` | Tinggi (synthetic) |
| `k0.e` | `SaveableStateRegistry.Entry` (inner) | field registry+key+Function0 | Sedang |
| `k0.a` | Disposable unregister saveable entry (synthetic) | `a()` menghapus key dari LinkedHashMap registry | Sedang (synthetic) |
| `j0.a` | `androidx.compose.runtime.internal.ComposableLambda` (interface gabungan) | extends Function1..4 sekaligus | Tinggi |
| `j0.b` | `androidx.compose.runtime.internal.ComposableLambdaImpl` | cast message `kotlin.Function3<@[ParameterName(name='p1')] Any?, @[ParameterName(name='c')] androidx.compose.runtime.Composer, @[ParameterName(name='changed')] Int, Any?>`; dibuat `q4.a.C(composer, key, lambda)` | Tinggi |
| `q4.a` | Bucket synthetic raksasa (550 KB): Compose runtime + AndroidX animator/typeface | string `composer`, `block`, `TypefaceCompatUtil`, `Unknown animator name:`; pemakaian `q4.a.C(...)`=composableLambda, `q4.a.b(...)`=AnimatedVisibility | Tinggi (bucket) |
| `a2.a` | Bucket synthetic (StringBuilder + ConstraintLayout + Compose) | method `r(String)->StringBuilder`, `q(StringBuilder,String,String)` pola `$$ExternalSyntheticOutline`; string `HORIZONTAL_DIMENSION` | Tinggi (bucket) |

## E. Compose UI / foundation / material3

| Obfuscated | Dugaan nama asli | Bukti string/konteks | Keyakinan |
|---|---|---|---|
| `n0.o` | `androidx.compose.ui.Modifier` | interface `c(o)->o` (then), `h(Object,Function2)`, `n(Function1)` pola Modifier.Element | Tinggi |
| `n0.l` | `androidx.compose.ui.Modifier$Companion` (Modifier kosong) | toString persis `"Modifier"`, singleton `f6638s` titik awal semua rantai modifier Nezuko | Tinggi |
| `n0.a` | `androidx.compose.ui.Alignment$Companion` | field BiasAlignment (-1,-1),(-1,0),(0,0),(1,0),(1,1) + Vertical/Horizontal | Tinggi |
| `n0.g` | `androidx.compose.ui.BiasAlignment` | toString `BiasAlignment(horizontalBias=, verticalBias=` | Tinggi |
| `n0.f` | `androidx.compose.ui.Alignment$Vertical` | toString `Vertical(bias=` | Tinggi |
| `u.w` | `androidx.compose.foundation.layout.ColumnScope` | receiver content SectionCard (`$this$SectionCard`, Function3) | Sedang |
| `u.x` | `ColumnScopeInstance` | singleton implements `u.w` | Sedang |
| `u.r` | `androidx.compose.foundation.layout.BoxWithConstraintsScope` | parameter `"$this$BoxWithConstraints"` | Tinggi |
| `u.s` | `BoxWithConstraintsScopeImpl` | toString `BoxWithConstraintsScopeImpl(density=, constraints=` | Tinggi |
| `u.k0` | Bucket `SizeModifierKt` (Modifier.size/width/height) | string `$this$height`, `$this$size`, `$this$width`; `k0.c(modifier,2)`=height(2.dp) Spacer, `k0.d(modifier,12)`=size(12.dp) ikon | Tinggi (bucket) |
| `u.h` | `androidx.compose.foundation.layout.Arrangement` (holder) | field Start/Center/End; method arrange `a..e(int,int[],int[],boolean)` | Tinggi |
| `u.c` | `Arrangement$Start` | toString `Arrangement#Start` | Tinggi |
| `u.e` | `Arrangement$SpacedAligned` | toString `Arrangement#spacedAligned(`; `new u.e(2f)` = spacedBy(2.dp) | Tinggi |
| `u.j0` | Bucket `RowKt` | string `horizontalArrangement`; `j0.a(arrangement, alignment, composer)->MeasurePolicy` | Tinggi (bucket) |
| `u.o` | Bucket `BoxKt` | string `modifier`, `alignment`; `o.b(alignment, propagate, composer)`, `o.a(modifier,composer,0)`=Box | Tinggi (bucket) |
| `u.v` | Bucket `ColumnKt` | `u.v.a(arrangement, composer)->MeasurePolicy` | Sedang (bucket) |
| `u.a0` | Modifier weight/fill element (`LayoutWeightImpl` varian) | string `$this$measure`, `direction`; field int+float, `new a0(1,0.8f,...)` | Sedang |
| `u.b0` | `LayoutWeightImpl` | toString `LayoutWeightImpl(weight=, fill=` | Tinggi |
| `u.c0` | `OffsetModifier` | toString `OffsetModifier(x=, y=, rtlAware=` | Tinggi |
| `u.d0` | Lambda Modifier.then synthetic | extends Lambda Function1, string `$this$$receiver` | Sedang (synthetic) |
| `e1.v` | `androidx.compose.ui.layout.MeasurePolicy` | `w a(y, List, long)` = measure(MeasureScope, measurables, constraints) | Tinggi |
| `w1.b` | `androidx.compose.ui.unit.Density` | `getDensity()`, konversi dp/sp/px `E/r/s/D/g/k/p` | Tinggi |
| `w1.i` | `androidx.compose.ui.unit.LayoutDirection` | enum `Ltr/Rtl` | Tinggi |
| `w1.a` | `androidx.compose.ui.unit.Constraints` | toString `Constraints(minWidth=, maxWidth=, minHeight=, maxHeight=` | Tinggi |
| `s0.r` | `androidx.compose.ui.graphics.Color` (holder konstanta) | toString `Color(`, field long warna; `r.f8398c` dipakai warna ikon/teks | Tinggi |
| `s0.g0` | `androidx.compose.ui.graphics.SolidColor` | toString `SolidColor(value=` | Tinggi |
| `s0.z` | Bucket graphics (Shape holder + canvas/matrix) | field `f8414a` = RectangleShape; string `insertReorderBarrier`, `canvas` | Tinggi (bucket) |
| `r.l0` | `androidx.compose.ui.graphics.RectangleShape` | toString persis `RectangleShape`; nilai `s0.z.f8414a` | Tinggi |
| `r.s` | `androidx.compose.foundation.BorderStroke` | toString `BorderStroke(width=, brush=` | Tinggi |
| `r.y1` | Bucket synthetic (Dp/TextUnit + LayoutNode emit) | string `Only Sp can convert to Px`, `DpSize is unspecified`, `invalid weight 1.0; must be greater than zero`; `y1.p()/q()`=fillMaxWidth/Height pola | Tinggi (bucket) |
| `r.j2` | `androidx.compose.foundation.ScrollState` | field saver `f7626i`, value int, animateScroll suspend `d(int,Function2,Continuation)` | Tinggi |
| `r.h2` | Lambda `Modifier.verticalScroll` composed (synthetic) | string `$this$composed`, `overscrollEffect`; dipasang `h.m(modifier, t.M, new h2(scrollState,...))` | Sedang (synthetic) |
| `r.c2` | Lambda synthetic (scroll/remember) | Function0 `new c2(0)` di rememberSaveable DisplayCategoryPanel | Rendah (synthetic) |
| `w.f` | Holder `RoundedCornerShape` factory | `f.a(float)->e` dipanggil `w.f.a(6f)` sebagai shape background/border; singleton `f9404a` | Tinggi |
| `g1.m` | Interface node Compose UI (LayoutNode-related) | interface kosong, companion `g1.l`; hanya diimplementasi LayoutNode `g1.i0` | Sedang |
| `g1.l` | Companion LayoutNode: factory + setter lambda | field factory Function0 + setter measurePolicy/density/layoutDirection/viewConfiguration/modifier | Tinggi |
| `g1.k` | Lambda factory LayoutNode (synthetic merged) | invoke mengembalikan `new i0(true/false,...)` / LinkedHashMap | Tinggi (synthetic) |
| `g1.j` | Lambda setter LayoutNode (synthetic merged) | invoke case 0 set density `"$this$null"`, case lain layoutDirection/viewConfiguration | Tinggi (synthetic) |
| `androidx.compose.ui.platform.f1` | `AndroidCompositionLocalsKt` holder | 18 field StaticCompositionLocal; string `owner`, `uriHandler`, `CompositionLocal ... not present` | Tinggi |
| `androidx.compose.ui.platform.f1.f973e` | `LocalDensity` | dibaca cast `w1.b` (Density) | Tinggi |
| `androidx.compose.ui.platform.f1.f979k` | `LocalLayoutDirection` | dibaca cast `w1.i` (Ltr/Rtl) | Tinggi |
| `androidx.compose.ui.platform.f1.f984p` | `LocalViewConfiguration` | dibaca cast `h2` | Tinggi |
| `androidx.compose.ui.platform.h2` | `androidx.compose.ui.platform.ViewConfiguration` | method float/long pola touchSlop/longPressTimeout/doubleTapTimeout | Sedang |
| `androidx.compose.ui.platform.e1` | `androidx.compose.ui.platform.ComposeView` | extends AbstractComposeView; `setContent(Function2)`, `getShouldCreateCompositionOnAttachedToWindow()`; field `composeView` NezukoMenu | Tinggi |
| `androidx.compose.ui.platform.t` | Lambda synthetic merged platform | 20 singleton Function1; `t.M` dipakai key composed verticalScroll | Tinggi (synthetic) |
| `androidx.compose.material3.n` | Bucket `IconKt` | string `painter`, `imageVector`; `n.b(icon, "Reset"/"Close"/"Menu Icon", modifier, tint, composer, ...)` | Tinggi (bucket) |
| `androidx.compose.material3.c0` | Bucket `TextKt` (257 KB inlined) | `c0.b(String, modifier, color, fontSize, ..., composer, ...)` = Text; string `value/content/text` | Tinggi (bucket) |
| `androidx.compose.material3.c` | `androidx.compose.material3.ColorScheme` | toString `ColorScheme(primary=, onPrimary=, primaryContainer=, ... scrim=` | Tinggi |
| `androidx.compose.material3.g` | Bucket `MaterialThemeKt` | `g.a(colorScheme, typography/shapes, content, composer,...)` dipanggil NezukoStateKt | Tinggi (bucket) |
| `b0.a` | Holder warna Material3 (`ColorScheme` token) | deretan `static final long` warna diisi ke konstruktor `material3.c` | Sedang |
| `p1.l` | `androidx.compose.ui.text.font.FontWeight` | toString `FontWeight(weight=`, string range [1,1000]; `p1.l.f7034x/f7031u` = Bold/Normal pola | Tinggi |
| `v1.k` | `androidx.compose.ui.text.style.TextAlign` | constant `Left/Right/Center/Justify/Start/End/Invalid` | Tinggi |
| `w0.e` | `androidx.compose.ui.graphics.vector.ImageVector` | field name/defaultWidth/Height/viewport; tipe `icon` NezukoSidebarTab/DisplaySubTab | Tinggi |
| `w0.d` | `ImageVector.Builder` | string `ImageVector.Builder is single use...`; `new d("Filled.Refresh")`, `d.a(builder, path, brush)`, `b()->e` build | Tinggi |
| `w0.b1` | Holder synthetic vector (statik kosong) | hanya `static int f9434a=0`, static init menyentuh Color | Rendah (synthetic) |
| `w0.m` | `PathSegment` ReflectiveCurveTo | toString `ReflectiveCurveTo(x1=, y1=, x2=, y2=` | Tinggi |
| `b1.w` | `androidx.compose.ui.input.pointer.PointerInputScope` | interface extends Density; receiver lambda detectDragGestures | Tinggi |
| `b1.q` | `PointerInputChange` | toString `PointerInputChange(id=, uptimeMillis=, position=, pressed=, pressure=, ... type= Touch/Mouse/Stylus/Eraser)` | Tinggi |
| `b1.h0` | Bucket `Modifier.pointerInput` | `h0.b(modifier, key1, key2, block)` dipasang di slider Nezuko | Tinggi (bucket) |
| `s.t0` | `androidx.compose.foundation.gestures.DragGestureDetector` scope (AwaitPointerEventScope pola) | interface extends Density; receiver `m41invoked4ec7I(t0, long, Continuation)` | Sedang |
| `s.x0` | Implementasi AwaitPointerEventScope | string `The press gesture was canceled.`, method await suspend `a/b/c(Continuation)` | Sedang |
| `s.e0` | Lambda detectDragGestures (synthetic) | Function3 suspend, singleton `s.w2.f8300a` | Sedang (synthetic) |
| `s.u2` | Lambda coroutine gesture slider (synthetic) | SuspendLambda Function2, dipakai `v.h(new u2(...), continuation)` | Sedang (synthetic) |
| `s.u` | Lambda coroutine gesture slider (synthetic) | SuspendLambda Function2, dipakai `z.n(scope, new u(...), continuation)` | Sedang (synthetic) |
| `s.w2` | Bucket `DragGestureDetectorKt` | method suspend `a/b/d(PointerInputScope,...)` pola detectDragGestures | Sedang (bucket) |
| `s.q` | Synthetic gesture (velocity/offset) | `a(float,float)->long` | Rendah |
| `s.w` | Bucket `TapGestureDetectorKt` | method suspend `a(scope,long,int,...)`, `b(scope,long,...)` pola detectTapGestures | Sedang (bucket) |
| `q.g` | Bucket `AnimateAsStateKt` | string `typeConverter`; `g.a(0.05f/1f, tween(150), "WindowFade", composer)` = animateFloatAsState | Tinggi (bucket) |
| `q.e0` | `androidx.compose.animation.core.MutableTransitionState` | tiga field MutableState (current/target/isRunning pola); field `$transitionState` | Tinggi |
| `p.k` | `androidx.compose.animation.AnimatedVisibilityScope` | receiver Function3 content AnimatedVisibility | Sedang |
| `p.y` | Bucket `EnterExitTransition` factory | string `animationSpec`; `y.a(tween(250),2)`/`y.b(tween(200),2)` = fadeIn/fadeOut pola | Sedang (bucket) |

## F. AndroidX (non-Compose)

| Obfuscated | Dugaan nama asli | Bukti string/konteks | Keyakinan |
|---|---|---|---|
| `d.p` | `androidx.appcompat.app.AppCompatActivity` | method `getSupportActionBar()`, `setSupportActionBar` pola, `onSupportNavigateUp()`; superclass Main/Splash/UpdateActivity | Tinggi |
| `d.m` | `androidx.appcompat.app.AppCompatDialog` | extends ComponentDialog, `getDelegate()`, `setContentView` overload; dibuat `p0Var.a()` | Tinggi |
| `d.i` | `androidx.appcompat.app.AlertDialog$Builder` params (`AlertController.AlertParams`) | field context/inflater/icon/title/message/buttons/listener; string `layout_inflater` | Tinggi |
| `androidx.fragment.app.r` | `androidx.fragment.app.Fragment` | string `Fragment ... not attached to an activity.`, `getViewLifecycleOwner()`, `android:support:fragments`; superclass semua fragment launcher | Tinggi |
| `androidx.recyclerview.widget.g0` | `androidx.recyclerview.widget.RecyclerView$Adapter` | method `onCreateViewHolder/onBindViewHolder/getItemCount/notifyItemInserted...`, string `RV OnBindView` | Tinggi |
| `androidx.recyclerview.widget.h1` | `RecyclerView$ViewHolder` | field `itemView`, string `itemView may not be null`, `isRecyclable decremented below 0` | Tinggi |
| `androidx.recyclerview.widget.l` | `androidx.recyclerview.widget.DividerItemDecoration` | string `DividerItem`, `Invalid orientation. It should be either HORIZONTAL or VERTICAL` | Tinggi |
| `androidx.recyclerview.widget.p0` | Bucket synthetic (AlertDialog builder + RecyclerView) | method `k/l/m(String, OnClickListener)`, `n(CharSequence)`, `a()->d.m` pola AlertDialog.Builder; dipakai `new p0(fragment.B())` | Tinggi (bucket) |
| `androidx.recyclerview.widget.r0` | `RecyclerView$LayoutManager` | string `Added View has RecyclerView as parent...`, method layout/scroll; field `recyclerView.E` | Tinggi |
| `androidx.activity.b` | Lambda Runnable synthetic merged (banyak library) | switch int; `runOnUiThread(new b(17,this))`, `post(new b(18, dialogAdapter))` | Tinggi (synthetic) |
| `j.c0` | `androidx.appcompat.widget.AppCompatImageView` | `getSupportImageTintList/Mode`, `getSupportBackgroundTintList`; tipe star_1..star_6 WantedLevel | Tinggi |
| `h2.g` | `androidx.core.app.ActivityCompat` | `d(Activity,String[],int)` = requestPermissions; string `Permission request for permissions ... must not contain null or empty values` | Tinggi |
| `h2.d` | Bucket `ActivityCompat.requireViewById` | `a(Activity,int)->T`; string pemakaian `requireViewById<View>(activity, viewId)` | Tinggi |
| `h2.m` | `androidx.core.app.ComponentActivity` | extends Activity, `getExtraData/putExtraData`, dumpable `--list-dumpables` | Tinggi |
| `i2.h` | `androidx.core.content.ContextCompat` | `a(Context,String)->int` checkSelfPermission; string `checkOpNoThrow`, `OP_POST_NOTIFICATION` | Tinggi |
| `k3.a0` | `androidx.navigation.NavController` | string `NavController's back stack`, `You must call setGraph() before calling getGraph()`, `android-support-nav:controller:deepLinkIds` | Tinggi |
| `k3.b` | Lambda synthetic NavOptions (merged) | string `$this$anim`, `$this$popUpTo`, `$this$navOptions`, `destination` | Tinggi (synthetic) |
| `i8.l` | Bucket synthetic (databinding + Parcel + zip + OkHttp TLS + Nav) | string `mOverlapAnchor`, `PopupWindowCompatApi21`, `does not have a NavController set`, `TLS_NULL_WITH_NULL_NULL`; pemakaian databinding `l.h(view,id)` = findViewById generated | Tinggi (bucket) |
| `i8.d` | Bucket synthetic (emoji2 + Compose animation + Material motion) | string `androidx.content.action.LOAD_EMOJI_FONT`, `emojicompat-emoji-font`, `cubic-bezier`, `Filled.DisplaySettings`; `d.B()` = ikon DisplaySettings, `d.Z(150,null,6)` = tween | Tinggi (bucket) |
| `i8.n` | `okhttp3.internal.platform.Platform` | string `Conscrypt`, `OpenJSSE`, `org.eclipse.jetty.alpn.ALPN`, `No System TLS:`; singleton `n.f5268a` | Tinggi |
| `q1.j` | Lambda Runnable synthetic merged | string `FragmentStrictMode`, `Policy violation with PENALTY_DEATH in`; `view.post(new j(this,10,view))` HeightProvider | Tinggi (synthetic) |
| `f6.a` | Lambda synthetic merged (InputConnectionCompat + refresh) | string `androidx.core.view.extra.INPUT_CONTENT_INFO`; `setOnRefreshListener(new f6.a(3/4,this))` | Tinggi (synthetic) |
| `d2.d` | `androidx.constraintlayout.widget.ConstraintLayout$LayoutParams` | extends MarginLayoutParams, `resolveLayoutDirection` | Sedang |

## G. OkHttp, PRDownloader, Firebase/GMS

| Obfuscated | Dugaan nama asli | Bukti string/konteks | Keyakinan |
|---|---|---|---|
| `a8.r` | `okhttp3.HttpUrl` | field scheme/username/password/host/port/pathSegments/query/fragment; string `https`, charset encode URL | Tinggi |
| `a8.u` | `okhttp3.OkHttpClient` | field dispatcher/proxySelector/socketFactory/sslSocketFactory/trustManager/interceptors/timeout; string `Null interceptor:`, `certificateChainCleaner == null`; `new u()` di UpdateService | Tinggi |
| `a8.w` | `okhttp3.Request$Builder` | field url/method/body/headers; string `method ... must have a request body.`, `ws:/wss:/https:/http:`; `wVar.a()` build request | Tinggi |
| `e8.i` | `okhttp3.internal.connection.RealCall` | field client/originalRequest/executed/canceled; string `Canceled`, `web socket`; `new i(client, request, false)` | Tinggi |
| `e8.f` | `okhttp3.internal.connection.RealCall$AsyncCall` | implements Runnable, string `OkHttp `, `Callback failure for`, `canceled due to` | Tinggi |
| `f6.b` | `okhttp3.Dispatcher` (bucket, tercampur Firebase Component) | string `Dispatcher`, `Call wasn't in-flight!`, `readyAsyncCalls.iterator()`, `executor rejected`; field client `f482s` | Tinggi (bucket) |
| `f4.a` | PRDownloader `DownloadRequest` builder | string `Range`, `bytes=%d-`, `PRDownloader`, `User-Agent`; `new f4.a()` UpdateService | Tinggi |
| `g4.a` | PRDownloader config/factory holder | `a()->e4.b`, `b()->f4.a` | Sedang |
| `d4.a` | PRDownloader singleton holder | `a()->a` | Rendah |
| `i4.a` | PRDownloader file task Runnable | string `.temp` | Sedang |
| `y3.z` | Bucket synthetic GMS/Firebase + PRDownloader DB | string `prdownloader.db`, `SELECT * FROM prdownloader WHERE id =`, `GmsClient`, `mServiceBroker is null` | Tinggi (bucket) |
| `g4.b` | Firebase Installations / GMS bucket | string `generatefid.lock`, `CrossProcessLock`, `registerTriggerAsync failed with throwable` | Sedang (bucket) |
| `w4.c6` | Bucket synthetic (Firebase Analytics + AndroidX drawable + coroutines) | string `ga_conversion`, `engagement_time_msec`, `ad_event_id`; pemakaian Nezuko hanya `c6.w(obj)` = throwOnFailure/Result check coroutine | Tinggi (bucket) |
| `s4.h` | Bucket synthetic (Compose unit + Parcel + Firebase + drawable) | pemakaian `h.K(9.5d)`/`h.L(11)` = sp/dp factory; isi file campuran SQLite/Parcel/XmlPullParser | Tinggi (bucket) |
| `a6.b` | Bucket synthetic (OkHttp headers + Compose text + Material) | string `Cache-Control`, `paragraphInfoList`, `Filled.Tune` | Tinggi (bucket) |

## Yang tidak terpulihkan

- Nama asli class synthetic hasil lambda-merging/utility-merging R8: memang tidak
  pernah ada sebagai satu class di source; yang bisa dipulihkan hanya perannya.
- Nama method/field obfuscated di dalam bucket (mis. `v4.d.X` mixer, `s7.z.q` border):
  peran bisa ditebak dari konteks, nama aslinya tidak.
- Class obfuscated yang tidak dirujuk kode Nezuko (mayoritas dari 3.149 file
  berpackage obfuscated) tidak dipetakan di sini; cakupan file ini hanya yang
  dipakai `com.nezukosamp`.
