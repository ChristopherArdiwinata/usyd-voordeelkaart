package fa0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.error.Errors;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import fa0.UIError;
import fa0.a;
import gk0.y;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: UIError.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a-\u0010\n\u001a\u00020\u0001*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a=\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0015\u001a\u00020\u0001*\u001a\u0012\u0002\b\u0003\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012j\u0006\u0012\u0002\b\u0003`\u00142\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"", "Lfa0/d;", "c", "(Ljava/lang/String;)Lfa0/d;", "", "Lfa0/d$b;", "presentation", "Lkotlin/Function0;", "Ll30/j0;", "retry", "d", "(Ljava/lang/Throwable;Lfa0/d$b;Lz30/a;)Lfa0/d;", "Lfa0/c;", "type", "Lcom/ovolab/asw/consumer2/network/model/error/Errors;", "errors", "b", "(Lfa0/d$b;Lfa0/c;Lcom/ovolab/asw/consumer2/network/model/error/Errors;Lz30/a;)Lfa0/d;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "a", "(Lcom/ovolab/asw/consumer2/network/network/ResponseApi;Lz30/a;)Lfa0/d;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final UIError a(ResponseApi<?, ? extends y<?>> responseApi, z30.a<j0> aVar) {
        s.i(responseApi, "<this>");
        return new UIError(new a.f(new Throwable()), responseApi.getFormattedErrorBody(), null, UIError.b.Dialog, null, aVar, 20, null);
    }

    public static final UIError b(UIError.b presentation, c type, Errors errors, z30.a<j0> aVar) {
        s.i(presentation, "presentation");
        s.i(type, "type");
        String message = errors != null ? errors.getMessage() : null;
        if (message == null) {
            message = "";
        }
        return new UIError(new a.C0403a(message), null, errors, presentation, type, aVar, 2, null);
    }

    public static final UIError c(String str) {
        s.i(str, "<this>");
        return new UIError(b.b(new Throwable(str)), null, null, null, null, null, 62, null);
    }

    public static final UIError d(Throwable th2, UIError.b presentation, z30.a<j0> aVar) {
        s.i(th2, "<this>");
        s.i(presentation, "presentation");
        return new UIError(b.b(th2), null, null, presentation, null, aVar, 22, null);
    }

    public static /* synthetic */ UIError e(ResponseApi responseApi, z30.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = null;
        }
        return a(responseApi, aVar);
    }

    public static /* synthetic */ UIError f(UIError.b bVar, c cVar, Errors errors, z30.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = UIError.b.Dialog;
        }
        if ((i11 & 4) != 0) {
            errors = null;
        }
        if ((i11 & 8) != 0) {
            aVar = null;
        }
        return b(bVar, cVar, errors, aVar);
    }

    public static /* synthetic */ UIError g(Throwable th2, UIError.b bVar, z30.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = UIError.b.Dialog;
        }
        if ((i11 & 2) != 0) {
            aVar = null;
        }
        return d(th2, bVar, aVar);
    }
}
