package zd0;

import android.app.Application;
import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.store.StoreStockFinder;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.StoreController;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;
import sb0.x7;

/* JADX INFO: compiled from: StoreFinderViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0007¢\u0006\u0004\b$\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020,008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lzd0/i1;", "Landroidx/lifecycle/d1;", "Landroid/app/Application;", "app", "Lzd0/h;", "getStoresUseCase", "Lnl/kruidvat/customer/utils/e0;", "kvLocationUpdateReceiver", "<init>", "(Landroid/app/Application;Lzd0/h;Lnl/kruidvat/customer/utils/e0;)V", "", "address", "Ll30/j0;", "I", "(Ljava/lang/String;)V", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "store", "B", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;)V", "Lcom/google/android/gms/maps/model/LatLng;", "userPosition", "C", "(Lcom/google/android/gms/maps/model/LatLng;)V", "query", "G", "A", "()V", "storeDetails", "", "inMap", "F", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Z)V", "Lzd0/j;", "destination", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Lzd0/j;)V", "E", "b", "Landroid/app/Application;", "c", "Lzd0/h;", "d", "Lnl/kruidvat/customer/utils/e0;", "Li70/b0;", "Lzd0/h1;", "e", "Li70/b0;", "_uiState", "Li70/p0;", "f", "Li70/p0;", m20.a.f49006c, "()Li70/p0;", "uiState", "Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "g", "Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "storeController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i1 extends androidx.view.d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.h getStoresUseCase;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.e0 kvLocationUpdateReceiver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<StoreFinderUiState> _uiState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<StoreFinderUiState> uiState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final StoreController storeController;

    /* JADX INFO: compiled from: StoreFinderViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderViewModel$1", f = "StoreFinderViewModel.kt", l = {40}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93033a;

        /* JADX INFO: renamed from: zd0.i1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StoreFinderViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1352a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i1 f93035a;

            C1352a(i1 i1Var) {
                this.f93035a = i1Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(User user, Continuation<? super l30.j0> continuation) {
                Object value;
                StoreFinderUiState storeFinderUiState;
                i70.b0 b0Var = this.f93035a._uiState;
                do {
                    value = b0Var.getValue();
                    storeFinderUiState = (StoreFinderUiState) value;
                } while (!b0Var.d(value, storeFinderUiState.a((8191 & 1) != 0 ? storeFinderUiState.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState.error : null, (8191 & 4) != 0 ? storeFinderUiState.destination : null, (8191 & 8) != 0 ? storeFinderUiState.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState.storesList : null, (8191 & 512) != 0 ? storeFinderUiState.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState.user : user)));
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return i1.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f93033a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = C1408o.a(KVApp.INSTANCE.get().getUser());
                C1352a c1352a = new C1352a(i1.this);
                this.f93033a = 1;
                if (gVarA.collect(c1352a, this) == objF) {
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

    /* JADX INFO: compiled from: StoreFinderViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderViewModel$2", f = "StoreFinderViewModel.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f93037b;

        /* JADX INFO: compiled from: StoreFinderViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f70.o0 f93039a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i1 f93040b;

            a(f70.o0 o0Var, i1 i1Var) {
                this.f93039a = o0Var;
                this.f93040b = i1Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(Map<String, LatLng> map, Continuation<? super l30.j0> continuation) {
                Object value;
                StoreFinderUiState storeFinderUiState;
                Set<Map.Entry<String, LatLng>> setEntrySet;
                Map.Entry entry;
                Object value2;
                StoreFinderUiState storeFinderUiState2;
                if (map == null || (setEntrySet = map.entrySet()) == null || (entry = (Map.Entry) kotlin.collections.u.t0(setEntrySet)) == null) {
                    i70.b0 b0Var = this.f93040b._uiState;
                    do {
                        value = b0Var.getValue();
                        storeFinderUiState = (StoreFinderUiState) value;
                    } while (!b0Var.d(value, storeFinderUiState.a((8191 & 1) != 0 ? storeFinderUiState.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState.error : null, (8191 & 4) != 0 ? storeFinderUiState.destination : null, (8191 & 8) != 0 ? storeFinderUiState.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState.storesList : null, (8191 & 512) != 0 ? storeFinderUiState.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState.user : null)));
                    return l30.j0.f45804a;
                }
                String str = (String) entry.getKey();
                this.f93040b.I(str);
                this.f93040b.G(str);
                i70.b0 b0Var2 = this.f93040b._uiState;
                do {
                    value2 = b0Var2.getValue();
                    storeFinderUiState2 = (StoreFinderUiState) value2;
                } while (!b0Var2.d(value2, storeFinderUiState2.a((8191 & 1) != 0 ? storeFinderUiState2.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState2.error : null, (8191 & 4) != 0 ? storeFinderUiState2.destination : null, (8191 & 8) != 0 ? storeFinderUiState2.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState2.userPosition : (LatLng) entry.getValue(), (8191 & 32) != 0 ? storeFinderUiState2.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState2.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState2.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState2.storesList : null, (8191 & 512) != 0 ? storeFinderUiState2.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState2.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState2.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState2.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState2.user : null)));
                return l30.j0.f45804a;
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = i1.this.new b(continuation);
            bVar.f93037b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            f70.o0 o0Var = (f70.o0) this.f93037b;
            Object objF = q30.b.f();
            int i11 = this.f93036a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0<Map<String, LatLng>> b0VarC = i1.this.kvLocationUpdateReceiver.c();
                a aVar = new a(o0Var, i1.this);
                this.f93037b = kotlin.coroutines.jvm.internal.l.a(o0Var);
                this.f93036a = 1;
                if (b0VarC.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: StoreFinderViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderViewModel$getStoreServices$1", f = "StoreFinderViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93041a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ StoreStock f93043c;

        /* JADX INFO: compiled from: StoreFinderViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f93044a;

            static {
                int[] iArr = new int[x7.values().length];
                try {
                    iArr[x7.DELIVERY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[x7.RECYCLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[x7.PHARMACY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f93044a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(StoreStock storeStock, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f93043c = storeStock;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return i1.this.new c(this.f93043c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            StoreFinderUiState storeFinderUiState;
            ArrayList arrayList;
            q30.b.f();
            if (this.f93041a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            boolean zD = aa0.f.f1293a.d();
            i70.b0 b0Var = i1.this._uiState;
            StoreStock storeStock = this.f93043c;
            do {
                value = b0Var.getValue();
                storeFinderUiState = (StoreFinderUiState) value;
                r30.a<x7> aVarB = x7.b();
                arrayList = new ArrayList();
                for (x7 x7Var : aVarB) {
                    int i11 = a.f93044a[x7Var.ordinal()];
                    boolean z11 = true;
                    if (i11 != 1) {
                        if (i11 == 2 || i11 == 3) {
                            z11 = zD;
                        }
                    } else if (!zD || !kotlin.jvm.internal.s.e(storeStock.getPickupInStoreAvailable(), kotlin.coroutines.jvm.internal.b.a(true))) {
                        z11 = false;
                    }
                    if (z11) {
                        arrayList.add(x7Var);
                    }
                }
            } while (!b0Var.d(value, storeFinderUiState.a((8191 & 1) != 0 ? storeFinderUiState.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState.error : null, (8191 & 4) != 0 ? storeFinderUiState.destination : null, (8191 & 8) != 0 ? storeFinderUiState.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState.timestamp : kotlin.coroutines.jvm.internal.b.e(System.currentTimeMillis()), (8191 & 256) != 0 ? storeFinderUiState.storesList : null, (8191 & 512) != 0 ? storeFinderUiState.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState.storeServices : arrayList, (8191 & 4096) != 0 ? storeFinderUiState.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState.user : null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderViewModel$getStores$1", f = "StoreFinderViewModel.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeightSmall, R.styleable.AppCompatTheme_selectableItemBackground}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f93046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f93047c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f93048d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f93049e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f93050f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ LatLng f93052h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(LatLng latLng, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f93052h = latLng;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return i1.this.new d(this.f93052h, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:56:0x0127, code lost:
        
            if (zd0.h.b(r3, null, r31, 1, null) != r1) goto L108;
         */
        /* JADX WARN: Removed duplicated region for block: B:111:0x0106 A[EDGE_INSN: B:111:0x0106->B:55:0x0106 BREAK  A[LOOP:0: B:43:0x00a2->B:58:0x012a], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x012a A[LOOP:0: B:43:0x00a2->B:58:0x012a, LOOP_END] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r32) {
            /*
                Method dump skipped, instruction units count: 561
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: zd0.i1.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: StoreFinderViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderViewModel$getUserPosition$2", f = "StoreFinderViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93053a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return i1.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93053a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i1.this.kvLocationUpdateReceiver.b();
            i1.this.kvLocationUpdateReceiver.f();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderViewModel$openStoreDetails$1", f = "StoreFinderViewModel.kt", l = {195}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f93055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f93056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f93057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ StoreStock f93058d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ i1 f93059e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z11, StoreStock storeStock, i1 i1Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f93057c = z11;
            this.f93058d = storeStock;
            this.f93059e = i1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f93057c, this.f93058d, this.f93059e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object storeDetail$default;
            String strValueOf;
            Object value;
            StoreFinderUiState storeFinderUiState;
            Object objF = q30.b.f();
            int i11 = this.f93056b;
            if (i11 == 0) {
                l30.v.b(obj);
                if (!this.f93057c) {
                    e90.a aVar = e90.a.f25306a;
                    String externalId = this.f93058d.getExternalId();
                    List<StoreFinderStoreStockUiModel> listC = ((StoreFinderUiState) this.f93059e._uiState.getValue()).c();
                    if (listC != null) {
                        StoreStock storeStock = this.f93058d;
                        Iterator<StoreFinderStoreStockUiModel> it = listC.iterator();
                        int i12 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i12 = -1;
                                break;
                            }
                            if (kotlin.jvm.internal.s.e(it.next().getStoreStock().getExternalId(), storeStock.getExternalId())) {
                                break;
                            }
                            i12++;
                        }
                        strValueOf = String.valueOf(i12 + 1);
                    } else {
                        strValueOf = null;
                    }
                    aVar.a(new c90.c(externalId, strValueOf));
                }
                String normalizedName = this.f93058d.getNormalizedName();
                StoreController storeController = this.f93059e.storeController;
                String strP = x60.r.P(normalizedName == null ? "" : normalizedName, " ", "-", false, 4, null);
                this.f93055a = kotlin.coroutines.jvm.internal.l.a(normalizedName);
                this.f93056b = 1;
                storeDetail$default = StoreController.getStoreDetail$default(storeController, strP, null, this, 2, null);
                if (storeDetail$default == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                storeDetail$default = obj;
            }
            StoreStock storeStock2 = (StoreStock) ((ResponseApi) storeDetail$default).getBody();
            i70.b0 b0Var = this.f93059e._uiState;
            do {
                value = b0Var.getValue();
                storeFinderUiState = (StoreFinderUiState) value;
            } while (!b0Var.d(value, storeFinderUiState.a((8191 & 1) != 0 ? storeFinderUiState.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState.error : null, (8191 & 4) != 0 ? storeFinderUiState.destination : null, (8191 & 8) != 0 ? storeFinderUiState.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState.storesList : null, (8191 & 512) != 0 ? storeFinderUiState.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState.storeDetails : storeStock2 != null ? g1.a(storeStock2) : null, (8191 & 2048) != 0 ? storeFinderUiState.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState.user : null)));
            if (storeStock2 != null) {
                this.f93059e.B(storeStock2);
            }
            this.f93059e.H(j.STORE_DETAILS);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderViewModel$searchStores$1", f = "StoreFinderViewModel.kt", l = {137}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93060a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f93062c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f93062c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return i1.this.new g(this.f93062c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            StoreFinderUiState storeFinderUiState;
            boolean z11;
            Object stores$default;
            Object value2;
            StoreFinderUiState storeFinderUiState2;
            Exception exception;
            Object value3;
            StoreFinderUiState storeFinderUiState3;
            ArrayList arrayList;
            List<StoreStock> stores;
            List<StoreStock> stores2;
            Double sourceLongitude;
            Double sourceLatitude;
            List<StoreStock> stores3;
            Object objF = q30.b.f();
            int i11 = this.f93060a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0 b0Var = i1.this._uiState;
                do {
                    value = b0Var.getValue();
                    storeFinderUiState = (StoreFinderUiState) value;
                } while (!b0Var.d(value, storeFinderUiState.a((8191 & 1) != 0 ? storeFinderUiState.isLoading : true, (8191 & 2) != 0 ? storeFinderUiState.error : null, (8191 & 4) != 0 ? storeFinderUiState.destination : null, (8191 & 8) != 0 ? storeFinderUiState.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState.storesList : null, (8191 & 512) != 0 ? storeFinderUiState.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState.user : null)));
                StoreController storeController = i1.this.storeController;
                String str = this.f93062c;
                this.f93060a = 1;
                z11 = true;
                stores$default = StoreController.getStores$default(storeController, str, 0.0d, null, 0, 0, null, null, null, null, null, null, null, this, 4094, null);
                if (stores$default == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                stores$default = obj;
                z11 = true;
            }
            ResponseApi responseApi = (ResponseApi) stores$default;
            if (responseApi.isSuccessful()) {
                e90.a aVar = e90.a.f25306a;
                String str2 = this.f93062c;
                StoreStockFinder storeStockFinder = (StoreStockFinder) responseApi.getBody();
                String strValueOf = String.valueOf((storeStockFinder == null || (stores3 = storeStockFinder.getStores()) == null) ? null : kotlin.coroutines.jvm.internal.b.d(stores3.size()));
                StoreStockFinder storeStockFinder2 = (StoreStockFinder) responseApi.getBody();
                String locationText = storeStockFinder2 != null ? storeStockFinder2.getLocationText() : null;
                StoreStockFinder storeStockFinder3 = (StoreStockFinder) responseApi.getBody();
                String strValueOf2 = (storeStockFinder3 == null || (sourceLatitude = storeStockFinder3.getSourceLatitude()) == null) ? null : String.valueOf(sourceLatitude.doubleValue());
                StoreStockFinder storeStockFinder4 = (StoreStockFinder) responseApi.getBody();
                aVar.a(new c90.f(str2, strValueOf, locationText, strValueOf2, (storeStockFinder4 == null || (sourceLongitude = storeStockFinder4.getSourceLongitude()) == null) ? null : String.valueOf(sourceLongitude.doubleValue())));
                i70.b0 b0Var2 = i1.this._uiState;
                do {
                    value3 = b0Var2.getValue();
                    storeFinderUiState3 = (StoreFinderUiState) value3;
                    StoreStockFinder storeStockFinder5 = (StoreStockFinder) responseApi.getBody();
                    if (storeStockFinder5 == null || (stores2 = storeStockFinder5.getStores()) == null) {
                        arrayList = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(stores2, 10));
                        Iterator<T> it = stores2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(g1.a((StoreStock) it.next()));
                        }
                        arrayList = arrayList2;
                    }
                    StoreStockFinder storeStockFinder6 = (StoreStockFinder) responseApi.getBody();
                    stores = storeStockFinder6 != null ? storeStockFinder6.getStores() : null;
                } while (!b0Var2.d(value3, storeFinderUiState3.a((8191 & 1) != 0 ? storeFinderUiState3.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState3.error : null, (8191 & 4) != 0 ? storeFinderUiState3.destination : null, (8191 & 8) != 0 ? storeFinderUiState3.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState3.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState3.showEmptyPage : (stores == null || stores.isEmpty()) ? z11 : false, (8191 & 64) != 0 ? storeFinderUiState3.closestStores : arrayList, (8191 & 128) != 0 ? storeFinderUiState3.timestamp : kotlin.coroutines.jvm.internal.b.e(System.currentTimeMillis()), (8191 & 256) != 0 ? storeFinderUiState3.storesList : null, (8191 & 512) != 0 ? storeFinderUiState3.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState3.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState3.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState3.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState3.user : null)));
            } else {
                i70.b0 b0Var3 = i1.this._uiState;
                do {
                    value2 = b0Var3.getValue();
                    storeFinderUiState2 = (StoreFinderUiState) value2;
                    exception = responseApi.getException();
                } while (!b0Var3.d(value2, storeFinderUiState2.a((8191 & 1) != 0 ? storeFinderUiState2.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState2.error : exception != null ? fa0.e.g(exception, null, null, 3, null) : null, (8191 & 4) != 0 ? storeFinderUiState2.destination : null, (8191 & 8) != 0 ? storeFinderUiState2.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState2.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState2.showEmptyPage : true, (8191 & 64) != 0 ? storeFinderUiState2.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState2.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState2.storesList : null, (8191 & 512) != 0 ? storeFinderUiState2.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState2.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState2.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState2.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState2.user : null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderViewModel$updateDestination$1", f = "StoreFinderViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93063a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f93065c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(j jVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f93065c = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return i1.this.new h(this.f93065c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            StoreFinderUiState storeFinderUiState;
            q30.b.f();
            if (this.f93063a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = i1.this._uiState;
            j jVar = this.f93065c;
            do {
                value = b0Var.getValue();
                storeFinderUiState = (StoreFinderUiState) value;
            } while (!b0Var.d(value, storeFinderUiState.a((8191 & 1) != 0 ? storeFinderUiState.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState.error : null, (8191 & 4) != 0 ? storeFinderUiState.destination : jVar, (8191 & 8) != 0 ? storeFinderUiState.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState.storesList : null, (8191 & 512) != 0 ? storeFinderUiState.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState.user : null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoreFinderViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.StoreFinderViewModel$updateUserAddress$1", f = "StoreFinderViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93066a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f93068c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f93068c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return i1.this.new i(this.f93068c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            StoreFinderUiState storeFinderUiState;
            q30.b.f();
            if (this.f93066a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = i1.this._uiState;
            String str = this.f93068c;
            do {
                value = b0Var.getValue();
                storeFinderUiState = (StoreFinderUiState) value;
            } while (!b0Var.d(value, storeFinderUiState.a((8191 & 1) != 0 ? storeFinderUiState.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState.error : null, (8191 & 4) != 0 ? storeFinderUiState.destination : null, (8191 & 8) != 0 ? storeFinderUiState.userPositionAddress : str, (8191 & 16) != 0 ? storeFinderUiState.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState.storesList : null, (8191 & 512) != 0 ? storeFinderUiState.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState.user : null)));
            return l30.j0.f45804a;
        }
    }

    public i1(Application app2, zd0.h getStoresUseCase, nl.kruidvat.customer.utils.e0 kvLocationUpdateReceiver) {
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(getStoresUseCase, "getStoresUseCase");
        kotlin.jvm.internal.s.i(kvLocationUpdateReceiver, "kvLocationUpdateReceiver");
        this.app = app2;
        this.getStoresUseCase = getStoresUseCase;
        this.kvLocationUpdateReceiver = kvLocationUpdateReceiver;
        i70.b0<StoreFinderUiState> b0VarA = i70.r0.a(new StoreFinderUiState(false, null, null, null, null, false, null, null, null, null, null, null, false, null, 16383, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.storeController = KVApp.INSTANCE.getApis().getStoreController();
        f70.k.d(androidx.view.e1.a(this), null, null, new a(null), 3, null);
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new b(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(StoreStock store) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new c(store, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(String address) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new i(address, null), 2, null);
    }

    public final void A() {
        StoreFinderUiState value;
        StoreFinderUiState storeFinderUiState;
        i70.b0<StoreFinderUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            storeFinderUiState = value;
        } while (!b0Var.d(value, storeFinderUiState.a((8191 & 1) != 0 ? storeFinderUiState.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState.error : null, (8191 & 4) != 0 ? storeFinderUiState.destination : null, (8191 & 8) != 0 ? storeFinderUiState.userPositionAddress : "", (8191 & 16) != 0 ? storeFinderUiState.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState.storesList : null, (8191 & 512) != 0 ? storeFinderUiState.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState.isFetchingPosition : false, (8191 & 8192) != 0 ? storeFinderUiState.user : null)));
    }

    public final void C(LatLng userPosition) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new d(userPosition, null), 2, null);
    }

    public final i70.p0<StoreFinderUiState> D() {
        return this.uiState;
    }

    public final void E() {
        StoreFinderUiState value;
        StoreFinderUiState storeFinderUiState;
        i70.b0<StoreFinderUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            storeFinderUiState = value;
        } while (!b0Var.d(value, storeFinderUiState.a((8191 & 1) != 0 ? storeFinderUiState.isLoading : false, (8191 & 2) != 0 ? storeFinderUiState.error : null, (8191 & 4) != 0 ? storeFinderUiState.destination : null, (8191 & 8) != 0 ? storeFinderUiState.userPositionAddress : null, (8191 & 16) != 0 ? storeFinderUiState.userPosition : null, (8191 & 32) != 0 ? storeFinderUiState.showEmptyPage : false, (8191 & 64) != 0 ? storeFinderUiState.closestStores : null, (8191 & 128) != 0 ? storeFinderUiState.timestamp : null, (8191 & 256) != 0 ? storeFinderUiState.storesList : null, (8191 & 512) != 0 ? storeFinderUiState.defaultMapCoordinates : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeFinderUiState.storeDetails : null, (8191 & 2048) != 0 ? storeFinderUiState.storeServices : null, (8191 & 4096) != 0 ? storeFinderUiState.isFetchingPosition : true, (8191 & 8192) != 0 ? storeFinderUiState.user : null)));
        f70.k.d(androidx.view.e1.a(this), f70.e1.c(), null, new e(null), 2, null);
    }

    public final void F(StoreStock storeDetails, boolean inMap) {
        kotlin.jvm.internal.s.i(storeDetails, "storeDetails");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new f(inMap, storeDetails, this, null), 2, null);
    }

    public final void G(String query) {
        kotlin.jvm.internal.s.i(query, "query");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new g(query, null), 2, null);
    }

    public final void H(j destination) {
        kotlin.jvm.internal.s.i(destination, "destination");
        f70.k.d(androidx.view.e1.a(this), null, null, new h(destination, null), 3, null);
    }
}
