package yd0;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.ovolab.asw.consumer2.network.model.GeoPoint;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import h5.PointerInputChange;
import java.util.List;
import kotlin.C2262b;
import kotlin.C2265b2;
import kotlin.C2299l;
import kotlin.C2343z1;
import kotlin.C2589q0;
import kotlin.C3246c0;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n2.v2;
import n5.g;
import o4.m;
import sb0.x7;
import t2.a4;
import t2.e3;
import t2.h3;
import t2.q3;
import t2.u3;
import t2.x3;
import x5.TextStyle;
import yd0.n0;
import zd0.StoreFinderStoreStockUiModel;

/* JADX INFO: compiled from: StoreDetailComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a{\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017²\u0006\u0012\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lyd0/p2;", "pickupStore", "Lzd0/f1;", "store", "", "Lsb0/x7;", "services", "Lkotlin/Function0;", "Ll30/j0;", "onStoreSelect", "onShowBackIcon", "onMedGuideClick", "onBack", "r", "(Lo4/m;Lyd0/p2;Lzd0/f1;Ljava/util/List;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "p", "(Lz3/q;I)V", "E", "(Lo4/m;Ljava/util/List;Lz3/q;II)V", "", "checkUserGeolocation", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 {

    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lix/b;", "a", "()Lix/b;", "ix/e"}, k = 3, mv = {2, 2, 0})
    public static final class a extends kotlin.jvm.internal.u implements z30.a<C2262b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l f90652b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(z30.l lVar) {
            super(0);
            this.f90652b = lVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2262b invoke() {
            C2262b c2262b = new C2262b(null, 1, null);
            this.f90652b.invoke(c2262b);
            return c2262b;
        }
    }

    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lix/b;", "a", "()Lix/b;", "ix/e"}, k = 3, mv = {2, 2, 0})
    public static final class b extends kotlin.jvm.internal.u implements z30.a<C2262b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l f90653b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(z30.l lVar) {
            super(0);
            this.f90653b = lVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2262b invoke() {
            C2262b c2262b = new C2262b(null, 1, null);
            this.f90653b.invoke(c2262b);
            return c2262b;
        }
    }

    /* JADX INFO: compiled from: StoreDetailComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreDetailComposableKt$StoreDetailComposable$1$1", f = "StoreDetailComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f90655b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(z30.a<l30.j0> aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f90655b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f90655b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90654a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f90655b.invoke();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreDetailComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreDetailComposableKt$StoreDetailComposable$2$1", f = "StoreDetailComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StoreFinderStoreStockUiModel f90657b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f90657b = storeFinderStoreStockUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f90657b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            StoreStock storeStock;
            q30.b.f();
            if (this.f90656a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            e90.a aVar = e90.a.f25306a;
            StoreFinderStoreStockUiModel storeFinderStoreStockUiModel = this.f90657b;
            aVar.a(new c90.a((storeFinderStoreStockUiModel == null || (storeStock = storeFinderStoreStockUiModel.getStoreStock()) == null) ? null : storeStock.getExternalId()));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreDetailComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2262b f90658a;

        e(C2262b c2262b) {
            this.f90658a = c2262b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 b(C2262b c2262b, PointerInputChange change, u4.e eVar) {
            kotlin.jvm.internal.s.i(change, "change");
            ir.a aVarB = ir.b.b(-Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)), -Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L)));
            kotlin.jvm.internal.s.h(aVarB, "scrollBy(...)");
            c2262b.q(aVarB);
            return l30.j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super l30.j0> continuation) {
            final C2262b c2262b = this.f90658a;
            Object objM = C2589q0.m(h0Var, null, null, null, new z30.p() { // from class: yd0.o0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.e.b(c2262b, (PointerInputChange) obj, (u4.e) obj2);
                }
            }, continuation, 7, null);
            return objM == q30.b.f() ? objM : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreDetailComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2262b f90659a;

        f(C2262b c2262b) {
            this.f90659a = c2262b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 b(C2262b c2262b, PointerInputChange change, u4.e eVar) {
            kotlin.jvm.internal.s.i(change, "change");
            ir.a aVarB = ir.b.b(-Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)), -Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L)));
            kotlin.jvm.internal.s.h(aVarB, "scrollBy(...)");
            c2262b.q(aVarB);
            return l30.j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super l30.j0> continuation) {
            final C2262b c2262b = this.f90659a;
            Object objM = C2589q0.m(h0Var, null, null, null, new z30.p() { // from class: yd0.p0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.f.b(c2262b, (PointerInputChange) obj, (u4.e) obj2);
                }
            }, continuation, 7, null);
            return objM == q30.b.f() ? objM : l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(z30.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(o4.m mVar, final C2262b c2262b, StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, List list, z30.a aVar, InterfaceC3848i2 interfaceC3848i2, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-554323178, i12, -1, "nl.kruidvat.customer.app.ui.store.StoreDetailComposable.<anonymous> (StoreDetailComposable.kt:175)");
            }
            o4.m mVarI = v2.i(e3.l(mVar, innerPadding), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarI);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarB = t2.l.b(x3.h(companion2, 0.0f, 1, null), 2.0f, false, 2, null);
            l30.j0 j0Var2 = l30.j0.f45804a;
            boolean zG = interfaceC3901q.G(c2262b);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new f(c2262b);
                interfaceC3901q.w(objE);
            }
            C2299l.b(false, h5.t0.c(mVarB, j0Var2, (PointerInputEventHandler) objE), c2262b, null, null, null, null, null, null, null, null, null, null, null, null, null, h4.m.e(-546845947, true, new z30.p() { // from class: yd0.h0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.C(c2262b, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, C2262b.f40102i << 6, 1572864, 65529);
            zd0.e1.i(x3.h(companion2, 0.0f, 1, null), storeFinderStoreStockUiModel, null, false, w(interfaceC3848i2).invoke().booleanValue(), true, null, interfaceC3901q, 196614, 76);
            t1.g(companion2, null, storeFinderStoreStockUiModel, true, interfaceC3901q, 3078, 2);
            E(e3.p(companion2, l6.i.j(16), 0.0f, 2, null), list, interfaceC3901q, 6, 0);
            a4.a(x3.i(companion2, l6.i.j(52)), interfaceC3901q, 6);
            sc0.l.e(null, aVar, interfaceC3901q, 0, 1);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(C2262b c2262b, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-546845947, i11, -1, "nl.kruidvat.customer.app.ui.store.StoreDetailComposable.<anonymous>.<anonymous>.<anonymous> (StoreDetailComposable.kt:196)");
            }
            LatLng target = c2262b.n().f15839a;
            kotlin.jvm.internal.s.h(target, "target");
            C2343z1.a(new Object[0], C2343z1.d(null, target, interfaceC3901q, 0, 1), 0.0f, 0L, false, false, 0L, 0.0f, null, null, null, false, 0.0f, null, null, null, null, yd0.d.f90518a.f(), interfaceC3901q, C2265b2.f40138e << 3, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(o4.m mVar, StoreStockUiModel storeStockUiModel, StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, List list, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(mVar, storeStockUiModel, storeFinderStoreStockUiModel, list, aVar, aVar2, aVar3, aVar4, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void E(o4.m mVar, final List<? extends x7> services, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(services, "services");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1263393068);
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
            i13 |= interfaceC3901qJ.G(services) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1263393068, i13, -1, "nl.kruidvat.customer.app.ui.store.StoreServicesComposable (StoreDetailComposable.kt:240)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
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
            m.Companion companion2 = o4.m.INSTANCE;
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: yd0.y
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n0.F((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarD = u5.w.d(companion2, false, (z30.l) objE, 1, null);
            o4.m mVar4 = mVar3;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.store_services, interfaceC3901qJ, 6), mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            InterfaceC3901q interfaceC3901q3 = interfaceC3901qJ;
            interfaceC3901q3.Y(-83740686);
            for (x7 x7Var : services) {
                m.Companion companion3 = o4.m.INSTANCE;
                float f11 = 8;
                o4.m mVarH = x3.h(e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.r(l6.i.j(f11)), o4.e.INSTANCE.i(), interfaceC3901q3, 54);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q3, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q3.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901q3, mVarH);
                g.Companion companion4 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB2 = companion4.b();
                if (interfaceC3901q3.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q3.J();
                if (interfaceC3901q3.getInserting()) {
                    interfaceC3901q3.M(aVarB2);
                } else {
                    interfaceC3901q3.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q3);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion4.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
                C3970z5.g(interfaceC3901qC2, companion4.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
                u3 u3Var = u3.f70811a;
                z4.c cVarC = s5.d.c(x7Var.getIcon(), interfaceC3901q3, 0);
                Object objE2 = interfaceC3901q3.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.l() { // from class: yd0.e0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return n0.G((u5.i0) obj);
                        }
                    };
                    interfaceC3901q3.w(objE2);
                }
                C3559x2.e(cVarC, s5.f.b(x7Var.getText(), interfaceC3901q3, 0), u5.w.a(companion3, (z30.l) objE2), v4.r1.INSTANCE.h(), interfaceC3901q3, z4.c.f91912g | 3072, 0);
                InterfaceC3901q interfaceC3901q4 = interfaceC3901q3;
                C3423nc.o(s5.f.b(x7Var.getText(), interfaceC3901q3, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q4, 0, 0, 131070);
                interfaceC3901q4.y();
                interfaceC3901q3 = interfaceC3901q4;
            }
            interfaceC3901q2 = interfaceC3901q3;
            interfaceC3901q2.R();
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
            interfaceC3878m4M.a(new z30.p() { // from class: yd0.f0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.H(mVar2, services, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(o4.m mVar, List list, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        E(mVar, list, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(InterfaceC3901q interfaceC3901q, final int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1193657870);
        if (interfaceC3901qJ.q(i11 != 0, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1193657870, i11, -1, "nl.kruidvat.customer.app.ui.store.CustomMarker (StoreDetailComposable.kt:231)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_marker, interfaceC3901qJ, 6), "kv store marker", null, v4.r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3120, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: yd0.i0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.q(i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        p(interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r(o4.m r37, yd0.StoreStockUiModel r38, zd0.StoreFinderStoreStockUiModel r39, final java.util.List<? extends sb0.x7> r40, final z30.a<l30.j0> r41, final z30.a<l30.j0> r42, final z30.a<l30.j0> r43, z30.a<l30.j0> r44, kotlin.InterfaceC3901q r45, final int r46, final int r47) {
        /*
            Method dump skipped, instruction units count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yd0.n0.r(o4.m, yd0.p2, zd0.f1, java.util.List, z30.a, z30.a, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, C2262b rememberCameraPositionState) {
        StoreStock storeStock;
        GeoPoint geoPoint;
        Double longitude;
        StoreStock storeStock2;
        GeoPoint geoPoint2;
        Double latitude;
        kotlin.jvm.internal.s.i(rememberCameraPositionState, "$this$rememberCameraPositionState");
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = (storeFinderStoreStockUiModel == null || (storeStock2 = storeFinderStoreStockUiModel.getStoreStock()) == null || (geoPoint2 = storeStock2.getGeoPoint()) == null || (latitude = geoPoint2.getLatitude()) == null) ? 0.0d : latitude.doubleValue();
        if (storeFinderStoreStockUiModel != null && (storeStock = storeFinderStoreStockUiModel.getStoreStock()) != null && (geoPoint = storeStock.getGeoPoint()) != null && (longitude = geoPoint.getLongitude()) != null) {
            dDoubleValue = longitude.doubleValue();
        }
        CameraPosition cameraPositionG = CameraPosition.g(new LatLng(dDoubleValue2, dDoubleValue), 18.0f);
        kotlin.jvm.internal.s.h(cameraPositionG, "fromLatLngZoom(...)");
        rememberCameraPositionState.y(cameraPositionG);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(C2262b c2262b, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-996055153, i11, -1, "nl.kruidvat.customer.app.ui.store.StoreDetailComposable.<anonymous>.<anonymous> (StoreDetailComposable.kt:106)");
            }
            LatLng target = c2262b.n().f15839a;
            kotlin.jvm.internal.s.h(target, "target");
            C2343z1.a(new Object[0], C2343z1.d(null, target, interfaceC3901q, 0, 1), 0.0f, 0L, false, false, 0L, 0.0f, null, null, null, false, 0.0f, null, null, null, null, yd0.d.f90518a.d(), interfaceC3901q, C2265b2.f40138e << 3, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(PickupStoreResponseUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(Context context) {
        return b7.a.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private static final z30.a<Boolean> w(InterfaceC3848i2<z30.a<Boolean>> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, C2262b rememberCameraPositionState) {
        Double longitude;
        Double latitude;
        kotlin.jvm.internal.s.i(rememberCameraPositionState, "$this$rememberCameraPositionState");
        GeoPoint geoPoint = storeFinderStoreStockUiModel.getStoreStock().getGeoPoint();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = (geoPoint == null || (latitude = geoPoint.getLatitude()) == null) ? 0.0d : latitude.doubleValue();
        GeoPoint geoPoint2 = storeFinderStoreStockUiModel.getStoreStock().getGeoPoint();
        if (geoPoint2 != null && (longitude = geoPoint2.getLongitude()) != null) {
            dDoubleValue = longitude.doubleValue();
        }
        CameraPosition cameraPositionG = CameraPosition.g(new LatLng(dDoubleValue2, dDoubleValue), 18.0f);
        kotlin.jvm.internal.s.h(cameraPositionG, "fromLatLngZoom(...)");
        rememberCameraPositionState.y(cameraPositionG);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-201654325, i11, -1, "nl.kruidvat.customer.app.ui.store.StoreDetailComposable.<anonymous> (StoreDetailComposable.kt:160)");
            }
            C3246c0.o(yd0.d.f90518a.e(), null, h4.m.e(230467506, true, new z30.p() { // from class: yd0.g0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.z(aVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, 0.0f, null, null, null, interfaceC3901q, 390, 250);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(230467506, i11, -1, "nl.kruidvat.customer.app.ui.store.StoreDetailComposable.<anonymous>.<anonymous> (StoreDetailComposable.kt:163)");
            }
            o4.m mVarR = e3.r(o4.m.INSTANCE, l6.i.j(16), 0.0f, 0.0f, 0.0f, 14, null);
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: yd0.j0
                    @Override // z30.a
                    public final Object invoke() {
                        return n0.A(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_arrow_back, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_button_navigate_back, interfaceC3901q, 6), de0.q.K(mVarR, (z30.a) objE), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }
}
