package com.ovolab.asw.consumer2.network.network.auth;

import f70.o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import ve0.w;
import z30.p;

/* JADX INFO: compiled from: AppHeadersInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@f(c = "com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor$intercept$newRequest$1$headers$1", f = "AppHeadersInterceptor.kt", l = {12}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "", "", "<anonymous>", "(Lf70/o0;)Ljava/util/Map;"}, k = 3, mv = {2, 1, 0})
final class AppHeadersInterceptor$intercept$newRequest$1$headers$1 extends m implements p<o0, Continuation<? super Map<String, String>>, Object> {
    final /* synthetic */ w.a $chain;
    int label;
    final /* synthetic */ AppHeadersInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppHeadersInterceptor$intercept$newRequest$1$headers$1(AppHeadersInterceptor appHeadersInterceptor, w.a aVar, Continuation<? super AppHeadersInterceptor$intercept$newRequest$1$headers$1> continuation) {
        super(2, continuation);
        this.this$0 = appHeadersInterceptor;
        this.$chain = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
        return new AppHeadersInterceptor$intercept$newRequest$1$headers$1(this.this$0, this.$chain, continuation);
    }

    @Override // z30.p
    public final Object invoke(o0 o0Var, Continuation<? super Map<String, String>> continuation) {
        return ((AppHeadersInterceptor$intercept$newRequest$1$headers$1) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    @Override // kotlin.coroutines.jvm.internal.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            l30.v.b(r5)
            goto L43
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            l30.v.b(r5)
            com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor r5 = r4.this$0
            z30.q r5 = com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor.access$getGetHeaders$p(r5)
            if (r5 == 0) goto L46
            ve0.w$a r1 = r4.$chain
            ve0.b0 r1 = r1.getRequest()
            ve0.v r1 = r1.getUrl()
            java.lang.String r1 = r1.getUrl()
            ve0.w$a r3 = r4.$chain
            ve0.b0 r3 = r3.getRequest()
            java.lang.String r3 = r3.getMethod()
            r4.label = r2
            java.lang.Object r5 = r5.invoke(r1, r3, r4)
            if (r5 != r0) goto L43
            return r0
        L43:
            java.util.Map r5 = (java.util.Map) r5
            goto L47
        L46:
            r5 = 0
        L47:
            if (r5 != 0) goto L4d
            java.util.Map r5 = kotlin.collections.r0.i()
        L4d:
            java.util.Map r5 = kotlin.collections.r0.w(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor$intercept$newRequest$1$headers$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
