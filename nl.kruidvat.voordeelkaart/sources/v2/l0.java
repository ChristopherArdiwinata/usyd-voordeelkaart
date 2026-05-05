package v2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3629d1;
import kotlin.InterfaceC3683q0;
import kotlin.InterfaceC3715y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyListMeasuredItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0017\u0010&\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010%R\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010.\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lv2/l0;", "Lx2/d1;", "Lv2/k0;", "Ll6/c;", "constraints", "", "isVertical", "Lv2/s;", "itemProvider", "Lx2/y0;", "measureScope", "<init>", "(JZLv2/s;Lx2/y0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "index", "lane", "span", "d", "(IIIJ)Lv2/k0;", "e", "(IJ)Lv2/k0;", "Ll30/j0;", "j", "(I)V", "", "key", "contentType", "", "Ll5/s1;", "placeables", "c", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Lv2/k0;", "b", "Lv2/s;", "Lx2/y0;", "J", "g", "()J", "childConstraints", "Lx2/q0;", "i", "()Lx2/q0;", "keyIndexMap", "Lf2/o;", "h", "()Lf2/o;", "headerIndexes", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class l0 extends AbstractC3629d1<k0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s itemProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3715y0 measureScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long childConstraints;

    public /* synthetic */ l0(long j11, boolean z11, s sVar, InterfaceC3715y0 interfaceC3715y0, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, z11, sVar, interfaceC3715y0);
    }

    public static /* synthetic */ k0 f(l0 l0Var, int i11, long j11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAndMeasure-0kLqBqw");
        }
        if ((i12 & 2) != 0) {
            j11 = l0Var.childConstraints;
        }
        return l0Var.e(i11, j11);
    }

    public abstract k0 c(int index, Object key, Object contentType, List<? extends AbstractC2444s1> placeables, long constraints);

    @Override // kotlin.AbstractC3629d1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public k0 a(int index, int lane, int span, long constraints) {
        return e(index, constraints);
    }

    public final k0 e(int index, long constraints) {
        return c(index, this.itemProvider.d(index), this.itemProvider.f(index), b(this.measureScope, index, constraints), constraints);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getChildConstraints() {
        return this.childConstraints;
    }

    public final f2.o h() {
        return this.itemProvider.e();
    }

    public final InterfaceC3683q0 i() {
        return this.itemProvider.b();
    }

    public final void j(int index) {
        this.measureScope.a2(index);
    }

    private l0(long j11, boolean z11, s sVar, InterfaceC3715y0 interfaceC3715y0) {
        this.itemProvider = sVar;
        this.measureScope = interfaceC3715y0;
        this.childConstraints = l6.d.b(0, z11 ? l6.c.l(j11) : Integer.MAX_VALUE, 0, z11 ? Integer.MAX_VALUE : l6.c.k(j11), 5, null);
    }
}
