package kotlin;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2395g0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;

/* JADX INFO: renamed from: o6.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lo6/k;", "Ll5/g0;", "Lo6/f;", "ref", "Lkotlin/Function1;", "Lo6/e;", "Ll30/j0;", "constrain", "<init>", "(Lo6/f;Lz30/l;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lo6/f;", "b", "()Lo6/f;", "Lz30/l;", "()Lz30/l;", "c", "Ljava/lang/Object;", "l1", "()Ljava/lang/Object;", "layoutId", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2497k implements InterfaceC2395g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2491f ref;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<C2489e, j0> constrain;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object layoutId;

    /* JADX WARN: Multi-variable type inference failed */
    public C2497k(C2491f c2491f, l<? super C2489e, j0> lVar) {
        this.ref = c2491f;
        this.constrain = lVar;
        this.layoutId = c2491f.getId();
    }

    public final l<C2489e, j0> a() {
        return this.constrain;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C2491f getRef() {
        return this.ref;
    }

    public boolean equals(Object other) {
        if (!(other instanceof C2497k)) {
            return false;
        }
        C2497k c2497k = (C2497k) other;
        return s.e(this.ref.getId(), c2497k.ref.getId()) && this.constrain == c2497k.constrain;
    }

    public int hashCode() {
        return (this.ref.getId().hashCode() * 31) + this.constrain.hashCode();
    }

    @Override // kotlin.InterfaceC2395g0
    /* JADX INFO: renamed from: l1, reason: from getter */
    public Object getLayoutId() {
        return this.layoutId;
    }
}
