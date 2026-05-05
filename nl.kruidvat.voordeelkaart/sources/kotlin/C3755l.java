package kotlin;

import com.adyen.threeds2.R;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC3692s1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import q30.b;
import u5.CollectionInfo;

/* JADX INFO: renamed from: y2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutSemanticState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ly2/h1;", "state", "", "isVertical", "Lx2/s1;", "a", "(Ly2/h1;Z)Lx2/s1;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3755l {

    /* JADX INFO: renamed from: y2.l$a */
    /* JADX INFO: compiled from: LazyLayoutSemanticState.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"y2/l$a", "Lx2/s1;", "", "index", "Ll30/j0;", "c", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu5/d;", "d", "()Lu5/d;", "", "f", "()F", "scrollOffset", "b", "maxScrollOffset", "e", "()I", "viewport", "a", "contentPadding", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3692s1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f88733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f88734b;

        a(AbstractC3745h1 abstractC3745h1, boolean z11) {
            this.f88733a = abstractC3745h1;
            this.f88734b = z11;
        }

        @Override // kotlin.InterfaceC3692s1
        public int a() {
            return this.f88733a.I().h() + this.f88733a.I().getAfterContentPadding();
        }

        @Override // kotlin.InterfaceC3692s1
        public float b() {
            return C3757l1.j(this.f88733a.I(), this.f88733a.N());
        }

        @Override // kotlin.InterfaceC3692s1
        public Object c(int i11, Continuation<? super j0> continuation) {
            Object objK0 = AbstractC3745h1.k0(this.f88733a, i11, 0.0f, continuation, 2, null);
            return objK0 == b.f() ? objK0 : j0.f45804a;
        }

        @Override // kotlin.InterfaceC3692s1
        public CollectionInfo d() {
            return this.f88734b ? new CollectionInfo(this.f88733a.N(), 1) : new CollectionInfo(1, this.f88733a.N());
        }

        @Override // kotlin.InterfaceC3692s1
        public int e() {
            return (int) (this.f88733a.I().getOrientation() == EnumC2622y1.Vertical ? this.f88733a.I().a() & 4294967295L : this.f88733a.I().a() >> 32);
        }

        @Override // kotlin.InterfaceC3692s1
        public float f() {
            return C3783x0.a(this.f88733a);
        }
    }

    public static final InterfaceC3692s1 a(AbstractC3745h1 abstractC3745h1, boolean z11) {
        return new a(abstractC3745h1, z11);
    }
}
