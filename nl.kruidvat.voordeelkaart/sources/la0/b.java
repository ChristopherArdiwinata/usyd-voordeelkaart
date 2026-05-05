package la0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;

/* JADX INFO: compiled from: GenericControllerExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/GenericController;", "", "url", "Lcom/ovolab/aswgandalf/model/GandalfResponse;", "a", "(Lcom/ovolab/asw/consumer2/network/network/controller/GenericController;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: GenericControllerExt.kt */
    @f(c = "nl.kruidvat.customer.app.network.extensions.GenericControllerExtKt", f = "GenericControllerExt.kt", l = {8}, m = "getGandalfPage", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f47208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f47209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f47210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f47211d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f47210c = obj;
            this.f47211d |= Integer.MIN_VALUE;
            return b.a(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(com.ovolab.asw.consumer2.network.network.controller.GenericController r8, java.lang.String r9, kotlin.coroutines.Continuation<? super com.ovolab.aswgandalf.model.GandalfResponse> r10) {
        /*
            boolean r0 = r10 instanceof la0.b.a
            if (r0 == 0) goto L14
            r0 = r10
            la0.b$a r0 = (la0.b.a) r0
            int r1 = r0.f47211d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f47211d = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            la0.b$a r0 = new la0.b$a
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.f47210c
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f47211d
            r7 = 1
            if (r1 == 0) goto L3b
            if (r1 != r7) goto L33
            java.lang.Object r8 = r4.f47209b
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r8 = r4.f47208a
            com.ovolab.asw.consumer2.network.network.controller.GenericController r8 = (com.ovolab.asw.consumer2.network.network.controller.GenericController) r8
            l30.v.b(r10)
            goto L58
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            l30.v.b(r10)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.l.a(r8)
            r4.f47208a = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.l.a(r9)
            r4.f47209b = r10
            r4.f47211d = r7
            r3 = 0
            r5 = 2
            r6 = 0
            r1 = r8
            r2 = r9
            java.lang.Object r10 = com.ovolab.asw.consumer2.network.network.controller.GenericController.genericGet$default(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L58
            return r0
        L58:
            r8 = r10
            com.ovolab.asw.consumer2.network.network.ResponseApi r8 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r8
            boolean r8 = r8.isSuccessful()
            r9 = 0
            if (r8 == 0) goto L63
            goto L64
        L63:
            r10 = r9
        L64:
            com.ovolab.asw.consumer2.network.network.ResponseApi r10 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r10
            if (r10 == 0) goto L85
            java.lang.Object r8 = r10.getBody()
            ve0.e0 r8 = (ve0.e0) r8
            if (r8 == 0) goto L85
            java.lang.String r8 = r8.A()     // Catch: java.lang.Exception -> L85
            com.ovolab.aswgandalf.repository.d r10 = com.ovolab.aswgandalf.repository.i.b(r9, r7, r9)     // Catch: java.lang.Exception -> L85
            com.google.gson.Gson r10 = r10.getGson()     // Catch: java.lang.Exception -> L85
            java.lang.Class<com.ovolab.aswgandalf.model.GandalfResponse> r0 = com.ovolab.aswgandalf.model.GandalfResponse.class
            java.lang.Object r8 = r10.fromJson(r8, r0)     // Catch: java.lang.Exception -> L85
            com.ovolab.aswgandalf.model.GandalfResponse r8 = (com.ovolab.aswgandalf.model.GandalfResponse) r8     // Catch: java.lang.Exception -> L85
            r9 = r8
        L85:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: la0.b.a(com.ovolab.asw.consumer2.network.network.controller.GenericController, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
