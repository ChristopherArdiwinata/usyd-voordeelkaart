package w70;

import com.adyen.threeds2.R;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: PluginGeneratedSerialDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lu70/f;", "", "typeParams", "", "b", "(Lu70/f;[Lu70/f;)I", "", "c", "(Lu70/f;)Ljava/lang/String;", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h2 {
    public static final int b(u70.f fVar, u70.f[] typeParams) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(typeParams, "typeParams");
        int iHashCode = (fVar.getSerialName().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable<u70.f> iterableA = u70.i.a(fVar);
        Iterator<u70.f> it = iterableA.iterator();
        int iHashCode2 = 1;
        int i11 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i12 = i11 * 31;
            String serialName = it.next().getSerialName();
            if (serialName != null) {
                iHashCode3 = serialName.hashCode();
            }
            i11 = i12 + iHashCode3;
        }
        Iterator<u70.f> it2 = iterableA.iterator();
        while (it2.hasNext()) {
            int i13 = iHashCode2 * 31;
            u70.l kind = it2.next().getKind();
            iHashCode2 = i13 + (kind != null ? kind.hashCode() : 0);
        }
        return (((iHashCode * 31) + i11) * 31) + iHashCode2;
    }

    public static final String c(final u70.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        return kotlin.collections.u.C0(f40.k.w(0, fVar.getElementsCount()), ", ", fVar.getSerialName() + '(', ")", 0, null, new z30.l() { // from class: w70.g2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return h2.d(fVar, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(u70.f fVar, int i11) {
        return fVar.e(i11) + ": " + fVar.g(i11).getSerialName();
    }
}
