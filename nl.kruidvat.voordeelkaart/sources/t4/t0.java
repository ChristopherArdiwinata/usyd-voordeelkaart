package t4;

import com.adyen.threeds2.R;
import java.util.Comparator;
import kotlin.Metadata;

/* JADX INFO: compiled from: OneDimensionalFocusSearch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lt4/t0;", "Ljava/util/Comparator;", "Lt4/o0;", "Lkotlin/Comparator;", "<init>", "()V", "Ln5/j0;", "layoutNode", "Lb4/c;", "b", "(Ln5/j0;)Lb4/c;", "a", "", "(Lt4/o0;Lt4/o0;)I", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class t0 implements Comparator<o0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f71000a = new t0();

    private t0() {
    }

    private final b4.c<n5.j0> b(n5.j0 layoutNode) {
        b4.c<n5.j0> cVar = new b4.c<>(new n5.j0[16], 0);
        while (layoutNode != null) {
            cVar.a(0, layoutNode);
            layoutNode = layoutNode.C0();
        }
        return cVar;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(o0 a11, o0 b11) {
        int i11 = 0;
        if (!r0.g(a11) || !r0.g(b11)) {
            if (r0.g(a11)) {
                return -1;
            }
            return r0.g(b11) ? 1 : 0;
        }
        n5.j0 j0VarQ = n5.k.q(a11);
        n5.j0 j0VarQ2 = n5.k.q(b11);
        if (kotlin.jvm.internal.s.e(j0VarQ, j0VarQ2)) {
            return 0;
        }
        b4.c<n5.j0> cVarB = b(j0VarQ);
        b4.c<n5.j0> cVarB2 = b(j0VarQ2);
        int iMin = Math.min(cVarB.getSize() - 1, cVarB2.getSize() - 1);
        if (iMin >= 0) {
            while (kotlin.jvm.internal.s.e(cVarB.content[i11], cVarB2.content[i11])) {
                if (i11 != iMin) {
                    i11++;
                }
            }
            return kotlin.jvm.internal.s.k(cVarB.content[i11].D0(), cVarB2.content[i11].D0());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
