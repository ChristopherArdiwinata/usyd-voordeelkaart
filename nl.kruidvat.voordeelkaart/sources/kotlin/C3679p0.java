package kotlin;

import com.adyen.threeds2.R;
import f2.p0;
import f2.r0;
import f2.z0;
import kotlin.InterfaceC2417l2;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: x2.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0015"}, d2 = {"Lx2/p0;", "Ll5/l2;", "Lx2/j0;", "factory", "<init>", "(Lx2/j0;)V", "Ll5/l2$a;", "slotIds", "Ll30/j0;", "a", "(Ll5/l2$a;)V", "", "slotId", "reusableSlotId", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lx2/j0;", "Lf2/p0;", "Lf2/p0;", "countPerType", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3679p0 implements InterfaceC2417l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3655j0 factory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p0<Object> countPerType = z0.b();

    public C3679p0(C3655j0 c3655j0) {
        this.factory = c3655j0;
    }

    @Override // kotlin.InterfaceC2417l2
    public void a(InterfaceC2417l2.a slotIds) {
        this.countPerType.j();
        r0<Object> r0VarC = slotIds.c();
        Object[] objArr = r0VarC.elements;
        long[] jArr = r0VarC.nodes;
        int i11 = r0VarC.tail;
        while (i11 != Integer.MAX_VALUE) {
            int i12 = (int) ((jArr[i11] >> 31) & 2147483647L);
            Object obj = objArr[i11];
            Object objC = this.factory.c(obj);
            int iE = this.countPerType.e(objC, 0);
            if (iE == 7) {
                slotIds.remove(obj);
            } else {
                this.countPerType.u(objC, iE + 1);
            }
            i11 = i12;
        }
    }

    @Override // kotlin.InterfaceC2417l2
    public boolean b(Object slotId, Object reusableSlotId) {
        return s.e(this.factory.c(slotId), this.factory.c(reusableSlotId));
    }
}
