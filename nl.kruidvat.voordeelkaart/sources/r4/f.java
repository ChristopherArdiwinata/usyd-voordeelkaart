package r4;

import com.adyen.threeds2.R;
import kotlin.C2375b0;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import n5.h2;
import n5.i2;
import n5.j2;
import n5.k;
import z30.l;

/* JADX INFO: compiled from: DragAndDropNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u0011\u001a\u00020\u0003\"\b\b\u0000\u0010\r*\u00020\f*\u00028\u00002\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lr4/g;", "Lr4/c;", "event", "Ll30/j0;", "e", "(Lr4/g;Lr4/c;)V", "Lr4/e;", "Lu4/e;", "positionInRoot", "", "d", "(Lr4/e;J)Z", "Ln5/i2;", "T", "Lkotlin/Function1;", "Ln5/h2;", "block", "f", "(Ln5/i2;Lz30/l;)V", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(e eVar, long j11) {
        if (!eVar.getNode().getIsAttached()) {
            return false;
        }
        InterfaceC2371a0 interfaceC2371a0D = k.q(eVar).D();
        if (!interfaceC2371a0D.d()) {
            return false;
        }
        long jH = C2375b0.h(interfaceC2371a0D);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
        float fG3 = ((int) (eVar.getSize() >> 32)) + fIntBitsToFloat;
        float fG32 = ((int) (eVar.getSize() & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32));
        if (fIntBitsToFloat <= fIntBitsToFloat3 && fIntBitsToFloat3 <= fG3) {
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L));
            if (fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= fG32) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(g gVar, c cVar) {
        gVar.w0(cVar);
        gVar.Y(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends i2> void f(T t11, l<? super T, ? extends h2> lVar) {
        if (lVar.invoke(t11) != h2.ContinueTraversal) {
            return;
        }
        j2.f(t11, lVar);
    }
}
