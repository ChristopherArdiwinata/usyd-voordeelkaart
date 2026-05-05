package we;

import com.adyen.checkout.card.internal.data.model.Brand;
import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import x60.r;
import zf.a;
import zf.c;
import zf.e;

/* JADX INFO: compiled from: CardValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 J'\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020!H\u0001¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lwe/h;", "", "<init>", "()V", "", "number", "", "enableLuhnCheck", "isBrandSupported", "Lwe/e;", "a", "(Ljava/lang/String;ZZ)Lwe/e;", "Lzf/c;", "validationResult", "b", "(Lzf/c;Z)Lwe/e;", "expiryDate", "Lcom/adyen/checkout/card/internal/data/model/Brand$d;", "fieldPolicy", "Lwe/c;", "c", "(Ljava/lang/String;Lcom/adyen/checkout/card/internal/data/model/Brand$d;)Lwe/c;", "Lzf/a;", "d", "(Ljava/lang/String;Lzf/a;Lcom/adyen/checkout/card/internal/data/model/Brand$d;)Lwe/c;", "securityCode", "Lcom/adyen/checkout/card/internal/data/model/a;", "detectedCardType", "Lue/j;", "uiState", "Lwe/g;", "e", "(Ljava/lang/String;Lcom/adyen/checkout/card/internal/data/model/a;Lue/j;)Lwe/g;", "Lzf/e;", "f", "(Ljava/lang/String;Lue/j;Lzf/e;)Lwe/g;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f84098a = new h();

    private h() {
    }

    public final e a(String number, boolean enableLuhnCheck, boolean isBrandSupported) {
        s.i(number, "number");
        return b(zf.d.f93368a.b(number, enableLuhnCheck), isBrandSupported);
    }

    public final e b(zf.c validationResult, boolean isBrandSupported) {
        s.i(validationResult, "validationResult");
        if (validationResult instanceof c.a) {
            return validationResult instanceof c.a.C1356a ? e.INVALID_ILLEGAL_CHARACTERS : validationResult instanceof c.a.C1357c ? e.INVALID_TOO_LONG : validationResult instanceof c.a.d ? e.INVALID_TOO_SHORT : validationResult instanceof c.a.b ? e.INVALID_LUHN_CHECK : e.INVALID_OTHER_REASON;
        }
        if (validationResult instanceof c.b) {
            return !isBrandSupported ? e.INVALID_UNSUPPORTED_BRAND : e.VALID;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final c c(String expiryDate, Brand.d fieldPolicy) {
        s.i(expiryDate, "expiryDate");
        return d(expiryDate, zf.b.f93366a.d(expiryDate), fieldPolicy);
    }

    public final c d(String expiryDate, zf.a validationResult, Brand.d fieldPolicy) {
        s.i(expiryDate, "expiryDate");
        s.i(validationResult, "validationResult");
        if (validationResult instanceof a.b) {
            return c.VALID;
        }
        if (validationResult instanceof a.InterfaceC1354a) {
            return validationResult instanceof a.InterfaceC1354a.b ? c.INVALID_TOO_FAR_IN_THE_FUTURE : validationResult instanceof a.InterfaceC1354a.c ? c.INVALID_TOO_OLD : validationResult instanceof a.InterfaceC1354a.C1355a ? (!r.q0(expiryDate) || fieldPolicy == null || fieldPolicy.c()) ? c.INVALID_OTHER_REASON : c.VALID_NOT_REQUIRED : c.INVALID_OTHER_REASON;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final g e(String securityCode, DetectedCardType detectedCardType, ue.j uiState) {
        s.i(securityCode, "securityCode");
        s.i(uiState, "uiState");
        return f(securityCode, uiState, zf.f.f93369a.a(securityCode, detectedCardType != null ? detectedCardType.getCardBrand() : null));
    }

    public final g f(String securityCode, ue.j uiState, zf.e validationResult) {
        s.i(securityCode, "securityCode");
        s.i(uiState, "uiState");
        s.i(validationResult, "validationResult");
        int length = xf.g.b(securityCode, new char[0]).length();
        if (uiState == ue.j.HIDDEN) {
            return g.VALID_HIDDEN;
        }
        if (uiState == ue.j.OPTIONAL && length == 0) {
            return g.VALID_OPTIONAL_EMPTY;
        }
        if (validationResult instanceof e.a) {
            return g.INVALID;
        }
        if (validationResult instanceof e.b) {
            return g.VALID;
        }
        throw new NoWhenBranchMatchedException();
    }
}
