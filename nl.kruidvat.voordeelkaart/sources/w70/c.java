package w70;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "subClassName", "Lg40/d;", "baseClass", "", "b", "(Ljava/lang/String;Lg40/d;)Ljava/lang/Void;", "subClass", "a", "(Lg40/d;Lg40/d;)Ljava/lang/Void;", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final Void a(g40.d<?> subClass, g40.d<?> baseClass) {
        kotlin.jvm.internal.s.i(subClass, "subClass");
        kotlin.jvm.internal.s.i(baseClass, "baseClass");
        String strU = subClass.u();
        if (strU == null) {
            strU = String.valueOf(subClass);
        }
        b(strU, baseClass);
        throw new KotlinNothingValueException();
    }

    public static final Void b(String str, g40.d<?> baseClass) {
        String str2;
        kotlin.jvm.internal.s.i(baseClass, "baseClass");
        String str3 = "in the polymorphic scope of '" + baseClass.u() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default serializers were registered " + str3 + com.modiface.mfecommon.utils.h.f20778d;
        } else {
            str2 = "Serializer for subclass '" + str + "' is not found " + str3 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + baseClass.u() + "' has to be sealed and '@Serializable'.";
        }
        throw new SerializationException(str2);
    }
}
