package kotlin;

import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Arrays;
import kotlin.AbstractC3818e0;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: renamed from: ix.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Marker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u008a\u0002\u0010\"\u001a\u00020\u001c2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f0\u00192\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c0\u00192\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c0\u00192\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c0\u00192\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0 H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a°\u0002\u0010)\u001a\u00020\u001c2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f0\u00192\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c0\u00192\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c0\u00192\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c0\u00192\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00192\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0019H\u0003ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, d2 = {"", "key", "Lcom/google/android/gms/maps/model/LatLng;", "position", "Lix/b2;", "d", "(Ljava/lang/String;Lcom/google/android/gms/maps/model/LatLng;Lz3/q;II)Lix/b2;", "", "", "keys", "state", "", "alpha", "Lu4/e;", "anchor", "", "draggable", "flat", "infoWindowAnchor", "rotation", "snippet", "tag", OTUXParamsKeys.OT_UX_TITLE, "visible", "zIndex", "Lkotlin/Function1;", "Lkr/h;", "onClick", "Ll30/j0;", "onInfoWindowClick", "onInfoWindowClose", "onInfoWindowLongClick", "Lkotlin/Function0;", "content", "a", "([Ljava/lang/Object;Lix/b2;FJZZJFLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;ZFLz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/p;Lz3/q;III)V", "contentDescription", "Lkr/b;", "icon", "infoWindow", "infoContent", "b", "(Ljava/lang/String;Lix/b2;FJZZLkr/b;JFLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;ZFLz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/q;Lz30/q;Lz3/q;III)V", "maps-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2343z1 {

    /* JADX INFO: renamed from: ix.z1$a */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.jvm.internal.u implements z30.l<kr.h, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f40402b = new a();

        a() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(kr.h it) {
            kotlin.jvm.internal.s.i(it, "it");
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: ix.z1$a0 */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lix/a2;", "Lkotlin/Function1;", "Lkr/h;", "Ll30/j0;", "it", "a", "(Lix/a2;Lz30/q;)V"}, k = 3, mv = {1, 9, 0})
    static final class a0 extends kotlin.jvm.internal.u implements z30.p<C2261a2, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a0 f40403b = new a0();

        a0() {
            super(2);
        }

        public final void a(C2261a2 update, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            kotlin.jvm.internal.s.i(update, "$this$update");
            update.n(qVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, ? extends j0> qVar) {
            a(c2261a2, qVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$b */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.jvm.internal.u implements z30.l<kr.h, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f40404b = new b();

        b() {
            super(1);
        }

        public final void a(kr.h it) {
            kotlin.jvm.internal.s.i(it, "it");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            a(hVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$b0 */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "", "it", "Ll30/j0;", "a", "(Lix/a2;F)V"}, k = 3, mv = {1, 9, 0})
    static final class b0 extends kotlin.jvm.internal.u implements z30.p<C2261a2, Float, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b0 f40405b = new b0();

        b0() {
            super(2);
        }

        public final void a(C2261a2 set, float f11) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().f(f11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, Float f11) {
            a(c2261a2, f11.floatValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$c */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.jvm.internal.u implements z30.l<kr.h, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f40406b = new c();

        c() {
            super(1);
        }

        public final void a(kr.h it) {
            kotlin.jvm.internal.s.i(it, "it");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            a(hVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$c0 */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "Lu4/e;", "it", "Ll30/j0;", "a", "(Lix/a2;J)V"}, k = 3, mv = {1, 9, 0})
    static final class c0 extends kotlin.jvm.internal.u implements z30.p<C2261a2, u4.e, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c0 f40407b = new c0();

        c0() {
            super(2);
        }

        public final void a(C2261a2 set, long j11) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().g(u4.e.m(j11), u4.e.n(j11));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, u4.e eVar) {
            a(c2261a2, eVar.getPackedValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$d */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.jvm.internal.u implements z30.l<kr.h, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f40408b = new d();

        d() {
            super(1);
        }

        public final void a(kr.h it) {
            kotlin.jvm.internal.s.i(it, "it");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            a(hVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$d0 */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "", "it", "Ll30/j0;", "a", "(Lix/a2;Z)V"}, k = 3, mv = {1, 9, 0})
    static final class d0 extends kotlin.jvm.internal.u implements z30.p<C2261a2, Boolean, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d0 f40409b = new d0();

        d0() {
            super(2);
        }

        public final void a(C2261a2 set, boolean z11) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().h(z11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, Boolean bool) {
            a(c2261a2, bool.booleanValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$e */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ int A;
        final /* synthetic */ int B;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object[] f40410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2265b2 f40411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f40412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f40413e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f40414f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f40415g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f40416h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f40417i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f40418j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Object f40419k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f40420l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f40421m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ float f40422n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, Boolean> f40423o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, j0> f40424p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, j0> f40425q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, j0> f40426r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, j0> f40427x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ int f40428y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Object[] objArr, C2265b2 c2265b2, float f11, long j11, boolean z11, boolean z12, long j12, float f12, String str, Object obj, String str2, boolean z13, float f13, z30.l<? super kr.h, Boolean> lVar, z30.l<? super kr.h, j0> lVar2, z30.l<? super kr.h, j0> lVar3, z30.l<? super kr.h, j0> lVar4, z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, int i11, int i12, int i13) {
            super(2);
            this.f40410b = objArr;
            this.f40411c = c2265b2;
            this.f40412d = f11;
            this.f40413e = j11;
            this.f40414f = z11;
            this.f40415g = z12;
            this.f40416h = j12;
            this.f40417i = f12;
            this.f40418j = str;
            this.f40419k = obj;
            this.f40420l = str2;
            this.f40421m = z13;
            this.f40422n = f13;
            this.f40423o = lVar;
            this.f40424p = lVar2;
            this.f40425q = lVar3;
            this.f40426r = lVar4;
            this.f40427x = pVar;
            this.f40428y = i11;
            this.A = i12;
            this.B = i13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            Object[] objArr = this.f40410b;
            C2343z1.a(Arrays.copyOf(objArr, objArr.length), this.f40411c, this.f40412d, this.f40413e, this.f40414f, this.f40415g, this.f40416h, this.f40417i, this.f40418j, this.f40419k, this.f40420l, this.f40421m, this.f40422n, this.f40423o, this.f40424p, this.f40425q, this.f40426r, this.f40427x, interfaceC3901q, C3905q3.a(this.f40428y | 1), C3905q3.a(this.A), this.B);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$e0 */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e0 extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ z30.q<kr.h, InterfaceC3901q, Integer, j0> A;
        final /* synthetic */ int B;
        final /* synthetic */ int C;
        final /* synthetic */ int D;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f40429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2265b2 f40430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f40431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f40432e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f40433f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f40434g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ kr.b f40435h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f40436i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f40437j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f40438k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Object f40439l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f40440m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f40441n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ float f40442o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, Boolean> f40443p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, j0> f40444q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, j0> f40445r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, j0> f40446x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ z30.q<kr.h, InterfaceC3901q, Integer, j0> f40447y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e0(String str, C2265b2 c2265b2, float f11, long j11, boolean z11, boolean z12, kr.b bVar, long j12, float f12, String str2, Object obj, String str3, boolean z13, float f13, z30.l<? super kr.h, Boolean> lVar, z30.l<? super kr.h, j0> lVar2, z30.l<? super kr.h, j0> lVar3, z30.l<? super kr.h, j0> lVar4, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, j0> qVar, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, j0> qVar2, int i11, int i12, int i13) {
            super(2);
            this.f40429b = str;
            this.f40430c = c2265b2;
            this.f40431d = f11;
            this.f40432e = j11;
            this.f40433f = z11;
            this.f40434g = z12;
            this.f40435h = bVar;
            this.f40436i = j12;
            this.f40437j = f12;
            this.f40438k = str2;
            this.f40439l = obj;
            this.f40440m = str3;
            this.f40441n = z13;
            this.f40442o = f13;
            this.f40443p = lVar;
            this.f40444q = lVar2;
            this.f40445r = lVar3;
            this.f40446x = lVar4;
            this.f40447y = qVar;
            this.A = qVar2;
            this.B = i11;
            this.C = i12;
            this.D = i13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2343z1.b(this.f40429b, this.f40430c, this.f40431d, this.f40432e, this.f40433f, this.f40434g, this.f40435h, this.f40436i, this.f40437j, this.f40438k, this.f40439l, this.f40440m, this.f40441n, this.f40442o, this.f40443p, this.f40444q, this.f40445r, this.f40446x, this.f40447y, this.A, interfaceC3901q, C3905q3.a(this.B | 1), C3905q3.a(this.C), this.D);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$f */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, j0> f40448b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
            super(2);
            this.f40448b = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 11) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(710508096, i11, -1, "com.google.maps.android.compose.MarkerComposable.<anonymous> (Marker.kt:245)");
            }
            this.f40448b.invoke(interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$f0 */
    /* JADX INFO: compiled from: Composables.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "T", "Lz3/d;", "E", "invoke", "()Ljava/lang/Object;", "androidx/compose/runtime/ComposablesKt$ComposeNode$1", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class f0 extends kotlin.jvm.internal.u implements z30.a<C2261a2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f40449b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(z30.a aVar) {
            super(0);
            this.f40449b = aVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ix.a2, java.lang.Object] */
        @Override // z30.a
        public final C2261a2 invoke() {
            return this.f40449b.invoke();
        }
    }

    /* JADX INFO: renamed from: ix.z1$g */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.jvm.internal.u implements z30.l<kr.h, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f40450b = new g();

        g() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(kr.h it) {
            kotlin.jvm.internal.s.i(it, "it");
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: ix.z1$g0 */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lix/b2;", "a", "()Lix/b2;"}, k = 3, mv = {1, 9, 0})
    static final class g0 extends kotlin.jvm.internal.u implements z30.a<C2265b2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LatLng f40451b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g0(LatLng latLng) {
            super(0);
            this.f40451b = latLng;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2265b2 invoke() {
            return new C2265b2(this.f40451b);
        }
    }

    /* JADX INFO: renamed from: ix.z1$h */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.jvm.internal.u implements z30.l<kr.h, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f40452b = new h();

        h() {
            super(1);
        }

        public final void a(kr.h it) {
            kotlin.jvm.internal.s.i(it, "it");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            a(hVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$i */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends kotlin.jvm.internal.u implements z30.l<kr.h, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f40453b = new i();

        i() {
            super(1);
        }

        public final void a(kr.h it) {
            kotlin.jvm.internal.s.i(it, "it");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            a(hVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$j */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j extends kotlin.jvm.internal.u implements z30.l<kr.h, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f40454b = new j();

        j() {
            super(1);
        }

        public final void a(kr.h it) {
            kotlin.jvm.internal.s.i(it, "it");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            a(hVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$k */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lix/a2;", "a", "()Lix/a2;"}, k = 3, mv = {1, 9, 0})
    static final class k extends kotlin.jvm.internal.u implements z30.a<C2261a2> {
        final /* synthetic */ String A;
        final /* synthetic */ boolean B;
        final /* synthetic */ float C;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2341z f40455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f40456c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractC3818e0 f40457d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2265b2 f40458e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, Boolean> f40459f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, j0> f40460g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, j0> f40461h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z30.l<kr.h, j0> f40462i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ z30.q<kr.h, InterfaceC3901q, Integer, j0> f40463j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z30.q<kr.h, InterfaceC3901q, Integer, j0> f40464k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f40465l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ float f40466m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ long f40467n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f40468o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f40469p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ kr.b f40470q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f40471r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ float f40472x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f40473y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(C2341z c2341z, Object obj, AbstractC3818e0 abstractC3818e0, C2265b2 c2265b2, z30.l<? super kr.h, Boolean> lVar, z30.l<? super kr.h, j0> lVar2, z30.l<? super kr.h, j0> lVar3, z30.l<? super kr.h, j0> lVar4, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, j0> qVar, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, j0> qVar2, String str, float f11, long j11, boolean z11, boolean z12, kr.b bVar, long j12, float f12, String str2, String str3, boolean z13, float f13) {
            super(0);
            this.f40455b = c2341z;
            this.f40456c = obj;
            this.f40457d = abstractC3818e0;
            this.f40458e = c2265b2;
            this.f40459f = lVar;
            this.f40460g = lVar2;
            this.f40461h = lVar3;
            this.f40462i = lVar4;
            this.f40463j = qVar;
            this.f40464k = qVar2;
            this.f40465l = str;
            this.f40466m = f11;
            this.f40467n = j11;
            this.f40468o = z11;
            this.f40469p = z12;
            this.f40470q = bVar;
            this.f40471r = j12;
            this.f40472x = f12;
            this.f40473y = str2;
            this.A = str3;
            this.B = z13;
            this.C = f13;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2261a2 invoke() {
            ir.c map;
            C2341z c2341z = this.f40455b;
            if (c2341z != null && (map = c2341z.getMap()) != null) {
                String str = this.f40465l;
                float f11 = this.f40466m;
                long j11 = this.f40467n;
                boolean z11 = this.f40468o;
                boolean z12 = this.f40469p;
                kr.b bVar = this.f40470q;
                long j12 = this.f40471r;
                C2265b2 c2265b2 = this.f40458e;
                float f12 = this.f40472x;
                String str2 = this.f40473y;
                String str3 = this.A;
                boolean z13 = this.B;
                float f13 = this.C;
                kr.i iVar = new kr.i();
                iVar.i(str);
                iVar.f(f11);
                iVar.g(u4.e.m(j11), u4.e.n(j11));
                iVar.w(z11);
                iVar.y(z12);
                iVar.Y(bVar);
                iVar.a0(u4.e.m(j12), u4.e.n(j12));
                iVar.f0(c2265b2.b());
                iVar.g0(f12);
                iVar.j0(str2);
                iVar.k0(str3);
                iVar.l0(z13);
                iVar.m0(f13);
                kr.h hVarA = map.a(iVar);
                if (hVarA != null) {
                    hVarA.o(this.f40456c);
                    return new C2261a2(this.f40457d, hVarA, this.f40458e, this.f40459f, this.f40460g, this.f40461h, this.f40462i, this.f40463j, this.f40464k);
                }
            }
            throw new IllegalStateException("Error adding marker");
        }
    }

    /* JADX INFO: renamed from: ix.z1$l */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "", "it", "Ll30/j0;", "a", "(Lix/a2;Z)V"}, k = 3, mv = {1, 9, 0})
    static final class l extends kotlin.jvm.internal.u implements z30.p<C2261a2, Boolean, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f40474b = new l();

        l() {
            super(2);
        }

        public final void a(C2261a2 set, boolean z11) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().i(z11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, Boolean bool) {
            a(c2261a2, bool.booleanValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$m */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "Lkr/b;", "it", "Ll30/j0;", "a", "(Lix/a2;Lkr/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class m extends kotlin.jvm.internal.u implements z30.p<C2261a2, kr.b, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f40475b = new m();

        m() {
            super(2);
        }

        public final void a(C2261a2 set, kr.b bVar) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().j(bVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, kr.b bVar) {
            a(c2261a2, bVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$n */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "Lu4/e;", "it", "Ll30/j0;", "a", "(Lix/a2;J)V"}, k = 3, mv = {1, 9, 0})
    static final class n extends kotlin.jvm.internal.u implements z30.p<C2261a2, u4.e, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f40476b = new n();

        n() {
            super(2);
        }

        public final void a(C2261a2 set, long j11) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().k(u4.e.m(j11), u4.e.n(j11));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, u4.e eVar) {
            a(c2261a2, eVar.getPackedValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$o */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "Lcom/google/android/gms/maps/model/LatLng;", "it", "Ll30/j0;", "a", "(Lix/a2;Lcom/google/android/gms/maps/model/LatLng;)V"}, k = 3, mv = {1, 9, 0})
    static final class o extends kotlin.jvm.internal.u implements z30.p<C2261a2, LatLng, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f40477b = new o();

        o() {
            super(2);
        }

        public final void a(C2261a2 set, LatLng it) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            kotlin.jvm.internal.s.i(it, "it");
            set.getMarker().l(it);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, LatLng latLng) {
            a(c2261a2, latLng);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$p */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "", "it", "Ll30/j0;", "a", "(Lix/a2;F)V"}, k = 3, mv = {1, 9, 0})
    static final class p extends kotlin.jvm.internal.u implements z30.p<C2261a2, Float, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p f40478b = new p();

        p() {
            super(2);
        }

        public final void a(C2261a2 set, float f11) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().m(f11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, Float f11) {
            a(c2261a2, f11.floatValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$q */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "", "it", "Ll30/j0;", "a", "(Lix/a2;Ljava/lang/String;)V"}, k = 3, mv = {1, 9, 0})
    static final class q extends kotlin.jvm.internal.u implements z30.p<C2261a2, String, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f40479b = new q();

        q() {
            super(2);
        }

        public final void a(C2261a2 set, String str) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().n(str);
            if (set.getMarker().d()) {
                set.getMarker().s();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, String str) {
            a(c2261a2, str);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$r */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "", "it", "Ll30/j0;", "a", "(Lix/a2;Ljava/lang/Object;)V"}, k = 3, mv = {1, 9, 0})
    static final class r extends kotlin.jvm.internal.u implements z30.p<C2261a2, Object, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final r f40480b = new r();

        r() {
            super(2);
        }

        public final void a(C2261a2 set, Object obj) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().o(obj);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, Object obj) {
            a(c2261a2, obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$s */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "", "it", "Ll30/j0;", "a", "(Lix/a2;Ljava/lang/String;)V"}, k = 3, mv = {1, 9, 0})
    static final class s extends kotlin.jvm.internal.u implements z30.p<C2261a2, String, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final s f40481b = new s();

        s() {
            super(2);
        }

        public final void a(C2261a2 set, String str) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().p(str);
            if (set.getMarker().d()) {
                set.getMarker().s();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, String str) {
            a(c2261a2, str);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$t */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "", "it", "Ll30/j0;", "a", "(Lix/a2;Z)V"}, k = 3, mv = {1, 9, 0})
    static final class t extends kotlin.jvm.internal.u implements z30.p<C2261a2, Boolean, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final t f40482b = new t();

        t() {
            super(2);
        }

        public final void a(C2261a2 set, boolean z11) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().q(z11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, Boolean bool) {
            a(c2261a2, bool.booleanValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$u */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/a2;", "", "it", "Ll30/j0;", "a", "(Lix/a2;F)V"}, k = 3, mv = {1, 9, 0})
    static final class u extends kotlin.jvm.internal.u implements z30.p<C2261a2, Float, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final u f40483b = new u();

        u() {
            super(2);
        }

        public final void a(C2261a2 set, float f11) {
            kotlin.jvm.internal.s.i(set, "$this$set");
            set.getMarker().r(f11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, Float f11) {
            a(c2261a2, f11.floatValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$v */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lix/a2;", "Lkotlin/Function1;", "Lkr/h;", "", "it", "Ll30/j0;", "a", "(Lix/a2;Lz30/l;)V"}, k = 3, mv = {1, 9, 0})
    static final class v extends kotlin.jvm.internal.u implements z30.p<C2261a2, z30.l<? super kr.h, ? extends Boolean>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final v f40484b = new v();

        v() {
            super(2);
        }

        public final void a(C2261a2 update, z30.l<? super kr.h, Boolean> it) {
            kotlin.jvm.internal.s.i(update, "$this$update");
            kotlin.jvm.internal.s.i(it, "it");
            update.r(it);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, z30.l<? super kr.h, ? extends Boolean> lVar) {
            a(c2261a2, lVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$w */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lix/a2;", "Lkotlin/Function1;", "Lkr/h;", "Ll30/j0;", "it", "a", "(Lix/a2;Lz30/l;)V"}, k = 3, mv = {1, 9, 0})
    static final class w extends kotlin.jvm.internal.u implements z30.p<C2261a2, z30.l<? super kr.h, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final w f40485b = new w();

        w() {
            super(2);
        }

        public final void a(C2261a2 update, z30.l<? super kr.h, j0> it) {
            kotlin.jvm.internal.s.i(update, "$this$update");
            kotlin.jvm.internal.s.i(it, "it");
            update.o(it);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, z30.l<? super kr.h, ? extends j0> lVar) {
            a(c2261a2, lVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$x */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lix/a2;", "Lkotlin/Function1;", "Lkr/h;", "Ll30/j0;", "it", "a", "(Lix/a2;Lz30/l;)V"}, k = 3, mv = {1, 9, 0})
    static final class x extends kotlin.jvm.internal.u implements z30.p<C2261a2, z30.l<? super kr.h, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final x f40486b = new x();

        x() {
            super(2);
        }

        public final void a(C2261a2 update, z30.l<? super kr.h, j0> it) {
            kotlin.jvm.internal.s.i(update, "$this$update");
            kotlin.jvm.internal.s.i(it, "it");
            update.p(it);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, z30.l<? super kr.h, ? extends j0> lVar) {
            a(c2261a2, lVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$y */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lix/a2;", "Lkotlin/Function1;", "Lkr/h;", "Ll30/j0;", "it", "a", "(Lix/a2;Lz30/l;)V"}, k = 3, mv = {1, 9, 0})
    static final class y extends kotlin.jvm.internal.u implements z30.p<C2261a2, z30.l<? super kr.h, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final y f40487b = new y();

        y() {
            super(2);
        }

        public final void a(C2261a2 update, z30.l<? super kr.h, j0> it) {
            kotlin.jvm.internal.s.i(update, "$this$update");
            kotlin.jvm.internal.s.i(it, "it");
            update.q(it);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, z30.l<? super kr.h, ? extends j0> lVar) {
            a(c2261a2, lVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.z1$z */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lix/a2;", "Lkotlin/Function1;", "Lkr/h;", "Ll30/j0;", "it", "a", "(Lix/a2;Lz30/q;)V"}, k = 3, mv = {1, 9, 0})
    static final class z extends kotlin.jvm.internal.u implements z30.p<C2261a2, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, ? extends j0>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final z f40488b = new z();

        z() {
            super(2);
        }

        public final void a(C2261a2 update, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            kotlin.jvm.internal.s.i(update, "$this$update");
            update.m(qVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(C2261a2 c2261a2, z30.q<? super kr.h, ? super InterfaceC3901q, ? super Integer, ? extends j0> qVar) {
            a(c2261a2, qVar);
            return j0.f45804a;
        }
    }

    public static final void a(Object[] keys, C2265b2 c2265b2, float f11, long j11, boolean z11, boolean z12, long j12, float f12, String str, Object obj, String str2, boolean z13, float f13, z30.l<? super kr.h, Boolean> lVar, z30.l<? super kr.h, j0> lVar2, z30.l<? super kr.h, j0> lVar3, z30.l<? super kr.h, j0> lVar4, z30.p<? super InterfaceC3901q, ? super Integer, j0> content, InterfaceC3901q interfaceC3901q, int i11, int i12, int i13) {
        C2265b2 c2265b2D;
        int i14;
        kotlin.jvm.internal.s.i(keys, "keys");
        kotlin.jvm.internal.s.i(content, "content");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-552240865);
        if ((i13 & 2) != 0) {
            c2265b2D = d(null, null, interfaceC3901qJ, 0, 3);
            i14 = i11 & (-113);
        } else {
            c2265b2D = c2265b2;
            i14 = i11;
        }
        float f14 = (i13 & 4) != 0 ? 1.0f : f11;
        long jA = (i13 & 8) != 0 ? u4.f.a(0.5f, 1.0f) : j11;
        boolean z14 = (i13 & 16) != 0 ? false : z11;
        boolean z15 = (i13 & 32) == 0 ? z12 : false;
        long jA2 = (i13 & 64) != 0 ? u4.f.a(0.5f, 0.0f) : j12;
        float f15 = (i13 & 128) != 0 ? 0.0f : f12;
        String str3 = (i13 & 256) != 0 ? null : str;
        Object obj2 = (i13 & 512) != 0 ? null : obj;
        String str4 = (i13 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str2;
        boolean z16 = (i13 & 2048) != 0 ? true : z13;
        float f16 = (i13 & 4096) != 0 ? 0.0f : f13;
        z30.l<? super kr.h, Boolean> lVar5 = (i13 & 8192) != 0 ? a.f40402b : lVar;
        z30.l<? super kr.h, j0> lVar6 = (i13 & 16384) != 0 ? b.f40404b : lVar2;
        z30.l<? super kr.h, j0> lVar7 = (32768 & i13) != 0 ? c.f40406b : lVar3;
        z30.l<? super kr.h, j0> lVar8 = (65536 & i13) != 0 ? d.f40408b : lVar4;
        if (C3804c0.m()) {
            C3804c0.q(-552240865, i14, i12, "com.google.maps.android.compose.MarkerComposable (Marker.kt:244)");
        }
        int i15 = i14 << 3;
        int i16 = i12 << 3;
        boolean z17 = z14;
        boolean z18 = z16;
        float f17 = f15;
        long j13 = jA;
        long j14 = jA2;
        String str5 = str3;
        Object obj3 = obj2;
        float f18 = f14;
        boolean z19 = z15;
        b(null, c2265b2D, f18, j13, z17, z19, C2289h2.c(Arrays.copyOf(keys, keys.length), h4.m.b(interfaceC3901qJ, 710508096, true, new f(content)), interfaceC3901qJ, 56), j14, f17, str5, obj3, str4, z18, f16, lVar5, lVar6, lVar7, lVar8, null, null, interfaceC3901qJ, (524272 & i14) | (i15 & 29360128) | (234881024 & i15) | (i15 & 1879048192), (i16 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8 | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (3670016 & i16) | (i16 & 29360128), 786433);
        z30.l<? super kr.h, j0> lVar9 = lVar6;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new e(keys, c2265b2D, f18, j13, z17, z19, j14, f17, str5, obj3, str4, z18, f16, lVar5, lVar9, lVar7, lVar8, content, i11, i12, i13));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:307:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(java.lang.String r55, kotlin.C2265b2 r56, float r57, long r58, boolean r60, boolean r61, kr.b r62, long r63, float r65, java.lang.String r66, java.lang.Object r67, java.lang.String r68, boolean r69, float r70, z30.l<? super kr.h, java.lang.Boolean> r71, z30.l<? super kr.h, l30.j0> r72, z30.l<? super kr.h, l30.j0> r73, z30.l<? super kr.h, l30.j0> r74, z30.q<? super kr.h, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r75, z30.q<? super kr.h, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r76, kotlin.InterfaceC3901q r77, int r78, int r79, int r80) {
        /*
            Method dump skipped, instruction units count: 1290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2343z1.b(java.lang.String, ix.b2, float, long, boolean, boolean, kr.b, long, float, java.lang.String, java.lang.Object, java.lang.String, boolean, float, z30.l, z30.l, z30.l, z30.l, z30.q, z30.q, z3.q, int, int, int):void");
    }

    public static final C2265b2 d(String str, LatLng latLng, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        interfaceC3901q.D(-665345564);
        if ((i12 & 1) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i12 & 2) != 0) {
            latLng = new LatLng(0.0d, 0.0d);
        }
        if (C3804c0.m()) {
            C3804c0.q(-665345564, i11, -1, "com.google.maps.android.compose.rememberMarkerState (Marker.kt:129)");
        }
        k4.v<C2265b2, LatLng> vVarA = C2265b2.INSTANCE.a();
        Object[] objArr = new Object[0];
        interfaceC3901q.D(-352811010);
        boolean z11 = (((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(latLng)) || (i11 & 48) == 32;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new g0(latLng);
            interfaceC3901q.w(objE);
        }
        interfaceC3901q.W();
        C2265b2 c2265b2 = (C2265b2) k4.d.d(objArr, vVarA, str2, (z30.a) objE, interfaceC3901q, ((i11 << 6) & 896) | 72, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return c2265b2;
    }
}
