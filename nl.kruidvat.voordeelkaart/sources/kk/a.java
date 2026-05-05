package kk;

import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.checkout.redirect.internal.data.model.NativeRedirectRequest;
import com.adyen.checkout.redirect.internal.data.model.NativeRedirectResponse;
import com.adyen.threeds2.R;
import f70.i;
import f70.k0;
import f70.o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l30.z;
import sf.e;
import tf.b;
import tf.c;
import z30.p;

/* JADX INFO: compiled from: NativeRedirectService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkk/a;", "", "Ltf/b;", "httpClient", "Lf70/k0;", "dispatcher", "<init>", "(Ltf/b;Lf70/k0;)V", "Lcom/adyen/checkout/redirect/internal/data/model/NativeRedirectRequest;", "request", "", "clientKey", "Lcom/adyen/checkout/redirect/internal/data/model/NativeRedirectResponse;", "b", "(Lcom/adyen/checkout/redirect/internal/data/model/NativeRedirectRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ltf/b;", "Lf70/k0;", "redirect_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b httpClient;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k0 dispatcher;

    /* JADX INFO: renamed from: kk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NativeRedirectService.kt */
    @f(c = "com.adyen.checkout.redirect.internal.data.api.NativeRedirectService$makeNativeRedirect$2", f = "NativeRedirectService.kt", l = {28}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/redirect/internal/data/model/NativeRedirectResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/redirect/internal/data/model/NativeRedirectResponse;"}, k = 3, mv = {1, 9, 0})
    static final class C0640a extends m implements p<o0, Continuation<? super NativeRedirectResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44765a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f44767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ NativeRedirectRequest f44768d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0640a(String str, NativeRedirectRequest nativeRedirectRequest, Continuation<? super C0640a> continuation) {
            super(2, continuation);
            this.f44767c = str;
            this.f44768d = nativeRedirectRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0640a(this.f44767c, this.f44768d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super NativeRedirectResponse> continuation) {
            return ((C0640a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f44765a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            b bVar = a.this.httpClient;
            Map mapF = r0.f(z.a("clientKey", this.f44767c));
            b.a<NativeRedirectRequest> aVar = NativeRedirectRequest.SERIALIZER;
            b.a<NativeRedirectResponse> aVar2 = NativeRedirectResponse.SERIALIZER;
            NativeRedirectRequest nativeRedirectRequest = this.f44768d;
            this.f44765a = 1;
            Object objG = c.g(bVar, "v1/nativeRedirect/redirectResult", nativeRedirectRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    public a(tf.b httpClient, k0 dispatcher) {
        s.i(httpClient, "httpClient");
        s.i(dispatcher, "dispatcher");
        this.httpClient = httpClient;
        this.dispatcher = dispatcher;
    }

    public final Object b(NativeRedirectRequest nativeRedirectRequest, String str, Continuation<? super NativeRedirectResponse> continuation) {
        return i.g(this.dispatcher, new C0640a(str, nativeRedirectRequest, null), continuation);
    }

    public /* synthetic */ a(tf.b bVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i11 & 2) != 0 ? e.f69090a.b() : k0Var);
    }
}
