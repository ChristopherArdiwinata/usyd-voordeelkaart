package h70;

import com.adyen.threeds2.R;
import f70.m0;
import h70.x;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lh70/t;", "E", "Lh70/h;", "Lh70/u;", "Lp30/h;", "parentContext", "Lh70/g;", "channel", "<init>", "(Lp30/h;Lh70/g;)V", "Ll30/j0;", "value", "i1", "(Ll30/j0;)V", "", "cause", "", "handled", "a1", "(Ljava/lang/Throwable;Z)V", "e", "()Z", "isActive", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class t<E> extends h<E> implements u<E> {
    public t(p30.h hVar, g<E> gVar) {
        super(hVar, gVar, true, true);
    }

    @Override // f70.a
    protected void a1(Throwable cause, boolean handled) {
        if (h1().i(cause) || handled) {
            return;
        }
        m0.a(getContext(), cause);
    }

    @Override // h70.u
    public /* bridge */ /* synthetic */ x d0() {
        return g1();
    }

    @Override // f70.a, f70.g2, f70.b2
    public boolean e() {
        return super.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // f70.a
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public void e1(j0 value) {
        x.a.a(h1(), null, 1, null);
    }
}
