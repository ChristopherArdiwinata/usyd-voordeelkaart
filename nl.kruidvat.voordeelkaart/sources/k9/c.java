package k9;

import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import java.lang.Enum;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavTypeConverter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0002\b\u0003\u0018\u00010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lk9/c;", "", m20.a.f49006c, "Lk9/d;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", "value", "m", "(Ljava/lang/String;)Ljava/lang/Enum;", "u", "Ljava/lang/Class;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c<D extends Enum<?>> extends d<D> {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final Class<D> type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Class<D> type) {
        super(type);
        kotlin.jvm.internal.s.i(type, "type");
        if (type.isEnum()) {
            this.type = type;
            return;
        }
        throw new IllegalArgumentException((type + " is not an Enum type.").toString());
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: b */
    public String getName() {
        String name = this.type.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        return name;
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public D l(String value) {
        kotlin.jvm.internal.s.i(value, "value");
        D d11 = null;
        if (kotlin.jvm.internal.s.e(value, Address.ADDRESS_NULL_PLACEHOLDER)) {
            return null;
        }
        D[] enumConstants = this.type.getEnumConstants();
        kotlin.jvm.internal.s.f(enumConstants);
        int length = enumConstants.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            D d12 = enumConstants[i11];
            D d13 = d12;
            kotlin.jvm.internal.s.f(d13);
            if (x60.r.H(d13.name(), value, true)) {
                d11 = d12;
                break;
            }
            i11++;
        }
        D d14 = d11;
        if (d14 != null) {
            return d14;
        }
        throw new IllegalArgumentException("Enum value " + value + " not found for type " + this.type.getName() + com.modiface.mfecommon.utils.h.f20778d);
    }
}
