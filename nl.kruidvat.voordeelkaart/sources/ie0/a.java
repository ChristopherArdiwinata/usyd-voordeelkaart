package ie0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ActivateOfferUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lie0/a;", "Lie0/c;", "", "Lie0/a$a;", "<init>", "()V", "params", "a", "(Lie0/a$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends c<Boolean, Params> {

    /* JADX INFO: renamed from: ie0.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: ActivateOfferUseCase.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"Lie0/a$a;", "", "", "offerId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Params {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String offerId;

        public Params(String offerId) {
            kotlin.jvm.internal.s.i(offerId, "offerId");
            this.offerId = offerId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Params) && kotlin.jvm.internal.s.e(this.offerId, ((Params) other).offerId);
        }

        public int hashCode() {
            return this.offerId.hashCode();
        }

        public String toString() {
            return "Params(offerId=" + this.offerId + ")";
        }
    }

    /* JADX INFO: compiled from: ActivateOfferUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ActivateOfferUseCase", f = "ActivateOfferUseCase.kt", l = {7}, m = "execute", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f37985b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f37987d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f37985b = obj;
            this.f37987d |= Integer.MIN_VALUE;
            return a.this.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(ie0.a.Params r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ie0.a.b
            if (r0 == 0) goto L14
            r0 = r9
            ie0.a$b r0 = (ie0.a.b) r0
            int r1 = r0.f37987d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f37987d = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            ie0.a$b r0 = new ie0.a$b
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.f37985b
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f37987d
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r8 = r4.f37984a
            ie0.a$a r8 = (ie0.a.Params) r8
            l30.v.b(r9)
            goto L5a
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            l30.v.b(r9)
            nl.kruidvat.customer.app.core.KVApp$a r9 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.network.network.ApiManager r9 = r9.getApis()
            com.ovolab.asw.consumer2.network.network.controller.UserController r1 = r9.getUserController()
            java.lang.String r3 = r8.getOfferId()
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.l.a(r8)
            r4.f37984a = r8
            r4.f37987d = r2
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r9 = com.ovolab.asw.consumer2.network.network.controller.UserController.setUserOffer$default(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L5a
            return r0
        L5a:
            com.ovolab.asw.consumer2.network.network.ResponseApi r9 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r9
            boolean r8 = r9.isSuccessful()
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.a.a(ie0.a$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
