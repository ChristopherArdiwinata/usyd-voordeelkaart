package w2;

import com.adyen.threeds2.R;
import kotlin.AbstractC3714y;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridIntervalContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001Bg\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u0006¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R)\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0010\u0010\u001b¨\u0006\u001c"}, d2 = {"Lw2/j;", "Lx2/y$a;", "Lkotlin/Function1;", "", "", "key", "Lkotlin/Function2;", "Lw2/b0;", "Lw2/c;", "span", "type", "Lw2/z;", "Ll30/j0;", "item", "<init>", "(Lz30/l;Lz30/p;Lz30/l;Lz30/r;)V", "a", "Lz30/l;", "getKey", "()Lz30/l;", "b", "Lz30/p;", "()Lz30/p;", "c", "getType", "d", "Lz30/r;", "()Lz30/r;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j implements AbstractC3714y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Integer, Object> key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.p<b0, Integer, c> span;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Integer, Object> type;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.r<z, Integer, InterfaceC3901q, Integer, l30.j0> item;

    /* JADX WARN: Multi-variable type inference failed */
    public j(z30.l<? super Integer, ? extends Object> lVar, z30.p<? super b0, ? super Integer, c> pVar, z30.l<? super Integer, ? extends Object> lVar2, z30.r<? super z, ? super Integer, ? super InterfaceC3901q, ? super Integer, l30.j0> rVar) {
        this.key = lVar;
        this.span = pVar;
        this.type = lVar2;
        this.item = rVar;
    }

    public final z30.r<z, Integer, InterfaceC3901q, Integer, l30.j0> a() {
        return this.item;
    }

    public final z30.p<b0, Integer, c> b() {
        return this.span;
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
