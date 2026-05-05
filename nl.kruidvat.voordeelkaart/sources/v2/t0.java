package v2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.InterfaceC2541f2;
import kotlin.InterfaceC3676o1;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyListScrollScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv2/z0;", "state", "Lp2/f2;", "scrollScope", "Lx2/o1;", "a", "(Lv2/z0;Lp2/f2;)Lx2/o1;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t0 {

    /* JADX INFO: compiled from: LazyListScrollScope.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"v2/t0$a", "Lx2/o1;", "Lp2/f2;", "", "index", "offset", "Ll30/j0;", "c", "(II)V", "targetIndex", "targetOffset", "e", "(II)I", "", "pixels", "d", "(F)F", "g", "()I", "firstVisibleItemIndex", "f", "firstVisibleItemScrollOffset", "b", "lastVisibleItemIndex", "a", "itemCount", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3676o1, InterfaceC2541f2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ InterfaceC2541f2 f77315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f77316b;

        a(InterfaceC2541f2 interfaceC2541f2, z0 z0Var) {
            this.f77316b = z0Var;
            this.f77315a = interfaceC2541f2;
        }

        @Override // kotlin.InterfaceC3676o1
        public int a() {
            return this.f77316b.C().getTotalItemsCount();
        }

        @Override // kotlin.InterfaceC3676o1
        public int b() {
            r rVar = (r) kotlin.collections.u.G0(this.f77316b.C().k());
            if (rVar != null) {
                return rVar.getIndex();
            }
            return 0;
        }

        @Override // kotlin.InterfaceC3676o1
        public void c(int index, int offset) {
            this.f77316b.U(index, offset, true);
        }

        @Override // kotlin.InterfaceC2541f2
        public float d(float pixels) {
            return this.f77315a.d(pixels);
        }

        @Override // kotlin.InterfaceC3676o1
        public int e(int targetIndex, int targetOffset) {
            r rVar;
            c0 c0VarC = this.f77316b.C();
            int iA = 0;
            if (c0VarC.k().isEmpty()) {
                return 0;
            }
            int iG = g();
            if (targetIndex > b() || iG > targetIndex) {
                iA = (d0.a(c0VarC) * (targetIndex - g())) - f();
            } else {
                List<r> listK = c0VarC.k();
                int size = listK.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        rVar = null;
                        break;
                    }
                    rVar = listK.get(i11);
                    if (rVar.getIndex() == targetIndex) {
                        break;
                    }
                    i11++;
                }
                r rVar2 = rVar;
                if (rVar2 != null) {
                    iA = rVar2.getOffset();
                }
            }
            return iA + targetOffset;
        }

        @Override // kotlin.InterfaceC3676o1
        public int f() {
            return this.f77316b.y();
        }

        @Override // kotlin.InterfaceC3676o1
        public int g() {
            return this.f77316b.x();
        }
    }

    public static final InterfaceC3676o1 a(z0 z0Var, InterfaceC2541f2 interfaceC2541f2) {
        return new a(interfaceC2541f2, z0Var);
    }
}
