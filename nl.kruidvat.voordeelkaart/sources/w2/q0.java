package w2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3629d1;
import kotlin.InterfaceC3683q0;
import kotlin.InterfaceC3715y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridMeasuredItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J_\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0011\u0010%\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lw2/q0;", "Lx2/d1;", "Lw2/p0;", "Lw2/s;", "itemProvider", "Lx2/y0;", "measureScope", "", "defaultMainAxisSpacing", "<init>", "(Lw2/s;Lx2/y0;I)V", "index", "lane", "span", "Ll6/c;", "constraints", "d", "(IIIJ)Lw2/p0;", "mainAxisSpacing", "e", "(IJIII)Lw2/p0;", "", "key", "contentType", "crossAxisSize", "", "Ll5/s1;", "placeables", "c", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Lw2/p0;", "b", "Lw2/s;", "Lx2/y0;", "I", "Lx2/q0;", "g", "()Lx2/q0;", "keyIndexMap", "Lf2/o;", "f", "()Lf2/o;", "headerIndices", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class q0 extends AbstractC3629d1<p0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s itemProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3715y0 measureScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int defaultMainAxisSpacing;

    public q0(s sVar, InterfaceC3715y0 interfaceC3715y0, int i11) {
        this.itemProvider = sVar;
        this.measureScope = interfaceC3715y0;
        this.defaultMainAxisSpacing = i11;
    }

    public abstract p0 c(int index, Object key, Object contentType, int crossAxisSize, int mainAxisSpacing, List<? extends AbstractC2444s1> placeables, long constraints, int lane, int span);

    @Override // kotlin.AbstractC3629d1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public p0 a(int index, int lane, int span, long constraints) {
        return e(index, constraints, lane, span, this.defaultMainAxisSpacing);
    }

    public final p0 e(int index, long constraints, int lane, int span, int mainAxisSpacing) {
        int iM;
        Object objD = this.itemProvider.d(index);
        Object objF = this.itemProvider.f(index);
        List<AbstractC2444s1> listB = b(this.measureScope, index, constraints);
        if (l6.c.j(constraints)) {
            iM = l6.c.n(constraints);
        } else {
            if (!l6.c.i(constraints)) {
                s2.e.a("does not have fixed height");
            }
            iM = l6.c.m(constraints);
        }
        return c(index, objD, objF, iM, mainAxisSpacing, listB, constraints, lane, span);
    }

    public final f2.o f() {
        return this.itemProvider.e();
    }

    public final InterfaceC3683q0 g() {
        return this.itemProvider.b();
    }
}
