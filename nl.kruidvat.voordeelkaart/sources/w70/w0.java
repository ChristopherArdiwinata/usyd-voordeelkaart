package w70;

import com.adyen.threeds2.R;
import java.util.Set;
import kotlin.Metadata;
import kotlinx.serialization.MissingFieldException;

/* JADX INFO: compiled from: JsonInternalDependencies.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lu70/f;", "", "", "a", "(Lu70/f;)Ljava/util/Set;", "Lkotlinx/serialization/MissingFieldException;", "exception", "message", "b", "(Lkotlinx/serialization/MissingFieldException;Ljava/lang/String;)Lkotlinx/serialization/MissingFieldException;", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w0 {
    public static final Set<String> a(u70.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        return a2.a(fVar);
    }

    public static final MissingFieldException b(MissingFieldException exception, String message) {
        kotlin.jvm.internal.s.i(exception, "exception");
        kotlin.jvm.internal.s.i(message, "message");
        return exception.a(message);
    }
}
