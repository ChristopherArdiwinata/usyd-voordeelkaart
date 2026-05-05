package yd0;

import android.content.Context;
import b6.FontWeight;
import c6.TextFieldValue;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.DeliveryPromise;
import com.ovolab.asw.consumer2.network.model.store.PickupLocation;
import com.ovolab.asw.consumer2.network.model.store.StoreMasterData;
import d90.b;
import i6.j;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n5.g;
import nl.kruidvat.customer.app.ui.gandalf.composable.e7;
import o4.m;
import t2.e3;
import t2.x3;
import x5.TextStyle;
import x5.a4;
import x5.z3;

/* JADX INFO: compiled from: StoreListComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aÛ\u0001\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006%²\u0006\u000e\u0010\u001d\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010!\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "Lyd0/v;", "stores", "", "showEmptyPage", "", "defaultAddress", "userPositionAddress", "Lyd0/x;", "filterType", "isLoading", "Lkotlin/Function1;", "Ll30/j0;", "onSearch", "Lkotlin/Function0;", "onClear", "Lkotlin/Function2;", "", "onStoreSelect", "onRetrieveUserPosition", "onStoreDetail", "onHideBackIcon", "onFilterSelect", "n", "(Lo4/m;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Lyd0/x;ZLz30/l;Lz30/a;Lz30/p;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz3/q;III)V", "N", "(Lo4/m;Lz3/q;II)V", "text", "Lc6/t0;", "textFieldValueState", "isKeyboardOpened", "shouldAskForGpsPermission", "isEditing", "isFilterSelected", "isVisible", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m1 {

    /* JADX INFO: compiled from: StoreListComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreListComposableKt$StoreListComposable$1$1", f = "StoreListComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f90626b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z30.a<l30.j0> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f90626b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f90626b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90625a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f90626b.invoke();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreListComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreListComposableKt$StoreListComposable$2$1", f = "StoreListComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90627a;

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
            if (this.f90627a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.StoreFinderScreen(d90.a.CHECKOUT, null, null, 6, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreListComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreListComposableKt$StoreListComposable$3$1", f = "StoreListComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4.o f90629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Boolean> f90630c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(t4.o oVar, InterfaceC3928t5<Boolean> interfaceC3928t5, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f90629b = oVar;
            this.f90630c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f90629b, this.f90630c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90628a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (!m1.M(this.f90630c)) {
                t4.o.A(this.f90629b, false, 1, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreListComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreListComposableKt$StoreListComposable$4$1", f = "StoreListComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f90632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f90633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<TextFieldValue> f90634d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<TextFieldValue> interfaceC3848i22, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f90632b = str;
            this.f90633c = interfaceC3848i2;
            this.f90634d = interfaceC3848i22;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f90632b, this.f90633c, this.f90634d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90631a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            String str = this.f90632b;
            if (str != null) {
                m1.J(this.f90633c, str);
                m1.L(this.f90634d, new TextFieldValue(m1.I(this.f90633c), a4.a(m1.I(this.f90633c).length()), (z3) null, 4, (DefaultConstructorMarker) null));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreListComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreListComposableKt$StoreListComposable$5$1", f = "StoreListComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0.i<String[], Map<String, Boolean>> f90636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String[] f90637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f90638d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(d0.i<String[], Map<String, Boolean>> iVar, String[] strArr, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f90636b = iVar;
            this.f90637c = strArr;
            this.f90638d = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f90636b, this.f90637c, this.f90638d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90635a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (m1.o(this.f90638d)) {
                this.f90636b.a(this.f90637c);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreListComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreListComposableKt$StoreListComposable$6$1$5$1$1", f = "StoreListComposable.kt", l = {216}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4.o f90640b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(t4.o oVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f90640b = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f90640b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f90639a;
            if (i11 == 0) {
                l30.v.b(obj);
                this.f90639a = 1;
                if (f70.y0.b(300L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            t4.o.A(this.f90640b, false, 1, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreListComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreListComposableKt$StoreListComposable$6$1$8$1$1$1$1$1", f = "StoreListComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickupStoreResponseUiModel f90642b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(PickupStoreResponseUiModel pickupStoreResponseUiModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f90642b = pickupStoreResponseUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f90642b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90641a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            PickupLocation pickupLocation = this.f90642b.getPickupStoreResponse().getPickupLocation();
            StoreMasterData storeMasterData = pickupLocation != null ? pickupLocation.getStoreMasterData() : null;
            DeliveryPromise firstOrDeliveryPromise = this.f90642b.getFirstOrDeliveryPromise();
            if (storeMasterData != null && firstOrDeliveryPromise != null) {
                e90.a.f25306a.a(new l80.h(firstOrDeliveryPromise, storeMasterData, true));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.l<Boolean, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f90643a;

        h(InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f90643a = interfaceC3848i2;
        }

        public final void a(boolean z11) {
            m1.z(this.f90643a, z11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            a(bool.booleanValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<PickupStoreResponseUiModel, Integer, l30.j0> f90644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickupStoreResponseUiModel f90645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f90646c;

        /* JADX WARN: Multi-variable type inference failed */
        i(z30.p<? super PickupStoreResponseUiModel, ? super Integer, l30.j0> pVar, PickupStoreResponseUiModel pickupStoreResponseUiModel, int i11) {
            this.f90644a = pVar;
            this.f90645b = pickupStoreResponseUiModel;
            this.f90646c = i11;
        }

        public final void a() {
            this.f90644a.invoke(this.f90645b, Integer.valueOf(this.f90646c));
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f90647a;

        public j(List list) {
            this.f90647a = list;
        }

        public final Object a(int i11) {
            this.f90647a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f90648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p f90649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l f90650c;

        public k(List list, z30.p pVar, z30.l lVar) {
            this.f90648a = list;
            this.f90649b = pVar;
            this.f90650c = lVar;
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
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            PickupStoreResponseUiModel pickupStoreResponseUiModel = (PickupStoreResponseUiModel) this.f90648a.get(i11);
            interfaceC3901q.Y(-367626859);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            boolean zY = m1.y(interfaceC3848i2);
            boolean zG = interfaceC3901q.G(pickupStoreResponseUiModel);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new g(pickupStoreResponseUiModel, null);
                interfaceC3901q.w(objE2);
            }
            e7.b(zY, (z30.p) objE2, interfaceC3901q, 0);
            m.Companion companion2 = o4.m.INSTANCE;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = new h(interfaceC3848i2);
                interfaceC3901q.w(objE3);
            }
            o4.m mVarV = ee0.l0.v(companion2, 50, null, (z30.l) objE3, 2, null);
            boolean zX = interfaceC3901q.X(this.f90649b) | interfaceC3901q.G(pickupStoreResponseUiModel) | ((((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.d(i11)) || (i13 & 48) == 32);
            Object objE4 = interfaceC3901q.E();
            if (zX || objE4 == companion.a()) {
                objE4 = new i(this.f90649b, pickupStoreResponseUiModel, i11);
                interfaceC3901q.w(objE4);
            }
            y0.h(mVarV, pickupStoreResponseUiModel, (z30.a) objE4, this.f90650c, interfaceC3901q, 0, 0);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(String str, z30.a aVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        J(interfaceC3848i2, "");
        L(interfaceC3848i22, new TextFieldValue(I(interfaceC3848i2), a4.a(str.length()), (z3) null, 4, (DefaultConstructorMarker) null));
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(Context context, z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (b7.a.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            aVar.invoke();
        } else {
            p(interfaceC3848i2, true);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(f70.o0 o0Var, InterfaceC3848i2 interfaceC3848i2, t4.o oVar) {
        s(interfaceC3848i2, false);
        f70.k.d(o0Var, null, null, new f(oVar, null), 3, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(z30.l lVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    private static final boolean E(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void F(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(z30.l lVar, x xVar, InterfaceC3848i2 interfaceC3848i2) {
        F(interfaceC3848i2, !E(interfaceC3848i2));
        if (!E(interfaceC3848i2)) {
            xVar = null;
        }
        lVar.invoke(xVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(o4.m mVar, List list, boolean z11, String str, String str2, x xVar, boolean z12, z30.l lVar, z30.a aVar, z30.p pVar, z30.a aVar2, z30.l lVar2, z30.a aVar3, z30.l lVar3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        n(mVar, list, z11, str, str2, xVar, z12, lVar, aVar, pVar, aVar2, lVar2, aVar3, lVar3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String I(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    private static final TextFieldValue K(InterfaceC3848i2<TextFieldValue> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(InterfaceC3848i2<TextFieldValue> interfaceC3848i2, TextFieldValue textFieldValue) {
        interfaceC3848i2.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    public static final void N(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(524234586);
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
                C3804c0.q(524234586, i13, -1, "nl.kruidvat.customer.app.ui.store.StoreListEmptyComposable (StoreListComposable.kt:305)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.g(), interfaceC3901qJ, 48);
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
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_no_stores, interfaceC3901qJ, 6), null, x3.r(companion2, l6.i.j(170)), v4.r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
            o4.m mVarR = e3.r(companion2, 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_noresult_header, interfaceC3901qJ, 6);
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            FontWeight fontWeightK = companion3.k();
            long jU0 = ce0.a.u0();
            j.Companion companion4 = i6.j.INSTANCE;
            TextStyle textStyle = new TextStyle(jU0, jG, fontWeightK, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null);
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVar4 = mVar3;
            C3423nc.o(strB, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q2, 48, 0, 131068);
            o4.m mVarR2 = e3.r(companion2, 0.0f, l6.i.j((float) 0.5d), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_noresult_description, interfaceC3901q2, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), companion3.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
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
            interfaceC3878m4M.a(new z30.p() { // from class: yd0.d1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m1.O(mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        N(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:317:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0160  */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r87, final java.util.List<yd0.PickupStoreResponseUiModel> r88, boolean r89, final java.lang.String r90, java.lang.String r91, final yd0.x r92, boolean r93, z30.l<? super java.lang.String, l30.j0> r94, final z30.a<l30.j0> r95, z30.p<? super yd0.PickupStoreResponseUiModel, ? super java.lang.Integer, l30.j0> r96, final z30.a<l30.j0> r97, z30.l<? super yd0.PickupStoreResponseUiModel, l30.j0> r98, final z30.a<l30.j0> r99, z30.l<? super yd0.x, l30.j0> r100, kotlin.InterfaceC3901q r101, final int r102, final int r103, final int r104) {
        /*
            Method dump skipped, instruction units count: 2032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yd0.m1.n(o4.m, java.util.List, boolean, java.lang.String, java.lang.String, yd0.x, boolean, z30.l, z30.a, z30.p, z30.a, z30.l, z30.a, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void p(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 q() {
        return C3886n5.e(Boolean.FALSE, null, 2, null);
    }

    private static final boolean r(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void s(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.a aVar, InterfaceC3848i2 interfaceC3848i2, Map permissions) {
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
        p(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23, TextFieldValue it) {
        kotlin.jvm.internal.s.i(it, "it");
        s(interfaceC3848i2, true);
        J(interfaceC3848i22, it.l());
        L(interfaceC3848i23, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(final boolean z11, final List list, final z30.p pVar, final z30.l lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1126501183, i11, -1, "nl.kruidvat.customer.app.ui.store.StoreListComposable.<anonymous>.<anonymous>.<anonymous> (StoreListComposable.kt:254)");
            }
            o4.m mVarR = e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null);
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.G(list) | interfaceC3901q.X(pVar) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: yd0.z0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m1.x(z11, list, pVar, lVar, (v2.r0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            v2.e.d(mVarR, null, null, false, null, null, null, false, null, (z30.l) objE, interfaceC3901q, 6, 510);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(boolean z11, List list, z30.p pVar, z30.l lVar, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        if (z11) {
            v2.r0.g(LazyColumn, null, null, yd0.h.f90578a.b(), 3, null);
        } else {
            LazyColumn.c(list.size(), null, new j(list), h4.m.c(2039820996, true, new k(list, pVar, lVar)));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }
}
