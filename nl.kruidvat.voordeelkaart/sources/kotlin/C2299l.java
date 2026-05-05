package kotlin;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.location.Location;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.c1;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLng;
import f70.o0;
import f70.y0;
import kotlin.AbstractC3818e0;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3846i0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3810d;
import kotlin.InterfaceC3811d0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import o4.m;
import t2.h3;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: ix.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GoogleMap.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0093\u0002\u0010!\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b2\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\bH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a!\u0010+\u001a\u00020**\u00020#2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010.\u001a\u00020-*\u00020#H\u0002¢\u0006\u0004\b.\u0010/*\u0016\u00100\"\b\u0012\u0004\u0012\u00020\u00150\b2\b\u0012\u0004\u0012\u00020\u00150\b¨\u0006:²\u0006\u000e\u00101\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u00102\u001a\u0004\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\f\u00103\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u00104\u001a\u00020\u001e8\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u0014\u00107\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\f\u00109\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "mergeDescendants", "Lo4/m;", "modifier", "Lix/b;", "cameraPositionState", "", "contentDescription", "Lkotlin/Function0;", "Lcom/google/android/gms/maps/GoogleMapOptions;", "googleMapOptionsFactory", "Lix/n0;", "properties", "Lir/d;", "locationSource", "Lix/v0;", "uiSettings", "Lix/o;", "indoorStateChangeListener", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/LatLng;", "Ll30/j0;", "onMapClick", "onMapLongClick", "onMapLoaded", "onMyLocationButtonClick", "Landroid/location/Location;", "onMyLocationClick", "Lkr/j;", "onPOIClick", "Lt2/h3;", "contentPadding", "content", "b", "(ZLo4/m;Lix/b;Ljava/lang/String;Lz30/a;Lix/n0;Lir/d;Lix/v0;Lix/o;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lt2/h3;Lz30/p;Lz3/q;III)V", "Lir/e;", "mapView", "j", "(Lir/e;Lz3/q;I)V", "Lz3/i2;", "Landroidx/lifecycle/Lifecycle$a;", "previousState", "Landroidx/lifecycle/v;", "v", "(Lir/e;Lz3/i2;)Landroidx/lifecycle/v;", "Landroid/content/ComponentCallbacks;", "u", "(Lir/e;)Landroid/content/ComponentCallbacks;", "GoogleMapFactory", "currentContentDescription", "currentLocationSource", "currentCameraPositionState", "currentContentPadding", "currentUiSettings", "currentMapProperties", "currentContent", "mapProperties", "mapVisible", "maps-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2299l {

    /* JADX INFO: renamed from: ix.l$a */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends u implements z30.a<GoogleMapOptions> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f40202b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GoogleMapOptions invoke() {
            return new GoogleMapOptions();
        }
    }

    /* JADX INFO: renamed from: ix.l$b */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends u implements p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ int A;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f40203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f40204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2262b f40205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f40206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a<GoogleMapOptions> f40207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ MapProperties f40208g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ ir.d f40209h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ MapUiSettings f40210i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ InterfaceC2308o f40211j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ l<LatLng, j0> f40212k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ l<LatLng, j0> f40213l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f40214m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ z30.a<Boolean> f40215n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ l<Location, j0> f40216o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l<kr.j, j0> f40217p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h3 f40218q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f40219r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f40220x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ int f40221y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(boolean z11, m mVar, C2262b c2262b, String str, z30.a<GoogleMapOptions> aVar, MapProperties mapProperties, ir.d dVar, MapUiSettings mapUiSettings, InterfaceC2308o interfaceC2308o, l<? super LatLng, j0> lVar, l<? super LatLng, j0> lVar2, z30.a<j0> aVar2, z30.a<Boolean> aVar3, l<? super Location, j0> lVar3, l<? super kr.j, j0> lVar4, h3 h3Var, p<? super InterfaceC3901q, ? super Integer, j0> pVar, int i11, int i12, int i13) {
            super(2);
            this.f40203b = z11;
            this.f40204c = mVar;
            this.f40205d = c2262b;
            this.f40206e = str;
            this.f40207f = aVar;
            this.f40208g = mapProperties;
            this.f40209h = dVar;
            this.f40210i = mapUiSettings;
            this.f40211j = interfaceC2308o;
            this.f40212k = lVar;
            this.f40213l = lVar2;
            this.f40214m = aVar2;
            this.f40215n = aVar3;
            this.f40216o = lVar3;
            this.f40217p = lVar4;
            this.f40218q = h3Var;
            this.f40219r = pVar;
            this.f40220x = i11;
            this.f40221y = i12;
            this.A = i13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2299l.b(this.f40203b, this.f40204c, this.f40205d, this.f40206e, this.f40207f, this.f40208g, this.f40209h, this.f40210i, this.f40211j, this.f40212k, this.f40213l, this.f40214m, this.f40215n, this.f40216o, this.f40217p, this.f40218q, this.f40219r, interfaceC3901q, C3905q3.a(this.f40220x | 1), C3905q3.a(this.f40221y), this.A);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.l$c */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "it", "Lir/e;", "a", "(Landroid/content/Context;)Lir/e;"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements l<Context, ir.e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ir.e f40222b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ir.e eVar) {
            super(1);
            this.f40222b = eVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ir.e invoke(Context it) {
            s.i(it, "it");
            return this.f40222b;
        }
    }

    /* JADX INFO: renamed from: ix.l$d */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.GoogleMapKt$GoogleMap$4", f = "GoogleMap.kt", l = {278, 290}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f40223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f40224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f40225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f40226d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f40227e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f40228f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f40229g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ ir.e f40230h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ AbstractC3818e0 f40231i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ C2263b0 f40232j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f40233k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<String> f40234l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<C2262b> f40235m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<h3> f40236n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<ir.d> f40237o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<MapProperties> f40238p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<MapUiSettings> f40239q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<p<InterfaceC3901q, Integer, j0>> f40240r;

        /* JADX INFO: renamed from: ix.l$d$a */
        /* JADX INFO: compiled from: GoogleMap.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {1, 9, 0})
        static final class a extends u implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f40241b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<String> f40242c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<C2262b> f40243d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<h3> f40244e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<ir.d> f40245f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<MapProperties> f40246g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<MapUiSettings> f40247h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<p<InterfaceC3901q, Integer, j0>> f40248i;

            /* JADX INFO: renamed from: ix.l$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: GoogleMap.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {1, 9, 0})
            static final class C0572a extends u implements p<InterfaceC3901q, Integer, j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ InterfaceC3928t5<p<InterfaceC3901q, Integer, j0>> f40249b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0572a(InterfaceC3928t5<? extends p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
                    super(2);
                    this.f40249b = interfaceC3928t5;
                }

                public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                    if ((i11 & 11) == 2 && interfaceC3901q.k()) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(-1122470699, i11, -1, "com.google.maps.android.compose.GoogleMap.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GoogleMap.kt:143)");
                    }
                    p pVarI = C2299l.i(this.f40249b);
                    if (pVarI != null) {
                        pVarI.invoke(interfaceC3901q, 0);
                    }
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(boolean z11, InterfaceC3928t5<String> interfaceC3928t5, InterfaceC3928t5<C2262b> interfaceC3928t52, InterfaceC3928t5<? extends h3> interfaceC3928t53, InterfaceC3928t5<? extends ir.d> interfaceC3928t54, InterfaceC3928t5<MapProperties> interfaceC3928t55, InterfaceC3928t5<MapUiSettings> interfaceC3928t56, InterfaceC3928t5<? extends p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t57) {
                super(2);
                this.f40241b = z11;
                this.f40242c = interfaceC3928t5;
                this.f40243d = interfaceC3928t52;
                this.f40244e = interfaceC3928t53;
                this.f40245f = interfaceC3928t54;
                this.f40246g = interfaceC3928t55;
                this.f40247h = interfaceC3928t56;
                this.f40248i = interfaceC3928t57;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if ((i11 & 11) == 2 && interfaceC3901q.k()) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(-1029672939, i11, -1, "com.google.maps.android.compose.GoogleMap.<anonymous>.<anonymous>.<anonymous> (GoogleMap.kt:128)");
                }
                boolean z11 = this.f40241b;
                String strC = C2299l.c(this.f40242c);
                C2262b c2262bE = C2299l.e(this.f40243d);
                h3 h3VarF = C2299l.f(this.f40244e);
                ir.d dVarD = C2299l.d(this.f40245f);
                MapProperties mapPropertiesH = C2299l.h(this.f40246g);
                MapUiSettings mapUiSettingsG = C2299l.g(this.f40247h);
                interfaceC3901q.D(1782787885);
                InterfaceC3810d<?> interfaceC3810dL = interfaceC3901q.l();
                s.g(interfaceC3810dL, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
                ir.c map = ((C2341z) interfaceC3810dL).getMap();
                InterfaceC3810d<?> interfaceC3810dL2 = interfaceC3901q.l();
                s.g(interfaceC3810dL2, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
                ir.e mapView = ((C2341z) interfaceC3810dL2).getMapView();
                if (z11) {
                    mapView.setImportantForAccessibility(4);
                }
                l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
                l6.u uVar = (l6.u) interfaceC3901q.Q(c1.n());
                C2339y0 c2339y0 = new C2339y0(map, c2262bE, strC, eVar, uVar);
                interfaceC3901q.D(1886828752);
                if (!(interfaceC3901q.l() instanceof C2341z)) {
                    C3873m.d();
                }
                interfaceC3901q.n();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(new C2336x0(c2339y0));
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.j(interfaceC3901qC, eVar, C2295j1.f40191b);
                C3970z5.j(interfaceC3901qC, uVar, C2316q1.f40350b);
                C3970z5.j(interfaceC3901qC, strC, C2319r1.f40353b);
                C3970z5.i(interfaceC3901qC, dVarD, new C2322s1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapPropertiesH.getIsBuildingEnabled()), new C2325t1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapPropertiesH.getIsIndoorEnabled()), new C2328u1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapPropertiesH.getIsMyLocationEnabled()), new C2331v1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapPropertiesH.getIsTrafficEnabled()), new C2334w1(map));
                C3970z5.i(interfaceC3901qC, mapPropertiesH.getLatLngBoundsForCameraTarget(), new C2337x1(map));
                C3970z5.i(interfaceC3901qC, mapPropertiesH.getMapStyleOptions(), new C2342z0(map));
                C3970z5.i(interfaceC3901qC, mapPropertiesH.getMapType(), new C2260a1(map));
                C3970z5.i(interfaceC3901qC, Float.valueOf(mapPropertiesH.getMaxZoomPreference()), new C2264b1(map));
                C3970z5.i(interfaceC3901qC, Float.valueOf(mapPropertiesH.getMinZoomPreference()), new C2268c1(map));
                C3970z5.i(interfaceC3901qC, h3VarF, new C2272d1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getCompassEnabled()), new C2276e1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getIndoorLevelPickerEnabled()), new C2280f1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getMapToolbarEnabled()), new C2284g1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getMyLocationButtonEnabled()), new C2288h1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getRotationGesturesEnabled()), new C2292i1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getScrollGesturesEnabled()), new C2298k1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getScrollGesturesEnabledDuringRotateOrZoom()), new C2301l1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getTiltGesturesEnabled()), new C2304m1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getZoomControlsEnabled()), new C2307n1(map));
                C3970z5.i(interfaceC3901qC, Boolean.valueOf(mapUiSettingsG.getZoomGesturesEnabled()), new C2310o1(map));
                C3970z5.j(interfaceC3901qC, c2262bE, C2313p1.f40337b);
                interfaceC3901q.y();
                interfaceC3901q.W();
                interfaceC3901q.W();
                C2291i0.i(interfaceC3901q, 0);
                C3881n0.c(C2266c.b().d(C2299l.e(this.f40243d)), h4.m.b(interfaceC3901q, -1122470699, true, new C0572a(this.f40248i)), interfaceC3901q, C3877m3.f91614i | 48);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(ir.e eVar, AbstractC3818e0 abstractC3818e0, C2263b0 c2263b0, boolean z11, InterfaceC3928t5<String> interfaceC3928t5, InterfaceC3928t5<C2262b> interfaceC3928t52, InterfaceC3928t5<? extends h3> interfaceC3928t53, InterfaceC3928t5<? extends ir.d> interfaceC3928t54, InterfaceC3928t5<MapProperties> interfaceC3928t55, InterfaceC3928t5<MapUiSettings> interfaceC3928t56, InterfaceC3928t5<? extends p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t57, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f40230h = eVar;
            this.f40231i = abstractC3818e0;
            this.f40232j = c2263b0;
            this.f40233k = z11;
            this.f40234l = interfaceC3928t5;
            this.f40235m = interfaceC3928t52;
            this.f40236n = interfaceC3928t53;
            this.f40237o = interfaceC3928t54;
            this.f40238p = interfaceC3928t55;
            this.f40239q = interfaceC3928t56;
            this.f40240r = interfaceC3928t57;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f40230h, this.f40231i, this.f40232j, this.f40233k, this.f40234l, this.f40235m, this.f40236n, this.f40237o, this.f40238p, this.f40239q, this.f40240r, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objA;
            ir.e eVar;
            p<? super InterfaceC3901q, ? super Integer, j0> pVar;
            AbstractC3818e0 abstractC3818e0;
            C2263b0 c2263b0;
            InterfaceC3811d0 interfaceC3811d0A;
            InterfaceC3811d0 interfaceC3811d0;
            Object objF = q30.b.f();
            int i11 = this.f40229g;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    ir.e eVar2 = this.f40230h;
                    AbstractC3818e0 abstractC3818e02 = this.f40231i;
                    C2263b0 c2263b02 = this.f40232j;
                    h4.f fVarC = h4.m.c(-1029672939, true, new a(this.f40233k, this.f40234l, this.f40235m, this.f40236n, this.f40237o, this.f40238p, this.f40239q, this.f40240r));
                    this.f40223a = abstractC3818e02;
                    this.f40224b = c2263b02;
                    this.f40225c = eVar2;
                    this.f40226d = fVarC;
                    this.f40227e = this;
                    this.f40228f = eVar2;
                    this.f40229g = 1;
                    p30.j jVar = new p30.j(q30.b.c(this));
                    eVar2.a(new C2302m(jVar));
                    objA = jVar.a();
                    if (objA == q30.b.f()) {
                        kotlin.coroutines.jvm.internal.h.c(this);
                    }
                    if (objA != objF) {
                        eVar = eVar2;
                        pVar = fVarC;
                        abstractC3818e0 = abstractC3818e02;
                        c2263b0 = c2263b02;
                    }
                    return objF;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC3811d0 = (InterfaceC3811d0) this.f40223a;
                    try {
                        v.b(obj);
                        throw new KotlinNothingValueException();
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC3811d0.d();
                        throw th;
                    }
                }
                pVar = (p) this.f40226d;
                ir.e eVar3 = (ir.e) this.f40225c;
                C2263b0 c2263b03 = (C2263b0) this.f40224b;
                AbstractC3818e0 abstractC3818e03 = (AbstractC3818e0) this.f40223a;
                v.b(obj);
                abstractC3818e0 = abstractC3818e03;
                c2263b0 = c2263b03;
                eVar = eVar3;
                objA = obj;
                this.f40223a = interfaceC3811d0A;
                this.f40224b = null;
                this.f40225c = null;
                this.f40226d = null;
                this.f40227e = null;
                this.f40228f = null;
                this.f40229g = 2;
                if (y0.a(this) != objF) {
                    interfaceC3811d0 = interfaceC3811d0A;
                    throw new KotlinNothingValueException();
                }
                return objF;
            } catch (Throwable th3) {
                th = th3;
                interfaceC3811d0 = interfaceC3811d0A;
                interfaceC3811d0.d();
                throw th;
            }
            interfaceC3811d0A = C3846i0.a(new C2341z((ir.c) objA, eVar, c2263b0), abstractC3818e0);
            interfaceC3811d0A.z(pVar);
        }
    }

    /* JADX INFO: renamed from: ix.l$e */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends u implements p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ int A;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f40250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f40251c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2262b f40252d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f40253e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a<GoogleMapOptions> f40254f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ MapProperties f40255g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ ir.d f40256h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ MapUiSettings f40257i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ InterfaceC2308o f40258j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ l<LatLng, j0> f40259k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ l<LatLng, j0> f40260l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f40261m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ z30.a<Boolean> f40262n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ l<Location, j0> f40263o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l<kr.j, j0> f40264p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h3 f40265q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f40266r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f40267x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ int f40268y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(boolean z11, m mVar, C2262b c2262b, String str, z30.a<GoogleMapOptions> aVar, MapProperties mapProperties, ir.d dVar, MapUiSettings mapUiSettings, InterfaceC2308o interfaceC2308o, l<? super LatLng, j0> lVar, l<? super LatLng, j0> lVar2, z30.a<j0> aVar2, z30.a<Boolean> aVar3, l<? super Location, j0> lVar3, l<? super kr.j, j0> lVar4, h3 h3Var, p<? super InterfaceC3901q, ? super Integer, j0> pVar, int i11, int i12, int i13) {
            super(2);
            this.f40250b = z11;
            this.f40251c = mVar;
            this.f40252d = c2262b;
            this.f40253e = str;
            this.f40254f = aVar;
            this.f40255g = mapProperties;
            this.f40256h = dVar;
            this.f40257i = mapUiSettings;
            this.f40258j = interfaceC2308o;
            this.f40259k = lVar;
            this.f40260l = lVar2;
            this.f40261m = aVar2;
            this.f40262n = aVar3;
            this.f40263o = lVar3;
            this.f40264p = lVar4;
            this.f40265q = h3Var;
            this.f40266r = pVar;
            this.f40267x = i11;
            this.f40268y = i12;
            this.A = i13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2299l.b(this.f40250b, this.f40251c, this.f40252d, this.f40253e, this.f40254f, this.f40255g, this.f40256h, this.f40257i, this.f40258j, this.f40259k, this.f40260l, this.f40261m, this.f40262n, this.f40263o, this.f40264p, this.f40265q, this.f40266r, interfaceC3901q, C3905q3.a(this.f40267x | 1), C3905q3.a(this.f40268y), this.A);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.l$f */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {1, 9, 0})
    static final class f extends u implements l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ir.e f40269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Lifecycle.a> f40270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Lifecycle f40271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f40272e;

        /* JADX INFO: renamed from: ix.l$f$a */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ix/l$f$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Lifecycle f40273a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC1415v f40274b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Context f40275c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ComponentCallbacks f40276d;

            public a(Lifecycle lifecycle, InterfaceC1415v interfaceC1415v, Context context, ComponentCallbacks componentCallbacks) {
                this.f40273a = lifecycle;
                this.f40274b = interfaceC1415v;
                this.f40275c = context;
                this.f40276d = componentCallbacks;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f40273a.d(this.f40274b);
                this.f40275c.unregisterComponentCallbacks(this.f40276d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ir.e eVar, InterfaceC3848i2<Lifecycle.a> interfaceC3848i2, Lifecycle lifecycle, Context context) {
            super(1);
            this.f40269b = eVar;
            this.f40270c = interfaceC3848i2;
            this.f40271d = lifecycle;
            this.f40272e = context;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 DisposableEffect) {
            s.i(DisposableEffect, "$this$DisposableEffect");
            InterfaceC1415v interfaceC1415vV = C2299l.v(this.f40269b, this.f40270c);
            ComponentCallbacks componentCallbacksU = C2299l.u(this.f40269b);
            this.f40271d.a(interfaceC1415vV);
            this.f40272e.registerComponentCallbacks(componentCallbacksU);
            return new a(this.f40271d, interfaceC1415vV, this.f40272e, componentCallbacksU);
        }
    }

    /* JADX INFO: renamed from: ix.l$g */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {1, 9, 0})
    static final class g extends u implements l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ir.e f40277b;

        /* JADX INFO: renamed from: ix.l$g$a */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ix/l$g$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ir.e f40278a;

            public a(ir.e eVar) {
                this.f40278a = eVar;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f40278a.c();
                this.f40278a.removeAllViews();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ir.e eVar) {
            super(1);
            this.f40277b = eVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 DisposableEffect) {
            s.i(DisposableEffect, "$this$DisposableEffect");
            return new a(this.f40277b);
        }
    }

    /* JADX INFO: renamed from: ix.l$h */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ir.e f40279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f40280c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ir.e eVar, int i11) {
            super(2);
            this.f40279b = eVar;
            this.f40280c = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2299l.j(this.f40279b, interfaceC3901q, C3905q3.a(this.f40280c | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.l$i */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40281a;

        static {
            int[] iArr = new int[Lifecycle.a.values().length];
            try {
                iArr[Lifecycle.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f40281a = iArr;
        }
    }

    /* JADX INFO: renamed from: ix.l$j */
    /* JADX INFO: compiled from: GoogleMap.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"ix/l$j", "Landroid/content/ComponentCallbacks;", "Landroid/content/res/Configuration;", "config", "Ll30/j0;", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements ComponentCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ir.e f40282a;

        j(ir.e eVar) {
            this.f40282a = eVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration config) {
            s.i(config, "config");
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f40282a.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(boolean r37, o4.m r38, kotlin.C2262b r39, java.lang.String r40, z30.a<com.google.android.gms.maps.GoogleMapOptions> r41, kotlin.MapProperties r42, ir.d r43, kotlin.MapUiSettings r44, kotlin.InterfaceC2308o r45, z30.l<? super com.google.android.gms.maps.model.LatLng, l30.j0> r46, z30.l<? super com.google.android.gms.maps.model.LatLng, l30.j0> r47, z30.a<l30.j0> r48, z30.a<java.lang.Boolean> r49, z30.l<? super android.location.Location, l30.j0> r50, z30.l<? super kr.j, l30.j0> r51, t2.h3 r52, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r53, kotlin.InterfaceC3901q r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instruction units count: 1322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2299l.b(boolean, o4.m, ix.b, java.lang.String, z30.a, ix.n0, ir.d, ix.v0, ix.o, z30.l, z30.l, z30.a, z30.a, z30.l, z30.l, t2.h3, z30.p, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(InterfaceC3928t5<String> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ir.d d(InterfaceC3928t5<? extends ir.d> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2262b e(InterfaceC3928t5<C2262b> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h3 f(InterfaceC3928t5<? extends h3> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapUiSettings g(InterfaceC3928t5<MapUiSettings> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapProperties h(InterfaceC3928t5<MapProperties> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p<InterfaceC3901q, Integer, j0> i(InterfaceC3928t5<? extends p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
        return (p) interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ir.e eVar, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1013003870);
        if (C3804c0.m()) {
            C3804c0.q(-1013003870, i11, -1, "com.google.maps.android.compose.MapLifecycle (GoogleMap.kt:176)");
        }
        Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
        Lifecycle lifecycle = ((LifecycleOwner) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        interfaceC3901qJ.D(-733871266);
        Object objE = interfaceC3901qJ.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3886n5.e(Lifecycle.a.ON_CREATE, null, 2, null);
            interfaceC3901qJ.w(objE);
        }
        interfaceC3901qJ.W();
        C3833g1.a(context, lifecycle, eVar, new f(eVar, (InterfaceC3848i2) objE, lifecycle, context), interfaceC3901qJ, 584);
        C3833g1.c(eVar, new g(eVar), interfaceC3901qJ, 8);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new h(eVar, i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComponentCallbacks u(ir.e eVar) {
        return new j(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1415v v(final ir.e eVar, final InterfaceC3848i2<Lifecycle.a> interfaceC3848i2) {
        return new InterfaceC1415v() { // from class: ix.k
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
                C2299l.w(interfaceC3848i2, eVar, lifecycleOwner, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(InterfaceC3848i2 previousState, ir.e this_lifecycleObserver, LifecycleOwner lifecycleOwner, Lifecycle.a event) {
        s.i(previousState, "$previousState");
        s.i(this_lifecycleObserver, "$this_lifecycleObserver");
        s.i(lifecycleOwner, "<anonymous parameter 0>");
        s.i(event, "event");
        event.c();
        switch (i.f40281a[event.ordinal()]) {
            case 1:
                if (previousState.getValue() != Lifecycle.a.ON_STOP) {
                    this_lifecycleObserver.b(new Bundle());
                }
                break;
            case 2:
                this_lifecycleObserver.g();
                break;
            case 3:
                this_lifecycleObserver.f();
                break;
            case 4:
                this_lifecycleObserver.e();
                break;
            case 5:
                this_lifecycleObserver.h();
                break;
            case 6:
                break;
            default:
                throw new IllegalStateException();
        }
        previousState.setValue(event);
    }
}
