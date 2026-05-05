package zd0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import c6.TextFieldValue;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.ovolab.asw.consumer2.network.model.GeoPoint;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import ex.c;
import i6.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC1837i2;
import kotlin.AbstractC2444s1;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C2262b;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3238b7;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3835g3;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.g9;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ug;
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import sb0.x7;
import t2.e3;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import v4.r1;
import x5.TextStyle;
import x5.a4;
import x5.z3;

/* JADX INFO: compiled from: StoreFinderHostScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001aK\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0083\u0001\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aQ\u0010\u001e\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u00112\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a;\u0010$\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010&\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b&\u0010'¨\u00068²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010(\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u0012\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\nX\u008a\u0084\u0002²\u0006\u0010\u0010*\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010+\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010-\u001a\u00020,8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010.\u001a\u0004\u0018\u00010\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020/8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00104\u001a\u0004\u0018\u0001038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00106\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00107\u001a\u0004\u0018\u00010\u00028\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lcom/google/android/gms/maps/model/LatLng;", "userLocation", "", "listModeOnly", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "onMedGuideClick", "d0", "(Lo4/m;Lcom/google/android/gms/maps/model/LatLng;ZLz30/a;Lz30/a;Lz3/q;II)V", "Lzd0/h1;", "uiState", "Lkotlin/Function2;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "onStoreDetails", "Lkotlin/Function1;", "", "onSearch", "onClearSearch", "onRetrieveUserPosition", "t0", "(Lo4/m;Lzd0/h1;Lz30/p;Lz30/a;ZLz30/l;Lz30/a;Lz30/a;Lz3/q;II)V", "", "Lzd0/i;", "items", "onMarkerClick", "onClusterClick", "currentSelectedStore", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ljava/util/List;Lz30/l;Lz30/l;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Lz3/q;II)V", "Lzd0/f1;", "store", "userPosition", "onClick", "T", "(Lo4/m;Lzd0/f1;Lcom/google/android/gms/maps/model/LatLng;Lz30/a;Lz3/q;II)V", "a0", "(Lo4/m;Lz3/q;II)V", "isKeyboardOpened", "checkUserGeolocation", "selectedStore", "text", "Lc6/t0;", "textFieldValueState", "latestMapPosition", "", "oldZoom", "shouldAskForGpsPermission", "isMapMode", "", "searchHeight", "isEditing", "isSearching", "selectedCluster", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v0 {

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$MapStoreBottomItemComposable$2$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4.d0 f93135b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t4.d0 d0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f93135b = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f93135b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93134a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            t4.d0.g(this.f93135b, 0, 1, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a0 implements z30.a<InterfaceC3848i2<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a0 f93136a = new a0();

        a0() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3848i2<Boolean> invoke() {
            return C3886n5.e(Boolean.FALSE, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderHostScreen$1$1$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93137a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93137a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.StoreFinderScreen(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b0 implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f93138a;

        b0(C2491f c2491f) {
            this.f93138a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f93138a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.r(companion.a());
            constrainAs.o(companion.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderHostScreen$1$2$1$1$1$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i1 f93140b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i1 i1Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f93140b = i1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f93140b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93139a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f93140b.H(zd0.j.STORES_LIST);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c0 implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f93141a;

        c0(C2491f c2491f) {
            this.f93141a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f93141a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.r(companion.a());
            constrainAs.o(companion.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderHostScreen$1$2$1$1$2$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i1 f93143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LatLng f93144c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(i1 i1Var, LatLng latLng, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f93143b = i1Var;
            this.f93144c = latLng;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f93143b, this.f93144c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93142a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f93143b.C(this.f93144c);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d0 implements z30.l<v2.r0, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StoreFinderUiState f93145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p<StoreStock, Boolean, l30.j0> f93146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<z30.a<Boolean>> f93147c;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.p<StoreStock, Boolean, l30.j0> f93148a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ StoreFinderStoreStockUiModel f93149b;

            /* JADX WARN: Multi-variable type inference failed */
            a(z30.p<? super StoreStock, ? super Boolean, l30.j0> pVar, StoreFinderStoreStockUiModel storeFinderStoreStockUiModel) {
                this.f93148a = pVar;
                this.f93149b = storeFinderStoreStockUiModel;
            }

            public final void a() {
                this.f93148a.invoke(this.f93149b.getStoreStock(), Boolean.FALSE);
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements z30.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f93150a = new b();

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(StoreFinderStoreStockUiModel storeFinderStoreStockUiModel) {
                return null;
            }
        }

        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c implements z30.l<Integer, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f93151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List f93152b;

            public c(z30.l lVar, List list) {
                this.f93151a = lVar;
                this.f93152b = list;
            }

            public final Object a(int i11) {
                return this.f93151a.invoke(this.f93152b.get(i11));
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return a(num.intValue());
            }
        }

        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class d implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f93153a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ StoreFinderUiState f93154b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.p f93155c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2 f93156d;

            public d(List list, StoreFinderUiState storeFinderUiState, z30.p pVar, InterfaceC3848i2 interfaceC3848i2) {
                this.f93153a = list;
                this.f93154b = storeFinderUiState;
                this.f93155c = pVar;
                this.f93156d = interfaceC3848i2;
            }

            public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
                int i13;
                if ((i12 & 6) == 0) {
                    i13 = i12 | (interfaceC3901q.X(fVar) ? 4 : 2);
                } else {
                    i13 = i12;
                }
                if ((i12 & 48) == 0) {
                    i13 |= interfaceC3901q.d(i11) ? 32 : 16;
                }
                if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                StoreFinderStoreStockUiModel storeFinderStoreStockUiModel = (StoreFinderStoreStockUiModel) this.f93153a.get(i11);
                interfaceC3901q.Y(-1955679333);
                o4.m mVarH = x3.h(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                LatLng userPosition = this.f93154b.getUserPosition();
                boolean zBooleanValue = ((Boolean) v0.E0(this.f93156d).invoke()).booleanValue();
                boolean zX = interfaceC3901q.X(this.f93155c) | interfaceC3901q.G(storeFinderStoreStockUiModel);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new a(this.f93155c, storeFinderStoreStockUiModel);
                    interfaceC3901q.w(objE);
                }
                e1.i(mVarH, storeFinderStoreStockUiModel, userPosition, false, zBooleanValue, false, (z30.a) objE, interfaceC3901q, 6, 40);
                interfaceC3901q.R();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.r
            public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
                a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d0(StoreFinderUiState storeFinderUiState, z30.p<? super StoreStock, ? super Boolean, l30.j0> pVar, InterfaceC3848i2<z30.a<Boolean>> interfaceC3848i2) {
            this.f93145a = storeFinderUiState;
            this.f93146b = pVar;
            this.f93147c = interfaceC3848i2;
        }

        public final void a(v2.r0 LazyColumn) {
            kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
            v2.r0.g(LazyColumn, null, null, zd0.g.f92987a.g(), 3, null);
            List<StoreFinderStoreStockUiModel> listC = this.f93145a.c();
            StoreFinderUiState storeFinderUiState = this.f93145a;
            z30.p<StoreStock, Boolean, l30.j0> pVar = this.f93146b;
            InterfaceC3848i2<z30.a<Boolean>> interfaceC3848i2 = this.f93147c;
            LazyColumn.c(listC.size(), null, new c(b.f93150a, listC), h4.m.c(802480018, true, new d(listC, storeFinderUiState, pVar, interfaceC3848i2)));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(v2.r0 r0Var) {
            a(r0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderHostScreen$1$3$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<StoreFinderUiState> f93158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f93159c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(InterfaceC3928t5<StoreFinderUiState> interfaceC3928t5, C1876s1 c1876s1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f93158b = interfaceC3928t5;
            this.f93159c = c1876s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f93158b, this.f93159c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String strName;
            q30.b.f();
            if (this.f93157a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (v0.f0(this.f93158b).getDestination() == zd0.j.STORES_LIST) {
                return l30.j0.f45804a;
            }
            zd0.j destination = v0.f0(this.f93158b).getDestination();
            if (destination != null && (strName = destination.name()) != null) {
                C1851m0.T(this.f93159c, strName, null, null, 6, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$4$1$6$1", f = "StoreFinderHostScreen.kt", l = {551, 561, 562}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f93160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f93161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f93162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f93163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f93164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        double f93165f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f93166g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<LatLng> f93167h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ C2262b f93168i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f93169j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e0(InterfaceC3848i2<LatLng> interfaceC3848i2, C2262b c2262b, InterfaceC3827f2 interfaceC3827f2, Continuation<? super e0> continuation) {
            super(2, continuation);
            this.f93167h = interfaceC3848i2;
            this.f93168i = c2262b;
            this.f93169j = interfaceC3827f2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e0(this.f93167h, this.f93168i, this.f93169j, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00f6, code lost:
        
            if (r12.i(r11, 700, r19) != r1) goto L30;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00c6  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 252
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: zd0.v0.e0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lix/b;", "a", "()Lix/b;", "ix/e"}, k = 3, mv = {2, 2, 0})
    public static final class f extends kotlin.jvm.internal.u implements z30.a<C2262b> {
        public f() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2262b invoke() {
            return new C2262b(null, 1, null);
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$4$1$7$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f93171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ StoreFinderUiState f93172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2262b f93173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<LatLng> f93174e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f93175f;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$4$1$7$1$1", f = "StoreFinderHostScreen.kt", l = {582, 592, 594}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            double f93176a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            double f93177b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f93178c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ StoreFinderUiState f93179d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ C2262b f93180e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<LatLng> f93181f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ InterfaceC3827f2 f93182g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(StoreFinderUiState storeFinderUiState, C2262b c2262b, InterfaceC3848i2<LatLng> interfaceC3848i2, InterfaceC3827f2 interfaceC3827f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f93179d = storeFinderUiState;
                this.f93180e = c2262b;
                this.f93181f = interfaceC3848i2;
                this.f93182g = interfaceC3827f2;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f93179d, this.f93180e, this.f93181f, this.f93182g, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 226
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: zd0.v0.f0.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f0(StoreFinderUiState storeFinderUiState, C2262b c2262b, InterfaceC3848i2<LatLng> interfaceC3848i2, InterfaceC3827f2 interfaceC3827f2, Continuation<? super f0> continuation) {
            super(2, continuation);
            this.f93172c = storeFinderUiState;
            this.f93173d = c2262b;
            this.f93174e = interfaceC3848i2;
            this.f93175f = interfaceC3827f2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            f0 f0Var = new f0(this.f93172c, this.f93173d, this.f93174e, this.f93175f, continuation);
            f0Var.f93171b = obj;
            return f0Var;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            f70.o0 o0Var = (f70.o0) this.f93171b;
            q30.b.f();
            if (this.f93170a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            f70.k.d(o0Var, f70.e1.c(), null, new a(this.f93172c, this.f93173d, this.f93174e, this.f93175f, null), 2, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$1$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4.o f93184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Boolean> f93185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<StoreStock> f93186d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(t4.o oVar, InterfaceC3928t5<Boolean> interfaceC3928t5, InterfaceC3848i2<StoreStock> interfaceC3848i2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f93184b = oVar;
            this.f93185c = interfaceC3928t5;
            this.f93186d = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f93184b, this.f93185c, this.f93186d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93183a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (v0.u0(this.f93185c)) {
                v0.X0(this.f93186d, null);
            } else {
                t4.o.A(this.f93184b, false, 1, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$4$1$8$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f70.o0 f93188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<StoreStock> f93189c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<LatLng> f93190d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2262b f93191e;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$4$1$8$1$1", f = "StoreFinderHostScreen.kt", l = {621}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            double f93192a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            double f93193b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f93194c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2262b f93195d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<StoreStock> f93196e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2262b c2262b, InterfaceC3848i2<StoreStock> interfaceC3848i2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f93195d = c2262b;
                this.f93196e = interfaceC3848i2;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f93195d, this.f93196e, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                GeoPoint geoPoint;
                Double longitude;
                GeoPoint geoPoint2;
                Double latitude;
                GeoPoint geoPoint3;
                Double longitude2;
                GeoPoint geoPoint4;
                Double latitude2;
                Object objF = q30.b.f();
                int i11 = this.f93194c;
                if (i11 == 0) {
                    l30.v.b(obj);
                    StoreStock storeStockW0 = v0.W0(this.f93196e);
                    double dDoubleValue = 0.0d;
                    double dDoubleValue2 = (storeStockW0 == null || (geoPoint4 = storeStockW0.getGeoPoint()) == null || (latitude2 = geoPoint4.getLatitude()) == null) ? 0.0d : latitude2.doubleValue();
                    StoreStock storeStockW02 = v0.W0(this.f93196e);
                    double dDoubleValue3 = (storeStockW02 == null || (geoPoint3 = storeStockW02.getGeoPoint()) == null || (longitude2 = geoPoint3.getLongitude()) == null) ? 0.0d : longitude2.doubleValue();
                    if (dDoubleValue2 == 0.0d && dDoubleValue3 == 0.0d) {
                        return l30.j0.f45804a;
                    }
                    C2262b c2262b = this.f93195d;
                    StoreStock storeStockW03 = v0.W0(this.f93196e);
                    double dDoubleValue4 = (storeStockW03 == null || (geoPoint2 = storeStockW03.getGeoPoint()) == null || (latitude = geoPoint2.getLatitude()) == null) ? 0.0d : latitude.doubleValue();
                    StoreStock storeStockW04 = v0.W0(this.f93196e);
                    if (storeStockW04 != null && (geoPoint = storeStockW04.getGeoPoint()) != null && (longitude = geoPoint.getLongitude()) != null) {
                        dDoubleValue = longitude.doubleValue();
                    }
                    ir.a aVarA = ir.b.a(CameraPosition.g(new LatLng(dDoubleValue4, dDoubleValue), this.f93195d.n().f15840b + 0.1f));
                    kotlin.jvm.internal.s.h(aVarA, "newCameraPosition(...)");
                    this.f93192a = dDoubleValue2;
                    this.f93193b = dDoubleValue3;
                    this.f93194c = 1;
                    if (c2262b.i(aVarA, 200, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g0(f70.o0 o0Var, InterfaceC3848i2<StoreStock> interfaceC3848i2, InterfaceC3848i2<LatLng> interfaceC3848i22, C2262b c2262b, Continuation<? super g0> continuation) {
            super(2, continuation);
            this.f93188b = o0Var;
            this.f93189c = interfaceC3848i2;
            this.f93190d = interfaceC3848i22;
            this.f93191e = c2262b;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g0(this.f93188b, this.f93189c, this.f93190d, this.f93191e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93187a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (v0.W0(this.f93189c) != null) {
                v0.U0(this.f93190d, null);
                f70.k.d(this.f93188b, null, null, new a(this.f93191e, this.f93189c, null), 3, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$2$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StoreFinderUiState f93198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f93199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<TextFieldValue> f93200d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(StoreFinderUiState storeFinderUiState, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<TextFieldValue> interfaceC3848i22, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f93198b = storeFinderUiState;
            this.f93199c = interfaceC3848i2;
            this.f93200d = interfaceC3848i22;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new h(this.f93198b, this.f93199c, this.f93200d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93197a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f93198b.getUserPositionAddress() != null) {
                v0.a1(this.f93199c, this.f93198b.getUserPositionAddress());
                v0.x0(this.f93200d, new TextFieldValue(v0.Z0(this.f93199c), a4.a(v0.Z0(this.f93199c).length()), (z3) null, 4, (DefaultConstructorMarker) null));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$4$1$9$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f70.o0 f93202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<LatLng> f93203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<StoreStock> f93204d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2262b f93205e;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$4$1$9$1$1", f = "StoreFinderHostScreen.kt", l = {644}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            double f93206a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            double f93207b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f93208c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2262b f93209d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<LatLng> f93210e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2262b c2262b, InterfaceC3848i2<LatLng> interfaceC3848i2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f93209d = c2262b;
                this.f93210e = interfaceC3848i2;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f93209d, this.f93210e, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f93208c;
                if (i11 == 0) {
                    l30.v.b(obj);
                    LatLng latLngT0 = v0.T0(this.f93210e);
                    double d11 = latLngT0 != null ? latLngT0.f15847a : 0.0d;
                    LatLng latLngT02 = v0.T0(this.f93210e);
                    double d12 = latLngT02 != null ? latLngT02.f15848b : 0.0d;
                    if (d11 == 0.0d && d12 == 0.0d) {
                        return l30.j0.f45804a;
                    }
                    C2262b c2262b = this.f93209d;
                    LatLng latLngT03 = v0.T0(this.f93210e);
                    double d13 = latLngT03 != null ? latLngT03.f15847a : 0.0d;
                    LatLng latLngT04 = v0.T0(this.f93210e);
                    ir.a aVarA = ir.b.a(CameraPosition.g(new LatLng(d13, latLngT04 != null ? latLngT04.f15848b : 0.0d), this.f93209d.n().f15840b + 2.0f));
                    kotlin.jvm.internal.s.h(aVarA, "newCameraPosition(...)");
                    this.f93206a = d11;
                    this.f93207b = d12;
                    this.f93208c = 1;
                    if (c2262b.i(aVarA, 200, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h0(f70.o0 o0Var, InterfaceC3848i2<LatLng> interfaceC3848i2, InterfaceC3848i2<StoreStock> interfaceC3848i22, C2262b c2262b, Continuation<? super h0> continuation) {
            super(2, continuation);
            this.f93202b = o0Var;
            this.f93203c = interfaceC3848i2;
            this.f93204d = interfaceC3848i22;
            this.f93205e = c2262b;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new h0(this.f93202b, this.f93203c, this.f93204d, this.f93205e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93201a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (v0.T0(this.f93203c) != null) {
                v0.X0(this.f93204d, null);
                f70.k.d(this.f93202b, null, null, new a(this.f93205e, this.f93203c, null), 3, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$3$1", f = "StoreFinderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0.i<String[], Map<String, Boolean>> f93212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String[] f93213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93214d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(d0.i<String[], Map<String, Boolean>> iVar, String[] strArr, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f93212b = iVar;
            this.f93213c = strArr;
            this.f93214d = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new i(this.f93212b, this.f93213c, this.f93214d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93211a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (v0.F0(this.f93214d)) {
                this.f93212b.a(this.f93213c);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class i0 implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f93215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f93216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f93217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f93218d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f93219e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f93220b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f93221c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f93222d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f93220b = c2512z;
                this.f93221c = list;
                this.f93222d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f93220b.h(aVar, this.f93221c, this.f93222d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public i0(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f93215a = interfaceC3848i2;
            this.f93216b = c2512z;
            this.f93217c = c2502p;
            this.f93218d = i11;
            this.f93219e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f93215a.getValue();
            long jI = this.f93216b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f93217c, list, linkedHashMap, this.f93218d);
            this.f93219e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f93216b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l6.e f93223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f93224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f93225c;

        j(l6.e eVar, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<Integer> interfaceC3848i22) {
            this.f93223a = eVar;
            this.f93224b = interfaceC3848i2;
            this.f93225c = interfaceC3848i22;
        }

        public final void a(C2489e constrainAs) {
            InterfaceC2506t interfaceC2506tG;
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.r(companion.a());
            if (v0.Z0(this.f93224b).length() == 0) {
                interfaceC2506tG = companion.c();
            } else {
                l6.e eVar = this.f93223a;
                Integer numN0 = v0.N0(this.f93225c);
                interfaceC2506tG = companion.g(l6.i.j(eVar.I1(numN0 != null ? numN0.intValue() : 0) + l6.i.j(16)));
            }
            constrainAs.o(interfaceC2506tG);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class j0 extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f93226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f93227c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j0(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f93226b = interfaceC3848i2;
            this.f93227c = c2502p;
        }

        public final void a() {
            this.f93226b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f93227c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$4$1$10$1", f = "StoreFinderHostScreen.kt", l = {660}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2262b f93229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<LatLng> f93230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f93231d;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.a<Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2262b f93232a;

            a(C2262b c2262b) {
                this.f93232a = c2262b;
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(this.f93232a.p());
            }
        }

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2262b f93233a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<LatLng> f93234b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3827f2 f93235c;

            b(C2262b c2262b, InterfaceC3848i2<LatLng> interfaceC3848i2, InterfaceC3827f2 interfaceC3827f2) {
                this.f93233a = c2262b;
                this.f93234b = interfaceC3848i2;
                this.f93235c = interfaceC3827f2;
            }

            public final Object c(boolean z11, Continuation<? super l30.j0> continuation) {
                if (v0.z0(this.f93234b) == null) {
                    return l30.j0.f45804a;
                }
                if (!z11) {
                    v0.A0(this.f93234b, this.f93233a.n().f15839a);
                    v0.D0(this.f93235c, this.f93233a.n().f15840b);
                }
                return l30.j0.f45804a;
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(C2262b c2262b, InterfaceC3848i2<LatLng> interfaceC3848i2, InterfaceC3827f2 interfaceC3827f2, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f93229b = c2262b;
            this.f93230c = interfaceC3848i2;
            this.f93231d = interfaceC3827f2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new k(this.f93229b, this.f93230c, this.f93231d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f93228a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarQ = C3837g5.q(new a(this.f93229b));
                b bVar = new b(this.f93229b, this.f93230c, this.f93231d);
                this.f93228a = 1;
                if (gVarQ.collect(bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k0 extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f93236b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k0(C2512z c2512z) {
            super(1);
            this.f93236b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f93236b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f93237a;

        l(C2491f c2491f) {
            this.f93237a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f93237a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.r(companion.a());
            constrainAs.o(companion.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class l0 extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {
        final /* synthetic */ z30.a A;
        final /* synthetic */ InterfaceC3848i2 B;
        final /* synthetic */ InterfaceC3848i2 C;
        final /* synthetic */ InterfaceC3848i2 D;
        final /* synthetic */ InterfaceC3848i2 E;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f93238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f93239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f93240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f93241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l6.e f93242f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f93243g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ StoreFinderUiState f93244h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z30.p f93245i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f93246j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ C2262b f93247k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f93248l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f93249m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ f70.o0 f93250n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f93251o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ List f93252p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ t4.o f93253q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z30.a f93254r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ z30.a f93255x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ z30.l f93256y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l0(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, InterfaceC3848i2 interfaceC3848i22, l6.e eVar, InterfaceC3848i2 interfaceC3848i23, StoreFinderUiState storeFinderUiState, z30.p pVar, InterfaceC3848i2 interfaceC3848i24, C2262b c2262b, InterfaceC3827f2 interfaceC3827f2, InterfaceC3848i2 interfaceC3848i25, f70.o0 o0Var, boolean z11, List list, t4.o oVar, z30.a aVar2, z30.a aVar3, z30.l lVar, z30.a aVar4, InterfaceC3848i2 interfaceC3848i26, InterfaceC3848i2 interfaceC3848i27, InterfaceC3848i2 interfaceC3848i28, InterfaceC3848i2 interfaceC3848i29) {
            super(2);
            this.f93238b = interfaceC3848i2;
            this.f93239c = c2498l;
            this.f93240d = aVar;
            this.f93241e = interfaceC3848i22;
            this.f93242f = eVar;
            this.f93243g = interfaceC3848i23;
            this.f93244h = storeFinderUiState;
            this.f93245i = pVar;
            this.f93246j = interfaceC3848i24;
            this.f93247k = c2262b;
            this.f93248l = interfaceC3827f2;
            this.f93249m = interfaceC3848i25;
            this.f93250n = o0Var;
            this.f93251o = z11;
            this.f93252p = list;
            this.f93253q = oVar;
            this.f93254r = aVar2;
            this.f93255x = aVar3;
            this.f93256y = lVar;
            this.A = aVar4;
            this.B = interfaceC3848i26;
            this.C = interfaceC3848i27;
            this.D = interfaceC3848i28;
            this.E = interfaceC3848i29;
        }

        /* JADX WARN: Removed duplicated region for block: B:179:0x085b  */
        /* JADX WARN: Removed duplicated region for block: B:182:0x0866  */
        /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0355  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x036d  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0386  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0437  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(kotlin.InterfaceC3901q r55, int r56) {
            /*
                Method dump skipped, instruction units count: 2154
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: zd0.v0.l0.a(z3.q, int):void");
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class m implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<StoreFinderStoreStockUiModel> f93257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<StoreStock> f93258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<LatLng> f93259c;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<StoreStock, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<StoreStock> f93260a;

            a(InterfaceC3848i2<StoreStock> interfaceC3848i2) {
                this.f93260a = interfaceC3848i2;
            }

            public final void a(StoreStock it) {
                kotlin.jvm.internal.s.i(it, "it");
                v0.X0(this.f93260a, it);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(StoreStock storeStock) {
                a(storeStock);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b implements z30.l<LatLng, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<LatLng> f93261a;

            b(InterfaceC3848i2<LatLng> interfaceC3848i2) {
                this.f93261a = interfaceC3848i2;
            }

            public final void a(LatLng it) {
                kotlin.jvm.internal.s.i(it, "it");
                v0.U0(this.f93261a, it);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(LatLng latLng) {
                a(latLng);
                return l30.j0.f45804a;
            }
        }

        m(List<StoreFinderStoreStockUiModel> list, InterfaceC3848i2<StoreStock> interfaceC3848i2, InterfaceC3848i2<LatLng> interfaceC3848i22) {
            this.f93257a = list;
            this.f93258b = interfaceC3848i2;
            this.f93259c = interfaceC3848i22;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            Double longitude;
            Double latitude;
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-237255957, i11, -1, "nl.kruidvat.customer.app.ui.stores.StoreFinderScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreFinderHostScreen.kt:689)");
            }
            List<StoreFinderStoreStockUiModel> list = this.f93257a;
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
            for (StoreFinderStoreStockUiModel storeFinderStoreStockUiModel : list) {
                GeoPoint geoPoint = storeFinderStoreStockUiModel.getStoreStock().getGeoPoint();
                double dDoubleValue = 0.0d;
                double dDoubleValue2 = (geoPoint == null || (latitude = geoPoint.getLatitude()) == null) ? 0.0d : latitude.doubleValue();
                GeoPoint geoPoint2 = storeFinderStoreStockUiModel.getStoreStock().getGeoPoint();
                if (geoPoint2 != null && (longitude = geoPoint2.getLongitude()) != null) {
                    dDoubleValue = longitude.doubleValue();
                }
                arrayList.add(new StoreClusterItem(new LatLng(dDoubleValue2, dDoubleValue), "store_" + storeFinderStoreStockUiModel.getStoreStock().getExternalId(), "", storeFinderStoreStockUiModel.getStoreStock()));
            }
            StoreStock storeStockW0 = v0.W0(this.f93258b);
            boolean zX = interfaceC3901q.X(this.f93258b);
            InterfaceC3848i2<StoreStock> interfaceC3848i2 = this.f93258b;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(interfaceC3848i2);
                interfaceC3901q.w(objE);
            }
            z30.l lVar = (z30.l) objE;
            InterfaceC3848i2<LatLng> interfaceC3848i22 = this.f93259c;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new b(interfaceC3848i22);
                interfaceC3901q.w(objE2);
            }
            v0.L(arrayList, lVar, (z30.l) objE2, storeStockW0, interfaceC3901q, 384, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class n implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f93262a = new n();

        n() {
        }

        public final Integer a(int i11) {
            return Integer.valueOf(i11 * 2);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class o implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f93263a = new o();

        o() {
        }

        public final Integer a(int i11) {
            return Integer.valueOf(i11 * 4);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class p implements z30.q<InterfaceC2223m, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<StoreFinderStoreStockUiModel> f93264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StoreFinderUiState f93265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<StoreStock> f93266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<StoreStock, Boolean, l30.j0> f93267d;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<StoreStock> f93268a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.p<StoreStock, Boolean, l30.j0> f93269b;

            /* JADX WARN: Multi-variable type inference failed */
            a(InterfaceC3848i2<StoreStock> interfaceC3848i2, z30.p<? super StoreStock, ? super Boolean, l30.j0> pVar) {
                this.f93268a = interfaceC3848i2;
                this.f93269b = pVar;
            }

            public final void a() {
                StoreStock storeStockW0 = v0.W0(this.f93268a);
                if (storeStockW0 != null) {
                    this.f93269b.invoke(storeStockW0, Boolean.TRUE);
                }
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        p(List<StoreFinderStoreStockUiModel> list, StoreFinderUiState storeFinderUiState, InterfaceC3848i2<StoreStock> interfaceC3848i2, z30.p<? super StoreStock, ? super Boolean, l30.j0> pVar) {
            this.f93264a = list;
            this.f93265b = storeFinderUiState;
            this.f93266c = interfaceC3848i2;
            this.f93267d = pVar;
        }

        public final void a(InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
            Object next;
            kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3804c0.m()) {
                C3804c0.q(-1971297080, i11, -1, "nl.kruidvat.customer.app.ui.stores.StoreFinderScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreFinderHostScreen.kt:724)");
            }
            m.Companion companion = o4.m.INSTANCE;
            List<StoreFinderStoreStockUiModel> list = this.f93264a;
            InterfaceC3848i2<StoreStock> interfaceC3848i2 = this.f93266c;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.s.e(((StoreFinderStoreStockUiModel) next).getStoreStock(), v0.W0(interfaceC3848i2))) {
                        break;
                    }
                }
            }
            StoreFinderStoreStockUiModel storeFinderStoreStockUiModel = (StoreFinderStoreStockUiModel) next;
            LatLng userPosition = this.f93265b.getUserPosition();
            boolean zX = interfaceC3901q.X(this.f93266c) | interfaceC3901q.X(this.f93267d);
            InterfaceC3848i2<StoreStock> interfaceC3848i22 = this.f93266c;
            z30.p<StoreStock, Boolean, l30.j0> pVar = this.f93267d;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(interfaceC3848i22, pVar);
                interfaceC3901q.w(objE);
            }
            v0.T(companion, storeFinderStoreStockUiModel, userPosition, (z30.a) objE, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC2223m interfaceC2223m, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC2223m, interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class q implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f93270a;

        q(C2491f c2491f) {
            this.f93270a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f93270a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.r(companion.a());
            constrainAs.o(companion.c());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class r implements z30.l<v2.r0, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<StoreFinderStoreStockUiModel> f93271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StoreFinderUiState f93272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<StoreStock, Boolean, l30.j0> f93273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<z30.a<Boolean>> f93274d;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.p<StoreStock, Boolean, l30.j0> f93275a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ StoreFinderStoreStockUiModel f93276b;

            /* JADX WARN: Multi-variable type inference failed */
            a(z30.p<? super StoreStock, ? super Boolean, l30.j0> pVar, StoreFinderStoreStockUiModel storeFinderStoreStockUiModel) {
                this.f93275a = pVar;
                this.f93276b = storeFinderStoreStockUiModel;
            }

            public final void a() {
                this.f93275a.invoke(this.f93276b.getStoreStock(), Boolean.FALSE);
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements z30.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f93277a = new b();

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(StoreFinderStoreStockUiModel storeFinderStoreStockUiModel) {
                return null;
            }
        }

        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c implements z30.l<Integer, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f93278a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List f93279b;

            public c(z30.l lVar, List list) {
                this.f93278a = lVar;
                this.f93279b = list;
            }

            public final Object a(int i11) {
                return this.f93278a.invoke(this.f93279b.get(i11));
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return a(num.intValue());
            }
        }

        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class d implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f93280a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ StoreFinderUiState f93281b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.p f93282c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2 f93283d;

            public d(List list, StoreFinderUiState storeFinderUiState, z30.p pVar, InterfaceC3848i2 interfaceC3848i2) {
                this.f93280a = list;
                this.f93281b = storeFinderUiState;
                this.f93282c = pVar;
                this.f93283d = interfaceC3848i2;
            }

            public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
                int i13;
                if ((i12 & 6) == 0) {
                    i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
                } else {
                    i13 = i12;
                }
                if ((i12 & 48) == 0) {
                    i13 |= interfaceC3901q.d(i11) ? 32 : 16;
                }
                if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                StoreFinderStoreStockUiModel storeFinderStoreStockUiModel = (StoreFinderStoreStockUiModel) this.f93280a.get(i11);
                interfaceC3901q.Y(948105366);
                o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
                LatLng userPosition = this.f93281b.getUserPosition();
                boolean zBooleanValue = ((Boolean) v0.E0(this.f93283d).invoke()).booleanValue();
                boolean zX = interfaceC3901q.X(this.f93282c) | interfaceC3901q.G(storeFinderStoreStockUiModel);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new a(this.f93282c, storeFinderStoreStockUiModel);
                    interfaceC3901q.w(objE);
                }
                e1.i(mVarH, storeFinderStoreStockUiModel, userPosition, false, zBooleanValue, false, (z30.a) objE, interfaceC3901q, 6, 40);
                interfaceC3901q.R();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.r
            public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
                a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        r(List<StoreFinderStoreStockUiModel> list, StoreFinderUiState storeFinderUiState, z30.p<? super StoreStock, ? super Boolean, l30.j0> pVar, InterfaceC3848i2<z30.a<Boolean>> interfaceC3848i2) {
            this.f93271a = list;
            this.f93272b = storeFinderUiState;
            this.f93273c = pVar;
            this.f93274d = interfaceC3848i2;
        }

        public final void a(v2.r0 LazyColumn) {
            kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
            v2.r0.g(LazyColumn, null, null, zd0.g.f92987a.i(), 3, null);
            List<StoreFinderStoreStockUiModel> list = this.f93271a;
            StoreFinderUiState storeFinderUiState = this.f93272b;
            z30.p<StoreStock, Boolean, l30.j0> pVar = this.f93273c;
            InterfaceC3848i2<z30.a<Boolean>> interfaceC3848i2 = this.f93274d;
            LazyColumn.c(list.size(), null, new c(b.f93277a, list), h4.m.c(802480018, true, new d(list, storeFinderUiState, pVar, interfaceC3848i2)));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(v2.r0 r0Var) {
            a(r0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class s implements z30.q<InterfaceC2223m, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f93284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f93285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93286c;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.a<l30.j0> f93287a;

            a(z30.a<l30.j0> aVar) {
                this.f93287a = aVar;
            }

            public final void a() {
                this.f93287a.invoke();
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b implements z30.l<u5.i0, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f93288a = new b();

            b() {
            }

            public final void a(u5.i0 semantics) {
                kotlin.jvm.internal.s.i(semantics, "$this$semantics");
                u5.g0.F0(semantics, 1.0f);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
                a(i0Var);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class c implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f93289a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<Boolean> f93290b;

            c(boolean z11, InterfaceC3848i2<Boolean> interfaceC3848i2) {
                this.f93289a = z11;
                this.f93290b = interfaceC3848i2;
            }

            public final void a() {
                if (this.f93289a) {
                    return;
                }
                v0.K0(this.f93290b, !v0.J0(r0));
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class d implements z30.l<u5.i0, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f93291a = new d();

            d() {
            }

            public final void a(u5.i0 semantics) {
                kotlin.jvm.internal.s.i(semantics, "$this$semantics");
                u5.g0.p0(semantics, u5.l.INSTANCE.a());
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
                a(i0Var);
                return l30.j0.f45804a;
            }
        }

        s(z30.a<l30.j0> aVar, boolean z11, InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f93284a = aVar;
            this.f93285b = z11;
            this.f93286c = interfaceC3848i2;
        }

        public final void a(InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
            kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3804c0.m()) {
                C3804c0.q(1492134684, i11, -1, "nl.kruidvat.customer.app.ui.stores.StoreFinderScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreFinderHostScreen.kt:368)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarH = x3.h(companion, 0.0f, 1, null);
            e.c cVarI = o4.e.INSTANCE.i();
            j.f fVarH = t2.j.f70622a.h();
            z30.a<l30.j0> aVar = this.f93284a;
            boolean z11 = this.f93285b;
            InterfaceC3848i2<Boolean> interfaceC3848i2 = this.f93286c;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarH, cVarI, interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            float f11 = 16;
            o4.m mVarA = s4.f.a(e3.r(companion, l6.i.j(f11), l6.i.j(f11), 0.0f, 0.0f, 12, null), b3.g.f());
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(aVar);
                interfaceC3901q.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVarA, (z30.a) objE);
            Object objE2 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion3.a()) {
                objE2 = b.f93288a;
                interfaceC3901q.w(objE2);
            }
            o4.m mVarD = u5.w.d(mVarL, false, (z30.l) objE2, 1, null);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_arrow_back, interfaceC3901q, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_button_navigate_back, interfaceC3901q, 6);
            long jB = ce0.a.B();
            int i12 = z4.c.f91912g;
            C3559x2.e(cVarC, strB, mVarD, jB, interfaceC3901q, i12 | 3072, 0);
            o4.m mVarR = x3.r(e3.r(companion, 0.0f, l6.i.j(f11), l6.i.j(f11), 0.0f, 9, null), l6.i.j(24));
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.X(interfaceC3848i2);
            Object objE3 = interfaceC3901q.E();
            if (zB || objE3 == companion3.a()) {
                objE3 = new c(z11, interfaceC3848i2);
                interfaceC3901q.w(objE3);
            }
            o4.m mVarL2 = ee0.l0.l(mVarR, (z30.a) objE3);
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion3.a()) {
                objE4 = d.f93291a;
                interfaceC3901q.w(objE4);
            }
            C3559x2.e(s5.d.c((v0.J0(interfaceC3848i2) || z11) ? nl.kruidvat.voordeelkaart.R.drawable.ic_list : nl.kruidvat.voordeelkaart.R.drawable.icon_map, interfaceC3901q, 0), s5.f.b((v0.J0(interfaceC3848i2) || z11) ? nl.kruidvat.voordeelkaart.R.string.accessibility_store_finder_list_mode : nl.kruidvat.voordeelkaart.R.string.accessibility_store_finder_map_mode, interfaceC3901q, 0), u5.w.d(mVarL2, false, (z30.l) objE4, 1, null), ce0.a.B(), interfaceC3901q, i12 | 3072, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC2223m interfaceC2223m, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC2223m, interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class t implements z30.l<InterfaceC2371a0, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f93292a;

        t(InterfaceC3848i2<Integer> interfaceC3848i2) {
            this.f93292a = interfaceC3848i2;
        }

        public final void a(InterfaceC2371a0 it) {
            kotlin.jvm.internal.s.i(it, "it");
            if (v0.N0(this.f93292a) == null) {
                v0.O0(this.f93292a, Integer.valueOf((int) (it.b() & 4294967295L)));
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC2371a0 interfaceC2371a0) {
            a(interfaceC2371a0);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class u implements z30.l<TextFieldValue, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f93293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4.o f93294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f93295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<TextFieldValue> f93296d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93298f;

        u(z30.a<l30.j0> aVar, t4.o oVar, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<TextFieldValue> interfaceC3848i22, InterfaceC3848i2<Boolean> interfaceC3848i23, InterfaceC3848i2<Boolean> interfaceC3848i24) {
            this.f93293a = aVar;
            this.f93294b = oVar;
            this.f93295c = interfaceC3848i2;
            this.f93296d = interfaceC3848i22;
            this.f93297e = interfaceC3848i23;
            this.f93298f = interfaceC3848i24;
        }

        public final void a(TextFieldValue it) {
            kotlin.jvm.internal.s.i(it, "it");
            v0.a1(this.f93295c, it.l());
            v0.x0(this.f93296d, it);
            v0.Q0(this.f93297e, true);
            if (kotlin.jvm.internal.s.e(v0.Z0(this.f93295c), "")) {
                this.f93293a.invoke();
                this.f93294b.C(true);
                v0.Q0(this.f93297e, false);
                v0.S0(this.f93298f, false);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(TextFieldValue textFieldValue) {
            a(textFieldValue);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class v implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f93299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f93300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93302d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<TextFieldValue> f93303e;

        v(z30.a<l30.j0> aVar, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<Boolean> interfaceC3848i22, InterfaceC3848i2<Boolean> interfaceC3848i23, InterfaceC3848i2<TextFieldValue> interfaceC3848i24) {
            this.f93299a = aVar;
            this.f93300b = interfaceC3848i2;
            this.f93301c = interfaceC3848i22;
            this.f93302d = interfaceC3848i23;
            this.f93303e = interfaceC3848i24;
        }

        public final void a() {
            v0.a1(this.f93300b, "");
            v0.Q0(this.f93301c, false);
            v0.S0(this.f93302d, false);
            this.f93299a.invoke();
            v0.x0(this.f93303e, new TextFieldValue(v0.Z0(this.f93300b), a4.a(0), (z3) null, 4, (DefaultConstructorMarker) null));
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class w implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f93304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93306c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<z30.a<Boolean>> f93307d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93308e;

        w(z30.a<l30.j0> aVar, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<Boolean> interfaceC3848i22, InterfaceC3848i2<z30.a<Boolean>> interfaceC3848i23, InterfaceC3848i2<Boolean> interfaceC3848i24) {
            this.f93304a = aVar;
            this.f93305b = interfaceC3848i2;
            this.f93306c = interfaceC3848i22;
            this.f93307d = interfaceC3848i23;
            this.f93308e = interfaceC3848i24;
        }

        public final void a() {
            v0.Q0(this.f93305b, false);
            v0.S0(this.f93306c, true);
            if (((Boolean) v0.E0(this.f93307d).invoke()).booleanValue()) {
                this.f93304a.invoke();
            } else {
                v0.G0(this.f93308e, true);
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class x implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f93309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f70.o0 f93310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f93311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93312d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<TextFieldValue> f93313e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ t4.o f93314f;

        /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreenKt$StoreFinderScreen$4$1$2$6$1$1", f = "StoreFinderHostScreen.kt", l = {453}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f93315a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ t4.o f93316b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t4.o oVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f93316b = oVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f93316b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f93315a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    this.f93315a = 1;
                    if (f70.y0.b(300L, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                t4.o.A(this.f93316b, false, 1, null);
                return l30.j0.f45804a;
            }
        }

        x(z30.a<l30.j0> aVar, f70.o0 o0Var, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<Boolean> interfaceC3848i22, InterfaceC3848i2<TextFieldValue> interfaceC3848i23, t4.o oVar) {
            this.f93309a = aVar;
            this.f93310b = o0Var;
            this.f93311c = interfaceC3848i2;
            this.f93312d = interfaceC3848i22;
            this.f93313e = interfaceC3848i23;
            this.f93314f = oVar;
        }

        public final void a() {
            v0.a1(this.f93311c, "");
            this.f93309a.invoke();
            v0.S0(this.f93312d, false);
            v0.x0(this.f93313e, new TextFieldValue("", a4.a(0), (z3) null, 4, (DefaultConstructorMarker) null));
            f70.k.d(this.f93310b, null, null, new a(this.f93314f, null), 3, null);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class y implements z30.l<String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f93317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f93319c;

        /* JADX WARN: Multi-variable type inference failed */
        y(z30.l<? super String, l30.j0> lVar, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<Boolean> interfaceC3848i22) {
            this.f93317a = lVar;
            this.f93318b = interfaceC3848i2;
            this.f93319c = interfaceC3848i22;
        }

        public final void a(String it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f93317a.invoke(it);
            v0.S0(this.f93318b, true);
            v0.Q0(this.f93319c, false);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            a(str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class z implements z30.a<InterfaceC3848i2<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final z f93320a = new z();

        z() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3848i2<Boolean> invoke() {
            return C3886n5.e(Boolean.FALSE, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(InterfaceC3848i2<LatLng> interfaceC3848i2, LatLng latLng) {
        interfaceC3848i2.setValue(latLng);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3827f2 B0() {
        return C3835g3.a(8.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float C0(InterfaceC3827f2 interfaceC3827f2) {
        return interfaceC3827f2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(InterfaceC3827f2 interfaceC3827f2, float f11) {
        interfaceC3827f2.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z30.a<Boolean> E0(InterfaceC3848i2<z30.a<Boolean>> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H0(z30.a aVar, InterfaceC3848i2 interfaceC3848i2, Map permissions) {
        kotlin.jvm.internal.s.i(permissions, "permissions");
        Iterator it = permissions.values().iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                break;
            }
            boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
            if (((Boolean) next).booleanValue() && zBooleanValue) {
                z11 = true;
            }
            next = Boolean.valueOf(z11);
        }
        if (((Boolean) next).booleanValue()) {
            aVar.invoke();
        }
        G0(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 I0(boolean z11) {
        return C3886n5.e(Boolean.valueOf(!z11), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void L(final java.util.List<zd0.StoreClusterItem> r16, final z30.l<? super com.ovolab.asw.consumer2.network.model.store.StoreStock, l30.j0> r17, final z30.l<? super com.google.android.gms.maps.model.LatLng, l30.j0> r18, com.ovolab.asw.consumer2.network.model.store.StoreStock r19, kotlin.InterfaceC3901q r20, final int r21, final int r22) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zd0.v0.L(java.util.List, z30.l, z30.l, com.ovolab.asw.consumer2.network.model.store.StoreStock, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 L0() {
        return C3886n5.e(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(StoreStock storeStock, StoreClusterItem it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1883207622, i11, -1, "nl.kruidvat.customer.app.ui.stores.DefaultClustering.<anonymous> (StoreFinderHostScreen.kt:857)");
        }
        k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_location_pointer, interfaceC3901q, 6), "marker", x3.r(o4.m.INSTANCE, l6.i.j((!kotlin.jvm.internal.s.e(it.getStore().getExternalId(), storeStock != null ? storeStock.getExternalId() : null) || storeStock == null) ? 36 : 54)), null, null, 0.0f, null, interfaceC3901q, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 M0() {
        return C3886n5.e(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(ex.c cVar, final z30.l lVar, final z30.l lVar2) {
        if (cVar == null) {
            return l30.j0.f45804a;
        }
        cVar.n(new c.InterfaceC0384c() { // from class: zd0.m
            @Override // ex.c.InterfaceC0384c
            public final boolean a(ex.a aVar) {
                return v0.O(lVar, aVar);
            }
        });
        cVar.o(new c.f() { // from class: zd0.n
            @Override // ex.c.f
            public final boolean a(ex.b bVar) {
                return v0.P(lVar2, (StoreClusterItem) bVar);
            }
        });
        cVar.p(new c.g() { // from class: zd0.o
            @Override // ex.c.g
            public final void a(ex.b bVar) {
                v0.Q((StoreClusterItem) bVar);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer N0(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(z30.l lVar, ex.a aVar) {
        LatLng position = aVar.getPosition();
        kotlin.jvm.internal.s.h(position, "getPosition(...)");
        lVar.invoke(position);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(InterfaceC3848i2<Integer> interfaceC3848i2, Integer num) {
        interfaceC3848i2.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(z30.l lVar, StoreClusterItem storeClusterItem) {
        e90.a.f25306a.a(new c90.d(storeClusterItem.getStore().getExternalId()));
        lVar.invoke(storeClusterItem.getStore());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(ex.c cVar, gx.a aVar) {
        if (!kotlin.jvm.internal.s.e(cVar != null ? cVar.l() : null, aVar) && cVar != null) {
            if (aVar == null) {
                return l30.j0.f45804a;
            }
            cVar.q(aVar);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(List list, z30.l lVar, z30.l lVar2, StoreStock storeStock, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        L(list, lVar, lVar2, storeStock, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    public static final void T(o4.m mVar, final StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, final LatLng latLng, final z30.a<l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        LatLng latLng2;
        final z30.a<l30.j0> aVar;
        final o4.m mVar3;
        InterfaceC3878m4 interfaceC3878m4M;
        z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar;
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1408126024);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(storeFinderStoreStockUiModel) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            latLng2 = latLng;
            i13 |= interfaceC3901qJ.G(latLng2) ? 256 : 128;
        } else {
            latLng2 = latLng;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            final o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1408126024, i13, -1, "nl.kruidvat.customer.app.ui.stores.MapStoreBottomItemComposable (StoreFinderHostScreen.kt:901)");
            }
            if (storeFinderStoreStockUiModel == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    final LatLng latLng3 = latLng2;
                    pVar = new z30.p() { // from class: zd0.g0
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return v0.U(mVar4, storeFinderStoreStockUiModel, latLng3, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3878m4M.a(pVar);
                }
                return;
            }
            o4.m mVar5 = mVar4;
            aVar = onClick;
            final Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(new z30.a() { // from class: zd0.o0
                    @Override // z30.a
                    public final Object invoke() {
                        return Boolean.valueOf(v0.V(context));
                    }
                }, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new t4.d0();
                interfaceC3901qJ.w(objE2);
            }
            t4.d0 d0Var = (t4.d0) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = new a(d0Var, null);
                interfaceC3901qJ.w(objE3);
            }
            C3833g1.f(storeFinderStoreStockUiModel, (z30.p) objE3, interfaceC3901qJ, (i13 >> 3) & 14);
            float f11 = 16;
            o4.m mVarA = s4.f.a(mVar5, b3.g.c(l6.i.j(f11)));
            boolean zG = interfaceC3901qJ.G(storeFinderStoreStockUiModel) | ((i13 & 7168) == 2048);
            Object objE4 = interfaceC3901qJ.E();
            if (zG || objE4 == companion.a()) {
                objE4 = new z30.a() { // from class: zd0.p0
                    @Override // z30.a
                    public final Object invoke() {
                        return v0.X(storeFinderStoreStockUiModel, aVar);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            o4.m mVarA2 = t4.g0.a(n2.w0.b(x3.h(n2.j.c(ee0.l0.l(mVarA, (z30.a) objE4), ce0.a.c(), b3.g.c(l6.i.j(f11))), 0.0f, 1, null), false, null, 3, null), d0Var);
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = new z30.l() { // from class: zd0.q0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return v0.Y((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE5);
            }
            o4.m mVarD = u5.w.d(mVarA2, false, (z30.l) objE5, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarD);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            e1.i(e3.p(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 1, null), storeFinderStoreStockUiModel, latLng, true, W(interfaceC3848i2).invoke().booleanValue(), false, null, interfaceC3901qJ, (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 3078 | (i13 & 896), 96);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            aVar = onClick;
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final z30.a<l30.j0> aVar2 = aVar;
            pVar = new z30.p() { // from class: zd0.r0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v0.Z(mVar3, storeFinderStoreStockUiModel, latLng, aVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LatLng T0(InterfaceC3848i2<LatLng> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(o4.m mVar, StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, LatLng latLng, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        T(mVar, storeFinderStoreStockUiModel, latLng, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(InterfaceC3848i2<LatLng> interfaceC3848i2, LatLng latLng) {
        interfaceC3848i2.setValue(latLng);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V(Context context) {
        return b7.a.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V0(o4.m mVar, StoreFinderUiState storeFinderUiState, z30.p pVar, z30.a aVar, boolean z11, z30.l lVar, z30.a aVar2, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        t0(mVar, storeFinderUiState, pVar, aVar, z11, lVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final z30.a<Boolean> W(InterfaceC3848i2<z30.a<Boolean>> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoreStock W0(InterfaceC3848i2<StoreStock> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, z30.a aVar) {
        e90.a.f25306a.a(new c90.b(storeFinderStoreStockUiModel.getStoreStock().getExternalId()));
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(InterfaceC3848i2<StoreStock> interfaceC3848i2, StoreStock storeStock) {
        interfaceC3848i2.setValue(storeStock);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.k0(semantics, u5.i.INSTANCE.b());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 Y0(StoreFinderUiState storeFinderUiState) {
        String userPositionAddress = storeFinderUiState.getUserPositionAddress();
        if (userPositionAddress == null) {
            userPositionAddress = "";
        }
        return C3886n5.e(userPositionAddress, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(o4.m mVar, StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, LatLng latLng, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        T(mVar, storeFinderStoreStockUiModel, latLng, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Z0(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    public static final void a0(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-2066131538);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-2066131538, i13, -1, "nl.kruidvat.customer.app.ui.stores.NoStoreComposable (StoreFinderHostScreen.kt:947)");
            }
            o4.m mVarN = e3.n(x3.f(mVar3, 0.0f, 1, null), l6.i.j(16));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.e(), o4.e.INSTANCE.g(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_no_stores, interfaceC3901qJ, 6), "no stores icon", null, r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3120, 4);
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarR = e3.r(companion2, 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null);
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: zd0.k
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return v0.b0((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarD = u5.w.d(mVarR, false, (z30.l) objE, 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.no_store_title, interfaceC3901qJ, 6);
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight fontWeight = new FontWeight(700);
            long jU0 = ce0.a.u0();
            j.Companion companion3 = i6.j.INSTANCE;
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVar4 = mVar3;
            C3423nc.o(strB, mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 0, 0, 131068);
            o4.m mVarR2 = e3.r(companion2, 0.0f, l6.i.j((float) 0.5d), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.no_store_subtitle, interfaceC3901q2, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zd0.v
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v0.c0(mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a1(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        a0(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d0(o4.m r16, com.google.android.gms.maps.model.LatLng r17, boolean r18, final z30.a<l30.j0> r19, final z30.a<l30.j0> r20, kotlin.InterfaceC3901q r21, final int r22, final int r23) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zd0.v0.d0(o4.m, com.google.android.gms.maps.model.LatLng, boolean, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e0(o4.m mVar, final LatLng latLng, final z30.a aVar, final boolean z11, final z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        C1876s1 c1876s1;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1785507934, i11, -1, "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreen.<anonymous> (StoreFinderHostScreen.kt:129)");
            }
            final C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901q, 0);
            interfaceC3901q.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901q, 0);
            interfaceC3901q.Y(-1633490746);
            boolean zX = interfaceC3901q.X(null) | interfaceC3901q.X(aVarI);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = xj0.a.c(aVarI, kotlin.jvm.internal.o0.c(i1.class), null, null, 4, null);
                interfaceC3901q.w(objE);
            }
            interfaceC3901q.R();
            interfaceC3901q.R();
            final i1 i1Var = (i1) objE;
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(i1Var.D(), null, null, null, interfaceC3901q, 0, 7);
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE2 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE2 == companion.a()) {
                objE2 = new b(null);
                interfaceC3901q.w(objE2);
            }
            C3833g1.f(j0Var, (z30.p) objE2, interfaceC3901q, 6);
            boolean zG = interfaceC3901q.G(i1Var) | interfaceC3901q.G(latLng) | interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.X(aVar) | interfaceC3901q.b(z11) | interfaceC3901q.X(aVar2) | interfaceC3901q.G(c1876s1B);
            Object objE3 = interfaceC3901q.E();
            if (zG || objE3 == companion.a()) {
                Object obj = new z30.l() { // from class: zd0.t
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return v0.g0(i1Var, latLng, aVar, z11, interfaceC3928t5C, aVar2, c1876s1B, (C1864p1) obj2);
                    }
                };
                c1876s1 = c1876s1B;
                interfaceC3901q.w(obj);
                objE3 = obj;
            } else {
                c1876s1 = c1876s1B;
            }
            g9.f(c1876s1, "STORES_LIST", mVar, null, null, null, null, null, null, (z30.l) objE3, interfaceC3901q, 0, 504);
            zd0.j destination = f0(interfaceC3928t5C).getDestination();
            boolean zX2 = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(c1876s1);
            Object objE4 = interfaceC3901q.E();
            if (zX2 || objE4 == companion.a()) {
                objE4 = new e(interfaceC3928t5C, c1876s1, null);
                interfaceC3901q.w(objE4);
            }
            C3833g1.f(destination, (z30.p) objE4, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoreFinderUiState f0(InterfaceC3928t5<StoreFinderUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g0(final i1 i1Var, final LatLng latLng, final z30.a aVar, final boolean z11, final InterfaceC3928t5 interfaceC3928t5, final z30.a aVar2, final C1876s1 c1876s1, C1864p1 KVNavHost) {
        kotlin.jvm.internal.s.i(KVNavHost, "$this$KVNavHost");
        g9.s.c(KVNavHost, "STORES_LIST", null, null, null, null, null, null, null, h4.m.c(-1228234708, true, new z30.r() { // from class: zd0.u
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return v0.h0(i1Var, latLng, aVar, z11, interfaceC3928t5, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "STORE_DETAILS", null, null, null, null, null, null, null, h4.m.c(-610516573, true, new z30.r() { // from class: zd0.w
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return v0.m0(aVar2, c1876s1, interfaceC3928t5, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h0(final i1 i1Var, LatLng latLng, z30.a aVar, boolean z11, InterfaceC3928t5 interfaceC3928t5, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1228234708, i11, -1, "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreFinderHostScreen.kt:147)");
        }
        l30.j0 j0Var = l30.j0.f45804a;
        boolean zG = interfaceC3901q.G(i1Var);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new c(i1Var, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(j0Var, (z30.p) objE, interfaceC3901q, 6);
        boolean zG2 = interfaceC3901q.G(i1Var) | interfaceC3901q.G(latLng);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new d(i1Var, latLng, null);
            interfaceC3901q.w(objE2);
        }
        C3833g1.f(j0Var, (z30.p) objE2, interfaceC3901q, 6);
        o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        StoreFinderUiState storeFinderUiStateF0 = f0(interfaceC3928t5);
        boolean zG3 = interfaceC3901q.G(i1Var);
        Object objE3 = interfaceC3901q.E();
        if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.p() { // from class: zd0.a0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v0.i0(i1Var, (StoreStock) obj, ((Boolean) obj2).booleanValue());
                }
            };
            interfaceC3901q.w(objE3);
        }
        z30.p pVar = (z30.p) objE3;
        boolean zG4 = interfaceC3901q.G(i1Var);
        Object objE4 = interfaceC3901q.E();
        if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new z30.l() { // from class: zd0.b0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return v0.j0(i1Var, (String) obj);
                }
            };
            interfaceC3901q.w(objE4);
        }
        z30.l lVar = (z30.l) objE4;
        boolean zG5 = interfaceC3901q.G(i1Var);
        Object objE5 = interfaceC3901q.E();
        if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
            objE5 = new z30.a() { // from class: zd0.c0
                @Override // z30.a
                public final Object invoke() {
                    return v0.k0(i1Var);
                }
            };
            interfaceC3901q.w(objE5);
        }
        z30.a aVar2 = (z30.a) objE5;
        boolean zG6 = interfaceC3901q.G(i1Var);
        Object objE6 = interfaceC3901q.E();
        if (zG6 || objE6 == InterfaceC3901q.INSTANCE.a()) {
            objE6 = new z30.a() { // from class: zd0.d0
                @Override // z30.a
                public final Object invoke() {
                    return v0.l0(i1Var);
                }
            };
            interfaceC3901q.w(objE6);
        }
        t0(mVarF, storeFinderUiStateF0, pVar, aVar, z11, lVar, aVar2, (z30.a) objE6, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i0(i1 i1Var, StoreStock store, boolean z11) {
        kotlin.jvm.internal.s.i(store, "store");
        i1Var.F(store, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j0(i1 i1Var, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        i1Var.G(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k0(i1 i1Var) {
        i1Var.A();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l0(i1 i1Var) {
        i1Var.E();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m0(z30.a aVar, final C1876s1 c1876s1, InterfaceC3928t5 interfaceC3928t5, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-610516573, i11, -1, "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreFinderHostScreen.kt:176)");
        }
        List<x7> listG = f0(interfaceC3928t5).g();
        StoreFinderStoreStockUiModel storeDetails = f0(interfaceC3928t5).getStoreDetails();
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new z30.a() { // from class: zd0.x
                @Override // z30.a
                public final Object invoke() {
                    return v0.n0();
                }
            };
            interfaceC3901q.w(objE);
        }
        z30.a aVar2 = (z30.a) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            objE2 = new z30.a() { // from class: zd0.y
                @Override // z30.a
                public final Object invoke() {
                    return v0.o0();
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.a aVar3 = (z30.a) objE2;
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            objE3 = new z30.a() { // from class: zd0.z
                @Override // z30.a
                public final Object invoke() {
                    return v0.p0(c1876s1);
                }
            };
            interfaceC3901q.w(objE3);
        }
        yd0.n0.r(null, null, storeDetails, listG, aVar2, aVar3, aVar, (z30.a) objE3, interfaceC3901q, 221184, 3);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p0(C1876s1 c1876s1) {
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q0(final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1033958781, i11, -1, "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreen.<anonymous> (StoreFinderHostScreen.kt:194)");
            }
            C3238b7.f(null, h4.m.e(557537849, true, new z30.p() { // from class: zd0.s
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v0.r0(aVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, null, null, 0, 0L, 0L, null, zd0.g.f92987a.j(), interfaceC3901q, 805306416, 509);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r0(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(557537849, i11, -1, "nl.kruidvat.customer.app.ui.stores.StoreFinderHostScreen.<anonymous>.<anonymous> (StoreFinderHostScreen.kt:196)");
            }
            ug.c(null, null, null, null, null, null, false, 0L, 0L, l6.i.j(0), 0.0f, null, false, null, 0L, null, false, aVar, null, interfaceC3901q, 805306368, 0, 392703);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s0(o4.m mVar, LatLng latLng, boolean z11, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d0(mVar, latLng, z11, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t0(o4.m r39, final zd0.StoreFinderUiState r40, final z30.p<? super com.ovolab.asw.consumer2.network.model.store.StoreStock, ? super java.lang.Boolean, l30.j0> r41, final z30.a<l30.j0> r42, boolean r43, final z30.l<? super java.lang.String, l30.j0> r44, final z30.a<l30.j0> r45, final z30.a<l30.j0> r46, kotlin.InterfaceC3901q r47, final int r48, final int r49) {
        /*
            Method dump skipped, instruction units count: 1569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zd0.v0.t0(o4.m, zd0.h1, z30.p, z30.a, boolean, z30.l, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u0(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v0(Context context) {
        return b7.a.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue w0(InterfaceC3848i2<TextFieldValue> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(InterfaceC3848i2<TextFieldValue> interfaceC3848i2, TextFieldValue textFieldValue) {
        interfaceC3848i2.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 y0() {
        return C3886n5.e(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LatLng z0(InterfaceC3848i2<LatLng> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(StoreClusterItem storeClusterItem) {
    }
}
