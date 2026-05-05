package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import z30.l;

/* JADX INFO: renamed from: z3.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Effects.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lz3/b1;", "Lz3/g4;", "Lkotlin/Function1;", "Lz3/d1;", "Lz3/c1;", "effect", "<init>", "(Lz30/l;)V", "Ll30/j0;", "c", "()V", "h", "d", "a", "Lz30/l;", "b", "Lz3/c1;", "onDispose", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3798b1 implements InterfaceC3836g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<C3812d1, InterfaceC3805c1> effect;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3805c1 onDispose;

    /* JADX WARN: Multi-variable type inference failed */
    public C3798b1(l<? super C3812d1, ? extends InterfaceC3805c1> lVar) {
        this.effect = lVar;
    }

    @Override // kotlin.InterfaceC3836g4
    public void c() {
        this.onDispose = this.effect.invoke(C3833g1.f91506a);
    }

    @Override // kotlin.InterfaceC3836g4
    public void h() {
        InterfaceC3805c1 interfaceC3805c1 = this.onDispose;
        if (interfaceC3805c1 != null) {
            interfaceC3805c1.d();
        }
        this.onDispose = null;
    }

    @Override // kotlin.InterfaceC3836g4
    public void d() {
    }
}
