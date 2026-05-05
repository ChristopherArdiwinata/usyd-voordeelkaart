package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC3714y;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.l;
import z30.r;

/* JADX INFO: renamed from: y2.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012¨\u0006\u0013"}, d2 = {"Ly2/x;", "Lx2/y$a;", "Lkotlin/Function1;", "", "", "key", "Lkotlin/Function2;", "Ly2/u0;", "Ll30/j0;", "item", "<init>", "(Lz30/l;Lz30/r;)V", "a", "Lz30/l;", "getKey", "()Lz30/l;", "b", "Lz30/r;", "()Lz30/r;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3782x implements AbstractC3714y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<Integer, Object> key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final r<InterfaceC3777u0, Integer, InterfaceC3901q, Integer, j0> item;

    /* JADX WARN: Multi-variable type inference failed */
    public C3782x(l<? super Integer, ? extends Object> lVar, r<? super InterfaceC3777u0, ? super Integer, ? super InterfaceC3901q, ? super Integer, j0> rVar) {
        this.key = lVar;
        this.item = rVar;
    }

    public final r<InterfaceC3777u0, Integer, InterfaceC3901q, Integer, j0> a() {
        return this.item;
    }

    @Override // kotlin.AbstractC3714y.a
    public l<Integer, Object> getKey() {
        return this.key;
    }
}
