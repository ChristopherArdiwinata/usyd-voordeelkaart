package w2;

import com.adyen.threeds2.R;
import kotlin.C3696t1;
import kotlin.C3804c0;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC3692s1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import u5.CollectionInfo;

/* JADX INFO: compiled from: LazySemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lw2/i1;", "state", "", "reverseScrolling", "Lx2/s1;", "a", "(Lw2/i1;ZLz3/q;I)Lx2/s1;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o1 {

    /* JADX INFO: compiled from: LazySemantics.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"w2/o1$a", "Lx2/s1;", "", "index", "Ll30/j0;", "c", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu5/d;", "d", "()Lu5/d;", "", "f", "()F", "scrollOffset", "b", "maxScrollOffset", "e", "()I", "viewport", "a", "contentPadding", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3692s1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i1 f82379a;

        a(i1 i1Var) {
            this.f82379a = i1Var;
        }

        @Override // kotlin.InterfaceC3692s1
        public int a() {
            return this.f82379a.A().h() + this.f82379a.A().getAfterContentPadding();
        }

        @Override // kotlin.InterfaceC3692s1
        public float b() {
            return C3696t1.a(this.f82379a.v(), this.f82379a.w(), this.f82379a.e());
        }

        @Override // kotlin.InterfaceC3692s1
        public Object c(int i11, Continuation<? super l30.j0> continuation) {
            Object objO = i1.O(this.f82379a, i11, 0, continuation, 2, null);
            return objO == q30.b.f() ? objO : l30.j0.f45804a;
        }

        @Override // kotlin.InterfaceC3692s1
        public CollectionInfo d() {
            return new CollectionInfo(-1, -1);
        }

        @Override // kotlin.InterfaceC3692s1
        public int e() {
            return (int) (this.f82379a.A().getOrientation() == EnumC2622y1.Vertical ? this.f82379a.A().a() & 4294967295L : this.f82379a.A().a() >> 32);
        }

        @Override // kotlin.InterfaceC3692s1
        public float f() {
            return C3696t1.b(this.f82379a.v(), this.f82379a.w());
        }
    }

    public static final InterfaceC3692s1 a(i1 i1Var, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1247008005, i11, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridSemanticState (LazySemantics.kt:31)");
        }
        boolean z12 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(i1Var)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.b(z11)) || (i11 & 48) == 32);
        Object objE = interfaceC3901q.E();
        if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new a(i1Var);
            interfaceC3901q.w(objE);
        }
        a aVar = (a) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return aVar;
    }
}
