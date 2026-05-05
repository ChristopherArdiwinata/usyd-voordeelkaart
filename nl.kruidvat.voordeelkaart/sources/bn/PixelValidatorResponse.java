package bn;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: bn.b, reason: from toString */
/* JADX INFO: compiled from: PixelValidatorResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0013R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u0004R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b\u0018\u0010\u0013¨\u0006\""}, d2 = {"Lbn/b;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "displayName", "", "Lbn/a;", "b", "Ljava/util/List;", "()Ljava/util/List;", "errors", "c", "getMerchant", "merchant", "d", "getParams", "params", "e", "success", "f", "getUrl", "url", "g", "warns", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PixelValidatorResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String displayName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Param> errors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String merchant;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Param> params;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Param> success;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String url;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Param> warns;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final List<Param> b() {
        return this.errors;
    }

    public final List<Param> c() {
        return this.success;
    }

    public final List<Param> d() {
        return this.warns;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixelValidatorResponse)) {
            return false;
        }
        PixelValidatorResponse pixelValidatorResponse = (PixelValidatorResponse) other;
        return s.e(this.displayName, pixelValidatorResponse.displayName) && s.e(this.errors, pixelValidatorResponse.errors) && s.e(this.merchant, pixelValidatorResponse.merchant) && s.e(this.params, pixelValidatorResponse.params) && s.e(this.success, pixelValidatorResponse.success) && s.e(this.url, pixelValidatorResponse.url) && s.e(this.warns, pixelValidatorResponse.warns);
    }

    public int hashCode() {
        int iHashCode = ((((this.displayName.hashCode() * 31) + this.errors.hashCode()) * 31) + this.merchant.hashCode()) * 31;
        List<Param> list = this.params;
        return ((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.success.hashCode()) * 31) + this.url.hashCode()) * 31) + this.warns.hashCode();
    }

    public String toString() {
        return "PixelValidatorResponse(displayName=" + this.displayName + ", errors=" + this.errors + ", merchant=" + this.merchant + ", params=" + this.params + ", success=" + this.success + ", url=" + this.url + ", warns=" + this.warns + ")";
    }
}
