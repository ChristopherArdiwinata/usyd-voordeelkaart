package gd;

import com.adyen.checkout.adyen3ds2.internal.data.model.SubmitFingerprintRequest;
import com.adyen.checkout.adyen3ds2.internal.data.model.SubmitFingerprintResponse;
import com.adyen.checkout.core.internal.data.model.b;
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
import tf.c;
import z30.p;

/* JADX INFO: compiled from: SubmitFingerprintService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0012"}, d2 = {"Lgd/b;", "", "Ltf/b;", "httpClient", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Ltf/b;Lf70/k0;)V", "Lcom/adyen/checkout/adyen3ds2/internal/data/model/SubmitFingerprintRequest;", "request", "", "clientKey", "Lcom/adyen/checkout/adyen3ds2/internal/data/model/SubmitFingerprintResponse;", "b", "(Lcom/adyen/checkout/adyen3ds2/internal/data/model/SubmitFingerprintRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ltf/b;", "Lf70/k0;", "3ds2_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final tf.b httpClient;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: compiled from: SubmitFingerprintService.kt */
    @f(c = "com.adyen.checkout.adyen3ds2.internal.data.api.SubmitFingerprintService$submitFingerprint$2", f = "SubmitFingerprintService.kt", l = {28}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/adyen3ds2/internal/data/model/SubmitFingerprintResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/adyen3ds2/internal/data/model/SubmitFingerprintResponse;"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<o0, Continuation<? super SubmitFingerprintResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f32138a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f32140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SubmitFingerprintRequest f32141d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, SubmitFingerprintRequest submitFingerprintRequest, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f32140c = str;
            this.f32141d = submitFingerprintRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.f32140c, this.f32141d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SubmitFingerprintResponse> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f32138a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            Map mapF = r0.f(z.a("token", this.f32140c));
            b.a<SubmitFingerprintRequest> aVar = SubmitFingerprintRequest.SERIALIZER;
            b.a<SubmitFingerprintResponse> aVar2 = SubmitFingerprintResponse.SERIALIZER;
            SubmitFingerprintRequest submitFingerprintRequest = this.f32141d;
            this.f32138a = 1;
            Object objG = c.g(bVar, "v1/submitThreeDS2Fingerprint", submitFingerprintRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    public b(tf.b httpClient, k0 coroutineDispatcher) {
        s.i(httpClient, "httpClient");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        this.httpClient = httpClient;
        this.coroutineDispatcher = coroutineDispatcher;
    }

    public final Object b(SubmitFingerprintRequest submitFingerprintRequest, String str, Continuation<? super SubmitFingerprintResponse> continuation) {
        return i.g(this.coroutineDispatcher, new a(str, submitFingerprintRequest, null), continuation);
    }

    public /* synthetic */ b(tf.b bVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i11 & 2) != 0 ? e.f69090a.b() : k0Var);
    }
}
