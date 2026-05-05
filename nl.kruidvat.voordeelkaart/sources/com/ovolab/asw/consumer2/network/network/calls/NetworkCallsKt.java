package com.ovolab.asw.consumer2.network.network.calls;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.ext.ResponseExtKt;
import gk0.y;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.j0;
import ve0.e0;
import z30.a;

/* JADX INFO: compiled from: NetworkCalls.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aP\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"C", "Lgk0/y;", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "function", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "callNetwork", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "callNetworkSync", "(Lz30/a;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class NetworkCallsKt {

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt$callNetwork$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkCalls.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt", f = "NetworkCalls.kt", l = {11}, m = "callNetwork")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass1<C, T extends y<C>> extends d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkCallsKt.callNetwork(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <C, T extends gk0.y<C>> java.lang.Object callNetwork(z30.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<C, T>> r5) throws java.lang.Exception {
        /*
            boolean r0 = r5 instanceof com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt$callNetwork$1 r0 = (com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt$callNetwork$1 r0 = new com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt$callNetwork$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$1
            com.ovolab.asw.consumer2.network.network.ResponseApi r4 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r4
            java.lang.Object r0 = r0.L$0
            com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
            l30.v.b(r5)     // Catch: java.lang.Exception -> L31
            goto L53
        L31:
            r4 = move-exception
            goto L73
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            l30.v.b(r5)
            com.ovolab.asw.consumer2.network.network.ResponseApi r5 = new com.ovolab.asw.consumer2.network.network.ResponseApi
            r5.<init>()
            r0.L$0 = r5     // Catch: java.lang.Exception -> L71
            r0.L$1 = r5     // Catch: java.lang.Exception -> L71
            r0.label = r3     // Catch: java.lang.Exception -> L71
            java.lang.Object r4 = r4.invoke(r0)     // Catch: java.lang.Exception -> L71
            if (r4 != r1) goto L50
            return r1
        L50:
            r0 = r5
            r5 = r4
            r4 = r0
        L53:
            gk0.y r5 = (gk0.y) r5     // Catch: java.lang.Exception -> L31
            r4.setResponse(r5)     // Catch: java.lang.Exception -> L31
            gk0.y r4 = r0.getResponse()     // Catch: java.lang.Exception -> L6a
            if (r4 == 0) goto L8c
            ve0.e0 r4 = r4.e()     // Catch: java.lang.Exception -> L6a
            if (r4 == 0) goto L8c
            r4.close()     // Catch: java.lang.Exception -> L6a
            l30.j0 r4 = l30.j0.f45804a     // Catch: java.lang.Exception -> L6a
            goto L8c
        L6a:
            r4 = move-exception
            r4.printStackTrace()     // Catch: java.lang.Exception -> L31
            l30.j0 r4 = l30.j0.f45804a     // Catch: java.lang.Exception -> L31
            goto L8c
        L71:
            r4 = move-exception
            r0 = r5
        L73:
            r4.printStackTrace()
            boolean r5 = r4 instanceof java.util.concurrent.CancellationException
            if (r5 != 0) goto L8d
            r0.setException(r4)
            gk0.y r4 = r0.getResponse()
            if (r4 == 0) goto L88
            com.ovolab.asw.consumer2.network.model.error.ApiError r4 = com.ovolab.asw.consumer2.network.network.ext.ResponseExtKt.getErrorBody(r4)
            goto L89
        L88:
            r4 = 0
        L89:
            r0.setError(r4)
        L8c:
            return r0
        L8d:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <C, T extends y<C>> ResponseApi<C, T> callNetworkSync(a<? extends T> function) throws Exception {
        e0 e0VarE;
        s.i(function, "function");
        ResponseApi<C, T> responseApi = new ResponseApi<>();
        try {
            responseApi.setResponse(function.invoke());
            try {
                y response = responseApi.getResponse();
                if (response == null || (e0VarE = response.e()) == null) {
                    return responseApi;
                }
                e0VarE.close();
                j0 j0Var = j0.f45804a;
                return responseApi;
            } catch (Exception e11) {
                e11.printStackTrace();
                j0 j0Var2 = j0.f45804a;
                return responseApi;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            if (e12 instanceof CancellationException) {
                throw e12;
            }
            responseApi.setException(e12);
            y response2 = responseApi.getResponse();
            responseApi.setError(response2 != null ? ResponseExtKt.getErrorBody(response2) : null);
        }
    }
}
