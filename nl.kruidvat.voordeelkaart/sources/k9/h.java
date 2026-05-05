package k9;

import com.adyen.threeds2.R;
import kotlin.AbstractC1895y1;
import kotlin.Metadata;
import u70.l;

/* JADX INFO: compiled from: NavTypeConverter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lu70/f;", "Le9/y1;", "b", "(Lu70/f;)Le9/y1;", "d", "c", "Ljava/lang/Class;", "a", "(Lu70/f;)Ljava/lang/Class;", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    private static final Class<?> a(u70.f fVar) {
        String strP = x60.r.P(fVar.getSerialName(), "?", "", false, 4, null);
        try {
            Class<?> cls = Class.forName(strP);
            kotlin.jvm.internal.s.h(cls, "forName(...)");
            return cls;
        } catch (ClassNotFoundException unused) {
            if (x60.r.b0(strP, ".", false, 2, null)) {
                Class<?> cls2 = Class.forName(new x60.o("(\\.+)(?!.*\\.)").k(strP, "\\$"));
                kotlin.jvm.internal.s.h(cls2, "forName(...)");
                return cls2;
            }
            String str = "Cannot find class with name \"" + fVar.getSerialName() + "\". Ensure that the serialName for this argument is the default fully qualified name";
            if (fVar.getKind() instanceof l.b) {
                str = str + ".\nIf the build is minified, try annotating the Enum class with \"androidx.annotation.Keep\" to ensure the Enum is not removed.";
            }
            throw new IllegalArgumentException(str);
        }
    }

    public static final AbstractC1895y1<?> b(u70.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        AbstractC1895y1<?> abstractC1895y1D = AbstractC1895y1.INSTANCE.d(a(fVar), false);
        return abstractC1895y1D == null ? t.f43482t : abstractC1895y1D;
    }

    public static final AbstractC1895y1<?> c(u70.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        Class<?> clsA = a(fVar.g(0));
        kotlin.jvm.internal.s.g(clsA, "null cannot be cast to non-null type java.lang.Class<kotlin.Enum<*>>");
        return new b(clsA);
    }

    public static final AbstractC1895y1<?> d(u70.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        Class<?> clsA = a(fVar);
        if (!Enum.class.isAssignableFrom(clsA)) {
            return t.f43482t;
        }
        kotlin.jvm.internal.s.g(clsA, "null cannot be cast to non-null type java.lang.Class<kotlin.Enum<*>?>");
        return new c(clsA);
    }
}
