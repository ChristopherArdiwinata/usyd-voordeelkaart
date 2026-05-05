package zb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.controller.LoyaltyController;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: LoyaltyRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lzb0/p2;", "", "<init>", "()V", "", "accountId", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPointsResponseList;", "c", "Lcom/ovolab/asw/consumer2/network/network/controller/LoyaltyController;", "d", "()Lcom/ovolab/asw/consumer2/network/network/controller/LoyaltyController;", "loyaltyController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p2 {

    /* JADX INFO: compiled from: LoyaltyRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.LoyaltyRepository", f = "LoyaltyRepository.kt", l = {21}, m = "fetchLoyaltyPoints", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f92813a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f92815c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f92813a = obj;
            this.f92815c |= Integer.MIN_VALUE;
            return p2.this.a(this);
        }
    }

    /* JADX INFO: compiled from: LoyaltyRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.LoyaltyRepository", f = "LoyaltyRepository.kt", l = {15}, m = "fetchPoints", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f92816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f92817b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f92819d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f92817b = obj;
            this.f92819d |= Integer.MIN_VALUE;
            return p2.this.b(null, this);
        }
    }

    /* JADX INFO: compiled from: LoyaltyRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.LoyaltyRepository", f = "LoyaltyRepository.kt", l = {27}, m = "getAccountsPoints", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f92820a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f92822c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f92820a = obj;
            this.f92822c |= Integer.MIN_VALUE;
            return p2.this.c(this);
        }
    }

    private final LoyaltyController d() {
        return KVApp.INSTANCE.getApis().getLoyaltyController();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof zb0.p2.a
            if (r0 == 0) goto L14
            r0 = r8
            zb0.p2$a r0 = (zb0.p2.a) r0
            int r1 = r0.f92815c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f92815c = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            zb0.p2$a r0 = new zb0.p2$a
            r0.<init>(r8)
            goto L12
        L1a:
            java.lang.Object r8 = r4.f92813a
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f92815c
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            l30.v.b(r8)
            goto L47
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L33:
            l30.v.b(r8)
            com.ovolab.asw.consumer2.network.network.controller.LoyaltyController r1 = r7.d()
            r4.f92815c = r2
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            java.lang.Object r8 = com.ovolab.asw.consumer2.network.network.controller.LoyaltyController.getLoyaltyPointsFromUser$default(r1, r2, r3, r4, r5, r6)
            if (r8 != r0) goto L47
            return r0
        L47:
            r0 = r8
            com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
            boolean r0 = r0.isSuccessful()
            r1 = 0
            if (r0 == 0) goto L52
            goto L53
        L52:
            r8 = r1
        L53:
            com.ovolab.asw.consumer2.network.network.ResponseApi r8 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r8
            if (r8 == 0) goto L5e
            java.lang.Object r8 = r8.getBody()
            com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints r8 = (com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints) r8
            return r8
        L5e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zb0.p2.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r8, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof zb0.p2.b
            if (r0 == 0) goto L14
            r0 = r9
            zb0.p2$b r0 = (zb0.p2.b) r0
            int r1 = r0.f92819d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f92819d = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            zb0.p2$b r0 = new zb0.p2$b
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.f92817b
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f92819d
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r8 = r4.f92816a
            java.lang.String r8 = (java.lang.String) r8
            l30.v.b(r9)
            goto L51
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            l30.v.b(r9)
            com.ovolab.asw.consumer2.network.network.controller.LoyaltyController r1 = r7.d()
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.l.a(r8)
            r4.f92816a = r9
            r4.f92819d = r2
            r2 = 0
            r5 = 1
            r6 = 0
            r3 = r8
            java.lang.Object r9 = com.ovolab.asw.consumer2.network.network.controller.LoyaltyController.getLoyaltyPointsFromUser$default(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L51
            return r0
        L51:
            r8 = r9
            com.ovolab.asw.consumer2.network.network.ResponseApi r8 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r8
            boolean r8 = r8.isSuccessful()
            r0 = 0
            if (r8 == 0) goto L5c
            goto L5d
        L5c:
            r9 = r0
        L5d:
            com.ovolab.asw.consumer2.network.network.ResponseApi r9 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r9
            if (r9 == 0) goto L68
            java.lang.Object r8 = r9.getBody()
            com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints r8 = (com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints) r8
            return r8
        L68:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zb0.p2.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPointsResponseList> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof zb0.p2.c
            if (r0 == 0) goto L13
            r0 = r6
            zb0.p2$c r0 = (zb0.p2.c) r0
            int r1 = r0.f92822c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f92822c = r1
            goto L18
        L13:
            zb0.p2$c r0 = new zb0.p2$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f92820a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f92822c
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            l30.v.b(r6)
            goto L42
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            l30.v.b(r6)
            com.ovolab.asw.consumer2.network.network.controller.LoyaltyController r6 = r5.d()
            r0.f92822c = r3
            java.lang.Object r6 = com.ovolab.asw.consumer2.network.network.controller.LoyaltyController.getAccountsPoints$default(r6, r4, r0, r3, r4)
            if (r6 != r1) goto L42
            return r1
        L42:
            r0 = r6
            com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
            boolean r0 = r0.isSuccessful()
            if (r0 == 0) goto L4c
            goto L4d
        L4c:
            r6 = r4
        L4d:
            com.ovolab.asw.consumer2.network.network.ResponseApi r6 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r6
            if (r6 == 0) goto L58
            java.lang.Object r6 = r6.getBody()
            com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPointsResponseList r6 = (com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPointsResponseList) r6
            return r6
        L58:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: zb0.p2.c(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
