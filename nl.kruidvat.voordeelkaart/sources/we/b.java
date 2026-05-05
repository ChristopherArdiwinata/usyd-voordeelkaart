package we;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import pl.g;
import ue.a;

/* JADX INFO: compiled from: CardAddressValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lwe/b;", "", "<init>", "()V", "Lue/a;", "", "cardType", "", "b", "(Lue/a;Ljava/lang/String;)Z", "Lpl/g;", "addressParams", "a", "(Lpl/g;Ljava/lang/String;)Z", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f84092a = new b();

    private b() {
    }

    private final boolean b(ue.a aVar, String str) {
        if (aVar instanceof a.C1135a) {
            return true;
        }
        if (aVar instanceof a.OptionalForCardTypes) {
            return u.h0(((a.OptionalForCardTypes) aVar).a(), str);
        }
        if (aVar instanceof a.c) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean a(pl.g addressParams, String cardType) {
        s.i(addressParams, "addressParams");
        Boolean boolValueOf = null;
        if (addressParams instanceof g.FullAddress) {
            pl.a addressFieldPolicy = ((g.FullAddress) addressParams).getAddressFieldPolicy();
            ue.a aVar = addressFieldPolicy instanceof ue.a ? (ue.a) addressFieldPolicy : null;
            if (aVar != null) {
                boolValueOf = Boolean.valueOf(b(aVar, cardType));
            }
        } else if (addressParams instanceof g.PostalCode) {
            pl.a addressFieldPolicy2 = ((g.PostalCode) addressParams).getAddressFieldPolicy();
            ue.a aVar2 = addressFieldPolicy2 instanceof ue.a ? (ue.a) addressFieldPolicy2 : null;
            if (aVar2 != null) {
                boolValueOf = Boolean.valueOf(b(aVar2, cardType));
            }
        } else if (s.e(addressParams, g.c.f61626a)) {
            boolValueOf = Boolean.TRUE;
        } else {
            if (!(addressParams instanceof g.b)) {
                throw new NoWhenBranchMatchedException();
            }
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return true;
    }
}
