package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC3714y;
import kotlin.C3673n2;
import kotlin.InterfaceC3666m;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.l;
import z30.r;

/* JADX INFO: renamed from: y2.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR)\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Ly2/h0;", "Lx2/y;", "Ly2/x;", "Lkotlin/Function2;", "Ly2/u0;", "", "Ll30/j0;", "pageContent", "Lkotlin/Function1;", "", "key", "pageCount", "<init>", "(Lz30/r;Lz30/l;I)V", "a", "Lz30/r;", "getPageContent", "()Lz30/r;", "b", "Lz30/l;", "getKey", "()Lz30/l;", "c", "I", "getPageCount", "()I", "Lx2/m;", "d", "Lx2/m;", "m", "()Lx2/m;", "intervals", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3744h0 extends AbstractC3714y<C3782x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r<InterfaceC3777u0, Integer, InterfaceC3901q, Integer, j0> pageContent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<Integer, Object> key;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int pageCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3666m<C3782x> intervals;

    /* JADX WARN: Multi-variable type inference failed */
    public C3744h0(r<? super InterfaceC3777u0, ? super Integer, ? super InterfaceC3901q, ? super Integer, j0> rVar, l<? super Integer, ? extends Object> lVar, int i11) {
        this.pageContent = rVar;
        this.key = lVar;
        this.pageCount = i11;
        C3673n2 c3673n2 = new C3673n2();
        c3673n2.c(i11, new C3782x(lVar, rVar));
        this.intervals = c3673n2;
    }

    @Override // kotlin.AbstractC3714y
    public InterfaceC3666m<C3782x> m() {
        return this.intervals;
    }
}
