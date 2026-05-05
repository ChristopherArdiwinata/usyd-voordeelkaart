package kotlin;

import com.adyen.threeds2.R;
import f40.k;
import kotlin.InterfaceC2541f2;
import kotlin.InterfaceC3676o1;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: renamed from: y2.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerScrollScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ly2/h1;", "state", "Lp2/f2;", "scrollScope", "Lx2/o1;", "a", "(Ly2/h1;Lp2/f2;)Lx2/o1;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3785y0 {

    /* JADX INFO: renamed from: y2.y0$a */
    /* JADX INFO: compiled from: PagerScrollScope.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"y2/y0$a", "Lx2/o1;", "Lp2/f2;", "", "index", "offset", "Ll30/j0;", "c", "(II)V", "targetIndex", "targetOffset", "e", "(II)I", "", "pixels", "d", "(F)F", "g", "()I", "firstVisibleItemIndex", "f", "firstVisibleItemScrollOffset", "b", "lastVisibleItemIndex", "a", "itemCount", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3676o1, InterfaceC2541f2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ InterfaceC2541f2 f88873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f88874b;

        a(InterfaceC2541f2 interfaceC2541f2, AbstractC3745h1 abstractC3745h1) {
            this.f88874b = abstractC3745h1;
            this.f88873a = interfaceC2541f2;
        }

        @Override // kotlin.InterfaceC3676o1
        public int a() {
            return this.f88874b.N();
        }

        @Override // kotlin.InterfaceC3676o1
        public int b() {
            return ((InterfaceC3761n) u.E0(this.f88874b.I().k())).getIndex();
        }

        @Override // kotlin.InterfaceC3676o1
        public void c(int index, int offset) {
            this.f88874b.v0(index, offset / this.f88874b.P(), true);
        }

        @Override // kotlin.InterfaceC2541f2
        public float d(float pixels) {
            return this.f88873a.d(pixels);
        }

        @Override // kotlin.InterfaceC3676o1
        public int e(int targetIndex, int targetOffset) {
            return (int) (k.p(C3783x0.a(this.f88874b) + ((long) b40.a.e((((targetIndex - this.f88874b.A()) * this.f88874b.P()) - (this.f88874b.B() * this.f88874b.P())) + targetOffset)), this.f88874b.getMinScrollOffset(), this.f88874b.getMaxScrollOffset()) - C3783x0.a(this.f88874b));
        }

        @Override // kotlin.InterfaceC3676o1
        public int f() {
            return this.f88874b.getFirstVisiblePageOffset();
        }

        @Override // kotlin.InterfaceC3676o1
        public int g() {
            return this.f88874b.getFirstVisiblePage();
        }
    }

    public static final InterfaceC3676o1 a(AbstractC3745h1 abstractC3745h1, InterfaceC2541f2 interfaceC2541f2) {
        return new a(interfaceC2541f2, abstractC3745h1);
    }
}
