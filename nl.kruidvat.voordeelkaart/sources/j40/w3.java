package j40;

import com.adyen.threeds2.R;
import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Ljava/lang/reflect/Method;", "", "d", "(Ljava/lang/reflect/Method;)Ljava/lang/String;", "signature", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w3 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence a(Class cls) {
        kotlin.jvm.internal.s.f(cls);
        return v40.f.f(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        kotlin.jvm.internal.s.h(parameterTypes, "getParameterTypes(...)");
        sb2.append(kotlin.collections.n.J0(parameterTypes, "", "(", ")", 0, null, v3.f41376a, 24, null));
        Class<?> returnType = method.getReturnType();
        kotlin.jvm.internal.s.h(returnType, "getReturnType(...)");
        sb2.append(v40.f.f(returnType));
        return sb2.toString();
    }
}
