package zd0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.StoreStockFinder;
import com.ovolab.asw.consumer2.network.network.controller.StoreController;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: GetStoresUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lzd0/h;", "", "<init>", "()V", "", "query", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "a", "Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "storeController", "b", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "e", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "setStoreStockFinder", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;)V", "storeStockFinder", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final StoreController storeController = KVApp.INSTANCE.getApis().getStoreController();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private StoreStockFinder storeStockFinder;

    /* JADX INFO: compiled from: GetStoresUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.GetStoresUseCase", f = "GetStoresUseCase.kt", l = {25}, m = "getAllStores", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f93000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f93001b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f93003d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f93001b = obj;
            this.f93003d |= Integer.MIN_VALUE;
            return h.this.a(null, this);
        }
    }

    /* JADX INFO: compiled from: GetStoresUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.stores.GetStoresUseCase", f = "GetStoresUseCase.kt", l = {21}, m = "getFirstStores", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f93004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f93005b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f93007d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f93005b = obj;
            this.f93007d |= Integer.MIN_VALUE;
            return h.this.c(null, this);
        }
    }

    public static /* synthetic */ Object b(h hVar, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return hVar.a(str, continuation);
    }

    public static /* synthetic */ Object d(h hVar, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return hVar.c(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r21, kotlin.coroutines.Continuation<? super l30.j0> r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            boolean r2 = r1 instanceof zd0.h.a
            if (r2 == 0) goto L17
            r2 = r1
            zd0.h$a r2 = (zd0.h.a) r2
            int r3 = r2.f93003d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f93003d = r3
            goto L1c
        L17:
            zd0.h$a r2 = new zd0.h$a
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f93001b
            java.lang.Object r3 = q30.b.f()
            int r4 = r2.f93003d
            r5 = 1
            if (r4 == 0) goto L39
            if (r4 != r5) goto L31
            java.lang.Object r2 = r2.f93000a
            java.lang.String r2 = (java.lang.String) r2
            l30.v.b(r1)
            goto L6b
        L31:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L39:
            l30.v.b(r1)
            r1 = r3
            com.ovolab.asw.consumer2.network.network.controller.StoreController r3 = r0.storeController
            if (r21 != 0) goto L44
            java.lang.String r4 = ""
            goto L46
        L44:
            r4 = r21
        L46:
            com.ovolab.asw.consumer2.network.services.FieldsRequested r7 = com.ovolab.asw.consumer2.network.services.FieldsRequested.FULL
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r21)
            r2.f93000a = r6
            r2.f93003d = r5
            r5 = 0
            r8 = 0
            r9 = 10000(0x2710, float:1.4013E-41)
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 4074(0xfea, float:5.709E-42)
            r19 = 0
            r17 = r2
            java.lang.Object r2 = com.ovolab.asw.consumer2.network.network.controller.StoreController.getStores$default(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            if (r2 != r1) goto L6a
            return r1
        L6a:
            r1 = r2
        L6b:
            com.ovolab.asw.consumer2.network.network.ResponseApi r1 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r1
            java.lang.Object r1 = r1.getBody()
            com.ovolab.asw.consumer2.network.model.store.StoreStockFinder r1 = (com.ovolab.asw.consumer2.network.model.store.StoreStockFinder) r1
            r0.storeStockFinder = r1
            l30.j0 r1 = l30.j0.f45804a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zd0.h.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r21, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.store.StoreStockFinder> r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            boolean r2 = r1 instanceof zd0.h.b
            if (r2 == 0) goto L17
            r2 = r1
            zd0.h$b r2 = (zd0.h.b) r2
            int r3 = r2.f93007d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f93007d = r3
            goto L1c
        L17:
            zd0.h$b r2 = new zd0.h$b
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f93005b
            java.lang.Object r3 = q30.b.f()
            int r4 = r2.f93007d
            r5 = 1
            if (r4 == 0) goto L39
            if (r4 != r5) goto L31
            java.lang.Object r2 = r2.f93004a
            java.lang.String r2 = (java.lang.String) r2
            l30.v.b(r1)
            goto L6d
        L31:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L39:
            l30.v.b(r1)
            r1 = r3
            com.ovolab.asw.consumer2.network.network.controller.StoreController r3 = r0.storeController
            if (r21 != 0) goto L44
            java.lang.String r4 = ""
            goto L46
        L44:
            r4 = r21
        L46:
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r21)
            r2.f93004a = r6
            r2.f93007d = r5
            r5 = 4681608360884174848(0x40f86a0000000000, double:100000.0)
            r7 = 0
            r8 = 0
            r9 = 20
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 4076(0xfec, float:5.712E-42)
            r19 = 0
            r17 = r2
            java.lang.Object r2 = com.ovolab.asw.consumer2.network.network.controller.StoreController.getStores$default(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            if (r2 != r1) goto L6c
            return r1
        L6c:
            r1 = r2
        L6d:
            com.ovolab.asw.consumer2.network.network.ResponseApi r1 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r1
            java.lang.Object r1 = r1.getBody()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zd0.h.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final StoreStockFinder getStoreStockFinder() {
        return this.storeStockFinder;
    }
}
