package v2;

import com.adyen.threeds2.R;
import kotlin.AbstractC3714y;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyListIntervalContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001BM\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R)\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\r\u0010\u0015¨\u0006\u0016"}, d2 = {"Lv2/l;", "Lx2/y$a;", "Lkotlin/Function1;", "", "", "key", "type", "Lkotlin/Function2;", "Lv2/f;", "Ll30/j0;", "item", "<init>", "(Lz30/l;Lz30/l;Lz30/r;)V", "a", "Lz30/l;", "getKey", "()Lz30/l;", "b", "getType", "c", "Lz30/r;", "()Lz30/r;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l implements AbstractC3714y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Integer, Object> key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Integer, Object> type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z30.r<f, Integer, InterfaceC3901q, Integer, l30.j0> item;

    /* JADX WARN: Multi-variable type inference failed */
    public l(z30.l<? super Integer, ? extends Object> lVar, z30.l<? super Integer, ? extends Object> lVar2, z30.r<? super f, ? super Integer, ? super InterfaceC3901q, ? super Integer, l30.j0> rVar) {
        this.key = lVar;
        this.type = lVar2;
        this.item = rVar;
    }

    public final z30.r<f, Integer, InterfaceC3901q, Integer, l30.j0> a() {
        return this.item;
    }

    @Override // kotlin.AbstractC3714y.a
    public z30.l<Integer, Object> getKey() {
        return this.key;
    }

    @Override // kotlin.AbstractC3714y.a
    public z30.l<Integer, Object> getType() {
        return this.type;
    }
}
