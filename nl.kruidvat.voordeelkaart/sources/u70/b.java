package u70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import w70.p2;

/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\"$\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lz70/c;", "Lu70/f;", "descriptor", "b", "(Lz70/c;Lu70/f;)Lu70/f;", "Lg40/d;", "context", "c", "(Lu70/f;Lg40/d;)Lu70/f;", "a", "(Lu70/f;)Lg40/d;", "getCapturedKClass$annotations", "(Lu70/f;)V", "capturedKClass", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final g40.d<?> a(f fVar) {
        s.i(fVar, "<this>");
        if (fVar instanceof ContextDescriptor) {
            return ((ContextDescriptor) fVar).kClass;
        }
        if (fVar instanceof p2) {
            return a(((p2) fVar).getOriginal());
        }
        return null;
    }

    public static final f b(z70.c cVar, f descriptor) {
        s70.b bVarB;
        s.i(cVar, "<this>");
        s.i(descriptor, "descriptor");
        g40.d<?> dVarA = a(descriptor);
        if (dVarA == null || (bVarB = z70.c.b(cVar, dVarA, null, 2, null)) == null) {
            return null;
        }
        return bVarB.getDescriptor();
    }

    public static final f c(f fVar, g40.d<?> context) {
        s.i(fVar, "<this>");
        s.i(context, "context");
        return new ContextDescriptor(fVar, context);
    }
}
