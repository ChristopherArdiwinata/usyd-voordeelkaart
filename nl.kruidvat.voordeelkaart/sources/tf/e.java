package tf;

import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.HttpException;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.checkout.core.internal.data.model.ErrorResponseBody;
import com.adyen.threeds2.R;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;
import ve0.b0;
import ve0.c0;
import ve0.d0;
import ve0.e0;
import ve0.u;
import ve0.v;
import ve0.x;
import ve0.z;
import x60.r;

/* JADX INFO: compiled from: OkHttpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u0013*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J@\u0010\u001b\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJH\u0010\u001e\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"¨\u0006#"}, d2 = {"Ltf/e;", "Ltf/b;", "Lve0/z;", "client", "", "baseUrl", "", "defaultHeaders", "<init>", "(Lve0/z;Ljava/lang/String;Ljava/util/Map;)V", "path", "queryParameters", "b", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "Lve0/b0;", "request", "Ltf/a;", "d", "(Lve0/b0;Ljava/lang/String;)Ltf/a;", "Lve0/u;", "c", "(Ljava/util/Map;)Lve0/u;", "Lve0/d0;", "Lcom/adyen/checkout/core/exception/HttpException;", "e", "(Lve0/d0;)Lcom/adyen/checkout/core/exception/HttpException;", "headers", "get", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jsonBody", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lve0/z;", "Ljava/lang/String;", "Ljava/util/Map;", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final x f73719e = x.INSTANCE.a("application/json; charset=utf-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z client;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String baseUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<String, String> defaultHeaders;

    public e(z client, String baseUrl, Map<String, String> defaultHeaders) {
        s.i(client, "client");
        s.i(baseUrl, "baseUrl");
        s.i(defaultHeaders, "defaultHeaders");
        this.client = client;
        this.baseUrl = baseUrl;
        this.defaultHeaders = defaultHeaders;
    }

    private final String b(String path, Map<String, String> queryParameters) {
        v.a aVarK;
        v vVarF = v.INSTANCE.f(this.baseUrl + path);
        if (vVarF == null || (aVarK = vVarF.k()) == null) {
            throw new CheckoutException("Failed to parse URL.", null, 2, null);
        }
        for (Map.Entry<String, String> entry : queryParameters.entrySet()) {
            aVarK.b(entry.getKey(), entry.getValue());
        }
        return aVarK.toString();
    }

    private final u c(Map<String, String> map) {
        return u.INSTANCE.g(r0.o(this.defaultHeaders, map));
    }

    private final AdyenApiResponse d(b0 request, String path) throws IOException {
        byte[] bArrF;
        ve0.e eVarA = this.client.a(request);
        try {
            d0 d0VarExecute = FirebasePerfOkHttpClient.execute(eVarA);
            if (!d0VarExecute.x0()) {
                HttpException httpExceptionE = e(d0VarExecute);
                e0 body = d0VarExecute.getBody();
                if (body == null) {
                    throw httpExceptionE;
                }
                body.close();
                throw httpExceptionE;
            }
            e0 body2 = d0VarExecute.getBody();
            if (body2 == null || (bArrF = body2.f()) == null) {
                bArrF = new byte[0];
            }
            e0 body3 = d0VarExecute.getBody();
            if (body3 != null) {
                body3.close();
            }
            return new AdyenApiResponse(path, d0VarExecute.getCode(), r0.s(d0VarExecute.getHeaders()), new String(bArrF, x60.d.UTF_8));
        } catch (CancellationException e11) {
            eVarA.cancel();
            throw e11;
        }
    }

    private final HttpException e(d0 d0Var) {
        ErrorResponseBody errorResponseBody;
        String message;
        Integer status;
        e0 body;
        String str = null;
        try {
            body = d0Var.getBody();
        } catch (IOException unused) {
        }
        String strA = body != null ? body.A() : null;
        if (strA != null) {
            try {
                errorResponseBody = (ErrorResponseBody) ErrorResponseBody.SERIALIZER.b(new JSONObject(strA));
            } catch (ModelSerializationException | JSONException unused2) {
                errorResponseBody = null;
            }
        } else {
            errorResponseBody = null;
        }
        int code = (errorResponseBody == null || (status = errorResponseBody.getStatus()) == null) ? d0Var.getCode() : status.intValue();
        if (errorResponseBody == null || (message = errorResponseBody.getMessage()) == null) {
            if (strA != null && !r.q0(strA)) {
                str = strA;
            }
            message = str == null ? d0Var.getMessage() : str;
        }
        return new HttpException(code, message, errorResponseBody);
    }

    @Override // tf.b
    public Object a(String str, String str2, Map<String, String> map, Map<String, String> map2, Continuation<? super AdyenApiResponse> continuation) {
        return d(new b0.a().e(c(map2)).k(b(str, map)).h(c0.INSTANCE.b(str2, f73719e)).b(), str);
    }

    @Override // tf.b
    public Object get(String str, Map<String, String> map, Map<String, String> map2, Continuation<? super AdyenApiResponse> continuation) {
        return d(new b0.a().e(c(map2)).k(b(str, map)).c().b(), str);
    }
}
