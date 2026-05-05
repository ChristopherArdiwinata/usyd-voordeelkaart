package n5;

import com.adyen.threeds2.R;
import kotlin.AbstractC3788a;
import kotlin.Metadata;

/* JADX INFO: compiled from: UiApplier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Ln5/k2;", "Lz3/a;", "Ln5/j0;", "root", "<init>", "(Ln5/j0;)V", "", "index", "instance", "Ll30/j0;", "r", "(ILn5/j0;)V", "q", "count", "b", "(II)V", "from", "to", "c", "(III)V", "n", "()V", "e", "h", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k2 extends AbstractC3788a<j0> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f51276e = AbstractC3788a.f91418d;

    public k2(j0 j0Var) {
        super(j0Var);
    }

    @Override // kotlin.InterfaceC3810d
    public void b(int index, int count) {
        a().A1(index, count);
    }

    @Override // kotlin.InterfaceC3810d
    public void c(int from, int to2, int count) {
        a().q1(from, to2, count);
    }

    @Override // kotlin.InterfaceC3810d
    public void e() {
        super.e();
        q1 owner = l().getOwner();
        if (owner != null) {
            owner.F();
        }
    }

    @Override // kotlin.InterfaceC3810d
    public void h() {
        a().l();
    }

    @Override // kotlin.AbstractC3788a
    protected void n() {
        l().z1();
    }

    @Override // kotlin.InterfaceC3810d
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void f(int index, j0 instance) {
        a().P0(index, instance);
    }

    @Override // kotlin.InterfaceC3810d
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void d(int index, j0 instance) {
    }
}
