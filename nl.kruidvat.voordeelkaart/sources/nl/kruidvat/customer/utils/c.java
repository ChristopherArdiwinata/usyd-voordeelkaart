package nl.kruidvat.customer.utils;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import com.ovolab.asw.consumer2.network.model.error.Errors;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import fa0.a;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ApiResponseUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*$\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a9\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*$\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "b", "(Lcom/ovolab/asw/consumer2/network/network/ResponseApi;)Ljava/lang/Object;", "Lfa0/a;", "a", "(Lcom/ovolab/asw/consumer2/network/network/ResponseApi;)Lfa0/a;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final <T> fa0.a a(ResponseApi<? extends T, ? extends gk0.y<? extends T>> responseApi) {
        kotlin.jvm.internal.s.i(responseApi, "<this>");
        ApiError error = responseApi.getError();
        List<Errors> errors = error != null ? error.getErrors() : null;
        if (errors == null) {
            errors = kotlin.collections.u.n();
        }
        for (Errors errors2 : errors) {
            if (kotlin.jvm.internal.s.e(errors2.getType(), "CartError") && kotlin.jvm.internal.s.e(errors2.getReason(), "notFound")) {
                return new a.c();
            }
        }
        String formattedErrorBody = responseApi.getFormattedErrorBody();
        if (formattedErrorBody != null && x60.r.b0(formattedErrorBody, "asw_consumer_version", false, 2, null)) {
            return new a.b();
        }
        gk0.y response = responseApi.getResponse();
        return new a.NetworkErrorHTTP(formattedErrorBody, response != null ? Integer.valueOf(response.b()) : null);
    }

    public static final <T> T b(ResponseApi<? extends T, ? extends gk0.y<? extends T>> responseApi) throws fa0.a {
        kotlin.jvm.internal.s.i(responseApi, "<this>");
        if (responseApi.isSuccessful()) {
            return responseApi.getBody();
        }
        throw a(responseApi);
    }
}
