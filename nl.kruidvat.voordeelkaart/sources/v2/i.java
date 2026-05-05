package v2;

import com.adyen.threeds2.R;
import kotlin.C3696t1;
import kotlin.C3837g5;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC3692s1;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import u5.CollectionInfo;
import v2.i;

/* JADX INFO: compiled from: LazyLayoutSemanticState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv2/z0;", "state", "", "isVertical", "Lx2/s1;", "a", "(Lv2/z0;Z)Lx2/s1;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: compiled from: LazyLayoutSemanticState.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000e\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\r¨\u0006\u0018"}, d2 = {"v2/i$a", "Lx2/s1;", "", "index", "Ll30/j0;", "c", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu5/d;", "d", "()Lu5/d;", "a", "Lz3/t5;", "h", "()I", "totalItemsCount", "", "f", "()F", "scrollOffset", "b", "maxScrollOffset", "e", "viewport", "contentPadding", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3692s1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3928t5 totalItemsCount;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f77243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f77244c;

        a(final z0 z0Var, boolean z11) {
            this.f77243b = z0Var;
            this.f77244c = z11;
            this.totalItemsCount = C3837g5.e(new z30.a() { // from class: v2.h
                @Override // z30.a
                public final Object invoke() {
                    return Integer.valueOf(i.a.i(z0Var));
                }
            });
        }

        private final int h() {
            return ((Number) this.totalItemsCount.getValue()).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int i(z0 z0Var) {
            return z0Var.C().getTotalItemsCount();
        }

        @Override // kotlin.InterfaceC3692s1
        public int a() {
            return this.f77243b.C().h() + this.f77243b.C().getAfterContentPadding();
        }

        @Override // kotlin.InterfaceC3692s1
        public float b() {
            return C3696t1.a(this.f77243b.x(), this.f77243b.y(), this.f77243b.e());
        }

        @Override // kotlin.InterfaceC3692s1
        public Object c(int i11, Continuation<? super l30.j0> continuation) {
            Object objQ = z0.Q(this.f77243b, i11, 0, continuation, 2, null);
            return objQ == q30.b.f() ? objQ : l30.j0.f45804a;
        }

        @Override // kotlin.InterfaceC3692s1
        public CollectionInfo d() {
            return this.f77244c ? new CollectionInfo(h(), 1) : new CollectionInfo(1, h());
        }

        @Override // kotlin.InterfaceC3692s1
        public int e() {
            return (int) (this.f77243b.C().getOrientation() == EnumC2622y1.Vertical ? this.f77243b.C().a() & 4294967295L : this.f77243b.C().a() >> 32);
        }

        @Override // kotlin.InterfaceC3692s1
        public float f() {
            return C3696t1.b(this.f77243b.x(), this.f77243b.y());
        }
    }

    public static final InterfaceC3692s1 a(z0 z0Var, boolean z11) {
        return new a(z0Var, z11);
    }
}
